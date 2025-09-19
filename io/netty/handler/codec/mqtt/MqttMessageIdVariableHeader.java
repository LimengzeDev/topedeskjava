package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttMessageIdVariableHeader {
   private final int messageId;

   private MqttMessageIdVariableHeader(int var1) {
      this.messageId = var1;
   }

   public static MqttMessageIdVariableHeader from(int var0) {
      if (var0 >= 1 && var0 <= 65535) {
         return new MqttMessageIdVariableHeader(var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("messageId: ");
         var1.append(var0);
         var1.append(" (expected: 1 ~ 65535)");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public int messageId() {
      return this.messageId;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("messageId=");
      var1.append(this.messageId);
      var1.append(']');
      return var1.toString();
   }
}
