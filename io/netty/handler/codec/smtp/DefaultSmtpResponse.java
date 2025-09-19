package io.netty.handler.codec.smtp;

import java.util.Collections;
import java.util.List;

public final class DefaultSmtpResponse implements SmtpResponse {
   private final int code;
   private final List<CharSequence> details;

   public DefaultSmtpResponse(int var1) {
      List var2 = (List)null;
      this(var1, (List)null);
   }

   DefaultSmtpResponse(int var1, List<CharSequence> var2) {
      if (var1 >= 100 && var1 <= 599) {
         this.code = var1;
         if (var2 == null) {
            this.details = Collections.emptyList();
         } else {
            this.details = Collections.unmodifiableList(var2);
         }

      } else {
         throw new IllegalArgumentException("code must be 100 <= code <= 599");
      }
   }

   public DefaultSmtpResponse(int var1, CharSequence... var2) {
      this(var1, SmtpUtils.toUnmodifiableList(var2));
   }

   public int code() {
      return this.code;
   }

   public List<CharSequence> details() {
      return this.details;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultSmtpResponse;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else if (var1 == this) {
         return true;
      } else {
         DefaultSmtpResponse var4 = (DefaultSmtpResponse)var1;
         var2 = var3;
         if (this.code() == var4.code()) {
            var2 = var3;
            if (this.details().equals(var4.details())) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.code * 31 + this.details.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DefaultSmtpResponse{code=");
      var1.append(this.code);
      var1.append(", details=");
      var1.append(this.details);
      var1.append('}');
      return var1.toString();
   }
}
