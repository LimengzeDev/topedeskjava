package com.arthenica.ffmpegkit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Packages {
   private static final List<String> supportedExternalLibraries;

   static {
      ArrayList var0 = new ArrayList();
      supportedExternalLibraries = var0;
      var0.add("dav1d");
      var0.add("fontconfig");
      var0.add("freetype");
      var0.add("fribidi");
      var0.add("gmp");
      var0.add("gnutls");
      var0.add("kvazaar");
      var0.add("mp3lame");
      var0.add("libass");
      var0.add("iconv");
      var0.add("libilbc");
      var0.add("libtheora");
      var0.add("libvidstab");
      var0.add("libvorbis");
      var0.add("libvpx");
      var0.add("libwebp");
      var0.add("libxml2");
      var0.add("opencore-amr");
      var0.add("openh264");
      var0.add("openssl");
      var0.add("opus");
      var0.add("rubberband");
      var0.add("sdl2");
      var0.add("shine");
      var0.add("snappy");
      var0.add("soxr");
      var0.add("speex");
      var0.add("srt");
      var0.add("tesseract");
      var0.add("twolame");
      var0.add("x264");
      var0.add("x265");
      var0.add("xvid");
      var0.add("zimg");
   }

   public static List<String> getExternalLibraries() {
      String var0 = AbiDetect.getNativeBuildConf();
      ArrayList var1 = new ArrayList();
      Iterator var3 = supportedExternalLibraries.iterator();

      while(true) {
         String var2;
         StringBuilder var4;
         do {
            if (!var3.hasNext()) {
               Collections.sort(var1);
               return var1;
            }

            var2 = (String)var3.next();
            var4 = new StringBuilder();
            var4.append("enable-");
            var4.append(var2);
            if (var0.contains(var4.toString())) {
               break;
            }

            var4 = new StringBuilder();
            var4.append("enable-lib");
            var4.append(var2);
         } while(!var0.contains(var4.toString()));

         var1.add(var2);
      }
   }

   public static String getPackageName() {
      boolean var0;
      boolean var1;
      boolean var2;
      boolean var3;
      boolean var4;
      boolean var5;
      boolean var6;
      List var12;
      label286: {
         var12 = getExternalLibraries();
         boolean var8 = var12.contains("speex");
         boolean var10 = var12.contains("fribidi");
         boolean var9 = var12.contains("gnutls");
         boolean var11 = var12.contains("xvid");
         var4 = true;
         var6 = false;
         var5 = false;
         if (var8 && var10) {
            if (var11) {
               var0 = false;
               var1 = false;
               var2 = false;
               var3 = false;
            } else {
               var0 = false;
               var1 = false;
               var2 = false;
               var3 = false;
               var4 = false;
               var5 = true;
            }
         } else {
            label252: {
               label251: {
                  if (var8) {
                     var0 = false;
                     var1 = true;
                  } else if (var10) {
                     var0 = true;
                     var1 = false;
                  } else {
                     if (var11) {
                        if (!var9) {
                           var0 = false;
                           var1 = false;
                           var2 = false;
                           var3 = false;
                           var4 = false;
                           boolean var7 = true;
                           var5 = var6;
                           var6 = var7;
                           break label286;
                        }

                        var0 = false;
                        var1 = false;
                        var2 = true;
                        break label251;
                     }

                     var3 = false;
                     var0 = false;
                     var2 = false;
                     var1 = false;
                     if (var9) {
                        var6 = false;
                        var4 = true;
                        var0 = var3;
                        var1 = var2;
                        var2 = var6;
                        var3 = var4;
                        break label252;
                     }
                  }

                  var2 = false;
               }

               var3 = false;
            }

            var4 = false;
         }

         var6 = false;
      }

      if (var4) {
         return var12.contains("dav1d") && var12.contains("fontconfig") && var12.contains("freetype") && var12.contains("fribidi") && var12.contains("gmp") && var12.contains("gnutls") && var12.contains("kvazaar") && var12.contains("mp3lame") && var12.contains("libass") && var12.contains("iconv") && var12.contains("libilbc") && var12.contains("libtheora") && var12.contains("libvidstab") && var12.contains("libvorbis") && var12.contains("libvpx") && var12.contains("libwebp") && var12.contains("libxml2") && var12.contains("opencore-amr") && var12.contains("opus") && var12.contains("shine") && var12.contains("snappy") && var12.contains("soxr") && var12.contains("speex") && var12.contains("twolame") && var12.contains("x264") && var12.contains("x265") && var12.contains("xvid") && var12.contains("zimg") ? "full-gpl" : "custom";
      } else if (var5) {
         return var12.contains("dav1d") && var12.contains("fontconfig") && var12.contains("freetype") && var12.contains("fribidi") && var12.contains("gmp") && var12.contains("gnutls") && var12.contains("kvazaar") && var12.contains("mp3lame") && var12.contains("libass") && var12.contains("iconv") && var12.contains("libilbc") && var12.contains("libtheora") && var12.contains("libvorbis") && var12.contains("libvpx") && var12.contains("libwebp") && var12.contains("libxml2") && var12.contains("opencore-amr") && var12.contains("opus") && var12.contains("shine") && var12.contains("snappy") && var12.contains("soxr") && var12.contains("speex") && var12.contains("twolame") && var12.contains("zimg") ? "full" : "custom";
      } else if (var0) {
         return var12.contains("dav1d") && var12.contains("fontconfig") && var12.contains("freetype") && var12.contains("fribidi") && var12.contains("kvazaar") && var12.contains("libass") && var12.contains("iconv") && var12.contains("libtheora") && var12.contains("libvpx") && var12.contains("libwebp") && var12.contains("snappy") && var12.contains("zimg") ? "video" : "custom";
      } else if (var1) {
         return var12.contains("mp3lame") && var12.contains("libilbc") && var12.contains("libvorbis") && var12.contains("opencore-amr") && var12.contains("opus") && var12.contains("shine") && var12.contains("soxr") && var12.contains("speex") && var12.contains("twolame") ? "audio" : "custom";
      } else if (var2) {
         return var12.contains("gmp") && var12.contains("gnutls") && var12.contains("libvidstab") && var12.contains("x264") && var12.contains("x265") && var12.contains("xvid") ? "https-gpl" : "custom";
      } else if (var3) {
         return var12.contains("gmp") && var12.contains("gnutls") ? "https" : "custom";
      } else if (var6) {
         return var12.contains("libvidstab") && var12.contains("x264") && var12.contains("x265") && var12.contains("xvid") ? "min-gpl" : "custom";
      } else {
         return var12.size() == 0 ? "min" : "custom";
      }
   }
}
