package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.Cache;
import com.android.volley.Header;
import com.android.volley.VolleyLog;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DiskBasedCache implements Cache {
   private static final int CACHE_MAGIC = 538247942;
   private static final int DEFAULT_DISK_USAGE_BYTES = 5242880;
   static final float HYSTERESIS_FACTOR = 0.9F;
   private final Map<String, CacheHeader> mEntries;
   private final int mMaxCacheSizeInBytes;
   private final FileSupplier mRootDirectorySupplier;
   private long mTotalSize;

   public DiskBasedCache(FileSupplier var1) {
      this(var1, 5242880);
   }

   public DiskBasedCache(FileSupplier var1, int var2) {
      this.mEntries = new LinkedHashMap(16, 0.75F, true);
      this.mTotalSize = 0L;
      this.mRootDirectorySupplier = var1;
      this.mMaxCacheSizeInBytes = var2;
   }

   public DiskBasedCache(File var1) {
      this(var1, 5242880);
   }

   public DiskBasedCache(File var1, int var2) {
      this.mEntries = new LinkedHashMap(16, 0.75F, true);
      this.mTotalSize = 0L;
      this.mRootDirectorySupplier = new FileSupplier(this, var1) {
         final DiskBasedCache this$0;
         final File val$rootDirectory;

         {
            this.this$0 = var1;
            this.val$rootDirectory = var2;
         }

         public File get() {
            return this.val$rootDirectory;
         }
      };
      this.mMaxCacheSizeInBytes = var2;
   }

   private String getFilenameForKey(String var1) {
      int var2 = var1.length() / 2;
      int var3 = var1.substring(0, var2).hashCode();
      StringBuilder var4 = new StringBuilder();
      var4.append(String.valueOf(var3));
      var4.append(String.valueOf(var1.substring(var2).hashCode()));
      return var4.toString();
   }

   private void initializeIfRootDirectoryDeleted() {
      if (!this.mRootDirectorySupplier.get().exists()) {
         VolleyLog.d("Re-initializing cache after external clearing.");
         this.mEntries.clear();
         this.mTotalSize = 0L;
         this.initialize();
      }

   }

   private void pruneIfNeeded() {
      if (this.mTotalSize >= (long)this.mMaxCacheSizeInBytes) {
         if (VolleyLog.DEBUG) {
            VolleyLog.v("Pruning old cache entries.");
         }

         long var5 = this.mTotalSize;
         long var3 = SystemClock.elapsedRealtime();
         Iterator var7 = this.mEntries.entrySet().iterator();
         int var1 = 0;

         int var2;
         do {
            var2 = var1;
            if (!var7.hasNext()) {
               break;
            }

            CacheHeader var8 = (CacheHeader)((Map.Entry)var7.next()).getValue();
            if (this.getFileForKey(var8.key).delete()) {
               this.mTotalSize -= var8.size;
            } else {
               VolleyLog.d("Could not delete cache entry for key=%s, filename=%s", var8.key, this.getFilenameForKey(var8.key));
            }

            var7.remove();
            var2 = var1 + 1;
            var1 = var2;
         } while(!((float)this.mTotalSize < (float)this.mMaxCacheSizeInBytes * 0.9F));

         if (VolleyLog.DEBUG) {
            VolleyLog.v("pruned %d files, %d bytes, %d ms", var2, this.mTotalSize - var5, SystemClock.elapsedRealtime() - var3);
         }

      }
   }

   private void putEntry(String var1, CacheHeader var2) {
      if (!this.mEntries.containsKey(var1)) {
         this.mTotalSize += var2.size;
      } else {
         CacheHeader var3 = (CacheHeader)this.mEntries.get(var1);
         this.mTotalSize += var2.size - var3.size;
      }

      this.mEntries.put(var1, var2);
   }

   private static int read(InputStream var0) throws IOException {
      int var1 = var0.read();
      if (var1 != -1) {
         return var1;
      } else {
         throw new EOFException();
      }
   }

   static List<Header> readHeaderList(CountingInputStream var0) throws IOException {
      int var2 = readInt(var0);
      if (var2 < 0) {
         StringBuilder var4 = new StringBuilder();
         var4.append("readHeaderList size=");
         var4.append(var2);
         throw new IOException(var4.toString());
      } else {
         Object var3;
         if (var2 == 0) {
            var3 = Collections.emptyList();
         } else {
            var3 = new ArrayList();
         }

         for(int var1 = 0; var1 < var2; ++var1) {
            ((List)var3).add(new Header(readString(var0).intern(), readString(var0).intern()));
         }

         return (List)var3;
      }
   }

   static int readInt(InputStream var0) throws IOException {
      int var2 = read(var0);
      int var1 = read(var0);
      int var3 = read(var0);
      return read(var0) << 24 | var2 << 0 | 0 | var1 << 8 | var3 << 16;
   }

   static long readLong(InputStream var0) throws IOException {
      return ((long)read(var0) & 255L) << 0 | 0L | ((long)read(var0) & 255L) << 8 | ((long)read(var0) & 255L) << 16 | ((long)read(var0) & 255L) << 24 | ((long)read(var0) & 255L) << 32 | ((long)read(var0) & 255L) << 40 | ((long)read(var0) & 255L) << 48 | (255L & (long)read(var0)) << 56;
   }

   static String readString(CountingInputStream var0) throws IOException {
      return new String(streamToBytes(var0, readLong(var0)), "UTF-8");
   }

   private void removeEntry(String var1) {
      CacheHeader var2 = (CacheHeader)this.mEntries.remove(var1);
      if (var2 != null) {
         this.mTotalSize -= var2.size;
      }

   }

   static byte[] streamToBytes(CountingInputStream var0, long var1) throws IOException {
      long var4 = var0.bytesRemaining();
      if (var1 >= 0L && var1 <= var4) {
         int var3 = (int)var1;
         if ((long)var3 == var1) {
            byte[] var6 = new byte[var3];
            (new DataInputStream(var0)).readFully(var6);
            return var6;
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("streamToBytes length=");
      var7.append(var1);
      var7.append(", maxLength=");
      var7.append(var4);
      throw new IOException(var7.toString());
   }

   static void writeHeaderList(List<Header> var0, OutputStream var1) throws IOException {
      if (var0 != null) {
         writeInt(var1, var0.size());
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            Header var2 = (Header)var3.next();
            writeString(var1, var2.getName());
            writeString(var1, var2.getValue());
         }
      } else {
         writeInt(var1, 0);
      }

   }

   static void writeInt(OutputStream var0, int var1) throws IOException {
      var0.write(var1 >> 0 & 255);
      var0.write(var1 >> 8 & 255);
      var0.write(var1 >> 16 & 255);
      var0.write(var1 >> 24 & 255);
   }

   static void writeLong(OutputStream var0, long var1) throws IOException {
      var0.write((byte)((int)(var1 >>> 0)));
      var0.write((byte)((int)(var1 >>> 8)));
      var0.write((byte)((int)(var1 >>> 16)));
      var0.write((byte)((int)(var1 >>> 24)));
      var0.write((byte)((int)(var1 >>> 32)));
      var0.write((byte)((int)(var1 >>> 40)));
      var0.write((byte)((int)(var1 >>> 48)));
      var0.write((byte)((int)(var1 >>> 56)));
   }

   static void writeString(OutputStream var0, String var1) throws IOException {
      byte[] var2 = var1.getBytes("UTF-8");
      writeLong(var0, (long)var2.length);
      var0.write(var2, 0, var2.length);
   }

   public void clear() {
      synchronized(this){}

      Throwable var10000;
      label218: {
         boolean var10001;
         File[] var3;
         try {
            var3 = this.mRootDirectorySupplier.get().listFiles();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label218;
         }

         if (var3 != null) {
            int var2;
            try {
               var2 = var3.length;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label218;
            }

            for(int var1 = 0; var1 < var2; ++var1) {
               try {
                  var3[var1].delete();
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label218;
               }
            }
         }

         label198:
         try {
            this.mEntries.clear();
            this.mTotalSize = 0L;
            VolleyLog.d("Cache cleared.");
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label198;
         }
      }

      Throwable var24 = var10000;
      throw var24;
   }

   InputStream createInputStream(File var1) throws FileNotFoundException {
      return new FileInputStream(var1);
   }

   OutputStream createOutputStream(File var1) throws FileNotFoundException {
      return new FileOutputStream(var1);
   }

   public Cache.Entry get(String param1) {
      // $FF: Couldn't be decompiled
   }

   public File getFileForKey(String var1) {
      return new File(this.mRootDirectorySupplier.get(), this.getFilenameForKey(var1));
   }

   public void initialize() {
      // $FF: Couldn't be decompiled
   }

   public void invalidate(String var1, boolean var2) {
      synchronized(this){}

      Throwable var10000;
      label185: {
         boolean var10001;
         Cache.Entry var3;
         try {
            var3 = this.get(var1);
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label185;
         }

         if (var3 == null) {
            return;
         }

         try {
            var3.softTtl = 0L;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label185;
         }

         if (var2) {
            try {
               var3.ttl = 0L;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label185;
            }
         }

         label169:
         try {
            this.put(var1, var3);
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label169;
         }
      }

      Throwable var24 = var10000;
      throw var24;
   }

   public void put(String param1, Cache.Entry param2) {
      // $FF: Couldn't be decompiled
   }

   public void remove(String var1) {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.getFileForKey(var1).delete();
            this.removeEntry(var1);
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label75;
         }

         if (var2) {
            return;
         }

         label66:
         try {
            VolleyLog.d("Could not delete cache entry for key=%s, filename=%s", var1, this.getFilenameForKey(var1));
            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label66;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   static class CacheHeader {
      final List<Header> allResponseHeaders;
      final String etag;
      final String key;
      final long lastModified;
      final long serverDate;
      long size;
      final long softTtl;
      final long ttl;

      CacheHeader(String var1, Cache.Entry var2) {
         this(var1, var2.etag, var2.serverDate, var2.lastModified, var2.ttl, var2.softTtl, getAllResponseHeaders(var2));
      }

      private CacheHeader(String var1, String var2, long var3, long var5, long var7, long var9, List<Header> var11) {
         this.key = var1;
         var1 = var2;
         if ("".equals(var2)) {
            var1 = null;
         }

         this.etag = var1;
         this.serverDate = var3;
         this.lastModified = var5;
         this.ttl = var7;
         this.softTtl = var9;
         this.allResponseHeaders = var11;
      }

      private static List<Header> getAllResponseHeaders(Cache.Entry var0) {
         return var0.allResponseHeaders != null ? var0.allResponseHeaders : HttpHeaderParser.toAllHeaderList(var0.responseHeaders);
      }

      static CacheHeader readHeader(CountingInputStream var0) throws IOException {
         if (DiskBasedCache.readInt(var0) == 538247942) {
            return new CacheHeader(DiskBasedCache.readString(var0), DiskBasedCache.readString(var0), DiskBasedCache.readLong(var0), DiskBasedCache.readLong(var0), DiskBasedCache.readLong(var0), DiskBasedCache.readLong(var0), DiskBasedCache.readHeaderList(var0));
         } else {
            throw new IOException();
         }
      }

      Cache.Entry toCacheEntry(byte[] var1) {
         Cache.Entry var2 = new Cache.Entry();
         var2.data = var1;
         var2.etag = this.etag;
         var2.serverDate = this.serverDate;
         var2.lastModified = this.lastModified;
         var2.ttl = this.ttl;
         var2.softTtl = this.softTtl;
         var2.responseHeaders = HttpHeaderParser.toHeaderMap(this.allResponseHeaders);
         var2.allResponseHeaders = Collections.unmodifiableList(this.allResponseHeaders);
         return var2;
      }

      boolean writeHeader(OutputStream param1) {
         // $FF: Couldn't be decompiled
      }
   }

   static class CountingInputStream extends FilterInputStream {
      private long bytesRead;
      private final long length;

      CountingInputStream(InputStream var1, long var2) {
         super(var1);
         this.length = var2;
      }

      long bytesRead() {
         return this.bytesRead;
      }

      long bytesRemaining() {
         return this.length - this.bytesRead;
      }

      public int read() throws IOException {
         int var1 = super.read();
         if (var1 != -1) {
            ++this.bytesRead;
         }

         return var1;
      }

      public int read(byte[] var1, int var2, int var3) throws IOException {
         var2 = super.read(var1, var2, var3);
         if (var2 != -1) {
            this.bytesRead += (long)var2;
         }

         return var2;
      }
   }

   public interface FileSupplier {
      File get();
   }
}
