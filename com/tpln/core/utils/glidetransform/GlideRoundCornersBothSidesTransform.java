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

public class GlideRoundCornersBothSidesTransform extends CenterCrop {
   private static final String ID = "androidx.multidexGlideRoundedCornersTransform.1";
   private static final byte[] ID_BYTES;
   private static final int VERSION = 1;
   private float mRadiusLeft;
   private float mRadiusRight;

   static {
      ID_BYTES = "androidx.multidexGlideRoundedCornersTransform.1".getBytes(CHARSET);
   }

   public GlideRoundCornersBothSidesTransform(float var1, float var2) {
      this.mRadiusLeft = (float)ScreenUtils.dp2px(var1);
      this.mRadiusRight = (float)ScreenUtils.dp2px(var2);
   }

   private void drawPath(float[] var1, Canvas var2, Paint var3, Path var4, int var5, int var6) {
      var4.addRoundRect(new RectF(0.0F, 0.0F, (float)var5, (float)var6), var1, Direction.CW);
      var2.drawPath(var4, var3);
   }

   private void drawRoundRect(Canvas var1, Paint var2, Path var3, int var4, int var5) {
      float var7 = this.mRadiusLeft;
      float var6 = this.mRadiusRight;
      this.drawPath(new float[]{var7, var7, var6, var6, var6, var6, var7, var7}, var1, var2, var3, var4, var5);
   }

   private Bitmap roundCrop(BitmapPool var1, Bitmap var2) {
      if (var2 == null) {
         return null;
      } else {
         int var3 = var2.getWidth();
         int var4 = var2.getHeight();
         Bitmap var5 = var1.get(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
         Canvas var6 = new Canvas(var5);
         Paint var7 = new Paint();
         var7.setShader(new BitmapShader(var2, TileMode.CLAMP, TileMode.CLAMP));
         var7.setAntiAlias(true);
         this.drawRoundRect(var6, var7, new Path(), var3, var4);
         return var5;
      }
   }

   public boolean equals(Object var1) {
      return var1 instanceof GlideRoundCornersBothSidesTransform;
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
}
