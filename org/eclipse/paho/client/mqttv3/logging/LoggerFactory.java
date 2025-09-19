package org.eclipse.paho.client.mqttv3.logging;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class LoggerFactory {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.logging.LoggerFactory";
   public static final String MQTT_CLIENT_MSG_CAT = "org.eclipse.paho.client.mqttv3.internal.nls.logcat";
   private static String jsr47LoggerClassName = JSR47Logger.class.getName();
   private static String overrideloggerClassName;

   public static Logger getLogger(String var0, String var1) {
      String var3 = overrideloggerClassName;
      String var2 = var3;
      if (var3 == null) {
         var2 = jsr47LoggerClassName;
      }

      Logger var4 = getLogger(var2, ResourceBundle.getBundle(var0), var1, (String)null);
      if (var4 != null) {
         return var4;
      } else {
         throw new MissingResourceException("Error locating the logging class", CLASS_NAME, var1);
      }
   }

   private static Logger getLogger(String var0, ResourceBundle var1, String var2, String var3) {
      Object var4 = null;

      Logger var8;
      label37: {
         label30: {
            boolean var10001;
            Class var5;
            try {
               var5 = Class.forName(var0);
            } catch (ClassNotFoundException | NoClassDefFoundError var7) {
               var10001 = false;
               break label30;
            }

            var8 = (Logger)var4;
            if (var5 == null) {
               return var8;
            }

            try {
               var8 = (Logger)var5.newInstance();
               break label37;
            } catch (InstantiationException | ExceptionInInitializerError | SecurityException | IllegalAccessException var6) {
               var10001 = false;
            }
         }

         var8 = (Logger)var4;
         return var8;
      }

      var8.initialise(var1, var2, var3);
      return var8;
   }

   public static String getLoggingProperty(String var0) {
      Object var1 = null;

      try {
         Class var3 = Class.forName("java.util.logging.LogManager");
         Object var2 = var3.getMethod("getLogManager").invoke((Object)null, (Object[])null);
         var0 = (String)var3.getMethod("getProperty", String.class).invoke(var2, var0);
      } catch (Exception var4) {
         var0 = (String)var1;
      }

      return var0;
   }

   public static void setLogger(String var0) {
      overrideloggerClassName = var0;
   }
}
