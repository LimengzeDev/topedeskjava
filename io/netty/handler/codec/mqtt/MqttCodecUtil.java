package io.netty.handler.codec.mqtt;

import io.netty.handler.codec.DecoderException;

final class MqttCodecUtil {
   private static final int MAX_CLIENT_ID_LENGTH = 23;
   private static final int MIN_CLIENT_ID_LENGTH = 1;
   private static final char[] TOPIC_WILDCARDS = new char[]{'#', '+'};

   private MqttCodecUtil() {
   }

   static boolean isValidClientId(MqttVersion var0, String var1) {
      MqttVersion var4 = MqttVersion.MQTT_3_1;
      boolean var2 = false;
      boolean var3 = false;
      if (var0 == var4) {
         var2 = var3;
         if (var1 != null) {
            var2 = var3;
            if (var1.length() >= 1) {
               var2 = var3;
               if (var1.length() <= 23) {
                  var2 = true;
               }
            }
         }

         return var2;
      } else if (var0 == MqttVersion.MQTT_3_1_1) {
         if (var1 != null) {
            var2 = true;
         }

         return var2;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(var0);
         var5.append(" is unknown mqtt version");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   static boolean isValidMessageId(int var0) {
      boolean var1;
      if (var0 != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean isValidPublishTopicName(String var0) {
      char[] var3 = TOPIC_WILDCARDS;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var0.indexOf(var3[var1]) >= 0) {
            return false;
         }
      }

      return true;
   }

   static MqttFixedHeader resetUnusedFields(MqttFixedHeader var0) {
      switch (null.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType[var0.messageType().ordinal()]) {
         case 1:
         case 2:
         case 3:
            if (var0.isRetain()) {
               return new MqttFixedHeader(var0.messageType(), var0.isDup(), var0.qosLevel(), false, var0.remainingLength());
            }

            return var0;
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
            if (!var0.isDup() && var0.qosLevel() == MqttQoS.AT_MOST_ONCE && !var0.isRetain()) {
               return var0;
            }

            return new MqttFixedHeader(var0.messageType(), false, MqttQoS.AT_MOST_ONCE, false, var0.remainingLength());
         default:
            return var0;
      }
   }

   static MqttFixedHeader validateFixedHeader(MqttFixedHeader var0) {
      int var1 = null.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType[var0.messageType().ordinal()];
      if ((var1 == 1 || var1 == 2 || var1 == 3) && var0.qosLevel() != MqttQoS.AT_LEAST_ONCE) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0.messageType().name());
         var2.append(" message must have QoS 1");
         throw new DecoderException(var2.toString());
      } else {
         return var0;
      }
   }
}
