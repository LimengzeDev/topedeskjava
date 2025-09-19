package io.sentry.config;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

final class ClasspathPropertiesLoader implements PropertiesLoader {
   private final ClassLoader classLoader;
   private final String fileName;
   private final ILogger logger;

   public ClasspathPropertiesLoader(ILogger var1) {
      this("sentry.properties", ClasspathPropertiesLoader.class.getClassLoader(), var1);
   }

   public ClasspathPropertiesLoader(String var1, ClassLoader var2, ILogger var3) {
      this.fileName = var1;
      this.classLoader = var2;
      this.logger = var3;
   }

   public Properties load() {
      IOException var10000;
      label658: {
         InputStream var1;
         boolean var10001;
         try {
            var1 = this.classLoader.getResourceAsStream(this.fileName);
         } catch (IOException var99) {
            var10000 = var99;
            var10001 = false;
            break label658;
         }

         if (var1 != null) {
            label660: {
               Properties var102;
               label661: {
                  Throwable var2;
                  Throwable var104;
                  label662: {
                     BufferedInputStream var3;
                     try {
                        var3 = new BufferedInputStream(var1);
                     } catch (Throwable var97) {
                        var104 = var97;
                        var10001 = false;
                        break label662;
                     }

                     try {
                        var102 = new Properties();
                        var102.load(var3);
                     } catch (Throwable var96) {
                        var2 = var96;

                        try {
                           var3.close();
                        } catch (Throwable var94) {
                           Throwable var103 = var94;

                           label634:
                           try {
                              var2.addSuppressed(var103);
                              break label634;
                           } catch (Throwable var93) {
                              var104 = var93;
                              var10001 = false;
                              break label662;
                           }
                        }

                        try {
                           throw var2;
                        } catch (Throwable var91) {
                           var104 = var91;
                           var10001 = false;
                           break label662;
                        }
                     }

                     label642:
                     try {
                        var3.close();
                        break label661;
                     } catch (Throwable var95) {
                        var104 = var95;
                        var10001 = false;
                        break label642;
                     }
                  }

                  var2 = var104;
                  if (var1 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var90) {
                        Throwable var100 = var90;

                        label620:
                        try {
                           var2.addSuppressed(var100);
                           break label620;
                        } catch (IOException var89) {
                           var10000 = var89;
                           var10001 = false;
                           break label660;
                        }
                     }
                  }

                  try {
                     throw var2;
                  } catch (IOException var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label660;
                  }
               }

               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (IOException var92) {
                     var10000 = var92;
                     var10001 = false;
                     break label660;
                  }
               }

               return var102;
            }
         } else {
            label654: {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (IOException var98) {
                     var10000 = var98;
                     var10001 = false;
                     break label654;
                  }
               }

               return null;
            }
         }
      }

      IOException var101 = var10000;
      this.logger.log(SentryLevel.ERROR, var101, "Failed to load Sentry configuration from classpath resource: %s", this.fileName);
      return null;
   }
}
