package io.netty.handler.codec.socks;

import java.util.Objects;

public abstract class SocksRequest extends SocksMessage {
   private final SocksRequestType requestType;

   protected SocksRequest(SocksRequestType var1) {
      super(SocksMessageType.REQUEST);
      Objects.requireNonNull(var1, "requestType");
      this.requestType = var1;
   }

   public SocksRequestType requestType() {
      return this.requestType;
   }
}
