package com.tpln.core.utils.glidetransform;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Path.Direction;
import android.graphics.Shader.TileMode;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.tpln.core.utils.ScreenUtils;
import java.security.MessageDigest;

public class GlideRoundedCornersTransform extends CenterCrop {
   private static final String ID = "androidx.multidexGlideRoundedCornersTransform.1";
   private static final byte[] ID_BYTES;
   private static final int VERSION = 1;
   private CornerType mCornerType;
   private float mRadius;

   static {
      ID_BYTES = "androidx.multidexGlideRoundedCornersTransform.1".getBytes(CHARSET);
   }

   public GlideRoundedCornersTransform(float var1, CornerType var2) {
      this.mRadius = (float)ScreenUtils.dp2px(var1);
      this.mCornerType = var2;
   }

   private void drawPath(float[] var1, Canvas var2, Paint var3, Path var4, int var5, int var6) {
      var4.addRoundRect(new RectF(0.0F, 0.0F, (float)var5, (float)var6), var1, Direction.CW);
      var2.drawPath(var4, var3);
   }

   private void drawRoundRect(Canvas var1, Paint var2, Path var3, int var4, int var5) {
      float var6;
      switch (null.$SwitchMap$com$tpln$core$utils$glidetransform$GlideRoundedCornersTransform$CornerType[this.mCornerType.ordinal()]) {
         case 1:
            var6 = this.mRadius;
            this.drawPath(new float[]{var6, var6, var6, var6, var6, var6, var6, var6}, var1, var2, var3, var4, var5);
            break;
         case 2:
            var6 = this.mRadius;
            this.drawPath(new float[]{var6, var6, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 3:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, var6, var6, 0.0F, 0.0F, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 4:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, 0.0F, 0.0F, var6, var6, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 5:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, var6, var6}, var1, var2, var3, var4, var5);
            break;
         case 6:
            var6 = this.mRadius;
            this.drawPath(new float[]{var6, var6, var6, var6, 0.0F, 0.0F, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 7:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, 0.0F, 0.0F, var6, var6, var6, var6}, var1, var2, var3, var4, var5);
            break;
         case 8:
            var6 = this.mRadius;
            this.drawPath(new float[]{var6, var6, 0.0F, 0.0F, 0.0F, 0.0F, var6, var6}, var1, var2, var3, var4, var5);
            break;
         case 9:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, var6, var6, var6, var6, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 10:
            var6 = this.mRadius;
            this.drawPath(new float[]{var6, var6, 0.0F, 0.0F, var6, var6, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 11:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, var6, var6, 0.0F, 0.0F, var6, var6}, var1, var2, var3, var4, var5);
            break;
         case 12:
            var6 = this.mRadius;
            this.drawPath(new float[]{var6, var6, var6, var6, var6, var6, 0.0F, 0.0F}, var1, var2, var3, var4, var5);
            break;
         case 13:
            var6 = this.mRadius;
            this.drawPath(new float[]{0.0F, 0.0F, var6, var6, var6, var6, var6, var6}, var1, var2, var3, var4, var5);
            break;
         default:
            throw new RuntimeException("RoundedCorners type not belong to CornerType");
      }

   }

   private Bitmap roundCrop(BitmapPool var1, Bitmap var2) {
      if (var2 == null) {
         return null;
      } else {
         int var4 = var2.getWidth();
         int var3 = var2.getHeight();
         Bitmap var5 = var1.get(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
         Bitmap var8 = var5;
         if (var5 == null) {
            var8 = Bitmap.createBitmap(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
         }

         Canvas var6 = new Canvas(var8);
         Paint var7 = new Paint();
         var7.setShader(new BitmapShader(var2, TileMode.CLAMP, TileMode.CLAMP));
         var7.setAntiAlias(true);
         this.drawRoundRect(var6, var7, new Path(), var4, var3);
         return var8;
      }
   }

   public boolean equals(Object var1) {
      return var1 instanceof GlideRoundedCornersTransform;
   }

   public int hashCode() {
      return 918001020;
   }

   protected Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4) {
      return this.roundCrop(var1, super.transform(var1, var2, var3, var4));
   }

   public void updateDiskCacheKey(MessageDigest var1) {
      var1.update(ID_BYTES);
   }

   public static enum CornerType {
      private static final CornerType[] $VALUES;
      ALL,
      BOTTOM,
      BOTTOM_LEFT,
      BOTTOM_RIGHT,
      LEFT,
      RIGHT,
      TOP,
      TOP_LEFT,
      TOP_LEFT_BOTTOM_RIGHT,
      TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT,
      TOP_RIGHT,
      TOP_RIGHT_BOTTOM_LEFT,
      TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT;

      static {
         CornerType var4 = new CornerType("ALL", 0);
         ALL = var4;
         CornerType var5 = new CornerType("TOP_LEFT", 1);
         TOP_LEFT = var5;
         CornerType var8 = new CornerType("TOP_RIGHT", 2);
         TOP_RIGHT = var8;
         CornerType var2 = new CornerType("BOTTOM_LEFT", 3);
         BOTTOM_LEFT = var2;
         CornerType var10 = new CornerType("BOTTOM_RIGHT", 4);
         BOTTOM_RIGHT = var10;
         CornerType var3 = new CornerType("TOP", 5);
         TOP = var3;
         CornerType var6 = new CornerType("BOTTOM", 6);
         BOTTOM = var6;
         CornerType var7 = new CornerType("LEFT", 7);
         LEFT = var7;
         CornerType var0 = new CornerType("RIGHT", 8);
         RIGHT = var0;
         CornerType var11 = new CornerType("TOP_LEFT_BOTTOM_RIGHT", 9);
         TOP_LEFT_BOTTOM_RIGHT = var11;
         CornerType var9 = new CornerType("TOP_RIGHT_BOTTOM_LEFT", 10);
         TOP_RIGHT_BOTTOM_LEFT = var9;
         CornerType var1 = new CornerType("TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT", 11);
         TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT = var1;
         CornerType var12 = new CornerType("TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT", 12);
         TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT = var12;
         $VALUES = new CornerType[]{var4, var5, var8, var2, var10, var3, var6, var7, var0, var11, var9, var1, var12};
      }
   }
}
