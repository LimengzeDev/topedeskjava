package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;

public interface JavaPropertyInitializerEvaluator {
   ConstantValue<?> getInitializerConstant(JavaField var1, PropertyDescriptor var2);

   public static final class DoNothing implements JavaPropertyInitializerEvaluator {
      public static final DoNothing INSTANCE = new DoNothing();

      private DoNothing() {
      }

      public ConstantValue<?> getInitializerConstant(JavaField var1, PropertyDescriptor var2) {
         Intrinsics.checkNotNullParameter(var1, "field");
         Intrinsics.checkNotNullParameter(var2, "descriptor");
         return null;
      }
   }
}
