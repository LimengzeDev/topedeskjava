package com.googlecode.mp4parser.h264;

import java.nio.ShortBuffer;

public class Debug {
   public static final boolean debug = false;

   public static void print(int var0) {
   }

   public static void print(String var0) {
   }

   public static void print(short[] var0) {
      int var1 = 0;

      for(int var3 = 0; var1 < 8; ++var1) {
         for(int var2 = 0; var2 < 8; ++var2) {
            System.out.printf("%3d, ", var0[var3]);
            ++var3;
         }

         System.out.println();
      }

   }

   public static final void print8x8(ShortBuffer var0) {
      for(int var1 = 0; var1 < 8; ++var1) {
         for(int var2 = 0; var2 < 8; ++var2) {
            System.out.printf("%3d, ", var0.get());
         }

         System.out.println();
      }

   }

   public static final void print8x8(int[] var0) {
      int var1 = 0;

      for(int var2 = 0; var1 < 8; ++var1) {
         for(int var3 = 0; var3 < 8; ++var3) {
            System.out.printf("%3d, ", var0[var2]);
            ++var2;
         }

         System.out.println();
      }

   }

   public static final void print8x8(short[] var0) {
      int var1 = 0;

      for(int var2 = 0; var1 < 8; ++var1) {
         for(int var3 = 0; var3 < 8; ++var3) {
            System.out.printf("%3d, ", var0[var2]);
            ++var2;
         }

         System.out.println();
      }

   }

   public static void println(String var0) {
   }

   public static void trace(String var0, Object... var1) {
   }
}
