package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class OperatorChecks extends AbstractModifierChecks {
   public static final OperatorChecks INSTANCE = new OperatorChecks();
   private static final List<Checks> checks;

   static {
      Checks var0 = new Checks(OperatorNameConventions.GET, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)(new ValueParameterCountCheck.AtLeast(1))}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Name var1 = OperatorNameConventions.SET;
      Check var2 = (Check)MemberKindCheck.MemberOrExtension.INSTANCE;
      Check var3 = (Check)(new ValueParameterCountCheck.AtLeast(2));
      Function1 var4 = (Function1)null.INSTANCE;
      Checks var8 = new Checks(var1, new Check[]{var2, var3}, var4);
      Checks var19 = new Checks(OperatorNameConventions.GET_VALUE, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE, (Check)(new ValueParameterCountCheck.AtLeast(2)), (Check)IsKPropertyCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var21 = new Checks(OperatorNameConventions.SET_VALUE, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE, (Check)(new ValueParameterCountCheck.AtLeast(3)), (Check)IsKPropertyCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var6 = new Checks(OperatorNameConventions.PROVIDE_DELEGATE, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE, (Check)(new ValueParameterCountCheck.Equals(2)), (Check)IsKPropertyCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var10 = new Checks(OperatorNameConventions.INVOKE, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var20 = new Checks(OperatorNameConventions.CONTAINS, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.SingleValueParameter.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE, (Check)ReturnsCheck.ReturnsBoolean.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var18 = new Checks(OperatorNameConventions.ITERATOR, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.NoValueParameters.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var7 = new Checks(OperatorNameConventions.NEXT, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.NoValueParameters.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var5 = new Checks(OperatorNameConventions.HAS_NEXT, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.NoValueParameters.INSTANCE, (Check)ReturnsCheck.ReturnsBoolean.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var9 = new Checks(OperatorNameConventions.RANGE_TO, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.SingleValueParameter.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Name var12 = OperatorNameConventions.EQUALS;
      Check var13 = (Check)MemberKindCheck.Member.INSTANCE;
      Function1 var11 = (Function1)null.INSTANCE;
      Checks var24 = new Checks(var12, new Check[]{var13}, var11);
      Checks var22 = new Checks(OperatorNameConventions.COMPARE_TO, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ReturnsCheck.ReturnsInt.INSTANCE, (Check)ValueParameterCountCheck.SingleValueParameter.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var17 = new Checks((Collection)OperatorNameConventions.BINARY_OPERATION_NAMES, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.SingleValueParameter.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Checks var23 = new Checks((Collection)OperatorNameConventions.SIMPLE_UNARY_OPERATION_NAMES, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.NoValueParameters.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null);
      Collection var16 = (Collection)CollectionsKt.listOf(new Name[]{OperatorNameConventions.INC, OperatorNameConventions.DEC});
      Check var14 = (Check)MemberKindCheck.MemberOrExtension.INSTANCE;
      Function1 var15 = (Function1)null.INSTANCE;
      checks = CollectionsKt.listOf(new Checks[]{var0, var8, var19, var21, var6, var10, var20, var18, var7, var5, var9, var24, var22, var17, var23, new Checks(var16, new Check[]{var14}, var15), new Checks((Collection)OperatorNameConventions.ASSIGNMENT_OPERATIONS, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ReturnsCheck.ReturnsUnit.INSTANCE, (Check)ValueParameterCountCheck.SingleValueParameter.INSTANCE, (Check)NoDefaultAndVarargsCheck.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null), new Checks(OperatorNameConventions.COMPONENT_REGEX, new Check[]{(Check)MemberKindCheck.MemberOrExtension.INSTANCE, (Check)ValueParameterCountCheck.NoValueParameters.INSTANCE}, (Function1)null, 4, (DefaultConstructorMarker)null)});
   }

   private OperatorChecks() {
   }

   // $FF: synthetic method
   public static final boolean access$incDecCheckForExpectClass(OperatorChecks var0, FunctionDescriptor var1, ReceiverParameterDescriptor var2) {
      return var0.incDecCheckForExpectClass(var1, var2);
   }

   private final boolean incDecCheckForExpectClass(FunctionDescriptor var1, ReceiverParameterDescriptor var2) {
      ReceiverValue var5 = var2.getValue();
      Intrinsics.checkNotNullExpressionValue(var5, "receiver.value");
      if (!(var5 instanceof ImplicitClassReceiver)) {
         return false;
      } else {
         ClassDescriptor var3 = ((ImplicitClassReceiver)var5).getClassDescriptor();
         if (!var3.isExpect()) {
            return false;
         } else {
            ClassId var6 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)var3);
            if (var6 == null) {
               return false;
            } else {
               ClassifierDescriptor var8 = FindClassInModuleKt.findClassifierAcrossModuleDependencies(DescriptorUtilsKt.getModule((DeclarationDescriptor)var3), var6);
               ClassifierDescriptor var7 = var8;
               if (!(var8 instanceof TypeAliasDescriptor)) {
                  var7 = null;
               }

               TypeAliasDescriptor var9 = (TypeAliasDescriptor)var7;
               if (var9 == null) {
                  return false;
               } else {
                  KotlinType var4 = var1.getReturnType();
                  return var4 != null ? TypeUtilsKt.isSubtypeOf(var4, (KotlinType)var9.getExpandedType()) : false;
               }
            }
         }
      }
   }

   public List<Checks> getChecks$descriptors() {
      return checks;
   }
}
