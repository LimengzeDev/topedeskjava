package com.google.zxing.common;

public final class PerspectiveTransform {
   private final float a11;
   private final float a12;
   private final float a13;
   private final float a21;
   private final float a22;
   private final float a23;
   private final float a31;
   private final float a32;
   private final float a33;

   private PerspectiveTransform(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.a11 = var1;
      this.a12 = var4;
      this.a13 = var7;
      this.a21 = var2;
      this.a22 = var5;
      this.a23 = var8;
      this.a31 = var3;
      this.a32 = var6;
      this.a33 = var9;
   }

   public static PerspectiveTransform quadrilateralToQuadrilateral(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12, float var13, float var14, float var15) {
      PerspectiveTransform var16 = quadrilateralToSquare(var0, var1, var2, var3, var4, var5, var6, var7);
      return squareToQuadrilateral(var8, var9, var10, var11, var12, var13, var14, var15).times(var16);
   }

   public static PerspectiveTransform quadrilateralToSquare(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      return squareToQuadrilateral(var0, var1, var2, var3, var4, var5, var6, var7).buildAdjoint();
   }

   public static PerspectiveTransform squareToQuadrilateral(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var10 = var0 - var2 + var4 - var6;
      float var8 = var1 - var3 + var5 - var7;
      if (var10 == 0.0F && var8 == 0.0F) {
         return new PerspectiveTransform(var2 - var0, var4 - var2, var0, var3 - var1, var5 - var3, var1, 0.0F, 0.0F, 1.0F);
      } else {
         float var9 = var2 - var4;
         float var11 = var6 - var4;
         var4 = var3 - var5;
         float var12 = var7 - var5;
         var5 = var9 * var12 - var11 * var4;
         var11 = (var12 * var10 - var11 * var8) / var5;
         var4 = (var9 * var8 - var10 * var4) / var5;
         return new PerspectiveTransform(var11 * var2 + (var2 - var0), var4 * var6 + (var6 - var0), var0, var3 - var1 + var11 * var3, var7 - var1 + var4 * var7, var1, var11, var4, 1.0F);
      }
   }

   PerspectiveTransform buildAdjoint() {
      float var6 = this.a22;
      float var1 = this.a33;
      float var2 = this.a23;
      float var9 = this.a32;
      float var3 = this.a31;
      float var4 = this.a21;
      float var7 = this.a13;
      float var5 = this.a12;
      float var8 = this.a11;
      return new PerspectiveTransform(var6 * var1 - var2 * var9, var2 * var3 - var4 * var1, var4 * var9 - var6 * var3, var7 * var9 - var5 * var1, var1 * var8 - var7 * var3, var3 * var5 - var9 * var8, var5 * var2 - var7 * var6, var7 * var4 - var2 * var8, var8 * var6 - var5 * var4);
   }

   PerspectiveTransform times(PerspectiveTransform var1) {
      float var19 = this.a11;
      float var16 = var1.a11;
      float var4 = this.a21;
      float var5 = var1.a12;
      float var7 = this.a31;
      float var9 = var1.a13;
      float var8 = var1.a21;
      float var18 = var1.a22;
      float var15 = var1.a23;
      float var14 = var1.a31;
      float var11 = var1.a32;
      float var2 = var1.a33;
      float var17 = this.a12;
      float var10 = this.a22;
      float var13 = this.a32;
      float var12 = this.a13;
      float var6 = this.a23;
      float var3 = this.a33;
      return new PerspectiveTransform(var19 * var16 + var4 * var5 + var7 * var9, var19 * var8 + var4 * var18 + var7 * var15, var19 * var14 + var4 * var11 + var7 * var2, var17 * var16 + var10 * var5 + var13 * var9, var17 * var8 + var10 * var18 + var13 * var15, var13 * var2 + var17 * var14 + var10 * var11, var9 * var3 + var16 * var12 + var5 * var6, var8 * var12 + var18 * var6 + var15 * var3, var12 * var14 + var6 * var11 + var3 * var2);
   }

   public void transformPoints(float[] var1) {
      float var5 = this.a11;
      float var12 = this.a12;
      float var7 = this.a13;
      float var8 = this.a21;
      float var3 = this.a22;
      float var11 = this.a23;
      float var10 = this.a31;
      float var9 = this.a32;
      float var4 = this.a33;
      int var15 = var1.length;

      for(int var14 = 0; var14 < var15 - 1; var14 += 2) {
         float var6 = var1[var14];
         int var16 = var14 + 1;
         float var2 = var1[var16];
         float var13 = var7 * var6 + var11 * var2 + var4;
         var1[var14] = (var5 * var6 + var8 * var2 + var10) / var13;
         var1[var16] = (var6 * var12 + var2 * var3 + var9) / var13;
      }

   }

   public void transformPoints(float[] var1, float[] var2) {
      int var7 = var1.length;

      for(int var6 = 0; var6 < var7; ++var6) {
         float var3 = var1[var6];
         float var5 = var2[var6];
         float var4 = this.a13 * var3 + this.a23 * var5 + this.a33;
         var1[var6] = (this.a11 * var3 + this.a21 * var5 + this.a31) / var4;
         var2[var6] = (this.a12 * var3 + this.a22 * var5 + this.a32) / var4;
      }

   }
}
