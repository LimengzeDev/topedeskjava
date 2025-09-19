package io.sentry.config;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

final class FilesystemPropertiesLoader implements PropertiesLoader {
   private final String filePath;
   private final ILogger logger;

   public FilesystemPropertiesLoader(String var1, ILogger var2) {
      this.filePath = var1;
      this.logger = var2;
   }

   public Properties load() {
      IOException var10000;
      label139: {
         BufferedInputStream var1;
         boolean var10001;
         try {
            File var2 = new File(this.filePath);
            if (!var2.isFile() || !var2.canRead()) {
               return null;
            }

            FileInputStream var3 = new FileInputStream(var2);
            var1 = new BufferedInputStream(var3);
         } catch (IOException var21) {
            var10000 = var21;
            var10001 = false;
            break label139;
         }

         Properties var25;
         try {
            var25 = new Properties();
            var25.load(var1);
         } catch (Throwable var20) {
            Throwable var24 = var20;

            try {
               var1.close();
            } catch (Throwable var18) {
               Throwable var22 = var18;

               label120:
               try {
                  var24.addSuppressed(var22);
                  break label120;
               } catch (IOException var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label139;
               }
            }

            try {
               throw var24;
            } catch (IOException var16) {
               var10000 = var16;
               var10001 = false;
               break label139;
            }
         }

         try {
            var1.close();
            return var25;
         } catch (IOException var19) {
            var10000 = var19;
            var10001 = false;
         }
      }

      IOException var23 = var10000;
      this.logger.log(SentryLevel.ERROR, var23, "Failed to load Sentry configuration from file: %s", this.filePath);
      return null;
   }
}
