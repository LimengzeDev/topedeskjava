package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {
   static final boolean $assertionsDisabled = false;
   private Boolean hasStableParameterNames;
   private Boolean hasSynthesizedParameterNames;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 11 && var0 != 18) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 11 && var0 != 18) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 5:
         case 9:
         case 15:
            var3[0] = "annotations";
            break;
         case 2:
         case 8:
         case 13:
            var3[0] = "kind";
            break;
         case 3:
         case 6:
         case 10:
            var3[0] = "source";
            break;
         case 4:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 7:
         case 12:
            var3[0] = "newOwner";
            break;
         case 11:
         case 18:
            var3[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
            break;
         case 14:
            var3[0] = "sourceElement";
            break;
         case 16:
            var3[0] = "enhancedValueParameterTypes";
            break;
         case 17:
            var3[0] = "enhancedReturnType";
      }

      if (var0 != 11) {
         if (var0 != 18) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
         } else {
            var3[1] = "enhance";
         }
      } else {
         var3[1] = "createSubstitutedCopy";
      }

      switch (var0) {
         case 4:
         case 5:
         case 6:
            var3[2] = "createJavaConstructor";
            break;
         case 7:
         case 8:
         case 9:
         case 10:
            var3[2] = "createSubstitutedCopy";
         case 11:
         case 18:
            break;
         case 12:
         case 13:
         case 14:
         case 15:
            var3[2] = "createDescriptor";
            break;
         case 16:
         case 17:
            var3[2] = "enhance";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 11 && var0 != 18) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   protected JavaClassConstructorDescriptor(ClassDescriptor var1, JavaClassConstructorDescriptor var2, Annotations var3, boolean var4, CallableMemberDescriptor.Kind var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var5 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, var4, var5, var6);
      this.hasStableParameterNames = null;
      this.hasSynthesizedParameterNames = null;
   }

   public static JavaClassConstructorDescriptor createJavaConstructor(ClassDescriptor var0, Annotations var1, boolean var2, SourceElement var3) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      return new JavaClassConstructorDescriptor(var0, (JavaClassConstructorDescriptor)null, var1, var2, CallableMemberDescriptor.Kind.DECLARATION, var3);
   }

   protected JavaClassConstructorDescriptor createDescriptor(ClassDescriptor var1, JavaClassConstructorDescriptor var2, CallableMemberDescriptor.Kind var3, SourceElement var4, Annotations var5) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      if (var3 == null) {
         $$$reportNull$$$0(13);
      }

      if (var4 == null) {
         $$$reportNull$$$0(14);
      }

      if (var5 == null) {
         $$$reportNull$$$0(15);
      }

      return new JavaClassConstructorDescriptor(var1, var2, var5, this.isPrimary, var3, var4);
   }

   protected JavaClassConstructorDescriptor createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var5 == null) {
         $$$reportNull$$$0(9);
      }

      if (var6 == null) {
         $$$reportNull$$$0(10);
      }

      if (var3 != CallableMemberDescriptor.Kind.DECLARATION && var3 != CallableMemberDescriptor.Kind.SYNTHESIZED) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
         var8.append(this);
         var8.append("\n");
         var8.append("newOwner: ");
         var8.append(var1);
         var8.append("\n");
         var8.append("kind: ");
         var8.append(var3);
         throw new IllegalStateException(var8.toString());
      } else {
         JavaClassConstructorDescriptor var7 = this.createDescriptor((ClassDescriptor)var1, (JavaClassConstructorDescriptor)var2, var3, var6, var5);
         var7.setHasStableParameterNames(this.hasStableParameterNames());
         var7.setHasSynthesizedParameterNames(this.hasSynthesizedParameterNames());
         if (var7 == null) {
            $$$reportNull$$$0(11);
         }

         return var7;
      }
   }

   public JavaClassConstructorDescriptor enhance(KotlinType var1, List<KotlinType> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4) {
      if (var2 == null) {
         $$$reportNull$$$0(16);
      }

      if (var3 == null) {
         $$$reportNull$$$0(17);
      }

      JavaClassConstructorDescriptor var5 = this.createSubstitutedCopy(this.getContainingDeclaration(), (FunctionDescriptor)null, this.getKind(), (Name)null, this.getAnnotations(), this.getSource());
      ReceiverParameterDescriptor var6;
      if (var1 == null) {
         var6 = null;
      } else {
         var6 = DescriptorFactory.createExtensionReceiverParameterForCallable(var5, var1, Annotations.Companion.getEMPTY());
      }

      var5.initialize(var6, this.getDispatchReceiverParameter(), CollectionsKt.emptyList(), this.getTypeParameters(), UtilKt.copyValueParameters(var2, this.getValueParameters(), var5), var3, this.getModality(), this.getVisibility());
      if (var4 != null) {
         var5.putInUserDataMap((CallableDescriptor.UserDataKey)var4.getFirst(), var4.getSecond());
      }

      if (var5 == null) {
         $$$reportNull$$$0(18);
      }

      return var5;
   }

   public boolean hasStableParameterNames() {
      return this.hasStableParameterNames;
   }

   public boolean hasSynthesizedParameterNames() {
      return this.hasSynthesizedParameterNames;
   }

   public void setHasStableParameterNames(boolean var1) {
      this.hasStableParameterNames = var1;
   }

   public void setHasSynthesizedParameterNames(boolean var1) {
      this.hasSynthesizedParameterNames = var1;
   }
}
