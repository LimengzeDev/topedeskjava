package com.bumptech.glide.integration.cronet;

import android.content.Context;
import org.chromium.net.CronetEngine;

public final class CronetEngineSingleton {
   private static volatile CronetEngine cronetEngineSingleton;

   private CronetEngineSingleton() {
   }

   private static CronetEngine createEngine(Context var0) {
      return (new CronetEngine.Builder(var0)).enableHttpCache(0, 0L).enableHttp2(true).enableQuic(false).build();
   }

   public static CronetEngine getSingleton(Context var0) {
      if (cronetEngineSingleton == null) {
         Class var1 = CronetEngineSingleton.class;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (cronetEngineSingleton == null) {
                  cronetEngineSingleton = createEngine(var0);
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return cronetEngineSingleton;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return cronetEngineSingleton;
      }
   }
}
