package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor implements TypeConstructor {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 1 && var0 != 3 && var0 != 4) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 1 && var0 != 3 && var0 != 4) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3;
      label62: {
         var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 == 2) {
               var3[0] = "classifier";
               break label62;
            }

            if (var0 != 3 && var0 != 4) {
               var3[0] = "storageManager";
               break label62;
            }
         }

         var3[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
      }

      if (var0 != 1) {
         if (var0 != 3 && var0 != 4) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
         } else {
            var3[1] = "getAdditionalNeighboursInSupertypeGraph";
         }
      } else {
         var3[1] = "getBuiltIns";
      }

      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3 && var0 != 4) {
               var3[2] = "<init>";
            }
         } else {
            var3[2] = "isSameClassifier";
         }
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1 && var0 != 3 && var0 != 4) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public AbstractClassTypeConstructor(StorageManager var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super(var1);
   }

   protected KotlinType defaultSupertypeIfEmpty() {
      return KotlinBuiltIns.isSpecialClassWithNoSupertypes(this.getDeclarationDescriptor()) ? null : this.getBuiltIns().getAnyType();
   }

   protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(boolean var1) {
      DeclarationDescriptor var3 = this.getDeclarationDescriptor().getContainingDeclaration();
      if (!(var3 instanceof ClassDescriptor)) {
         List var4 = Collections.emptyList();
         if (var4 == null) {
            $$$reportNull$$$0(3);
         }

         return var4;
      } else {
         SmartList var2 = new SmartList();
         ClassDescriptor var5 = (ClassDescriptor)var3;
         var2.add(var5.getDefaultType());
         var5 = var5.getCompanionObjectDescriptor();
         if (var1 && var5 != null) {
            var2.add(var5.getDefaultType());
         }

         return var2;
      }
   }

   public KotlinBuiltIns getBuiltIns() {
      KotlinBuiltIns var1 = DescriptorUtilsKt.getBuiltIns(this.getDeclarationDescriptor());
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }

   public abstract ClassDescriptor getDeclarationDescriptor();

   protected boolean isSameClassifier(ClassifierDescriptor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      boolean var2;
      if (var1 instanceof ClassDescriptor && this.areFqNamesEqual(this.getDeclarationDescriptor(), var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
