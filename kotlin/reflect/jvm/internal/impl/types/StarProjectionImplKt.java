package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class StarProjectionImplKt {
   private static final KotlinType buildStarProjectionTypeByTypeParameters(List<? extends TypeConstructor> var0, List<? extends KotlinType> var1, KotlinBuiltIns var2) {
      KotlinType var4 = TypeSubstitutor.create((TypeSubstitution)(new TypeConstructorSubstitution(var0) {
         final List<TypeConstructor> $typeParameters;

         {
            this.$typeParameters = var1;
         }

         public TypeProjection get(TypeConstructor var1) {
            Intrinsics.checkNotNullParameter(var1, "key");
            TypeProjection var3;
            if (this.$typeParameters.contains(var1)) {
               ClassifierDescriptor var2 = var1.getDeclarationDescriptor();
               Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
               var3 = TypeUtils.makeStarProjection((TypeParameterDescriptor)var2);
            } else {
               var3 = null;
            }

            return var3;
         }
      })).substitute((KotlinType)CollectionsKt.first(var1), Variance.OUT_VARIANCE);
      KotlinType var3 = var4;
      if (var4 == null) {
         var3 = (KotlinType)var2.getDefaultBound();
      }

      Intrinsics.checkNotNullExpressionValue(var3, "typeParameters: List<Typ… ?: builtIns.defaultBound");
      return var3;
   }

   public static final KotlinType starProjectionType(TypeParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DeclarationDescriptor var1 = var0.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var1, "this.containingDeclaration");
      Iterable var2;
      KotlinType var4;
      List var5;
      Collection var6;
      List var8;
      if (var1 instanceof ClassifierDescriptorWithTypeParameters) {
         var5 = ((ClassifierDescriptorWithTypeParameters)var1).getTypeConstructor().getParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "descriptor.typeConstructor.parameters");
         var2 = (Iterable)var5;
         var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var7 = var2.iterator();

         while(var7.hasNext()) {
            TypeConstructor var3 = ((TypeParameterDescriptor)var7.next()).getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var3, "it.typeConstructor");
            var6.add(var3);
         }

         var5 = (List)var6;
         var8 = var0.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var8, "upperBounds");
         var4 = buildStarProjectionTypeByTypeParameters(var5, var8, DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)var0));
      } else {
         if (!(var1 instanceof FunctionDescriptor)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
         }

         var5 = ((FunctionDescriptor)var1).getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "descriptor.typeParameters");
         var2 = (Iterable)var5;
         var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var9 = var2.iterator();

         while(var9.hasNext()) {
            TypeConstructor var10 = ((TypeParameterDescriptor)var9.next()).getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var10, "it.typeConstructor");
            var6.add(var10);
         }

         var5 = (List)var6;
         var8 = var0.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var8, "upperBounds");
         var4 = buildStarProjectionTypeByTypeParameters(var5, var8, DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)var0));
      }

      return var4;
   }
}
