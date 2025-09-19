package org.eclipse.paho.client.mqttv3;

public class MqttSecurityException extends MqttException {
   private static final long serialVersionUID = 300L;

   public MqttSecurityException(int var1) {
      super(var1);
   }

   public MqttSecurityException(int var1, Throwable var2) {
      super(var1, var2);
   }

   public MqttSecurityException(Throwable var1) {
      super(var1);
   }
}
