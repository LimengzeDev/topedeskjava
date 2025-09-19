package com.tpln.view.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Path.Direction;
import android.graphics.Shader.TileMode;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import java.security.MessageDigest;

public class GlideRoundTransform implements Transformation<Bitmap> {
   private boolean isLeftBottom;
   private boolean isLeftTop;
   private boolean isRightBotoom;
   private boolean isRightTop;
   private float leftBottom_radius;
   private float leftTop_radius;
   private BitmapPool mBitmapPool;
   private float rightBottom_radius;
   private float rightTop_radius;

   public GlideRoundTransform(Context var1, float var2, float var3, float var4, float var5) {
      this.mBitmapPool = Glide.get(var1).getBitmapPool();
      this.leftTop_radius = var2;
      if (var2 != 0.0F) {
         this.isLeftTop = true;
      }

      this.leftBottom_radius = var3;
      if (var3 != 0.0F) {
         this.isLeftBottom = true;
      }

      this.rightTop_radius = var4;
      if (var4 != 0.0F) {
         this.isRightTop = true;
      }

      this.rightBottom_radius = var5;
      if (var5 != 0.0F) {
         this.isRightBotoom = true;
      }

   }

   public Resource<Bitmap> transform(Context var1, Resource<Bitmap> var2, int var3, int var4) {
      Bitmap var12 = (Bitmap)var2.get();
      float var5;
      float var6;
      float var7;
      int var9;
      if (var3 > var4) {
         var7 = (float)var4;
         var6 = (float)var3;
         var5 = var7 / var6;
         var9 = var12.getWidth();
         int var10 = (int)((float)var12.getWidth() * var5);
         var3 = var10;
         if (var10 > var12.getHeight()) {
            var5 = var6 / var7;
            var3 = var12.getHeight();
            var9 = (int)((float)var12.getHeight() * var5);
         }
      } else if (var3 < var4) {
         var6 = (float)var3;
         var7 = (float)var4;
         var5 = var6 / var7;
         var3 = var12.getHeight();
         var9 = (int)((float)var12.getHeight() * var5);
         if (var9 > var12.getWidth()) {
            var5 = var7 / var6;
            var9 = var12.getWidth();
            var3 = (int)((float)var12.getWidth() * var5);
         }
      } else {
         var9 = var12.getHeight();
         var3 = var9;
      }

      var5 = this.leftTop_radius;
      var6 = (float)var3 / (float)var4;
      this.leftTop_radius = var5 * var6;
      this.leftBottom_radius *= var6;
      this.rightTop_radius *= var6;
      this.rightBottom_radius *= var6;
      Bitmap var16 = this.mBitmapPool.get(var9, var3, Config.ARGB_8888);
      Bitmap var15 = var16;
      if (var16 == null) {
         var15 = Bitmap.createBitmap(var9, var3, Config.ARGB_8888);
      }

      Canvas var17 = new Canvas(var15);
      Paint var11 = new Paint();
      BitmapShader var13 = new BitmapShader(var12, TileMode.CLAMP, TileMode.CLAMP);
      var4 = (var12.getWidth() - var9) / 2;
      var3 = (var12.getHeight() - var3) / 2;
      if (var4 != 0 || var3 != 0) {
         Matrix var18 = new Matrix();
         var18.setTranslate((float)(-var4), (float)(-var3));
         var13.setLocalMatrix(var18);
      }

      var11.setShader(var13);
      var11.setAntiAlias(true);
      RectF var14 = new RectF(0.0F, 0.0F, (float)var17.getWidth(), (float)var17.getHeight());
      var6 = this.leftTop_radius;
      var7 = this.rightTop_radius;
      float var8 = this.rightBottom_radius;
      var5 = this.leftBottom_radius;
      Path var19 = new Path();
      Path.Direction var20 = Direction.CW;
      var19.addRoundRect(var14, new float[]{var6, var6, var7, var7, var8, var8, var5, var5}, var20);
      var17.drawPath(var19, var11);
      return BitmapResource.obtain(var15, this.mBitmapPool);
   }

   public void updateDiskCacheKey(MessageDigest var1) {
   }
}
