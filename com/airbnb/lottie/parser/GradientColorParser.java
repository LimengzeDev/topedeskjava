package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GradientColorParser implements ValueParser<GradientColor> {
   private int colorPoints;

   public GradientColorParser(int var1) {
      this.colorPoints = var1;
   }

   private void addOpacityStopsToGradientIfNeeded(GradientColor var1, List<Float> var2) {
      int var3 = this.colorPoints * 4;
      if (var2.size() > var3) {
         int var4 = (var2.size() - var3) / 2;
         double[] var7 = new double[var4];
         double[] var8 = new double[var4];
         byte var6 = 0;
         int var5 = 0;

         while(true) {
            var4 = var6;
            if (var3 >= var2.size()) {
               while(var4 < var1.getSize()) {
                  var3 = var1.getColors()[var4];
                  var3 = Color.argb(this.getOpacityAtPosition((double)var1.getPositions()[var4], var7, var8), Color.red(var3), Color.green(var3), Color.blue(var3));
                  var1.getColors()[var4] = var3;
                  ++var4;
               }

               return;
            }

            if (var3 % 2 == 0) {
               var7[var5] = (double)(Float)var2.get(var3);
            } else {
               var8[var5] = (double)(Float)var2.get(var3);
               ++var5;
            }

            ++var3;
         }
      }
   }

   private int getOpacityAtPosition(double var1, double[] var3, double[] var4) {
      int var9 = 1;

      while(true) {
         if (var9 >= var3.length) {
            var1 = var4[var4.length - 1];
            break;
         }

         int var10 = var9 - 1;
         double var7 = var3[var10];
         double var5 = var3[var9];
         if (var3[var9] >= var1) {
            var1 = MiscUtils.clamp((var1 - var7) / (var5 - var7), 0.0, 1.0);
            var1 = MiscUtils.lerp(var4[var10], var4[var9], var1);
            break;
         }

         ++var9;
      }

      return (int)(var1 * 255.0);
   }

   public GradientColor parse(JsonReader var1, float var2) throws IOException {
      ArrayList var11 = new ArrayList();
      JsonReader.Token var12 = var1.peek();
      JsonReader.Token var13 = JsonReader.Token.BEGIN_ARRAY;
      int var8 = 0;
      boolean var6;
      if (var12 == var13) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         var1.beginArray();
      }

      while(var1.hasNext()) {
         var11.add((float)var1.nextDouble());
      }

      if (var6) {
         var1.endArray();
      }

      if (this.colorPoints == -1) {
         this.colorPoints = var11.size() / 4;
      }

      int var16 = this.colorPoints;
      float[] var17 = new float[var16];
      int[] var14 = new int[var16];
      int var9 = 0;
      int var7 = 0;
      var16 = var8;

      for(var8 = var9; var16 < this.colorPoints * 4; ++var16) {
         int var10 = var16 / 4;
         double var3 = (double)(Float)var11.get(var16);
         var9 = var16 % 4;
         if (var9 != 0) {
            if (var9 != 1) {
               if (var9 != 2) {
                  if (var9 == 3) {
                     var14[var10] = Color.argb(255, var8, var7, (int)(var3 * 255.0));
                  }
               } else {
                  var7 = (int)(var3 * 255.0);
               }
            } else {
               var8 = (int)(var3 * 255.0);
            }
         } else {
            if (var10 > 0) {
               float var5 = var17[var10 - 1];
               var2 = (float)var3;
               if (var5 >= var2) {
                  var17[var10] = var2 + 0.01F;
                  continue;
               }
            }

            var17[var10] = (float)var3;
         }
      }

      GradientColor var15 = new GradientColor(var17, var14);
      this.addOpacityStopsToGradientIfNeeded(var15, var11);
      return var15;
   }
}
