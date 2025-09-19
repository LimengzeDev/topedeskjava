package io.netty.handler.codec.socksx.v5;

import java.util.Objects;

public class Socks5AuthMethod implements Comparable<Socks5AuthMethod> {
   public static final Socks5AuthMethod GSSAPI = new Socks5AuthMethod(1, "GSSAPI");
   public static final Socks5AuthMethod NO_AUTH = new Socks5AuthMethod(0, "NO_AUTH");
   public static final Socks5AuthMethod PASSWORD = new Socks5AuthMethod(2, "PASSWORD");
   public static final Socks5AuthMethod UNACCEPTED = new Socks5AuthMethod(255, "UNACCEPTED");
   private final byte byteValue;
   private final String name;
   private String text;

   public Socks5AuthMethod(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks5AuthMethod(int var1, String var2) {
      Objects.requireNonNull(var2, "name");
      this.byteValue = (byte)var1;
      this.name = var2;
   }

   public static Socks5AuthMethod valueOf(byte var0) {
      if (var0 != -1) {
         if (var0 != 0) {
            if (var0 != 1) {
               return var0 != 2 ? new Socks5AuthMethod(var0) : PASSWORD;
            } else {
               return GSSAPI;
            }
         } else {
            return NO_AUTH;
         }
      } else {
         return UNACCEPTED;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(Socks5AuthMethod var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Socks5AuthMethod;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.byteValue == ((Socks5AuthMethod)var1).byteValue) {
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
