package io.netty.handler.codec.smtp;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Map;

public final class SmtpCommand {
   private static final Map<String, SmtpCommand> COMMANDS;
   public static final SmtpCommand DATA;
   public static final SmtpCommand EHLO;
   public static final SmtpCommand EXPN;
   public static final SmtpCommand HELO;
   public static final SmtpCommand HELP;
   public static final SmtpCommand MAIL;
   public static final SmtpCommand NOOP;
   public static final SmtpCommand QUIT;
   public static final SmtpCommand RCPT;
   public static final SmtpCommand RSET;
   public static final SmtpCommand VRFY;
   private final AsciiString name;

   static {
      SmtpCommand var8 = new SmtpCommand(AsciiString.cached("EHLO"));
      EHLO = var8;
      SmtpCommand var2 = new SmtpCommand(AsciiString.cached("HELO"));
      HELO = var2;
      SmtpCommand var10 = new SmtpCommand(AsciiString.cached("MAIL"));
      MAIL = var10;
      SmtpCommand var6 = new SmtpCommand(AsciiString.cached("RCPT"));
      RCPT = var6;
      SmtpCommand var3 = new SmtpCommand(AsciiString.cached("DATA"));
      DATA = var3;
      SmtpCommand var7 = new SmtpCommand(AsciiString.cached("NOOP"));
      NOOP = var7;
      SmtpCommand var9 = new SmtpCommand(AsciiString.cached("RSET"));
      RSET = var9;
      SmtpCommand var1 = new SmtpCommand(AsciiString.cached("EXPN"));
      EXPN = var1;
      SmtpCommand var5 = new SmtpCommand(AsciiString.cached("VRFY"));
      VRFY = var5;
      SmtpCommand var4 = new SmtpCommand(AsciiString.cached("HELP"));
      HELP = var4;
      SmtpCommand var11 = new SmtpCommand(AsciiString.cached("QUIT"));
      QUIT = var11;
      HashMap var0 = new HashMap();
      COMMANDS = var0;
      var0.put(var8.name().toString(), var8);
      var0.put(var2.name().toString(), var2);
      var0.put(var10.name().toString(), var10);
      var0.put(var6.name().toString(), var6);
      var0.put(var3.name().toString(), var3);
      var0.put(var7.name().toString(), var7);
      var0.put(var9.name().toString(), var9);
      var0.put(var1.name().toString(), var1);
      var0.put(var5.name().toString(), var5);
      var0.put(var4.name().toString(), var4);
      var0.put(var11.name().toString(), var11);
   }

   private SmtpCommand(AsciiString var1) {
      this.name = var1;
   }

   public static SmtpCommand valueOf(CharSequence var0) {
      ObjectUtil.checkNotNull(var0, "commandName");
      SmtpCommand var1 = (SmtpCommand)COMMANDS.get(var0.toString());
      SmtpCommand var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = new SmtpCommand(AsciiString.of(var0));
      }

      return var2;
   }

   void encode(ByteBuf var1) {
      ByteBufUtil.writeAscii((ByteBuf)var1, this.name);
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         return !(var1 instanceof SmtpCommand) ? false : this.name.contentEqualsIgnoreCase(((SmtpCommand)var1).name());
      }
   }

   public int hashCode() {
      return this.name.hashCode();
   }

   boolean isContentExpected() {
      return this.equals(DATA);
   }

   public AsciiString name() {
      return this.name;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SmtpCommand{name=");
      var1.append(this.name);
      var1.append('}');
      return var1.toString();
   }
}
