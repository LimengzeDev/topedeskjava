package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;

public final class ContextKt {
   private static final LazyJavaResolverContext child(LazyJavaResolverContext var0, DeclarationDescriptor var1, JavaTypeParameterListOwner var2, int var3, Lazy<JavaTypeQualifiersByElementType> var4) {
      JavaResolverComponents var5 = var0.getComponents();
      TypeParameterResolver var6;
      if (var2 != null) {
         var6 = (TypeParameterResolver)(new LazyJavaTypeParameterResolver(var0, var1, var2, var3));
      } else {
         var6 = var0.getTypeParameterResolver();
      }

      return new LazyJavaResolverContext(var5, var6, var4);
   }

   public static final LazyJavaResolverContext child(LazyJavaResolverContext var0, TypeParameterResolver var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeParameterResolver");
      return new LazyJavaResolverContext(var0.getComponents(), var1, var0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
   }

   public static final LazyJavaResolverContext childForClassOrPackage(LazyJavaResolverContext var0, ClassOrPackageFragmentDescriptor var1, JavaTypeParameterListOwner var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      return child(var0, (DeclarationDescriptor)var1, var2, var3, LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)(new Function0<JavaTypeQualifiersByElementType>(var0, var1) {
         final ClassOrPackageFragmentDescriptor $containingDeclaration;
         final LazyJavaResolverContext $this_childForClassOrPackage;

         {
            this.$this_childForClassOrPackage = var1;
            this.$containingDeclaration = var2;
         }

         public final JavaTypeQualifiersByElementType invoke() {
            return ContextKt.computeNewDefaultTypeQualifiers(this.$this_childForClassOrPackage, this.$containingDeclaration.getAnnotations());
         }
      })));
   }

   // $FF: synthetic method
   public static LazyJavaResolverContext childForClassOrPackage$default(LazyJavaResolverContext var0, ClassOrPackageFragmentDescriptor var1, JavaTypeParameterListOwner var2, int var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      return childForClassOrPackage(var0, var1, var2, var3);
   }

   public static final LazyJavaResolverContext childForMethod(LazyJavaResolverContext var0, DeclarationDescriptor var1, JavaTypeParameterListOwner var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var2, "typeParameterOwner");
      return child(var0, var1, var2, var3, var0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
   }

   // $FF: synthetic method
   public static LazyJavaResolverContext childForMethod$default(LazyJavaResolverContext var0, DeclarationDescriptor var1, JavaTypeParameterListOwner var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      return childForMethod(var0, var1, var2, var3);
   }

   public static final JavaTypeQualifiersByElementType computeNewDefaultTypeQualifiers(LazyJavaResolverContext var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "additionalAnnotations");
      return var0.getComponents().getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(var0.getDefaultTypeQualifiers(), (Iterable)var1);
   }

   public static final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers(LazyJavaResolverContext var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "additionalAnnotations");
      if (!var1.isEmpty()) {
         var0 = new LazyJavaResolverContext(var0.getComponents(), var0.getTypeParameterResolver(), LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0)(new Function0<JavaTypeQualifiersByElementType>(var0, var1) {
            final Annotations $additionalAnnotations;
            final LazyJavaResolverContext $this_copyWithNewDefaultTypeQualifiers;

            {
               this.$this_copyWithNewDefaultTypeQualifiers = var1;
               this.$additionalAnnotations = var2;
            }

            public final JavaTypeQualifiersByElementType invoke() {
               return ContextKt.computeNewDefaultTypeQualifiers(this.$this_copyWithNewDefaultTypeQualifiers, this.$additionalAnnotations);
            }
         })));
      }

      return var0;
   }

   public static final LazyJavaResolverContext replaceComponents(LazyJavaResolverContext var0, JavaResolverComponents var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "components");
      return new LazyJavaResolverContext(var1, var0.getTypeParameterResolver(), var0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
   }
}
