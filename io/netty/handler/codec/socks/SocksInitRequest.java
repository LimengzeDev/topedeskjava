package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final class SocksInitRequest extends SocksRequest {
   private final List<SocksAuthScheme> authSchemes;

   public SocksInitRequest(List<SocksAuthScheme> var1) {
      super(SocksRequestType.INIT);
      Objects.requireNonNull(var1, "authSchemes");
      this.authSchemes = var1;
   }

   public List<SocksAuthScheme> authSchemes() {
      return Collections.unmodifiableList(this.authSchemes);
   }

   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(this.protocolVersion().byteValue());
      var1.writeByte(this.authSchemes.size());
      Iterator var2 = this.authSchemes.iterator();

      while(var2.hasNext()) {
         var1.writeByte(((SocksAuthScheme)var2.next()).byteValue());
      }

   }
}
