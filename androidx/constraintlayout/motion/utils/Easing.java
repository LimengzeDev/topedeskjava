package androidx.constraintlayout.motion.utils;

import android.util.Log;
import java.util.Arrays;

public class Easing {
   private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
   private static final String ACCELERATE_NAME = "accelerate";
   private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
   private static final String DECELERATE_NAME = "decelerate";
   private static final String LINEAR = "cubic(1, 1, 0, 0)";
   private static final String LINEAR_NAME = "linear";
   public static String[] NAMED_EASING = new String[]{"standard", "accelerate", "decelerate", "linear"};
   private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
   private static final String STANDARD_NAME = "standard";
   static Easing sDefault = new Easing();
   String str = "identity";

   public static Easing getInterpolator(String var0) {
      if (var0 == null) {
         return null;
      } else if (var0.startsWith("cubic")) {
         return new CubicEasing(var0);
      } else {
         var0.hashCode();
         switch (var0) {
            case "accelerate":
               return new CubicEasing("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
               return new CubicEasing("cubic(0.0, 0.0, 0.2, 0.95)");
            case "linear":
               return new CubicEasing("cubic(1, 1, 0, 0)");
            case "standard":
               return new CubicEasing("cubic(0.4, 0.0, 0.2, 1)");
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or ");
               var2.append(Arrays.toString(NAMED_EASING));
               Log.e("ConstraintSet", var2.toString());
               return sDefault;
         }
      }
   }

   public double get(double var1) {
      return var1;
   }

   public double getDiff(double var1) {
      return 1.0;
   }

   public String toString() {
      return this.str;
   }

   static class CubicEasing extends Easing {
      private static double d_error;
      private static double error;
      double x1;
      double x2;
      double y1;
      double y2;

      public CubicEasing(double var1, double var3, double var5, double var7) {
         this.setup(var1, var3, var5, var7);
      }

      CubicEasing(String var1) {
         this.str = var1;
         int var3 = var1.indexOf(40);
         int var2 = var1.indexOf(44, var3);
         this.x1 = Double.parseDouble(var1.substring(var3 + 1, var2).trim());
         var3 = var2 + 1;
         var2 = var1.indexOf(44, var3);
         this.y1 = Double.parseDouble(var1.substring(var3, var2).trim());
         ++var2;
         var3 = var1.indexOf(44, var2);
         this.x2 = Double.parseDouble(var1.substring(var2, var3).trim());
         var2 = var3 + 1;
         this.y2 = Double.parseDouble(var1.substring(var2, var1.indexOf(41, var2)).trim());
      }

      private double getDiffX(double var1) {
         double var3 = 1.0 - var1;
         double var7 = this.x1;
         double var5 = this.x2;
         return var3 * 3.0 * var3 * var7 + var3 * 6.0 * var1 * (var5 - var7) + 3.0 * var1 * var1 * (1.0 - var5);
      }

      private double getDiffY(double var1) {
         double var7 = 1.0 - var1;
         double var3 = this.y1;
         double var5 = this.y2;
         return var7 * 3.0 * var7 * var3 + var7 * 6.0 * var1 * (var5 - var3) + 3.0 * var1 * var1 * (1.0 - var5);
      }

      private double getX(double var1) {
         double var5 = 1.0 - var1;
         double var3 = 3.0 * var5;
         return this.x1 * var5 * var3 * var1 + this.x2 * var3 * var1 * var1 + var1 * var1 * var1;
      }

      private double getY(double var1) {
         double var5 = 1.0 - var1;
         double var3 = 3.0 * var5;
         return this.y1 * var5 * var3 * var1 + this.y2 * var3 * var1 * var1 + var1 * var1 * var1;
      }

      public double get(double var1) {
         if (var1 <= 0.0) {
            return 0.0;
         } else if (var1 >= 1.0) {
            return 1.0;
         } else {
            double var5 = 0.5;
            double var3 = 0.5;

            double var7;
            while(var5 > error) {
               var7 = this.getX(var3);
               var5 *= 0.5;
               if (var7 < var1) {
                  var3 += var5;
               } else {
                  var3 -= var5;
               }
            }

            double var9 = var3 - var5;
            var7 = this.getX(var9);
            var3 += var5;
            var5 = this.getX(var3);
            var9 = this.getY(var9);
            return (this.getY(var3) - var9) * (var1 - var7) / (var5 - var7) + var9;
         }
      }

      public double getDiff(double var1) {
         double var5 = 0.5;
         double var3 = 0.5;

         double var7;
         while(var5 > d_error) {
            var7 = this.getX(var3);
            var5 *= 0.5;
            if (var7 < var1) {
               var3 += var5;
            } else {
               var3 -= var5;
            }
         }

         var7 = var3 - var5;
         var1 = this.getX(var7);
         var5 += var3;
         var3 = this.getX(var5);
         var7 = this.getY(var7);
         return (this.getY(var5) - var7) / (var3 - var1);
      }

      void setup(double var1, double var3, double var5, double var7) {
         this.x1 = var1;
         this.y1 = var3;
         this.x2 = var5;
         this.y2 = var7;
      }
   }
}
