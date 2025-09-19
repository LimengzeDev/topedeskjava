package io.netty.handler.codec.mqtt;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;

public enum MqttVersion {
   private static final MqttVersion[] $VALUES;
   MQTT_3_1,
   MQTT_3_1_1;

   private final byte level;
   private final String name;

   static {
      MqttVersion var0 = new MqttVersion("MQTT_3_1", 0, "MQIsdp", (byte)3);
      MQTT_3_1 = var0;
      MqttVersion var1 = new MqttVersion("MQTT_3_1_1", 1, "MQTT", (byte)4);
      MQTT_3_1_1 = var1;
      $VALUES = new MqttVersion[]{var0, var1};
   }

   private MqttVersion(String var3, byte var4) {
      this.name = (String)ObjectUtil.checkNotNull(var3, "protocolName");
      this.level = var4;
   }

   public static MqttVersion fromProtocolNameAndLevel(String var0, byte var1) {
      MqttVersion[] var4 = values();
      int var3 = var4.length;

      StringBuilder var6;
      for(int var2 = 0; var2 < var3; ++var2) {
         MqttVersion var5 = var4[var2];
         if (var5.name.equals(var0)) {
            if (var5.level == var1) {
               return var5;
            }

            var6 = new StringBuilder();
            var6.append(var0);
            var6.append(" and ");
            var6.append(var1);
            var6.append(" are not match");
            throw new MqttUnacceptableProtocolVersionException(var6.toString());
         }
      }

      var6 = new StringBuilder();
      var6.append(var0);
      var6.append("is unknown protocol name");
      throw new MqttUnacceptableProtocolVersionException(var6.toString());
   }

   public byte protocolLevel() {
      return this.level;
   }

   public String protocolName() {
      return this.name;
   }

   public byte[] protocolNameBytes() {
      return this.name.getBytes(CharsetUtil.UTF_8);
   }
}
