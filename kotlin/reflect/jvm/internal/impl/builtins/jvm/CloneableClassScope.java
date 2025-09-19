package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class CloneableClassScope extends GivenFunctionsMemberScope {
   private static final Name CLONE_NAME;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   static {
      Name var0 = Name.identifier("clone");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"clone\")");
      CLONE_NAME = var0;
   }

   public CloneableClassScope(StorageManager var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingClass");
      super(var1, var2);
   }

   protected List<FunctionDescriptor> computeDeclaredFunctions() {
      SimpleFunctionDescriptorImpl var1 = SimpleFunctionDescriptorImpl.create((DeclarationDescriptor)this.getContainingClass(), Annotations.Companion.getEMPTY(), CLONE_NAME, CallableMemberDescriptor.Kind.DECLARATION, SourceElement.NO_SOURCE);
      var1.initialize((ReceiverParameterDescriptor)null, this.getContainingClass().getThisAsReceiverParameter(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), (KotlinType)DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)this.getContainingClass()).getAnyType(), Modality.OPEN, DescriptorVisibilities.PROTECTED);
      return CollectionsKt.listOf(var1);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Name getCLONE_NAME() {
         return CloneableClassScope.CLONE_NAME;
      }
   }
}
