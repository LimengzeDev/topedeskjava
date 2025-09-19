package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import java.util.List;

public final class RedisDecoder extends ByteToMessageDecoder {
   private final boolean decodeInlineCommands;
   private final int maxInlineMessageLength;
   private final RedisMessagePool messagePool;
   private int remainingBulkLength;
   private State state;
   private final ToPositiveLongProcessor toPositiveLongProcessor;
   private RedisMessageType type;

   public RedisDecoder() {
      this(false);
   }

   public RedisDecoder(int var1, RedisMessagePool var2) {
      this(var1, var2, false);
   }

   public RedisDecoder(int var1, RedisMessagePool var2, boolean var3) {
      this.toPositiveLongProcessor = new ToPositiveLongProcessor();
      this.state = RedisDecoder.State.DECODE_TYPE;
      if (var1 > 0 && var1 <= 536870912) {
         this.maxInlineMessageLength = var1;
         this.messagePool = var2;
         this.decodeInlineCommands = var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("maxInlineMessageLength: ");
         var4.append(var1);
         var4.append(" (expected: <= ");
         var4.append(536870912);
         var4.append(")");
         throw new RedisCodecException(var4.toString());
      }
   }

   public RedisDecoder(boolean var1) {
      this(65536, FixedRedisMessagePool.INSTANCE, var1);
   }

   private boolean decodeBulkString(ByteBuf var1, List<Object> var2) throws Exception {
      int var3 = this.remainingBulkLength;
      if (var3 != -1) {
         if (var3 != 0) {
            var2.add(new BulkStringHeaderRedisMessage(var3));
            this.state = RedisDecoder.State.DECODE_BULK_STRING_CONTENT;
            return this.decodeBulkStringContent(var1, var2);
         } else {
            this.state = RedisDecoder.State.DECODE_BULK_STRING_EOL;
            return this.decodeBulkStringEndOfLine(var1, var2);
         }
      } else {
         var2.add(FullBulkStringRedisMessage.NULL_INSTANCE);
         this.resetDecoder();
         return true;
      }
   }

   private boolean decodeBulkStringContent(ByteBuf var1, List<Object> var2) throws Exception {
      int var3 = var1.readableBytes();
      if (var3 != 0) {
         int var4 = this.remainingBulkLength;
         if (var4 != 0 || var3 >= 2) {
            if (var3 >= var4 + 2) {
               ByteBuf var5 = var1.readSlice(var4);
               readEndOfLine(var1);
               var2.add(new DefaultLastBulkStringRedisContent(var5.retain()));
               this.resetDecoder();
               return true;
            }

            var3 = Math.min(var4, var3);
            this.remainingBulkLength -= var3;
            var2.add(new DefaultBulkStringRedisContent(var1.readSlice(var3).retain()));
            return true;
         }
      }

      return false;
   }

   private boolean decodeBulkStringEndOfLine(ByteBuf var1, List<Object> var2) throws Exception {
      if (var1.readableBytes() < 2) {
         return false;
      } else {
         readEndOfLine(var1);
         var2.add(FullBulkStringRedisMessage.EMPTY_INSTANCE);
         this.resetDecoder();
         return true;
      }
   }

   private boolean decodeInline(ByteBuf var1, List<Object> var2) throws Exception {
      ByteBuf var3 = readLine(var1);
      if (var3 == null) {
         if (var1.readableBytes() <= this.maxInlineMessageLength) {
            return false;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("length: ");
            var4.append(var1.readableBytes());
            var4.append(" (expected: <= ");
            var4.append(this.maxInlineMessageLength);
            var4.append(")");
            throw new RedisCodecException(var4.toString());
         }
      } else {
         var2.add(this.newInlineRedisMessage(this.type, var3));
         this.resetDecoder();
         return true;
      }
   }

   private boolean decodeLength(ByteBuf var1, List<Object> var2) throws Exception {
      ByteBuf var6 = readLine(var1);
      if (var6 == null) {
         return false;
      } else {
         long var4 = this.parseRedisNumber(var6);
         StringBuilder var7;
         if (var4 >= -1L) {
            int var3 = null.$SwitchMap$io$netty$handler$codec$redis$RedisMessageType[this.type.ordinal()];
            if (var3 != 1) {
               if (var3 == 2) {
                  if (var4 <= 536870912L) {
                     this.remainingBulkLength = (int)var4;
                     return this.decodeBulkString(var1, var2);
                  } else {
                     var7 = new StringBuilder();
                     var7.append("length: ");
                     var7.append(var4);
                     var7.append(" (expected: <= ");
                     var7.append(536870912);
                     var7.append(")");
                     throw new RedisCodecException(var7.toString());
                  }
               } else {
                  var7 = new StringBuilder();
                  var7.append("bad type: ");
                  var7.append(this.type);
                  throw new RedisCodecException(var7.toString());
               }
            } else {
               var2.add(new ArrayHeaderRedisMessage(var4));
               this.resetDecoder();
               return true;
            }
         } else {
            var7 = new StringBuilder();
            var7.append("length: ");
            var7.append(var4);
            var7.append(" (expected: >= ");
            var7.append(-1);
            var7.append(")");
            throw new RedisCodecException(var7.toString());
         }
      }
   }

   private boolean decodeType(ByteBuf var1) throws Exception {
      if (!var1.isReadable()) {
         return false;
      } else {
         RedisMessageType var2 = RedisMessageType.readFrom(var1, this.decodeInlineCommands);
         this.type = var2;
         State var3;
         if (var2.isInline()) {
            var3 = RedisDecoder.State.DECODE_INLINE;
         } else {
            var3 = RedisDecoder.State.DECODE_LENGTH;
         }

         this.state = var3;
         return true;
      }
   }

   private RedisMessage newInlineRedisMessage(RedisMessageType var1, ByteBuf var2) {
      int var3 = null.$SwitchMap$io$netty$handler$codec$redis$RedisMessageType[var1.ordinal()];
      if (var3 != 3) {
         if (var3 != 4) {
            if (var3 != 5) {
               if (var3 == 6) {
                  IntegerRedisMessage var7 = this.messagePool.getInteger(var2);
                  if (var7 == null) {
                     var7 = new IntegerRedisMessage(this.parseRedisNumber(var2));
                  }

                  return var7;
               } else {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("bad type: ");
                  var6.append(var1);
                  throw new RedisCodecException(var6.toString());
               }
            } else {
               ErrorRedisMessage var5 = this.messagePool.getError(var2);
               if (var5 == null) {
                  var5 = new ErrorRedisMessage(var2.toString(CharsetUtil.UTF_8));
               }

               return var5;
            }
         } else {
            SimpleStringRedisMessage var4 = this.messagePool.getSimpleString(var2);
            if (var4 == null) {
               var4 = new SimpleStringRedisMessage(var2.toString(CharsetUtil.UTF_8));
            }

            return var4;
         }
      } else {
         return new InlineCommandRedisMessage(var2.toString(CharsetUtil.UTF_8));
      }
   }

   private long parsePositiveNumber(ByteBuf var1) {
      this.toPositiveLongProcessor.reset();
      var1.forEachByte(this.toPositiveLongProcessor);
      return this.toPositiveLongProcessor.content();
   }

   private long parseRedisNumber(ByteBuf var1) {
      int var3 = var1.readableBytes();
      byte var2;
      if (var3 > 0 && var1.getByte(var1.readerIndex()) == 45) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      StringBuilder var4;
      if (var3 > var2) {
         if (var3 <= var2 + 19) {
            return var2 != 0 ? -this.parsePositiveNumber(var1.skipBytes(var2)) : this.parsePositiveNumber(var1);
         } else {
            var4 = new StringBuilder();
            var4.append("too many characters to be a valid RESP Integer: ");
            var4.append(var1.toString(CharsetUtil.US_ASCII));
            throw new RedisCodecException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("no number to parse: ");
         var4.append(var1.toString(CharsetUtil.US_ASCII));
         throw new RedisCodecException(var4.toString());
      }
   }

   private static void readEndOfLine(ByteBuf var0) {
      short var1 = var0.readShort();
      if (RedisConstants.EOL_SHORT != var1) {
         byte[] var2 = RedisCodecUtil.shortToBytes(var1);
         StringBuilder var3 = new StringBuilder();
         var3.append("delimiter: [");
         var3.append(var2[0]);
         var3.append(",");
         var3.append(var2[1]);
         var3.append("] (expected: \\r\\n)");
         throw new RedisCodecException(var3.toString());
      }
   }

   private static ByteBuf readLine(ByteBuf var0) {
      if (!var0.isReadable(2)) {
         return null;
      } else {
         int var1 = var0.forEachByte(ByteProcessor.FIND_LF);
         if (var1 < 0) {
            return null;
         } else {
            ByteBuf var2 = var0.readSlice(var1 - var0.readerIndex() - 1);
            readEndOfLine(var0);
            return var2;
         }
      }
   }

   private void resetDecoder() {
      this.state = RedisDecoder.State.DECODE_TYPE;
      this.remainingBulkLength = 0;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      RedisCodecException var20;
      RedisCodecException var23;
      label86: {
         Exception var10000;
         while(true) {
            int var4;
            boolean var10001;
            try {
               var4 = null.$SwitchMap$io$netty$handler$codec$redis$RedisDecoder$State[this.state.ordinal()];
            } catch (RedisCodecException var18) {
               var23 = var18;
               var10001 = false;
               break label86;
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break;
            }

            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     if (var4 != 4) {
                        if (var4 == 5) {
                           try {
                              if (!this.decodeBulkStringContent(var2, var3)) {
                                 return;
                              }
                           } catch (RedisCodecException var6) {
                              var23 = var6;
                              var10001 = false;
                              break label86;
                           } catch (Exception var7) {
                              var10000 = var7;
                              var10001 = false;
                              break;
                           }
                        } else {
                           try {
                              StringBuilder var22 = new StringBuilder();
                              var22.append("Unknown state: ");
                              var22.append(this.state);
                              var20 = new RedisCodecException(var22.toString());
                              throw var20;
                           } catch (RedisCodecException var8) {
                              var23 = var8;
                              var10001 = false;
                              break label86;
                           } catch (Exception var9) {
                              var10000 = var9;
                              var10001 = false;
                              break;
                           }
                        }
                     } else {
                        try {
                           if (!this.decodeBulkStringEndOfLine(var2, var3)) {
                              return;
                           }
                        } catch (RedisCodecException var10) {
                           var23 = var10;
                           var10001 = false;
                           break label86;
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break;
                        }
                     }
                  } else {
                     try {
                        if (!this.decodeLength(var2, var3)) {
                           return;
                        }
                     } catch (RedisCodecException var12) {
                        var23 = var12;
                        var10001 = false;
                        break label86;
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break;
                     }
                  }
               } else {
                  try {
                     if (!this.decodeInline(var2, var3)) {
                        return;
                     }
                  } catch (RedisCodecException var14) {
                     var23 = var14;
                     var10001 = false;
                     break label86;
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break;
                  }
               }
            } else {
               boolean var5;
               try {
                  var5 = this.decodeType(var2);
               } catch (RedisCodecException var16) {
                  var23 = var16;
                  var10001 = false;
                  break label86;
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break;
               }

               if (!var5) {
                  return;
               }
            }
         }

         Exception var21 = var10000;
         this.resetDecoder();
         throw new RedisCodecException(var21);
      }

      var20 = var23;
      this.resetDecoder();
      throw var20;
   }

   private static enum State {
      private static final State[] $VALUES;
      DECODE_BULK_STRING_CONTENT,
      DECODE_BULK_STRING_EOL,
      DECODE_INLINE,
      DECODE_LENGTH,
      DECODE_TYPE;

      static {
         State var1 = new State("DECODE_TYPE", 0);
         DECODE_TYPE = var1;
         State var0 = new State("DECODE_INLINE", 1);
         DECODE_INLINE = var0;
         State var3 = new State("DECODE_LENGTH", 2);
         DECODE_LENGTH = var3;
         State var4 = new State("DECODE_BULK_STRING_EOL", 3);
         DECODE_BULK_STRING_EOL = var4;
         State var2 = new State("DECODE_BULK_STRING_CONTENT", 4);
         DECODE_BULK_STRING_CONTENT = var2;
         $VALUES = new State[]{var1, var0, var3, var4, var2};
      }
   }

   private static final class ToPositiveLongProcessor implements ByteProcessor {
      private long result;

      private ToPositiveLongProcessor() {
      }

      // $FF: synthetic method
      ToPositiveLongProcessor(Object var1) {
         this();
      }

      public long content() {
         return this.result;
      }

      public boolean process(byte var1) throws Exception {
         if (var1 >= 48 && var1 <= 57) {
            this.result = this.result * 10L + (long)(var1 - 48);
            return true;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("bad byte in number: ");
            var2.append(var1);
            throw new RedisCodecException(var2.toString());
         }
      }

      public void reset() {
         this.result = 0L;
      }
   }
}
