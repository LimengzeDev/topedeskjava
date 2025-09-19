package io.netty.handler.codec.stomp;

import io.netty.handler.codec.DecoderResult;
import java.util.Objects;

public class DefaultStompHeadersSubframe implements StompHeadersSubframe {
   protected final StompCommand command;
   protected DecoderResult decoderResult;
   protected final DefaultStompHeaders headers;

   public DefaultStompHeadersSubframe(StompCommand var1) {
      this(var1, (DefaultStompHeaders)null);
   }

   DefaultStompHeadersSubframe(StompCommand var1, DefaultStompHeaders var2) {
      this.decoderResult = DecoderResult.SUCCESS;
      Objects.requireNonNull(var1, "command");
      this.command = var1;
      DefaultStompHeaders var3 = var2;
      if (var2 == null) {
         var3 = new DefaultStompHeaders();
      }

      this.headers = var3;
   }

   public StompCommand command() {
      return this.command;
   }

   public DecoderResult decoderResult() {
      return this.decoderResult;
   }

   public StompHeaders headers() {
      return this.headers;
   }

   public void setDecoderResult(DecoderResult var1) {
      this.decoderResult = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("StompFrame{command=");
      var1.append(this.command);
      var1.append(", headers=");
      var1.append(this.headers);
      var1.append('}');
      return var1.toString();
   }
}
