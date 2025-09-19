package com.tpln.view.widget.iv.round;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Bitmap.Config;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.tpln.core.utils.L;
import java.util.HashSet;

public class RoundDrawable extends Drawable {
   public static final int DEFAULT_BORDER_COLOR = -16777216;
   public static final String TAG = "RoundedDrawable";
   private final Bitmap mBitmap;
   private final int mBitmapHeight;
   private final Paint mBitmapPaint;
   private final RectF mBitmapRect;
   private final int mBitmapWidth;
   private ColorStateList mBorderColor;
   private final Paint mBorderPaint;
   private final RectF mBorderRect;
   private float mBorderWidth;
   private final RectF mBounds = new RectF();
   private float mCornerRadius;
   private final boolean[] mCornersRounded;
   private final RectF mDrawableRect = new RectF();
   private boolean mOval;
   private boolean mRebuildShader;
   private ImageView.ScaleType mScaleType;
   private final Matrix mShaderMatrix;
   private final RectF mSquareCornersRect;
   private Shader.TileMode mTileModeX;
   private Shader.TileMode mTileModeY;

   public RoundDrawable(Bitmap var1) {
      RectF var4 = new RectF();
      this.mBitmapRect = var4;
      this.mBorderRect = new RectF();
      this.mShaderMatrix = new Matrix();
      this.mSquareCornersRect = new RectF();
      this.mTileModeX = TileMode.CLAMP;
      this.mTileModeY = TileMode.CLAMP;
      this.mRebuildShader = true;
      this.mCornerRadius = 0.0F;
      this.mCornersRounded = new boolean[]{(boolean)1, (boolean)1, (boolean)1, (boolean)1};
      this.mOval = false;
      this.mBorderWidth = 0.0F;
      this.mBorderColor = ColorStateList.valueOf(-16777216);
      this.mScaleType = ScaleType.FIT_CENTER;
      this.mBitmap = var1;
      int var2 = var1.getWidth();
      this.mBitmapWidth = var2;
      int var3 = var1.getHeight();
      this.mBitmapHeight = var3;
      var4.set(0.0F, 0.0F, (float)var2, (float)var3);
      Paint var5 = new Paint();
      this.mBitmapPaint = var5;
      var5.setStyle(Style.FILL);
      var5.setAntiAlias(true);
      var5 = new Paint();
      this.mBorderPaint = var5;
      var5.setStyle(Style.STROKE);
      var5.setAntiAlias(true);
      var5.setColor(this.mBorderColor.getColorForState(this.getState(), -16777216));
      var5.setStrokeWidth(this.mBorderWidth);
   }

   private static boolean all(boolean[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var0[var1]) {
            return false;
         }
      }

      return true;
   }

   private static boolean any(boolean[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var0[var1]) {
            return true;
         }
      }

      return false;
   }

   public static Bitmap drawableToBitmap(Drawable var0) {
      if (var0 instanceof BitmapDrawable) {
         return ((BitmapDrawable)var0).getBitmap();
      } else {
         int var1 = Math.max(var0.getIntrinsicWidth(), 2);
         int var2 = Math.max(var0.getIntrinsicHeight(), 2);

         Bitmap var3;
         Bitmap var7;
         try {
            var3 = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
            Canvas var4 = new Canvas(var3);
            var0.setBounds(0, 0, var4.getWidth(), var4.getHeight());
            var0.draw(var4);
         } catch (Throwable var6) {
            var6.printStackTrace();
            L.dl("RoundedDrawable", "Failed to create bitmap from drawable!");
            var7 = null;
            return var7;
         }

         var7 = var3;
         return var7;
      }
   }

   public static RoundDrawable fromBitmap(Bitmap var0) {
      return var0 != null ? new RoundDrawable(var0) : null;
   }

   public static Drawable fromDrawable(Drawable var0) {
      Object var3 = var0;
      if (var0 != null) {
         if (var0 instanceof RoundDrawable) {
            return var0;
         }

         if (var0 instanceof LayerDrawable) {
            Drawable.ConstantState var6 = var0.mutate().getConstantState();
            if (var6 != null) {
               var0 = var6.newDrawable();
            }

            LayerDrawable var5 = (LayerDrawable)var0;
            int var2 = var5.getNumberOfLayers();

            for(int var1 = 0; var1 < var2; ++var1) {
               Drawable var7 = var5.getDrawable(var1);
               var5.setDrawableByLayerId(var5.getId(var1), fromDrawable(var7));
            }

            return var5;
         }

         Bitmap var4 = drawableToBitmap(var0);
         var3 = var0;
         if (var4 != null) {
            var3 = new RoundDrawable(var4);
         }
      }

      return (Drawable)var3;
   }

   private static boolean only(int var0, boolean[] var1) {
      int var3 = var1.length;
      int var2 = 0;

      while(true) {
         boolean var4 = true;
         if (var2 >= var3) {
            return true;
         }

         boolean var5 = var1[var2];
         if (var2 != var0) {
            var4 = false;
         }

         if (var5 != var4) {
            return false;
         }

         ++var2;
      }
   }

   private void redrawBitmapForSquareCorners(Canvas var1) {
      if (!all(this.mCornersRounded)) {
         if (this.mCornerRadius != 0.0F) {
            float var6 = this.mDrawableRect.left;
            float var2 = this.mDrawableRect.top;
            float var3 = this.mDrawableRect.width() + var6;
            float var4 = this.mDrawableRect.height() + var2;
            float var5 = this.mCornerRadius;
            if (!this.mCornersRounded[0]) {
               this.mSquareCornersRect.set(var6, var2, var6 + var5, var2 + var5);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

            if (!this.mCornersRounded[1]) {
               this.mSquareCornersRect.set(var3 - var5, var2, var3, var5);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

            if (!this.mCornersRounded[2]) {
               this.mSquareCornersRect.set(var3 - var5, var4 - var5, var3, var4);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

            if (!this.mCornersRounded[3]) {
               this.mSquareCornersRect.set(var6, var4 - var5, var5 + var6, var4);
               var1.drawRect(this.mSquareCornersRect, this.mBitmapPaint);
            }

         }
      }
   }

   private void redrawBorderForSquareCorners(Canvas var1) {
      if (!all(this.mCornersRounded)) {
         if (this.mCornerRadius != 0.0F) {
            float var3 = this.mDrawableRect.left;
            float var4 = this.mDrawableRect.top;
            float var2 = var3 + this.mDrawableRect.width();
            float var6 = var4 + this.mDrawableRect.height();
            float var5 = this.mCornerRadius;
            float var7 = this.mBorderWidth / 2.0F;
            if (!this.mCornersRounded[0]) {
               var1.drawLine(var3 - var7, var4, var3 + var5, var4, this.mBorderPaint);
               var1.drawLine(var3, var4 - var7, var3, var4 + var5, this.mBorderPaint);
            }

            if (!this.mCornersRounded[1]) {
               var1.drawLine(var2 - var5 - var7, var4, var2, var4, this.mBorderPaint);
               var1.drawLine(var2, var4 - var7, var2, var4 + var5, this.mBorderPaint);
            }

            if (!this.mCornersRounded[2]) {
               var1.drawLine(var2 - var5 - var7, var6, var2 + var7, var6, this.mBorderPaint);
               var1.drawLine(var2, var6 - var5, var2, var6, this.mBorderPaint);
            }

            if (!this.mCornersRounded[3]) {
               var1.drawLine(var3 - var7, var6, var3 + var5, var6, this.mBorderPaint);
               var1.drawLine(var3, var6 - var5, var3, var6, this.mBorderPaint);
            }

         }
      }
   }

   private void updateShaderMatrix() {
      int var6 = null.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
      float var1;
      RectF var7;
      if (var6 != 1) {
         float var2;
         float var3;
         if (var6 != 2) {
            if (var6 != 3) {
               if (var6 != 5) {
                  if (var6 != 6) {
                     if (var6 != 7) {
                        this.mBorderRect.set(this.mBitmapRect);
                        this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBounds, ScaleToFit.CENTER);
                        this.mShaderMatrix.mapRect(this.mBorderRect);
                        var7 = this.mBorderRect;
                        var1 = this.mBorderWidth;
                        var7.inset(var1 / 2.0F, var1 / 2.0F);
                        this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
                     } else {
                        this.mBorderRect.set(this.mBounds);
                        var7 = this.mBorderRect;
                        var1 = this.mBorderWidth;
                        var7.inset(var1 / 2.0F, var1 / 2.0F);
                        this.mShaderMatrix.reset();
                        this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
                     }
                  } else {
                     this.mBorderRect.set(this.mBitmapRect);
                     this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBounds, ScaleToFit.START);
                     this.mShaderMatrix.mapRect(this.mBorderRect);
                     var7 = this.mBorderRect;
                     var1 = this.mBorderWidth;
                     var7.inset(var1 / 2.0F, var1 / 2.0F);
                     this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
                  }
               } else {
                  this.mBorderRect.set(this.mBitmapRect);
                  this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBounds, ScaleToFit.END);
                  this.mShaderMatrix.mapRect(this.mBorderRect);
                  var7 = this.mBorderRect;
                  var1 = this.mBorderWidth;
                  var7.inset(var1 / 2.0F, var1 / 2.0F);
                  this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
               }
            } else {
               this.mShaderMatrix.reset();
               if ((float)this.mBitmapWidth <= this.mBounds.width() && (float)this.mBitmapHeight <= this.mBounds.height()) {
                  var1 = 1.0F;
               } else {
                  var1 = Math.min(this.mBounds.width() / (float)this.mBitmapWidth, this.mBounds.height() / (float)this.mBitmapHeight);
               }

               var2 = (float)((int)((this.mBounds.width() - (float)this.mBitmapWidth * var1) * 0.5F + 0.5F));
               var3 = (float)((int)((this.mBounds.height() - (float)this.mBitmapHeight * var1) * 0.5F + 0.5F));
               this.mShaderMatrix.setScale(var1, var1);
               this.mShaderMatrix.postTranslate(var2, var3);
               this.mBorderRect.set(this.mBitmapRect);
               this.mShaderMatrix.mapRect(this.mBorderRect);
               var7 = this.mBorderRect;
               var1 = this.mBorderWidth;
               var7.inset(var1 / 2.0F, var1 / 2.0F);
               this.mShaderMatrix.setRectToRect(this.mBitmapRect, this.mBorderRect, ScaleToFit.FILL);
            }
         } else {
            this.mBorderRect.set(this.mBounds);
            var7 = this.mBorderRect;
            var1 = this.mBorderWidth;
            var7.inset(var1 / 2.0F, var1 / 2.0F);
            this.mShaderMatrix.reset();
            var3 = (float)this.mBitmapWidth;
            float var5 = this.mBorderRect.height();
            float var4 = this.mBorderRect.width();
            var1 = (float)this.mBitmapHeight;
            var2 = 0.0F;
            if (var3 * var5 > var4 * var1) {
               var3 = this.mBorderRect.height() / (float)this.mBitmapHeight;
               var2 = (this.mBorderRect.width() - (float)this.mBitmapWidth * var3) * 0.5F;
               var1 = 0.0F;
            } else {
               var3 = this.mBorderRect.width() / (float)this.mBitmapWidth;
               var1 = (this.mBorderRect.height() - (float)this.mBitmapHeight * var3) * 0.5F;
            }

            this.mShaderMatrix.setScale(var3, var3);
            Matrix var8 = this.mShaderMatrix;
            var2 = (float)((int)(var2 + 0.5F));
            var3 = this.mBorderWidth;
            var8.postTranslate(var2 + var3 / 2.0F, (float)((int)(var1 + 0.5F)) + var3 / 2.0F);
         }
      } else {
         this.mBorderRect.set(this.mBounds);
         var7 = this.mBorderRect;
         var1 = this.mBorderWidth;
         var7.inset(var1 / 2.0F, var1 / 2.0F);
         this.mShaderMatrix.reset();
         this.mShaderMatrix.setTranslate((float)((int)((this.mBorderRect.width() - (float)this.mBitmapWidth) * 0.5F + 0.5F)), (float)((int)((this.mBorderRect.height() - (float)this.mBitmapHeight) * 0.5F + 0.5F)));
      }

      this.mDrawableRect.set(this.mBorderRect);
      this.mRebuildShader = true;
   }

   public void draw(Canvas var1) {
      if (this.mRebuildShader) {
         BitmapShader var3 = new BitmapShader(this.mBitmap, this.mTileModeX, this.mTileModeY);
         if (this.mTileModeX == TileMode.CLAMP && this.mTileModeY == TileMode.CLAMP) {
            var3.setLocalMatrix(this.mShaderMatrix);
         }

         this.mBitmapPaint.setShader(var3);
         this.mRebuildShader = false;
      }

      if (this.mOval) {
         if (this.mBorderWidth > 0.0F) {
            var1.drawOval(this.mDrawableRect, this.mBitmapPaint);
            var1.drawOval(this.mBorderRect, this.mBorderPaint);
         } else {
            var1.drawOval(this.mDrawableRect, this.mBitmapPaint);
         }
      } else if (any(this.mCornersRounded)) {
         float var2 = this.mCornerRadius;
         if (this.mBorderWidth > 0.0F) {
            var1.drawRoundRect(this.mDrawableRect, var2, var2, this.mBitmapPaint);
            var1.drawRoundRect(this.mBorderRect, var2, var2, this.mBorderPaint);
            this.redrawBitmapForSquareCorners(var1);
            this.redrawBorderForSquareCorners(var1);
         } else {
            var1.drawRoundRect(this.mDrawableRect, var2, var2, this.mBitmapPaint);
            this.redrawBitmapForSquareCorners(var1);
         }
      } else {
         var1.drawRect(this.mDrawableRect, this.mBitmapPaint);
         if (this.mBorderWidth > 0.0F) {
            var1.drawRect(this.mBorderRect, this.mBorderPaint);
         }
      }

   }

   public int getAlpha() {
      return this.mBitmapPaint.getAlpha();
   }

   public int getBorderColor() {
      return this.mBorderColor.getDefaultColor();
   }

   public ColorStateList getBorderColors() {
      return this.mBorderColor;
   }

   public float getBorderWidth() {
      return this.mBorderWidth;
   }

   public ColorFilter getColorFilter() {
      return this.mBitmapPaint.getColorFilter();
   }

   public float getCornerRadius() {
      return this.mCornerRadius;
   }

   public float getCornerRadius(int var1) {
      float var2;
      if (this.mCornersRounded[var1]) {
         var2 = this.mCornerRadius;
      } else {
         var2 = 0.0F;
      }

      return var2;
   }

   public int getIntrinsicHeight() {
      return this.mBitmapHeight;
   }

   public int getIntrinsicWidth() {
      return this.mBitmapWidth;
   }

   public int getOpacity() {
      return -3;
   }

   public ImageView.ScaleType getScaleType() {
      return this.mScaleType;
   }

   public Bitmap getSourceBitmap() {
      return this.mBitmap;
   }

   public Shader.TileMode getTileModeX() {
      return this.mTileModeX;
   }

   public Shader.TileMode getTileModeY() {
      return this.mTileModeY;
   }

   public boolean isOval() {
      return this.mOval;
   }

   public boolean isStateful() {
      return this.mBorderColor.isStateful();
   }

   protected void onBoundsChange(Rect var1) {
      super.onBoundsChange(var1);
      this.mBounds.set(var1);
      this.updateShaderMatrix();
   }

   protected boolean onStateChange(int[] var1) {
      int var2 = this.mBorderColor.getColorForState(var1, 0);
      if (this.mBorderPaint.getColor() != var2) {
         this.mBorderPaint.setColor(var2);
         return true;
      } else {
         return super.onStateChange(var1);
      }
   }

   public void setAlpha(int var1) {
      this.mBitmapPaint.setAlpha(var1);
      this.invalidateSelf();
   }

   public RoundDrawable setBorderColor(int var1) {
      return this.setBorderColor(ColorStateList.valueOf(var1));
   }

   public RoundDrawable setBorderColor(ColorStateList var1) {
      if (var1 == null) {
         var1 = ColorStateList.valueOf(0);
      }

      this.mBorderColor = var1;
      this.mBorderPaint.setColor(var1.getColorForState(this.getState(), -16777216));
      return this;
   }

   public RoundDrawable setBorderWidth(float var1) {
      this.mBorderWidth = var1;
      this.mBorderPaint.setStrokeWidth(var1);
      return this;
   }

   public void setColorFilter(ColorFilter var1) {
      this.mBitmapPaint.setColorFilter(var1);
      this.invalidateSelf();
   }

   public RoundDrawable setCornerRadius(float var1) {
      this.setCornerRadius(var1, var1, var1, var1);
      return this;
   }

   public RoundDrawable setCornerRadius(float var1, float var2, float var3, float var4) {
      HashSet var9 = new HashSet(4);
      var9.add(var1);
      var9.add(var2);
      var9.add(var3);
      var9.add(var4);
      var9.remove(0.0F);
      int var6 = var9.size();
      boolean var8 = true;
      if (var6 > 1) {
         throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
      } else {
         if (!var9.isEmpty()) {
            float var5 = (Float)var9.iterator().next();
            if (Float.isInfinite(var5) || Float.isNaN(var5) || var5 < 0.0F) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Invalid radius value: ");
               var11.append(var5);
               throw new IllegalArgumentException(var11.toString());
            }

            this.mCornerRadius = var5;
         } else {
            this.mCornerRadius = 0.0F;
         }

         boolean[] var10 = this.mCornersRounded;
         boolean var7;
         if (var1 > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         var10[0] = var7;
         if (var2 > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         var10[1] = var7;
         if (var3 > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         var10[2] = var7;
         if (var4 > 0.0F) {
            var7 = var8;
         } else {
            var7 = false;
         }

         var10[3] = var7;
         return this;
      }
   }

   public RoundDrawable setCornerRadius(int var1, float var2) {
      float var5;
      int var4 = (var5 = var2 - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      if (var4 != 0) {
         float var3 = this.mCornerRadius;
         if (var3 != 0.0F && var3 != var2) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
         }
      }

      if (var4 == 0) {
         if (only(var1, this.mCornersRounded)) {
            this.mCornerRadius = 0.0F;
         }

         this.mCornersRounded[var1] = false;
      } else {
         if (this.mCornerRadius == 0.0F) {
            this.mCornerRadius = var2;
         }

         this.mCornersRounded[var1] = true;
      }

      return this;
   }

   public void setDither(boolean var1) {
      this.mBitmapPaint.setDither(var1);
      this.invalidateSelf();
   }

   public void setFilterBitmap(boolean var1) {
      this.mBitmapPaint.setFilterBitmap(var1);
      this.invalidateSelf();
   }

   public RoundDrawable setOval(boolean var1) {
      this.mOval = var1;
      return this;
   }

   public RoundDrawable setScaleType(ImageView.ScaleType var1) {
      ImageView.ScaleType var2 = var1;
      if (var1 == null) {
         var2 = ScaleType.FIT_CENTER;
      }

      if (this.mScaleType != var2) {
         this.mScaleType = var2;
         this.updateShaderMatrix();
      }

      return this;
   }

   public RoundDrawable setTileModeX(Shader.TileMode var1) {
      if (this.mTileModeX != var1) {
         this.mTileModeX = var1;
         this.mRebuildShader = true;
         this.invalidateSelf();
      }

      return this;
   }

   public RoundDrawable setTileModeY(Shader.TileMode var1) {
      if (this.mTileModeY != var1) {
         this.mTileModeY = var1;
         this.mRebuildShader = true;
         this.invalidateSelf();
      }

      return this;
   }

   public Bitmap toBitmap() {
      return drawableToBitmap(this);
   }
}
