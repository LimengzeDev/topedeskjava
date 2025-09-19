package io.netty.handler.codec.mqtt;

public enum MqttMessageType {
   private static final MqttMessageType[] $VALUES;
   CONNACK,
   CONNECT,
   DISCONNECT,
   PINGREQ,
   PINGRESP,
   PUBACK,
   PUBCOMP,
   PUBLISH,
   PUBREC,
   PUBREL,
   SUBACK,
   SUBSCRIBE,
   UNSUBACK,
   UNSUBSCRIBE;

   private final int value;

   static {
      MqttMessageType var10 = new MqttMessageType("CONNECT", 0, 1);
      CONNECT = var10;
      MqttMessageType var5 = new MqttMessageType("CONNACK", 1, 2);
      CONNACK = var5;
      MqttMessageType var3 = new MqttMessageType("PUBLISH", 2, 3);
      PUBLISH = var3;
      MqttMessageType var11 = new MqttMessageType("PUBACK", 3, 4);
      PUBACK = var11;
      MqttMessageType var9 = new MqttMessageType("PUBREC", 4, 5);
      PUBREC = var9;
      MqttMessageType var1 = new MqttMessageType("PUBREL", 5, 6);
      PUBREL = var1;
      MqttMessageType var0 = new MqttMessageType("PUBCOMP", 6, 7);
      PUBCOMP = var0;
      MqttMessageType var12 = new MqttMessageType("SUBSCRIBE", 7, 8);
      SUBSCRIBE = var12;
      MqttMessageType var7 = new MqttMessageType("SUBACK", 8, 9);
      SUBACK = var7;
      MqttMessageType var13 = new MqttMessageType("UNSUBSCRIBE", 9, 10);
      UNSUBSCRIBE = var13;
      MqttMessageType var8 = new MqttMessageType("UNSUBACK", 10, 11);
      UNSUBACK = var8;
      MqttMessageType var2 = new MqttMessageType("PINGREQ", 11, 12);
      PINGREQ = var2;
      MqttMessageType var4 = new MqttMessageType("PINGRESP", 12, 13);
      PINGRESP = var4;
      MqttMessageType var6 = new MqttMessageType("DISCONNECT", 13, 14);
      DISCONNECT = var6;
      $VALUES = new MqttMessageType[]{var10, var5, var3, var11, var9, var1, var0, var12, var7, var13, var8, var2, var4, var6};
   }

   private MqttMessageType(int var3) {
      this.value = var3;
   }

   public static MqttMessageType valueOf(int var0) {
      MqttMessageType[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         MqttMessageType var4 = var3[var1];
         if (var4.value == var0) {
            return var4;
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("unknown message type: ");
      var5.append(var0);
      throw new IllegalArgumentException(var5.toString());
   }

   public int value() {
      return this.value;
   }
}
