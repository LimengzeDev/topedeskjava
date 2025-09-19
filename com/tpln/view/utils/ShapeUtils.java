package com.tpln.view.utils;

import android.graphics.Path;
import android.graphics.Path.Direction;

public final class ShapeUtils {
   public static Path roundedRect(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      Path var12 = new Path();
      float var8 = var4;
      if (var4 < 0.0F) {
         var8 = 0.0F;
      }

      float var9 = var5;
      if (var5 < 0.0F) {
         var9 = 0.0F;
      }

      var5 = var6;
      if (var6 < 0.0F) {
         var5 = 0.0F;
      }

      var4 = var7;
      if (var7 < 0.0F) {
         var4 = 0.0F;
      }

      float var10 = var2 - var0;
      float var11 = var3 - var1;
      var3 = Math.min(var10, var11) / 2.0F;
      var6 = var8;
      if (var8 > var3) {
         var6 = var3;
      }

      var7 = var9;
      if (var9 > var3) {
         var7 = var3;
      }

      var8 = var5;
      if (var5 > var3) {
         var8 = var3;
      }

      var5 = var4;
      if (var4 > var3) {
         var5 = var3;
      }

      if (var6 == var7 && var7 == var8 && var8 == var5 && var6 == var3) {
         var12.addCircle(var0 + var3, var1 + var3, var3, Direction.CW);
         return var12;
      } else {
         var12.moveTo(var2, var1 + var7);
         if (var7 > 0.0F) {
            var0 = -var7;
            var12.rQuadTo(0.0F, var0, var0, var0);
         } else {
            var0 = -var7;
            var12.rLineTo(0.0F, var0);
            var12.rLineTo(var0, 0.0F);
         }

         var12.rLineTo(-(var10 - var7 - var6), 0.0F);
         if (var6 > 0.0F) {
            var0 = -var6;
            var12.rQuadTo(var0, 0.0F, var0, var6);
         } else {
            var12.rLineTo(-var6, 0.0F);
            var12.rLineTo(0.0F, var6);
         }

         var12.rLineTo(0.0F, var11 - var6 - var5);
         if (var5 > 0.0F) {
            var12.rQuadTo(0.0F, var5, var5, var5);
         } else {
            var12.rLineTo(0.0F, var5);
            var12.rLineTo(var5, 0.0F);
         }

         var12.rLineTo(var10 - var5 - var8, 0.0F);
         if (var8 > 0.0F) {
            var12.rQuadTo(var8, 0.0F, var8, -var8);
         } else {
            var12.rLineTo(var8, 0.0F);
            var12.rLineTo(0.0F, -var8);
         }

         var12.rLineTo(0.0F, -(var11 - var8 - var7));
         var12.close();
         return var12;
      }
   }

   public static Path roundedRect(float var0, float var1, float var2, float var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      Path var13 = new Path();
      float var10 = var4;
      if (var4 < 0.0F) {
         var10 = 0.0F;
      }

      var4 = var5;
      if (var5 < 0.0F) {
         var4 = 0.0F;
      }

      float var11 = var2 - var0;
      float var12 = var3 - var1;
      var3 = var11 / 2.0F;
      var0 = var10;
      if (var10 > var3) {
         var0 = var3;
      }

      var5 = var12 / 2.0F;
      var3 = var4;
      if (var4 > var5) {
         var3 = var5;
      }

      var4 = var11 - var0 * 2.0F;
      var5 = var12 - 2.0F * var3;
      var13.moveTo(var2, var1 + var3);
      if (var7) {
         var1 = -var3;
         var13.rQuadTo(0.0F, var1, -var0, var1);
      } else {
         var13.rLineTo(0.0F, -var3);
         var13.rLineTo(-var0, 0.0F);
      }

      var13.rLineTo(-var4, 0.0F);
      if (var6) {
         var1 = -var0;
         var13.rQuadTo(var1, 0.0F, var1, var3);
      } else {
         var13.rLineTo(-var0, 0.0F);
         var13.rLineTo(0.0F, var3);
      }

      var13.rLineTo(0.0F, var5);
      if (var9) {
         var13.rQuadTo(0.0F, var3, var0, var3);
      } else {
         var13.rLineTo(0.0F, var3);
         var13.rLineTo(var0, 0.0F);
      }

      var13.rLineTo(var4, 0.0F);
      if (var8) {
         var13.rQuadTo(var0, 0.0F, var0, -var3);
      } else {
         var13.rLineTo(var0, 0.0F);
         var13.rLineTo(0.0F, -var3);
      }

      var13.rLineTo(0.0F, -var5);
      var13.close();
      return var13;
   }
}
