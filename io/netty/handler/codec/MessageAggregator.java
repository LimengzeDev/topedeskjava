package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.util.ReferenceCountUtil;
import java.util.List;

public abstract class MessageAggregator<I, S, C extends ByteBufHolder, O extends ByteBufHolder> extends MessageToMessageDecoder<I> {
   private static final int DEFAULT_MAX_COMPOSITEBUFFER_COMPONENTS = 1024;
   private ChannelFutureListener continueResponseWriteListener;
   private ChannelHandlerContext ctx;
   private O currentMessage;
   private boolean handlingOversizedMessage;
   private final int maxContentLength;
   private int maxCumulationBufferComponents = 1024;

   protected MessageAggregator(int var1) {
      validateMaxContentLength(var1);
      this.maxContentLength = var1;
   }

   protected MessageAggregator(int var1, Class<? extends I> var2) {
      super(var2);
      validateMaxContentLength(var1);
      this.maxContentLength = var1;
   }

   private static void appendPartialContent(CompositeByteBuf var0, ByteBuf var1) {
      if (var1.isReadable()) {
         var0.addComponent(true, var1.retain());
      }

   }

   private void invokeHandleOversizedMessage(ChannelHandlerContext var1, S var2) throws Exception {
      this.handlingOversizedMessage = true;
      this.currentMessage = null;

      try {
         this.handleOversizedMessage(var1, var2);
      } finally {
         ReferenceCountUtil.release(var2);
      }

   }

   private void releaseCurrentMessage() {
      ByteBufHolder var1 = this.currentMessage;
      if (var1 != null) {
         var1.release();
         this.currentMessage = null;
         this.handlingOversizedMessage = false;
      }

   }

   private static void validateMaxContentLength(int var0) {
      if (var0 < 0) {
         StringBuilder var1 = new StringBuilder();
         var1.append("maxContentLength: ");
         var1.append(var0);
         var1.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public boolean acceptInboundMessage(Object var1) throws Exception {
      boolean var2 = super.acceptInboundMessage(var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         if (!this.isContentMessage(var1)) {
            var2 = var3;
            if (!this.isStartMessage(var1)) {
               return var2;
            }
         }

         var2 = var3;
         if (!this.isAggregated(var1)) {
            var2 = true;
         }

         return var2;
      }
   }

   protected void aggregate(O var1, C var2) throws Exception {
   }

   protected abstract O beginAggregation(S var1, ByteBuf var2) throws Exception;

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      try {
         super.channelInactive(var1);
      } finally {
         this.releaseCurrentMessage();
      }

   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      if (this.currentMessage != null && !var1.channel().config().isAutoRead()) {
         var1.read();
      }

      var1.fireChannelReadComplete();
   }

   protected abstract boolean closeAfterContinueResponse(Object var1) throws Exception;

   protected final ChannelHandlerContext ctx() {
      ChannelHandlerContext var1 = this.ctx;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("not added to a pipeline yet");
      }
   }

   protected void decode(ChannelHandlerContext var1, I var2, List<Object> var3) throws Exception {
      boolean var4;
      ByteBufHolder var5;
      if (this.isStartMessage(var2)) {
         this.handlingOversizedMessage = false;
         var5 = this.currentMessage;
         if (var5 != null) {
            var5.release();
            this.currentMessage = null;
            throw new MessageAggregationException();
         }

         Object var7 = this.newContinueResponse(var2, this.maxContentLength, var1.pipeline());
         if (var7 != null) {
            ChannelFutureListener var6 = this.continueResponseWriteListener;
            ChannelFutureListener var12 = var6;
            if (var6 == null) {
               var12 = new ChannelFutureListener(this, var1) {
                  final MessageAggregator this$0;
                  final ChannelHandlerContext val$ctx;

                  {
                     this.this$0 = var1;
                     this.val$ctx = var2;
                  }

                  public void operationComplete(ChannelFuture var1) throws Exception {
                     if (!var1.isSuccess()) {
                        this.val$ctx.fireExceptionCaught(var1.cause());
                     }

                  }
               };
               this.continueResponseWriteListener = var12;
            }

            var4 = this.closeAfterContinueResponse(var7);
            this.handlingOversizedMessage = this.ignoreContentAfterContinueResponse(var7);
            ChannelFuture var13 = var1.writeAndFlush(var7).addListener(var12);
            if (var4) {
               var13.addListener(ChannelFutureListener.CLOSE);
               return;
            }

            if (this.handlingOversizedMessage) {
               return;
            }
         } else if (this.isContentLengthInvalid(var2, this.maxContentLength)) {
            this.invokeHandleOversizedMessage(var1, var2);
            return;
         }

         if (var2 instanceof DecoderResultProvider && !((DecoderResultProvider)var2).decoderResult().isSuccess()) {
            ByteBufHolder var9;
            if (var2 instanceof ByteBufHolder) {
               var9 = this.beginAggregation(var2, ((ByteBufHolder)var2).content().retain());
            } else {
               var9 = this.beginAggregation(var2, Unpooled.EMPTY_BUFFER);
            }

            this.finishAggregation(var9);
            var3.add(var9);
            return;
         }

         CompositeByteBuf var8 = var1.alloc().compositeBuffer(this.maxCumulationBufferComponents);
         if (var2 instanceof ByteBufHolder) {
            appendPartialContent(var8, ((ByteBufHolder)var2).content());
         }

         this.currentMessage = this.beginAggregation(var2, var8);
      } else {
         if (!this.isContentMessage(var2)) {
            throw new MessageAggregationException();
         }

         var5 = this.currentMessage;
         if (var5 == null) {
            return;
         }

         CompositeByteBuf var14 = (CompositeByteBuf)var5.content();
         ByteBufHolder var10 = (ByteBufHolder)var2;
         if (var14.readableBytes() > this.maxContentLength - var10.content().readableBytes()) {
            this.invokeHandleOversizedMessage(var1, this.currentMessage);
            return;
         }

         appendPartialContent(var14, var10.content());
         this.aggregate(this.currentMessage, var10);
         if (var10 instanceof DecoderResultProvider) {
            DecoderResult var11 = ((DecoderResultProvider)var10).decoderResult();
            if (!var11.isSuccess()) {
               var10 = this.currentMessage;
               if (var10 instanceof DecoderResultProvider) {
                  ((DecoderResultProvider)var10).setDecoderResult(DecoderResult.failure(var11.cause()));
               }

               var4 = true;
            } else {
               var4 = this.isLastContentMessage(var10);
            }
         } else {
            var4 = this.isLastContentMessage(var10);
         }

         if (var4) {
            this.finishAggregation(this.currentMessage);
            var3.add(this.currentMessage);
            this.currentMessage = null;
         }
      }

   }

   protected void finishAggregation(O var1) throws Exception {
   }

   protected void handleOversizedMessage(ChannelHandlerContext var1, S var2) throws Exception {
      StringBuilder var3 = new StringBuilder();
      var3.append("content length exceeded ");
      var3.append(this.maxContentLength());
      var3.append(" bytes.");
      var1.fireExceptionCaught(new TooLongFrameException(var3.toString()));
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      try {
         super.handlerRemoved(var1);
      } finally {
         this.releaseCurrentMessage();
      }

   }

   protected abstract boolean ignoreContentAfterContinueResponse(Object var1) throws Exception;

   protected abstract boolean isAggregated(I var1) throws Exception;

   protected abstract boolean isContentLengthInvalid(S var1, int var2) throws Exception;

   protected abstract boolean isContentMessage(I var1) throws Exception;

   @Deprecated
   public final boolean isHandlingOversizedMessage() {
      return this.handlingOversizedMessage;
   }

   protected abstract boolean isLastContentMessage(C var1) throws Exception;

   protected abstract boolean isStartMessage(I var1) throws Exception;

   public final int maxContentLength() {
      return this.maxContentLength;
   }

   public final int maxCumulationBufferComponents() {
      return this.maxCumulationBufferComponents;
   }

   protected abstract Object newContinueResponse(S var1, int var2, ChannelPipeline var3) throws Exception;

   public final void setMaxCumulationBufferComponents(int var1) {
      if (var1 >= 2) {
         if (this.ctx == null) {
            this.maxCumulationBufferComponents = var1;
         } else {
            throw new IllegalStateException("decoder properties cannot be changed once the decoder is added to a pipeline.");
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("maxCumulationBufferComponents: ");
         var2.append(var1);
         var2.append(" (expected: >= 2)");
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
