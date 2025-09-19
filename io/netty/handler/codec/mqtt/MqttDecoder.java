package io.netty.handler.codec.mqtt;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.CharsetUtil;
import java.util.ArrayList;
import java.util.List;

public final class MqttDecoder extends ReplayingDecoder<DecoderState> {
   private static final int DEFAULT_MAX_BYTES_IN_MESSAGE = 8092;
   private int bytesRemainingInVariablePart;
   private final int maxBytesInMessage;
   private MqttFixedHeader mqttFixedHeader;
   private Object variableHeader;

   public MqttDecoder() {
      this(8092);
   }

   public MqttDecoder(int var1) {
      super(MqttDecoder.DecoderState.READ_FIXED_HEADER);
      this.maxBytesInMessage = var1;
   }

   private static Result<byte[]> decodeByteArray(ByteBuf var0) {
      Result var2 = decodeMsbLsb(var0);
      int var1 = (Integer)var2.value;
      byte[] var3 = new byte[var1];
      var0.readBytes(var3);
      return new Result(var3, var2.numberOfBytesConsumed + var1);
   }

   private static Result<MqttConnAckVariableHeader> decodeConnAckVariableHeader(ByteBuf var0) {
      short var1 = var0.readUnsignedByte();
      boolean var2 = true;
      if ((var1 & 1) != 1) {
         var2 = false;
      }

      return new Result(new MqttConnAckVariableHeader(MqttConnectReturnCode.valueOf(var0.readByte()), var2), 2);
   }

   private static Result<MqttConnectPayload> decodeConnectionPayload(ByteBuf var0, MqttConnectVariableHeader var1) {
      Result var9 = decodeString(var0);
      String var5 = (String)var9.value;
      if (MqttCodecUtil.isValidClientId(MqttVersion.fromProtocolNameAndLevel(var1.name(), (byte)var1.version()), var5)) {
         int var2 = var9.numberOfBytesConsumed;
         boolean var4 = var1.isWillFlag();
         Object var8 = null;
         Result var6;
         Result var7;
         if (var4) {
            var7 = decodeString(var0, 0, 32767);
            int var3 = var7.numberOfBytesConsumed;
            var6 = decodeByteArray(var0);
            var2 = var2 + var3 + var6.numberOfBytesConsumed;
         } else {
            var7 = null;
            var6 = null;
         }

         Result var13;
         if (var1.hasUserName()) {
            var13 = decodeString(var0);
            var2 += var13.numberOfBytesConsumed;
         } else {
            var13 = null;
         }

         Result var11;
         if (var1.hasPassword()) {
            var11 = decodeByteArray(var0);
            var2 += var11.numberOfBytesConsumed;
         } else {
            var11 = null;
         }

         String var16 = (String)var9.value;
         String var12;
         if (var7 != null) {
            var12 = (String)var7.value;
         } else {
            var12 = null;
         }

         byte[] var14;
         if (var6 != null) {
            var14 = (byte[])var6.value;
         } else {
            var14 = null;
         }

         if (var13 != null) {
            var5 = (String)var13.value;
         } else {
            var5 = null;
         }

         byte[] var15 = (byte[])var8;
         if (var11 != null) {
            var15 = (byte[])var11.value;
         }

         return new Result(new MqttConnectPayload(var16, var12, var14, var5, var15), var2);
      } else {
         StringBuilder var10 = new StringBuilder();
         var10.append("invalid clientIdentifier: ");
         var10.append(var5);
         throw new MqttIdentifierRejectedException(var10.toString());
      }
   }

   private static Result<MqttConnectVariableHeader> decodeConnectionVariableHeader(ByteBuf var0) {
      Result var11 = decodeString(var0);
      int var3 = var11.numberOfBytesConsumed;
      byte var1 = var0.readByte();
      boolean var2 = true;
      MqttVersion var13 = MqttVersion.fromProtocolNameAndLevel((String)var11.value, var1);
      short var4 = var0.readUnsignedByte();
      Result var12 = decodeMsbLsb(var0);
      int var5 = var12.numberOfBytesConsumed;
      boolean var6;
      if ((var4 & 128) == 128) {
         var6 = true;
      } else {
         var6 = false;
      }

      boolean var7;
      if ((var4 & 64) == 64) {
         var7 = true;
      } else {
         var7 = false;
      }

      boolean var8;
      if ((var4 & 32) == 32) {
         var8 = true;
      } else {
         var8 = false;
      }

      boolean var9;
      if ((var4 & 4) == 4) {
         var9 = true;
      } else {
         var9 = false;
      }

      boolean var10;
      if ((var4 & 2) == 2) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (var13 == MqttVersion.MQTT_3_1_1) {
         if ((var4 & 1) != 0) {
            var2 = false;
         }

         if (!var2) {
            throw new DecoderException("non-zero reserved flag");
         }
      }

      return new Result(new MqttConnectVariableHeader(var13.protocolName(), var13.protocolLevel(), var6, var7, var8, (var4 & 24) >> 3, var9, var10, (Integer)var12.value), var3 + 1 + 1 + var5);
   }

   private static MqttFixedHeader decodeFixedHeader(ByteBuf var0) {
      short var4 = var0.readUnsignedByte();
      MqttMessageType var8 = MqttMessageType.valueOf(var4 >> 4);
      int var3 = 0;
      boolean var6;
      if ((var4 & 8) == 8) {
         var6 = true;
      } else {
         var6 = false;
      }

      boolean var7;
      if ((var4 & 1) != 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      int var2 = 0;
      int var1 = 1;

      int var5;
      do {
         var5 = var0.readUnsignedByte();
         var3 += (var5 & 127) * var1;
         var1 *= 128;
         ++var2;
         var5 &= 128;
      } while(var5 != 0 && var2 < 4);

      if (var2 == 4 && var5 != 0) {
         StringBuilder var9 = new StringBuilder();
         var9.append("remaining length exceeds 4 digits (");
         var9.append(var8);
         var9.append(')');
         throw new DecoderException(var9.toString());
      } else {
         return MqttCodecUtil.validateFixedHeader(MqttCodecUtil.resetUnusedFields(new MqttFixedHeader(var8, var6, MqttQoS.valueOf((var4 & 6) >> 1), var7, var3)));
      }
   }

   private static Result<Integer> decodeMessageId(ByteBuf var0) {
      Result var2 = decodeMsbLsb(var0);
      if (MqttCodecUtil.isValidMessageId((Integer)var2.value)) {
         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("invalid messageId: ");
         var1.append(var2.value);
         throw new DecoderException(var1.toString());
      }
   }

   private static Result<MqttMessageIdVariableHeader> decodeMessageIdVariableHeader(ByteBuf var0) {
      Result var1 = decodeMessageId(var0);
      return new Result(MqttMessageIdVariableHeader.from((Integer)var1.value), var1.numberOfBytesConsumed);
   }

   private static Result<Integer> decodeMsbLsb(ByteBuf var0) {
      return decodeMsbLsb(var0, 0, 65535);
   }

   private static Result<Integer> decodeMsbLsb(ByteBuf var0, int var1, int var2) {
      int var3 = var0.readUnsignedByte();
      var3 = var0.readUnsignedByte() | var3 << 8;
      if (var3 >= var1) {
         var1 = var3;
         if (var3 <= var2) {
            return new Result(var1, 2);
         }
      }

      var1 = -1;
      return new Result(var1, 2);
   }

   private static Result<?> decodePayload(ByteBuf var0, MqttMessageType var1, int var2, Object var3) {
      int var4 = null.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 11) {
            if (var4 != 3) {
               if (var4 != 4) {
                  return var4 != 5 ? new Result((Object)null, 0) : decodeSubackPayload(var0, var2);
               } else {
                  return decodeUnsubscribePayload(var0, var2);
               }
            } else {
               return decodeSubscribePayload(var0, var2);
            }
         } else {
            return decodePublishPayload(var0, var2);
         }
      } else {
         return decodeConnectionPayload(var0, (MqttConnectVariableHeader)var3);
      }
   }

   private static Result<ByteBuf> decodePublishPayload(ByteBuf var0, int var1) {
      return new Result(var0.readRetainedSlice(var1), var1);
   }

   private static Result<MqttPublishVariableHeader> decodePublishVariableHeader(ByteBuf var0, MqttFixedHeader var1) {
      Result var5 = decodeString(var0);
      if (MqttCodecUtil.isValidPublishTopicName((String)var5.value)) {
         int var4 = var5.numberOfBytesConsumed;
         int var3 = -1;
         int var2 = var4;
         if (var1.qosLevel().value() > 0) {
            Result var7 = decodeMessageId(var0);
            var3 = (Integer)var7.value;
            var2 = var4 + var7.numberOfBytesConsumed;
         }

         return new Result(new MqttPublishVariableHeader((String)var5.value, var3), var2);
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("invalid publish topic name: ");
         var6.append((String)var5.value);
         var6.append(" (contains wildcards)");
         throw new DecoderException(var6.toString());
      }
   }

   private static Result<String> decodeString(ByteBuf var0) {
      return decodeString(var0, 0, Integer.MAX_VALUE);
   }

   private static Result<String> decodeString(ByteBuf var0, int var1, int var2) {
      Result var5 = decodeMsbLsb(var0);
      int var4 = (Integer)var5.value;
      int var3 = var5.numberOfBytesConsumed;
      if (var4 >= var1 && var4 <= var2) {
         String var6 = var0.toString(var0.readerIndex(), var4, CharsetUtil.UTF_8);
         var0.skipBytes(var4);
         return new Result(var6, var3 + var4);
      } else {
         var0.skipBytes(var4);
         return new Result((Object)null, var3 + var4);
      }
   }

   private static Result<MqttSubAckPayload> decodeSubackPayload(ByteBuf var0, int var1) {
      ArrayList var5 = new ArrayList();
      int var2 = 0;

      while(var2 < var1) {
         short var4 = var0.readUnsignedByte();
         int var3 = var4;
         if (var4 != MqttQoS.FAILURE.value()) {
            var3 = var4 & 3;
         }

         ++var2;
         var5.add(var3);
      }

      return new Result(new MqttSubAckPayload(var5), var2);
   }

   private static Result<MqttSubscribePayload> decodeSubscribePayload(ByteBuf var0, int var1) {
      ArrayList var5 = new ArrayList();
      int var2 = 0;

      while(var2 < var1) {
         Result var6 = decodeString(var0);
         int var4 = var6.numberOfBytesConsumed;
         short var3 = var0.readUnsignedByte();
         var2 = var2 + var4 + 1;
         var5.add(new MqttTopicSubscription((String)var6.value, MqttQoS.valueOf(var3 & 3)));
      }

      return new Result(new MqttSubscribePayload(var5), var2);
   }

   private static Result<MqttUnsubscribePayload> decodeUnsubscribePayload(ByteBuf var0, int var1) {
      ArrayList var3 = new ArrayList();
      int var2 = 0;

      while(var2 < var1) {
         Result var4 = decodeString(var0);
         var2 += var4.numberOfBytesConsumed;
         var3.add(var4.value);
      }

      return new Result(new MqttUnsubscribePayload(var3), var2);
   }

   private static Result<?> decodeVariableHeader(ByteBuf var0, MqttFixedHeader var1) {
      switch (null.$SwitchMap$io$netty$handler$codec$mqtt$MqttMessageType[var1.messageType().ordinal()]) {
         case 1:
            return decodeConnectionVariableHeader(var0);
         case 2:
            return decodeConnAckVariableHeader(var0);
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
            return decodeMessageIdVariableHeader(var0);
         case 11:
            return decodePublishVariableHeader(var0, var1);
         case 12:
         case 13:
         case 14:
            return new Result((Object)null, 0);
         default:
            return new Result((Object)null, 0);
      }
   }

   private MqttMessage invalidMessage(Throwable var1) {
      this.checkpoint(MqttDecoder.DecoderState.BAD_MESSAGE);
      return MqttMessageFactory.newInvalidMessage(var1);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var12;
      Exception var10000;
      label69: {
         int var4;
         Result var14;
         boolean var10001;
         label65: {
            var4 = null.$SwitchMap$io$netty$handler$codec$mqtt$MqttDecoder$DecoderState[((DecoderState)this.state()).ordinal()];
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     if (var4 != 4) {
                        throw new Error();
                     }

                     var2.skipBytes(this.actualReadableBytes());
                     return;
                  }
                  break label65;
               }
            } else {
               try {
                  MqttFixedHeader var11 = decodeFixedHeader(var2);
                  this.mqttFixedHeader = var11;
                  this.bytesRemainingInVariablePart = var11.remainingLength();
                  this.checkpoint(MqttDecoder.DecoderState.READ_VARIABLE_HEADER);
               } catch (Exception var5) {
                  var3.add(this.invalidMessage(var5));
                  return;
               }
            }

            label53: {
               try {
                  if (this.bytesRemainingInVariablePart <= this.maxBytesInMessage) {
                     var14 = decodeVariableHeader(var2, this.mqttFixedHeader);
                     this.variableHeader = var14.value;
                     this.bytesRemainingInVariablePart -= var14.numberOfBytesConsumed;
                     this.checkpoint(MqttDecoder.DecoderState.READ_PAYLOAD);
                     break label65;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label53;
               }

               try {
                  StringBuilder var13 = new StringBuilder();
                  var13.append("too large message: ");
                  var13.append(this.bytesRemainingInVariablePart);
                  var13.append(" bytes");
                  DecoderException var15 = new DecoderException(var13.toString());
                  throw var15;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            var12 = var10000;
            var3.add(this.invalidMessage(var12));
            return;
         }

         try {
            var14 = decodePayload(var2, this.mqttFixedHeader.messageType(), this.bytesRemainingInVariablePart, this.variableHeader);
            var4 = this.bytesRemainingInVariablePart - var14.numberOfBytesConsumed;
            this.bytesRemainingInVariablePart = var4;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label69;
         }

         if (var4 != 0) {
            try {
               StringBuilder var16 = new StringBuilder();
               var16.append("non-zero remaining payload bytes: ");
               var16.append(this.bytesRemainingInVariablePart);
               var16.append(" (");
               var16.append(this.mqttFixedHeader.messageType());
               var16.append(')');
               DecoderException var18 = new DecoderException(var16.toString());
               throw var18;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         } else {
            try {
               this.checkpoint(MqttDecoder.DecoderState.READ_FIXED_HEADER);
               MqttMessage var17 = MqttMessageFactory.newMessage(this.mqttFixedHeader, this.variableHeader, var14.value);
               this.mqttFixedHeader = null;
               this.variableHeader = null;
               var3.add(var17);
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label69;
            }

            return;
         }
      }

      var12 = var10000;
      var3.add(this.invalidMessage(var12));
   }

   static enum DecoderState {
      private static final DecoderState[] $VALUES;
      BAD_MESSAGE,
      READ_FIXED_HEADER,
      READ_PAYLOAD,
      READ_VARIABLE_HEADER;

      static {
         DecoderState var0 = new DecoderState("READ_FIXED_HEADER", 0);
         READ_FIXED_HEADER = var0;
         DecoderState var1 = new DecoderState("READ_VARIABLE_HEADER", 1);
         READ_VARIABLE_HEADER = var1;
         DecoderState var2 = new DecoderState("READ_PAYLOAD", 2);
         READ_PAYLOAD = var2;
         DecoderState var3 = new DecoderState("BAD_MESSAGE", 3);
         BAD_MESSAGE = var3;
         $VALUES = new DecoderState[]{var0, var1, var2, var3};
      }
   }

   private static final class Result<T> {
      private final int numberOfBytesConsumed;
      private final T value;

      Result(T var1, int var2) {
         this.value = var1;
         this.numberOfBytesConsumed = var2;
      }
   }
}
