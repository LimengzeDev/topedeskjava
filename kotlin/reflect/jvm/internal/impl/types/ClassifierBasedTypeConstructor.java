package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {
   private int hashCode;

   private final boolean hasMeaningfulFqName(ClassifierDescriptor var1) {
      DeclarationDescriptor var3 = (DeclarationDescriptor)var1;
      boolean var2;
      if (!ErrorUtils.isError(var3) && !DescriptorUtils.isLocal(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected final boolean areFqNamesEqual(ClassifierDescriptor var1, ClassifierDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "first");
      Intrinsics.checkNotNullParameter(var2, "second");
      boolean var3 = Intrinsics.areEqual(var1.getName(), var2.getName());
      boolean var4 = false;
      if (!var3) {
         return false;
      } else {
         DeclarationDescriptor var5 = var1.getContainingDeclaration();
         DeclarationDescriptor var6 = var2.getContainingDeclaration();

         for(DeclarationDescriptor var7 = var5; var7 != null && var6 != null; var6 = var6.getContainingDeclaration()) {
            if (var7 instanceof ModuleDescriptor) {
               return var6 instanceof ModuleDescriptor;
            }

            if (var6 instanceof ModuleDescriptor) {
               return false;
            }

            if (var7 instanceof PackageFragmentDescriptor) {
               var3 = var4;
               if (var6 instanceof PackageFragmentDescriptor) {
                  var3 = var4;
                  if (Intrinsics.areEqual(((PackageFragmentDescriptor)var7).getFqName(), ((PackageFragmentDescriptor)var6).getFqName())) {
                     var3 = true;
                  }
               }

               return var3;
            }

            if (var6 instanceof PackageFragmentDescriptor) {
               return false;
            }

            if (!Intrinsics.areEqual(var7.getName(), var6.getName())) {
               return false;
            }

            var7 = var7.getContainingDeclaration();
         }

         return true;
      }
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TypeConstructor)) {
         return false;
      } else if (var1.hashCode() != this.hashCode()) {
         return false;
      } else {
         TypeConstructor var2 = (TypeConstructor)var1;
         if (var2.getParameters().size() != this.getParameters().size()) {
            return false;
         } else {
            ClassifierDescriptor var3 = this.getDeclarationDescriptor();
            ClassifierDescriptor var4 = var2.getDeclarationDescriptor();
            if (var4 == null) {
               return false;
            } else {
               return this.hasMeaningfulFqName(var3) && this.hasMeaningfulFqName(var4) ? this.isSameClassifier(var4) : false;
            }
         }
      }
   }

   public abstract ClassifierDescriptor getDeclarationDescriptor();

   public int hashCode() {
      int var1 = this.hashCode;
      if (var1 != 0) {
         return var1;
      } else {
         ClassifierDescriptor var2 = this.getDeclarationDescriptor();
         if (this.hasMeaningfulFqName(var2)) {
            var1 = DescriptorUtils.getFqName((DeclarationDescriptor)var2).hashCode();
         } else {
            var1 = System.identityHashCode(this);
         }

         this.hashCode = var1;
         return var1;
      }
   }

   protected abstract boolean isSameClassifier(ClassifierDescriptor var1);
}
