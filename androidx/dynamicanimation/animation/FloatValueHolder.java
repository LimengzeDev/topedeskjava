package androidx.dynamicanimation.animation;

public final class FloatValueHolder {
   private float mValue = 0.0F;

   public FloatValueHolder() {
   }

   public FloatValueHolder(float var1) {
      this.setValue(var1);
   }

   public float getValue() {
      return this.mValue;
   }

   public void setValue(float var1) {
      this.mValue = var1;
   }
}
