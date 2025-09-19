package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class ModuleAwareClassDescriptorKt {
   public static final MemberScope getRefinedMemberScopeIfPossible(ClassDescriptor var0, TypeSubstitution var1, KotlinTypeRefiner var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeSubstitution");
      Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
      return ModuleAwareClassDescriptor.Companion.getRefinedMemberScopeIfPossible$descriptors(var0, var1, var2);
   }

   public static final MemberScope getRefinedUnsubstitutedMemberScopeIfPossible(ClassDescriptor var0, KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return ModuleAwareClassDescriptor.Companion.getRefinedUnsubstitutedMemberScopeIfPossible$descriptors(var0, var1);
   }
}
