package io.sentry.android.ndk;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.IDebugImagesLoader;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.DebugImage;
import io.sentry.util.Objects;
import java.util.Arrays;
import java.util.List;

final class DebugImagesLoader implements IDebugImagesLoader {
   private static List<DebugImage> debugImages;
   private static final Object debugImagesLock = new Object();
   private final NativeModuleListLoader moduleListLoader;
   private final SentryOptions options;

   DebugImagesLoader(SentryAndroidOptions var1, NativeModuleListLoader var2) {
      this.options = (SentryOptions)Objects.requireNonNull(var1, "The SentryAndroidOptions is required.");
      this.moduleListLoader = (NativeModuleListLoader)Objects.requireNonNull(var2, "The NativeModuleListLoader is required.");
   }

   public void clearDebugImages() {
      Object var1 = debugImagesLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      Throwable var2;
      label159: {
         try {
            this.moduleListLoader.clearModuleList();
            this.options.getLogger().log(SentryLevel.INFO, "Debug images cleared.");
         } catch (Throwable var22) {
            var2 = var22;

            label155:
            try {
               this.options.getLogger().log(SentryLevel.ERROR, var2, "Failed to clear debug images.");
               break label155;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label159;
            }
         }

         label153:
         try {
            debugImages = null;
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label153;
         }
      }

      while(true) {
         var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   List<DebugImage> getCachedDebugImages() {
      return debugImages;
   }

   public List<DebugImage> loadDebugImages() {
      Object var1 = debugImagesLock;
      synchronized(var1){}

      Throwable var46;
      Throwable var10000;
      boolean var10001;
      label391: {
         List var2;
         try {
            var2 = debugImages;
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label391;
         }

         if (var2 == null) {
            label392: {
               label393: {
                  DebugImage[] var45;
                  try {
                     var45 = this.moduleListLoader.loadModuleList();
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label393;
                  }

                  if (var45 == null) {
                     break label392;
                  }

                  label375:
                  try {
                     debugImages = Arrays.asList(var45);
                     this.options.getLogger().log(SentryLevel.DEBUG, "Debug images loaded: %d", debugImages.size());
                     break label392;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label375;
                  }
               }

               var46 = var10000;

               try {
                  this.options.getLogger().log(SentryLevel.ERROR, var46, "Failed to load debug images.");
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label391;
               }
            }
         }

         label368:
         try {
            return debugImages;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label368;
         }
      }

      while(true) {
         var46 = var10000;

         try {
            throw var46;
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            continue;
         }
      }
   }
}
