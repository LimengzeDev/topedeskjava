package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;

public final class MqttSubscribePayload {
   private final List<MqttTopicSubscription> topicSubscriptions;

   public MqttSubscribePayload(List<MqttTopicSubscription> var1) {
      this.topicSubscriptions = Collections.unmodifiableList(var1);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var2.append('[');

      for(int var1 = 0; var1 < this.topicSubscriptions.size() - 1; ++var1) {
         var2.append(this.topicSubscriptions.get(var1));
         var2.append(", ");
      }

      List var3 = this.topicSubscriptions;
      var2.append(var3.get(var3.size() - 1));
      var2.append(']');
      return var2.toString();
   }

   public List<MqttTopicSubscription> topicSubscriptions() {
      return this.topicSubscriptions;
   }
}
