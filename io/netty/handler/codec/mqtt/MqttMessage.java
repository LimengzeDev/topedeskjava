package io.netty.handler.codec.mqtt;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.StringUtil;

public class MqttMessage {
   private final DecoderResult decoderResult;
   private final MqttFixedHeader mqttFixedHeader;
   private final Object payload;
   private final Object variableHeader;

   public MqttMessage(MqttFixedHeader var1) {
      this(var1, (Object)null, (Object)null);
   }

   public MqttMessage(MqttFixedHeader var1, Object var2) {
      this(var1, var2, (Object)null);
   }

   public MqttMessage(MqttFixedHeader var1, Object var2, Object var3) {
      this(var1, var2, var3, DecoderResult.SUCCESS);
   }

   public MqttMessage(MqttFixedHeader var1, Object var2, Object var3, DecoderResult var4) {
      this.mqttFixedHeader = var1;
      this.variableHeader = var2;
      this.payload = var3;
      this.decoderResult = var4;
   }

   public DecoderResult decoderResult() {
      return this.decoderResult;
   }

   public MqttFixedHeader fixedHeader() {
      return this.mqttFixedHeader;
   }

   public Object payload() {
      return this.payload;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var3.append('[');
      var3.append("fixedHeader=");
      MqttFixedHeader var1 = this.fixedHeader();
      String var2 = "";
      String var4;
      if (var1 != null) {
         var4 = this.fixedHeader().toString();
      } else {
         var4 = "";
      }

      var3.append(var4);
      var3.append(", variableHeader=");
      if (this.variableHeader() != null) {
         var4 = this.variableHeader.toString();
      } else {
         var4 = "";
      }

      var3.append(var4);
      var3.append(", payload=");
      var4 = var2;
      if (this.payload() != null) {
         var4 = this.payload.toString();
      }

      var3.append(var4);
      var3.append(']');
      return var3.toString();
   }

   public Object variableHeader() {
      return this.variableHeader;
   }
}
