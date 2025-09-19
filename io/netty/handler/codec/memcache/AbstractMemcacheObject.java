package io.netty.handler.codec.memcache;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.AbstractReferenceCounted;
import java.util.Objects;

public abstract class AbstractMemcacheObject extends AbstractReferenceCounted implements MemcacheObject {
   private DecoderResult decoderResult;

   protected AbstractMemcacheObject() {
      this.decoderResult = DecoderResult.SUCCESS;
   }

   public DecoderResult decoderResult() {
      return this.decoderResult;
   }

   public void setDecoderResult(DecoderResult var1) {
      Objects.requireNonNull(var1, "DecoderResult should not be null.");
      this.decoderResult = var1;
   }
}
