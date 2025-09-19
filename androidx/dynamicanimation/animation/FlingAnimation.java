package androidx.dynamicanimation.animation;

public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {
   private final DragForce mFlingForce;

   public FlingAnimation(FloatValueHolder var1) {
      super(var1);
      DragForce var2 = new DragForce();
      this.mFlingForce = var2;
      var2.setValueThreshold(this.getValueThreshold());
   }

   public <K> FlingAnimation(K var1, FloatPropertyCompat<K> var2) {
      super(var1, var2);
      DragForce var3 = new DragForce();
      this.mFlingForce = var3;
      var3.setValueThreshold(this.getValueThreshold());
   }

   float getAcceleration(float var1, float var2) {
      return this.mFlingForce.getAcceleration(var1, var2);
   }

   public float getFriction() {
      return this.mFlingForce.getFrictionScalar();
   }

   boolean isAtEquilibrium(float var1, float var2) {
      boolean var3;
      if (!(var1 >= this.mMaxValue) && !(var1 <= this.mMinValue) && !this.mFlingForce.isAtEquilibrium(var1, var2)) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public FlingAnimation setFriction(float var1) {
      if (!(var1 <= 0.0F)) {
         this.mFlingForce.setFrictionScalar(var1);
         return this;
      } else {
         throw new IllegalArgumentException("Friction must be positive");
      }
   }

   public FlingAnimation setMaxValue(float var1) {
      super.setMaxValue(var1);
      return this;
   }

   public FlingAnimation setMinValue(float var1) {
      super.setMinValue(var1);
      return this;
   }

   public FlingAnimation setStartVelocity(float var1) {
      super.setStartVelocity(var1);
      return this;
   }

   void setValueThreshold(float var1) {
      this.mFlingForce.setValueThreshold(var1);
   }

   boolean updateValueAndVelocity(long var1) {
      DynamicAnimation.MassState var3 = this.mFlingForce.updateValueAndVelocity(this.mValue, this.mVelocity, var1);
      this.mValue = var3.mValue;
      this.mVelocity = var3.mVelocity;
      if (this.mValue < this.mMinValue) {
         this.mValue = this.mMinValue;
         return true;
      } else if (this.mValue > this.mMaxValue) {
         this.mValue = this.mMaxValue;
         return true;
      } else {
         return this.isAtEquilibrium(this.mValue, this.mVelocity);
      }
   }

   static final class DragForce implements Force {
      private static final float DEFAULT_FRICTION = -4.2F;
      private static final float VELOCITY_THRESHOLD_MULTIPLIER = 62.5F;
      private float mFriction = -4.2F;
      private final DynamicAnimation.MassState mMassState = new DynamicAnimation.MassState();
      private float mVelocityThreshold;

      public float getAcceleration(float var1, float var2) {
         return var2 * this.mFriction;
      }

      float getFrictionScalar() {
         return this.mFriction / -4.2F;
      }

      public boolean isAtEquilibrium(float var1, float var2) {
         boolean var3;
         if (Math.abs(var2) < this.mVelocityThreshold) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      void setFrictionScalar(float var1) {
         this.mFriction = var1 * -4.2F;
      }

      void setValueThreshold(float var1) {
         this.mVelocityThreshold = var1 * 62.5F;
      }

      DynamicAnimation.MassState updateValueAndVelocity(float var1, float var2, long var3) {
         DynamicAnimation.MassState var9 = this.mMassState;
         double var5 = (double)var2;
         float var8 = (float)var3;
         var9.mVelocity = (float)(var5 * Math.exp((double)(var8 / 1000.0F * this.mFriction)));
         var9 = this.mMassState;
         float var7 = this.mFriction;
         var9.mValue = (float)((double)(var1 - var2 / var7) + (double)(var2 / var7) * Math.exp((double)(var7 * var8 / 1000.0F)));
         if (this.isAtEquilibrium(this.mMassState.mValue, this.mMassState.mVelocity)) {
            this.mMassState.mVelocity = 0.0F;
         }

         return this.mMassState;
      }
   }
}
