package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class DeserializedClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements DeserializedCallableMemberDescriptor {
   private final DeserializedContainerSource containerSource;
   private final NameResolver nameResolver;
   private final ProtoBuf.Constructor proto;
   private final TypeTable typeTable;
   private final VersionRequirementTable versionRequirementTable;

   public DeserializedClassConstructorDescriptor(ClassDescriptor var1, ConstructorDescriptor var2, Annotations var3, boolean var4, CallableMemberDescriptor.Kind var5, ProtoBuf.Constructor var6, NameResolver var7, TypeTable var8, VersionRequirementTable var9, DeserializedContainerSource var10, SourceElement var11) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "annotations");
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
   public DeserializedClassConstructorDescriptor(ClassDescriptor var1, ConstructorDescriptor var2, Annotations var3, boolean var4, CallableMemberDescriptor.Kind var5, ProtoBuf.Constructor var6, NameResolver var7, TypeTable var8, VersionRequirementTable var9, DeserializedContainerSource var10, SourceElement var11, int var12, DefaultConstructorMarker var13) {
      if ((var12 & 1024) != 0) {
         var11 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   protected DeserializedClassConstructorDescriptor createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      DeserializedClassConstructorDescriptor var7 = new DeserializedClassConstructorDescriptor((ClassDescriptor)var1, (ConstructorDescriptor)var2, var5, this.isPrimary, var3, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource(), var6);
      var7.setHasStableParameterNames(this.hasStableParameterNames());
      return var7;
   }

   public DeserializedContainerSource getContainerSource() {
      return this.containerSource;
   }

   public NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public ProtoBuf.Constructor getProto() {
      return this.proto;
   }

   public TypeTable getTypeTable() {
      return this.typeTable;
   }

   public VersionRequirementTable getVersionRequirementTable() {
      return this.versionRequirementTable;
   }

   public boolean isExternal() {
      return false;
   }

   public boolean isInline() {
      return false;
   }

   public boolean isSuspend() {
      return false;
   }

   public boolean isTailrec() {
      return false;
   }
}
