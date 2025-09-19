package io.netty.handler.codec.memcache;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.FileRegion;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.internal.StringUtil;
import java.util.List;

public abstract class AbstractMemcacheObjectEncoder<M extends MemcacheMessage> extends MessageToMessageEncoder<Object> {
   private boolean expectingMoreContent;

   private static int contentLength(Object var0) {
      if (var0 instanceof MemcacheContent) {
         return ((MemcacheContent)var0).content().readableBytes();
      } else if (var0 instanceof ByteBuf) {
         return ((ByteBuf)var0).readableBytes();
      } else if (var0 instanceof FileRegion) {
         return (int)((FileRegion)var0).count();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("unexpected message type: ");
         var1.append(StringUtil.simpleClassName(var0));
         throw new IllegalStateException(var1.toString());
      }
   }

   private static Object encodeAndRetain(Object var0) {
      if (var0 instanceof ByteBuf) {
         return ((ByteBuf)var0).retain();
      } else if (var0 instanceof MemcacheContent) {
         return ((MemcacheContent)var0).content().retain();
      } else if (var0 instanceof FileRegion) {
         return ((FileRegion)var0).retain();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("unexpected message type: ");
         var1.append(StringUtil.simpleClassName(var0));
         throw new IllegalStateException(var1.toString());
      }
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var2;
      if (!(var1 instanceof MemcacheObject) && !(var1 instanceof ByteBuf) && !(var1 instanceof FileRegion)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected void encode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
      if (var2 instanceof MemcacheMessage) {
         if (this.expectingMoreContent) {
            StringBuilder var4 = new StringBuilder();
            var4.append("unexpected message type: ");
            var4.append(StringUtil.simpleClassName(var2));
            throw new IllegalStateException(var4.toString());
         }

         var3.add(this.encodeMessage(var1, (MemcacheMessage)var2));
      }

      if (var2 instanceof MemcacheContent || var2 instanceof ByteBuf || var2 instanceof FileRegion) {
         if (contentLength(var2) > 0) {
            var3.add(encodeAndRetain(var2));
         } else {
            var3.add(Unpooled.EMPTY_BUFFER);
         }

         this.expectingMoreContent = var2 instanceof LastMemcacheContent ^ true;
      }

   }

   protected abstract ByteBuf encodeMessage(ChannelHandlerContext var1, M var2);
}
