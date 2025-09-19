package io.netty.handler.codec.socksx.v5;

import java.util.Objects;

public class Socks5CommandStatus implements Comparable<Socks5CommandStatus> {
   public static final Socks5CommandStatus ADDRESS_UNSUPPORTED = new Socks5CommandStatus(8, "ADDRESS_UNSUPPORTED");
   public static final Socks5CommandStatus COMMAND_UNSUPPORTED = new Socks5CommandStatus(7, "COMMAND_UNSUPPORTED");
   public static final Socks5CommandStatus CONNECTION_REFUSED = new Socks5CommandStatus(5, "CONNECTION_REFUSED");
   public static final Socks5CommandStatus FAILURE = new Socks5CommandStatus(1, "FAILURE");
   public static final Socks5CommandStatus FORBIDDEN = new Socks5CommandStatus(2, "FORBIDDEN");
   public static final Socks5CommandStatus HOST_UNREACHABLE = new Socks5CommandStatus(4, "HOST_UNREACHABLE");
   public static final Socks5CommandStatus NETWORK_UNREACHABLE = new Socks5CommandStatus(3, "NETWORK_UNREACHABLE");
   public static final Socks5CommandStatus SUCCESS = new Socks5CommandStatus(0, "SUCCESS");
   public static final Socks5CommandStatus TTL_EXPIRED = new Socks5CommandStatus(6, "TTL_EXPIRED");
   private final byte byteValue;
   private final String name;
   private String text;

   public Socks5CommandStatus(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks5CommandStatus(int var1, String var2) {
      Objects.requireNonNull(var2, "name");
      this.byteValue = (byte)var1;
      this.name = var2;
   }

   public static Socks5CommandStatus valueOf(byte var0) {
      switch (var0) {
         case 0:
            return SUCCESS;
         case 1:
            return FAILURE;
         case 2:
            return FORBIDDEN;
         case 3:
            return NETWORK_UNREACHABLE;
         case 4:
            return HOST_UNREACHABLE;
         case 5:
            return CONNECTION_REFUSED;
         case 6:
            return TTL_EXPIRED;
         case 7:
            return COMMAND_UNSUPPORTED;
         case 8:
            return ADDRESS_UNSUPPORTED;
         default:
            return new Socks5CommandStatus(var0);
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(Socks5CommandStatus var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Socks5CommandStatus;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.byteValue == ((Socks5CommandStatus)var1).byteValue) {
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
      if (this.byteValue == 0) {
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
