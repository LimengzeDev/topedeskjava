package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;

public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {
   private static final float UNSET = Float.MAX_VALUE;
   private boolean mEndRequested = false;
   private float mPendingPosition = Float.MAX_VALUE;
   private SpringForce mSpring = null;

   public SpringAnimation(FloatValueHolder var1) {
      super(var1);
   }

   public <K> SpringAnimation(K var1, FloatPropertyCompat<K> var2) {
      super(var1, var2);
   }

   public <K> SpringAnimation(K var1, FloatPropertyCompat<K> var2, float var3) {
      super(var1, var2);
      this.mSpring = new SpringForce(var3);
   }

   private void sanityCheck() {
      SpringForce var3 = this.mSpring;
      if (var3 != null) {
         double var1 = (double)var3.getFinalPosition();
         if (!(var1 > (double)this.mMaxValue)) {
            if (var1 < (double)this.mMinValue) {
               throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
            }
         } else {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
         }
      } else {
         throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
      }
   }

   public void animateToFinalPosition(float var1) {
      if (this.isRunning()) {
         this.mPendingPosition = var1;
      } else {
         if (this.mSpring == null) {
            this.mSpring = new SpringForce(var1);
         }

         this.mSpring.setFinalPosition(var1);
         this.start();
      }

   }

   public boolean canSkipToEnd() {
      boolean var1;
      if (this.mSpring.mDampingRatio > 0.0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   float getAcceleration(float var1, float var2) {
      return this.mSpring.getAcceleration(var1, var2);
   }

   public SpringForce getSpring() {
      return this.mSpring;
   }

   boolean isAtEquilibrium(float var1, float var2) {
      return this.mSpring.isAtEquilibrium(var1, var2);
   }

   public SpringAnimation setSpring(SpringForce var1) {
      this.mSpring = var1;
      return this;
   }

   void setValueThreshold(float var1) {
   }

   public void skipToEnd() {
      if (this.canSkipToEnd()) {
         if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.mRunning) {
               this.mEndRequested = true;
            }

         } else {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
         }
      } else {
         throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
      }
   }

   public void start() {
      this.sanityCheck();
      this.mSpring.setValueThreshold((double)this.getValueThreshold());
      super.start();
   }

   boolean updateValueAndVelocity(long var1) {
      if (this.mEndRequested) {
         float var7 = this.mPendingPosition;
         if (var7 != Float.MAX_VALUE) {
            this.mSpring.setFinalPosition(var7);
            this.mPendingPosition = Float.MAX_VALUE;
         }

         this.mValue = this.mSpring.getFinalPosition();
         this.mVelocity = 0.0F;
         this.mEndRequested = false;
         return true;
      } else {
         DynamicAnimation.MassState var9;
         if (this.mPendingPosition != Float.MAX_VALUE) {
            this.mSpring.getFinalPosition();
            SpringForce var8 = this.mSpring;
            double var3 = (double)this.mValue;
            double var5 = (double)this.mVelocity;
            var1 /= 2L;
            var9 = var8.updateValues(var3, var5, var1);
            this.mSpring.setFinalPosition(this.mPendingPosition);
            this.mPendingPosition = Float.MAX_VALUE;
            var9 = this.mSpring.updateValues((double)var9.mValue, (double)var9.mVelocity, var1);
            this.mValue = var9.mValue;
            this.mVelocity = var9.mVelocity;
         } else {
            var9 = this.mSpring.updateValues((double)this.mValue, (double)this.mVelocity, var1);
            this.mValue = var9.mValue;
            this.mVelocity = var9.mVelocity;
         }

         this.mValue = Math.max(this.mValue, this.mMinValue);
         this.mValue = Math.min(this.mValue, this.mMaxValue);
         if (this.isAtEquilibrium(this.mValue, this.mVelocity)) {
            this.mValue = this.mSpring.getFinalPosition();
            this.mVelocity = 0.0F;
            return true;
         } else {
            return false;
         }
      }
   }
}
