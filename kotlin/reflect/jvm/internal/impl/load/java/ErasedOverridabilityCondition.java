package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {
   public ExternalOverridabilityCondition.Contract getContract() {
      return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
   }

   public ExternalOverridabilityCondition.Result isOverridable(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "superDescriptor");
      Intrinsics.checkNotNullParameter(var2, "subDescriptor");
      if (var2 instanceof JavaMethodDescriptor) {
         JavaMethodDescriptor var5 = (JavaMethodDescriptor)var2;
         List var9 = var5.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var9, "subDescriptor.typeParameters");
         if (!(((Collection)var9).isEmpty() ^ true)) {
            OverridingUtil.OverrideCompatibilityInfo var11 = OverridingUtil.getBasicOverridabilityProblem(var1, var2);
            OverridingUtil.OverrideCompatibilityInfo.Result var12;
            if (var11 != null) {
               var12 = var11.getResult();
            } else {
               var12 = null;
            }

            if (var12 != null) {
               return ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            var9 = var5.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var9, "subDescriptor.valueParameters");
            Sequence var6 = SequencesKt.map(CollectionsKt.asSequence((Iterable)var9), (Function1)null.INSTANCE);
            KotlinType var13 = var5.getReturnType();
            Intrinsics.checkNotNull(var13);
            var6 = SequencesKt.plus(var6, var13);
            ReceiverParameterDescriptor var15 = var5.getExtensionReceiverParameter();
            if (var15 != null) {
               var13 = var15.getType();
            } else {
               var13 = null;
            }

            Iterator var14 = SequencesKt.plus(var6, (Iterable)CollectionsKt.listOfNotNull(var13)).iterator();

            boolean var4;
            while(true) {
               if (!var14.hasNext()) {
                  var4 = false;
                  break;
               }

               var13 = (KotlinType)var14.next();
               if (((Collection)var13.getArguments()).isEmpty() ^ true && !(var13.unwrap() instanceof RawTypeImpl)) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var4) {
                  var4 = true;
                  break;
               }
            }

            if (var4) {
               return ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            CallableDescriptor var18 = (CallableDescriptor)var1.substitute((new RawSubstitution((TypeParameterUpperBoundEraser)null, 1, (DefaultConstructorMarker)null)).buildSubstitutor());
            if (var18 == null) {
               return ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            var1 = var18;
            if (var18 instanceof SimpleFunctionDescriptor) {
               SimpleFunctionDescriptor var17 = (SimpleFunctionDescriptor)var18;
               List var16 = var17.getTypeParameters();
               Intrinsics.checkNotNullExpressionValue(var16, "erasedSuper.typeParameters");
               var1 = var18;
               if (((Collection)var16).isEmpty() ^ true) {
                  FunctionDescriptor var7 = var17.newCopyBuilder().setTypeParameters(CollectionsKt.emptyList()).build();
                  Intrinsics.checkNotNull(var7);
                  var1 = (CallableDescriptor)var7;
               }
            }

            OverridingUtil.OverrideCompatibilityInfo.Result var8 = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(var1, var2, false).getResult();
            Intrinsics.checkNotNullExpressionValue(var8, "DEFAULT.isOverridableByW…Descriptor, false).result");
            ExternalOverridabilityCondition.Result var10;
            if (ErasedOverridabilityCondition.WhenMappings.$EnumSwitchMapping$0[var8.ordinal()] == 1) {
               var10 = ExternalOverridabilityCondition.Result.OVERRIDABLE;
            } else {
               var10 = ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            return var10;
         }
      }

      return ExternalOverridabilityCondition.Result.UNKNOWN;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
         var0[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
