package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class ClockHandView extends View {
   private static final int ANIMATION_DURATION = 200;
   private boolean animatingOnTouchUp;
   private final float centerDotRadius;
   private boolean changedDuringTouch;
   private int circleRadius;
   private double degRad;
   private float downX;
   private float downY;
   private boolean isInTapRegion;
   private final List<OnRotateListener> listeners;
   private OnActionUpListener onActionUpListener;
   private float originalDeg;
   private final Paint paint;
   private ValueAnimator rotationAnimator;
   private int scaledTouchSlop;
   private final RectF selectorBox;
   private final int selectorRadius;
   private final int selectorStrokeWidth;

   public ClockHandView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public ClockHandView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.materialClockStyle);
   }

   public ClockHandView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.listeners = new ArrayList();
      Paint var4 = new Paint();
      this.paint = var4;
      this.selectorBox = new RectF();
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.ClockHandView, var3, R.style.Widget_MaterialComponents_TimePicker_Clock);
      this.circleRadius = var5.getDimensionPixelSize(R.styleable.ClockHandView_materialCircleRadius, 0);
      this.selectorRadius = var5.getDimensionPixelSize(R.styleable.ClockHandView_selectorSize, 0);
      Resources var6 = this.getResources();
      this.selectorStrokeWidth = var6.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
      this.centerDotRadius = (float)var6.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
      var3 = var5.getColor(R.styleable.ClockHandView_clockHandColor, 0);
      var4.setAntiAlias(true);
      var4.setColor(var3);
      this.setHandRotation(0.0F);
      this.scaledTouchSlop = ViewConfiguration.get(var1).getScaledTouchSlop();
      ViewCompat.setImportantForAccessibility(this, 2);
      var5.recycle();
   }

   private void drawSelector(Canvas var1) {
      int var14 = this.getHeight() / 2;
      int var15 = this.getWidth() / 2;
      float var8 = (float)var15;
      float var13 = (float)this.circleRadius;
      float var11 = (float)Math.cos(this.degRad);
      float var9 = (float)var14;
      float var10 = (float)this.circleRadius;
      float var12 = (float)Math.sin(this.degRad);
      this.paint.setStrokeWidth(0.0F);
      var1.drawCircle(var13 * var11 + var8, var10 * var12 + var9, (float)this.selectorRadius, this.paint);
      double var4 = Math.sin(this.degRad);
      double var6 = Math.cos(this.degRad);
      double var2 = (double)((float)(this.circleRadius - this.selectorRadius));
      var11 = (float)(var15 + (int)(var6 * var2));
      var10 = (float)(var14 + (int)(var2 * var4));
      this.paint.setStrokeWidth((float)this.selectorStrokeWidth);
      var1.drawLine(var8, var9, var11, var10, this.paint);
      var1.drawCircle(var8, var9, this.centerDotRadius, this.paint);
   }

   private int getDegreesFromXY(float var1, float var2) {
      int var5 = this.getWidth() / 2;
      int var6 = this.getHeight() / 2;
      double var3 = (double)(var1 - (float)var5);
      var6 = (int)Math.toDegrees(Math.atan2((double)(var2 - (float)var6), var3)) + 90;
      var5 = var6;
      if (var6 < 0) {
         var5 = var6 + 360;
      }

      return var5;
   }

   private Pair<Float, Float> getValuesForAnimation(float var1) {
      float var5 = this.getHandRotation();
      float var4 = var5;
      float var3 = var1;
      if (Math.abs(var5 - var1) > 180.0F) {
         float var2 = var1;
         if (var5 > 180.0F) {
            var2 = var1;
            if (var1 < 180.0F) {
               var2 = var1 + 360.0F;
            }
         }

         var4 = var5;
         var3 = var2;
         if (var5 < 180.0F) {
            var4 = var5;
            var3 = var2;
            if (var2 > 180.0F) {
               var4 = var5 + 360.0F;
               var3 = var2;
            }
         }
      }

      return new Pair(var4, var3);
   }

   private boolean handleTouchInput(float var1, float var2, boolean var3, boolean var4, boolean var5) {
      int var6 = this.getDegreesFromXY(var1, var2);
      var2 = this.getHandRotation();
      var1 = (float)var6;
      boolean var7 = false;
      boolean var8;
      if (var2 != var1) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (var4 && var8) {
         return true;
      } else if (!var8 && !var3) {
         return false;
      } else {
         var3 = var7;
         if (var5) {
            var3 = var7;
            if (this.animatingOnTouchUp) {
               var3 = true;
            }
         }

         this.setHandRotation(var1, var3);
         return true;
      }
   }

   private void setHandRotationInternal(float var1, boolean var2) {
      float var4 = var1 % 360.0F;
      this.originalDeg = var4;
      this.degRad = Math.toRadians((double)(var4 - 90.0F));
      int var5 = this.getHeight() / 2;
      float var3 = (float)(this.getWidth() / 2) + (float)this.circleRadius * (float)Math.cos(this.degRad);
      var1 = (float)var5 + (float)this.circleRadius * (float)Math.sin(this.degRad);
      RectF var6 = this.selectorBox;
      var5 = this.selectorRadius;
      var6.set(var3 - (float)var5, var1 - (float)var5, var3 + (float)var5, var1 + (float)var5);
      Iterator var7 = this.listeners.iterator();

      while(var7.hasNext()) {
         ((OnRotateListener)var7.next()).onRotate(var4, var2);
      }

      this.invalidate();
   }

   public void addOnRotateListener(OnRotateListener var1) {
      this.listeners.add(var1);
   }

   public RectF getCurrentSelectorBox() {
      return this.selectorBox;
   }

   public float getHandRotation() {
      return this.originalDeg;
   }

   public int getSelectorRadius() {
      return this.selectorRadius;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.drawSelector(var1);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.setHandRotation(this.getHandRotation());
   }

   public boolean onTouchEvent(MotionEvent var1) {
      int var4 = var1.getActionMasked();
      float var2 = var1.getX();
      float var3 = var1.getY();
      boolean var7;
      boolean var8;
      boolean var9;
      if (var4 != 0) {
         if (var4 != 1 && var4 != 2) {
            var8 = false;
            var7 = false;
         } else {
            int var6 = (int)(var2 - this.downX);
            int var5 = (int)(var3 - this.downY);
            if (var6 * var6 + var5 * var5 > this.scaledTouchSlop) {
               var7 = true;
            } else {
               var7 = false;
            }

            this.isInTapRegion = var7;
            var7 = this.changedDuringTouch;
            if (var4 == 1) {
               var8 = true;
            } else {
               var8 = false;
            }
         }

         var9 = false;
      } else {
         this.downX = var2;
         this.downY = var3;
         this.isInTapRegion = true;
         this.changedDuringTouch = false;
         var8 = false;
         var7 = false;
         var9 = true;
      }

      boolean var10 = this.changedDuringTouch;
      var7 = this.handleTouchInput(var2, var3, var7, var9, var8) | var10;
      this.changedDuringTouch = var7;
      if (var7 && var8) {
         OnActionUpListener var11 = this.onActionUpListener;
         if (var11 != null) {
            var11.onActionUp((float)this.getDegreesFromXY(var2, var3), this.isInTapRegion);
         }
      }

      return true;
   }

   public void setAnimateOnTouchUp(boolean var1) {
      this.animatingOnTouchUp = var1;
   }

   public void setCircleRadius(int var1) {
      this.circleRadius = var1;
      this.invalidate();
   }

   public void setHandRotation(float var1) {
      this.setHandRotation(var1, false);
   }

   public void setHandRotation(float var1, boolean var2) {
      ValueAnimator var3 = this.rotationAnimator;
      if (var3 != null) {
         var3.cancel();
      }

      if (!var2) {
         this.setHandRotationInternal(var1, false);
      } else {
         Pair var4 = this.getValuesForAnimation(var1);
         var3 = ValueAnimator.ofFloat(new float[]{(Float)var4.first, (Float)var4.second});
         this.rotationAnimator = var3;
         var3.setDuration(200L);
         this.rotationAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            final ClockHandView this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               float var2 = (Float)var1.getAnimatedValue();
               this.this$0.setHandRotationInternal(var2, true);
            }
         });
         this.rotationAnimator.addListener(new AnimatorListenerAdapter(this) {
            final ClockHandView this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationCancel(Animator var1) {
               var1.end();
            }
         });
         this.rotationAnimator.start();
      }
   }

   public void setOnActionUpListener(OnActionUpListener var1) {
      this.onActionUpListener = var1;
   }

   public interface OnActionUpListener {
      void onActionUp(float var1, boolean var2);
   }

   public interface OnRotateListener {
      void onRotate(float var1, boolean var2);
   }
}
