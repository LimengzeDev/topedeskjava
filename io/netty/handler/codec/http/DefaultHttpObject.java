package io.netty.handler.codec.http;

import io.netty.handler.codec.DecoderResult;
import java.util.Objects;

public class DefaultHttpObject implements HttpObject {
   private static final int HASH_CODE_PRIME = 31;
   private DecoderResult decoderResult;

   protected DefaultHttpObject() {
      this.decoderResult = DecoderResult.SUCCESS;
   }

   public DecoderResult decoderResult() {
      return this.decoderResult;
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof DefaultHttpObject)) {
         return false;
      } else {
         DefaultHttpObject var2 = (DefaultHttpObject)var1;
         return this.decoderResult().equals(var2.decoderResult());
      }
   }

   @Deprecated
   public DecoderResult getDecoderResult() {
      return this.decoderResult();
   }

   public int hashCode() {
      return 31 + this.decoderResult.hashCode();
   }

   public void setDecoderResult(DecoderResult var1) {
      Objects.requireNonNull(var1, "decoderResult");
      this.decoderResult = var1;
   }
}
