package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.internal.TypeParameterMatcher;

public abstract class MessageToByteEncoder<I> extends ChannelOutboundHandlerAdapter {
   private final TypeParameterMatcher matcher;
   private final boolean preferDirect;

   protected MessageToByteEncoder() {
      this(true);
   }

   protected MessageToByteEncoder(Class<? extends I> var1) {
      this(var1, true);
   }

   protected MessageToByteEncoder(Class<? extends I> var1, boolean var2) {
      this.matcher = TypeParameterMatcher.get(var1);
      this.preferDirect = var2;
   }

   protected MessageToByteEncoder(boolean var1) {
      this.matcher = TypeParameterMatcher.find(this, MessageToByteEncoder.class, "I");
      this.preferDirect = var1;
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      return this.matcher.match(var1);
   }

   protected ByteBuf allocateBuffer(ChannelHandlerContext var1, I var2, boolean var3) throws Exception {
      return var3 ? var1.alloc().ioBuffer() : var1.alloc().heapBuffer();
   }

   protected abstract void encode(ChannelHandlerContext var1, I var2, ByteBuf var3) throws Exception;

   protected boolean isPreferDirect() {
      return this.preferDirect;
   }

   public void write(ChannelHandlerContext param1, Object param2, ChannelPromise param3) throws Exception {
      // $FF: Couldn't be decompiled
   }
}
