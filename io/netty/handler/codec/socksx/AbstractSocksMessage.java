package io.netty.handler.codec.socksx;

import io.netty.handler.codec.DecoderResult;
import java.util.Objects;

public abstract class AbstractSocksMessage implements SocksMessage {
   private DecoderResult decoderResult;

   public AbstractSocksMessage() {
      this.decoderResult = DecoderResult.SUCCESS;
   }

   public DecoderResult decoderResult() {
      return this.decoderResult;
   }

   public void setDecoderResult(DecoderResult var1) {
      Objects.requireNonNull(var1, "decoderResult");
      this.decoderResult = var1;
   }
}
