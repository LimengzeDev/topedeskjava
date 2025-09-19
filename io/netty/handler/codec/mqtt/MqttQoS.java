package io.netty.handler.codec.mqtt;

public enum MqttQoS {
   private static final MqttQoS[] $VALUES;
   AT_LEAST_ONCE,
   AT_MOST_ONCE,
   EXACTLY_ONCE,
   FAILURE;

   private final int value;

   static {
      MqttQoS var2 = new MqttQoS("AT_MOST_ONCE", 0, 0);
      AT_MOST_ONCE = var2;
      MqttQoS var0 = new MqttQoS("AT_LEAST_ONCE", 1, 1);
      AT_LEAST_ONCE = var0;
      MqttQoS var3 = new MqttQoS("EXACTLY_ONCE", 2, 2);
      EXACTLY_ONCE = var3;
      MqttQoS var1 = new MqttQoS("FAILURE", 3, 128);
      FAILURE = var1;
      $VALUES = new MqttQoS[]{var2, var0, var3, var1};
   }

   private MqttQoS(int var3) {
      this.value = var3;
   }

   public static MqttQoS valueOf(int var0) {
      MqttQoS[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         MqttQoS var3 = var4[var1];
         if (var3.value == var0) {
            return var3;
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("invalid QoS: ");
      var5.append(var0);
      throw new IllegalArgumentException(var5.toString());
   }

   public int value() {
      return this.value;
   }
}
