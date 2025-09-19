package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class ConstantValue<T> {
   private final T value;

   public ConstantValue(T var1) {
      this.value = var1;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (this != var1) {
         Object var4 = this.getValue();
         var2 = var1 instanceof ConstantValue;
         Object var3 = null;
         ConstantValue var5;
         if (var2) {
            var5 = (ConstantValue)var1;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            var3 = var5.getValue();
         }

         if (!Intrinsics.areEqual(var4, var3)) {
            var2 = false;
            return var2;
         }
      }

      var2 = true;
      return var2;
   }

   public abstract KotlinType getType(ModuleDescriptor var1);

   public T getValue() {
      return this.value;
   }

   public int hashCode() {
      Object var2 = this.getValue();
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public String toString() {
      return String.valueOf(this.getValue());
   }
}
