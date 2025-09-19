package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class AbstractLazyTypeParameterDescriptor extends AbstractTypeParameterDescriptor {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      switch (var0) {
         case 1:
            var1[0] = "containingDeclaration";
            break;
         case 2:
            var1[0] = "annotations";
            break;
         case 3:
            var1[0] = "name";
            break;
         case 4:
            var1[0] = "variance";
            break;
         case 5:
            var1[0] = "source";
            break;
         case 6:
            var1[0] = "supertypeLoopChecker";
            break;
         default:
            var1[0] = "storageManager";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
      var1[2] = "<init>";
      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public AbstractLazyTypeParameterDescriptor(StorageManager var1, DeclarationDescriptor var2, Annotations var3, Name var4, Variance var5, boolean var6, int var7, SourceElement var8, SupertypeLoopChecker var9) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var8 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public String toString() {
      boolean var1 = this.isReified();
      String var3 = "";
      String var2;
      if (var1) {
         var2 = "reified ";
      } else {
         var2 = "";
      }

      if (this.getVariance() != Variance.INVARIANT) {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.getVariance());
         var4.append(" ");
         var3 = var4.toString();
      }

      return String.format("%s%s%s", var2, var3, this.getName());
   }
}
