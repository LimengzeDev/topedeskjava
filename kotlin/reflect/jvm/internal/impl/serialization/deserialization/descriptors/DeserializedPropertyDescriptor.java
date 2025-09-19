package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class DeserializedPropertyDescriptor extends PropertyDescriptorImpl implements DeserializedCallableMemberDescriptor {
   private final DeserializedContainerSource containerSource;
   private final NameResolver nameResolver;
   private final ProtoBuf.Property proto;
   private final TypeTable typeTable;
   private final VersionRequirementTable versionRequirementTable;

   public DeserializedPropertyDescriptor(DeclarationDescriptor var1, PropertyDescriptor var2, Annotations var3, Modality var4, DescriptorVisibility var5, boolean var6, Name var7, CallableMemberDescriptor.Kind var8, boolean var9, boolean var10, boolean var11, boolean var12, boolean var13, ProtoBuf.Property var14, NameResolver var15, TypeTable var16, VersionRequirementTable var17, DeserializedContainerSource var18) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "annotations");
      Intrinsics.checkNotNullParameter(var4, "modality");
      Intrinsics.checkNotNullParameter(var5, "visibility");
      Intrinsics.checkNotNullParameter(var7, "name");
      Intrinsics.checkNotNullParameter(var8, "kind");
      Intrinsics.checkNotNullParameter(var14, "proto");
      Intrinsics.checkNotNullParameter(var15, "nameResolver");
      Intrinsics.checkNotNullParameter(var16, "typeTable");
      Intrinsics.checkNotNullParameter(var17, "versionRequirementTable");
      super(var1, var2, var3, var4, var5, var6, var7, var8, SourceElement.NO_SOURCE, var9, var10, var13, false, var11, var12);
      this.proto = var14;
      this.nameResolver = var15;
      this.typeTable = var16;
      this.versionRequirementTable = var17;
      this.containerSource = var18;
   }

   protected PropertyDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, PropertyDescriptor var4, CallableMemberDescriptor.Kind var5, Name var6, SourceElement var7) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var2, "newModality");
      Intrinsics.checkNotNullParameter(var3, "newVisibility");
      Intrinsics.checkNotNullParameter(var5, "kind");
      Intrinsics.checkNotNullParameter(var6, "newName");
      Intrinsics.checkNotNullParameter(var7, "source");
      return (PropertyDescriptorImpl)(new DeserializedPropertyDescriptor(var1, var4, this.getAnnotations(), var2, var3, this.isVar(), var6, var5, this.isLateInit(), this.isConst(), this.isExternal(), this.isDelegated(), this.isExpect(), this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource()));
   }

   public DeserializedContainerSource getContainerSource() {
      return this.containerSource;
   }

   public NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public ProtoBuf.Property getProto() {
      return this.proto;
   }

   public TypeTable getTypeTable() {
      return this.typeTable;
   }

   public VersionRequirementTable getVersionRequirementTable() {
      return this.versionRequirementTable;
   }

   public boolean isExternal() {
      Boolean var1 = Flags.IS_EXTERNAL_PROPERTY.get(this.getProto().getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_EXTERNAL_PROPERTY.get(proto.flags)");
      return var1;
   }
}
