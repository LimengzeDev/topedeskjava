package com.googlecode.mp4parser.util;

public class Math {
   public static int gcd(int var0, int var1) {
      while(true) {
         int var2 = var0;
         var0 = var1;
         if (var1 <= 0) {
            return var2;
         }

         var1 = var2 % var1;
      }
   }

   public static long gcd(long var0, long var2) {
      while(true) {
         long var4 = var0;
         var0 = var2;
         if (var2 <= 0L) {
            return var4;
         }

         var2 = var4 % var2;
      }
   }

   public static int lcm(int var0, int var1) {
      return var0 * (var1 / gcd(var0, var1));
   }

   public static long lcm(long var0, long var2) {
      return var0 * (var2 / gcd(var0, var2));
   }

   public static long lcm(long[] var0) {
      long var2 = var0[0];

      for(int var1 = 1; var1 < var0.length; ++var1) {
         var2 = lcm(var2, var0[var1]);
      }

      return var2;
   }
}
