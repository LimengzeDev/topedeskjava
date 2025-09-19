package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Shader.TileMode;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

public class GradientStrokeContent extends BaseStrokeContent {
   private static final int CACHE_STEPS_MS = 32;
   private final RectF boundsRect = new RectF();
   private final int cacheSteps;
   private final BaseKeyframeAnimation<GradientColor, GradientColor> colorAnimation;
   private ValueCallbackKeyframeAnimation colorCallbackAnimation;
   private final BaseKeyframeAnimation<PointF, PointF> endPointAnimation;
   private final boolean hidden;
   private final LongSparseArray<LinearGradient> linearGradientCache = new LongSparseArray();
   private final String name;
   private final LongSparseArray<RadialGradient> radialGradientCache = new LongSparseArray();
   private final BaseKeyframeAnimation<PointF, PointF> startPointAnimation;
   private final GradientType type;

   public GradientStrokeContent(LottieDrawable var1, BaseLayer var2, GradientStroke var3) {
      super(var1, var2, var3.getCapType().toPaintCap(), var3.getJoinType().toPaintJoin(), var3.getMiterLimit(), var3.getOpacity(), var3.getWidth(), var3.getLineDashPattern(), var3.getDashOffset());
      this.name = var3.getName();
      this.type = var3.getGradientType();
      this.hidden = var3.isHidden();
      this.cacheSteps = (int)(var1.getComposition().getDuration() / 32.0F);
      BaseKeyframeAnimation var4 = var3.getGradientColor().createAnimation();
      this.colorAnimation = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
      var4 = var3.getStartPoint().createAnimation();
      this.startPointAnimation = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
      var4 = var3.getEndPoint().createAnimation();
      this.endPointAnimation = var4;
      var4.addUpdateListener(this);
      var2.addAnimation(var4);
   }

   private int[] applyDynamicColorsIfNeeded(int[] var1) {
      ValueCallbackKeyframeAnimation var7 = this.colorCallbackAnimation;
      int[] var6 = var1;
      if (var7 != null) {
         Integer[] var8 = (Integer[])var7.getValue();
         int var4 = var1.length;
         int var5 = var8.length;
         byte var3 = 0;
         int var2 = 0;
         if (var4 == var5) {
            while(true) {
               var6 = var1;
               if (var2 >= var1.length) {
                  break;
               }

               var1[var2] = var8[var2];
               ++var2;
            }
         } else {
            var1 = new int[var8.length];
            var2 = var3;

            while(true) {
               var6 = var1;
               if (var2 >= var8.length) {
                  break;
               }

               var1[var2] = var8[var2];
               ++var2;
            }
         }
      }

      return var6;
   }

   private int getGradientHash() {
      int var1 = Math.round(this.startPointAnimation.getProgress() * (float)this.cacheSteps);
      int var4 = Math.round(this.endPointAnimation.getProgress() * (float)this.cacheSteps);
      int var3 = Math.round(this.colorAnimation.getProgress() * (float)this.cacheSteps);
      int var2;
      if (var1 != 0) {
         var2 = 527 * var1;
      } else {
         var2 = 17;
      }

      var1 = var2;
      if (var4 != 0) {
         var1 = var2 * 31 * var4;
      }

      var2 = var1;
      if (var3 != 0) {
         var2 = var1 * 31 * var3;
      }

      return var2;
   }

   private LinearGradient getLinearGradient() {
      int var1 = this.getGradientHash();
      LongSparseArray var4 = this.linearGradientCache;
      long var2 = (long)var1;
      LinearGradient var9 = (LinearGradient)var4.get(var2);
      if (var9 != null) {
         return var9;
      } else {
         PointF var10 = (PointF)this.startPointAnimation.getValue();
         PointF var5 = (PointF)this.endPointAnimation.getValue();
         GradientColor var7 = (GradientColor)this.colorAnimation.getValue();
         int[] var6 = this.applyDynamicColorsIfNeeded(var7.getColors());
         float[] var8 = var7.getPositions();
         var9 = new LinearGradient(var10.x, var10.y, var5.x, var5.y, var6, var8, TileMode.CLAMP);
         this.linearGradientCache.put(var2, var9);
         return var9;
      }
   }

   private RadialGradient getRadialGradient() {
      int var5 = this.getGradientHash();
      LongSparseArray var8 = this.radialGradientCache;
      long var6 = (long)var5;
      RadialGradient var13 = (RadialGradient)var8.get(var6);
      if (var13 != null) {
         return var13;
      } else {
         PointF var10 = (PointF)this.startPointAnimation.getValue();
         PointF var9 = (PointF)this.endPointAnimation.getValue();
         GradientColor var11 = (GradientColor)this.colorAnimation.getValue();
         int[] var14 = this.applyDynamicColorsIfNeeded(var11.getColors());
         float[] var12 = var11.getPositions();
         float var3 = var10.x;
         float var1 = var10.y;
         float var2 = var9.x;
         float var4 = var9.y;
         var13 = new RadialGradient(var3, var1, (float)Math.hypot((double)(var2 - var3), (double)(var4 - var1)), var14, var12, TileMode.CLAMP);
         this.radialGradientCache.put(var6, var13);
         return var13;
      }
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      super.addValueCallback(var1, var2);
      if (var1 == LottieProperty.GRADIENT_COLOR) {
         if (this.colorCallbackAnimation != null) {
            this.layer.removeAnimation(this.colorCallbackAnimation);
         }

         if (var2 == null) {
            this.colorCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var3 = new ValueCallbackKeyframeAnimation(var2);
            this.colorCallbackAnimation = var3;
            var3.addUpdateListener(this);
            this.layer.addAnimation(this.colorCallbackAnimation);
         }
      }

   }

   public void draw(Canvas var1, Matrix var2, int var3) {
      if (!this.hidden) {
         this.getBounds(this.boundsRect, var2, false);
         Object var4;
         if (this.type == GradientType.LINEAR) {
            var4 = this.getLinearGradient();
         } else {
            var4 = this.getRadialGradient();
         }

         ((Shader)var4).setLocalMatrix(var2);
         this.paint.setShader((Shader)var4);
         super.draw(var1, var2, var3);
      }
   }

   public String getName() {
      return this.name;
   }
}
