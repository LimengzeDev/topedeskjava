package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface AdditionalClassPartsProvider {
   Collection<ClassConstructorDescriptor> getConstructors(ClassDescriptor var1);

   Collection<SimpleFunctionDescriptor> getFunctions(Name var1, ClassDescriptor var2);

   Collection<Name> getFunctionsNames(ClassDescriptor var1);

   Collection<KotlinType> getSupertypes(ClassDescriptor var1);

   public static final class None implements AdditionalClassPartsProvider {
      public static final None INSTANCE = new None();

      private None() {
      }

      public Collection<ClassConstructorDescriptor> getConstructors(ClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         return (Collection)CollectionsKt.emptyList();
      }

      public Collection<SimpleFunctionDescriptor> getFunctions(Name var1, ClassDescriptor var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "classDescriptor");
         return (Collection)CollectionsKt.emptyList();
      }

      public Collection<Name> getFunctionsNames(ClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         return (Collection)CollectionsKt.emptyList();
      }

      public Collection<KotlinType> getSupertypes(ClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         return (Collection)CollectionsKt.emptyList();
      }
   }
}
