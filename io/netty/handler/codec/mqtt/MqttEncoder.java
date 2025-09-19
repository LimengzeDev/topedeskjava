package io.netty.handler.codec.mqtt;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.EmptyArrays;
import java.util.Iterator;
import java.util.List;

@ChannelHandler.Sharable
public final class MqttEncoder extends MessageToMessageEncoder<MqttMessage> {
   public static final MqttEncoder INSTANCE = new MqttEncoder();

   private MqttEncoder() {
   }

   static ByteBuf doEncode(ByteBufAllocator var0, MqttMessage var1) {
      switch (null.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType[var1.fixedHeader().messageType().ordinal()]) {
         case 1:
            return encodeConnectMessage(var0, (MqttConnectMessage)var1);
         case 2:
            return encodeConnAckMessage(var0, (MqttConnAckMessage)var1);
         case 3:
            return encodePublishMessage(var0, (MqttPublishMessage)var1);
         case 4:
            return encodeSubscribeMessage(var0, (MqttSubscribeMessage)var1);
         case 5:
            return encodeUnsubscribeMessage(var0, (MqttUnsubscribeMessage)var1);
         case 6:
            return encodeSubAckMessage(var0, (MqttSubAckMessage)var1);
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
            return encodeMessageWithOnlySingleByteFixedHeaderAndMessageId(var0, var1);
         case 12:
         case 13:
         case 14:
            return encodeMessageWithOnlySingleByteFixedHeader(var0, var1);
         default:
            StringBuilder var2 = new StringBuilder();
            var2.append("Unknown message type: ");
            var2.append(var1.fixedHeader().messageType().value());
            throw new IllegalArgumentException(var2.toString());
      }
   }

   private static ByteBuf encodeConnAckMessage(ByteBufAllocator var0, MqttConnAckMessage var1) {
      ByteBuf var2 = var0.buffer(4);
      var2.writeByte(getFixedHeaderByte1(var1.fixedHeader()));
      var2.writeByte(2);
      var2.writeByte(var1.variableHeader().isSessionPresent());
      var2.writeByte(var1.variableHeader().connectReturnCode().byteValue());
      return var2;
   }

   private static ByteBuf encodeConnectMessage(ByteBufAllocator var0, MqttConnectMessage var1) {
      MqttFixedHeader var8 = var1.fixedHeader();
      MqttConnectVariableHeader var7 = var1.variableHeader();
      MqttConnectPayload var6 = var1.payload();
      MqttVersion var10 = MqttVersion.fromProtocolNameAndLevel(var7.name(), (byte)var7.version());
      if (!var7.hasUserName() && var7.hasPassword()) {
         throw new DecoderException("Without a username, the password MUST be not set");
      } else {
         String var13 = var6.clientIdentifier();
         if (MqttCodecUtil.isValidClientId(var10, var13)) {
            byte[] var9 = encodeStringUtf8(var13);
            int var3 = var9.length + 2 + 0;
            var13 = var6.willTopic();
            byte[] var14;
            if (var13 != null) {
               var14 = encodeStringUtf8(var13);
            } else {
               var14 = EmptyArrays.EMPTY_BYTES;
            }

            byte[] var4 = var6.willMessageInBytes();
            if (var4 == null) {
               var4 = EmptyArrays.EMPTY_BYTES;
            }

            int var2 = var3;
            if (var7.isWillFlag()) {
               var2 = var3 + var14.length + 2 + var4.length + 2;
            }

            String var5 = var6.userName();
            byte[] var15;
            if (var5 != null) {
               var15 = encodeStringUtf8(var5);
            } else {
               var15 = EmptyArrays.EMPTY_BYTES;
            }

            var3 = var2;
            if (var7.hasUserName()) {
               var3 = var2 + var15.length + 2;
            }

            byte[] var16 = var6.passwordInBytes();
            if (var16 == null) {
               var16 = EmptyArrays.EMPTY_BYTES;
            }

            var2 = var3;
            if (var7.hasPassword()) {
               var2 = var3 + var16.length + 2;
            }

            byte[] var17 = var10.protocolNameBytes();
            var2 += var17.length + 2 + 4;
            ByteBuf var12 = var0.buffer(getVariableLengthInt(var2) + 1 + var2);
            var12.writeByte(getFixedHeaderByte1(var8));
            writeVariableLengthInt(var12, var2);
            var12.writeShort(var17.length);
            var12.writeBytes(var17);
            var12.writeByte(var7.version());
            var12.writeByte(getConnVariableHeaderFlag(var7));
            var12.writeShort(var7.keepAliveTimeSeconds());
            var12.writeShort(var9.length);
            var12.writeBytes((byte[])var9, 0, var9.length);
            if (var7.isWillFlag()) {
               var12.writeShort(var14.length);
               var12.writeBytes((byte[])var14, 0, var14.length);
               var12.writeShort(var4.length);
               var12.writeBytes((byte[])var4, 0, var4.length);
            }

            if (var7.hasUserName()) {
               var12.writeShort(var15.length);
               var12.writeBytes((byte[])var15, 0, var15.length);
            }

            if (var7.hasPassword()) {
               var12.writeShort(var16.length);
               var12.writeBytes((byte[])var16, 0, var16.length);
            }

            return var12;
         } else {
            StringBuilder var11 = new StringBuilder();
            var11.append("invalid clientIdentifier: ");
            var11.append(var13);
            throw new MqttIdentifierRejectedException(var11.toString());
         }
      }
   }

   private static ByteBuf encodeMessageWithOnlySingleByteFixedHeader(ByteBufAllocator var0, MqttMessage var1) {
      MqttFixedHeader var3 = var1.fixedHeader();
      ByteBuf var2 = var0.buffer(2);
      var2.writeByte(getFixedHeaderByte1(var3));
      var2.writeByte(0);
      return var2;
   }

   private static ByteBuf encodeMessageWithOnlySingleByteFixedHeaderAndMessageId(ByteBufAllocator var0, MqttMessage var1) {
      MqttFixedHeader var3 = var1.fixedHeader();
      int var2 = ((MqttMessageIdVariableHeader)var1.variableHeader()).messageId();
      ByteBuf var4 = var0.buffer(getVariableLengthInt(2) + 1 + 2);
      var4.writeByte(getFixedHeaderByte1(var3));
      writeVariableLengthInt(var4, 2);
      var4.writeShort(var2);
      return var4;
   }

   private static ByteBuf encodePublishMessage(ByteBufAllocator var0, MqttPublishMessage var1) {
      MqttFixedHeader var5 = var1.fixedHeader();
      MqttPublishVariableHeader var4 = var1.variableHeader();
      ByteBuf var8 = var1.payload().duplicate();
      byte[] var6 = encodeStringUtf8(var4.topicName());
      int var3 = var6.length;
      int var2 = 2;
      if (var5.qosLevel().value() <= 0) {
         var2 = 0;
      }

      var2 = var3 + 2 + var2 + var8.readableBytes();
      ByteBuf var7 = var0.buffer(getVariableLengthInt(var2) + 1 + var2);
      var7.writeByte(getFixedHeaderByte1(var5));
      writeVariableLengthInt(var7, var2);
      var7.writeShort(var6.length);
      var7.writeBytes(var6);
      if (var5.qosLevel().value() > 0) {
         var7.writeShort(var4.messageId());
      }

      var7.writeBytes(var8);
      return var7;
   }

   private static byte[] encodeStringUtf8(String var0) {
      return var0.getBytes(CharsetUtil.UTF_8);
   }

   private static ByteBuf encodeSubAckMessage(ByteBufAllocator var0, MqttSubAckMessage var1) {
      int var2 = var1.payload().grantedQoSLevels().size() + 2;
      ByteBuf var3 = var0.buffer(getVariableLengthInt(var2) + 1 + var2);
      var3.writeByte(getFixedHeaderByte1(var1.fixedHeader()));
      writeVariableLengthInt(var3, var2);
      var3.writeShort(var1.variableHeader().messageId());
      Iterator var4 = var1.payload().grantedQoSLevels().iterator();

      while(var4.hasNext()) {
         var3.writeByte((Integer)var4.next());
      }

      return var3;
   }

   private static ByteBuf encodeSubscribeMessage(ByteBufAllocator var0, MqttSubscribeMessage var1) {
      MqttFixedHeader var4 = var1.fixedHeader();
      MqttMessageIdVariableHeader var3 = var1.variableHeader();
      MqttSubscribePayload var7 = var1.payload();
      Iterator var5 = var7.topicSubscriptions().iterator();

      int var2;
      for(var2 = 0; var5.hasNext(); var2 = var2 + encodeStringUtf8(((MqttTopicSubscription)var5.next()).topicName()).length + 2 + 1) {
      }

      var2 += 2;
      ByteBuf var6 = var0.buffer(getVariableLengthInt(var2) + 1 + var2);
      var6.writeByte(getFixedHeaderByte1(var4));
      writeVariableLengthInt(var6, var2);
      var6.writeShort(var3.messageId());
      Iterator var8 = var7.topicSubscriptions().iterator();

      while(var8.hasNext()) {
         MqttTopicSubscription var10 = (MqttTopicSubscription)var8.next();
         byte[] var9 = encodeStringUtf8(var10.topicName());
         var6.writeShort(var9.length);
         var6.writeBytes((byte[])var9, 0, var9.length);
         var6.writeByte(var10.qualityOfService().value());
      }

      return var6;
   }

   private static ByteBuf encodeUnsubscribeMessage(ByteBufAllocator var0, MqttUnsubscribeMessage var1) {
      MqttFixedHeader var4 = var1.fixedHeader();
      MqttMessageIdVariableHeader var3 = var1.variableHeader();
      MqttUnsubscribePayload var7 = var1.payload();
      Iterator var5 = var7.topics().iterator();

      int var2;
      for(var2 = 0; var5.hasNext(); var2 += encodeStringUtf8((String)var5.next()).length + 2) {
      }

      var2 += 2;
      ByteBuf var6 = var0.buffer(getVariableLengthInt(var2) + 1 + var2);
      var6.writeByte(getFixedHeaderByte1(var4));
      writeVariableLengthInt(var6, var2);
      var6.writeShort(var3.messageId());
      Iterator var9 = var7.topics().iterator();

      while(var9.hasNext()) {
         byte[] var8 = encodeStringUtf8((String)var9.next());
         var6.writeShort(var8.length);
         var6.writeBytes((byte[])var8, 0, var8.length);
      }

      return var6;
   }

   private static int getConnVariableHeaderFlag(MqttConnectVariableHeader var0) {
      int var2;
      if (var0.hasUserName()) {
         var2 = 128;
      } else {
         var2 = 0;
      }

      int var1 = var2;
      if (var0.hasPassword()) {
         var1 = var2 | 64;
      }

      var2 = var1;
      if (var0.isWillRetain()) {
         var2 = var1 | 32;
      }

      var2 |= (var0.willQos() & 3) << 3;
      var1 = var2;
      if (var0.isWillFlag()) {
         var1 = var2 | 4;
      }

      var2 = var1;
      if (var0.isCleanSession()) {
         var2 = var1 | 2;
      }

      return var2;
   }

   private static int getFixedHeaderByte1(MqttFixedHeader var0) {
      int var2 = var0.messageType().value() << 4 | 0;
      int var1 = var2;
      if (var0.isDup()) {
         var1 = var2 | 8;
      }

      var2 = var1 | var0.qosLevel().value() << 1;
      var1 = var2;
      if (var0.isRetain()) {
         var1 = var2 | 1;
      }

      return var1;
   }

   private static int getVariableLengthInt(int var0) {
      int var1 = 0;

      int var2;
      int var3;
      do {
         var2 = var0 / 128;
         var3 = var1 + 1;
         var1 = var3;
         var0 = var2;
      } while(var2 > 0);

      return var3;
   }

   private static void writeVariableLengthInt(ByteBuf var0, int var1) {
      int var2;
      do {
         int var3 = var1 % 128;
         var2 = var1 / 128;
         var1 = var3;
         if (var2 > 0) {
            var1 = var3 | 128;
         }

         var0.writeByte(var1);
         var1 = var2;
      } while(var2 > 0);

   }

   protected void encode(ChannelHandlerContext var1, MqttMessage var2, List<Object> var3) throws Exception {
      var3.add(doEncode(var1.alloc(), var2));
   }
}
