package org.eclipse.paho.client.mqttv3.internal.wire;

public abstract class MqttAck extends MqttWireMessage {
   public MqttAck(byte var1) {
      super(var1);
   }

   protected byte getMessageInfo() {
      return 0;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(String.valueOf(super.toString()));
      var1.append(" msgId ");
      var1.append(this.msgId);
      return var1.toString();
   }
}
