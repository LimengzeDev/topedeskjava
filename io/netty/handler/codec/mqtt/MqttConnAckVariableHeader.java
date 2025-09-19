package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttConnAckVariableHeader {
   private final MqttConnectReturnCode connectReturnCode;
   private final boolean sessionPresent;

   public MqttConnAckVariableHeader(MqttConnectReturnCode var1, boolean var2) {
      this.connectReturnCode = var1;
      this.sessionPresent = var2;
   }

   public MqttConnectReturnCode connectReturnCode() {
      return this.connectReturnCode;
   }

   public boolean isSessionPresent() {
      return this.sessionPresent;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("connectReturnCode=");
      var1.append(this.connectReturnCode);
      var1.append(", sessionPresent=");
      var1.append(this.sessionPresent);
      var1.append(']');
      return var1.toString();
   }
}
