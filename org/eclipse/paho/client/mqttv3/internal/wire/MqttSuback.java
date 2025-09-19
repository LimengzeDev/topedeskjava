package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;

public class MqttSuback extends MqttAck {
   private int[] grantedQos;

   public MqttSuback(byte var1, byte[] var2) throws IOException {
      super((byte)9);
      DataInputStream var4 = new DataInputStream(new ByteArrayInputStream(var2));
      this.msgId = var4.readUnsignedShort();
      this.grantedQos = new int[var2.length - 2];
      int var3 = var4.read();

      for(var1 = 0; var3 != -1; var3 = var4.read()) {
         this.grantedQos[var1] = var3;
         ++var1;
      }

      var4.close();
   }

   public int[] getGrantedQos() {
      return this.grantedQos;
   }

   protected byte[] getVariableHeader() throws MqttException {
      return new byte[0];
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append(super.toString());
      var2.append(" granted Qos");

      for(int var1 = 0; var1 < this.grantedQos.length; ++var1) {
         var2.append(" ");
         var2.append(this.grantedQos[var1]);
      }

      return var2.toString();
   }
}
