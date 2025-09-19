package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttPublishVariableHeader {
   private final int packetId;
   private final String topicName;

   public MqttPublishVariableHeader(String var1, int var2) {
      this.topicName = var1;
      this.packetId = var2;
   }

   @Deprecated
   public int messageId() {
      return this.packetId;
   }

   public int packetId() {
      return this.packetId;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("topicName=");
      var1.append(this.topicName);
      var1.append(", packetId=");
      var1.append(this.packetId);
      var1.append(']');
      return var1.toString();
   }

   public String topicName() {
      return this.topicName;
   }
}
