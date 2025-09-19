package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.socket.DatagramPacket;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.List;

public class DatagramPacketEncoder<M> extends MessageToMessageEncoder<AddressedEnvelope<M, InetSocketAddress>> {
   static final boolean $assertionsDisabled = false;
   private final MessageToMessageEncoder<? super M> encoder;

   public DatagramPacketEncoder(MessageToMessageEncoder<? super M> var1) {
      this.encoder = (MessageToMessageEncoder)ObjectUtil.checkNotNull(var1, "encoder");
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var4 = super.acceptOutboundMessage(var1);
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         AddressedEnvelope var5 = (AddressedEnvelope)var1;
         var2 = var3;
         if (this.encoder.acceptOutboundMessage(var5.content())) {
            var2 = var3;
            if (var5.sender() instanceof InetSocketAddress) {
               var2 = var3;
               if (var5.recipient() instanceof InetSocketAddress) {
                  var2 = true;
               }
            }
         }
      }

      return var2;
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      this.encoder.bind(var1, var2, var3);
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.encoder.close(var1, var2);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      this.encoder.connect(var1, var2, var3, var4);
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.encoder.deregister(var1, var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.encoder.disconnect(var1, var2);
   }

   protected void encode(ChannelHandlerContext var1, AddressedEnvelope<M, InetSocketAddress> var2, List<Object> var3) throws Exception {
      this.encoder.encode(var1, var2.content(), var3);
      StringBuilder var4;
      if (var3.size() == 1) {
         Object var5 = var3.get(0);
         if (var5 instanceof ByteBuf) {
            var3.set(0, new DatagramPacket((ByteBuf)var5, (InetSocketAddress)var2.recipient(), (InetSocketAddress)var2.sender()));
         } else {
            var4 = new StringBuilder();
            var4.append(StringUtil.simpleClassName((Object)this.encoder));
            var4.append(" must produce only ByteBuf.");
            throw new EncoderException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append(StringUtil.simpleClassName((Object)this.encoder));
         var4.append(" must produce only one message.");
         throw new EncoderException(var4.toString());
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      this.encoder.exceptionCaught(var1, var2);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      this.encoder.flush(var1);
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.encoder.handlerAdded(var1);
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.encoder.handlerRemoved(var1);
   }

   public boolean isSharable() {
      return this.encoder.isSharable();
   }

   public void read(ChannelHandlerContext var1) throws Exception {
      this.encoder.read(var1);
   }
}
