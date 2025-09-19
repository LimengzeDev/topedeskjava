package com.googlecode.mp4parser.util;

public final class Mp4Arrays {
   private Mp4Arrays() {
   }

   public static double[] copyOfAndAppend(double[] var0, double... var1) {
      double[] var2 = var0;
      if (var0 == null) {
         var2 = new double[0];
      }

      var0 = var1;
      if (var1 == null) {
         var0 = new double[0];
      }

      var1 = new double[var2.length + var0.length];
      System.arraycopy(var2, 0, var1, 0, var2.length);
      System.arraycopy(var0, 0, var1, var2.length, var0.length);
      return var1;
   }

   public static int[] copyOfAndAppend(int[] var0, int... var1) {
      int[] var2 = var0;
      if (var0 == null) {
         var2 = new int[0];
      }

      var0 = var1;
      if (var1 == null) {
         var0 = new int[0];
      }

      var1 = new int[var2.length + var0.length];
      System.arraycopy(var2, 0, var1, 0, var2.length);
      System.arraycopy(var0, 0, var1, var2.length, var0.length);
      return var1;
   }

   public static long[] copyOfAndAppend(long[] var0, long... var1) {
      long[] var2 = var0;
      if (var0 == null) {
         var2 = new long[0];
      }

      var0 = var1;
      if (var1 == null) {
         var0 = new long[0];
      }

      var1 = new long[var2.length + var0.length];
      System.arraycopy(var2, 0, var1, 0, var2.length);
      System.arraycopy(var0, 0, var1, var2.length, var0.length);
      return var1;
   }
}
