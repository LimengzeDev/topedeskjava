package io.netty.handler.codec.mqtt;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderResult;

public final class MqttMessageFactory {
   private MqttMessageFactory() {
   }

   public static MqttMessage newInvalidMessage(Throwable var0) {
      return new MqttMessage((MqttFixedHeader)null, (Object)null, (Object)null, DecoderResult.failure(var0));
   }

   public static MqttMessage newMessage(MqttFixedHeader var0, Object var1, Object var2) {
      switch (null.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType[var0.messageType().ordinal()]) {
         case 1:
            return new MqttConnectMessage(var0, (MqttConnectVariableHeader)var1, (MqttConnectPayload)var2);
         case 2:
            return new MqttConnAckMessage(var0, (MqttConnAckVariableHeader)var1);
         case 3:
            return new MqttSubscribeMessage(var0, (MqttMessageIdVariableHeader)var1, (MqttSubscribePayload)var2);
         case 4:
            return new MqttSubAckMessage(var0, (MqttMessageIdVariableHeader)var1, (MqttSubAckPayload)var2);
         case 5:
            return new MqttUnsubAckMessage(var0, (MqttMessageIdVariableHeader)var1);
         case 6:
            return new MqttUnsubscribeMessage(var0, (MqttMessageIdVariableHeader)var1, (MqttUnsubscribePayload)var2);
         case 7:
            return new MqttPublishMessage(var0, (MqttPublishVariableHeader)var1, (ByteBuf)var2);
         case 8:
            return new MqttPubAckMessage(var0, (MqttMessageIdVariableHeader)var1);
         case 9:
         case 10:
         case 11:
            return new MqttMessage(var0, var1);
         case 12:
         case 13:
         case 14:
            return new MqttMessage(var0);
         default:
            StringBuilder var3 = new StringBuilder();
            var3.append("unknown message type: ");
            var3.append(var0.messageType());
            throw new IllegalArgumentException(var3.toString());
      }
   }
}
