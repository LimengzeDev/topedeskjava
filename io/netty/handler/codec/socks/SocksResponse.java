package io.netty.handler.codec.socks;

import java.util.Objects;

public abstract class SocksResponse extends SocksMessage {
   private final SocksResponseType responseType;

   protected SocksResponse(SocksResponseType var1) {
      super(SocksMessageType.RESPONSE);
      Objects.requireNonNull(var1, "responseType");
      this.responseType = var1;
   }

   public SocksResponseType responseType() {
      return this.responseType;
   }
}
