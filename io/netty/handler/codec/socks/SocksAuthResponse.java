package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import java.util.Objects;

public final class SocksAuthResponse extends SocksResponse {
   private static final SocksSubnegotiationVersion SUBNEGOTIATION_VERSION;
   private final SocksAuthStatus authStatus;

   static {
      SUBNEGOTIATION_VERSION = SocksSubnegotiationVersion.AUTH_PASSWORD;
   }

   public SocksAuthResponse(SocksAuthStatus var1) {
      super(SocksResponseType.AUTH);
      Objects.requireNonNull(var1, "authStatus");
      this.authStatus = var1;
   }

   public SocksAuthStatus authStatus() {
      return this.authStatus;
   }

   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(SUBNEGOTIATION_VERSION.byteValue());
      var1.writeByte(this.authStatus.byteValue());
   }
}
