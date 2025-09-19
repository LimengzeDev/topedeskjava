package org.eclipse.paho.client.mqttv3;

public class MqttPersistenceException extends MqttException {
   public static final short REASON_CODE_PERSISTENCE_IN_USE = 32200;
   private static final long serialVersionUID = 300L;

   public MqttPersistenceException() {
      super(0);
   }

   public MqttPersistenceException(int var1) {
      super(var1);
   }

   public MqttPersistenceException(int var1, Throwable var2) {
      super(var1, var2);
   }

   public MqttPersistenceException(Throwable var1) {
      super(var1);
   }
}
