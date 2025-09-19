package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class DeserializedSimpleFunctionDescriptor extends SimpleFunctionDescriptorImpl implements DeserializedCallableMemberDescriptor {
   private final DeserializedContainerSource containerSource;
   private final NameResolver nameResolver;
   private final ProtoBuf.Function proto;
   private final TypeTable typeTable;
   private final VersionRequirementTable versionRequirementTable;

   public DeserializedSimpleFunctionDescriptor(DeclarationDescriptor var1, SimpleFunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, ProtoBuf.Function var6, NameResolver var7, TypeTable var8, VersionRequirementTable var9, DeserializedContainerSource var10, SourceElement var11) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "annotations");
      Intrinsics.checkNotNullParameter(var4, "name");
      Intrinsics.checkNotNullParameter(var5, "kind");
      Intrinsics.checkNotNullParameter(var6, "proto");
      Intrinsics.checkNotNullParameter(var7, "nameResolver");
      Intrinsics.checkNotNullParameter(var8, "typeTable");
      Intrinsics.checkNotNullParameter(var9, "versionRequirementTable");
      if (var11 == null) {
         var11 = SourceElement.NO_SOURCE;
      }

      super(var1, var2, var3, var4, var5, var11);
      this.proto = var6;
      this.nameResolver = var7;
      this.typeTable = var8;
      this.versionRequirementTable = var9;
      this.containerSource = var10;
   }

   // $FF: synthetic method
   public DeserializedSimpleFunctionDescriptor(DeclarationDescriptor var1, SimpleFunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, ProtoBuf.Function var6, NameResolver var7, TypeTable var8, VersionRequirementTable var9, DeserializedContainerSource var10, SourceElement var11, int var12, DefaultConstructorMarker var13) {
      if ((var12 & 1024) != 0) {
         var11 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   protected FunctionDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      SimpleFunctionDescriptor var7 = (SimpleFunctionDescriptor)var2;
      Name var9;
      if (var4 == null) {
         var9 = this.getName();
         Intrinsics.checkNotNullExpressionValue(var9, "name");
      } else {
         var9 = var4;
      }

      DeserializedSimpleFunctionDescriptor var8 = new DeserializedSimpleFunctionDescriptor(var1, var7, var5, var9, var3, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource(), var6);
      var8.setHasStableParameterNames(this.hasStableParameterNames());
      return (FunctionDescriptorImpl)var8;
   }

   public DeserializedContainerSource getContainerSource() {
      return this.containerSource;
   }

   public NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public ProtoBuf.Function getProto() {
      return this.proto;
   }

   public TypeTable getTypeTable() {
      return this.typeTable;
   }

   public VersionRequirementTable getVersionRequirementTable() {
      return this.versionRequirementTable;
   }
}
