package io.netty.handler.codec.smtp;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.List;

public final class DefaultSmtpRequest implements SmtpRequest {
   private final SmtpCommand command;
   private final List<CharSequence> parameters;

   public DefaultSmtpRequest(SmtpCommand var1) {
      this.command = (SmtpCommand)ObjectUtil.checkNotNull(var1, "command");
      this.parameters = Collections.emptyList();
   }

   DefaultSmtpRequest(SmtpCommand var1, List<CharSequence> var2) {
      this.command = (SmtpCommand)ObjectUtil.checkNotNull(var1, "command");
      List var3;
      if (var2 != null) {
         var3 = Collections.unmodifiableList(var2);
      } else {
         var3 = Collections.emptyList();
      }

      this.parameters = var3;
   }

   public DefaultSmtpRequest(SmtpCommand var1, CharSequence... var2) {
      this.command = (SmtpCommand)ObjectUtil.checkNotNull(var1, "command");
      this.parameters = SmtpUtils.toUnmodifiableList(var2);
   }

   public DefaultSmtpRequest(CharSequence var1, CharSequence... var2) {
      this(SmtpCommand.valueOf(var1), var2);
   }

   public SmtpCommand command() {
      return this.command;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultSmtpRequest;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else if (var1 == this) {
         return true;
      } else {
         DefaultSmtpRequest var4 = (DefaultSmtpRequest)var1;
         var2 = var3;
         if (this.command().equals(var4.command())) {
            var2 = var3;
            if (this.parameters().equals(var4.parameters())) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.command.hashCode() * 31 + this.parameters.hashCode();
   }

   public List<CharSequence> parameters() {
      return this.parameters;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DefaultSmtpRequest{command=");
      var1.append(this.command);
      var1.append(", parameters=");
      var1.append(this.parameters);
      var1.append('}');
      return var1.toString();
   }
}
