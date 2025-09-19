package io.netty.handler.codec.mqtt;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class MqttFixedHeader {
   private final boolean isDup;
   private final boolean isRetain;
   private final MqttMessageType messageType;
   private final MqttQoS qosLevel;
   private final int remainingLength;

   public MqttFixedHeader(MqttMessageType var1, boolean var2, MqttQoS var3, boolean var4, int var5) {
      this.messageType = (MqttMessageType)ObjectUtil.checkNotNull(var1, "messageType");
      this.isDup = var2;
      this.qosLevel = (MqttQoS)ObjectUtil.checkNotNull(var3, "qosLevel");
      this.isRetain = var4;
      this.remainingLength = var5;
   }

   public boolean isDup() {
      return this.isDup;
   }

   public boolean isRetain() {
      return this.isRetain;
   }

   public MqttMessageType messageType() {
      return this.messageType;
   }

   public MqttQoS qosLevel() {
      return this.qosLevel;
   }

   public int remainingLength() {
      return this.remainingLength;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("messageType=");
      var1.append(this.messageType);
      var1.append(", isDup=");
      var1.append(this.isDup);
      var1.append(", qosLevel=");
      var1.append(this.qosLevel);
      var1.append(", isRetain=");
      var1.append(this.isRetain);
      var1.append(", remainingLength=");
      var1.append(this.remainingLength);
      var1.append(']');
      return var1.toString();
   }
}
