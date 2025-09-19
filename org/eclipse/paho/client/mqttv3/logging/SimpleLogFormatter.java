package org.eclipse.paho.client.mqttv3.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.MessageFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class SimpleLogFormatter extends Formatter {
   private static final String LS = System.getProperty("line.separator");

   public static String left(String var0, int var1, char var2) {
      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuffer var3 = new StringBuffer(var1);
         var3.append(var0);
         var1 -= var0.length();

         while(true) {
            --var1;
            if (var1 < 0) {
               return var3.toString();
            }

            var3.append(var2);
         }
      }
   }

   public String format(LogRecord var1) {
      StringBuffer var5 = new StringBuffer();
      var5.append(var1.getLevel().getName());
      var5.append("\t");
      StringBuilder var3 = new StringBuilder(String.valueOf(MessageFormat.format("{0, date, yy-MM-dd} {0, time, kk:mm:ss.SSSS} ", new Date(var1.getMillis()))));
      var3.append("\t");
      var5.append(var3.toString());
      String var21 = var1.getSourceClassName();
      if (var21 != null) {
         int var2 = var21.length();
         if (var2 > 20) {
            var21 = var1.getSourceClassName().substring(var2 - 19);
         } else {
            StringBuffer var4 = new StringBuffer();
            var4.append(var21);
            var4.append(new char[]{' '}, 0, 1);
            var21 = var4.toString();
         }
      } else {
         var21 = "";
      }

      var5.append(var21);
      var5.append("\t");
      var5.append(" ");
      var5.append(left(var1.getSourceMethodName(), 23, ' '));
      var5.append("\t");
      var5.append(var1.getThreadID());
      var5.append("\t");
      var5.append(this.formatMessage(var1));
      var5.append(LS);
      if (var1.getThrown() != null) {
         var5.append("Throwable occurred: ");
         Throwable var20 = var1.getThrown();
         var3 = null;
         boolean var15 = false;

         StringWriter var6;
         PrintWriter var22;
         try {
            var15 = true;
            var6 = new StringWriter();
            var22 = new PrintWriter(var6);
            var15 = false;
         } finally {
            if (var15) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Exception var16) {
                  }
               }

            }
         }

         try {
            var20.printStackTrace(var22);
            var5.append(var6.toString());
         } finally {
            ;
         }

         try {
            var22.close();
         } catch (Exception var17) {
         }
      }

      return var5.toString();
   }
}
