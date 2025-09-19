package io.netty.handler.codec.socksx.v5;

import java.util.Objects;

public class Socks5CommandType implements Comparable<Socks5CommandType> {
   public static final Socks5CommandType BIND = new Socks5CommandType(2, "BIND");
   public static final Socks5CommandType CONNECT = new Socks5CommandType(1, "CONNECT");
   public static final Socks5CommandType UDP_ASSOCIATE = new Socks5CommandType(3, "UDP_ASSOCIATE");
   private final byte byteValue;
   private final String name;
   private String text;

   public Socks5CommandType(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks5CommandType(int var1, String var2) {
      Objects.requireNonNull(var2, "name");
      this.byteValue = (byte)var1;
      this.name = var2;
   }

   public static Socks5CommandType valueOf(byte var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            return var0 != 3 ? new Socks5CommandType(var0) : UDP_ASSOCIATE;
         } else {
            return BIND;
         }
      } else {
         return CONNECT;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(Socks5CommandType var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Socks5CommandType;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.byteValue == ((Socks5CommandType)var1).byteValue) {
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
