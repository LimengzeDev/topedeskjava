package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public interface FunctionDescriptor extends CallableMemberDescriptor {
   DeclarationDescriptor getContainingDeclaration();

   FunctionDescriptor getInitialSignatureDescriptor();

   FunctionDescriptor getOriginal();

   Collection<? extends FunctionDescriptor> getOverriddenDescriptors();

   boolean isHiddenForResolutionEverywhereBesideSupercalls();

   boolean isHiddenToOvercomeSignatureClash();

   boolean isInfix();

   boolean isInline();

   boolean isOperator();

   boolean isSuspend();

   boolean isTailrec();

   CopyBuilder<? extends FunctionDescriptor> newCopyBuilder();

   FunctionDescriptor substitute(TypeSubstitutor var1);

   public interface CopyBuilder<D extends FunctionDescriptor> {
      D build();

      <V> CopyBuilder<D> putUserData(CallableDescriptor.UserDataKey<V> var1, V var2);

      CopyBuilder<D> setAdditionalAnnotations(Annotations var1);

      CopyBuilder<D> setCopyOverrides(boolean var1);

      CopyBuilder<D> setDispatchReceiverParameter(ReceiverParameterDescriptor var1);

      CopyBuilder<D> setDropOriginalInContainingParts();

      CopyBuilder<D> setExtensionReceiverParameter(ReceiverParameterDescriptor var1);

      CopyBuilder<D> setHiddenForResolutionEverywhereBesideSupercalls();

      CopyBuilder<D> setHiddenToOvercomeSignatureClash();

      CopyBuilder<D> setKind(CallableMemberDescriptor.Kind var1);

      CopyBuilder<D> setModality(Modality var1);

      CopyBuilder<D> setName(Name var1);

      CopyBuilder<D> setOriginal(CallableMemberDescriptor var1);

      CopyBuilder<D> setOwner(DeclarationDescriptor var1);

      CopyBuilder<D> setPreserveSourceElement();

      CopyBuilder<D> setReturnType(KotlinType var1);

      CopyBuilder<D> setSignatureChange();

      CopyBuilder<D> setSubstitution(TypeSubstitution var1);

      CopyBuilder<D> setTypeParameters(List<TypeParameterDescriptor> var1);

      CopyBuilder<D> setValueParameters(List<ValueParameterDescriptor> var1);

      CopyBuilder<D> setVisibility(DescriptorVisibility var1);
   }
}
