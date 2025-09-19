package ren.yale.android.cachewebviewlib.config;

import android.text.TextUtils;
import java.util.HashSet;

public class CacheExtensionConfig {
   private static HashSet NO_CACH = new HashSet() {
      {
         this.add("mp4");
         this.add("mp3");
         this.add("ogg");
         this.add("avi");
         this.add("wmv");
         this.add("flv");
         this.add("rmvb");
         this.add("3gp");
      }
   };
   private static HashSet STATIC = new HashSet() {
      {
         this.add("html");
         this.add("htm");
         this.add("js");
         this.add("ico");
         this.add("css");
         this.add("png");
         this.add("jpg");
         this.add("jpeg");
         this.add("gif");
         this.add("bmp");
         this.add("ttf");
         this.add("woff");
         this.add("woff2");
         this.add("otf");
         this.add("eot");
         this.add("svg");
         this.add("xml");
         this.add("swf");
         this.add("txt");
         this.add("text");
         this.add("conf");
         this.add("webp");
      }
   };
   private HashSet no_cache;
   private HashSet statics;

   public CacheExtensionConfig() {
      this.statics = new HashSet(STATIC);
      this.no_cache = new HashSet(NO_CACH);
   }

   private static void add(HashSet var0, String var1) {
      if (!TextUtils.isEmpty(var1)) {
         var0.add(var1.replace(".", "").toLowerCase().trim());
      }
   }

   public static void addGlobalExtension(String var0) {
      add(STATIC, var0);
   }

   private static void remove(HashSet var0, String var1) {
      if (!TextUtils.isEmpty(var1)) {
         var0.remove(var1.replace(".", "").toLowerCase().trim());
      }
   }

   public static void removeGlobalExtension(String var0) {
      remove(STATIC, var0);
   }

   public CacheExtensionConfig addExtension(String var1) {
      add(this.statics, var1);
      return this;
   }

   public boolean canCache(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return false;
      } else {
         var1 = var1.toLowerCase().trim();
         return STATIC.contains(var1) ? true : this.statics.contains(var1);
      }
   }

   public void clearAll() {
      this.clearDiskExtension();
   }

   public void clearDiskExtension() {
      this.statics.clear();
   }

   public boolean isHtml(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return false;
      } else {
         return var1.toLowerCase().contains("html") || var1.toLowerCase().contains("htm");
      }
   }

   public boolean isMedia(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return false;
      } else {
         return NO_CACH.contains(var1) ? true : this.no_cache.contains(var1.toLowerCase().trim());
      }
   }

   public CacheExtensionConfig removeExtension(String var1) {
      remove(this.statics, var1);
      return this;
   }
}
