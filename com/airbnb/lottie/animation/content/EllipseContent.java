package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

public class EllipseContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
   private static final float ELLIPSE_CONTROL_POINT_PERCENTAGE = 0.55228F;
   private final CircleShape circleShape;
   private boolean isPathValid;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final Path path = new Path();
   private final BaseKeyframeAnimation<?, PointF> positionAnimation;
   private final BaseKeyframeAnimation<?, PointF> sizeAnimation;
   private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();

   public EllipseContent(LottieDrawable var1, BaseLayer var2, CircleShape var3) {
      this.name = var3.getName();
      this.lottieDrawable = var1;
      BaseKeyframeAnimation var5 = var3.getSize().createAnimation();
      this.sizeAnimation = var5;
      BaseKeyframeAnimation var4 = var3.getPosition().createAnimation();
      this.positionAnimation = var4;
      this.circleShape = var3;
      var2.addAnimation(var5);
      var2.addAnimation(var4);
      var5.addUpdateListener(this);
      var4.addUpdateListener(this);
   }

   private void invalidate() {
      this.isPathValid = false;
      this.lottieDrawable.invalidateSelf();
   }

   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      if (var1 == LottieProperty.ELLIPSE_SIZE) {
         this.sizeAnimation.setValueCallback(var2);
      } else if (var1 == LottieProperty.POSITION) {
         this.positionAnimation.setValueCallback(var2);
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
         if (this.circleShape.isHidden()) {
            this.isPathValid = true;
            return this.path;
         } else {
            PointF var9 = (PointF)this.sizeAnimation.getValue();
            float var2 = var9.x / 2.0F;
            float var1 = var9.y / 2.0F;
            float var3 = var2 * 0.55228F;
            float var4 = 0.55228F * var1;
            this.path.reset();
            float var5;
            float var6;
            float var7;
            Path var10;
            if (this.circleShape.isReversed()) {
               var10 = this.path;
               var6 = -var1;
               var10.moveTo(0.0F, var6);
               var10 = this.path;
               float var8 = 0.0F - var3;
               var7 = -var2;
               var5 = 0.0F - var4;
               var10.cubicTo(var8, var6, var7, var5, var7, 0.0F);
               var10 = this.path;
               var4 += 0.0F;
               var10.cubicTo(var7, var4, var8, var1, 0.0F, var1);
               var10 = this.path;
               var3 += 0.0F;
               var10.cubicTo(var3, var1, var2, var4, var2, 0.0F);
               this.path.cubicTo(var2, var5, var3, var6, 0.0F, var6);
            } else {
               var10 = this.path;
               var6 = -var1;
               var10.moveTo(0.0F, var6);
               var10 = this.path;
               var7 = var3 + 0.0F;
               var5 = 0.0F - var4;
               var10.cubicTo(var7, var6, var2, var5, var2, 0.0F);
               var10 = this.path;
               var4 += 0.0F;
               var10.cubicTo(var2, var4, var7, var1, 0.0F, var1);
               var10 = this.path;
               var3 = 0.0F - var3;
               var2 = -var2;
               var10.cubicTo(var3, var1, var2, var4, var2, 0.0F);
               this.path.cubicTo(var2, var5, var3, var6, 0.0F, var6);
            }

            var9 = (PointF)this.positionAnimation.getValue();
            this.path.offset(var9.x, var9.y);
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
