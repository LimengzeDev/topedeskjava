package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttConnack extends MqttAck {
   public static final String KEY = "Con";
   private int returnCode;
   private boolean sessionPresent;

   public MqttConnack(byte var1, byte[] var2) throws IOException {
      super((byte)2);
      DataInputStream var4 = new DataInputStream(new ByteArrayInputStream(var2));
      var1 = var4.readUnsignedByte();
      boolean var3 = true;
      if ((var1 & 1) != 1) {
         var3 = false;
      }

      this.sessionPresent = var3;
      this.returnCode = var4.readUnsignedByte();
      var4.close();
   }

   public String getKey() {
      return "Con";
   }

   public int getReturnCode() {
      return this.returnCode;
   }

   public boolean getSessionPresent() {
      return this.sessionPresent;
   }

   protected byte[] getVariableHeader() throws MqttException {
      return new byte[0];
   }

   public boolean isMessageIdRequired() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(String.valueOf(super.toString()));
      var1.append(" session present:");
      var1.append(this.sessionPresent);
      var1.append(" return code: ");
      var1.append(this.returnCode);
      return var1.toString();
   }
}
