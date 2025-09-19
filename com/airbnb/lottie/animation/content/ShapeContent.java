package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.Path.FillType;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapePath;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.List;

public class ShapeContent implements PathContent, BaseKeyframeAnimation.AnimationListener {
   private final boolean hidden;
   private boolean isPathValid;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final Path path = new Path();
   private final BaseKeyframeAnimation<?, Path> shapeAnimation;
   private final CompoundTrimPathContent trimPaths = new CompoundTrimPathContent();

   public ShapeContent(LottieDrawable var1, BaseLayer var2, ShapePath var3) {
      this.name = var3.getName();
      this.hidden = var3.isHidden();
      this.lottieDrawable = var1;
      BaseKeyframeAnimation var4 = var3.getShapePath().createAnimation();
      this.shapeAnimation = var4;
      var2.addAnimation(var4);
      var4.addUpdateListener(this);
   }

   private void invalidate() {
      this.isPathValid = false;
      this.lottieDrawable.invalidateSelf();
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
            Path var1 = (Path)this.shapeAnimation.getValue();
            if (var1 == null) {
               return this.path;
            } else {
               this.path.set(var1);
               this.path.setFillType(FillType.EVEN_ODD);
               this.trimPaths.apply(this.path);
               this.isPathValid = true;
               return this.path;
            }
         }
      }
   }

   public void onValueChanged() {
      this.invalidate();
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
