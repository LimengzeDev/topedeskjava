package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
   private static final float POLYGON_MAGIC_NUMBER = 0.25F;
   private static final float POLYSTAR_MAGIC_NUMBER = 0.47829F;
   private final boolean hidden;
   private final BaseKeyframeAnimation<?, Float> innerRadiusAnimation;
   private final BaseKeyframeAnimation<?, Float> innerRoundednessAnimation;
   private boolean isPathValid;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final BaseKeyframeAnimation<?, Float> outerRadiusAnimation;
   private final BaseKeyframeAnimation<?, Float> outerRoundednessAnimation;
   private final Path path = new Path();
   private final BaseKeyframeAnimation<?, Float> pointsAnimation;
   private final BaseKeyframeAnimation<?, PointF> positionAnimation;
   private final BaseKeyframeAnimation<?, Float> rotationAnimation;
   private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();
   private final PolystarShape.Type type;

   public PolystarContent(LottieDrawable var1, BaseLayer var2, PolystarShape var3) {
      this.lottieDrawable = var1;
      this.name = var3.getName();
      PolystarShape.Type var5 = var3.getType();
      this.type = var5;
      this.hidden = var3.isHidden();
      BaseKeyframeAnimation var6 = var3.getPoints().createAnimation();
      this.pointsAnimation = var6;
      BaseKeyframeAnimation var7 = var3.getPosition().createAnimation();
      this.positionAnimation = var7;
      BaseKeyframeAnimation var4 = var3.getRotation().createAnimation();
      this.rotationAnimation = var4;
      BaseKeyframeAnimation var9 = var3.getOuterRadius().createAnimation();
      this.outerRadiusAnimation = var9;
      BaseKeyframeAnimation var8 = var3.getOuterRoundedness().createAnimation();
      this.outerRoundednessAnimation = var8;
      if (var5 == PolystarShape.Type.STAR) {
         this.innerRadiusAnimation = var3.getInnerRadius().createAnimation();
         this.innerRoundednessAnimation = var3.getInnerRoundedness().createAnimation();
      } else {
         this.innerRadiusAnimation = null;
         this.innerRoundednessAnimation = null;
      }

      var2.addAnimation(var6);
      var2.addAnimation(var7);
      var2.addAnimation(var4);
      var2.addAnimation(var9);
      var2.addAnimation(var8);
      if (var5 == PolystarShape.Type.STAR) {
         var2.addAnimation(this.innerRadiusAnimation);
         var2.addAnimation(this.innerRoundednessAnimation);
      }

      var6.addUpdateListener(this);
      var7.addUpdateListener(this);
      var4.addUpdateListener(this);
      var9.addUpdateListener(this);
      var8.addUpdateListener(this);
      if (var5 == PolystarShape.Type.STAR) {
         this.innerRadiusAnimation.addUpdateListener(this);
         this.innerRoundednessAnimation.addUpdateListener(this);
      }

   }

   private void createPolygonPath() {
      int var22 = (int)Math.floor((double)(Float)this.pointsAnimation.getValue());
      BaseKeyframeAnimation var23 = this.rotationAnimation;
      double var1;
      if (var23 == null) {
         var1 = 0.0;
      } else {
         var1 = (double)(Float)var23.getValue();
      }

      double var7 = Math.toRadians(var1 - 90.0);
      double var5 = (double)var22;
      float var13 = (float)(6.283185307179586 / var5);
      float var16 = (Float)this.outerRoundednessAnimation.getValue() / 100.0F;
      float var15 = (Float)this.outerRadiusAnimation.getValue();
      double var3 = (double)var15;
      float var12 = (float)(Math.cos(var7) * var3);
      float var11 = (float)(Math.sin(var7) * var3);
      this.path.moveTo(var12, var11);
      var1 = (double)var13;
      var7 += var1;
      var5 = Math.ceil(var5);

      for(var22 = 0; (double)var22 < var5; var12 = var13) {
         var13 = (float)(Math.cos(var7) * var3);
         float var14 = (float)(var3 * Math.sin(var7));
         if (var16 != 0.0F) {
            double var9 = (double)((float)(Math.atan2((double)var11, (double)var12) - 1.5707963267948966));
            float var18 = (float)Math.cos(var9);
            float var19 = (float)Math.sin(var9);
            var9 = (double)((float)(Math.atan2((double)var14, (double)var13) - 1.5707963267948966));
            float var20 = (float)Math.cos(var9);
            float var17 = (float)Math.sin(var9);
            float var21 = var15 * var16 * 0.25F;
            this.path.cubicTo(var12 - var18 * var21, var11 - var19 * var21, var13 + var20 * var21, var14 + var21 * var17, var13, var14);
         } else {
            this.path.lineTo(var13, var14);
         }

         var7 += var1;
         ++var22;
         var11 = var14;
      }

      PointF var24 = (PointF)this.positionAnimation.getValue();
      this.path.offset(var24.x, var24.y);
      this.path.close();
   }

   private void createStarPath() {
      float var9 = (Float)this.pointsAnimation.getValue();
      BaseKeyframeAnimation var34 = this.rotationAnimation;
      double var1;
      if (var34 == null) {
         var1 = 0.0;
      } else {
         var1 = (double)(Float)var34.getValue();
      }

      double var3 = Math.toRadians(var1 - 90.0);
      double var5 = (double)var9;
      float var18 = (float)(6.283185307179586 / var5);
      float var14 = var18 / 2.0F;
      float var29 = var9 - (float)((int)var9);
      float var36;
      int var32 = (var36 = var29 - 0.0F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
      var1 = var3;
      if (var32 != 0) {
         var1 = var3 + (double)((1.0F - var29) * var14);
      }

      float var11 = (Float)this.outerRadiusAnimation.getValue();
      float var12 = (Float)this.innerRadiusAnimation.getValue();
      var34 = this.innerRoundednessAnimation;
      float var10;
      if (var34 != null) {
         var10 = (Float)var34.getValue() / 100.0F;
      } else {
         var10 = 0.0F;
      }

      var34 = this.outerRoundednessAnimation;
      if (var34 != null) {
         var9 = (Float)var34.getValue() / 100.0F;
      } else {
         var9 = 0.0F;
      }

      float var13;
      float var15;
      float var16;
      if (var32 != 0) {
         var13 = (var11 - var12) * var29 + var12;
         var3 = (double)var13;
         var15 = (float)(var3 * Math.cos(var1));
         var16 = (float)(var3 * Math.sin(var1));
         this.path.moveTo(var15, var16);
         var1 += (double)(var18 * var29 / 2.0F);
      } else {
         var3 = (double)var11;
         var15 = (float)(Math.cos(var1) * var3);
         var16 = (float)(var3 * Math.sin(var1));
         this.path.moveTo(var15, var16);
         var1 += (double)var14;
         var13 = 0.0F;
      }

      var3 = Math.ceil(var5) * 2.0;
      int var31 = 0;
      boolean var30 = false;
      float var17 = var15;

      while(true) {
         var5 = (double)var31;
         if (!(var5 < var3)) {
            PointF var35 = (PointF)this.positionAnimation.getValue();
            this.path.offset(var35.x, var35.y);
            this.path.close();
            return;
         }

         if (var30) {
            var15 = var11;
         } else {
            var15 = var12;
         }

         float var37;
         int var33 = (var37 = var13 - 0.0F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
         float var19;
         if (var33 != 0 && var5 == var3 - 2.0) {
            var19 = var18 * var29 / 2.0F;
         } else {
            var19 = var14;
         }

         if (var33 != 0 && var5 == var3 - 1.0) {
            var15 = var13;
         }

         double var7 = (double)var15;
         float var24 = (float)(var7 * Math.cos(var1));
         float var23 = (float)(var7 * Math.sin(var1));
         if (var10 == 0.0F && var9 == 0.0F) {
            this.path.lineTo(var24, var23);
         } else {
            var7 = (double)var16;
            var7 = (double)((float)(Math.atan2(var7, (double)var17) - 1.5707963267948966));
            float var25 = (float)Math.cos(var7);
            float var26 = (float)Math.sin(var7);
            var7 = (double)((float)(Math.atan2((double)var23, (double)var24) - 1.5707963267948966));
            float var27 = (float)Math.cos(var7);
            float var28 = (float)Math.sin(var7);
            float var20;
            if (var30) {
               var20 = var10;
            } else {
               var20 = var9;
            }

            if (var30) {
               var15 = var9;
            } else {
               var15 = var10;
            }

            float var22;
            if (var30) {
               var22 = var12;
            } else {
               var22 = var11;
            }

            float var21;
            if (var30) {
               var21 = var11;
            } else {
               var21 = var12;
            }

            var20 = var22 * var20 * 0.47829F;
            var25 *= var20;
            var26 = var20 * var26;
            var15 = var21 * var15 * 0.47829F;
            var27 *= var15;
            var28 = var15 * var28;
            var21 = var27;
            var20 = var26;
            var22 = var28;
            var15 = var25;
            if (var32 != 0) {
               if (var31 == 0) {
                  var15 = var25 * var29;
                  var20 = var26 * var29;
                  var21 = var27;
                  var22 = var28;
               } else {
                  var21 = var27;
                  var20 = var26;
                  var22 = var28;
                  var15 = var25;
                  if (var5 == var3 - 1.0) {
                     var21 = var27 * var29;
                     var22 = var28 * var29;
                     var15 = var25;
                     var20 = var26;
                  }
               }
            }

            this.path.cubicTo(var17 - var15, var16 - var20, var24 + var21, var23 + var22, var24, var23);
         }

         var1 += (double)var19;
         var30 ^= true;
         ++var31;
         var17 = var24;
         var16 = var23;
      }
   }

   private void invalidate() {
      this.isPathValid = false;
      this.lottieDrawable.invalidateSelf();
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.POLYSTAR_POINTS) {
         this.pointsAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.POLYSTAR_ROTATION) {
         this.rotationAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.POSITION) {
         this.positionAnimation.setValueCallback(var2);
      } else {
         BaseKeyframeAnimation var3;
         if (var1 == LottieProperty.POLYSTAR_INNER_RADIUS) {
            var3 = this.innerRadiusAnimation;
            if (var3 != null) {
               var3.setValueCallback(var2);
               return;
            }
         }

         if (var1 == LottieProperty.POLYSTAR_OUTER_RADIUS) {
            this.outerRadiusAnimation.setValueCallback(var2);
         } else {
            if (var1 == LottieProperty.POLYSTAR_INNER_ROUNDEDNESS) {
               var3 = this.innerRoundednessAnimation;
               if (var3 != null) {
                  var3.setValueCallback(var2);
                  return;
               }
            }

            if (var1 == LottieProperty.POLYSTAR_OUTER_ROUNDEDNESS) {
               this.outerRoundednessAnimation.setValueCallback(var2);
            }
         }
      }

   }

   public String getName() {
      return this.name;
   }

   public Path getPath() {
      if (this.isPathValid) {
         return this.path;
      } else {
         this.path.reset();
         if (this.hidden) {
            this.isPathValid = true;
            return this.path;
         } else {
            int var1 = null.$SwitchMap$com$airbnb$lottie$model$content$PolystarShape$Type[this.type.ordinal()];
            if (var1 != 1) {
               if (var1 == 2) {
                  this.createPolygonPath();
               }
            } else {
               this.createStarPath();
            }

            this.path.close();
            this.trimPaths.apply(this.path);
            this.isPathValid = true;
            return this.path;
         }
      }
   }

   public void onValueChanged() {
      this.invalidate();
   }

   public void resolveKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      MiscUtils.resolveKeyPath(var1, var2, var3, var4, this);
   }

   public void setContents(List<Content> var1, List<Content> var2) {
      for(int var3 = 0; var3 < var1.size(); ++var3) {
         Content var4 = (Content)var1.get(var3);
         if (var4 instanceof TrimPathContent) {
            TrimPathContent var5 = (TrimPathContent)var4;
            if (var5.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
               this.trimPaths.addTrimPath(var5);
               var5.addListener(this);
            }
         }
      }

   }
}
