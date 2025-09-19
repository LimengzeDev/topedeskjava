package com.bumptech.glide.load.resource.bitmap;

import android.graphics.BitmapFactory;
import android.graphics.Bitmap.Config;
import android.os.Build;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public final class HardwareConfigState {
   public static final boolean BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED;
   private static final File FD_SIZE_LIST;
   public static final boolean HARDWARE_BITMAPS_SUPPORTED;
   private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS_P = 20000;
   private static final int MINIMUM_DECODES_BETWEEN_FD_CHECKS = 50;
   @Deprecated
   public static final int NO_MAX_FD_COUNT = -1;
   private static final int REDUCED_MAX_FDS_FOR_HARDWARE_CONFIGS_P = 500;
   private static final String TAG = "HardwareConfig";
   private static volatile HardwareConfigState instance;
   private int decodesSinceLastFdCheck;
   private boolean isFdSizeBelowHardwareLimit = true;
   private final AtomicBoolean isHardwareConfigAllowedByAppState = new AtomicBoolean(false);
   private final int sdkBasedMaxFdCount = 20000;

   static {
      int var0 = VERSION.SDK_INT;
      boolean var2 = true;
      boolean var1;
      if (var0 < 29) {
         var1 = true;
      } else {
         var1 = false;
      }

      BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED = var1;
      if (VERSION.SDK_INT >= 28) {
         var1 = var2;
      } else {
         var1 = false;
      }

      HARDWARE_BITMAPS_SUPPORTED = var1;
      FD_SIZE_LIST = new File("/proc/self/fd");
   }

   HardwareConfigState() {
   }

   private boolean areHardwareBitmapsBlockedByAppState() {
      boolean var1;
      if (BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED && !this.isHardwareConfigAllowedByAppState.get()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static HardwareConfigState getInstance() {
      if (instance == null) {
         Class var0 = HardwareConfigState.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (instance == null) {
                  HardwareConfigState var1 = new HardwareConfigState();
                  instance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return instance;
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
         return instance;
      }
   }

   private int getMaxFdCount() {
      return isHardwareBitmapCountReducedOnApi28ByB139097735() ? 500 : this.sdkBasedMaxFdCount;
   }

   private boolean isFdSizeBelowHardwareLimit() {
      synchronized(this){}

      Throwable var10000;
      label371: {
         int var1;
         boolean var10001;
         try {
            var1 = this.decodesSinceLastFdCheck;
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break label371;
         }

         boolean var2 = true;
         ++var1;

         try {
            this.decodesSinceLastFdCheck = var1;
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label371;
         }

         if (var1 >= 50) {
            long var3;
            try {
               this.decodesSinceLastFdCheck = 0;
               var1 = FD_SIZE_LIST.list().length;
               var3 = (long)this.getMaxFdCount();
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label371;
            }

            if ((long)var1 >= var3) {
               var2 = false;
            }

            try {
               this.isFdSizeBelowHardwareLimit = var2;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label371;
            }

            if (!var2) {
               try {
                  if (Log.isLoggable("Downsampler", 5)) {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors ");
                     var5.append(var1);
                     var5.append(", limit ");
                     var5.append(var3);
                     Log.w("Downsampler", var5.toString());
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label371;
               }
            }
         }

         label348:
         try {
            var2 = this.isFdSizeBelowHardwareLimit;
            return var2;
         } catch (Throwable var42) {
            var10000 = var42;
            var10001 = false;
            break label348;
         }
      }

      Throwable var48 = var10000;
      throw var48;
   }

   private static boolean isHardwareBitmapCountReducedOnApi28ByB139097735() {
      if (VERSION.SDK_INT != 28) {
         return false;
      } else {
         Iterator var1 = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();

         String var0;
         do {
            if (!var1.hasNext()) {
               return false;
            }

            var0 = (String)var1.next();
         } while(!Build.MODEL.startsWith(var0));

         return true;
      }
   }

   public void blockHardwareBitmaps() {
      Util.assertMainThread();
      this.isHardwareConfigAllowedByAppState.set(false);
   }

   public boolean isHardwareConfigAllowed(int var1, int var2, boolean var3, boolean var4) {
      if (!var3) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
         }

         return false;
      } else if (!HARDWARE_BITMAPS_SUPPORTED) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by sdk");
         }

         return false;
      } else if (this.areHardwareBitmapsBlockedByAppState()) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by app state");
         }

         return false;
      } else if (var4) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
         }

         return false;
      } else if (var1 >= 0 && var2 >= 0) {
         if (!this.isFdSizeBelowHardwareLimit()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
               Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
            }

            return false;
         } else {
            return true;
         }
      } else {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
         }

         return false;
      }
   }

   boolean setHardwareConfigIfAllowed(int var1, int var2, BitmapFactory.Options var3, boolean var4, boolean var5) {
      var4 = this.isHardwareConfigAllowed(var1, var2, var4, var5);
      if (var4) {
         var3.inPreferredConfig = Config.HARDWARE;
         var3.inMutable = false;
      }

      return var4;
   }

   public void unblockHardwareBitmaps() {
      Util.assertMainThread();
      this.isHardwareConfigAllowedByAppState.set(true);
   }
}
