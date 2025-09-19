package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;

public class ExceptionHelper {
   private ExceptionHelper() {
   }

   public static MqttException createMqttException(int var0) {
      return (MqttException)(var0 != 4 && var0 != 5 ? new MqttException(var0) : new MqttSecurityException(var0));
   }

   public static MqttException createMqttException(Throwable var0) {
      return (MqttException)(var0.getClass().getName().equals("java.security.GeneralSecurityException") ? new MqttSecurityException(var0) : new MqttException(var0));
   }

   public static boolean isClassAvailable(String var0) {
      boolean var1;
      try {
         Class.forName(var0);
      } catch (ClassNotFoundException var2) {
         var1 = false;
         return var1;
      }

      var1 = true;
      return var1;
   }
}
