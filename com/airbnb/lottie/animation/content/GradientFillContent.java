package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.BlurMaskFilter.Blur;
import android.graphics.Shader.TileMode;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public class GradientFillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
   private static final int CACHE_STEPS_MS = 32;
   private BaseKeyframeAnimation<Float, Float> blurAnimation;
   float blurMaskFilterRadius;
   private final RectF boundsRect;
   private final int cacheSteps;
   private final BaseKeyframeAnimation<GradientColor, GradientColor> colorAnimation;
   private ValueCallbackKeyframeAnimation colorCallbackAnimation;
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private DropShadowKeyframeAnimation dropShadowAnimation;
   private final BaseKeyframeAnimation<PointF, PointF> endPointAnimation;
   private final boolean hidden;
   private final BaseLayer layer;
   private final LongSparseArray<LinearGradient> linearGradientCache = new LongSparseArray();
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final BaseKeyframeAnimation<Integer, Integer> opacityAnimation;
   private final Paint paint;
   private final Path path;
   private final List<PathContent> paths;
   private final LongSparseArray<RadialGradient> radialGradientCache = new LongSparseArray();
   private final BaseKeyframeAnimation<PointF, PointF> startPointAnimation;
   private final GradientType type;

   public GradientFillContent(LottieDrawable var1, BaseLayer var2, GradientFill var3) {
      Path var4 = new Path();
      this.path = var4;
      this.paint = new LPaint(1);
      this.boundsRect = new RectF();
      this.paths = new ArrayList();
      this.blurMaskFilterRadius = 0.0F;
      this.layer = var2;
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      this.lottieDrawable = var1;
      this.type = var3.getGradientType();
      var4.setFillType(var3.getFillType());
      this.cacheSteps = (int)(var1.getComposition().getDuration() / 32.0F);
      BaseKeyframeAnimation var5 = var3.getGradientColor().createAnimation();
      this.colorAnimation = var5;
      var5.addUpdateListener(this);
      var2.addAnimation(var5);
      var5 = var3.getOpacity().createAnimation();
      this.opacityAnimation = var5;
      var5.addUpdateListener(this);
      var2.addAnimation(var5);
      var5 = var3.getStartPoint().createAnimation();
      this.startPointAnimation = var5;
      var5.addUpdateListener(this);
      var2.addAnimation(var5);
      var5 = var3.getEndPoint().createAnimation();
      this.endPointAnimation = var5;
      var5.addUpdateListener(this);
      var2.addAnimation(var5);
      if (var2.getBlurEffect() != null) {
         var5 = var2.getBlurEffect().getBlurriness().createAnimation();
         this.blurAnimation = var5;
         var5.addUpdateListener(this);
         var2.addAnimation(this.blurAnimation);
      }

      if (var2.getDropShadowEffect() != null) {
         this.dropShadowAnimation = new DropShadowKeyframeAnimation(this, var2, var2.getDropShadowEffect());
      }

   }

   private int[] applyDynamicColorsIfNeeded(int[] var1) {
      ValueCallbackKeyframeAnimation var7 = this.colorCallbackAnimation;
      int[] var6 = var1;
      if (var7 != null) {
         Integer[] var8 = (Integer[])var7.getValue();
         int var4 = var1.length;
         int var5 = var8.length;
         int var2 = 0;
         byte var3 = 0;
         if (var4 == var5) {
            var2 = var3;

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
         PointF var5 = (PointF)this.startPointAnimation.getValue();
         PointF var6 = (PointF)this.endPointAnimation.getValue();
         GradientColor var7 = (GradientColor)this.colorAnimation.getValue();
         int[] var10 = this.applyDynamicColorsIfNeeded(var7.getColors());
         float[] var8 = var7.getPositions();
         var9 = new LinearGradient(var5.x, var5.y, var6.x, var6.y, var10, var8, TileMode.CLAMP);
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
         PointF var14 = (PointF)this.startPointAnimation.getValue();
         PointF var10 = (PointF)this.endPointAnimation.getValue();
         GradientColor var11 = (GradientColor)this.colorAnimation.getValue();
         int[] var9 = this.applyDynamicColorsIfNeeded(var11.getColors());
         float[] var12 = var11.getPositions();
         float var3 = var14.x;
         float var2 = var14.y;
         float var1 = var10.x;
         float var4 = var10.y;
         var1 = (float)Math.hypot((double)(var1 - var3), (double)(var4 - var2));
         if (var1 <= 0.0F) {
            var1 = 0.001F;
         }

         var13 = new RadialGradient(var3, var2, var1, var9, var12, TileMode.CLAMP);
         this.radialGradientCache.put(var6, var13);
         return var13;
      }
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.OPACITY) {
         this.opacityAnimation.setValueCallback(var2);
      } else {
         BaseKeyframeAnimation var4;
         ValueCallbackKeyframeAnimation var5;
         if (var1 == LottieProperty.COLOR_FILTER) {
            var4 = this.colorFilterAnimation;
            if (var4 != null) {
               this.layer.removeAnimation(var4);
            }

            if (var2 == null) {
               this.colorFilterAnimation = null;
            } else {
               var5 = new ValueCallbackKeyframeAnimation(var2);
               this.colorFilterAnimation = var5;
               var5.addUpdateListener(this);
               this.layer.addAnimation(this.colorFilterAnimation);
            }
         } else if (var1 == LottieProperty.GRADIENT_COLOR) {
            var5 = this.colorCallbackAnimation;
            if (var5 != null) {
               this.layer.removeAnimation(var5);
            }

            if (var2 == null) {
               this.colorCallbackAnimation = null;
            } else {
               this.linearGradientCache.clear();
               this.radialGradientCache.clear();
               var5 = new ValueCallbackKeyframeAnimation(var2);
               this.colorCallbackAnimation = var5;
               var5.addUpdateListener(this);
               this.layer.addAnimation(this.colorCallbackAnimation);
            }
         } else if (var1 == LottieProperty.BLUR_RADIUS) {
            var4 = this.blurAnimation;
            if (var4 != null) {
               var4.setValueCallback(var2);
            } else {
               var5 = new ValueCallbackKeyframeAnimation(var2);
               this.blurAnimation = var5;
               var5.addUpdateListener(this);
               this.layer.addAnimation(this.blurAnimation);
            }
         } else {
            DropShadowKeyframeAnimation var3;
            if (var1 == LottieProperty.DROP_SHADOW_COLOR) {
               var3 = this.dropShadowAnimation;
               if (var3 != null) {
                  var3.setColorCallback(var2);
                  return;
               }
            }

            if (var1 == LottieProperty.DROP_SHADOW_OPACITY) {
               var3 = this.dropShadowAnimation;
               if (var3 != null) {
                  var3.setOpacityCallback(var2);
                  return;
               }
            }

            if (var1 == LottieProperty.DROP_SHADOW_DIRECTION) {
               var3 = this.dropShadowAnimation;
               if (var3 != null) {
                  var3.setDirectionCallback(var2);
                  return;
               }
            }

            if (var1 == LottieProperty.DROP_SHADOW_DISTANCE) {
               var3 = this.dropShadowAnimation;
               if (var3 != null) {
                  var3.setDistanceCallback(var2);
                  return;
               }
            }

            if (var1 == LottieProperty.DROP_SHADOW_RADIUS) {
               DropShadowKeyframeAnimation var6 = this.dropShadowAnimation;
               if (var6 != null) {
                  var6.setRadiusCallback(var2);
               }
            }
         }
      }

   }

   public void draw(Canvas var1, Matrix var2, int var3) {
      if (!this.hidden) {
         L.beginSection("GradientFillContent#draw");
         this.path.reset();

         for(int var5 = 0; var5 < this.paths.size(); ++var5) {
            this.path.addPath(((PathContent)this.paths.get(var5)).getPath(), var2);
         }

         this.path.computeBounds(this.boundsRect, false);
         Object var6;
         if (this.type == GradientType.LINEAR) {
            var6 = this.getLinearGradient();
         } else {
            var6 = this.getRadialGradient();
         }

         ((Shader)var6).setLocalMatrix(var2);
         this.paint.setShader((Shader)var6);
         BaseKeyframeAnimation var7 = this.colorFilterAnimation;
         if (var7 != null) {
            this.paint.setColorFilter((ColorFilter)var7.getValue());
         }

         var7 = this.blurAnimation;
         if (var7 != null) {
            float var4 = (Float)var7.getValue();
            if (var4 == 0.0F) {
               this.paint.setMaskFilter((MaskFilter)null);
            } else if (var4 != this.blurMaskFilterRadius) {
               BlurMaskFilter var8 = new BlurMaskFilter(var4, Blur.NORMAL);
               this.paint.setMaskFilter(var8);
            }

            this.blurMaskFilterRadius = var4;
         }

         DropShadowKeyframeAnimation var9 = this.dropShadowAnimation;
         if (var9 != null) {
            var9.applyTo(this.paint);
         }

         var3 = (int)((float)var3 / 255.0F * (float)(Integer)this.opacityAnimation.getValue() / 100.0F * 255.0F);
         this.paint.setAlpha(MiscUtils.clamp(var3, 0, 255));
         var1.drawPath(this.path, this.paint);
         L.endSection("GradientFillContent#draw");
      }
   }

   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      this.path.reset();

      for(int var4 = 0; var4 < this.paths.size(); ++var4) {
         this.path.addPath(((PathContent)this.paths.get(var4)).getPath(), var2);
      }

      this.path.computeBounds(var1, false);
      var1.set(var1.left - 1.0F, var1.top - 1.0F, var1.right + 1.0F, var1.bottom + 1.0F);
   }

   public String getName() {
      return this.name;
   }

   public void onValueChanged() {
      this.lottieDrawable.invalidateSelf();
   }

   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      MiscUtils.resolveKeyPath(var1, var2, var3, var4, this);
   }

   public void setContents(List<Content> var1, List<Content> var2) {
      for(int var3 = 0; var3 < var2.size(); ++var3) {
         Content var4 = (Content)var2.get(var3);
         if (var4 instanceof PathContent) {
            this.paths.add((PathContent)var4);
         }
      }

   }
}
