package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class MqttSubAckPayload {
   private final List<Integer> grantedQoSLevels;

   public MqttSubAckPayload(Iterable<Integer> var1) {
      Objects.requireNonNull(var1, "grantedQoSLevels");
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Integer var4 = (Integer)var3.next();
         if (var4 == null) {
            break;
         }

         var2.add(var4);
      }

      this.grantedQoSLevels = Collections.unmodifiableList(var2);
   }

   public MqttSubAckPayload(int... var1) {
      Objects.requireNonNull(var1, "grantedQoSLevels");
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(var1[var2]);
      }

      this.grantedQoSLevels = Collections.unmodifiableList(var4);
   }

   public List<Integer> grantedQoSLevels() {
      return this.grantedQoSLevels;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("grantedQoSLevels=");
      var1.append(this.grantedQoSLevels);
      var1.append(']');
      return var1.toString();
   }
}
