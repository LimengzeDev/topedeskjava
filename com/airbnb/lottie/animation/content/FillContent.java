package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public class FillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
   private BaseKeyframeAnimation<Float, Float> blurAnimation;
   float blurMaskFilterRadius;
   private final BaseKeyframeAnimation<Integer, Integer> colorAnimation;
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private DropShadowKeyframeAnimation dropShadowAnimation;
   private final boolean hidden;
   private final BaseLayer layer;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final BaseKeyframeAnimation<Integer, Integer> opacityAnimation;
   private final Paint paint;
   private final Path path;
   private final List<PathContent> paths;

   public FillContent(LottieDrawable var1, BaseLayer var2, ShapeFill var3) {
      Path var4 = new Path();
      this.path = var4;
      this.paint = new LPaint(1);
      this.paths = new ArrayList();
      this.layer = var2;
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      this.lottieDrawable = var1;
      BaseKeyframeAnimation var5;
      if (var2.getBlurEffect() != null) {
         var5 = var2.getBlurEffect().getBlurriness().createAnimation();
         this.blurAnimation = var5;
         var5.addUpdateListener(this);
         var2.addAnimation(this.blurAnimation);
      }

      if (var2.getDropShadowEffect() != null) {
         this.dropShadowAnimation = new DropShadowKeyframeAnimation(this, var2, var2.getDropShadowEffect());
      }

      if (var3.getColor() != null && var3.getOpacity() != null) {
         var4.setFillType(var3.getFillType());
         var5 = var3.getColor().createAnimation();
         this.colorAnimation = var5;
         var5.addUpdateListener(this);
         var2.addAnimation(var5);
         var5 = var3.getOpacity().createAnimation();
         this.opacityAnimation = var5;
         var5.addUpdateListener(this);
         var2.addAnimation(var5);
      } else {
         this.colorAnimation = null;
         this.opacityAnimation = null;
      }
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.COLOR) {
         this.colorAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.OPACITY) {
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
         L.beginSection("FillContent#draw");
         this.paint.setColor(((ColorKeyframeAnimation)this.colorAnimation).getIntValue());
         int var5 = (int)((float)var3 / 255.0F * (float)(Integer)this.opacityAnimation.getValue() / 100.0F * 255.0F);
         Paint var6 = this.paint;
         var3 = 0;
         var6.setAlpha(MiscUtils.clamp(var5, 0, 255));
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
               BlurMaskFilter var8 = this.layer.getBlurMaskFilter(var4);
               this.paint.setMaskFilter(var8);
            }

            this.blurMaskFilterRadius = var4;
         }

         DropShadowKeyframeAnimation var9 = this.dropShadowAnimation;
         if (var9 != null) {
            var9.applyTo(this.paint);
         }

         this.path.reset();

         while(var3 < this.paths.size()) {
            this.path.addPath(((PathContent)this.paths.get(var3)).getPath(), var2);
            ++var3;
         }

         var1.drawPath(this.path, this.paint);
         L.endSection("FillContent#draw");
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
