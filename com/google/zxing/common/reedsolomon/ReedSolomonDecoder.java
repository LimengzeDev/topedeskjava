package com.google.zxing.common.reedsolomon;

public final class ReedSolomonDecoder {
   private final GenericGF field;

   public ReedSolomonDecoder(GenericGF var1) {
      this.field = var1;
   }

   private int[] findErrorLocations(GenericGFPoly var1) throws ReedSolomonException {
      int var5 = var1.getDegree();
      int var4 = 0;
      int var2 = 1;
      if (var5 == 1) {
         return new int[]{var1.getCoefficient(1)};
      } else {
         int var3;
         int[] var6;
         for(var6 = new int[var5]; var2 < this.field.getSize() && var4 < var5; var4 = var3) {
            var3 = var4;
            if (var1.evaluateAt(var2) == 0) {
               var6[var4] = this.field.inverse(var2);
               var3 = var4 + 1;
            }

            ++var2;
         }

         if (var4 == var5) {
            return var6;
         } else {
            throw new ReedSolomonException("Error locator degree does not match number of roots");
         }
      }
   }

   private int[] findErrorMagnitudes(GenericGFPoly var1, int[] var2) {
      int var7 = var2.length;
      int[] var9 = new int[var7];

      for(int var3 = 0; var3 < var7; ++var3) {
         int var8 = this.field.inverse(var2[var3]);
         int var5 = 1;

         int var6;
         for(int var4 = 0; var4 < var7; var5 = var6) {
            var6 = var5;
            if (var3 != var4) {
               var6 = this.field.multiply(var2[var4], var8);
               if ((var6 & 1) == 0) {
                  var6 |= 1;
               } else {
                  var6 &= -2;
               }

               var6 = this.field.multiply(var5, var6);
            }

            ++var4;
         }

         var9[var3] = this.field.multiply(var1.evaluateAt(var8), this.field.inverse(var5));
         if (this.field.getGeneratorBase() != 0) {
            var9[var3] = this.field.multiply(var9[var3], var8);
         }
      }

      return var9;
   }

   private GenericGFPoly[] runEuclideanAlgorithm(GenericGFPoly var1, GenericGFPoly var2, int var3) throws ReedSolomonException {
      GenericGFPoly var8 = var1;
      GenericGFPoly var7 = var2;
      if (var1.getDegree() < var2.getDegree()) {
         var7 = var1;
         var8 = var2;
      }

      GenericGFPoly var9 = this.field.getZero();
      var2 = this.field.getOne();
      var1 = var7;
      var7 = var8;
      var8 = var9;

      while(true) {
         var9 = var8;
         var8 = var7;
         var7 = var1;
         if (var1.getDegree() < var3 / 2) {
            var3 = var2.getCoefficient(0);
            if (var3 != 0) {
               var3 = this.field.inverse(var3);
               return new GenericGFPoly[]{var2.multiply(var3), var1.multiply(var3)};
            }

            throw new ReedSolomonException("sigmaTilde(0) was zero");
         }

         if (var1.isZero()) {
            throw new ReedSolomonException("r_{i-1} was zero");
         }

         GenericGFPoly var10 = this.field.getZero();
         int var4 = var1.getCoefficient(var1.getDegree());
         int var6 = this.field.inverse(var4);
         var1 = var8;

         int var5;
         for(var8 = var10; var1.getDegree() >= var7.getDegree() && !var1.isZero(); var1 = var1.addOrSubtract(var7.multiplyByMonomial(var4, var5))) {
            var4 = var1.getDegree() - var7.getDegree();
            var5 = this.field.multiply(var1.getCoefficient(var1.getDegree()), var6);
            var8 = var8.addOrSubtract(this.field.buildMonomial(var4, var5));
         }

         var9 = var8.multiply(var2).addOrSubtract(var9);
         if (var1.getDegree() >= var7.getDegree()) {
            throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
         }

         var8 = var2;
         var2 = var9;
      }
   }

   public void decode(int[] var1, int var2) throws ReedSolomonException {
      GenericGFPoly var9 = new GenericGFPoly(this.field, var1);
      int[] var8 = new int[var2];
      byte var5 = 0;
      int var3 = 0;

      boolean var4;
      for(var4 = true; var3 < var2; ++var3) {
         GenericGF var7 = this.field;
         int var6 = var9.evaluateAt(var7.exp(var7.getGeneratorBase() + var3));
         var8[var2 - 1 - var3] = var6;
         if (var6 != 0) {
            var4 = false;
         }
      }

      if (!var4) {
         GenericGFPoly var10 = new GenericGFPoly(this.field, var8);
         GenericGFPoly[] var12 = this.runEuclideanAlgorithm(this.field.buildMonomial(var2, 1), var10, var2);
         var10 = var12[0];
         GenericGFPoly var13 = var12[1];
         int[] var11 = this.findErrorLocations(var10);
         var8 = this.findErrorMagnitudes(var13, var11);

         for(var2 = var5; var2 < var11.length; ++var2) {
            var3 = var1.length - 1 - this.field.log(var11[var2]);
            if (var3 < 0) {
               throw new ReedSolomonException("Bad error location");
            }

            var1[var3] = GenericGF.addOrSubtract(var1[var3], var8[var2]);
         }

      }
   }
}
