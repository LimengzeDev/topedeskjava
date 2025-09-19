package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;

public interface JavaClassesTracker {
   void reportClass(JavaClassDescriptor var1);

   public static final class Default implements JavaClassesTracker {
      public static final Default INSTANCE = new Default();

      private Default() {
      }

      public void reportClass(JavaClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      }
   }
}
