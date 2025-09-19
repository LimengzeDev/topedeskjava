package io.netty.handler.codec.socksx.v4;

import java.util.Objects;

public class Socks4CommandType implements Comparable<Socks4CommandType> {
   public static final Socks4CommandType BIND = new Socks4CommandType(2, "BIND");
   public static final Socks4CommandType CONNECT = new Socks4CommandType(1, "CONNECT");
   private final byte byteValue;
   private final String name;
   private String text;

   public Socks4CommandType(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks4CommandType(int var1, String var2) {
      Objects.requireNonNull(var2, "name");
      this.byteValue = (byte)var1;
      this.name = var2;
   }

   public static Socks4CommandType valueOf(byte var0) {
      if (var0 != 1) {
         return var0 != 2 ? new Socks4CommandType(var0) : BIND;
      } else {
         return CONNECT;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(Socks4CommandType var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Socks4CommandType;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.byteValue == ((Socks4CommandType)var1).byteValue) {
            var2 = true;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.byteValue;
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
