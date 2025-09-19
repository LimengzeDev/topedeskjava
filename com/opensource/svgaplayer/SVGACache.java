package com.opensource.svgaplayer;

import android.content.Context;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u0010\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0018\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/opensource/svgaplayer/SVGACache;", "", "()V", "cacheDir", "", "type", "Lcom/opensource/svgaplayer/SVGACache$Type;", "buildAudioFile", "Ljava/io/File;", "audio", "buildCacheDir", "cacheKey", "buildCacheKey", "url", "Ljava/net/URL;", "str", "buildSvgaFile", "isCached", "", "isDefaultCache", "isInitialized", "onCreate", "", "context", "Landroid/content/Context;", "Type", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGACache {
   public static final SVGACache INSTANCE = new SVGACache();
   private static String cacheDir;
   private static Type type;

   static {
      type = SVGACache.Type.DEFAULT;
      cacheDir = "/";
   }

   private SVGACache() {
   }

   public final File buildAudioFile(String var1) {
      Intrinsics.checkNotNullParameter(var1, "audio");
      StringBuilder var2 = new StringBuilder();
      var2.append(cacheDir);
      var2.append(var1);
      var2.append(".mp3");
      return new File(var2.toString());
   }

   public final File buildCacheDir(String var1) {
      Intrinsics.checkNotNullParameter(var1, "cacheKey");
      StringBuilder var2 = new StringBuilder();
      var2.append(cacheDir);
      var2.append(var1);
      var2.append('/');
      return new File(var2.toString());
   }

   public final String buildCacheKey(String var1) {
      Intrinsics.checkNotNullParameter(var1, "str");
      MessageDigest var5 = MessageDigest.getInstance("MD5");
      Charset var6 = Charset.forName("UTF-8");
      Intrinsics.checkNotNullExpressionValue(var6, "forName(charsetName)");
      byte[] var7 = var1.getBytes(var6);
      Intrinsics.checkNotNullExpressionValue(var7, "this as java.lang.String).getBytes(charset)");
      var5.update(var7);
      byte[] var9 = var5.digest();
      Intrinsics.checkNotNullExpressionValue(var9, "digest");
      int var4 = var9.length;
      var1 = "";

      for(int var3 = 0; var3 < var4; ++var3) {
         byte var2 = var9[var3];
         StringBuilder var10 = new StringBuilder();
         var10.append(var1);
         StringCompanionObject var8 = StringCompanionObject.INSTANCE;
         var1 = String.format("%02x", Arrays.copyOf(new Object[]{var2}, 1));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         var10.append(var1);
         var1 = var10.toString();
      }

      return var1;
   }

   public final String buildCacheKey(URL var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      String var2 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var2, "url.toString()");
      return this.buildCacheKey(var2);
   }

   public final File buildSvgaFile(String var1) {
      Intrinsics.checkNotNullParameter(var1, "cacheKey");
      StringBuilder var2 = new StringBuilder();
      var2.append(cacheDir);
      var2.append(var1);
      var2.append(".svga");
      return new File(var2.toString());
   }

   public final boolean isCached(String var1) {
      Intrinsics.checkNotNullParameter(var1, "cacheKey");
      File var2;
      if (this.isDefaultCache()) {
         var2 = this.buildCacheDir(var1);
      } else {
         var2 = this.buildSvgaFile(var1);
      }

      return var2.exists();
   }

   public final boolean isDefaultCache() {
      boolean var1;
      if (type == SVGACache.Type.DEFAULT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isInitialized() {
      return Intrinsics.areEqual("/", cacheDir) ^ true;
   }

   public final void onCreate(Context var1) {
      this.onCreate(var1, SVGACache.Type.DEFAULT);
   }

   public final void onCreate(Context var1, Type var2) {
      Intrinsics.checkNotNullParameter(var2, "type");
      if (!this.isInitialized()) {
         if (var1 != null) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1.getCacheDir().getAbsolutePath());
            var3.append("/svga/");
            cacheDir = var3.toString();
            File var4 = new File(cacheDir);
            if (!(var4.exists() ^ true)) {
               var4 = null;
            }

            if (var4 != null) {
               var4.mkdirs();
            }

            type = var2;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"},
      d2 = {"Lcom/opensource/svgaplayer/SVGACache$Type;", "", "(Ljava/lang/String;I)V", "DEFAULT", "FILE", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum Type {
      private static final Type[] $VALUES = $values();
      DEFAULT,
      FILE;

      // $FF: synthetic method
      private static final Type[] $values() {
         return new Type[]{DEFAULT, FILE};
      }
   }
}
