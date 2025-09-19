package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.parser.DropShadowEffect;
import java.util.Collections;
import java.util.List;

public class ShapeLayer extends BaseLayer {
   private final CompositionLayer compositionLayer;
   private final ContentGroup contentGroup;

   ShapeLayer(LottieDrawable var1, Layer var2, CompositionLayer var3) {
      super(var1, var2);
      this.compositionLayer = var3;
      ContentGroup var4 = new ContentGroup(var1, this, new ShapeGroup("__container", var2.getShapes(), false));
      this.contentGroup = var4;
      var4.setContents(Collections.emptyList(), Collections.emptyList());
   }

   void drawLayer(Canvas var1, Matrix var2, int var3) {
      this.contentGroup.draw(var1, var2, var3);
   }

   public BlurEffect getBlurEffect() {
      BlurEffect var1 = super.getBlurEffect();
      return var1 != null ? var1 : this.compositionLayer.getBlurEffect();
   }

   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      super.getBounds(var1, var2, var3);
      this.contentGroup.getBounds(var1, this.boundsMatrix, var3);
   }

   public DropShadowEffect getDropShadowEffect() {
      DropShadowEffect var1 = super.getDropShadowEffect();
      return var1 != null ? var1 : this.compositionLayer.getDropShadowEffect();
   }

   protected void resolveChildKeyPath(KeyPath var1, int var2, List<KeyPath> var3, KeyPath var4) {
      this.contentGroup.resolveKeyPath(var1, var2, var3, var4);
   }
}
