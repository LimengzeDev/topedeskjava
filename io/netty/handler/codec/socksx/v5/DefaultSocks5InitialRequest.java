package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class DefaultSocks5InitialRequest extends AbstractSocks5Message implements Socks5InitialRequest {
   private final List<Socks5AuthMethod> authMethods;

   public DefaultSocks5InitialRequest(Iterable<Socks5AuthMethod> var1) {
      Objects.requireNonNull(var1, "authSchemes");
      ArrayList var2 = new ArrayList();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         Socks5AuthMethod var3 = (Socks5AuthMethod)var4.next();
         if (var3 == null) {
            break;
         }

         var2.add(var3);
      }

      if (!var2.isEmpty()) {
         this.authMethods = Collections.unmodifiableList(var2);
      } else {
         throw new IllegalArgumentException("authMethods is empty");
      }
   }

   public DefaultSocks5InitialRequest(Socks5AuthMethod... var1) {
      Objects.requireNonNull(var1, "authMethods");
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Socks5AuthMethod var4 = var1[var2];
         if (var4 == null) {
            break;
         }

         var5.add(var4);
      }

      if (!var5.isEmpty()) {
         this.authMethods = Collections.unmodifiableList(var5);
      } else {
         throw new IllegalArgumentException("authMethods is empty");
      }
   }

   public List<Socks5AuthMethod> authMethods() {
      return this.authMethods;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      DecoderResult var2 = this.decoderResult();
      if (!var2.isSuccess()) {
         var1.append("(decoderResult: ");
         var1.append(var2);
         var1.append(", authMethods: ");
      } else {
         var1.append("(authMethods: ");
      }

      var1.append(this.authMethods());
      var1.append(')');
      return var1.toString();
   }
}
