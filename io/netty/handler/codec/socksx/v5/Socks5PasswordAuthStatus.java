package io.netty.handler.codec.socksx.v5;

import java.util.Objects;

public class Socks5PasswordAuthStatus implements Comparable<Socks5PasswordAuthStatus> {
   public static final Socks5PasswordAuthStatus FAILURE = new Socks5PasswordAuthStatus(255, "FAILURE");
   public static final Socks5PasswordAuthStatus SUCCESS = new Socks5PasswordAuthStatus(0, "SUCCESS");
   private final byte byteValue;
   private final String name;
   private String text;

   public Socks5PasswordAuthStatus(int var1) {
      this(var1, "UNKNOWN");
   }

   public Socks5PasswordAuthStatus(int var1, String var2) {
      Objects.requireNonNull(var2, "name");
      this.byteValue = (byte)var1;
      this.name = var2;
   }

   public static Socks5PasswordAuthStatus valueOf(byte var0) {
      if (var0 != -1) {
         return var0 != 0 ? new Socks5PasswordAuthStatus(var0) : SUCCESS;
      } else {
         return FAILURE;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(Socks5PasswordAuthStatus var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Socks5PasswordAuthStatus;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.byteValue == ((Socks5PasswordAuthStatus)var1).byteValue) {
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
