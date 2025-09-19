package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

public interface TypeParameterResolver {
   TypeParameterDescriptor resolveTypeParameter(JavaTypeParameter var1);

   public static final class EMPTY implements TypeParameterResolver {
      public static final EMPTY INSTANCE = new EMPTY();

      private EMPTY() {
      }

      public TypeParameterDescriptor resolveTypeParameter(JavaTypeParameter var1) {
         Intrinsics.checkNotNullParameter(var1, "javaTypeParameter");
         return null;
      }
   }
}
