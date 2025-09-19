package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class DeserializedTypeAliasDescriptor extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor {
   private Collection<? extends TypeAliasConstructorDescriptor> constructors;
   private final DeserializedContainerSource containerSource;
   private SimpleType defaultTypeImpl;
   private SimpleType expandedType;
   private final NameResolver nameResolver;
   private final ProtoBuf.TypeAlias proto;
   private final StorageManager storageManager;
   private List<? extends TypeParameterDescriptor> typeConstructorParameters;
   private final TypeTable typeTable;
   private SimpleType underlyingType;
   private final VersionRequirementTable versionRequirementTable;

   public DeserializedTypeAliasDescriptor(StorageManager var1, DeclarationDescriptor var2, Annotations var3, Name var4, DescriptorVisibility var5, ProtoBuf.TypeAlias var6, NameResolver var7, TypeTable var8, VersionRequirementTable var9, DeserializedContainerSource var10) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "annotations");
      Intrinsics.checkNotNullParameter(var4, "name");
      Intrinsics.checkNotNullParameter(var5, "visibility");
      Intrinsics.checkNotNullParameter(var6, "proto");
      Intrinsics.checkNotNullParameter(var7, "nameResolver");
      Intrinsics.checkNotNullParameter(var8, "typeTable");
      Intrinsics.checkNotNullParameter(var9, "versionRequirementTable");
      SourceElement var11 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var11, "NO_SOURCE");
      super(var2, var3, var4, var11, var5);
      this.storageManager = var1;
      this.proto = var6;
      this.nameResolver = var7;
      this.typeTable = var8;
      this.versionRequirementTable = var9;
      this.containerSource = var10;
   }

   public ClassDescriptor getClassDescriptor() {
      boolean var1 = KotlinTypeKt.isError((KotlinType)this.getExpandedType());
      ClassDescriptor var2 = null;
      if (!var1) {
         ClassifierDescriptor var3 = this.getExpandedType().getConstructor().getDeclarationDescriptor();
         if (var3 instanceof ClassDescriptor) {
            var2 = (ClassDescriptor)var3;
         }
      }

      return var2;
   }

   public DeserializedContainerSource getContainerSource() {
      return this.containerSource;
   }

   public SimpleType getDefaultType() {
      SimpleType var2 = this.defaultTypeImpl;
      SimpleType var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("defaultTypeImpl");
         var1 = null;
      }

      return var1;
   }

   public SimpleType getExpandedType() {
      SimpleType var1 = this.expandedType;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("expandedType");
         return null;
      }
   }

   public NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public ProtoBuf.TypeAlias getProto() {
      return this.proto;
   }

   protected StorageManager getStorageManager() {
      return this.storageManager;
   }

   protected List<TypeParameterDescriptor> getTypeConstructorTypeParameters() {
      List var2 = this.typeConstructorParameters;
      List var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("typeConstructorParameters");
         var1 = null;
      }

      return var1;
   }

   public TypeTable getTypeTable() {
      return this.typeTable;
   }

   public SimpleType getUnderlyingType() {
      SimpleType var1 = this.underlyingType;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("underlyingType");
         return null;
      }
   }

   public VersionRequirementTable getVersionRequirementTable() {
      return this.versionRequirementTable;
   }

   public final void initialize(List<? extends TypeParameterDescriptor> var1, SimpleType var2, SimpleType var3) {
      Intrinsics.checkNotNullParameter(var1, "declaredTypeParameters");
      Intrinsics.checkNotNullParameter(var2, "underlyingType");
      Intrinsics.checkNotNullParameter(var3, "expandedType");
      this.initialize(var1);
      this.underlyingType = var2;
      this.expandedType = var3;
      this.typeConstructorParameters = TypeParameterUtilsKt.computeConstructorTypeParameters((ClassifierDescriptorWithTypeParameters)this);
      this.defaultTypeImpl = this.computeDefaultType();
      this.constructors = this.getTypeAliasConstructors();
   }

   public TypeAliasDescriptor substitute(TypeSubstitutor var1) {
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      if (var1.isEmpty()) {
         return (TypeAliasDescriptor)this;
      } else {
         StorageManager var2 = this.getStorageManager();
         DeclarationDescriptor var4 = this.getContainingDeclaration();
         Intrinsics.checkNotNullExpressionValue(var4, "containingDeclaration");
         Annotations var3 = this.getAnnotations();
         Intrinsics.checkNotNullExpressionValue(var3, "annotations");
         Name var5 = this.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "name");
         DeserializedTypeAliasDescriptor var8 = new DeserializedTypeAliasDescriptor(var2, var4, var3, var5, this.getVisibility(), this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource());
         List var7 = this.getDeclaredTypeParameters();
         KotlinType var9 = var1.safeSubstitute((KotlinType)this.getUnderlyingType(), Variance.INVARIANT);
         Intrinsics.checkNotNullExpressionValue(var9, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
         SimpleType var10 = TypeSubstitutionKt.asSimpleType(var9);
         KotlinType var6 = var1.safeSubstitute((KotlinType)this.getExpandedType(), Variance.INVARIANT);
         Intrinsics.checkNotNullExpressionValue(var6, "substitutor.safeSubstitu…Type, Variance.INVARIANT)");
         var8.initialize(var7, var10, TypeSubstitutionKt.asSimpleType(var6));
         return (TypeAliasDescriptor)var8;
      }
   }
}
