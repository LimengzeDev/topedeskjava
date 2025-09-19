package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import java.util.Objects;

public abstract class SocksMessage {
   private final SocksProtocolVersion protocolVersion;
   private final SocksMessageType type;

   protected SocksMessage(SocksMessageType var1) {
      this.protocolVersion = SocksProtocolVersion.SOCKS5;
      Objects.requireNonNull(var1, "type");
      this.type = var1;
   }

   @Deprecated
   public abstract void encodeAsByteBuf(ByteBuf var1);

   public SocksProtocolVersion protocolVersion() {
      return this.protocolVersion;
   }

   public SocksMessageType type() {
      return this.type;
   }
}
