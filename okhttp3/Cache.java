package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

@Metadata(
   d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0004BCDEB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0018\u00010\"R\u00020\fH\u0002J\b\u0010#\u001a\u00020 H\u0016J\u0006\u0010$\u001a\u00020 J\r\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\b%J\u0006\u0010&\u001a\u00020 J\b\u0010'\u001a\u00020 H\u0016J\u0017\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b,J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010-\u001a\u00020 J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0011J\u0017\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020)H\u0000¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020 2\u0006\u0010*\u001a\u00020+H\u0000¢\u0006\u0002\b3J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u00104\u001a\u00020\u0006J\r\u00105\u001a\u00020 H\u0000¢\u0006\u0002\b6J\u0015\u00107\u001a\u00020 2\u0006\u00108\u001a\u000209H\u0000¢\u0006\u0002\b:J\u001d\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)H\u0000¢\u0006\u0002\b>J\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006F"},
   d2 = {"Lokhttp3/Cache;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "directory", "Ljava/io/File;", "maxSize", "", "(Ljava/io/File;J)V", "fileSystem", "Lokhttp3/internal/io/FileSystem;", "(Ljava/io/File;JLokhttp3/internal/io/FileSystem;)V", "cache", "Lokhttp3/internal/cache/DiskLruCache;", "getCache$okhttp", "()Lokhttp3/internal/cache/DiskLruCache;", "()Ljava/io/File;", "hitCount", "", "isClosed", "", "()Z", "networkCount", "requestCount", "writeAbortCount", "getWriteAbortCount$okhttp", "()I", "setWriteAbortCount$okhttp", "(I)V", "writeSuccessCount", "getWriteSuccessCount$okhttp", "setWriteSuccessCount$okhttp", "abortQuietly", "", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "close", "delete", "-deprecated_directory", "evictAll", "flush", "get", "Lokhttp3/Response;", "request", "Lokhttp3/Request;", "get$okhttp", "initialize", "put", "Lokhttp3/internal/cache/CacheRequest;", "response", "put$okhttp", "remove", "remove$okhttp", "size", "trackConditionalCacheHit", "trackConditionalCacheHit$okhttp", "trackResponse", "cacheStrategy", "Lokhttp3/internal/cache/CacheStrategy;", "trackResponse$okhttp", "update", "cached", "network", "update$okhttp", "urls", "", "", "CacheResponseBody", "Companion", "Entry", "RealCacheRequest", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Cache implements Closeable, Flushable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int ENTRY_BODY = 1;
   private static final int ENTRY_COUNT = 2;
   private static final int ENTRY_METADATA = 0;
   private static final int VERSION = 201105;
   private final DiskLruCache cache;
   private int hitCount;
   private int networkCount;
   private int requestCount;
   private int writeAbortCount;
   private int writeSuccessCount;

   public Cache(File var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "directory");
      this(var1, var2, FileSystem.SYSTEM);
   }

   public Cache(File var1, long var2, FileSystem var4) {
      Intrinsics.checkNotNullParameter(var1, "directory");
      Intrinsics.checkNotNullParameter(var4, "fileSystem");
      super();
      this.cache = new DiskLruCache(var4, var1, 201105, 2, var2, TaskRunner.INSTANCE);
   }

   private final void abortQuietly(DiskLruCache.Editor var1) {
      if (var1 != null) {
         try {
            var1.abort();
         } catch (IOException var2) {
         }
      }

   }

   @JvmStatic
   public static final String key(HttpUrl var0) {
      return Companion.key(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "directory",
   imports = {}
)
   )
   public final File _deprecated_directory/* $FF was: -deprecated_directory*/() {
      return this.cache.getDirectory();
   }

   public void close() throws IOException {
      this.cache.close();
   }

   public final void delete() throws IOException {
      this.cache.delete();
   }

   public final File directory() {
      return this.cache.getDirectory();
   }

   public final void evictAll() throws IOException {
      this.cache.evictAll();
   }

   public void flush() throws IOException {
      this.cache.flush();
   }

   public final Response get$okhttp(Request var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      String var2 = Companion.key(var1.url());

      DiskLruCache.Snapshot var7;
      try {
         var7 = this.cache.get(var2);
      } catch (IOException var5) {
         return null;
      }

      if (var7 == null) {
         return null;
      } else {
         Entry var3;
         try {
            var3 = new Entry(var7.getSource(0));
         } catch (IOException var4) {
            Util.closeQuietly((Closeable)var7);
            return null;
         }

         Response var8 = var3.response(var7);
         if (!var3.matches(var1, var8)) {
            ResponseBody var6 = var8.body();
            if (var6 != null) {
               Util.closeQuietly((Closeable)var6);
            }

            return null;
         } else {
            return var8;
         }
      }
   }

   public final DiskLruCache getCache$okhttp() {
      return this.cache;
   }

   public final int getWriteAbortCount$okhttp() {
      return this.writeAbortCount;
   }

   public final int getWriteSuccessCount$okhttp() {
      return this.writeSuccessCount;
   }

   public final int hitCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.hitCount;
      } finally {
         ;
      }

      return var1;
   }

   public final void initialize() throws IOException {
      this.cache.initialize();
   }

   public final boolean isClosed() {
      return this.cache.isClosed();
   }

   public final long maxSize() {
      return this.cache.getMaxSize();
   }

   public final int networkCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.networkCount;
      } finally {
         ;
      }

      return var1;
   }

   public final CacheRequest put$okhttp(Response var1) {
      Intrinsics.checkNotNullParameter(var1, "response");
      String var2 = var1.request().method();
      if (HttpMethod.INSTANCE.invalidatesCache(var1.request().method())) {
         try {
            this.remove$okhttp(var1.request());
         } catch (IOException var4) {
         }

         return null;
      } else if (!Intrinsics.areEqual(var2, "GET")) {
         return null;
      } else {
         Companion var3 = Companion;
         if (var3.hasVaryAll(var1)) {
            return null;
         } else {
            Entry var8 = new Entry(var1);

            DiskLruCache.Editor var7;
            label44: {
               try {
                  var7 = DiskLruCache.edit$default(this.cache, var3.key(var1.request().url()), 0L, 2, (Object)null);
               } catch (IOException var6) {
                  var7 = null;
                  break label44;
               }

               if (var7 == null) {
                  return null;
               }

               try {
                  var8.writeTo(var7);
                  RealCacheRequest var9 = new RealCacheRequest(this, var7);
                  CacheRequest var10 = (CacheRequest)var9;
                  return var10;
               } catch (IOException var5) {
               }
            }

            this.abortQuietly(var7);
            return null;
         }
      }
   }

   public final void remove$okhttp(Request var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "request");
      this.cache.remove(Companion.key(var1.url()));
   }

   public final int requestCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.requestCount;
      } finally {
         ;
      }

      return var1;
   }

   public final void setWriteAbortCount$okhttp(int var1) {
      this.writeAbortCount = var1;
   }

   public final void setWriteSuccessCount$okhttp(int var1) {
      this.writeSuccessCount = var1;
   }

   public final long size() throws IOException {
      return this.cache.size();
   }

   public final void trackConditionalCacheHit$okhttp() {
      synchronized(this){}

      try {
         ++this.hitCount;
      } finally {
         ;
      }

   }

   public final void trackResponse$okhttp(CacheStrategy var1) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "cacheStrategy");
         ++this.requestCount;
         if (var1.getNetworkRequest() != null) {
            ++this.networkCount;
         } else if (var1.getCacheResponse() != null) {
            ++this.hitCount;
         }
      } finally {
         ;
      }

   }

   public final void update$okhttp(Response var1, Response var2) {
      Intrinsics.checkNotNullParameter(var1, "cached");
      Intrinsics.checkNotNullParameter(var2, "network");
      Entry var3 = new Entry(var2);
      ResponseBody var7 = var1.body();
      Objects.requireNonNull(var7, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
      DiskLruCache.Snapshot var9 = ((CacheResponseBody)var7).getSnapshot();
      DiskLruCache.Editor var8 = null;

      label42: {
         boolean var10001;
         DiskLruCache.Editor var10;
         try {
            var10 = var9.edit();
         } catch (IOException var6) {
            var10001 = false;
            break label42;
         }

         if (var10 == null) {
            return;
         }

         var8 = var10;

         try {
            var3.writeTo(var10);
         } catch (IOException var5) {
            var10001 = false;
            break label42;
         }

         var8 = var10;

         try {
            var10.commit();
            return;
         } catch (IOException var4) {
            var10001 = false;
         }
      }

      this.abortQuietly(var8);
   }

   public final Iterator<String> urls() throws IOException {
      return (Iterator)(new Iterator<String>(this) {
         private boolean canRemove;
         private final Iterator<DiskLruCache.Snapshot> delegate;
         private String nextUrl;
         final Cache this$0;

         {
            this.this$0 = var1;
            this.delegate = var1.getCache$okhttp().snapshots();
         }

         public boolean hasNext() {
            if (this.nextUrl != null) {
               return true;
            } else {
               this.canRemove = false;

               while(this.delegate.hasNext()) {
                  Closeable var1;
                  boolean var10001;
                  try {
                     var1 = (Closeable)this.delegate.next();
                  } catch (IOException var18) {
                     var10001 = false;
                     continue;
                  }

                  try {
                     this.nextUrl = Okio.buffer(((DiskLruCache.Snapshot)var1).getSource(0)).readUtf8LineStrict();
                  } catch (Throwable var17) {
                     Throwable var2 = var17;

                     try {
                        throw var2;
                     } finally {
                        try {
                           CloseableKt.closeFinally(var1, var2);
                        } catch (IOException var14) {
                           var10001 = false;
                           continue;
                        }
                     }
                  }

                  try {
                     CloseableKt.closeFinally(var1, (Throwable)null);
                     return true;
                  } catch (IOException var16) {
                     var10001 = false;
                  }
               }

               return false;
            }
         }

         public String next() {
            if (this.hasNext()) {
               String var1 = this.nextUrl;
               Intrinsics.checkNotNull(var1);
               this.nextUrl = null;
               this.canRemove = true;
               return var1;
            } else {
               throw new NoSuchElementException();
            }
         }

         public void remove() {
            if (this.canRemove) {
               this.delegate.remove();
            } else {
               throw new IllegalStateException("remove() before next()".toString());
            }
         }
      });
   }

   public final int writeAbortCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.writeAbortCount;
      } finally {
         ;
      }

      return var1;
   }

   public final int writeSuccessCount() {
      synchronized(this){}

      int var1;
      try {
         var1 = this.writeSuccessCount;
      } finally {
         ;
      }

      return var1;
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0007\u001a\u00020\rH\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"},
      d2 = {"Lokhttp3/Cache$CacheResponseBody;", "Lokhttp3/ResponseBody;", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Lokhttp3/internal/cache/DiskLruCache;", "contentType", "", "contentLength", "(Lokhttp3/internal/cache/DiskLruCache$Snapshot;Ljava/lang/String;Ljava/lang/String;)V", "bodySource", "Lokio/BufferedSource;", "getSnapshot", "()Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "", "Lokhttp3/MediaType;", "source", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class CacheResponseBody extends ResponseBody {
      private final BufferedSource bodySource;
      private final String contentLength;
      private final String contentType;
      private final DiskLruCache.Snapshot snapshot;

      public CacheResponseBody(DiskLruCache.Snapshot var1, String var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "snapshot");
         super();
         this.snapshot = var1;
         this.contentType = var2;
         this.contentLength = var3;
         this.bodySource = Okio.buffer((Source)(new ForwardingSource(var1.getSource(1), this) {
            final Source $source;
            final CacheResponseBody this$0;

            {
               this.$source = var1;
               this.this$0 = var2;
            }

            public void close() throws IOException {
               this.this$0.getSnapshot().close();
               super.close();
            }
         }));
      }

      public long contentLength() {
         String var3 = this.contentLength;
         long var1 = -1L;
         if (var3 != null) {
            var1 = Util.toLongOrDefault(var3, -1L);
         }

         return var1;
      }

      public MediaType contentType() {
         String var1 = this.contentType;
         MediaType var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = MediaType.Companion.parse(var1);
         }

         return var2;
      }

      public final DiskLruCache.Snapshot getSnapshot() {
         return this.snapshot;
      }

      public BufferedSource source() {
         return this.bodySource;
      }
   }

   @Metadata(
      d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\n\u0010\u001b\u001a\u00020\u0015*\u00020\u0017J\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d*\u00020\u0011H\u0002J\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"},
      d2 = {"Lokhttp3/Cache$Companion;", "", "()V", "ENTRY_BODY", "", "ENTRY_COUNT", "ENTRY_METADATA", "VERSION", "key", "", "url", "Lokhttp3/HttpUrl;", "readInt", "source", "Lokio/BufferedSource;", "readInt$okhttp", "varyHeaders", "Lokhttp3/Headers;", "requestHeaders", "responseHeaders", "varyMatches", "", "cachedResponse", "Lokhttp3/Response;", "cachedRequest", "newRequest", "Lokhttp3/Request;", "hasVaryAll", "varyFields", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final Set<String> varyFields(Headers var1) {
         int var3 = var1.size();
         Set var4 = null;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (StringsKt.equals("Vary", var1.name(var2), true)) {
               String var6 = var1.value(var2);
               Set var5 = var4;
               if (var4 == null) {
                  var5 = (Set)(new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE)));
               }

               Iterator var8 = StringsKt.split$default((CharSequence)var6, new char[]{','}, false, 0, 6, (Object)null).iterator();

               while(true) {
                  var4 = var5;
                  if (!var8.hasNext()) {
                     break;
                  }

                  var5.add(StringsKt.trim((CharSequence)((String)var8.next())).toString());
               }
            }
         }

         Set var7 = var4;
         if (var4 == null) {
            var7 = SetsKt.emptySet();
         }

         return var7;
      }

      private final Headers varyHeaders(Headers var1, Headers var2) {
         Set var5 = this.varyFields(var2);
         if (var5.isEmpty()) {
            return Util.EMPTY_HEADERS;
         } else {
            Headers.Builder var7 = new Headers.Builder();
            int var3 = 0;

            for(int var4 = var1.size(); var3 < var4; ++var3) {
               String var6 = var1.name(var3);
               if (var5.contains(var6)) {
                  var7.add(var6, var1.value(var3));
               }
            }

            return var7.build();
         }
      }

      public final boolean hasVaryAll(Response var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return this.varyFields(var1.headers()).contains("*");
      }

      @JvmStatic
      public final String key(HttpUrl var1) {
         Intrinsics.checkNotNullParameter(var1, "url");
         return ByteString.Companion.encodeUtf8(var1.toString()).md5().hex();
      }

      public final int readInt$okhttp(BufferedSource var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "source");

         NumberFormatException var10000;
         label43: {
            boolean var10001;
            long var3;
            String var5;
            try {
               var3 = var1.readDecimalLong();
               var5 = var1.readUtf8LineStrict();
            } catch (NumberFormatException var9) {
               var10000 = var9;
               var10001 = false;
               break label43;
            }

            if (var3 >= 0L && var3 <= 2147483647L) {
               boolean var2;
               label32: {
                  label31: {
                     try {
                        if (((CharSequence)var5).length() > 0) {
                           break label31;
                        }
                     } catch (NumberFormatException var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label43;
                     }

                     var2 = false;
                     break label32;
                  }

                  var2 = true;
               }

               if (!var2) {
                  return (int)var3;
               }
            }

            try {
               StringBuilder var11 = new StringBuilder();
               var11.append("expected an int but was \"");
               var11.append(var3);
               var11.append(var5);
               var11.append('"');
               IOException var6 = new IOException(var11.toString());
               throw var6;
            } catch (NumberFormatException var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         NumberFormatException var10 = var10000;
         throw new IOException(var10.getMessage());
      }

      public final Headers varyHeaders(Response var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Response var2 = var1.networkResponse();
         Intrinsics.checkNotNull(var2);
         return this.varyHeaders(var2.request().headers(), var1.headers());
      }

      public final boolean varyMatches(Response var1, Headers var2, Request var3) {
         Intrinsics.checkNotNullParameter(var1, "cachedResponse");
         Intrinsics.checkNotNullParameter(var2, "cachedRequest");
         Intrinsics.checkNotNullParameter(var3, "newRequest");
         Iterable var7 = (Iterable)this.varyFields(var1.headers());
         boolean var4 = var7 instanceof Collection;
         boolean var5 = true;
         if (var4 && ((Collection)var7).isEmpty()) {
            var4 = var5;
         } else {
            Iterator var6 = var7.iterator();

            while(true) {
               var4 = var5;
               if (!var6.hasNext()) {
                  break;
               }

               String var8 = (String)var6.next();
               if (Intrinsics.areEqual(var2.values(var8), var3.headers(var8)) ^ true) {
                  var4 = false;
                  break;
               }
            }
         }

         return var4;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#H\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\n\u0010$\u001a\u00060%R\u00020&J\u001e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0012\u0010,\u001a\u00020(2\n\u0010-\u001a\u00060.R\u00020&R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"},
      d2 = {"Lokhttp3/Cache$Entry;", "", "rawSource", "Lokio/Source;", "(Lokio/Source;)V", "response", "Lokhttp3/Response;", "(Lokhttp3/Response;)V", "code", "", "handshake", "Lokhttp3/Handshake;", "isHttps", "", "()Z", "message", "", "protocol", "Lokhttp3/Protocol;", "receivedResponseMillis", "", "requestMethod", "responseHeaders", "Lokhttp3/Headers;", "sentRequestMillis", "url", "Lokhttp3/HttpUrl;", "varyHeaders", "matches", "request", "Lokhttp3/Request;", "readCertificateList", "", "Ljava/security/cert/Certificate;", "source", "Lokio/BufferedSource;", "snapshot", "Lokhttp3/internal/cache/DiskLruCache$Snapshot;", "Lokhttp3/internal/cache/DiskLruCache;", "writeCertList", "", "sink", "Lokio/BufferedSink;", "certificates", "writeTo", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Companion", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class Entry {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      private static final String RECEIVED_MILLIS;
      private static final String SENT_MILLIS;
      private final int code;
      private final Handshake handshake;
      private final String message;
      private final Protocol protocol;
      private final long receivedResponseMillis;
      private final String requestMethod;
      private final Headers responseHeaders;
      private final long sentRequestMillis;
      private final HttpUrl url;
      private final Headers varyHeaders;

      static {
         SENT_MILLIS = Intrinsics.stringPlus(Platform.Companion.get().getPrefix(), "-Sent-Millis");
         RECEIVED_MILLIS = Intrinsics.stringPlus(Platform.Companion.get().getPrefix(), "-Received-Millis");
      }

      public Entry(Response var1) {
         Intrinsics.checkNotNullParameter(var1, "response");
         super();
         this.url = var1.request().url();
         this.varyHeaders = Cache.Companion.varyHeaders(var1);
         this.requestMethod = var1.request().method();
         this.protocol = var1.protocol();
         this.code = var1.code();
         this.message = var1.message();
         this.responseHeaders = var1.headers();
         this.handshake = var1.handshake();
         this.sentRequestMillis = var1.sentRequestAtMillis();
         this.receivedResponseMillis = var1.receivedResponseAtMillis();
      }

      public Entry(Source var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "rawSource");
         super();
         Closeable var9 = (Closeable)var1;

         Throwable var10000;
         label2941: {
            BufferedSource var395;
            HttpUrl var11;
            String var401;
            boolean var10001;
            try {
               Source var10 = (Source)var9;
               var395 = Okio.buffer(var1);
               var401 = var395.readUtf8LineStrict();
               var11 = HttpUrl.Companion.parse(var401);
            } catch (Throwable var394) {
               var10000 = var394;
               var10001 = false;
               break label2941;
            }

            IOException var397;
            if (var11 != null) {
               label2945: {
                  int var4;
                  Headers.Builder var402;
                  try {
                     this.url = var11;
                     this.requestMethod = var395.readUtf8LineStrict();
                     var402 = new Headers.Builder();
                     var4 = Cache.Companion.readInt$okhttp(var395);
                  } catch (Throwable var392) {
                     var10000 = var392;
                     var10001 = false;
                     break label2945;
                  }

                  boolean var3 = false;
                  int var2 = 0;

                  while(var2 < var4) {
                     ++var2;

                     try {
                        var402.addLenient$okhttp(var395.readUtf8LineStrict());
                     } catch (Throwable var391) {
                        var10000 = var391;
                        var10001 = false;
                        break label2945;
                     }
                  }

                  try {
                     this.varyHeaders = var402.build();
                     StatusLine var403 = StatusLine.Companion.parse(var395.readUtf8LineStrict());
                     this.protocol = var403.protocol;
                     this.code = var403.code;
                     this.message = var403.message;
                     var402 = new Headers.Builder();
                     var4 = Cache.Companion.readInt$okhttp(var395);
                  } catch (Throwable var390) {
                     var10000 = var390;
                     var10001 = false;
                     break label2945;
                  }

                  var2 = 0;

                  while(var2 < var4) {
                     ++var2;

                     try {
                        var402.addLenient$okhttp(var395.readUtf8LineStrict());
                     } catch (Throwable var389) {
                        var10000 = var389;
                        var10001 = false;
                        break label2945;
                     }
                  }

                  String var14;
                  String var404;
                  try {
                     String var13 = SENT_MILLIS;
                     var404 = var402.get(var13);
                     String var12 = RECEIVED_MILLIS;
                     var14 = var402.get(var12);
                     var402.removeAll(var13);
                     var402.removeAll(var12);
                  } catch (Throwable var388) {
                     var10000 = var388;
                     var10001 = false;
                     break label2945;
                  }

                  long var7 = 0L;
                  long var5;
                  if (var404 == null) {
                     var5 = 0L;
                  } else {
                     try {
                        var5 = Long.parseLong(var404);
                     } catch (Throwable var387) {
                        var10000 = var387;
                        var10001 = false;
                        break label2945;
                     }
                  }

                  try {
                     this.sentRequestMillis = var5;
                  } catch (Throwable var386) {
                     var10000 = var386;
                     var10001 = false;
                     break label2945;
                  }

                  if (var14 == null) {
                     var5 = var7;
                  } else {
                     try {
                        var5 = Long.parseLong(var14);
                     } catch (Throwable var385) {
                        var10000 = var385;
                        var10001 = false;
                        break label2945;
                     }
                  }

                  label2896: {
                     label2948: {
                        try {
                           this.receivedResponseMillis = var5;
                           this.responseHeaders = var402.build();
                           if (!this.isHttps()) {
                              break label2948;
                           }

                           var401 = var395.readUtf8LineStrict();
                        } catch (Throwable var384) {
                           var10000 = var384;
                           var10001 = false;
                           break label2945;
                        }

                        boolean var400 = var3;

                        label2887: {
                           try {
                              if (((CharSequence)var401).length() <= 0) {
                                 break label2887;
                              }
                           } catch (Throwable var383) {
                              var10000 = var383;
                              var10001 = false;
                              break label2945;
                           }

                           var400 = true;
                        }

                        if (var400) {
                           try {
                              StringBuilder var406 = new StringBuilder();
                              var406.append("expected \"\" but was \"");
                              var406.append(var401);
                              var406.append('"');
                              var397 = new IOException(var406.toString());
                              throw var397;
                           } catch (Throwable var377) {
                              var10000 = var377;
                              var10001 = false;
                              break label2945;
                           }
                        }

                        TlsVersion var396;
                        List var405;
                        CipherSuite var407;
                        List var408;
                        label2881: {
                           try {
                              var401 = var395.readUtf8LineStrict();
                              var407 = CipherSuite.Companion.forJavaName(var401);
                              var405 = this.readCertificateList(var395);
                              var408 = this.readCertificateList(var395);
                              if (!var395.exhausted()) {
                                 var396 = TlsVersion.Companion.forJavaName(var395.readUtf8LineStrict());
                                 break label2881;
                              }
                           } catch (Throwable var382) {
                              var10000 = var382;
                              var10001 = false;
                              break label2945;
                           }

                           try {
                              var396 = TlsVersion.SSL_3_0;
                           } catch (Throwable var381) {
                              var10000 = var381;
                              var10001 = false;
                              break label2945;
                           }
                        }

                        try {
                           this.handshake = Handshake.Companion.get(var396, var407, var405, var408);
                           break label2896;
                        } catch (Throwable var380) {
                           var10000 = var380;
                           var10001 = false;
                           break label2945;
                        }
                     }

                     try {
                        this.handshake = null;
                     } catch (Throwable var379) {
                        var10000 = var379;
                        var10001 = false;
                        break label2945;
                     }
                  }

                  try {
                     Unit var398 = Unit.INSTANCE;
                  } catch (Throwable var378) {
                     var10000 = var378;
                     var10001 = false;
                     break label2945;
                  }

                  CloseableKt.closeFinally(var9, (Throwable)null);
                  return;
               }
            } else {
               label2937:
               try {
                  var397 = new IOException(Intrinsics.stringPlus("Cache corruption for ", var401));
                  Platform.Companion.get().log("cache corruption", 5, (Throwable)var397);
                  throw (Throwable)var397;
               } catch (Throwable var393) {
                  var10000 = var393;
                  var10001 = false;
                  break label2937;
               }
            }
         }

         Throwable var399 = var10000;

         try {
            throw var399;
         } finally {
            CloseableKt.closeFinally(var9, var399);
         }
      }

      private final boolean isHttps() {
         return Intrinsics.areEqual(this.url.scheme(), "https");
      }

      private final List<Certificate> readCertificateList(BufferedSource var1) throws IOException {
         int var3 = Cache.Companion.readInt$okhttp(var1);
         if (var3 == -1) {
            return CollectionsKt.emptyList();
         } else {
            CertificateException var10000;
            label41: {
               ArrayList var4;
               CertificateFactory var5;
               boolean var10001;
               try {
                  var5 = CertificateFactory.getInstance("X.509");
                  var4 = new ArrayList(var3);
               } catch (CertificateException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label41;
               }

               int var2 = 0;

               while(var2 < var3) {
                  ++var2;

                  try {
                     String var7 = var1.readUtf8LineStrict();
                     Buffer var6 = new Buffer();
                     ByteString var13 = ByteString.Companion.decodeBase64(var7);
                     Intrinsics.checkNotNull(var13);
                     var6.write(var13);
                     var4.add(var5.generateCertificate(var6.inputStream()));
                  } catch (CertificateException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label41;
                  }
               }

               try {
                  List var12 = (List)var4;
                  return var12;
               } catch (CertificateException var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }

            CertificateException var11 = var10000;
            throw new IOException(var11.getMessage());
         }
      }

      private final void writeCertList(BufferedSink param1, List<? extends Certificate> param2) throws IOException {
         // $FF: Couldn't be decompiled
      }

      public final boolean matches(Request var1, Response var2) {
         Intrinsics.checkNotNullParameter(var1, "request");
         Intrinsics.checkNotNullParameter(var2, "response");
         boolean var3;
         if (Intrinsics.areEqual(this.url, var1.url()) && Intrinsics.areEqual(this.requestMethod, var1.method()) && Cache.Companion.varyMatches(var2, this.varyHeaders, var1)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public final Response response(DiskLruCache.Snapshot var1) {
         Intrinsics.checkNotNullParameter(var1, "snapshot");
         String var3 = this.responseHeaders.get("Content-Type");
         String var4 = this.responseHeaders.get("Content-Length");
         Request var2 = (new Request.Builder()).url(this.url).method(this.requestMethod, (RequestBody)null).headers(this.varyHeaders).build();
         return (new Response.Builder()).request(var2).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body((ResponseBody)(new CacheResponseBody(var1, var3, var4))).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
      }

      public final void writeTo(DiskLruCache.Editor var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "editor");
         byte var3 = 0;
         Closeable var63 = (Closeable)Okio.buffer(var1.newSink(0));

         label565: {
            Throwable var10000;
            label566: {
               int var4;
               BufferedSink var5;
               boolean var10001;
               try {
                  var5 = (BufferedSink)var63;
                  var5.writeUtf8(this.url.toString()).writeByte(10);
                  var5.writeUtf8(this.requestMethod).writeByte(10);
                  var5.writeDecimalLong((long)this.varyHeaders.size()).writeByte(10);
                  var4 = this.varyHeaders.size();
               } catch (Throwable var62) {
                  var10000 = var62;
                  var10001 = false;
                  break label566;
               }

               int var2;
               for(var2 = 0; var2 < var4; ++var2) {
                  try {
                     var5.writeUtf8(this.varyHeaders.name(var2)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(var2)).writeByte(10);
                  } catch (Throwable var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label566;
                  }
               }

               try {
                  StatusLine var6 = new StatusLine(this.protocol, this.code, this.message);
                  var5.writeUtf8(var6.toString()).writeByte(10);
                  var5.writeDecimalLong((long)(this.responseHeaders.size() + 2)).writeByte(10);
                  var4 = this.responseHeaders.size();
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label566;
               }

               for(var2 = var3; var2 < var4; ++var2) {
                  try {
                     var5.writeUtf8(this.responseHeaders.name(var2)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(var2)).writeByte(10);
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label566;
                  }
               }

               try {
                  var5.writeUtf8(SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);
                  var5.writeUtf8(RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);
                  if (this.isHttps()) {
                     var5.writeByte(10);
                     Handshake var65 = this.handshake;
                     Intrinsics.checkNotNull(var65);
                     var5.writeUtf8(var65.cipherSuite().javaName()).writeByte(10);
                     this.writeCertList(var5, this.handshake.peerCertificates());
                     this.writeCertList(var5, this.handshake.localCertificates());
                     var5.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
                  }
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label566;
               }

               label533:
               try {
                  Unit var64 = Unit.INSTANCE;
                  break label565;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label533;
               }
            }

            Throwable var66 = var10000;

            try {
               throw var66;
            } finally {
               CloseableKt.closeFinally(var63, var66);
            }
         }

         CloseableKt.closeFinally(var63, (Throwable)null);
      }

      @Metadata(
         d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"},
         d2 = {"Lokhttp3/Cache$Entry$Companion;", "", "()V", "RECEIVED_MILLIS", "", "SENT_MILLIS", "okhttp"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class Companion {
         private Companion() {
         }

         // $FF: synthetic method
         public Companion(DefaultConstructorMarker var1) {
            this();
         }
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u0002\u001a\u00060\u0003R\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lokhttp3/Cache$RealCacheRequest;", "Lokhttp3/internal/cache/CacheRequest;", "editor", "Lokhttp3/internal/cache/DiskLruCache$Editor;", "Lokhttp3/internal/cache/DiskLruCache;", "(Lokhttp3/Cache;Lokhttp3/internal/cache/DiskLruCache$Editor;)V", "body", "Lokio/Sink;", "cacheOut", "done", "", "getDone", "()Z", "setDone", "(Z)V", "abort", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class RealCacheRequest implements CacheRequest {
      private final Sink body;
      private final Sink cacheOut;
      private boolean done;
      private final DiskLruCache.Editor editor;
      final Cache this$0;

      public RealCacheRequest(Cache var1, DiskLruCache.Editor var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "editor");
         this.this$0 = var1;
         super();
         this.editor = var2;
         Sink var3 = var2.newSink(1);
         this.cacheOut = var3;
         this.body = (Sink)(new ForwardingSink(var1, this, var3) {
            final Cache this$0;
            final RealCacheRequest this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public void close() throws IOException {
               Cache var2 = this.this$0;
               RealCacheRequest var3 = this.this$1;
               synchronized(var2){}

               Throwable var10000;
               label78: {
                  boolean var1;
                  boolean var10001;
                  try {
                     var1 = var3.getDone();
                  } catch (Throwable var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label78;
                  }

                  if (var1) {
                     return;
                  }

                  try {
                     var3.setDone(true);
                     var2.setWriteSuccessCount$okhttp(var2.getWriteSuccessCount$okhttp() + 1);
                  } catch (Throwable var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label78;
                  }

                  super.close();
                  this.this$1.editor.commit();
                  return;
               }

               Throwable var10 = var10000;
               throw var10;
            }
         });
      }

      public void abort() {
         Cache var3 = this.this$0;
         synchronized(var3){}

         Throwable var10000;
         label97: {
            boolean var1;
            boolean var10001;
            try {
               var1 = this.getDone();
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label97;
            }

            if (var1) {
               return;
            }

            try {
               this.setDone(true);
               var3.setWriteAbortCount$okhttp(var3.getWriteAbortCount$okhttp() + 1);
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label97;
            }

            Util.closeQuietly((Closeable)this.cacheOut);

            try {
               this.editor.abort();
            } catch (IOException var10) {
            }

            return;
         }

         Throwable var2 = var10000;
         throw var2;
      }

      public Sink body() {
         return this.body;
      }

      public final boolean getDone() {
         return this.done;
      }

      public final void setDone(boolean var1) {
         this.done = var1;
      }
   }
}
