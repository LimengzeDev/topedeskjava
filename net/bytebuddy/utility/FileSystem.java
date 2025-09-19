package net.bytebuddy.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public abstract class FileSystem {
   private static final boolean ACCESS_CONTROLLER;
   private static FileSystem INSTANCE;

   static {
      boolean var0 = false;

      label16: {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            break label16;
         } catch (ClassNotFoundException var2) {
         } catch (SecurityException var3) {
            var0 = true;
         }

         ACCESS_CONTROLLER = var0;
      }

   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   @CachedReturnPlugin.Enhance("INSTANCE")
   public static FileSystem getInstance() {
      Object var0;
      if (INSTANCE != null) {
         var0 = null;
      } else {
         try {
            Class.forName("java.nio.file.Files", false, ClassLoadingStrategy.BOOTSTRAP_LOADER);
            var0 = new ForNio2CapableVm();
         } catch (ClassNotFoundException var2) {
            var0 = new ForLegacyVm();
         }
      }

      if (var0 == null) {
         var0 = INSTANCE;
         FileSystem var1 = (FileSystem)var0;
      } else {
         INSTANCE = (FileSystem)var0;
      }

      return (FileSystem)var0;
   }

   public abstract void copy(File var1, File var2) throws IOException;

   public abstract void move(File var1, File var2) throws IOException;

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForLegacyVm extends FileSystem {
      public void copy(File var1, File var2) throws IOException {
         FileInputStream var47 = new FileInputStream(var1);

         label365: {
            Throwable var10000;
            Throwable var49;
            label373: {
               FileOutputStream var4;
               boolean var10001;
               try {
                  var4 = new FileOutputStream(var2);
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label373;
               }

               label359: {
                  byte[] var48;
                  try {
                     var48 = new byte[1024];
                  } catch (Throwable var45) {
                     var10000 = var45;
                     var10001 = false;
                     break label359;
                  }

                  while(true) {
                     int var3;
                     try {
                        var3 = var47.read(var48);
                     } catch (Throwable var44) {
                        var10000 = var44;
                        var10001 = false;
                        break;
                     }

                     if (var3 == -1) {
                        try {
                           var4.close();
                           break label365;
                        } catch (Throwable var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label373;
                        }
                     }

                     try {
                        var4.write(var48, 0, var3);
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break;
                     }
                  }
               }

               var49 = var10000;

               label343:
               try {
                  var4.close();
                  throw var49;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label343;
               }
            }

            var49 = var10000;
            var47.close();
            throw var49;
         }

         var47.close();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return this.getClass().hashCode();
      }

      public void move(File var1, File var2) throws IOException {
         FileInputStream var4 = new FileInputStream(var1);

         label393: {
            Throwable var10000;
            Throwable var48;
            label401: {
               FileOutputStream var5;
               boolean var10001;
               try {
                  var5 = new FileOutputStream(var2);
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label401;
               }

               label387: {
                  byte[] var49;
                  try {
                     var49 = new byte[1024];
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label387;
                  }

                  while(true) {
                     int var3;
                     try {
                        var3 = var4.read(var49);
                     } catch (Throwable var45) {
                        var10000 = var45;
                        var10001 = false;
                        break;
                     }

                     if (var3 == -1) {
                        try {
                           var5.close();
                           break label393;
                        } catch (Throwable var43) {
                           var10000 = var43;
                           var10001 = false;
                           break label401;
                        }
                     }

                     try {
                        var5.write(var49, 0, var3);
                     } catch (Throwable var44) {
                        var10000 = var44;
                        var10001 = false;
                        break;
                     }
                  }
               }

               var48 = var10000;

               label371:
               try {
                  var5.close();
                  throw var48;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label371;
               }
            }

            var48 = var10000;
            var4.close();
            throw var48;
         }

         var4.close();
         if (!var1.delete()) {
            var1.deleteOnExit();
         }

      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForNio2CapableVm extends FileSystem {
      private static final Dispatcher DISPATCHER = (Dispatcher)FileSystem.doPrivileged(JavaDispatcher.of(Dispatcher.class));
      private static final Files FILES = (Files)FileSystem.doPrivileged(JavaDispatcher.of(Files.class));
      private static final StandardCopyOption STANDARD_COPY_OPTION = (StandardCopyOption)FileSystem.doPrivileged(JavaDispatcher.of(StandardCopyOption.class));

      public void copy(File var1, File var2) throws IOException {
         StandardCopyOption var4 = STANDARD_COPY_OPTION;
         Object[] var3 = var4.toArray(1);
         var3[0] = var4.valueOf("REPLACE_EXISTING");
         Files var6 = FILES;
         Dispatcher var5 = DISPATCHER;
         var6.copy(var5.toPath(var1), var5.toPath(var2), var3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return this.getClass().hashCode();
      }

      public void move(File var1, File var2) throws IOException {
         StandardCopyOption var4 = STANDARD_COPY_OPTION;
         Object[] var3 = var4.toArray(1);
         var3[0] = var4.valueOf("REPLACE_EXISTING");
         Files var6 = FILES;
         Dispatcher var5 = DISPATCHER;
         var6.move(var5.toPath(var1), var5.toPath(var2), var3);
      }

      @JavaDispatcher.Proxied("java.io.File")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("toPath")
         Object toPath(File var1) throws IOException;
      }

      @JavaDispatcher.Proxied("java.nio.file.Files")
      protected interface Files {
         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("copy")
         Object copy(@JavaDispatcher.Proxied("java.nio.file.Path") Object var1, @JavaDispatcher.Proxied("java.nio.file.Path") Object var2, @JavaDispatcher.Proxied("java.nio.file.CopyOption") Object[] var3) throws IOException;

         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("move")
         Object move(@JavaDispatcher.Proxied("java.nio.file.Path") Object var1, @JavaDispatcher.Proxied("java.nio.file.Path") Object var2, @JavaDispatcher.Proxied("java.nio.file.CopyOption") Object[] var3) throws IOException;
      }

      @JavaDispatcher.Proxied("java.nio.file.StandardCopyOption")
      protected interface StandardCopyOption {
         @JavaDispatcher.Container
         @JavaDispatcher.Proxied("toArray")
         Object[] toArray(int var1);

         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("valueOf")
         Object valueOf(String var1);
      }
   }
}
