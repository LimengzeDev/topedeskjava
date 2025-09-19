package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

public abstract class DynamicAnimation<T extends DynamicAnimation<T>> implements AnimationHandler.AnimationFrameCallback {
   public static final ViewProperty ALPHA = new ViewProperty("alpha") {
      public float getValue(View var1) {
         return var1.getAlpha();
      }

      public void setValue(View var1, float var2) {
         var1.setAlpha(var2);
      }
   };
   public static final float MIN_VISIBLE_CHANGE_ALPHA = 0.00390625F;
   public static final float MIN_VISIBLE_CHANGE_PIXELS = 1.0F;
   public static final float MIN_VISIBLE_CHANGE_ROTATION_DEGREES = 0.1F;
   public static final float MIN_VISIBLE_CHANGE_SCALE = 0.002F;
   public static final ViewProperty ROTATION = new ViewProperty("rotation") {
      public float getValue(View var1) {
         return var1.getRotation();
      }

      public void setValue(View var1, float var2) {
         var1.setRotation(var2);
      }
   };
   public static final ViewProperty ROTATION_X = new ViewProperty("rotationX") {
      public float getValue(View var1) {
         return var1.getRotationX();
      }

      public void setValue(View var1, float var2) {
         var1.setRotationX(var2);
      }
   };
   public static final ViewProperty ROTATION_Y = new ViewProperty("rotationY") {
      public float getValue(View var1) {
         return var1.getRotationY();
      }

      public void setValue(View var1, float var2) {
         var1.setRotationY(var2);
      }
   };
   public static final ViewProperty SCALE_X = new ViewProperty("scaleX") {
      public float getValue(View var1) {
         return var1.getScaleX();
      }

      public void setValue(View var1, float var2) {
         var1.setScaleX(var2);
      }
   };
   public static final ViewProperty SCALE_Y = new ViewProperty("scaleY") {
      public float getValue(View var1) {
         return var1.getScaleY();
      }

      public void setValue(View var1, float var2) {
         var1.setScaleY(var2);
      }
   };
   public static final ViewProperty SCROLL_X = new ViewProperty("scrollX") {
      public float getValue(View var1) {
         return (float)var1.getScrollX();
      }

      public void setValue(View var1, float var2) {
         var1.setScrollX((int)var2);
      }
   };
   public static final ViewProperty SCROLL_Y = new ViewProperty("scrollY") {
      public float getValue(View var1) {
         return (float)var1.getScrollY();
      }

      public void setValue(View var1, float var2) {
         var1.setScrollY((int)var2);
      }
   };
   private static final float THRESHOLD_MULTIPLIER = 0.75F;
   public static final ViewProperty TRANSLATION_X = new ViewProperty("translationX") {
      public float getValue(View var1) {
         return var1.getTranslationX();
      }

      public void setValue(View var1, float var2) {
         var1.setTranslationX(var2);
      }
   };
   public static final ViewProperty TRANSLATION_Y = new ViewProperty("translationY") {
      public float getValue(View var1) {
         return var1.getTranslationY();
      }

      public void setValue(View var1, float var2) {
         var1.setTranslationY(var2);
      }
   };
   public static final ViewProperty TRANSLATION_Z = new ViewProperty("translationZ") {
      public float getValue(View var1) {
         return ViewCompat.getTranslationZ(var1);
      }

      public void setValue(View var1, float var2) {
         ViewCompat.setTranslationZ(var1, var2);
      }
   };
   private static final float UNSET = Float.MAX_VALUE;
   public static final ViewProperty X = new ViewProperty("x") {
      public float getValue(View var1) {
         return var1.getX();
      }

      public void setValue(View var1, float var2) {
         var1.setX(var2);
      }
   };
   public static final ViewProperty Y = new ViewProperty("y") {
      public float getValue(View var1) {
         return var1.getY();
      }

      public void setValue(View var1, float var2) {
         var1.setY(var2);
      }
   };
   public static final ViewProperty Z = new ViewProperty("z") {
      public float getValue(View var1) {
         return ViewCompat.getZ(var1);
      }

      public void setValue(View var1, float var2) {
         ViewCompat.setZ(var1, var2);
      }
   };
   private final ArrayList<OnAnimationEndListener> mEndListeners = new ArrayList();
   private long mLastFrameTime = 0L;
   float mMaxValue = Float.MAX_VALUE;
   float mMinValue = -Float.MAX_VALUE;
   private float mMinVisibleChange;
   final FloatPropertyCompat mProperty;
   boolean mRunning = false;
   boolean mStartValueIsSet = false;
   final Object mTarget;
   private final ArrayList<OnAnimationUpdateListener> mUpdateListeners = new ArrayList();
   float mValue = Float.MAX_VALUE;
   float mVelocity = 0.0F;

   DynamicAnimation(FloatValueHolder var1) {
      this.mTarget = null;
      this.mProperty = new FloatPropertyCompat(this, "FloatValueHolder", var1) {
         final DynamicAnimation this$0;
         final FloatValueHolder val$floatValueHolder;

         {
            this.this$0 = var1;
            this.val$floatValueHolder = var3;
         }

         public float getValue(Object var1) {
            return this.val$floatValueHolder.getValue();
         }

         public void setValue(Object var1, float var2) {
            this.val$floatValueHolder.setValue(var2);
         }
      };
      this.mMinVisibleChange = 1.0F;
   }

   <K> DynamicAnimation(K var1, FloatPropertyCompat<K> var2) {
      this.mTarget = var1;
      this.mProperty = var2;
      if (var2 != ROTATION && var2 != ROTATION_X && var2 != ROTATION_Y) {
         if (var2 == ALPHA) {
            this.mMinVisibleChange = 0.00390625F;
         } else if (var2 != SCALE_X && var2 != SCALE_Y) {
            this.mMinVisibleChange = 1.0F;
         } else {
            this.mMinVisibleChange = 0.00390625F;
         }
      } else {
         this.mMinVisibleChange = 0.1F;
      }

   }

   private void endAnimationInternal(boolean var1) {
      int var2 = 0;
      this.mRunning = false;
      AnimationHandler.getInstance().removeCallback(this);
      this.mLastFrameTime = 0L;

      for(this.mStartValueIsSet = false; var2 < this.mEndListeners.size(); ++var2) {
         if (this.mEndListeners.get(var2) != null) {
            ((OnAnimationEndListener)this.mEndListeners.get(var2)).onAnimationEnd(this, var1, this.mValue, this.mVelocity);
         }
      }

      removeNullEntries(this.mEndListeners);
   }

   private float getPropertyValue() {
      return this.mProperty.getValue(this.mTarget);
   }

   private static <T> void removeEntry(ArrayList<T> var0, T var1) {
      int var2 = var0.indexOf(var1);
      if (var2 >= 0) {
         var0.set(var2, (Object)null);
      }

   }

   private static <T> void removeNullEntries(ArrayList<T> var0) {
      for(int var1 = var0.size() - 1; var1 >= 0; --var1) {
         if (var0.get(var1) == null) {
            var0.remove(var1);
         }
      }

   }

   private void startAnimationInternal() {
      if (!this.mRunning) {
         this.mRunning = true;
         if (!this.mStartValueIsSet) {
            this.mValue = this.getPropertyValue();
         }

         float var1 = this.mValue;
         if (var1 > this.mMaxValue || var1 < this.mMinValue) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
         }

         AnimationHandler.getInstance().addAnimationFrameCallback(this, 0L);
      }

   }

   public T addEndListener(OnAnimationEndListener var1) {
      if (!this.mEndListeners.contains(var1)) {
         this.mEndListeners.add(var1);
      }

      return this;
   }

   public T addUpdateListener(OnAnimationUpdateListener var1) {
      if (!this.isRunning()) {
         if (!this.mUpdateListeners.contains(var1)) {
            this.mUpdateListeners.add(var1);
         }

         return this;
      } else {
         throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
      }
   }

   public void cancel() {
      if (Looper.myLooper() == Looper.getMainLooper()) {
         if (this.mRunning) {
            this.endAnimationInternal(true);
         }

      } else {
         throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
      }
   }

   public boolean doAnimationFrame(long var1) {
      long var4 = this.mLastFrameTime;
      if (var4 == 0L) {
         this.mLastFrameTime = var1;
         this.setPropertyValue(this.mValue);
         return false;
      } else {
         this.mLastFrameTime = var1;
         boolean var6 = this.updateValueAndVelocity(var1 - var4);
         float var3 = Math.min(this.mValue, this.mMaxValue);
         this.mValue = var3;
         var3 = Math.max(var3, this.mMinValue);
         this.mValue = var3;
         this.setPropertyValue(var3);
         if (var6) {
            this.endAnimationInternal(false);
         }

         return var6;
      }
   }

   abstract float getAcceleration(float var1, float var2);

   public float getMinimumVisibleChange() {
      return this.mMinVisibleChange;
   }

   float getValueThreshold() {
      return this.mMinVisibleChange * 0.75F;
   }

   abstract boolean isAtEquilibrium(float var1, float var2);

   public boolean isRunning() {
      return this.mRunning;
   }

   public void removeEndListener(OnAnimationEndListener var1) {
      removeEntry(this.mEndListeners, var1);
   }

   public void removeUpdateListener(OnAnimationUpdateListener var1) {
      removeEntry(this.mUpdateListeners, var1);
   }

   public T setMaxValue(float var1) {
      this.mMaxValue = var1;
      return this;
   }

   public T setMinValue(float var1) {
      this.mMinValue = var1;
      return this;
   }

   public T setMinimumVisibleChange(float var1) {
      if (!(var1 <= 0.0F)) {
         this.mMinVisibleChange = var1;
         this.setValueThreshold(var1 * 0.75F);
         return this;
      } else {
         throw new IllegalArgumentException("Minimum visible change must be positive.");
      }
   }

   void setPropertyValue(float var1) {
      this.mProperty.setValue(this.mTarget, var1);

      for(int var2 = 0; var2 < this.mUpdateListeners.size(); ++var2) {
         if (this.mUpdateListeners.get(var2) != null) {
            ((OnAnimationUpdateListener)this.mUpdateListeners.get(var2)).onAnimationUpdate(this, this.mValue, this.mVelocity);
         }
      }

      removeNullEntries(this.mUpdateListeners);
   }

   public T setStartValue(float var1) {
      this.mValue = var1;
      this.mStartValueIsSet = true;
      return this;
   }

   public T setStartVelocity(float var1) {
      this.mVelocity = var1;
      return this;
   }

   abstract void setValueThreshold(float var1);

   public void start() {
      if (Looper.myLooper() == Looper.getMainLooper()) {
         if (!this.mRunning) {
            this.startAnimationInternal();
         }

      } else {
         throw new AndroidRuntimeException("Animations may only be started on the main thread");
      }
   }

   abstract boolean updateValueAndVelocity(long var1);

   static class MassState {
      float mValue;
      float mVelocity;
   }

   public interface OnAnimationEndListener {
      void onAnimationEnd(DynamicAnimation var1, boolean var2, float var3, float var4);
   }

   public interface OnAnimationUpdateListener {
      void onAnimationUpdate(DynamicAnimation var1, float var2, float var3);
   }

   public abstract static class ViewProperty extends FloatPropertyCompat<View> {
      private ViewProperty(String var1) {
         super(var1);
      }

      // $FF: synthetic method
      ViewProperty(String var1, Object var2) {
         this(var1);
      }
   }
}
