package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class ErrorClassDescriptor extends ClassDescriptorImpl {
   public ErrorClassDescriptor(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      super((DeclarationDescriptor)ErrorUtils.INSTANCE.getErrorModule(), var1, Modality.OPEN, ClassKind.CLASS, (Collection)CollectionsKt.emptyList(), SourceElement.NO_SOURCE, false, LockBasedStorageManager.NO_LOCKS);
      ClassConstructorDescriptorImpl var4 = ClassConstructorDescriptorImpl.create((ClassDescriptor)this, Annotations.Companion.getEMPTY(), true, SourceElement.NO_SOURCE);
      var4.initialize(CollectionsKt.emptyList(), DescriptorVisibilities.INTERNAL);
      Intrinsics.checkNotNullExpressionValue(var4, "create(this, Annotations…          )\n            }");
      ErrorScopeKind var3 = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
      String var2 = var4.getName().toString();
      Intrinsics.checkNotNullExpressionValue(var2, "errorConstructor.name.toString()");
      ErrorScope var6 = ErrorUtils.createErrorScope(var3, var2, "");
      TypeConstructor var5 = (TypeConstructor)ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.ERROR_CLASS);
      MemberScope var7 = (MemberScope)var6;
      var4.setReturnType((KotlinType)(new ErrorType(var5, var7, ErrorTypeKind.ERROR_CLASS, (List)null, false, new String[0], 24, (DefaultConstructorMarker)null)));
      this.initialize(var7, SetsKt.setOf(var4), (ClassConstructorDescriptor)var4);
   }

   public MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2) {
      Intrinsics.checkNotNullParameter(var1, "typeSubstitution");
      Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
      ErrorScopeKind var3 = ErrorScopeKind.SCOPE_FOR_ERROR_CLASS;
      String var4 = this.getName().toString();
      Intrinsics.checkNotNullExpressionValue(var4, "name.toString()");
      return (MemberScope)ErrorUtils.createErrorScope(var3, var4, var1.toString());
   }

   public ClassDescriptor substitute(TypeSubstitutor var1) {
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      return (ClassDescriptor)this;
   }

   public String toString() {
      String var1 = this.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var1, "name.asString()");
      return var1;
   }
}
