package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttConnect extends MqttWireMessage {
   public static final String KEY = "Con";
   private int MqttVersion;
   private boolean cleanSession;
   private String clientId;
   private int keepAliveInterval;
   private char[] password;
   private String userName;
   private String willDestination;
   private MqttMessage willMessage;

   public MqttConnect(byte var1, byte[] var2) throws IOException, MqttException {
      super((byte)1);
      DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var2));
      this.decodeUTF8(var3);
      var3.readByte();
      var3.readByte();
      this.keepAliveInterval = var3.readUnsignedShort();
      this.clientId = this.decodeUTF8(var3);
      var3.close();
   }

   public MqttConnect(String var1, int var2, boolean var3, int var4, String var5, char[] var6, MqttMessage var7, String var8) {
      super((byte)1);
      this.clientId = var1;
      this.cleanSession = var3;
      this.keepAliveInterval = var4;
      this.userName = var5;
      this.password = var6;
      this.willMessage = var7;
      this.willDestination = var8;
      this.MqttVersion = var2;
   }

   public String getKey() {
      return "Con";
   }

   protected byte getMessageInfo() {
      return 0;
   }

   public byte[] getPayload() throws MqttException {
      IOException var10000;
      label44: {
         DataOutputStream var1;
         ByteArrayOutputStream var2;
         boolean var10001;
         try {
            var2 = new ByteArrayOutputStream();
            var1 = new DataOutputStream(var2);
            this.encodeUTF8(var1, this.clientId);
            if (this.willMessage != null) {
               this.encodeUTF8(var1, this.willDestination);
               var1.writeShort(this.willMessage.getPayload().length);
               var1.write(this.willMessage.getPayload());
            }
         } catch (IOException var9) {
            var10000 = var9;
            var10001 = false;
            break label44;
         }

         String var3;
         try {
            var3 = this.userName;
         } catch (IOException var8) {
            var10000 = var8;
            var10001 = false;
            break label44;
         }

         if (var3 != null) {
            char[] var12;
            try {
               this.encodeUTF8(var1, var3);
               var12 = this.password;
            } catch (IOException var7) {
               var10000 = var7;
               var10001 = false;
               break label44;
            }

            if (var12 != null) {
               try {
                  String var4 = new String(var12);
                  this.encodeUTF8(var1, var4);
               } catch (IOException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label44;
               }
            }
         }

         try {
            var1.flush();
            byte[] var11 = var2.toByteArray();
            return var11;
         } catch (IOException var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      IOException var10 = var10000;
      throw new MqttException(var10);
   }

   protected byte[] getVariableHeader() throws MqttException {
      IOException var10000;
      label99: {
         int var1;
         ByteArrayOutputStream var3;
         DataOutputStream var4;
         boolean var10001;
         try {
            var3 = new ByteArrayOutputStream();
            var4 = new DataOutputStream(var3);
            var1 = this.MqttVersion;
         } catch (IOException var16) {
            var10000 = var16;
            var10001 = false;
            break label99;
         }

         if (var1 == 3) {
            try {
               this.encodeUTF8(var4, "MQIsdp");
            } catch (IOException var15) {
               var10000 = var15;
               var10001 = false;
               break label99;
            }
         } else if (var1 == 4) {
            try {
               this.encodeUTF8(var4, "MQTT");
            } catch (IOException var14) {
               var10000 = var14;
               var10001 = false;
               break label99;
            }
         }

         try {
            var4.write(this.MqttVersion);
         } catch (IOException var13) {
            var10000 = var13;
            var10001 = false;
            break label99;
         }

         byte var2 = 0;

         label82: {
            try {
               if (!this.cleanSession) {
                  break label82;
               }
            } catch (IOException var12) {
               var10000 = var12;
               var10001 = false;
               break label99;
            }

            var2 = (byte)2;
         }

         MqttMessage var5;
         try {
            var5 = this.willMessage;
         } catch (IOException var11) {
            var10000 = var11;
            var10001 = false;
            break label99;
         }

         byte var17 = var2;
         if (var5 != null) {
            label100: {
               try {
                  var2 = (byte)((byte)(var2 | 4) | var5.getQos() << 3);
               } catch (IOException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label99;
               }

               var17 = var2;

               try {
                  if (!this.willMessage.isRetained()) {
                     break label100;
                  }
               } catch (IOException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label99;
               }

               var17 = (byte)(var2 | 32);
            }
         }

         var2 = var17;

         label101: {
            try {
               if (this.userName == null) {
                  break label101;
               }
            } catch (IOException var8) {
               var10000 = var8;
               var10001 = false;
               break label99;
            }

            var17 = (byte)(var17 | 128);
            var2 = var17;

            try {
               if (this.password == null) {
                  break label101;
               }
            } catch (IOException var7) {
               var10000 = var7;
               var10001 = false;
               break label99;
            }

            var2 = (byte)(var17 | 64);
         }

         try {
            var4.write(var2);
            var4.writeShort(this.keepAliveInterval);
            var4.flush();
            byte[] var19 = var3.toByteArray();
            return var19;
         } catch (IOException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      IOException var18 = var10000;
      throw new MqttException(var18);
   }

   public boolean isCleanSession() {
      return this.cleanSession;
   }

   public boolean isMessageIdRequired() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(String.valueOf(super.toString()));
      var1.append(" clientId ");
      var1.append(this.clientId);
      var1.append(" keepAliveInterval ");
      var1.append(this.keepAliveInterval);
      return var1.toString();
   }
}
