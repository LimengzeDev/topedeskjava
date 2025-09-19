package io.netty.handler.codec.socksx.v4;

import java.util.Objects;

public class Socks4CommandStatus implements Comparable<Socks4CommandStatus> {
   public static final Socks4CommandStatus IDENTD_AUTH_FAILURE = new Socks4CommandStatus(93, "IDENTD_AUTH_FAILURE");
   public static final Socks4CommandStatus IDENTD_UNREACHABLE = new Socks4CommandStatus(92, "IDENTD_UNREACHABLE");
   public static final Socks4CommandStatus REJECTED_OR_FAILED = new Socks4CommandStatus(91, "REJECTED_OR_FAILED");
   public static final Socks4CommandStatus SUCCESS = new Socks4CommandStatus(90, "SUCCESS");
   private final byte byteValue;
   private final String name;
   private String text;

   public Socks4CommandStatus(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks4CommandStatus(int var1, String var2) {
      Objects.requireNonNull(var2, "name");
      this.byteValue = (byte)var1;
      this.name = var2;
   }

   public static Socks4CommandStatus valueOf(byte var0) {
      switch (var0) {
         case 90:
            return SUCCESS;
         case 91:
            return REJECTED_OR_FAILED;
         case 92:
            return IDENTD_UNREACHABLE;
         case 93:
            return IDENTD_AUTH_FAILURE;
         default:
            return new Socks4CommandStatus(var0);
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(Socks4CommandStatus var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Socks4CommandStatus;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.byteValue == ((Socks4CommandStatus)var1).byteValue) {
            var2 = true;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.byteValue;
   }

   public boolean isSuccess() {
      boolean var1;
      if (this.byteValue == 90) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      String var2 = this.text;
      String var1 = var2;
      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.name);
         var3.append('(');
         var3.append(this.byteValue & 255);
         var3.append(')');
         var1 = var3.toString();
         this.text = var1;
      }

      return var1;
   }
}
