package org.eclipse.paho.client.mqttv3.internal.wire;

import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;

public abstract class MqttPersistableWireMessage extends MqttWireMessage implements MqttPersistable {
   public MqttPersistableWireMessage(byte var1) {
      super(var1);
   }

   public byte[] getHeaderBytes() throws MqttPersistenceException {
      try {
         byte[] var1 = this.getHeader();
         return var1;
      } catch (MqttException var2) {
         throw new MqttPersistenceException(var2.getCause());
      }
   }

   public int getHeaderLength() throws MqttPersistenceException {
      return this.getHeaderBytes().length;
   }

   public int getHeaderOffset() throws MqttPersistenceException {
      return 0;
   }

   public byte[] getPayloadBytes() throws MqttPersistenceException {
      try {
         byte[] var1 = this.getPayload();
         return var1;
      } catch (MqttException var2) {
         throw new MqttPersistenceException(var2.getCause());
      }
   }

   public int getPayloadLength() throws MqttPersistenceException {
      return 0;
   }

   public int getPayloadOffset() throws MqttPersistenceException {
      return 0;
   }
}
