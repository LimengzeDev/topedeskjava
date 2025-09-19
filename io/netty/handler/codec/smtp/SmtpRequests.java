package io.netty.handler.codec.smtp;

import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;

public final class SmtpRequests {
   private static final SmtpRequest DATA;
   private static final AsciiString FROM_NULL_SENDER;
   private static final SmtpRequest HELP_NO_ARG;
   private static final SmtpRequest NOOP;
   private static final SmtpRequest QUIT;
   private static final SmtpRequest RSET;

   static {
      DATA = new DefaultSmtpRequest(SmtpCommand.DATA);
      NOOP = new DefaultSmtpRequest(SmtpCommand.NOOP);
      RSET = new DefaultSmtpRequest(SmtpCommand.RSET);
      HELP_NO_ARG = new DefaultSmtpRequest(SmtpCommand.HELP);
      QUIT = new DefaultSmtpRequest(SmtpCommand.QUIT);
      FROM_NULL_SENDER = AsciiString.cached("FROM:<>");
   }

   private SmtpRequests() {
   }

   public static SmtpRequest data() {
      return DATA;
   }

   public static SmtpRequest ehlo(CharSequence var0) {
      return new DefaultSmtpRequest(SmtpCommand.EHLO, new CharSequence[]{var0});
   }

   public static SmtpRequest expn(CharSequence var0) {
      return new DefaultSmtpRequest(SmtpCommand.EXPN, new CharSequence[]{(CharSequence)ObjectUtil.checkNotNull(var0, "mailingList")});
   }

   public static SmtpRequest helo(CharSequence var0) {
      return new DefaultSmtpRequest(SmtpCommand.HELO, new CharSequence[]{var0});
   }

   public static SmtpRequest help(String var0) {
      Object var1;
      if (var0 == null) {
         var1 = HELP_NO_ARG;
      } else {
         var1 = new DefaultSmtpRequest(SmtpCommand.HELP, new CharSequence[]{var0});
      }

      return (SmtpRequest)var1;
   }

   public static SmtpRequest mail(CharSequence var0, CharSequence... var1) {
      int var2 = 0;
      Object var6;
      if (var1 != null && var1.length != 0) {
         ArrayList var8 = new ArrayList(var1.length + 1);
         if (var0 != null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("FROM:<");
            var5.append(var0);
            var5.append('>');
            var6 = var5.toString();
         } else {
            var6 = FROM_NULL_SENDER;
         }

         var8.add(var6);

         for(int var3 = var1.length; var2 < var3; ++var2) {
            var8.add(var1[var2]);
         }

         return new DefaultSmtpRequest(SmtpCommand.MAIL, var8);
      } else {
         SmtpCommand var7 = SmtpCommand.MAIL;
         if (var0 != null) {
            StringBuilder var4 = new StringBuilder();
            var4.append("FROM:<");
            var4.append(var0);
            var4.append('>');
            var6 = var4.toString();
         } else {
            var6 = FROM_NULL_SENDER;
         }

         return new DefaultSmtpRequest(var7, new CharSequence[]{(CharSequence)var6});
      }
   }

   public static SmtpRequest noop() {
      return NOOP;
   }

   public static SmtpRequest quit() {
      return QUIT;
   }

   public static SmtpRequest rcpt(CharSequence var0, CharSequence... var1) {
      ObjectUtil.checkNotNull(var0, "recipient");
      int var2 = 0;
      if (var1 != null && var1.length != 0) {
         ArrayList var5 = new ArrayList(var1.length + 1);
         StringBuilder var7 = new StringBuilder();
         var7.append("TO:<");
         var7.append(var0);
         var7.append('>');
         var5.add(var7.toString());

         for(int var3 = var1.length; var2 < var3; ++var2) {
            var5.add(var1[var2]);
         }

         return new DefaultSmtpRequest(SmtpCommand.RCPT, var5);
      } else {
         SmtpCommand var4 = SmtpCommand.RCPT;
         StringBuilder var6 = new StringBuilder();
         var6.append("TO:<");
         var6.append(var0);
         var6.append('>');
         return new DefaultSmtpRequest(var4, new CharSequence[]{var6.toString()});
      }
   }

   public static SmtpRequest rset() {
      return RSET;
   }

   public static SmtpRequest vrfy(CharSequence var0) {
      return new DefaultSmtpRequest(SmtpCommand.VRFY, new CharSequence[]{(CharSequence)ObjectUtil.checkNotNull(var0, "user")});
   }
}
