package com.google.zxing.common.reedsolomon;

final class GenericGFPoly {
   private final int[] coefficients;
   private final GenericGF field;

   GenericGFPoly(GenericGF var1, int[] var2) {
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

   GenericGFPoly addOrSubtract(GenericGFPoly var1) {
      if (!this.field.equals(var1.field)) {
         throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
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
            var5[var2] = GenericGF.addOrSubtract(var4[var2 - var3], var6[var2]);
         }

         return new GenericGFPoly(this.field, var5);
      }
   }

   GenericGFPoly[] divide(GenericGFPoly var1) {
      if (!this.field.equals(var1.field)) {
         throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
      } else if (var1.isZero()) {
         throw new IllegalArgumentException("Divide by 0");
      } else {
         GenericGFPoly var6 = this.field.getZero();
         int var2 = var1.getCoefficient(var1.getDegree());
         int var3 = this.field.inverse(var2);

         GenericGFPoly var5;
         GenericGFPoly var7;
         for(var5 = this; var5.getDegree() >= var1.getDegree() && !var5.isZero(); var5 = var5.addOrSubtract(var7)) {
            var2 = var5.getDegree() - var1.getDegree();
            int var4 = this.field.multiply(var5.getCoefficient(var5.getDegree()), var3);
            var7 = var1.multiplyByMonomial(var2, var4);
            var6 = var6.addOrSubtract(this.field.buildMonomial(var2, var4));
         }

         return new GenericGFPoly[]{var6, var5};
      }
   }

   int evaluateAt(int var1) {
      int var3 = 0;
      if (var1 == 0) {
         return this.getCoefficient(0);
      } else {
         int var2 = 1;
         int var4;
         int[] var5;
         if (var1 == 1) {
            var5 = this.coefficients;
            var4 = var5.length;
            var2 = 0;

            for(var1 = var3; var1 < var4; ++var1) {
               var2 = GenericGF.addOrSubtract(var2, var5[var1]);
            }

            return var2;
         } else {
            var5 = this.coefficients;
            var3 = var5[0];

            for(var4 = var5.length; var2 < var4; ++var2) {
               var3 = GenericGF.addOrSubtract(this.field.multiply(var1, var3), this.coefficients[var2]);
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

   GenericGFPoly multiply(int var1) {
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

         return new GenericGFPoly(this.field, var4);
      }
   }

   GenericGFPoly multiply(GenericGFPoly var1) {
      if (!this.field.equals(var1.field)) {
         throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
      } else if (!this.isZero() && !var1.isZero()) {
         int[] var8 = this.coefficients;
         int var5 = var8.length;
         int[] var10 = var1.coefficients;
         int var4 = var10.length;
         int[] var9 = new int[var5 + var4 - 1];

         for(int var2 = 0; var2 < var5; ++var2) {
            int var6 = var8[var2];

            for(int var3 = 0; var3 < var4; ++var3) {
               int var7 = var2 + var3;
               var9[var7] = GenericGF.addOrSubtract(var9[var7], this.field.multiply(var6, var10[var3]));
            }
         }

         return new GenericGFPoly(this.field, var9);
      } else {
         return this.field.getZero();
      }
   }

   GenericGFPoly multiplyByMonomial(int var1, int var2) {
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

         return new GenericGFPoly(this.field, var4);
      }
   }

   public String toString() {
      if (this.isZero()) {
         return "0";
      } else {
         StringBuilder var4 = new StringBuilder(this.getDegree() * 8);

         for(int var1 = this.getDegree(); var1 >= 0; --var1) {
            int var3 = this.getCoefficient(var1);
            if (var3 != 0) {
               int var2;
               if (var3 < 0) {
                  if (var1 == this.getDegree()) {
                     var4.append("-");
                  } else {
                     var4.append(" - ");
                  }

                  var2 = -var3;
               } else {
                  var2 = var3;
                  if (var4.length() > 0) {
                     var4.append(" + ");
                     var2 = var3;
                  }
               }

               if (var1 == 0 || var2 != 1) {
                  var2 = this.field.log(var2);
                  if (var2 == 0) {
                     var4.append('1');
                  } else if (var2 == 1) {
                     var4.append('a');
                  } else {
                     var4.append("a^");
                     var4.append(var2);
                  }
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
}
