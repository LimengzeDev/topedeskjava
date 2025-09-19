package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseStrokeContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, DrawingContent {
   private BaseKeyframeAnimation<Float, Float> blurAnimation;
   float blurMaskFilterRadius;
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private final List<BaseKeyframeAnimation<?, Float>> dashPatternAnimations;
   private final BaseKeyframeAnimation<?, Float> dashPatternOffsetAnimation;
   private final float[] dashPatternValues;
   private DropShadowKeyframeAnimation dropShadowAnimation;
   protected final BaseLayer layer;
   private final LottieDrawable lottieDrawable;
   private final BaseKeyframeAnimation<?, Integer> opacityAnimation;
   final Paint paint;
   private final Path path = new Path();
   private final List<PathGroup> pathGroups = new ArrayList();
   private final PathMeasure pm = new PathMeasure();
   private final RectF rect = new RectF();
   private final Path trimPathPath = new Path();
   private final BaseKeyframeAnimation<?, Float> widthAnimation;

   BaseStrokeContent(LottieDrawable var1, BaseLayer var2, Paint.Cap var3, Paint.Join var4, float var5, AnimatableIntegerValue var6, AnimatableFloatValue var7, List<AnimatableFloatValue> var8, AnimatableFloatValue var9) {
      LPaint var12 = new LPaint(1);
      this.paint = var12;
      this.blurMaskFilterRadius = 0.0F;
      this.lottieDrawable = var1;
      this.layer = var2;
      var12.setStyle(Style.STROKE);
      var12.setStrokeCap(var3);
      var12.setStrokeJoin(var4);
      var12.setStrokeMiter(var5);
      this.opacityAnimation = var6.createAnimation();
      this.widthAnimation = var7.createAnimation();
      if (var9 == null) {
         this.dashPatternOffsetAnimation = null;
      } else {
         this.dashPatternOffsetAnimation = var9.createAnimation();
      }

      this.dashPatternAnimations = new ArrayList(var8.size());
      this.dashPatternValues = new float[var8.size()];
      byte var11 = 0;

      int var10;
      for(var10 = 0; var10 < var8.size(); ++var10) {
         this.dashPatternAnimations.add(((AnimatableFloatValue)var8.get(var10)).createAnimation());
      }

      var2.addAnimation(this.opacityAnimation);
      var2.addAnimation(this.widthAnimation);

      for(var10 = 0; var10 < this.dashPatternAnimations.size(); ++var10) {
         var2.addAnimation((BaseKeyframeAnimation)this.dashPatternAnimations.get(var10));
      }

      BaseKeyframeAnimation var13 = this.dashPatternOffsetAnimation;
      if (var13 != null) {
         var2.addAnimation(var13);
      }

      this.opacityAnimation.addUpdateListener(this);
      this.widthAnimation.addUpdateListener(this);

      for(var10 = var11; var10 < var8.size(); ++var10) {
         ((BaseKeyframeAnimation)this.dashPatternAnimations.get(var10)).addUpdateListener(this);
      }

      var13 = this.dashPatternOffsetAnimation;
      if (var13 != null) {
         var13.addUpdateListener(this);
      }

      if (var2.getBlurEffect() != null) {
         var13 = var2.getBlurEffect().getBlurriness().createAnimation();
         this.blurAnimation = var13;
         var13.addUpdateListener(this);
         var2.addAnimation(this.blurAnimation);
      }

      if (var2.getDropShadowEffect() != null) {
         this.dropShadowAnimation = new DropShadowKeyframeAnimation(this, var2, var2.getDropShadowEffect());
      }

   }

   private void applyDashPatternIfNeeded(Matrix var1) {
      L.beginSection("StrokeContent#applyDashPattern");
      if (this.dashPatternAnimations.isEmpty()) {
         L.endSection("StrokeContent#applyDashPattern");
      } else {
         float var2 = Utils.getScale(var1);

         for(int var3 = 0; var3 < this.dashPatternAnimations.size(); ++var3) {
            this.dashPatternValues[var3] = (Float)((BaseKeyframeAnimation)this.dashPatternAnimations.get(var3)).getValue();
            float[] var4;
            if (var3 % 2 == 0) {
               var4 = this.dashPatternValues;
               if (var4[var3] < 1.0F) {
                  var4[var3] = 1.0F;
               }
            } else {
               var4 = this.dashPatternValues;
               if (var4[var3] < 0.1F) {
                  var4[var3] = 0.1F;
               }
            }

            var4 = this.dashPatternValues;
            var4[var3] *= var2;
         }

         BaseKeyframeAnimation var5 = this.dashPatternOffsetAnimation;
         if (var5 == null) {
            var2 = 0.0F;
         } else {
            var2 *= (Float)var5.getValue();
         }

         this.paint.setPathEffect(new DashPathEffect(this.dashPatternValues, var2));
         L.endSection("StrokeContent#applyDashPattern");
      }
   }

   private void applyTrimPath(Canvas var1, PathGroup var2, Matrix var3) {
      L.beginSection("StrokeContent#applyTrimPath");
      if (var2.trimPath == null) {
         L.endSection("StrokeContent#applyTrimPath");
      } else {
         this.path.reset();

         int var12;
         for(var12 = var2.paths.size() - 1; var12 >= 0; --var12) {
            this.path.addPath(((PathContent)var2.paths.get(var12)).getPath(), var3);
         }

         this.pm.setPath(this.path, false);

         float var4;
         for(var4 = this.pm.getLength(); this.pm.nextContour(); var4 += this.pm.getLength()) {
         }

         float var5 = (Float)var2.trimPath.getOffset().getValue() * var4 / 360.0F;
         float var8 = (Float)var2.trimPath.getStart().getValue() / 100.0F * var4 + var5;
         float var9 = (Float)var2.trimPath.getEnd().getValue() / 100.0F * var4 + var5;
         var12 = var2.paths.size() - 1;

         for(var5 = 0.0F; var12 >= 0; --var12) {
            float var10;
            label75: {
               this.trimPathPath.set(((PathContent)var2.paths.get(var12)).getPath());
               this.trimPathPath.transform(var3);
               this.pm.setPath(this.trimPathPath, false);
               var10 = this.pm.getLength();
               float var7 = 1.0F;
               float var6;
               float var11;
               if (var9 > var4) {
                  var11 = var9 - var4;
                  if (var11 < var5 + var10 && var5 < var11) {
                     if (var8 > var4) {
                        var6 = (var8 - var4) / var10;
                     } else {
                        var6 = 0.0F;
                     }

                     var7 = Math.min(var11 / var10, 1.0F);
                     Utils.applyTrimPathIfNeeded(this.trimPathPath, var6, var7, 0.0F);
                     var1.drawPath(this.trimPathPath, this.paint);
                     break label75;
                  }
               }

               var11 = var5 + var10;
               if (!(var11 < var8) && !(var5 > var9)) {
                  if (var11 <= var9 && var8 < var5) {
                     var1.drawPath(this.trimPathPath, this.paint);
                  } else {
                     if (var8 < var5) {
                        var6 = 0.0F;
                     } else {
                        var6 = (var8 - var5) / var10;
                     }

                     if (!(var9 > var11)) {
                        var7 = (var9 - var5) / var10;
                     }

                     Utils.applyTrimPathIfNeeded(this.trimPathPath, var6, var7, 0.0F);
                     var1.drawPath(this.trimPathPath, this.paint);
                  }
               }
            }

            var5 += var10;
         }

         L.endSection("StrokeContent#applyTrimPath");
      }
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.OPACITY) {
         this.opacityAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.STROKE_WIDTH) {
         this.widthAnimation.setValueCallback(var2);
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
      L.beginSection("StrokeContent#draw");
      if (Utils.hasZeroScaleAxis(var2)) {
         L.endSection("StrokeContent#draw");
      } else {
         var3 = (int)((float)var3 / 255.0F * (float)((IntegerKeyframeAnimation)this.opacityAnimation).getIntValue() / 100.0F * 255.0F);
         Paint var6 = this.paint;
         int var5 = 0;
         var6.setAlpha(MiscUtils.clamp(var3, 0, 255));
         this.paint.setStrokeWidth(((FloatKeyframeAnimation)this.widthAnimation).getFloatValue() * Utils.getScale(var2));
         if (this.paint.getStrokeWidth() <= 0.0F) {
            L.endSection("StrokeContent#draw");
         } else {
            this.applyDashPatternIfNeeded(var2);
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
            var3 = var5;
            if (var9 != null) {
               var9.applyTo(this.paint);
               var3 = var5;
            }

            for(; var3 < this.pathGroups.size(); ++var3) {
               PathGroup var10 = (PathGroup)this.pathGroups.get(var3);
               if (var10.trimPath != null) {
                  this.applyTrimPath(var1, var10, var2);
               } else {
                  L.beginSection("StrokeContent#buildPath");
                  this.path.reset();

                  for(var5 = var10.paths.size() - 1; var5 >= 0; --var5) {
                     this.path.addPath(((PathContent)var10.paths.get(var5)).getPath(), var2);
                  }

                  L.endSection("StrokeContent#buildPath");
                  L.beginSection("StrokeContent#drawPath");
                  var1.drawPath(this.path, this.paint);
                  L.endSection("StrokeContent#drawPath");
               }
            }

            L.endSection("StrokeContent#draw");
         }
      }
   }

   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      L.beginSection("StrokeContent#getBounds");
      this.path.reset();

      for(int var6 = 0; var6 < this.pathGroups.size(); ++var6) {
         PathGroup var8 = (PathGroup)this.pathGroups.get(var6);

         for(int var7 = 0; var7 < var8.paths.size(); ++var7) {
            this.path.addPath(((PathContent)var8.paths.get(var7)).getPath(), var2);
         }
      }

      this.path.computeBounds(this.rect, false);
      float var5 = ((FloatKeyframeAnimation)this.widthAnimation).getFloatValue();
      RectF var9 = this.rect;
      float var4 = var9.left;
      var5 /= 2.0F;
      var9.set(var4 - var5, this.rect.top - var5, this.rect.right + var5, this.rect.bottom + var5);
      var1.set(this.rect);
      var1.set(var1.left - 1.0F, var1.top - 1.0F, var1.right + 1.0F, var1.bottom + 1.0F);
      L.endSection("StrokeContent#getBounds");
   }

   public void onValueChanged() {
      this.lottieDrawable.invalidateSelf();
   }

   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      MiscUtils.resolveKeyPath(var1, var2, var3, var4, this);
   }

   public void setContents(List<Content> var1, List<Content> var2) {
      int var3 = var1.size() - 1;

      TrimPathContent var4;
      TrimPathContent var5;
      Content var6;
      for(var5 = null; var3 >= 0; var5 = var4) {
         var6 = (Content)var1.get(var3);
         var4 = var5;
         if (var6 instanceof TrimPathContent) {
            TrimPathContent var10 = (TrimPathContent)var6;
            var4 = var5;
            if (var10.getType() == ShapeTrimPath.Type.INDIVIDUALLY) {
               var4 = var10;
            }
         }

         --var3;
      }

      if (var5 != null) {
         var5.addListener(this);
      }

      var3 = var2.size() - 1;

      PathGroup var8;
      PathGroup var9;
      for(var8 = null; var3 >= 0; var8 = var9) {
         label43: {
            var6 = (Content)var2.get(var3);
            if (var6 instanceof TrimPathContent) {
               TrimPathContent var7 = (TrimPathContent)var6;
               if (var7.getType() == ShapeTrimPath.Type.INDIVIDUALLY) {
                  if (var8 != null) {
                     this.pathGroups.add(var8);
                  }

                  var9 = new PathGroup(var7);
                  var7.addListener(this);
                  break label43;
               }
            }

            var9 = var8;
            if (var6 instanceof PathContent) {
               var9 = var8;
               if (var8 == null) {
                  var9 = new PathGroup(var5);
               }

               var9.paths.add((PathContent)var6);
            }
         }

         --var3;
      }

      if (var8 != null) {
         this.pathGroups.add(var8);
      }

   }

   private static final class PathGroup {
      private final List<PathContent> paths;
      private final TrimPathContent trimPath;

      private PathGroup(TrimPathContent var1) {
         this.paths = new ArrayList();
         this.trimPath = var1;
      }

      // $FF: synthetic method
      PathGroup(TrimPathContent var1, Object var2) {
         this(var1);
      }
   }
}
