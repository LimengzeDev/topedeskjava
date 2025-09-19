package io.netty.handler.codec;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

public abstract class MessageToMessageCodec<INBOUND_IN, OUTBOUND_IN> extends ChannelDuplexHandler {
   private final MessageToMessageDecoder<Object> decoder;
   private final MessageToMessageEncoder<Object> encoder;
   private final TypeParameterMatcher inboundMsgMatcher;
   private final TypeParameterMatcher outboundMsgMatcher;

   protected MessageToMessageCodec() {
      Class var1 = MessageToMessageCodec.class;
      super();
      this.encoder = new MessageToMessageEncoder<Object>(this) {
         final MessageToMessageCodec this$0;

         {
            this.this$0 = var1;
         }

         public boolean acceptOutboundMessage(Object var1) throws Exception {
            return this.this$0.acceptOutboundMessage(var1);
         }

         protected void encode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
            this.this$0.encode(var1, var2, var3);
         }
      };
      this.decoder = new MessageToMessageDecoder<Object>(this) {
         final MessageToMessageCodec this$0;

         {
            this.this$0 = var1;
         }

         public boolean acceptInboundMessage(Object var1) throws Exception {
            return this.this$0.acceptInboundMessage(var1);
         }

         protected void decode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
            this.this$0.decode(var1, var2, var3);
         }
      };
      this.inboundMsgMatcher = TypeParameterMatcher.find(this, var1, "INBOUND_IN");
      this.outboundMsgMatcher = TypeParameterMatcher.find(this, var1, "OUTBOUND_IN");
   }

   protected MessageToMessageCodec(Class<? extends INBOUND_IN> var1, Class<? extends OUTBOUND_IN> var2) {
      this.encoder = new MessageToMessageEncoder<Object>(this) {
         final MessageToMessageCodec this$0;

         {
            this.this$0 = var1;
         }

         public boolean acceptOutboundMessage(Object var1) throws Exception {
            return this.this$0.acceptOutboundMessage(var1);
         }

         protected void encode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
            this.this$0.encode(var1, var2, var3);
         }
      };
      this.decoder = new MessageToMessageDecoder<Object>(this) {
         final MessageToMessageCodec this$0;

         {
            this.this$0 = var1;
         }

         public boolean acceptInboundMessage(Object var1) throws Exception {
            return this.this$0.acceptInboundMessage(var1);
         }

         protected void decode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
            this.this$0.decode(var1, var2, var3);
         }
      };
      this.inboundMsgMatcher = TypeParameterMatcher.get(var1);
      this.outboundMsgMatcher = TypeParameterMatcher.get(var2);
   }

   public boolean acceptInboundMessage(Object var1) throws Exception {
      return this.inboundMsgMatcher.match(var1);
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      return this.outboundMsgMatcher.match(var1);
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      this.decoder.channelRead(var1, var2);
   }

   protected abstract void decode(ChannelHandlerContext var1, INBOUND_IN var2, List<Object> var3) throws Exception;

   protected abstract void encode(ChannelHandlerContext var1, OUTBOUND_IN var2, List<Object> var3) throws Exception;

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      this.encoder.write(var1, var2, var3);
   }
}
