package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttTopicSubscription {
   private final MqttQoS qualityOfService;
   private final String topicFilter;

   public MqttTopicSubscription(String var1, MqttQoS var2) {
      this.topicFilter = var1;
      this.qualityOfService = var2;
   }

   public MqttQoS qualityOfService() {
      return this.qualityOfService;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("topicFilter=");
      var1.append(this.topicFilter);
      var1.append(", qualityOfService=");
      var1.append(this.qualityOfService);
      var1.append(']');
      return var1.toString();
   }

   public String topicName() {
      return this.topicFilter;
   }
}
