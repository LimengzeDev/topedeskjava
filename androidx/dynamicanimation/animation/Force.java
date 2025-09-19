package androidx.dynamicanimation.animation;

interface Force {
   float getAcceleration(float var1, float var2);

   boolean isAtEquilibrium(float var1, float var2);
}
