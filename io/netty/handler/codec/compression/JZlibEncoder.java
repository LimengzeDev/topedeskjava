package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.internal.EmptyArrays;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class JZlibEncoder extends ZlibEncoder {
   private volatile ChannelHandlerContext ctx;
   private volatile boolean finished;
   private final int wrapperOverhead;
   private final Deflater z;

   public JZlibEncoder() {
      this(6);
   }

   public JZlibEncoder(int var1) {
      this(ZlibWrapper.ZLIB, var1);
   }

   public JZlibEncoder(int var1, int var2, int var3, byte[] var4) {
      Deflater var5 = new Deflater();
      this.z = var5;
      StringBuilder var6;
      if (var1 >= 0 && var1 <= 9) {
         if (var2 >= 9 && var2 <= 15) {
            if (var3 >= 1 && var3 <= 9) {
               Objects.requireNonNull(var4, "dictionary");
               var1 = var5.deflateInit(var1, var2, var3, JZlib.W_ZLIB);
               if (var1 != 0) {
                  ZlibUtil.fail(var5, "initialization failure", var1);
               } else {
                  var1 = var5.deflateSetDictionary(var4, var4.length);
                  if (var1 != 0) {
                     ZlibUtil.fail(var5, "failed to set the dictionary", var1);
                  }
               }

               this.wrapperOverhead = ZlibUtil.wrapperOverhead(ZlibWrapper.ZLIB);
            } else {
               var6 = new StringBuilder();
               var6.append("memLevel: ");
               var6.append(var3);
               var6.append(" (expected: 1-9)");
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("windowBits: ");
            var6.append(var2);
            var6.append(" (expected: 9-15)");
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("compressionLevel: ");
         var6.append(var1);
         var6.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public JZlibEncoder(int var1, byte[] var2) {
      this(var1, 15, 8, var2);
   }

   public JZlibEncoder(ZlibWrapper var1) {
      this(var1, 6);
   }

   public JZlibEncoder(ZlibWrapper var1, int var2) {
      this(var1, var2, 15, 8);
   }

   public JZlibEncoder(ZlibWrapper var1, int var2, int var3, int var4) {
      Deflater var5 = new Deflater();
      this.z = var5;
      StringBuilder var6;
      if (var2 >= 0 && var2 <= 9) {
         if (var3 >= 9 && var3 <= 15) {
            if (var4 >= 1 && var4 <= 9) {
               Objects.requireNonNull(var1, "wrapper");
               if (var1 != ZlibWrapper.ZLIB_OR_NONE) {
                  var2 = var5.init(var2, var3, var4, ZlibUtil.convertWrapperType(var1));
                  if (var2 != 0) {
                     ZlibUtil.fail(var5, "initialization failure", var2);
                  }

                  this.wrapperOverhead = ZlibUtil.wrapperOverhead(var1);
               } else {
                  var6 = new StringBuilder();
                  var6.append("wrapper '");
                  var6.append(ZlibWrapper.ZLIB_OR_NONE);
                  var6.append("' is not allowed for compression.");
                  throw new IllegalArgumentException(var6.toString());
               }
            } else {
               var6 = new StringBuilder();
               var6.append("memLevel: ");
               var6.append(var4);
               var6.append(" (expected: 1-9)");
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("windowBits: ");
            var6.append(var3);
            var6.append(" (expected: 9-15)");
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("compressionLevel: ");
         var6.append(var2);
         var6.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public JZlibEncoder(byte[] var1) {
      this(6, var1);
   }

   private ChannelHandlerContext ctx() {
      ChannelHandlerContext var1 = this.ctx;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("not added to a pipeline");
      }
   }

   private ChannelFuture finishEncode(ChannelHandlerContext var1, ChannelPromise var2) {
      if (this.finished) {
         var2.setSuccess();
         return var2;
      } else {
         this.finished = true;

         Throwable var10000;
         label236: {
            int var3;
            byte[] var4;
            boolean var10001;
            try {
               this.z.next_in = EmptyArrays.EMPTY_BYTES;
               this.z.next_in_index = 0;
               this.z.avail_in = 0;
               var4 = new byte[32];
               this.z.next_out = var4;
               this.z.next_out_index = 0;
               this.z.avail_out = 32;
               var3 = this.z.deflate(4);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label236;
            }

            if (var3 != 0 && var3 != 1) {
               label214: {
                  try {
                     var2.setFailure(ZlibUtil.deflaterException(this.z, "compression failure", var3));
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label214;
                  }

                  this.z.deflateEnd();
                  this.z.next_in = null;
                  this.z.next_out = null;
                  return var2;
               }
            } else {
               label238: {
                  ByteBuf var26;
                  label222: {
                     try {
                        if (this.z.next_out_index != 0) {
                           var26 = Unpooled.wrappedBuffer(var4, 0, this.z.next_out_index);
                           break label222;
                        }
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label238;
                     }

                     try {
                        var26 = Unpooled.EMPTY_BUFFER;
                     } catch (Throwable var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label238;
                     }
                  }

                  this.z.deflateEnd();
                  this.z.next_in = null;
                  this.z.next_out = null;
                  return var1.writeAndFlush(var26, var2);
               }
            }
         }

         Throwable var25 = var10000;
         this.z.deflateEnd();
         this.z.next_in = null;
         this.z.next_out = null;
         throw var25;
      }
   }

   public ChannelFuture close() {
      return this.close(this.ctx().channel().newPromise());
   }

   public ChannelFuture close(ChannelPromise var1) {
      ChannelHandlerContext var3 = this.ctx();
      EventExecutor var2 = var3.executor();
      if (var2.inEventLoop()) {
         return this.finishEncode(var3, var1);
      } else {
         ChannelPromise var4 = var3.newPromise();
         var2.execute(new Runnable(this, var4, var1) {
            final JZlibEncoder this$0;
            final ChannelPromise val$p;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$p = var2;
               this.val$promise = var3;
            }

            public void run() {
               JZlibEncoder var1 = this.this$0;
               var1.finishEncode(var1.ctx(), this.val$p).addListener(new ChannelPromiseNotifier(new ChannelPromise[]{this.val$promise}));
            }
         });
         return var4;
      }
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) {
      ChannelFuture var3 = this.finishEncode(var1, var1.newPromise());
      var3.addListener(new ChannelFutureListener(this, var1, var2) {
         final JZlibEncoder this$0;
         final ChannelHandlerContext val$ctx;
         final ChannelPromise val$promise;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
            this.val$promise = var3;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.val$ctx.close(this.val$promise);
         }
      });
      if (!var3.isDone()) {
         var1.executor().schedule(new Runnable(this, var1, var2) {
            final JZlibEncoder this$0;
            final ChannelHandlerContext val$ctx;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$ctx = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.val$ctx.close(this.val$promise);
            }
         }, 10L, TimeUnit.SECONDS);
      }

   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      if (this.finished) {
         var3.writeBytes(var2);
      } else {
         int var5 = var2.readableBytes();
         if (var5 != 0) {
            label784: {
               Throwable var10000;
               label790: {
                  boolean var7;
                  boolean var10001;
                  try {
                     var7 = var2.hasArray();
                     this.z.avail_in = var5;
                  } catch (Throwable var112) {
                     var10000 = var112;
                     var10001 = false;
                     break label790;
                  }

                  if (var7) {
                     try {
                        this.z.next_in = var2.array();
                        this.z.next_in_index = var2.arrayOffset() + var2.readerIndex();
                     } catch (Throwable var111) {
                        var10000 = var111;
                        var10001 = false;
                        break label790;
                     }
                  } else {
                     try {
                        byte[] var113 = new byte[var5];
                        var2.getBytes(var2.readerIndex(), var113);
                        this.z.next_in = var113;
                        this.z.next_in_index = 0;
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label790;
                     }
                  }

                  int var4;
                  try {
                     var4 = this.z.next_in_index;
                     var5 = (int)Math.ceil((double)var5 * 1.001) + 12 + this.wrapperOverhead;
                     var3.ensureWritable(var5);
                     this.z.avail_out = var5;
                     this.z.next_out = var3.array();
                     this.z.next_out_index = var3.arrayOffset() + var3.writerIndex();
                     var5 = this.z.next_out_index;
                  } catch (Throwable var109) {
                     var10000 = var109;
                     var10001 = false;
                     break label790;
                  }

                  int var6;
                  try {
                     var6 = this.z.deflate(2);
                  } finally {
                     try {
                        var2.skipBytes(this.z.next_in_index - var4);
                     } catch (Throwable var104) {
                        var10000 = var104;
                        var10001 = false;
                        break label790;
                     }
                  }

                  if (var6 != 0) {
                     try {
                        ZlibUtil.fail(this.z, "compression failure", var6);
                     } catch (Throwable var107) {
                        var10000 = var107;
                        var10001 = false;
                        break label790;
                     }
                  }

                  try {
                     var4 = this.z.next_out_index - var5;
                  } catch (Throwable var106) {
                     var10000 = var106;
                     var10001 = false;
                     break label790;
                  }

                  if (var4 <= 0) {
                     break label784;
                  }

                  label761:
                  try {
                     var3.writerIndex(var3.writerIndex() + var4);
                     break label784;
                  } catch (Throwable var105) {
                     var10000 = var105;
                     var10001 = false;
                     break label761;
                  }
               }

               Throwable var114 = var10000;
               this.z.next_in = null;
               this.z.next_out = null;
               throw var114;
            }

            this.z.next_in = null;
            this.z.next_out = null;
         }
      }
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }

   public boolean isClosed() {
      return this.finished;
   }
}
