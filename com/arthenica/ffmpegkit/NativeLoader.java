package com.arthenica.ffmpegkit;

import android.os.Build;
import android.os.Build.VERSION;
import com.arthenica.smartexception.java.Exceptions;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NativeLoader {
   static final String[] FFMPEG_LIBRARIES = new String[]{"avutil", "swscale", "swresample", "avcodec", "avformat", "avfilter", "avdevice"};
   static final String[] LIBRARIES_LINKED_WITH_CXX = new String[]{"chromaprint", "openh264", "rubberband", "snappy", "srt", "tesseract", "x265", "zimg", "libilbc"};

   static void enableRedirection() {
      if (isTestModeDisabled()) {
         FFmpegKitConfig.enableRedirection();
      }

   }

   static String getDeviceDebugInformation() {
      StringBuilder var0 = new StringBuilder();
      var0.append("brand: ");
      var0.append(Build.BRAND);
      var0.append(", model: ");
      var0.append(Build.MODEL);
      var0.append(", device: ");
      var0.append(Build.DEVICE);
      var0.append(", api level: ");
      var0.append(VERSION.SDK_INT);
      if (VERSION.SDK_INT >= 21) {
         var0.append(", abis: ");
         var0.append(FFmpegKitConfig.argumentsToString(Build.SUPPORTED_ABIS));
         var0.append(", 32bit abis: ");
         var0.append(FFmpegKitConfig.argumentsToString(Build.SUPPORTED_32_BIT_ABIS));
         var0.append(", 64bit abis: ");
         var0.append(FFmpegKitConfig.argumentsToString(Build.SUPPORTED_64_BIT_ABIS));
      } else {
         var0.append(", cpu abis: ");
         var0.append(Build.CPU_ABI);
         var0.append(", cpu abi2s: ");
         var0.append(Build.CPU_ABI2);
      }

      return var0.toString();
   }

   static boolean isTestModeDisabled() {
      boolean var0;
      if (System.getProperty("enable.ffmpeg.kit.test.mode") == null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   static String loadAbi() {
      return isTestModeDisabled() ? AbiDetect.getAbi() : Abi.ABI_X86_64.getName();
   }

   static String loadBuildDate() {
      return isTestModeDisabled() ? FFmpegKitConfig.getBuildDate() : (new SimpleDateFormat("yyyyMMdd", Locale.getDefault())).format(new Date());
   }

   private static List<String> loadExternalLibraries() {
      return isTestModeDisabled() ? Packages.getExternalLibraries() : Collections.emptyList();
   }

   static boolean loadFFmpeg() {
      int var0 = VERSION.SDK_INT;
      boolean var4 = false;
      byte var1 = 0;
      if (var0 < 21) {
         List var6 = loadExternalLibraries();
         String[] var5 = LIBRARIES_LINKED_WITH_CXX;
         int var2 = var5.length;

         for(var0 = 0; var0 < var2; ++var0) {
            if (var6.contains(var5[var0])) {
               loadLibrary("c++_shared");
               break;
            }
         }

         boolean var10;
         label52: {
            var4 = "arm-v7a".equals(loadNativeAbi());
            boolean var11 = true;
            if (var4) {
               Error var10000;
               label66: {
                  int var3;
                  String[] var14;
                  boolean var10001;
                  try {
                     var14 = FFMPEG_LIBRARIES;
                     var3 = var14.length;
                  } catch (Error var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label66;
                  }

                  var0 = 0;

                  while(true) {
                     if (var0 >= var3) {
                        var4 = false;
                        var10 = var11;
                        break label52;
                     }

                     String var7 = var14[var0];

                     try {
                        StringBuilder var13 = new StringBuilder();
                        var13.append(var7);
                        var13.append("_neon");
                        loadLibrary(var13.toString());
                     } catch (Error var8) {
                        var10000 = var8;
                        var10001 = false;
                        break;
                     }

                     ++var0;
                  }
               }

               Error var12 = var10000;
               android.util.Log.i("ffmpeg-kit", String.format("NEON supported armeabi-v7a ffmpeg library not found. Loading default armeabi-v7a library.%s", Exceptions.getStackTraceString(var12)));
               var4 = true;
            } else {
               var4 = false;
            }

            var10 = false;
         }

         if (!var10) {
            var5 = FFMPEG_LIBRARIES;
            var2 = var5.length;

            for(var0 = var1; var0 < var2; ++var0) {
               loadLibrary(var5[var0]);
            }
         }
      }

      return var4;
   }

   static void loadFFmpegKit(boolean var0) {
      boolean var1 = true;
      if (!var0 && "arm-v7a".equals(loadNativeAbi())) {
         label27: {
            Error var2;
            label26: {
               try {
                  loadLibrary("ffmpegkit_armv7a_neon");
               } catch (Error var4) {
                  var2 = var4;
                  var1 = false;
                  break label26;
               }

               try {
                  AbiDetect.setArmV7aNeonLoaded();
                  break label27;
               } catch (Error var3) {
                  var2 = var3;
                  var1 = true;
               }
            }

            android.util.Log.i("ffmpeg-kit", String.format("NEON supported armeabi-v7a ffmpegkit library not found. Loading default armeabi-v7a library.%s", Exceptions.getStackTraceString(var2)));
         }
      } else {
         var1 = false;
      }

      if (!var1) {
         loadLibrary("ffmpegkit");
      }

   }

   static void loadFFmpegKitAbiDetect() {
      loadLibrary("ffmpegkit_abidetect");
   }

   static boolean loadIsLTSBuild() {
      return isTestModeDisabled() ? AbiDetect.isNativeLTSBuild() : true;
   }

   private static void loadLibrary(String var0) {
      if (isTestModeDisabled()) {
         try {
            System.loadLibrary(var0);
         } catch (UnsatisfiedLinkError var1) {
            throw new Error(String.format("FFmpegKit failed to start on %s.", getDeviceDebugInformation()), var1);
         }
      }

   }

   static int loadLogLevel() {
      return isTestModeDisabled() ? FFmpegKitConfig.getNativeLogLevel() : Level.AV_LOG_DEBUG.getValue();
   }

   private static String loadNativeAbi() {
      return isTestModeDisabled() ? AbiDetect.getNativeAbi() : Abi.ABI_X86_64.getName();
   }

   static String loadPackageName() {
      return isTestModeDisabled() ? Packages.getPackageName() : "test";
   }

   static String loadVersion() {
      if (isTestModeDisabled()) {
         return FFmpegKitConfig.getVersion();
      } else {
         return loadIsLTSBuild() ? String.format("%s-lts", "6.0") : "6.0";
      }
   }
}
