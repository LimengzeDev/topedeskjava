package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;

public final class MqttUnsubscribePayload {
   private final List<String> topics;

   public MqttUnsubscribePayload(List<String> var1) {
      this.topics = Collections.unmodifiableList(var1);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var2.append('[');

      for(int var1 = 0; var1 < this.topics.size() - 1; ++var1) {
         var2.append("topicName = ");
         var2.append((String)this.topics.get(var1));
         var2.append(", ");
      }

      var2.append("topicName = ");
      List var3 = this.topics;
      var2.append((String)var3.get(var3.size() - 1));
      var2.append(']');
      return var2.toString();
   }

   public List<String> topics() {
      return this.topics;
   }
}
