package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface TypeMappingConfiguration<T> {
   KotlinType commonSupertype(Collection<KotlinType> var1);

   String getPredefinedFullInternalNameForClass(ClassDescriptor var1);

   String getPredefinedInternalNameForClass(ClassDescriptor var1);

   T getPredefinedTypeForClass(ClassDescriptor var1);

   KotlinType preprocessType(KotlinType var1);

   void processErrorType(KotlinType var1, ClassDescriptor var2);

   public static final class DefaultImpls {
      public static <T> String getPredefinedFullInternalNameForClass(TypeMappingConfiguration<? extends T> var0, ClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         return null;
      }

      public static <T> KotlinType preprocessType(TypeMappingConfiguration<? extends T> var0, KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinType");
         return null;
      }
   }
}
