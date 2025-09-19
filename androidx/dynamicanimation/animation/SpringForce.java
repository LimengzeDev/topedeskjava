package androidx.dynamicanimation.animation;

public final class SpringForce implements Force {
   public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2F;
   public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75F;
   public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5F;
   public static final float DAMPING_RATIO_NO_BOUNCY = 1.0F;
   public static final float STIFFNESS_HIGH = 10000.0F;
   public static final float STIFFNESS_LOW = 200.0F;
   public static final float STIFFNESS_MEDIUM = 1500.0F;
   public static final float STIFFNESS_VERY_LOW = 50.0F;
   private static final double UNSET = Double.MAX_VALUE;
   private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5;
   private double mDampedFreq;
   double mDampingRatio = 0.5;
   private double mFinalPosition = Double.MAX_VALUE;
   private double mGammaMinus;
   private double mGammaPlus;
   private boolean mInitialized = false;
   private final DynamicAnimation.MassState mMassState = new DynamicAnimation.MassState();
   double mNaturalFreq = Math.sqrt(1500.0);
   private double mValueThreshold;
   private double mVelocityThreshold;

   public SpringForce() {
   }

   public SpringForce(float var1) {
      this.mFinalPosition = (double)var1;
   }

   private void init() {
      if (!this.mInitialized) {
         if (this.mFinalPosition != Double.MAX_VALUE) {
            double var3 = this.mDampingRatio;
            if (var3 > 1.0) {
               double var5 = -var3;
               double var1 = this.mNaturalFreq;
               this.mGammaPlus = var5 * var1 + var1 * Math.sqrt(var3 * var3 - 1.0);
               var3 = this.mDampingRatio;
               var5 = -var3;
               var1 = this.mNaturalFreq;
               this.mGammaMinus = var5 * var1 - var1 * Math.sqrt(var3 * var3 - 1.0);
            } else if (var3 >= 0.0 && var3 < 1.0) {
               this.mDampedFreq = this.mNaturalFreq * Math.sqrt(1.0 - var3 * var3);
            }

            this.mInitialized = true;
         } else {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
         }
      }
   }

   public float getAcceleration(float var1, float var2) {
      float var7 = this.getFinalPosition();
      double var3 = this.mNaturalFreq;
      double var5 = this.mDampingRatio;
      return (float)(-(var3 * var3) * (double)(var1 - var7) - var3 * 2.0 * var5 * (double)var2);
   }

   public float getDampingRatio() {
      return (float)this.mDampingRatio;
   }

   public float getFinalPosition() {
      return (float)this.mFinalPosition;
   }

   public float getStiffness() {
      double var1 = this.mNaturalFreq;
      return (float)(var1 * var1);
   }

   public boolean isAtEquilibrium(float var1, float var2) {
      return (double)Math.abs(var2) < this.mVelocityThreshold && (double)Math.abs(var1 - this.getFinalPosition()) < this.mValueThreshold;
   }

   public SpringForce setDampingRatio(float var1) {
      if (!(var1 < 0.0F)) {
         this.mDampingRatio = (double)var1;
         this.mInitialized = false;
         return this;
      } else {
         throw new IllegalArgumentException("Damping ratio must be non-negative");
      }
   }

   public SpringForce setFinalPosition(float var1) {
      this.mFinalPosition = (double)var1;
      return this;
   }

   public SpringForce setStiffness(float var1) {
      if (!(var1 <= 0.0F)) {
         this.mNaturalFreq = Math.sqrt((double)var1);
         this.mInitialized = false;
         return this;
      } else {
         throw new IllegalArgumentException("Spring stiffness constant must be positive.");
      }
   }

   void setValueThreshold(double var1) {
      var1 = Math.abs(var1);
      this.mValueThreshold = var1;
      this.mVelocityThreshold = var1 * 62.5;
   }

   DynamicAnimation.MassState updateValues(double var1, double var3, long var5) {
      this.init();
      double var7 = (double)var5 / 1000.0;
      double var9 = var1 - this.mFinalPosition;
      var1 = this.mDampingRatio;
      double var11;
      double var13;
      double var15;
      if (var1 > 1.0) {
         var1 = this.mGammaMinus;
         var13 = this.mGammaPlus;
         var11 = var9 - (var1 * var9 - var3) / (var1 - var13);
         var3 = (var9 * var1 - var3) / (var1 - var13);
         var1 = Math.pow(Math.E, var1 * var7) * var11 + Math.pow(Math.E, this.mGammaPlus * var7) * var3;
         var15 = this.mGammaMinus;
         var13 = Math.pow(Math.E, var15 * var7);
         var9 = this.mGammaPlus;
         var3 = var11 * var15 * var13 + var3 * var9 * Math.pow(Math.E, var9 * var7);
      } else if (var1 == 1.0) {
         var1 = this.mNaturalFreq;
         var3 += var1 * var9;
         var9 += var3 * var7;
         var1 = Math.pow(Math.E, -var1 * var7) * var9;
         var13 = Math.pow(Math.E, -this.mNaturalFreq * var7);
         var11 = this.mNaturalFreq;
         var15 = -var11;
         var3 = var3 * Math.pow(Math.E, -var11 * var7) + var9 * var13 * var15;
      } else {
         var13 = 1.0 / this.mDampedFreq;
         var11 = this.mNaturalFreq;
         var3 = var13 * (var1 * var11 * var9 + var3);
         var1 = Math.pow(Math.E, -var1 * var11 * var7) * (Math.cos(this.mDampedFreq * var7) * var9 + Math.sin(this.mDampedFreq * var7) * var3);
         var15 = this.mNaturalFreq;
         var13 = -var15;
         var11 = this.mDampingRatio;
         var15 = Math.pow(Math.E, -var11 * var15 * var7);
         double var19 = this.mDampedFreq;
         double var17 = -var19;
         var19 = Math.sin(var19 * var7);
         double var21 = this.mDampedFreq;
         var3 = var13 * var1 * var11 + var15 * (var17 * var9 * var19 + var3 * var21 * Math.cos(var21 * var7));
      }

      this.mMassState.mValue = (float)(var1 + this.mFinalPosition);
      this.mMassState.mVelocity = (float)var3;
      return this.mMassState;
   }
}
