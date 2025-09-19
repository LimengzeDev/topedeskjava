package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import java.nio.charset.CharsetEncoder;
import java.util.Objects;

public final class SocksAuthRequest extends SocksRequest {
   private static final SocksSubnegotiationVersion SUBNEGOTIATION_VERSION;
   private static final CharsetEncoder asciiEncoder;
   private final String password;
   private final String username;

   static {
      asciiEncoder = CharsetUtil.encoder(CharsetUtil.US_ASCII);
      SUBNEGOTIATION_VERSION = SocksSubnegotiationVersion.AUTH_PASSWORD;
   }

   public SocksAuthRequest(String var1, String var2) {
      super(SocksRequestType.AUTH);
      Objects.requireNonNull(var1, "username");
      Objects.requireNonNull(var2, "username");
      CharsetEncoder var3 = asciiEncoder;
      StringBuilder var4;
      if (var3.canEncode(var1) && var3.canEncode(var2)) {
         if (var1.length() <= 255) {
            if (var2.length() <= 255) {
               this.username = var1;
               this.password = var2;
            } else {
               throw new IllegalArgumentException("password: **** exceeds 255 char limit");
            }
         } else {
            var4 = new StringBuilder();
            var4.append("username: ");
            var4.append(var1);
            var4.append(" exceeds 255 char limit");
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("username: ");
         var4.append(var1);
         var4.append(" or password: **** values should be in pure ascii");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(SUBNEGOTIATION_VERSION.byteValue());
      var1.writeByte(this.username.length());
      var1.writeCharSequence(this.username, CharsetUtil.US_ASCII);
      var1.writeByte(this.password.length());
      var1.writeCharSequence(this.password, CharsetUtil.US_ASCII);
   }

   public String password() {
      return this.password;
   }

   public String username() {
      return this.username;
   }
}
