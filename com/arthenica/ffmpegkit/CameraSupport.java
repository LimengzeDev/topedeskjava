package com.arthenica.ffmpegkit;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build.VERSION;
import java.util.ArrayList;
import java.util.List;

class CameraSupport {
   static List<String> extractSupportedCameraIds(Context var0) {
      ArrayList var3 = new ArrayList();
      if (VERSION.SDK_INT >= 24) {
         CameraAccessException var10000;
         label60: {
            CameraManager var12;
            boolean var10001;
            try {
               var12 = (CameraManager)var0.getSystemService("camera");
            } catch (CameraAccessException var11) {
               var10000 = var11;
               var10001 = false;
               break label60;
            }

            if (var12 == null) {
               return var3;
            }

            int var2;
            String[] var4;
            try {
               var4 = var12.getCameraIdList();
               var2 = var4.length;
            } catch (CameraAccessException var10) {
               var10000 = var10;
               var10001 = false;
               break label60;
            }

            int var1 = 0;

            while(true) {
               if (var1 >= var2) {
                  return var3;
               }

               String var5 = var4[var1];

               Integer var6;
               try {
                  var6 = (Integer)var12.getCameraCharacteristics(var5).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
               } catch (CameraAccessException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               label45: {
                  if (var6 != null) {
                     try {
                        if (var6 == 2) {
                           StringBuilder var14 = new StringBuilder();
                           var14.append("Detected camera with id ");
                           var14.append(var5);
                           var14.append(" has LEGACY hardware level which is not supported by Android Camera2 NDK API.");
                           android.util.Log.d("ffmpeg-kit", var14.toString());
                           break label45;
                        }
                     } catch (CameraAccessException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break;
                     }
                  }

                  if (var6 != null) {
                     try {
                        var3.add(var5);
                     } catch (CameraAccessException var7) {
                        var10000 = var7;
                        var10001 = false;
                        break;
                     }
                  }
               }

               ++var1;
            }
         }

         CameraAccessException var13 = var10000;
         android.util.Log.w("ffmpeg-kit", "Detecting camera ids failed.", var13);
      }

      return var3;
   }
}
