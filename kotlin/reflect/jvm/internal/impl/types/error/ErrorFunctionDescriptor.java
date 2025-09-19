package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

public final class ErrorFunctionDescriptor extends SimpleFunctionDescriptorImpl {
   public ErrorFunctionDescriptor(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      super((DeclarationDescriptor)var1, (SimpleFunctionDescriptor)null, Annotations.Companion.getEMPTY(), Name.special(ErrorEntity.ERROR_FUNCTION.getDebugText()), CallableMemberDescriptor.Kind.DECLARATION, SourceElement.NO_SOURCE);
      this.initialize((ReceiverParameterDescriptor)null, (ReceiverParameterDescriptor)null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), (KotlinType)ErrorUtils.createErrorType(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION), Modality.OPEN, DescriptorVisibilities.PUBLIC);
   }

   public SimpleFunctionDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var2, "modality");
      Intrinsics.checkNotNullParameter(var3, "visibility");
      Intrinsics.checkNotNullParameter(var4, "kind");
      return (SimpleFunctionDescriptor)this;
   }

   protected FunctionDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      return (FunctionDescriptorImpl)this;
   }

   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return null;
   }

   public boolean isSuspend() {
      return false;
   }

   public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> newCopyBuilder() {
      return (FunctionDescriptor.CopyBuilder)(new FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor>(this) {
         final ErrorFunctionDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public SimpleFunctionDescriptor build() {
            return (SimpleFunctionDescriptor)this.this$0;
         }

         public <V> FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> putUserData(CallableDescriptor.UserDataKey<V> var1, V var2) {
            Intrinsics.checkNotNullParameter(var1, "userDataKey");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setAdditionalAnnotations(Annotations var1) {
            Intrinsics.checkNotNullParameter(var1, "additionalAnnotations");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setCopyOverrides(boolean var1) {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setDispatchReceiverParameter(ReceiverParameterDescriptor var1) {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setDropOriginalInContainingParts() {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setExtensionReceiverParameter(ReceiverParameterDescriptor var1) {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setHiddenForResolutionEverywhereBesideSupercalls() {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setHiddenToOvercomeSignatureClash() {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setKind(CallableMemberDescriptor.Kind var1) {
            Intrinsics.checkNotNullParameter(var1, "kind");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setModality(Modality var1) {
            Intrinsics.checkNotNullParameter(var1, "modality");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setName(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setOriginal(CallableMemberDescriptor var1) {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setOwner(DeclarationDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "owner");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setPreserveSourceElement() {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setReturnType(KotlinType var1) {
            Intrinsics.checkNotNullParameter(var1, "type");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setSignatureChange() {
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setSubstitution(TypeSubstitution var1) {
            Intrinsics.checkNotNullParameter(var1, "substitution");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setTypeParameters(List<? extends TypeParameterDescriptor> var1) {
            Intrinsics.checkNotNullParameter(var1, "parameters");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setValueParameters(List<? extends ValueParameterDescriptor> var1) {
            Intrinsics.checkNotNullParameter(var1, "parameters");
            return (FunctionDescriptor.CopyBuilder)this;
         }

         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setVisibility(DescriptorVisibility var1) {
            Intrinsics.checkNotNullParameter(var1, "visibility");
            return (FunctionDescriptor.CopyBuilder)this;
         }
      });
   }

   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var1, "overriddenDescriptors");
   }
}
