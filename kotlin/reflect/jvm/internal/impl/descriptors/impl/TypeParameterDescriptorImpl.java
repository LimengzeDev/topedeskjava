package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {
   private boolean initialized;
   private final Function1<KotlinType, Void> reportCycleError;
   private final List<KotlinType> upperBounds;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 5 && var0 != 28) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 5 && var0 != 28) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 7:
         case 13:
         case 20:
            var3[0] = "annotations";
            break;
         case 2:
         case 8:
         case 14:
         case 21:
            var3[0] = "variance";
            break;
         case 3:
         case 9:
         case 15:
         case 22:
            var3[0] = "name";
            break;
         case 4:
         case 11:
         case 18:
         case 25:
            var3[0] = "storageManager";
            break;
         case 5:
         case 28:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
            break;
         case 6:
         case 12:
         case 19:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 10:
         case 16:
         case 23:
            var3[0] = "source";
            break;
         case 17:
            var3[0] = "supertypeLoopsResolver";
            break;
         case 24:
            var3[0] = "supertypeLoopsChecker";
            break;
         case 26:
            var3[0] = "bound";
            break;
         case 27:
            var3[0] = "type";
      }

      if (var0 != 5) {
         if (var0 != 28) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
         } else {
            var3[1] = "resolveUpperBounds";
         }
      } else {
         var3[1] = "createWithDefaultBound";
      }

      switch (var0) {
         case 5:
         case 28:
            break;
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
            var3[2] = "createForFurtherModification";
            break;
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
            var3[2] = "<init>";
            break;
         case 26:
            var3[2] = "addUpperBound";
            break;
         case 27:
            var3[2] = "reportSupertypeLoopError";
            break;
         default:
            var3[2] = "createWithDefaultBound";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 5 && var0 != 28) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   private TypeParameterDescriptorImpl(DeclarationDescriptor var1, Annotations var2, boolean var3, Variance var4, Name var5, int var6, SourceElement var7, Function1<KotlinType, Void> var8, SupertypeLoopChecker var9, StorageManager var10) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      if (var2 == null) {
         $$$reportNull$$$0(20);
      }

      if (var4 == null) {
         $$$reportNull$$$0(21);
      }

      if (var5 == null) {
         $$$reportNull$$$0(22);
      }

      if (var7 == null) {
         $$$reportNull$$$0(23);
      }

      if (var9 == null) {
         $$$reportNull$$$0(24);
      }

      if (var10 == null) {
         $$$reportNull$$$0(25);
      }

      super(var10, var1, var2, var5, var4, var3, var6, var7, var9);
      this.upperBounds = new ArrayList(1);
      this.initialized = false;
      this.reportCycleError = var8;
   }

   private void checkInitialized() {
      if (!this.initialized) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Type parameter descriptor is not initialized: ");
         var1.append(this.nameForAssertions());
         throw new IllegalStateException(var1.toString());
      }
   }

   private void checkUninitialized() {
      if (this.initialized) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Type parameter descriptor is already initialized: ");
         var1.append(this.nameForAssertions());
         throw new IllegalStateException(var1.toString());
      }
   }

   public static TypeParameterDescriptorImpl createForFurtherModification(DeclarationDescriptor var0, Annotations var1, boolean var2, Variance var3, Name var4, int var5, SourceElement var6, Function1<KotlinType, Void> var7, SupertypeLoopChecker var8, StorageManager var9) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var3 == null) {
         $$$reportNull$$$0(14);
      }

      if (var4 == null) {
         $$$reportNull$$$0(15);
      }

      if (var6 == null) {
         $$$reportNull$$$0(16);
      }

      if (var8 == null) {
         $$$reportNull$$$0(17);
      }

      if (var9 == null) {
         $$$reportNull$$$0(18);
      }

      return new TypeParameterDescriptorImpl(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static TypeParameterDescriptorImpl createForFurtherModification(DeclarationDescriptor var0, Annotations var1, boolean var2, Variance var3, Name var4, int var5, SourceElement var6, StorageManager var7) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var4 == null) {
         $$$reportNull$$$0(9);
      }

      if (var6 == null) {
         $$$reportNull$$$0(10);
      }

      if (var7 == null) {
         $$$reportNull$$$0(11);
      }

      return createForFurtherModification(var0, var1, var2, var3, var4, var5, var6, (Function1)null, SupertypeLoopChecker.EMPTY.INSTANCE, var7);
   }

   public static TypeParameterDescriptor createWithDefaultBound(DeclarationDescriptor var0, Annotations var1, boolean var2, Variance var3, Name var4, int var5, StorageManager var6) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      TypeParameterDescriptorImpl var7 = createForFurtherModification(var0, var1, var2, var3, var4, var5, SourceElement.NO_SOURCE, var6);
      var7.addUpperBound(DescriptorUtilsKt.getBuiltIns(var0).getDefaultBound());
      var7.setInitialized();
      if (var7 == null) {
         $$$reportNull$$$0(5);
      }

      return var7;
   }

   private void doAddUpperBound(KotlinType var1) {
      if (!KotlinTypeKt.isError(var1)) {
         this.upperBounds.add(var1);
      }
   }

   private String nameForAssertions() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getName());
      var1.append(" declared in ");
      var1.append(DescriptorUtils.getFqName(this.getContainingDeclaration()));
      return var1.toString();
   }

   public void addUpperBound(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      this.checkUninitialized();
      this.doAddUpperBound(var1);
   }

   public boolean isInitialized() {
      return this.initialized;
   }

   protected void reportSupertypeLoopError(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      Function1 var2 = this.reportCycleError;
      if (var2 != null) {
         var2.invoke(var1);
      }
   }

   protected List<KotlinType> resolveUpperBounds() {
      this.checkInitialized();
      List var1 = this.upperBounds;
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      return var1;
   }

   public void setInitialized() {
      this.checkUninitialized();
      this.initialized = true;
   }
}
