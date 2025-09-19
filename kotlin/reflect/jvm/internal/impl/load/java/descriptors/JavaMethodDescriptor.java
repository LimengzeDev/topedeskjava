package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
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
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.OperatorChecks;

public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor {
   static final boolean $assertionsDisabled = false;
   public static final CallableDescriptor.UserDataKey<Boolean> HAS_ERASED_VALUE_PARAMETERS = new CallableDescriptor.UserDataKey<Boolean>() {
   };
   public static final CallableDescriptor.UserDataKey<ValueParameterDescriptor> ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER = new CallableDescriptor.UserDataKey<ValueParameterDescriptor>() {
   };
   private final boolean isForRecordComponent;
   private ParameterNamesStatus parameterNamesStatus;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 13 && var0 != 18 && var0 != 21) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 13 && var0 != 18 && var0 != 21) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 6:
         case 16:
            var3[0] = "annotations";
            break;
         case 2:
         case 7:
            var3[0] = "name";
            break;
         case 3:
         case 15:
            var3[0] = "kind";
            break;
         case 4:
         case 8:
         case 17:
            var3[0] = "source";
            break;
         case 5:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 9:
            var3[0] = "contextReceiverParameters";
            break;
         case 10:
            var3[0] = "typeParameters";
            break;
         case 11:
            var3[0] = "unsubstitutedValueParameters";
            break;
         case 12:
            var3[0] = "visibility";
            break;
         case 13:
         case 18:
         case 21:
            var3[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
            break;
         case 14:
            var3[0] = "newOwner";
            break;
         case 19:
            var3[0] = "enhancedValueParameterTypes";
            break;
         case 20:
            var3[0] = "enhancedReturnType";
      }

      if (var0 != 13) {
         if (var0 != 18) {
            if (var0 != 21) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
            } else {
               var3[1] = "enhance";
            }
         } else {
            var3[1] = "createSubstitutedCopy";
         }
      } else {
         var3[1] = "initialize";
      }

      switch (var0) {
         case 5:
         case 6:
         case 7:
         case 8:
            var3[2] = "createJavaMethod";
            break;
         case 9:
         case 10:
         case 11:
         case 12:
            var3[2] = "initialize";
         case 13:
         case 18:
         case 21:
            break;
         case 14:
         case 15:
         case 16:
         case 17:
            var3[2] = "createSubstitutedCopy";
            break;
         case 19:
         case 20:
            var3[2] = "enhance";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 13 && var0 != 18 && var0 != 21) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   protected JavaMethodDescriptor(DeclarationDescriptor var1, SimpleFunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, SourceElement var6, boolean var7) {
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
      this.parameterNamesStatus = null;
      this.isForRecordComponent = var7;
   }

   public static JavaMethodDescriptor createJavaMethod(DeclarationDescriptor var0, Annotations var1, Name var2, SourceElement var3, boolean var4) {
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

      return new JavaMethodDescriptor(var0, (SimpleFunctionDescriptor)null, var1, var2, CallableMemberDescriptor.Kind.DECLARATION, var3, var4);
   }

   protected JavaMethodDescriptor createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (var3 == null) {
         $$$reportNull$$$0(15);
      }

      if (var5 == null) {
         $$$reportNull$$$0(16);
      }

      if (var6 == null) {
         $$$reportNull$$$0(17);
      }

      SimpleFunctionDescriptor var8 = (SimpleFunctionDescriptor)var2;
      if (var4 == null) {
         var4 = this.getName();
      }

      JavaMethodDescriptor var7 = new JavaMethodDescriptor(var1, var8, var5, var4, var3, var6, this.isForRecordComponent);
      var7.setParameterNamesStatus(this.hasStableParameterNames(), this.hasSynthesizedParameterNames());
      return var7;
   }

   public JavaMethodDescriptor enhance(KotlinType var1, List<KotlinType> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4) {
      if (var2 == null) {
         $$$reportNull$$$0(19);
      }

      if (var3 == null) {
         $$$reportNull$$$0(20);
      }

      var2 = UtilKt.copyValueParameters(var2, this.getValueParameters(), this);
      ReceiverParameterDescriptor var5;
      if (var1 == null) {
         var5 = null;
      } else {
         var5 = DescriptorFactory.createExtensionReceiverParameterForCallable(this, var1, Annotations.Companion.getEMPTY());
      }

      JavaMethodDescriptor var6 = (JavaMethodDescriptor)this.newCopyBuilder().setValueParameters(var2).setReturnType(var3).setExtensionReceiverParameter(var5).setDropOriginalInContainingParts().setPreserveSourceElement().build();
      if (var4 != null) {
         var6.putInUserDataMap((CallableDescriptor.UserDataKey)var4.getFirst(), var4.getSecond());
      }

      if (var6 == null) {
         $$$reportNull$$$0(21);
      }

      return var6;
   }

   public boolean hasStableParameterNames() {
      return this.parameterNamesStatus.isStable;
   }

   public boolean hasSynthesizedParameterNames() {
      return this.parameterNamesStatus.isSynthesized;
   }

   public SimpleFunctionDescriptorImpl initialize(ReceiverParameterDescriptor var1, ReceiverParameterDescriptor var2, List<ReceiverParameterDescriptor> var3, List<? extends TypeParameterDescriptor> var4, List<ValueParameterDescriptor> var5, KotlinType var6, Modality var7, DescriptorVisibility var8, Map<? extends CallableDescriptor.UserDataKey<?>, ?> var9) {
      if (var3 == null) {
         $$$reportNull$$$0(9);
      }

      if (var4 == null) {
         $$$reportNull$$$0(10);
      }

      if (var5 == null) {
         $$$reportNull$$$0(11);
      }

      if (var8 == null) {
         $$$reportNull$$$0(12);
      }

      SimpleFunctionDescriptorImpl var10 = super.initialize(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      this.setOperator(OperatorChecks.INSTANCE.check(var10).isSuccess());
      if (var10 == null) {
         $$$reportNull$$$0(13);
      }

      return var10;
   }

   public void setParameterNamesStatus(boolean var1, boolean var2) {
      this.parameterNamesStatus = JavaMethodDescriptor.ParameterNamesStatus.get(var1, var2);
   }

   private static enum ParameterNamesStatus {
      private static final ParameterNamesStatus[] $VALUES;
      NON_STABLE_DECLARED,
      NON_STABLE_SYNTHESIZED,
      STABLE_DECLARED,
      STABLE_SYNTHESIZED;

      public final boolean isStable;
      public final boolean isSynthesized;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
      }

      static {
         ParameterNamesStatus var3 = new ParameterNamesStatus("NON_STABLE_DECLARED", 0, false, false);
         NON_STABLE_DECLARED = var3;
         ParameterNamesStatus var1 = new ParameterNamesStatus("STABLE_DECLARED", 1, true, false);
         STABLE_DECLARED = var1;
         ParameterNamesStatus var0 = new ParameterNamesStatus("NON_STABLE_SYNTHESIZED", 2, false, true);
         NON_STABLE_SYNTHESIZED = var0;
         ParameterNamesStatus var2 = new ParameterNamesStatus("STABLE_SYNTHESIZED", 3, true, true);
         STABLE_SYNTHESIZED = var2;
         $VALUES = new ParameterNamesStatus[]{var3, var1, var0, var2};
      }

      private ParameterNamesStatus(boolean var3, boolean var4) {
         this.isStable = var3;
         this.isSynthesized = var4;
      }

      public static ParameterNamesStatus get(boolean var0, boolean var1) {
         ParameterNamesStatus var2;
         if (var0) {
            if (var1) {
               var2 = STABLE_SYNTHESIZED;
            } else {
               var2 = STABLE_DECLARED;
            }
         } else if (var1) {
            var2 = NON_STABLE_SYNTHESIZED;
         } else {
            var2 = NON_STABLE_DECLARED;
         }

         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         return var2;
      }
   }
}
