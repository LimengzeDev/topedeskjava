package com.google.zxing.pdf417.decoder.ec;

final class ModulusPoly {
   private final int[] coefficients;
   private final ModulusGF field;

   ModulusPoly(ModulusGF var1, int[] var2) {
      if (var2.length == 0) {
         throw new IllegalArgumentException();
      } else {
         this.field = var1;
         int var4 = var2.length;
         if (var4 > 1 && var2[0] == 0) {
            int var3;
            for(var3 = 1; var3 < var4 && var2[var3] == 0; ++var3) {
            }

            if (var3 == var4) {
               this.coefficients = new int[]{0};
            } else {
               int[] var5 = new int[var4 - var3];
               this.coefficients = var5;
               System.arraycopy(var2, var3, var5, 0, var5.length);
            }
         } else {
            this.coefficients = var2;
         }
      }
   }

   ModulusPoly add(ModulusPoly var1) {
      if (!this.field.equals(var1.field)) {
         throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
      } else if (this.isZero()) {
         return var1;
      } else if (var1.isZero()) {
         return this;
      } else {
         int[] var4 = this.coefficients;
         int[] var5 = var1.coefficients;
         int[] var6;
         if (var4.length > var5.length) {
            var6 = var4;
            var4 = var5;
         } else {
            var6 = var5;
         }

         var5 = new int[var6.length];
         int var3 = var6.length - var4.length;
         System.arraycopy(var6, 0, var5, 0, var3);

         for(int var2 = var3; var2 < var6.length; ++var2) {
            var5[var2] = this.field.add(var4[var2 - var3], var6[var2]);
         }

         return new ModulusPoly(this.field, var5);
      }
   }

   int evaluateAt(int var1) {
      int var2 = 0;
      if (var1 == 0) {
         return this.getCoefficient(0);
      } else {
         int var3 = 1;
         int var4;
         int[] var6;
         if (var1 == 1) {
            var6 = this.coefficients;
            var3 = var6.length;

            for(var1 = 0; var2 < var3; ++var2) {
               var4 = var6[var2];
               var1 = this.field.add(var1, var4);
            }

            return var1;
         } else {
            var6 = this.coefficients;
            var4 = var6[0];
            int var5 = var6.length;
            var2 = var3;

            for(var3 = var4; var2 < var5; ++var2) {
               ModulusGF var7 = this.field;
               var3 = var7.add(var7.multiply(var1, var3), this.coefficients[var2]);
            }

            return var3;
         }
      }
   }

   int getCoefficient(int var1) {
      int[] var2 = this.coefficients;
      return var2[var2.length - 1 - var1];
   }

   int[] getCoefficients() {
      return this.coefficients;
   }

   int getDegree() {
      return this.coefficients.length - 1;
   }

   boolean isZero() {
      return this.coefficients[0] == 0;
   }

   ModulusPoly multiply(int var1) {
      if (var1 == 0) {
         return this.field.getZero();
      } else if (var1 == 1) {
         return this;
      } else {
         int var3 = this.coefficients.length;
         int[] var4 = new int[var3];

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2] = this.field.multiply(this.coefficients[var2], var1);
         }

         return new ModulusPoly(this.field, var4);
      }
   }

   ModulusPoly multiply(ModulusPoly var1) {
      if (!this.field.equals(var1.field)) {
         throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
      } else if (!this.isZero() && !var1.isZero()) {
         int[] var8 = this.coefficients;
         int var5 = var8.length;
         int[] var9 = var1.coefficients;
         int var4 = var9.length;
         int[] var10 = new int[var5 + var4 - 1];

         for(int var2 = 0; var2 < var5; ++var2) {
            int var6 = var8[var2];

            for(int var3 = 0; var3 < var4; ++var3) {
               int var7 = var2 + var3;
               ModulusGF var11 = this.field;
               var10[var7] = var11.add(var10[var7], var11.multiply(var6, var9[var3]));
            }
         }

         return new ModulusPoly(this.field, var10);
      } else {
         return this.field.getZero();
      }
   }

   ModulusPoly multiplyByMonomial(int var1, int var2) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      } else if (var2 == 0) {
         return this.field.getZero();
      } else {
         int var3 = this.coefficients.length;
         int[] var4 = new int[var1 + var3];

         for(var1 = 0; var1 < var3; ++var1) {
            var4[var1] = this.field.multiply(this.coefficients[var1], var2);
         }

         return new ModulusPoly(this.field, var4);
      }
   }

   ModulusPoly negative() {
      int var2 = this.coefficients.length;
      int[] var3 = new int[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = this.field.subtract(0, this.coefficients[var1]);
      }

      return new ModulusPoly(this.field, var3);
   }

   ModulusPoly subtract(ModulusPoly var1) {
      if (this.field.equals(var1.field)) {
         return var1.isZero() ? this : this.add(var1.negative());
      } else {
         throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
      }
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder(this.getDegree() * 8);

      for(int var1 = this.getDegree(); var1 >= 0; --var1) {
         int var3 = this.getCoefficient(var1);
         if (var3 != 0) {
            int var2;
            if (var3 < 0) {
               var4.append(" - ");
               var2 = -var3;
            } else {
               var2 = var3;
               if (var4.length() > 0) {
                  var4.append(" + ");
                  var2 = var3;
               }
            }

            if (var1 == 0 || var2 != 1) {
               var4.append(var2);
            }

            if (var1 != 0) {
               if (var1 == 1) {
                  var4.append('x');
               } else {
                  var4.append("x^");
                  var4.append(var1);
               }
            }
         }
      }

      return var4.toString();
   }
}
