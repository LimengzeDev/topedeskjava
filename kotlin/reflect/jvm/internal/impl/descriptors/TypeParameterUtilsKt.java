package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.sequences.SequencesKt;

public final class TypeParameterUtilsKt {
   public static final PossiblyInnerType buildPossiblyInnerType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      ClassifierDescriptorWithTypeParameters var2;
      if (var1 instanceof ClassifierDescriptorWithTypeParameters) {
         var2 = (ClassifierDescriptorWithTypeParameters)var1;
      } else {
         var2 = null;
      }

      return buildPossiblyInnerType(var0, var2, 0);
   }

   private static final PossiblyInnerType buildPossiblyInnerType(KotlinType var0, ClassifierDescriptorWithTypeParameters var1, int var2) {
      ClassifierDescriptorWithTypeParameters var4 = null;
      if (var1 != null) {
         DeclarationDescriptor var5 = (DeclarationDescriptor)var1;
         if (!ErrorUtils.isError(var5)) {
            int var3 = var1.getDeclaredTypeParameters().size() + var2;
            if (!var1.isInner()) {
               if (var3 != var0.getArguments().size()) {
                  DescriptorUtils.isLocal(var5);
               }

               return new PossiblyInnerType(var1, var0.getArguments().subList(var2, var0.getArguments().size()), (PossiblyInnerType)null);
            }

            List var7 = var0.getArguments().subList(var2, var3);
            DeclarationDescriptor var6 = var1.getContainingDeclaration();
            if (var6 instanceof ClassifierDescriptorWithTypeParameters) {
               var4 = (ClassifierDescriptorWithTypeParameters)var6;
            }

            return new PossiblyInnerType(var1, var7, buildPossiblyInnerType(var0, var4, var3));
         }
      }

      return null;
   }

   private static final CapturedTypeParameterDescriptor capturedCopyForInnerDeclaration(TypeParameterDescriptor var0, DeclarationDescriptor var1, int var2) {
      return new CapturedTypeParameterDescriptor(var0, var1, var2);
   }

   public static final List<TypeParameterDescriptor> computeConstructorTypeParameters(ClassifierDescriptorWithTypeParameters var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var4 = var0.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "declaredTypeParameters");
      if (!var0.isInner() && !(var0.getContainingDeclaration() instanceof CallableDescriptor)) {
         return var4;
      } else {
         DeclarationDescriptor var5 = (DeclarationDescriptor)var0;
         List var6 = SequencesKt.toList(SequencesKt.flatMap(SequencesKt.filter(SequencesKt.takeWhile(DescriptorUtilsKt.getParents(var5), (Function1)null.INSTANCE), (Function1)null.INSTANCE), (Function1)null.INSTANCE));
         Iterator var7 = DescriptorUtilsKt.getParents(var5).iterator();

         Object var2;
         List var3;
         do {
            boolean var1 = var7.hasNext();
            var3 = null;
            if (!var1) {
               var2 = null;
               break;
            }

            var2 = var7.next();
         } while(!(var2 instanceof ClassDescriptor));

         ClassDescriptor var14 = (ClassDescriptor)var2;
         List var10 = var3;
         if (var14 != null) {
            TypeConstructor var15 = var14.getTypeConstructor();
            var10 = var3;
            if (var15 != null) {
               var10 = var15.getParameters();
            }
         }

         var3 = var10;
         if (var10 == null) {
            var3 = CollectionsKt.emptyList();
         }

         List var9;
         if (var6.isEmpty() && var3.isEmpty()) {
            var9 = var0.getDeclaredTypeParameters();
            Intrinsics.checkNotNullExpressionValue(var9, "declaredTypeParameters");
            return var9;
         } else {
            Iterable var11 = (Iterable)CollectionsKt.plus((Collection)var6, (Iterable)var3);
            Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            Iterator var12 = var11.iterator();

            while(var12.hasNext()) {
               TypeParameterDescriptor var13 = (TypeParameterDescriptor)var12.next();
               Intrinsics.checkNotNullExpressionValue(var13, "it");
               var8.add(capturedCopyForInnerDeclaration(var13, var5, var4.size()));
            }

            var9 = (List)var8;
            return CollectionsKt.plus((Collection)var4, (Iterable)var9);
         }
      }
   }
}
