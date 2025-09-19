package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
   public static final int DEF_STYLE_RES;
   public static final int INDICATOR_DIRECTION_CLOCKWISE = 0;
   public static final int INDICATOR_DIRECTION_COUNTERCLOCKWISE = 1;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_CircularProgressIndicator;
   }

   public CircularProgressIndicator(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public CircularProgressIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.circularProgressIndicatorStyle);
   }

   public CircularProgressIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3, DEF_STYLE_RES);
      this.initializeDrawables();
   }

   private void initializeDrawables() {
      this.setIndeterminateDrawable(IndeterminateDrawable.createCircularDrawable(this.getContext(), (CircularProgressIndicatorSpec)this.spec));
      this.setProgressDrawable(DeterminateDrawable.createCircularDrawable(this.getContext(), (CircularProgressIndicatorSpec)this.spec));
   }

   CircularProgressIndicatorSpec createSpec(Context var1, AttributeSet var2) {
      return new CircularProgressIndicatorSpec(var1, var2);
   }

   public int getIndicatorDirection() {
      return ((CircularProgressIndicatorSpec)this.spec).indicatorDirection;
   }

   public int getIndicatorInset() {
      return ((CircularProgressIndicatorSpec)this.spec).indicatorInset;
   }

   public int getIndicatorSize() {
      return ((CircularProgressIndicatorSpec)this.spec).indicatorSize;
   }

   public void setIndicatorDirection(int var1) {
      ((CircularProgressIndicatorSpec)this.spec).indicatorDirection = var1;
      this.invalidate();
   }

   public void setIndicatorInset(int var1) {
      if (((CircularProgressIndicatorSpec)this.spec).indicatorInset != var1) {
         ((CircularProgressIndicatorSpec)this.spec).indicatorInset = var1;
         this.invalidate();
      }

   }

   public void setIndicatorSize(int var1) {
      if (((CircularProgressIndicatorSpec)this.spec).indicatorSize != var1) {
         ((CircularProgressIndicatorSpec)this.spec).indicatorSize = var1;
         ((CircularProgressIndicatorSpec)this.spec).validateSpec();
         this.invalidate();
      }

   }

   public void setTrackThickness(int var1) {
      super.setTrackThickness(var1);
      ((CircularProgressIndicatorSpec)this.spec).validateSpec();
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface IndicatorDirection {
   }
}
