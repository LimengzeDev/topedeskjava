package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

public abstract class FloatPropertyCompat<T> {
   final String mPropertyName;

   public FloatPropertyCompat(String var1) {
      this.mPropertyName = var1;
   }

   public static <T> FloatPropertyCompat<T> createFloatPropertyCompat(FloatProperty<T> var0) {
      return new FloatPropertyCompat<T>(var0.getName(), var0) {
         final FloatProperty val$property;

         {
            this.val$property = var2;
         }

         public float getValue(T var1) {
            return (Float)this.val$property.get(var1);
         }

         public void setValue(T var1, float var2) {
            this.val$property.setValue(var1, var2);
         }
      };
   }

   public abstract float getValue(T var1);

   public abstract void setValue(T var1, float var2);
}
