package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public class DescriptorSubstitutor {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 4) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 4) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 6:
            var3[0] = "originalSubstitution";
            break;
         case 2:
         case 7:
            var3[0] = "newContainingDeclaration";
            break;
         case 3:
         case 8:
            var3[0] = "result";
            break;
         case 4:
            var3[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
            break;
         case 5:
         default:
            var3[0] = "typeParameters";
      }

      if (var0 != 4) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
      } else {
         var3[1] = "substituteTypeParameters";
      }

      if (var0 != 4) {
         var3[2] = "substituteTypeParameters";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 4) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public static TypeSubstitutor substituteTypeParameters(List<TypeParameterDescriptor> var0, TypeSubstitution var1, DeclarationDescriptor var2, List<TypeParameterDescriptor> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      TypeSubstitutor var4 = substituteTypeParameters(var0, var1, var2, var3, (boolean[])null);
      if (var4 != null) {
         if (var4 == null) {
            $$$reportNull$$$0(4);
         }

         return var4;
      } else {
         throw new AssertionError("Substitution failed");
      }
   }

   public static TypeSubstitutor substituteTypeParameters(List<TypeParameterDescriptor> var0, TypeSubstitution var1, DeclarationDescriptor var2, List<TypeParameterDescriptor> var3, boolean[] var4) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      if (var2 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      HashMap var10 = new HashMap();
      HashMap var6 = new HashMap();
      Iterator var7 = var0.iterator();

      for(int var5 = 0; var7.hasNext(); ++var5) {
         TypeParameterDescriptor var8 = (TypeParameterDescriptor)var7.next();
         TypeParameterDescriptorImpl var9 = TypeParameterDescriptorImpl.createForFurtherModification(var2, var8.getAnnotations(), var8.isReified(), var8.getVariance(), var8.getName(), var5, SourceElement.NO_SOURCE, var8.getStorageManager());
         var10.put(var8.getTypeConstructor(), new TypeProjectionImpl(var9.getDefaultType()));
         var6.put(var8, var9);
         var3.add(var9);
      }

      TypeConstructorSubstitution var17 = TypeConstructorSubstitution.createByConstructorsMap(var10);
      TypeSubstitutor var16 = TypeSubstitutor.createChainedSubstitutor(var1, var17);
      TypeSubstitutor var14 = TypeSubstitutor.createChainedSubstitutor(var1.replaceWithNonApproximating(), var17);
      Iterator var18 = var0.iterator();

      while(var18.hasNext()) {
         TypeParameterDescriptor var11 = (TypeParameterDescriptor)var18.next();
         TypeParameterDescriptorImpl var19 = (TypeParameterDescriptorImpl)var6.get(var11);

         KotlinType var15;
         for(Iterator var21 = var11.getUpperBounds().iterator(); var21.hasNext(); var19.addUpperBound(var15)) {
            KotlinType var20 = (KotlinType)var21.next();
            ClassifierDescriptor var12 = var20.getConstructor().getDeclarationDescriptor();
            TypeSubstitutor var13;
            if (var12 instanceof TypeParameterDescriptor && TypeUtilsKt.hasTypeParameterRecursiveBounds((TypeParameterDescriptor)var12)) {
               var13 = var16;
            } else {
               var13 = var14;
            }

            var15 = var13.substitute(var20, Variance.OUT_VARIANCE);
            if (var15 == null) {
               return null;
            }

            if (var15 != var20 && var4 != null) {
               var4[0] = true;
            }
         }

         var19.setInitialized();
      }

      return var16;
   }
}
