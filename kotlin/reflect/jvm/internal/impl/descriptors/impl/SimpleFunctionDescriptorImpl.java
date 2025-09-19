package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class SimpleFunctionDescriptorImpl extends FunctionDescriptorImpl implements SimpleFunctionDescriptor {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 13 && var0 != 18 && var0 != 23 && var0 != 24 && var0 != 29 && var0 != 30) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 13 && var0 != 18 && var0 != 23 && var0 != 24 && var0 != 29 && var0 != 30) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 6:
         case 27:
            var3[0] = "annotations";
            break;
         case 2:
         case 7:
            var3[0] = "name";
            break;
         case 3:
         case 8:
         case 26:
            var3[0] = "kind";
            break;
         case 4:
         case 9:
         case 28:
            var3[0] = "source";
            break;
         case 5:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 10:
         case 15:
         case 20:
            var3[0] = "typeParameters";
            break;
         case 11:
         case 16:
         case 21:
            var3[0] = "unsubstitutedValueParameters";
            break;
         case 12:
         case 17:
         case 22:
            var3[0] = "visibility";
            break;
         case 13:
         case 18:
         case 23:
         case 24:
         case 29:
         case 30:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
            break;
         case 14:
         case 19:
            var3[0] = "contextReceiverParameters";
            break;
         case 25:
            var3[0] = "newOwner";
      }

      if (var0 != 13 && var0 != 18 && var0 != 23) {
         if (var0 != 24) {
            if (var0 != 29) {
               if (var0 != 30) {
                  var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
               } else {
                  var3[1] = "newCopyBuilder";
               }
            } else {
               var3[1] = "copy";
            }
         } else {
            var3[1] = "getOriginal";
         }
      } else {
         var3[1] = "initialize";
      }

      switch (var0) {
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            var3[2] = "create";
            break;
         case 10:
         case 11:
         case 12:
         case 14:
         case 15:
         case 16:
         case 17:
         case 19:
         case 20:
         case 21:
         case 22:
            var3[2] = "initialize";
         case 13:
         case 18:
         case 23:
         case 24:
         case 29:
         case 30:
            break;
         case 25:
         case 26:
         case 27:
         case 28:
            var3[2] = "createSubstitutedCopy";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 13 && var0 != 18 && var0 != 23 && var0 != 24 && var0 != 29 && var0 != 30) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   protected SimpleFunctionDescriptorImpl(DeclarationDescriptor var1, SimpleFunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var4 == null) {
         $$$reportNull$$$0(2);
      }

      if (var5 == null) {
         $$$reportNull$$$0(3);
      }

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      super(var1, var2, var3, var4, var5, var6);
   }

   public static SimpleFunctionDescriptorImpl create(DeclarationDescriptor var0, Annotations var1, Name var2, CallableMemberDescriptor.Kind var3, SourceElement var4) {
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

      if (var4 == null) {
         $$$reportNull$$$0(9);
      }

      return new SimpleFunctionDescriptorImpl(var0, (SimpleFunctionDescriptor)null, var1, var2, var3, var4);
   }

   public SimpleFunctionDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      SimpleFunctionDescriptor var6 = (SimpleFunctionDescriptor)super.copy(var1, var2, var3, var4, var5);
      if (var6 == null) {
         $$$reportNull$$$0(29);
      }

      return var6;
   }

   protected FunctionDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(25);
      }

      if (var3 == null) {
         $$$reportNull$$$0(26);
      }

      if (var5 == null) {
         $$$reportNull$$$0(27);
      }

      if (var6 == null) {
         $$$reportNull$$$0(28);
      }

      SimpleFunctionDescriptor var7 = (SimpleFunctionDescriptor)var2;
      if (var4 == null) {
         var4 = this.getName();
      }

      return new SimpleFunctionDescriptorImpl(var1, var7, var5, var4, var3, var6);
   }

   public SimpleFunctionDescriptor getOriginal() {
      SimpleFunctionDescriptor var1 = (SimpleFunctionDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(24);
      }

      return var1;
   }

   public SimpleFunctionDescriptorImpl initialize(ReceiverParameterDescriptor var1, ReceiverParameterDescriptor var2, List<ReceiverParameterDescriptor> var3, List<? extends TypeParameterDescriptor> var4, List<ValueParameterDescriptor> var5, KotlinType var6, Modality var7, DescriptorVisibility var8) {
      if (var3 == null) {
         $$$reportNull$$$0(14);
      }

      if (var4 == null) {
         $$$reportNull$$$0(15);
      }

      if (var5 == null) {
         $$$reportNull$$$0(16);
      }

      if (var8 == null) {
         $$$reportNull$$$0(17);
      }

      SimpleFunctionDescriptorImpl var9 = this.initialize(var1, var2, var3, var4, var5, var6, var7, var8, (Map)null);
      if (var9 == null) {
         $$$reportNull$$$0(18);
      }

      return var9;
   }

   public SimpleFunctionDescriptorImpl initialize(ReceiverParameterDescriptor var1, ReceiverParameterDescriptor var2, List<ReceiverParameterDescriptor> var3, List<? extends TypeParameterDescriptor> var4, List<ValueParameterDescriptor> var5, KotlinType var6, Modality var7, DescriptorVisibility var8, Map<? extends CallableDescriptor.UserDataKey<?>, ?> var9) {
      if (var3 == null) {
         $$$reportNull$$$0(19);
      }

      if (var4 == null) {
         $$$reportNull$$$0(20);
      }

      if (var5 == null) {
         $$$reportNull$$$0(21);
      }

      if (var8 == null) {
         $$$reportNull$$$0(22);
      }

      super.initialize(var1, var2, var3, var4, var5, var6, var7, var8);
      if (var9 != null && !var9.isEmpty()) {
         this.userDataMap = new LinkedHashMap(var9);
      }

      return this;
   }

   public FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder() {
      FunctionDescriptor.CopyBuilder var1 = super.newCopyBuilder();
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      return var1;
   }
}
