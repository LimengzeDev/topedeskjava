package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import java.util.Objects;

public final class SocksInitResponse extends SocksResponse {
   private final SocksAuthScheme authScheme;

   public SocksInitResponse(SocksAuthScheme var1) {
      super(SocksResponseType.INIT);
      Objects.requireNonNull(var1, "authScheme");
      this.authScheme = var1;
   }

   public SocksAuthScheme authScheme() {
      return this.authScheme;
   }

   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(this.protocolVersion().byteValue());
      var1.writeByte(this.authScheme.byteValue());
   }
}
