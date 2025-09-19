package io.netty.handler.codec.sctp;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.sctp.SctpMessage;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;

public class SctpInboundByteStreamHandler extends MessageToMessageDecoder<SctpMessage> {
   private final int protocolIdentifier;
   private final int streamIdentifier;

   public SctpInboundByteStreamHandler(int var1, int var2) {
      this.protocolIdentifier = var1;
      this.streamIdentifier = var2;
   }

   protected boolean acceptInboundMessage(SctpMessage var1) {
      boolean var2;
      if (var1.protocolIdentifier() == this.protocolIdentifier && var1.streamIdentifier() == this.streamIdentifier) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean acceptInboundMessage(Object var1) throws Exception {
      return super.acceptInboundMessage(var1) ? this.acceptInboundMessage((SctpMessage)var1) : false;
   }

   protected void decode(ChannelHandlerContext var1, SctpMessage var2, List<Object> var3) throws Exception {
      if (var2.isComplete()) {
         var3.add(var2.content().retain());
      } else {
         throw new CodecException(String.format("Received SctpMessage is not complete, please add %s in the pipeline before this handler", "SctpMessageCompletionHandler"));
      }
   }
}
