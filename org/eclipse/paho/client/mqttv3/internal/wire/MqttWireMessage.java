package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.internal.ExceptionHelper;

public abstract class MqttWireMessage {
   public static final byte MESSAGE_TYPE_CONNACK = 2;
   public static final byte MESSAGE_TYPE_CONNECT = 1;
   public static final byte MESSAGE_TYPE_DISCONNECT = 14;
   public static final byte MESSAGE_TYPE_PINGREQ = 12;
   public static final byte MESSAGE_TYPE_PINGRESP = 13;
   public static final byte MESSAGE_TYPE_PUBACK = 4;
   public static final byte MESSAGE_TYPE_PUBCOMP = 7;
   public static final byte MESSAGE_TYPE_PUBLISH = 3;
   public static final byte MESSAGE_TYPE_PUBREC = 5;
   public static final byte MESSAGE_TYPE_PUBREL = 6;
   public static final byte MESSAGE_TYPE_SUBACK = 9;
   public static final byte MESSAGE_TYPE_SUBSCRIBE = 8;
   public static final byte MESSAGE_TYPE_UNSUBACK = 11;
   public static final byte MESSAGE_TYPE_UNSUBSCRIBE = 10;
   private static final String[] PACKET_NAMES = new String[]{"reserved", "CONNECT", "CONNACK", "PUBLISH", "PUBACK", "PUBREC", "PUBREL", "PUBCOMP", "SUBSCRIBE", "SUBACK", "UNSUBSCRIBE", "UNSUBACK", "PINGREQ", "PINGRESP", "DISCONNECT"};
   protected static final String STRING_ENCODING = "UTF-8";
   protected boolean duplicate = false;
   protected int msgId;
   private byte type;

   public MqttWireMessage(byte var1) {
      this.type = var1;
      this.msgId = 0;
   }

   private static MqttWireMessage createWireMessage(InputStream var0) throws MqttException {
      IOException var10000;
      label140: {
         int var3;
         DataInputStream var6;
         CountingInputStream var7;
         boolean var10001;
         try {
            var7 = new CountingInputStream(var0);
            var6 = new DataInputStream(var7);
            var3 = var6.readUnsignedByte();
         } catch (IOException var26) {
            var10000 = var26;
            var10001 = false;
            break label140;
         }

         byte var2 = (byte)(var3 >> 4);
         byte var1 = (byte)(var3 & 15);

         long var4;
         byte[] var27;
         try {
            var4 = readMBI(var6).getValue();
            var4 = (long)var7.getCounter() + var4 - (long)var7.getCounter();
            var27 = new byte[0];
         } catch (IOException var25) {
            var10000 = var25;
            var10001 = false;
            break label140;
         }

         if (var4 > 0L) {
            var3 = (int)var4;

            try {
               var27 = new byte[var3];
               var6.readFully(var27, 0, var3);
            } catch (IOException var24) {
               var10000 = var24;
               var10001 = false;
               break label140;
            }
         }

         Object var28;
         if (var2 == 1) {
            try {
               var28 = new MqttConnect(var1, var27);
            } catch (IOException var23) {
               var10000 = var23;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 3) {
            try {
               var28 = new MqttPublish(var1, var27);
            } catch (IOException var22) {
               var10000 = var22;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 4) {
            try {
               var28 = new MqttPubAck(var1, var27);
            } catch (IOException var21) {
               var10000 = var21;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 7) {
            try {
               var28 = new MqttPubComp(var1, var27);
            } catch (IOException var20) {
               var10000 = var20;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 2) {
            try {
               var28 = new MqttConnack(var1, var27);
            } catch (IOException var19) {
               var10000 = var19;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 12) {
            try {
               var28 = new MqttPingReq(var1, var27);
            } catch (IOException var18) {
               var10000 = var18;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 13) {
            try {
               var28 = new MqttPingResp(var1, var27);
            } catch (IOException var17) {
               var10000 = var17;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 8) {
            try {
               var28 = new MqttSubscribe(var1, var27);
            } catch (IOException var16) {
               var10000 = var16;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 9) {
            try {
               var28 = new MqttSuback(var1, var27);
            } catch (IOException var15) {
               var10000 = var15;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 10) {
            try {
               var28 = new MqttUnsubscribe(var1, var27);
            } catch (IOException var14) {
               var10000 = var14;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 11) {
            try {
               var28 = new MqttUnsubAck(var1, var27);
            } catch (IOException var13) {
               var10000 = var13;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 6) {
            try {
               var28 = new MqttPubRel(var1, var27);
            } catch (IOException var12) {
               var10000 = var12;
               var10001 = false;
               break label140;
            }
         } else if (var2 == 5) {
            try {
               var28 = new MqttPubRec(var1, var27);
            } catch (IOException var11) {
               var10000 = var11;
               var10001 = false;
               break label140;
            }
         } else {
            if (var2 != 14) {
               try {
                  throw ExceptionHelper.createMqttException(6);
               } catch (IOException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label140;
               }
            }

            try {
               var28 = new MqttDisconnect(var1, var27);
            } catch (IOException var10) {
               var10000 = var10;
               var10001 = false;
               break label140;
            }
         }

         try {
            return (MqttWireMessage)var28;
         } catch (IOException var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      IOException var29 = var10000;
      throw new MqttException(var29);
   }

   public static MqttWireMessage createWireMessage(MqttPersistable var0) throws MqttException {
      byte[] var2 = var0.getPayloadBytes();
      byte[] var1 = var2;
      if (var2 == null) {
         var1 = new byte[0];
      }

      return createWireMessage((InputStream)(new MultiByteArrayInputStream(var0.getHeaderBytes(), var0.getHeaderOffset(), var0.getHeaderLength(), var1, var0.getPayloadOffset(), var0.getPayloadLength())));
   }

   public static MqttWireMessage createWireMessage(byte[] var0) throws MqttException {
      return createWireMessage((InputStream)(new ByteArrayInputStream(var0)));
   }

   protected static byte[] encodeMBI(long var0) {
      ByteArrayOutputStream var6 = new ByteArrayOutputStream();
      int var2 = 0;

      int var3;
      do {
         byte var4 = (byte)((int)(var0 % 128L));
         var0 /= 128L;
         long var7;
         int var5 = (var7 = var0 - 0L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         var3 = var4;
         if (var5 > 0) {
            var3 = (byte)(var4 | 128);
         }

         var6.write(var3);
         var3 = var2 + 1;
         if (var5 <= 0) {
            break;
         }

         var2 = var3;
      } while(var3 < 4);

      return var6.toByteArray();
   }

   protected static MultiByteInteger readMBI(DataInputStream var0) throws IOException {
      long var5 = 0L;
      int var1 = 0;
      int var2 = 1;

      int var3;
      byte var4;
      long var7;
      do {
         var4 = var0.readByte();
         var3 = var1 + 1;
         var7 = var5 + (long)((var4 & 127) * var2);
         var2 *= 128;
         var5 = var7;
         var1 = var3;
      } while((var4 & 128) != 0);

      return new MultiByteInteger(var7, var3);
   }

   protected String decodeUTF8(DataInputStream var1) throws MqttException {
      try {
         byte[] var2 = new byte[var1.readUnsignedShort()];
         var1.readFully(var2);
         String var4 = new String(var2, "UTF-8");
         return var4;
      } catch (IOException var3) {
         throw new MqttException(var3);
      }
   }

   protected byte[] encodeMessageId() throws MqttException {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         DataOutputStream var2 = new DataOutputStream(var1);
         var2.writeShort(this.msgId);
         var2.flush();
         byte[] var4 = var1.toByteArray();
         return var4;
      } catch (IOException var3) {
         throw new MqttException(var3);
      }
   }

   protected void encodeUTF8(DataOutputStream var1, String var2) throws MqttException {
      try {
         byte[] var7 = var2.getBytes("UTF-8");
         byte var4 = (byte)(var7.length >>> 8 & 255);
         byte var3 = (byte)(var7.length >>> 0 & 255);
         var1.write(var4);
         var1.write(var3);
         var1.write(var7);
      } catch (UnsupportedEncodingException var5) {
         throw new MqttException(var5);
      } catch (IOException var6) {
         throw new MqttException(var6);
      }
   }

   public byte[] getHeader() throws MqttException {
      try {
         byte var1 = this.getType();
         byte var4 = this.getMessageInfo();
         byte[] var7 = this.getVariableHeader();
         int var2 = var7.length;
         int var3 = this.getPayload().length;
         ByteArrayOutputStream var5 = new ByteArrayOutputStream();
         DataOutputStream var6 = new DataOutputStream(var5);
         var6.writeByte((var1 & 15) << 4 ^ var4 & 15);
         var6.write(encodeMBI((long)(var2 + var3)));
         var6.write(var7);
         var6.flush();
         byte[] var9 = var5.toByteArray();
         return var9;
      } catch (IOException var8) {
         throw new MqttException(var8);
      }
   }

   public String getKey() {
      return (new Integer(this.getMessageId())).toString();
   }

   public int getMessageId() {
      return this.msgId;
   }

   protected abstract byte getMessageInfo();

   public byte[] getPayload() throws MqttException {
      return new byte[0];
   }

   public byte getType() {
      return this.type;
   }

   protected abstract byte[] getVariableHeader() throws MqttException;

   public boolean isMessageIdRequired() {
      return true;
   }

   public boolean isRetryable() {
      return false;
   }

   public void setDuplicate(boolean var1) {
      this.duplicate = var1;
   }

   public void setMessageId(int var1) {
      this.msgId = var1;
   }

   public String toString() {
      return PACKET_NAMES[this.type];
   }
}
