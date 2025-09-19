package net.bytebuddy.agent;

import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import net.bytebuddy.agent.utility.nullability.MaybeNull;

public class Attacher {
   public static final String DUMP_PROPERTY = "net.bytebuddy.agent.attacher.dump";

   private Attacher() {
      throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
   }

   protected static void install(Class<?> var0, String var1, String var2, boolean var3, @MaybeNull String var4) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
      Object var5 = var0.getMethod("attach", String.class).invoke((Object)null, var1);
      if (var3) {
         var1 = "loadAgentPath";
      } else {
         var1 = "loadAgent";
      }

      try {
         var0.getMethod(var1, String.class, String.class).invoke(var5, var2, var4);
      } finally {
         var0.getMethod("detach").invoke(var5);
      }

   }

   public static void main(String[] var0) {
      Throwable var10000;
      boolean var10001;
      label1045: {
         int var2;
         try {
            var2 = var0.length;
         } catch (Throwable var128) {
            var10000 = var128;
            var10001 = false;
            break label1045;
         }

         String var3;
         label1046: {
            int var1;
            label1036: {
               var1 = 5;
               if (var2 >= 5) {
                  try {
                     if (var0[4].length() != 0) {
                        break label1036;
                     }
                  } catch (Throwable var127) {
                     var10000 = var127;
                     var10001 = false;
                     break label1045;
                  }
               }

               var3 = null;
               break label1046;
            }

            StringBuilder var130;
            try {
               var130 = new StringBuilder(var0[4].substring(1));
            } catch (Throwable var125) {
               var10000 = var125;
               var10001 = false;
               break label1045;
            }

            while(true) {
               try {
                  if (var1 >= var0.length) {
                     break;
                  }

                  var130.append(' ');
                  var130.append(var0[var1]);
               } catch (Throwable var126) {
                  var10000 = var126;
                  var10001 = false;
                  break label1045;
               }

               ++var1;
            }

            try {
               var3 = var130.toString();
            } catch (Throwable var124) {
               var10000 = var124;
               var10001 = false;
               break label1045;
            }
         }

         label1019:
         try {
            install(Class.forName(var0[0]), var0[1], var0[2], Boolean.parseBoolean(var0[3]), var3);
            return;
         } catch (Throwable var123) {
            var10000 = var123;
            var10001 = false;
            break label1019;
         }
      }

      Throwable var131 = var10000;

      label1047: {
         String var4;
         try {
            var4 = System.getProperty("net.bytebuddy.agent.attacher.dump");
         } catch (Throwable var122) {
            var10001 = false;
            break label1047;
         }

         if (var4 != null) {
            label1049: {
               PrintStream var129;
               try {
                  if (var4.length() <= 0) {
                     break label1049;
                  }

                  FileOutputStream var5 = new FileOutputStream(var4, true);
                  var129 = new PrintStream(var5, false, "UTF-8");
               } catch (Throwable var121) {
                  var10001 = false;
                  break label1049;
               }

               try {
                  var131.printStackTrace(var129);
               } finally {
                  label1004:
                  try {
                     var129.close();
                  } catch (Throwable var119) {
                     var10001 = false;
                     break label1004;
                  }
               }
            }
         }
      }

      System.exit(1);
   }
}
