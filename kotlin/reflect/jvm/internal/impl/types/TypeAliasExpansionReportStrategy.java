package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public interface TypeAliasExpansionReportStrategy {
   void boundsViolationInSubstitution(TypeSubstitutor var1, KotlinType var2, KotlinType var3, TypeParameterDescriptor var4);

   void conflictingProjection(TypeAliasDescriptor var1, TypeParameterDescriptor var2, KotlinType var3);

   void recursiveTypeAlias(TypeAliasDescriptor var1);

   void repeatedAnnotation(AnnotationDescriptor var1);

   public static final class DO_NOTHING implements TypeAliasExpansionReportStrategy {
      public static final DO_NOTHING INSTANCE = new DO_NOTHING();

      private DO_NOTHING() {
      }

      public void boundsViolationInSubstitution(TypeSubstitutor var1, KotlinType var2, KotlinType var3, TypeParameterDescriptor var4) {
         Intrinsics.checkNotNullParameter(var1, "substitutor");
         Intrinsics.checkNotNullParameter(var2, "unsubstitutedArgument");
         Intrinsics.checkNotNullParameter(var3, "argument");
         Intrinsics.checkNotNullParameter(var4, "typeParameter");
      }

      public void conflictingProjection(TypeAliasDescriptor var1, TypeParameterDescriptor var2, KotlinType var3) {
         Intrinsics.checkNotNullParameter(var1, "typeAlias");
         Intrinsics.checkNotNullParameter(var3, "substitutedArgument");
      }

      public void recursiveTypeAlias(TypeAliasDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "typeAlias");
      }

      public void repeatedAnnotation(AnnotationDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
      }
   }
}
