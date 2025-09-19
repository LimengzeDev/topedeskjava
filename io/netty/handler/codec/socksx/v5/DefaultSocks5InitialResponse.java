package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultSocks5InitialResponse extends AbstractSocks5Message implements Socks5InitialResponse {
   private final Socks5AuthMethod authMethod;

   public DefaultSocks5InitialResponse(Socks5AuthMethod var1) {
      Objects.requireNonNull(var1, "authMethod");
      this.authMethod = var1;
   }

   public Socks5AuthMethod authMethod() {
      return this.authMethod;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      DecoderResult var1 = this.decoderResult();
      if (!var1.isSuccess()) {
         var2.append("(decoderResult: ");
         var2.append(var1);
         var2.append(", authMethod: ");
      } else {
         var2.append("(authMethod: ");
      }

      var2.append(this.authMethod());
      var2.append(')');
      return var2.toString();
   }
}
