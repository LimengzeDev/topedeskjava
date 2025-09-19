package io.netty.handler.codec.http.multipart;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpRequest;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DefaultHttpDataFactory implements HttpDataFactory {
   public static final long MAXSIZE = -1L;
   public static final long MINSIZE = 16384L;
   private Charset charset;
   private final boolean checkSize;
   private long maxSize;
   private long minSize;
   private final Map<HttpRequest, List<HttpData>> requestFileDeleteMap;
   private final boolean useDisk;

   public DefaultHttpDataFactory() {
      this.maxSize = -1L;
      this.charset = HttpConstants.DEFAULT_CHARSET;
      this.requestFileDeleteMap = Collections.synchronizedMap(new IdentityHashMap());
      this.useDisk = false;
      this.checkSize = true;
      this.minSize = 16384L;
   }

   public DefaultHttpDataFactory(long var1) {
      this.maxSize = -1L;
      this.charset = HttpConstants.DEFAULT_CHARSET;
      this.requestFileDeleteMap = Collections.synchronizedMap(new IdentityHashMap());
      this.useDisk = false;
      this.checkSize = true;
      this.minSize = var1;
   }

   public DefaultHttpDataFactory(long var1, Charset var3) {
      this(var1);
      this.charset = var3;
   }

   public DefaultHttpDataFactory(Charset var1) {
      this();
      this.charset = var1;
   }

   public DefaultHttpDataFactory(boolean var1) {
      this.maxSize = -1L;
      this.charset = HttpConstants.DEFAULT_CHARSET;
      this.requestFileDeleteMap = Collections.synchronizedMap(new IdentityHashMap());
      this.useDisk = var1;
      this.checkSize = false;
   }

   public DefaultHttpDataFactory(boolean var1, Charset var2) {
      this(var1);
      this.charset = var2;
   }

   private static void checkHttpDataSize(HttpData var0) {
      try {
         var0.checkSize(var0.length());
      } catch (IOException var1) {
         throw new IllegalArgumentException("Attribute bigger than maxSize allowed");
      }
   }

   private List<HttpData> getList(HttpRequest var1) {
      List var3 = (List)this.requestFileDeleteMap.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = new ArrayList();
         this.requestFileDeleteMap.put(var1, var2);
      }

      return (List)var2;
   }

   public void cleanAllHttpData() {
      Iterator var1 = this.requestFileDeleteMap.entrySet().iterator();

      while(var1.hasNext()) {
         Iterator var2 = ((List)((Map.Entry)var1.next()).getValue()).iterator();

         while(var2.hasNext()) {
            ((HttpData)var2.next()).release();
         }

         var1.remove();
      }

   }

   public void cleanAllHttpDatas() {
      this.cleanAllHttpData();
   }

   public void cleanRequestHttpData(HttpRequest var1) {
      List var2 = (List)this.requestFileDeleteMap.remove(var1);
      if (var2 != null) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ((HttpData)var3.next()).release();
         }
      }

   }

   public void cleanRequestHttpDatas(HttpRequest var1) {
      this.cleanRequestHttpData(var1);
   }

   public Attribute createAttribute(HttpRequest var1, String var2) {
      if (this.useDisk) {
         DiskAttribute var5 = new DiskAttribute(var2, this.charset);
         var5.setMaxSize(this.maxSize);
         this.getList(var1).add(var5);
         return var5;
      } else if (this.checkSize) {
         MixedAttribute var4 = new MixedAttribute(var2, this.minSize, this.charset);
         var4.setMaxSize(this.maxSize);
         this.getList(var1).add(var4);
         return var4;
      } else {
         MemoryAttribute var3 = new MemoryAttribute(var2);
         var3.setMaxSize(this.maxSize);
         return var3;
      }
   }

   public Attribute createAttribute(HttpRequest var1, String var2, long var3) {
      if (this.useDisk) {
         DiskAttribute var7 = new DiskAttribute(var2, var3, this.charset);
         var7.setMaxSize(this.maxSize);
         this.getList(var1).add(var7);
         return var7;
      } else if (this.checkSize) {
         MixedAttribute var6 = new MixedAttribute(var2, var3, this.minSize, this.charset);
         var6.setMaxSize(this.maxSize);
         this.getList(var1).add(var6);
         return var6;
      } else {
         MemoryAttribute var5 = new MemoryAttribute(var2, var3);
         var5.setMaxSize(this.maxSize);
         return var5;
      }
   }

   public Attribute createAttribute(HttpRequest var1, String var2, String var3) {
      if (this.useDisk) {
         Object var9;
         label22: {
            DiskAttribute var4;
            try {
               var4 = new DiskAttribute(var2, var3, this.charset);
               var4.setMaxSize(this.maxSize);
            } catch (IOException var6) {
               var9 = new MixedAttribute(var2, var3, this.minSize, this.charset);
               ((Attribute)var9).setMaxSize(this.maxSize);
               break label22;
            }

            var9 = var4;
         }

         checkHttpDataSize((HttpData)var9);
         this.getList(var1).add(var9);
         return (Attribute)var9;
      } else if (this.checkSize) {
         MixedAttribute var8 = new MixedAttribute(var2, var3, this.minSize, this.charset);
         var8.setMaxSize(this.maxSize);
         checkHttpDataSize(var8);
         this.getList(var1).add(var8);
         return var8;
      } else {
         try {
            MemoryAttribute var7 = new MemoryAttribute(var2, var3, this.charset);
            var7.setMaxSize(this.maxSize);
            checkHttpDataSize(var7);
            return var7;
         } catch (IOException var5) {
            throw new IllegalArgumentException(var5);
         }
      }
   }

   public FileUpload createFileUpload(HttpRequest var1, String var2, String var3, String var4, String var5, Charset var6, long var7) {
      if (this.useDisk) {
         DiskFileUpload var11 = new DiskFileUpload(var2, var3, var4, var5, var6, var7);
         var11.setMaxSize(this.maxSize);
         checkHttpDataSize(var11);
         this.getList(var1).add(var11);
         return var11;
      } else if (this.checkSize) {
         MixedFileUpload var10 = new MixedFileUpload(var2, var3, var4, var5, var6, var7, this.minSize);
         var10.setMaxSize(this.maxSize);
         checkHttpDataSize(var10);
         this.getList(var1).add(var10);
         return var10;
      } else {
         MemoryFileUpload var9 = new MemoryFileUpload(var2, var3, var4, var5, var6, var7);
         var9.setMaxSize(this.maxSize);
         checkHttpDataSize(var9);
         return var9;
      }
   }

   public void removeHttpDataFromClean(HttpRequest var1, InterfaceHttpData var2) {
      if (var2 instanceof HttpData) {
         List var3 = (List)this.requestFileDeleteMap.get(var1);
         if (var3 != null) {
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
               if ((HttpData)var4.next() == var2) {
                  var4.remove();
                  if (var3.isEmpty()) {
                     this.requestFileDeleteMap.remove(var1);
                  }
                  break;
               }
            }

         }
      }
   }

   public void setMaxLimit(long var1) {
      this.maxSize = var1;
   }
}
