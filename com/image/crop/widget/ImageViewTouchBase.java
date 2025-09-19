package com.image.crop.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.widget.AppCompatImageView;
import com.tpln.core.utils.DateUtil;

abstract class ImageViewTouchBase extends AppCompatImageView {
   private static final float SCALE_RATE = 1.25F;
   protected Matrix baseMatrix = new Matrix();
   protected final RotateBitmap bitmapDisplayed = new RotateBitmap((Bitmap)null, 0);
   private final Matrix displayMatrix = new Matrix();
   protected Handler handler = new Handler();
   private final float[] matrixValues = new float[9];
   float maxZoom;
   private Runnable onLayoutRunnable;
   private Recycler recycler;
   protected Matrix suppMatrix = new Matrix();
   int thisHeight = -1;
   int thisWidth = -1;

   public ImageViewTouchBase(Context var1) {
      super(var1);
      this.init();
   }

   public ImageViewTouchBase(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public ImageViewTouchBase(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private float centerHorizontal(RectF var1, float var2, float var3) {
      float var4 = (float)this.getWidth();
      if (var2 < var4) {
         var3 = (var4 - var2) / 2.0F;
         var2 = var1.left;
      } else {
         if (var1.left > 0.0F) {
            var3 = -var1.left;
            return var3;
         }

         if (!(var1.right < var4)) {
            return var3;
         }

         var2 = var1.right;
         var3 = var4;
      }

      var3 -= var2;
      return var3;
   }

   private float centerVertical(RectF var1, float var2, float var3) {
      float var4 = (float)this.getHeight();
      if (var2 < var4) {
         var3 = (var4 - var2) / 2.0F - var1.top;
      } else if (var1.top > 0.0F) {
         var3 = -var1.top;
      } else if (var1.bottom < var4) {
         var3 = (float)this.getHeight() - var1.bottom;
      }

      return var3;
   }

   private void getProperBaseMatrix(RotateBitmap var1, Matrix var2, boolean var3) {
      float var7 = (float)this.getWidth();
      float var5 = (float)this.getHeight();
      float var6 = (float)var1.getWidth();
      float var8 = (float)var1.getHeight();
      var2.reset();
      float var4 = Math.min(Math.min(var7 / var6, 3.0F), Math.min(var5 / var8, 3.0F));
      if (var3) {
         var2.postConcat(var1.getRotateMatrix());
      }

      var2.postScale(var4, var4);
      var2.postTranslate((var7 - var6 * var4) / 2.0F, (var5 - var8 * var4) / 2.0F);
   }

   private void init() {
      this.setScaleType(ScaleType.MATRIX);
   }

   private void setImageBitmap(Bitmap var1, int var2) {
      super.setImageBitmap(var1);
      Drawable var3 = this.getDrawable();
      if (var3 != null) {
         var3.setDither(true);
      }

      Bitmap var5 = this.bitmapDisplayed.getBitmap();
      this.bitmapDisplayed.setBitmap(var1);
      this.bitmapDisplayed.setRotation(var2);
      if (var5 != null && var5 != var1) {
         Recycler var4 = this.recycler;
         if (var4 != null) {
            var4.recycle(var5);
         }
      }

   }

   protected float calculateMaxZoom() {
      return this.bitmapDisplayed.getBitmap() == null ? 1.0F : Math.max((float)this.bitmapDisplayed.getWidth() / (float)this.thisWidth, (float)this.bitmapDisplayed.getHeight() / (float)this.thisHeight) * 4.0F;
   }

   protected void center() {
      Bitmap var4 = this.bitmapDisplayed.getBitmap();
      if (var4 != null) {
         Matrix var3 = this.getImageViewMatrix();
         RectF var5 = new RectF(0.0F, 0.0F, (float)var4.getWidth(), (float)var4.getHeight());
         var3.mapRect(var5);
         float var2 = var5.height();
         float var1 = var5.width();
         var2 = this.centerVertical(var5, var2, 0.0F);
         this.postTranslate(this.centerHorizontal(var5, var1, 0.0F), var2);
         this.setImageMatrix(this.getImageViewMatrix());
      }
   }

   public void clear() {
      this.setImageBitmapResetBase((Bitmap)null, true);
   }

   protected Matrix getImageViewMatrix() {
      this.displayMatrix.set(this.baseMatrix);
      this.displayMatrix.postConcat(this.suppMatrix);
      return this.displayMatrix;
   }

   protected float getScale() {
      return this.getScale(this.suppMatrix);
   }

   protected float getScale(Matrix var1) {
      return this.getValue(var1, 0);
   }

   public Matrix getUnrotatedMatrix() {
      Matrix var1 = new Matrix();
      this.getProperBaseMatrix(this.bitmapDisplayed, var1, false);
      var1.postConcat(this.suppMatrix);
      return var1;
   }

   protected float getValue(Matrix var1, int var2) {
      var1.getValues(this.matrixValues);
      return this.matrixValues[var2];
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (var1 == 4 && var2.getRepeatCount() == 0) {
         var2.startTracking();
         return true;
      } else {
         return super.onKeyDown(var1, var2);
      }
   }

   public boolean onKeyUp(int var1, KeyEvent var2) {
      if (var1 == 4 && var2.isTracking() && !var2.isCanceled() && this.getScale() > 1.0F) {
         this.zoomTo(1.0F);
         return true;
      } else {
         return super.onKeyUp(var1, var2);
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.thisWidth = var4 - var2;
      this.thisHeight = var5 - var3;
      Runnable var6 = this.onLayoutRunnable;
      if (var6 != null) {
         this.onLayoutRunnable = null;
         var6.run();
      }

      if (this.bitmapDisplayed.getBitmap() != null) {
         this.getProperBaseMatrix(this.bitmapDisplayed, this.baseMatrix, true);
         this.setImageMatrix(this.getImageViewMatrix());
      }

   }

   protected void panBy(float var1, float var2) {
      this.postTranslate(var1, var2);
      this.setImageMatrix(this.getImageViewMatrix());
   }

   protected void postTranslate(float var1, float var2) {
      this.suppMatrix.postTranslate(var1, var2);
   }

   public void setImageBitmap(Bitmap var1) {
      this.setImageBitmap(var1, 0);
   }

   public void setImageBitmapResetBase(Bitmap var1, boolean var2) {
      this.setImageRotateBitmapResetBase(new RotateBitmap(var1, 0), var2);
   }

   public void setImageRotateBitmapResetBase(RotateBitmap var1, boolean var2) {
      if (this.getWidth() <= 0) {
         this.onLayoutRunnable = new Runnable(this, var1, var2) {
            final ImageViewTouchBase this$0;
            final RotateBitmap val$bitmap;
            final boolean val$resetSupp;

            {
               this.this$0 = var1;
               this.val$bitmap = var2;
               this.val$resetSupp = var3;
            }

            public void run() {
               this.this$0.setImageRotateBitmapResetBase(this.val$bitmap, this.val$resetSupp);
            }
         };
      } else {
         if (var1.getBitmap() != null) {
            this.getProperBaseMatrix(var1, this.baseMatrix, true);
            this.setImageBitmap(var1.getBitmap(), var1.getRotation());
         } else {
            this.baseMatrix.reset();
            this.setImageBitmap((Bitmap)null);
         }

         if (var2) {
            this.suppMatrix.reset();
         }

         this.setImageMatrix(this.getImageViewMatrix());
         this.maxZoom = this.calculateMaxZoom();
      }
   }

   public void setRecycler(Recycler var1) {
      this.recycler = var1;
   }

   protected void zoomIn() {
      this.zoomIn(1.25F);
   }

   protected void zoomIn(float var1) {
      if (!(this.getScale() >= this.maxZoom)) {
         if (this.bitmapDisplayed.getBitmap() != null) {
            float var3 = (float)this.getWidth() / 2.0F;
            float var2 = (float)this.getHeight() / 2.0F;
            this.suppMatrix.postScale(var1, var1, var3, var2);
            this.setImageMatrix(this.getImageViewMatrix());
         }
      }
   }

   protected void zoomOut() {
      this.zoomOut(1.25F);
   }

   protected void zoomOut(float var1) {
      if (this.bitmapDisplayed.getBitmap() != null) {
         float var2 = (float)this.getWidth() / 2.0F;
         float var3 = (float)this.getHeight() / 2.0F;
         Matrix var4 = new Matrix(this.suppMatrix);
         var1 = 1.0F / var1;
         var4.postScale(var1, var1, var2, var3);
         if (this.getScale(var4) < 1.0F) {
            this.suppMatrix.setScale(1.0F, 1.0F, var2, var3);
         } else {
            this.suppMatrix.postScale(var1, var1, var2, var3);
         }

         this.setImageMatrix(this.getImageViewMatrix());
         this.center();
      }
   }

   protected void zoomTo(float var1) {
      this.zoomTo(var1, (float)this.getWidth() / 2.0F, (float)this.getHeight() / 2.0F);
   }

   protected void zoomTo(float var1, float var2, float var3) {
      float var5 = this.maxZoom;
      float var4 = var1;
      if (var1 > var5) {
         var4 = var5;
      }

      var1 = var4 / this.getScale();
      this.suppMatrix.postScale(var1, var1, var2, var3);
      this.setImageMatrix(this.getImageViewMatrix());
      this.center();
   }

   protected void zoomTo(float var1, float var2, float var3, float var4) {
      float var5 = (var1 - this.getScale()) / var4;
      var1 = this.getScale();
      long var6 = DateUtil.getCurrentTime();
      this.handler.post(new Runnable(this, var4, var6, var1, var5, var2, var3) {
         final ImageViewTouchBase this$0;
         final float val$centerX;
         final float val$centerY;
         final float val$durationMs;
         final float val$incrementPerMs;
         final float val$oldScale;
         final long val$startTime;

         {
            this.this$0 = var1;
            this.val$durationMs = var2;
            this.val$startTime = var3;
            this.val$oldScale = var5;
            this.val$incrementPerMs = var6;
            this.val$centerX = var7;
            this.val$centerY = var8;
         }

         public void run() {
            long var4 = DateUtil.getCurrentTime();
            float var1 = Math.min(this.val$durationMs, (float)(var4 - this.val$startTime));
            float var3 = this.val$oldScale;
            float var2 = this.val$incrementPerMs;
            this.this$0.zoomTo(var3 + var2 * var1, this.val$centerX, this.val$centerY);
            if (var1 < this.val$durationMs) {
               this.this$0.handler.post(this);
            }

         }
      });
   }

   public interface Recycler {
      void recycle(Bitmap var1);
   }
}
