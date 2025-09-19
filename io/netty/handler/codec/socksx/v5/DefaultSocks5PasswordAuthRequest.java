package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultSocks5PasswordAuthRequest extends AbstractSocks5Message implements Socks5PasswordAuthRequest {
   private final String password;
   private final String username;

   public DefaultSocks5PasswordAuthRequest(String var1, String var2) {
      Objects.requireNonNull(var1, "username");
      Objects.requireNonNull(var2, "password");
      if (var1.length() <= 255) {
         if (var2.length() <= 255) {
            this.username = var1;
            this.password = var2;
         } else {
            throw new IllegalArgumentException("password: **** (expected: less than 256 chars)");
         }
      } else {
         throw new IllegalArgumentException("username: **** (expected: less than 256 chars)");
      }
   }

   public String password() {
      return this.password;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      DecoderResult var1 = this.decoderResult();
      if (!var1.isSuccess()) {
         var2.append("(decoderResult: ");
         var2.append(var1);
         var2.append(", username: ");
      } else {
         var2.append("(username: ");
      }

      var2.append(this.username());
      var2.append(", password: ****)");
      return var2.toString();
   }

   public String username() {
      return this.username;
   }
}
