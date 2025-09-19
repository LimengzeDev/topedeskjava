package io.netty.handler.codec.sctp;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.sctp.SctpMessage;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class SctpMessageCompletionHandler extends MessageToMessageDecoder<SctpMessage> {
   private final Map<Integer, ByteBuf> fragments = new HashMap();

   protected void decode(ChannelHandlerContext var1, SctpMessage var2, List<Object> var3) throws Exception {
      ByteBuf var9 = var2.content();
      int var4 = var2.protocolIdentifier();
      int var5 = var2.streamIdentifier();
      boolean var6 = var2.isComplete();
      boolean var7 = var2.isUnordered();
      ByteBuf var8 = (ByteBuf)this.fragments.remove(var5);
      ByteBuf var10 = var8;
      if (var8 == null) {
         var10 = Unpooled.EMPTY_BUFFER;
      }

      if (var6 && !var10.isReadable()) {
         var3.add(var2);
      } else if (!var6 && var10.isReadable()) {
         this.fragments.put(var5, Unpooled.wrappedBuffer(var10, var9));
      } else if (var6 && var10.isReadable()) {
         var3.add(new SctpMessage(var4, var5, var7, Unpooled.wrappedBuffer(var10, var9)));
      } else {
         this.fragments.put(var5, var9);
      }

      var9.retain();
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      Iterator var2 = this.fragments.values().iterator();

      while(var2.hasNext()) {
         ((ByteBuf)var2.next()).release();
      }

      this.fragments.clear();
      super.handlerRemoved(var1);
   }
}
