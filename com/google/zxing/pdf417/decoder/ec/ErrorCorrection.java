package com.google.zxing.pdf417.decoder.ec;

import com.google.zxing.ChecksumException;

public final class ErrorCorrection {
   private final ModulusGF field;

   public ErrorCorrection() {
      this.field = ModulusGF.PDF417_GF;
   }

   private int[] findErrorLocations(ModulusPoly var1) throws ChecksumException {
      int var5 = var1.getDegree();
      int[] var6 = new int[var5];
      int var3 = 1;

      int var2;
      int var4;
      for(var4 = 0; var3 < this.field.getSize() && var4 < var5; var4 = var2) {
         var2 = var4;
         if (var1.evaluateAt(var3) == 0) {
            var6[var4] = this.field.inverse(var3);
            var2 = var4 + 1;
         }

         ++var3;
      }

      if (var4 == var5) {
         return var6;
      } else {
         throw ChecksumException.getChecksumInstance();
      }
   }

   private int[] findErrorMagnitudes(ModulusPoly var1, ModulusPoly var2, int[] var3) {
      int var5 = var2.getDegree();
      int[] var8 = new int[var5];

      int var4;
      for(var4 = 1; var4 <= var5; ++var4) {
         var8[var5 - var4] = this.field.multiply(var4, var2.getCoefficient(var4));
      }

      ModulusPoly var10 = new ModulusPoly(this.field, var8);
      var5 = var3.length;
      int[] var9 = new int[var5];

      for(var4 = 0; var4 < var5; ++var4) {
         int var7 = this.field.inverse(var3[var4]);
         int var6 = this.field.subtract(0, var1.evaluateAt(var7));
         var7 = this.field.inverse(var10.evaluateAt(var7));
         var9[var4] = this.field.multiply(var6, var7);
      }

      return var9;
   }

   private ModulusPoly[] runEuclideanAlgorithm(ModulusPoly var1, ModulusPoly var2, int var3) throws ChecksumException {
      ModulusPoly var7 = var1;
      ModulusPoly var8 = var2;
      if (var1.getDegree() < var2.getDegree()) {
         var8 = var1;
         var7 = var2;
      }

      ModulusPoly var9 = this.field.getZero();
      var2 = this.field.getOne();
      var1 = var8;
      var8 = var9;

      while(true) {
         var9 = var8;
         var8 = var7;
         var7 = var1;
         if (var1.getDegree() < var3 / 2) {
            var3 = var2.getCoefficient(0);
            if (var3 != 0) {
               var3 = this.field.inverse(var3);
               return new ModulusPoly[]{var2.multiply(var3), var1.multiply(var3)};
            }

            throw ChecksumException.getChecksumInstance();
         }

         if (var1.isZero()) {
            throw ChecksumException.getChecksumInstance();
         }

         ModulusPoly var10 = this.field.getZero();
         int var4 = var1.getCoefficient(var1.getDegree());
         int var5 = this.field.inverse(var4);
         var1 = var8;

         int var6;
         for(var8 = var10; var1.getDegree() >= var7.getDegree() && !var1.isZero(); var1 = var1.subtract(var7.multiplyByMonomial(var6, var4))) {
            var6 = var1.getDegree() - var7.getDegree();
            var4 = this.field.multiply(var1.getCoefficient(var1.getDegree()), var5);
            var8 = var8.add(this.field.buildMonomial(var6, var4));
         }

         var9 = var8.multiply(var2).subtract(var9).negative();
         var8 = var2;
         var2 = var9;
      }
   }

   public int decode(int[] var1, int var2, int[] var3) throws ChecksumException {
      ModulusPoly var8 = new ModulusPoly(this.field, var1);
      int[] var9 = new int[var2];
      byte var6 = 0;
      int var4 = var2;

      boolean var5;
      int var7;
      for(var5 = false; var4 > 0; --var4) {
         var7 = var8.evaluateAt(this.field.exp(var4));
         var9[var2 - var4] = var7;
         if (var7 != 0) {
            var5 = true;
         }
      }

      if (!var5) {
         return 0;
      } else {
         var8 = this.field.getOne();
         if (var3 != null) {
            int var12 = var3.length;

            for(var4 = 0; var4 < var12; ++var4) {
               var7 = var3[var4];
               var7 = this.field.exp(var1.length - 1 - var7);
               ModulusGF var10 = this.field;
               var8 = var8.multiply(new ModulusPoly(var10, new int[]{var10.subtract(0, var7), 1}));
            }
         }

         ModulusPoly var11 = new ModulusPoly(this.field, var9);
         ModulusPoly[] var13 = this.runEuclideanAlgorithm(this.field.buildMonomial(var2, 1), var11, var2);
         var11 = var13[0];
         ModulusPoly var14 = var13[1];
         int[] var15 = this.findErrorLocations(var11);
         var3 = this.findErrorMagnitudes(var14, var11, var15);

         for(var2 = var6; var2 < var15.length; ++var2) {
            var4 = var1.length - 1 - this.field.log(var15[var2]);
            if (var4 < 0) {
               throw ChecksumException.getChecksumInstance();
            }

            var1[var4] = this.field.subtract(var1[var4], var3[var2]);
         }

         return var15.length;
      }
   }
}
