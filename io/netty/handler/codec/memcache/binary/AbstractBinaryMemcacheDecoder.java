package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.memcache.AbstractMemcacheObjectDecoder;
import io.netty.handler.codec.memcache.DefaultLastMemcacheContent;
import io.netty.handler.codec.memcache.DefaultMemcacheContent;
import io.netty.handler.codec.memcache.LastMemcacheContent;
import io.netty.handler.codec.memcache.MemcacheContent;
import java.util.List;

public abstract class AbstractBinaryMemcacheDecoder<M extends BinaryMemcacheMessage> extends AbstractMemcacheObjectDecoder {
   public static final int DEFAULT_MAX_CHUNK_SIZE = 8192;
   private int alreadyReadChunkSize;
   private final int chunkSize;
   private M currentMessage;
   private State state;

   protected AbstractBinaryMemcacheDecoder() {
      this(8192);
   }

   protected AbstractBinaryMemcacheDecoder(int var1) {
      this.state = AbstractBinaryMemcacheDecoder.State.READ_HEADER;
      if (var1 >= 0) {
         this.chunkSize = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("chunkSize must be a positive integer: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private MemcacheContent invalidChunk(Exception var1) {
      this.state = AbstractBinaryMemcacheDecoder.State.BAD_MESSAGE;
      DefaultLastMemcacheContent var2 = new DefaultLastMemcacheContent(Unpooled.EMPTY_BUFFER);
      var2.setDecoderResult(DecoderResult.failure(var1));
      return var2;
   }

   private M invalidMessage(Exception var1) {
      this.state = AbstractBinaryMemcacheDecoder.State.BAD_MESSAGE;
      BinaryMemcacheMessage var2 = this.buildInvalidMessage();
      var2.setDecoderResult(DecoderResult.failure(var1));
      return var2;
   }

   protected abstract M buildInvalidMessage();

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      super.channelInactive(var1);
      this.resetDecoder();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      Exception var27;
      label174: {
         label176: {
            int var4;
            boolean var10001;
            label177: {
               short var30;
               label188: {
                  var4 = null.$SwitchMap$io$netty$handler$codec$memcache$binary$AbstractBinaryMemcacheDecoder$State[this.state.ordinal()];
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3) {
                           if (var4 != 4) {
                              if (var4 == 5) {
                                 var2.skipBytes(this.actualReadableBytes());
                                 return;
                              }

                              StringBuilder var29 = new StringBuilder();
                              var29.append("Unknown state reached: ");
                              var29.append(this.state);
                              throw new Error(var29.toString());
                           }
                           break label177;
                        }
                        break label188;
                     }
                  } else {
                     try {
                        if (var2.readableBytes() < 24) {
                           return;
                        }
                     } catch (Exception var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label174;
                     }

                     try {
                        this.resetDecoder();
                        this.currentMessage = this.decodeHeader(var2);
                        this.state = AbstractBinaryMemcacheDecoder.State.READ_EXTRAS;
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label174;
                     }
                  }

                  try {
                     var30 = this.currentMessage.extrasLength();
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label176;
                  }

                  if (var30 > 0) {
                     try {
                        if (var2.readableBytes() < var30) {
                           return;
                        }
                     } catch (Exception var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label176;
                     }

                     try {
                        this.currentMessage.setExtras(var2.readRetainedSlice(var30));
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label176;
                     }
                  }

                  try {
                     this.state = AbstractBinaryMemcacheDecoder.State.READ_KEY;
                  } catch (Exception var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label176;
                  }
               }

               label189: {
                  try {
                     var30 = this.currentMessage.keyLength();
                  } catch (Exception var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label189;
                  }

                  if (var30 > 0) {
                     try {
                        if (var2.readableBytes() < var30) {
                           return;
                        }
                     } catch (Exception var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label189;
                     }

                     try {
                        this.currentMessage.setKey(var2.readRetainedSlice(var30));
                     } catch (Exception var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label189;
                     }
                  }

                  try {
                     var3.add(this.currentMessage.retain());
                     this.state = AbstractBinaryMemcacheDecoder.State.READ_CONTENT;
                     break label177;
                  } catch (Exception var21) {
                     var10000 = var21;
                     var10001 = false;
                  }
               }

               var27 = var10000;
               this.resetDecoder();
               var3.add(this.invalidMessage(var27));
               return;
            }

            label183: {
               int var6;
               int var7;
               try {
                  var7 = this.currentMessage.totalBodyLength() - this.currentMessage.keyLength() - this.currentMessage.extrasLength();
                  var6 = var2.readableBytes();
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label183;
               }

               if (var7 > 0) {
                  if (var6 == 0) {
                     return;
                  }

                  int var5;
                  try {
                     var5 = this.chunkSize;
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label183;
                  }

                  var4 = var6;
                  if (var6 > var5) {
                     var4 = var5;
                  }

                  try {
                     var6 = var7 - this.alreadyReadChunkSize;
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label183;
                  }

                  var5 = var4;
                  if (var4 > var6) {
                     var5 = var6;
                  }

                  try {
                     var2 = var2.readRetainedSlice(var5);
                     var4 = this.alreadyReadChunkSize + var5;
                     this.alreadyReadChunkSize = var4;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label183;
                  }

                  Object var28;
                  if (var4 >= var7) {
                     try {
                        var28 = new DefaultLastMemcacheContent(var2);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label183;
                     }
                  } else {
                     try {
                        var28 = new DefaultMemcacheContent(var2);
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label183;
                     }
                  }

                  try {
                     var3.add(var28);
                     if (this.alreadyReadChunkSize < var7) {
                        return;
                     }
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label183;
                  }
               } else {
                  try {
                     var3.add(LastMemcacheContent.EMPTY_LAST_CONTENT);
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label183;
                  }
               }

               try {
                  this.resetDecoder();
                  this.state = AbstractBinaryMemcacheDecoder.State.READ_HEADER;
                  return;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }

            var27 = var10000;
            this.resetDecoder();
            var3.add(this.invalidChunk(var27));
            return;
         }

         var27 = var10000;
         this.resetDecoder();
         var3.add(this.invalidMessage(var27));
         return;
      }

      var27 = var10000;
      this.resetDecoder();
      var3.add(this.invalidMessage(var27));
   }

   protected abstract M decodeHeader(ByteBuf var1);

   protected void resetDecoder() {
      BinaryMemcacheMessage var1 = this.currentMessage;
      if (var1 != null) {
         var1.release();
         this.currentMessage = null;
      }

      this.alreadyReadChunkSize = 0;
   }

   static enum State {
      private static final State[] $VALUES;
      BAD_MESSAGE,
      READ_CONTENT,
      READ_EXTRAS,
      READ_HEADER,
      READ_KEY;

      static {
         State var0 = new State("READ_HEADER", 0);
         READ_HEADER = var0;
         State var3 = new State("READ_EXTRAS", 1);
         READ_EXTRAS = var3;
         State var1 = new State("READ_KEY", 2);
         READ_KEY = var1;
         State var4 = new State("READ_CONTENT", 3);
         READ_CONTENT = var4;
         State var2 = new State("BAD_MESSAGE", 4);
         BAD_MESSAGE = var2;
         $VALUES = new State[]{var0, var3, var1, var4, var2};
      }
   }
}
