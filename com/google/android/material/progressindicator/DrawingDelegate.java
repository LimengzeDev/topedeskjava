package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;

abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {
   protected DrawableWithAnimatedVisibilityChange drawable;
   S spec;

   public DrawingDelegate(S var1) {
      this.spec = var1;
   }

   abstract void adjustCanvas(Canvas var1, float var2);

   abstract void fillIndicator(Canvas var1, Paint var2, float var3, float var4, int var5);

   abstract void fillTrack(Canvas var1, Paint var2);

   abstract int getPreferredHeight();

   abstract int getPreferredWidth();

   protected void registerDrawable(DrawableWithAnimatedVisibilityChange var1) {
      this.drawable = var1;
   }

   void validateSpecAndAdjustCanvas(Canvas var1, float var2) {
      this.spec.validateSpec();
      this.adjustCanvas(var1, var2);
   }
}
