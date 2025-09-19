package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.util.internal.StringUtil;
import java.util.List;
import java.util.Objects;

public abstract class ByteToMessageDecoder extends ChannelInboundHandlerAdapter {
   public static final Cumulator COMPOSITE_CUMULATOR = new Cumulator() {
      public ByteBuf cumulate(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3) {
         Object var4;
         if (var2.refCnt() > 1) {
            var4 = ByteToMessageDecoder.expandCumulation(var1, var2, var3.readableBytes());
            ((ByteBuf)var4).writeBytes(var3);
            var3.release();
         } else {
            if (var2 instanceof CompositeByteBuf) {
               var4 = (CompositeByteBuf)var2;
            } else {
               var4 = var1.compositeBuffer(Integer.MAX_VALUE);
               ((CompositeByteBuf)var4).addComponent(true, var2);
            }

            ((CompositeByteBuf)var4).addComponent(true, var3);
         }

         return (ByteBuf)var4;
      }
   };
   public static final Cumulator MERGE_CUMULATOR = new Cumulator() {
      public ByteBuf cumulate(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3) {
         ByteBuf var4;
         label13: {
            if (var2.writerIndex() <= var2.maxCapacity() - var3.readableBytes() && var2.refCnt() <= 1) {
               var4 = var2;
               if (!var2.isReadOnly()) {
                  break label13;
               }
            }

            var4 = ByteToMessageDecoder.expandCumulation(var1, var2, var3.readableBytes());
         }

         var4.writeBytes(var3);
         var3.release();
         return var4;
      }
   };
   private static final byte STATE_CALLING_CHILD_DECODE = 1;
   private static final byte STATE_HANDLER_REMOVED_PENDING = 2;
   private static final byte STATE_INIT = 0;
   ByteBuf cumulation;
   private Cumulator cumulator;
   private byte decodeState;
   private boolean decodeWasNull;
   private int discardAfterReads;
   private boolean first;
   private int numReads;
   private boolean singleDecode;

   protected ByteToMessageDecoder() {
      this.cumulator = MERGE_CUMULATOR;
      this.decodeState = 0;
      this.discardAfterReads = 16;
      this.ensureNotSharable();
   }

   private void channelInputClosed(ChannelHandlerContext var1, boolean var2) throws Exception {
      CodecOutputList var4 = CodecOutputList.newInstance();

      int var3;
      Throwable var10000;
      boolean var10001;
      Throwable var217;
      label1484: {
         label1479: {
            DecoderException var5;
            label1478: {
               Exception var6;
               try {
                  try {
                     this.channelInputClosed(var1, var4);
                     break label1484;
                  } catch (DecoderException var214) {
                     var5 = var214;
                     break label1478;
                  } catch (Exception var215) {
                     var6 = var215;
                  }
               } catch (Throwable var216) {
                  var10000 = var216;
                  var10001 = false;
                  break label1479;
               }

               try {
                  var5 = new DecoderException(var6);
                  throw var5;
               } catch (Throwable var212) {
                  var10000 = var212;
                  var10001 = false;
                  break label1479;
               }
            }

            label1472:
            try {
               throw var5;
            } catch (Throwable var213) {
               var10000 = var213;
               var10001 = false;
               break label1472;
            }
         }

         Throwable var218 = var10000;

         label1444: {
            label1485: {
               ByteBuf var220;
               try {
                  var220 = this.cumulation;
               } catch (Throwable var206) {
                  var10000 = var206;
                  var10001 = false;
                  break label1485;
               }

               if (var220 != null) {
                  try {
                     var220.release();
                     this.cumulation = null;
                  } catch (Throwable var205) {
                     var10000 = var205;
                     var10001 = false;
                     break label1485;
                  }
               }

               try {
                  var3 = var4.size();
                  fireChannelRead(var1, var4, var3);
               } catch (Throwable var204) {
                  var10000 = var204;
                  var10001 = false;
                  break label1485;
               }

               if (var3 > 0) {
                  try {
                     var1.fireChannelReadComplete();
                  } catch (Throwable var203) {
                     var10000 = var203;
                     var10001 = false;
                     break label1485;
                  }
               }

               if (!var2) {
                  break label1444;
               }

               label1428:
               try {
                  var1.fireChannelInactive();
                  break label1444;
               } catch (Throwable var202) {
                  var10000 = var202;
                  var10001 = false;
                  break label1428;
               }
            }

            var217 = var10000;
            var4.recycle();
            throw var217;
         }

         var4.recycle();
         throw var218;
      }

      label1466: {
         label1486: {
            ByteBuf var219;
            try {
               var219 = this.cumulation;
            } catch (Throwable var211) {
               var10000 = var211;
               var10001 = false;
               break label1486;
            }

            if (var219 != null) {
               try {
                  var219.release();
                  this.cumulation = null;
               } catch (Throwable var210) {
                  var10000 = var210;
                  var10001 = false;
                  break label1486;
               }
            }

            try {
               var3 = var4.size();
               fireChannelRead(var1, var4, var3);
            } catch (Throwable var209) {
               var10000 = var209;
               var10001 = false;
               break label1486;
            }

            if (var3 > 0) {
               try {
                  var1.fireChannelReadComplete();
               } catch (Throwable var208) {
                  var10000 = var208;
                  var10001 = false;
                  break label1486;
               }
            }

            if (!var2) {
               break label1466;
            }

            label1450:
            try {
               var1.fireChannelInactive();
               break label1466;
            } catch (Throwable var207) {
               var10000 = var207;
               var10001 = false;
               break label1450;
            }
         }

         var217 = var10000;
         var4.recycle();
         throw var217;
      }

      var4.recycle();
   }

   static ByteBuf expandCumulation(ByteBufAllocator var0, ByteBuf var1, int var2) {
      ByteBuf var3 = var0.buffer(var1.readableBytes() + var2);
      var3.writeBytes(var1);
      var1.release();
      return var3;
   }

   static void fireChannelRead(ChannelHandlerContext var0, CodecOutputList var1, int var2) {
      for(int var3 = 0; var3 < var2; ++var3) {
         var0.fireChannelRead(var1.getUnsafe(var3));
      }

   }

   static void fireChannelRead(ChannelHandlerContext var0, List<Object> var1, int var2) {
      if (var1 instanceof CodecOutputList) {
         fireChannelRead(var0, (CodecOutputList)var1, var2);
      } else {
         for(int var3 = 0; var3 < var2; ++var3) {
            var0.fireChannelRead(var1.get(var3));
         }
      }

   }

   protected int actualReadableBytes() {
      return this.internalBuffer().readableBytes();
   }

   protected void callDecode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      DecoderException var20;
      DecoderException var23;
      label83: {
         Exception var10000;
         label82: {
            boolean var10001;
            label81: {
               while(true) {
                  int var5;
                  try {
                     if (!var2.isReadable()) {
                        break;
                     }

                     var5 = var3.size();
                  } catch (DecoderException var16) {
                     var23 = var16;
                     var10001 = false;
                     break label83;
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label82;
                  }

                  int var4 = var5;
                  if (var5 > 0) {
                     try {
                        fireChannelRead(var1, var3, var5);
                        var3.clear();
                        if (var1.isRemoved()) {
                           break;
                        }
                     } catch (DecoderException var14) {
                        var23 = var14;
                        var10001 = false;
                        break label83;
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label82;
                     }

                     var4 = 0;
                  }

                  try {
                     var5 = var2.readableBytes();
                     this.decodeRemovalReentryProtection(var1, var2, var3);
                     if (var1.isRemoved()) {
                        break;
                     }
                  } catch (DecoderException var12) {
                     var23 = var12;
                     var10001 = false;
                     break label83;
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label82;
                  }

                  try {
                     if (var4 == var3.size()) {
                        if (var5 != var2.readableBytes()) {
                           continue;
                        }
                        break;
                     }
                  } catch (DecoderException var18) {
                     var23 = var18;
                     var10001 = false;
                     break label83;
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label82;
                  }

                  try {
                     if (var5 == var2.readableBytes()) {
                        break label81;
                     }

                     if (this.isSingleDecode()) {
                        break;
                     }
                  } catch (DecoderException var10) {
                     var23 = var10;
                     var10001 = false;
                     break label83;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label82;
                  }
               }

               try {
                  return;
               } catch (DecoderException var8) {
                  var23 = var8;
                  var10001 = false;
                  break label83;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label82;
               }
            }

            try {
               StringBuilder var22 = new StringBuilder();
               var22.append(StringUtil.simpleClassName(this.getClass()));
               var22.append(".decode() did not read anything but decoded a message.");
               var20 = new DecoderException(var22.toString());
               throw var20;
            } catch (DecoderException var6) {
               var23 = var6;
               var10001 = false;
               break label83;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var21 = var10000;
         throw new DecoderException(var21);
      }

      var20 = var23;
      throw var20;
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.channelInputClosed(var1, true);
   }

   void channelInputClosed(ChannelHandlerContext var1, List<Object> var2) throws Exception {
      ByteBuf var3 = this.cumulation;
      if (var3 != null) {
         this.callDecode(var1, var3, var2);
         this.decodeLast(var1, this.cumulation, var2);
      } else {
         this.decodeLast(var1, Unpooled.EMPTY_BUFFER, var2);
      }

   }

   public void channelRead(ChannelHandlerContext param1, Object param2) throws Exception {
      // $FF: Couldn't be decompiled
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      this.numReads = 0;
      this.discardSomeReadBytes();
      if (this.decodeWasNull) {
         this.decodeWasNull = false;
         if (!var1.channel().config().isAutoRead()) {
            var1.read();
         }
      }

      var1.fireChannelReadComplete();
   }

   protected abstract void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception;

   protected void decodeLast(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (var2.isReadable()) {
         this.decodeRemovalReentryProtection(var1, var2, var3);
      }

   }

   final void decodeRemovalReentryProtection(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      boolean var4 = true;
      boolean var5 = true;
      this.decodeState = 1;
      boolean var7 = false;

      try {
         var7 = true;
         this.decode(var1, var2, var3);
         var7 = false;
      } finally {
         if (var7) {
            if (this.decodeState != 2) {
               var4 = false;
            }

            this.decodeState = 0;
            if (var4) {
               this.handlerRemoved(var1);
            }

         }
      }

      if (this.decodeState == 2) {
         var4 = var5;
      } else {
         var4 = false;
      }

      this.decodeState = 0;
      if (var4) {
         this.handlerRemoved(var1);
      }

   }

   protected final void discardSomeReadBytes() {
      ByteBuf var1 = this.cumulation;
      if (var1 != null && !this.first && var1.refCnt() == 1) {
         this.cumulation.discardSomeReadBytes();
      }

   }

   public final void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      if (this.decodeState == 1) {
         this.decodeState = 2;
      } else {
         ByteBuf var3 = this.cumulation;
         if (var3 != null) {
            this.cumulation = null;
            int var2 = var3.readableBytes();
            if (var2 > 0) {
               ByteBuf var4 = var3.readBytes(var2);
               var3.release();
               var1.fireChannelRead(var4);
            } else {
               var3.release();
            }

            this.numReads = 0;
            var1.fireChannelReadComplete();
         }

         this.handlerRemoved0(var1);
      }
   }

   protected void handlerRemoved0(ChannelHandlerContext var1) throws Exception {
   }

   protected ByteBuf internalBuffer() {
      ByteBuf var1 = this.cumulation;
      return var1 != null ? var1 : Unpooled.EMPTY_BUFFER;
   }

   public boolean isSingleDecode() {
      return this.singleDecode;
   }

   public void setCumulator(Cumulator var1) {
      Objects.requireNonNull(var1, "cumulator");
      this.cumulator = var1;
   }

   public void setDiscardAfterReads(int var1) {
      if (var1 > 0) {
         this.discardAfterReads = var1;
      } else {
         throw new IllegalArgumentException("discardAfterReads must be > 0");
      }
   }

   public void setSingleDecode(boolean var1) {
      this.singleDecode = var1;
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof ChannelInputShutdownEvent) {
         this.channelInputClosed(var1, false);
      }

      super.userEventTriggered(var1, var2);
   }

   public interface Cumulator {
      ByteBuf cumulate(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3);
   }
}
