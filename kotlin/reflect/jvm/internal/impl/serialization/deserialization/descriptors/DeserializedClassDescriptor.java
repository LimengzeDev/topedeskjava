package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDeclarationsFromSupertypeConflictDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlagsUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeserializedDescriptor {
   private final Annotations annotations;
   private final DeserializationContext c;
   private final ClassId classId;
   private final ProtoBuf.Class classProto;
   private final NullableLazyValue<ClassDescriptor> companionObjectDescriptor;
   private final NotNullLazyValue<Collection<ClassConstructorDescriptor>> constructors;
   private final DeclarationDescriptor containingDeclaration;
   private final EnumEntryClassDescriptors enumEntries;
   private final ClassKind kind;
   private final ScopesHolderForClass<DeserializedClassMemberScope> memberScopeHolder;
   private final BinaryVersion metadataVersion;
   private final Modality modality;
   private final NullableLazyValue<ClassConstructorDescriptor> primaryConstructor;
   private final NotNullLazyValue<Collection<ClassDescriptor>> sealedSubclasses;
   private final SourceElement sourceElement;
   private final MemberScopeImpl staticScope;
   private final ProtoContainer.Class thisAsProtoContainer;
   private final DeserializedClassTypeConstructor typeConstructor;
   private final NullableLazyValue<ValueClassRepresentation<SimpleType>> valueClassRepresentation;
   private final DescriptorVisibility visibility;

   public DeserializedClassDescriptor(DeserializationContext var1, ProtoBuf.Class var2, NameResolver var3, BinaryVersion var4, SourceElement var5) {
      Intrinsics.checkNotNullParameter(var1, "outerContext");
      Intrinsics.checkNotNullParameter(var2, "classProto");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Intrinsics.checkNotNullParameter(var4, "metadataVersion");
      Intrinsics.checkNotNullParameter(var5, "sourceElement");
      super(var1.getStorageManager(), NameResolverUtilKt.getClassId(var3, var2.getFqName()).getShortClassName());
      this.classProto = var2;
      this.metadataVersion = var4;
      this.sourceElement = var5;
      this.classId = NameResolverUtilKt.getClassId(var3, var2.getFqName());
      this.modality = ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality)Flags.MODALITY.get(var2.getFlags()));
      this.visibility = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var2.getFlags()));
      ClassKind var7 = ProtoEnumFlags.INSTANCE.classKind((ProtoBuf.Class.Kind)Flags.CLASS_KIND.get(var2.getFlags()));
      this.kind = var7;
      DeclarationDescriptor var6 = (DeclarationDescriptor)this;
      List var8 = var2.getTypeParameterList();
      Intrinsics.checkNotNullExpressionValue(var8, "classProto.typeParameterList");
      ProtoBuf.TypeTable var9 = var2.getTypeTable();
      Intrinsics.checkNotNullExpressionValue(var9, "classProto.typeTable");
      TypeTable var10 = new TypeTable(var9);
      VersionRequirementTable.Companion var22 = VersionRequirementTable.Companion;
      ProtoBuf.VersionRequirementTable var11 = var2.getVersionRequirementTable();
      Intrinsics.checkNotNullExpressionValue(var11, "classProto.versionRequirementTable");
      DeserializationContext var19 = var1.childContext(var6, var8, var3, var10, var22.create(var11), var4);
      this.c = var19;
      Object var15;
      if (var7 == ClassKind.ENUM_CLASS) {
         var15 = new StaticScopeForKotlinEnum(var19.getStorageManager(), (ClassDescriptor)this);
      } else {
         var15 = MemberScope.Empty.INSTANCE;
      }

      this.staticScope = (MemberScopeImpl)var15;
      this.typeConstructor = new DeserializedClassTypeConstructor(this);
      this.memberScopeHolder = ScopesHolderForClass.Companion.create((ClassDescriptor)this, var19.getStorageManager(), var19.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner(), (Function1)(new Function1<KotlinTypeRefiner, DeserializedClassMemberScope>(this) {
         public final String getName() {
            return "<init>";
         }

         public final KDeclarationContainer getOwner() {
            return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(DeserializedClassMemberScope.class);
         }

         public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
         }

         public final DeserializedClassMemberScope invoke(KotlinTypeRefiner var1) {
            Intrinsics.checkNotNullParameter(var1, "p0");
            return (DeserializedClassDescriptor)this.receiver.new DeserializedClassMemberScope((DeserializedClassDescriptor)this.receiver, var1);
         }
      }));
      ClassKind var16 = ClassKind.ENUM_CLASS;
      var4 = null;
      EnumEntryClassDescriptors var17;
      if (var7 == var16) {
         var17 = new EnumEntryClassDescriptors(this);
      } else {
         var17 = null;
      }

      this.enumEntries = var17;
      DeclarationDescriptor var12 = var1.getContainingDeclaration();
      this.containingDeclaration = var12;
      this.primaryConstructor = var19.getStorageManager().createNullableLazyValue((Function0)(new Function0<ClassConstructorDescriptor>(this) {
         final DeserializedClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final ClassConstructorDescriptor invoke() {
            return this.this$0.computePrimaryConstructor();
         }
      }));
      this.constructors = var19.getStorageManager().createLazyValue((Function0)(new Function0<Collection<? extends ClassConstructorDescriptor>>(this) {
         final DeserializedClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final Collection<ClassConstructorDescriptor> invoke() {
            return this.this$0.computeConstructors();
         }
      }));
      this.companionObjectDescriptor = var19.getStorageManager().createNullableLazyValue((Function0)(new Function0<ClassDescriptor>(this) {
         final DeserializedClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final ClassDescriptor invoke() {
            return this.this$0.computeCompanionObjectDescriptor();
         }
      }));
      this.sealedSubclasses = var19.getStorageManager().createLazyValue((Function0)(new Function0<Collection<? extends ClassDescriptor>>(this) {
         final DeserializedClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final Collection<ClassDescriptor> invoke() {
            return this.this$0.computeSubclassesForSealedClass();
         }
      }));
      this.valueClassRepresentation = var19.getStorageManager().createNullableLazyValue((Function0)(new Function0<ValueClassRepresentation<SimpleType>>(this) {
         final DeserializedClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final ValueClassRepresentation<SimpleType> invoke() {
            return this.this$0.computeValueClassRepresentation();
         }
      }));
      NameResolver var20 = var19.getNameResolver();
      TypeTable var21 = var19.getTypeTable();
      DeserializedClassDescriptor var13;
      if (var12 instanceof DeserializedClassDescriptor) {
         var13 = (DeserializedClassDescriptor)var12;
      } else {
         var13 = null;
      }

      ProtoContainer.Class var18 = var4;
      if (var13 != null) {
         var18 = var13.thisAsProtoContainer;
      }

      this.thisAsProtoContainer = new ProtoContainer.Class(var2, var20, var21, var5, var18);
      Annotations var14;
      if (!Flags.HAS_ANNOTATIONS.get(var2.getFlags())) {
         var14 = Annotations.Companion.getEMPTY();
      } else {
         var14 = (Annotations)(new NonEmptyDeserializedAnnotations(var19.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this) {
            final DeserializedClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final List<AnnotationDescriptor> invoke() {
               return CollectionsKt.toList((Iterable)this.this$0.getC().getComponents().getAnnotationAndConstantLoader().loadClassAnnotations(this.this$0.getThisAsProtoContainer$deserialization()));
            }
         })));
      }

      this.annotations = var14;
   }

   private final ClassDescriptor computeCompanionObjectDescriptor() {
      boolean var1 = this.classProto.hasCompanionObjectName();
      ClassDescriptor var2 = null;
      if (!var1) {
         return null;
      } else {
         Name var3 = NameResolverUtilKt.getName(this.c.getNameResolver(), this.classProto.getCompanionObjectName());
         ClassifierDescriptor var4 = this.getMemberScope().getContributedClassifier(var3, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
         if (var4 instanceof ClassDescriptor) {
            var2 = (ClassDescriptor)var4;
         }

         return var2;
      }
   }

   private final Collection<ClassConstructorDescriptor> computeConstructors() {
      return (Collection)CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)this.computeSecondaryConstructors(), (Iterable)CollectionsKt.listOfNotNull(this.getUnsubstitutedPrimaryConstructor())), (Iterable)this.c.getComponents().getAdditionalClassPartsProvider().getConstructors((ClassDescriptor)this));
   }

   private final InlineClassRepresentation<SimpleType> computeInlineClassRepresentation() {
      boolean var3 = this.isInline();
      Object var6 = null;
      if (!var3 && !this.isValue()) {
         return null;
      } else if (this.isValue() && !this.classProto.hasInlineClassUnderlyingPropertyName() && !this.classProto.hasInlineClassUnderlyingType() && !this.classProto.hasInlineClassUnderlyingTypeId() && this.classProto.getMultiFieldValueClassUnderlyingNameCount() > 0) {
         return null;
      } else {
         Name var5;
         StringBuilder var17;
         if (this.classProto.hasInlineClassUnderlyingPropertyName()) {
            var5 = NameResolverUtilKt.getName(this.c.getNameResolver(), this.classProto.getInlineClassUnderlyingPropertyName());
         } else {
            if (this.metadataVersion.isAtLeast(1, 5, 1)) {
               var17 = new StringBuilder();
               var17.append("Inline class has no underlying property name in metadata: ");
               var17.append(this);
               throw new IllegalStateException(var17.toString().toString());
            }

            ClassConstructorDescriptor var4 = this.getUnsubstitutedPrimaryConstructor();
            if (var4 == null) {
               var17 = new StringBuilder();
               var17.append("Inline class has no primary constructor: ");
               var17.append(this);
               throw new IllegalStateException(var17.toString().toString());
            }

            List var9 = var4.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var9, "constructor.valueParameters");
            var5 = ((ValueParameterDescriptor)CollectionsKt.first(var9)).getName();
            Intrinsics.checkNotNullExpressionValue(var5, "{\n                // Bef…irst().name\n            }");
         }

         ProtoBuf.Type var10 = ProtoTypeTableUtilKt.inlineClassUnderlyingType(this.classProto, this.c.getTypeTable());
         SimpleType var11;
         if (var10 != null) {
            SimpleType var7 = TypeDeserializer.simpleType$default(this.c.getTypeDeserializer(), var10, false, 2, (Object)null);
            var11 = var7;
            if (var7 != null) {
               return new InlineClassRepresentation(var5, (SimpleTypeMarker)var11);
            }
         }

         DeserializedClassDescriptor var12 = (DeserializedClassDescriptor)this;
         Iterator var8 = ((Iterable)this.getMemberScope().getContributedVariables(var5, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION)).iterator();
         Object var13 = null;
         boolean var1 = false;

         label61: {
            while(var8.hasNext()) {
               Object var14 = var8.next();
               boolean var2;
               if (((PropertyDescriptor)var14).getExtensionReceiverParameter() == null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  if (var1) {
                     var13 = var6;
                     break label61;
                  }

                  var13 = var14;
                  var1 = true;
               }
            }

            if (!var1) {
               var13 = var6;
            }
         }

         PropertyDescriptor var15 = (PropertyDescriptor)var13;
         if (var15 == null) {
            var17 = new StringBuilder();
            var17.append("Value class has no underlying property: ");
            var17.append(this);
            throw new IllegalStateException(var17.toString().toString());
         } else {
            KotlinType var16 = var15.getType();
            Intrinsics.checkNotNull(var16, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            var11 = (SimpleType)var16;
            return new InlineClassRepresentation(var5, (SimpleTypeMarker)var11);
         }
      }
   }

   private final MultiFieldValueClassRepresentation<SimpleType> computeMultiFieldValueClassRepresentation() {
      List var1 = this.classProto.getMultiFieldValueClassUnderlyingNameList();
      Intrinsics.checkNotNullExpressionValue(var1, "classProto.multiFieldValueClassUnderlyingNameList");
      Iterable var2 = (Iterable)var1;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var7 = var2.iterator();

      Integer var3;
      while(var7.hasNext()) {
         var3 = (Integer)var7.next();
         NameResolver var4 = this.c.getNameResolver();
         Intrinsics.checkNotNullExpressionValue(var3, "it");
         var6.add(NameResolverUtilKt.getName(var4, var3));
      }

      var1 = (List)var6;
      if (!(((Collection)var1).isEmpty() ^ true)) {
         var1 = null;
      }

      if (var1 == null) {
         return null;
      } else {
         StringBuilder var9;
         if (!this.isValue()) {
            var9 = new StringBuilder();
            var9.append("Not a value class: ");
            var9.append(this);
            throw new IllegalArgumentException(var9.toString().toString());
         } else {
            Pair var8 = TuplesKt.to(this.classProto.getMultiFieldValueClassUnderlyingTypeIdCount(), this.classProto.getMultiFieldValueClassUnderlyingTypeCount());
            Iterator var5;
            List var10;
            Iterable var11;
            Collection var12;
            if (Intrinsics.areEqual(var8, TuplesKt.to(var1.size(), 0))) {
               var10 = this.classProto.getMultiFieldValueClassUnderlyingTypeIdList();
               Intrinsics.checkNotNullExpressionValue(var10, "classProto.multiFieldVal…ClassUnderlyingTypeIdList");
               var11 = (Iterable)var10;
               var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
               var5 = var11.iterator();

               while(var5.hasNext()) {
                  var3 = (Integer)var5.next();
                  TypeTable var13 = this.c.getTypeTable();
                  Intrinsics.checkNotNullExpressionValue(var3, "it");
                  var12.add(var13.get(var3));
               }

               var10 = (List)var12;
            } else {
               if (!Intrinsics.areEqual(var8, TuplesKt.to(0, var1.size()))) {
                  var9 = new StringBuilder();
                  var9.append("Illegal multi-field value class representation: ");
                  var9.append(this);
                  throw new IllegalStateException(var9.toString().toString());
               }

               var10 = this.classProto.getMultiFieldValueClassUnderlyingTypeList();
            }

            Intrinsics.checkNotNullExpressionValue(var10, "when (typeIdCount to typ…tation: $this\")\n        }");
            var11 = (Iterable)var10;
            var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            var5 = var11.iterator();

            while(var5.hasNext()) {
               ProtoBuf.Type var15 = (ProtoBuf.Type)var5.next();
               TypeDeserializer var14 = this.c.getTypeDeserializer();
               Intrinsics.checkNotNullExpressionValue(var15, "it");
               var12.add(TypeDeserializer.simpleType$default(var14, var15, false, 2, (Object)null));
            }

            var10 = (List)var12;
            return new MultiFieldValueClassRepresentation(CollectionsKt.zip((Iterable)var1, (Iterable)var10));
         }
      }
   }

   private final ClassConstructorDescriptor computePrimaryConstructor() {
      if (this.kind.isSingleton()) {
         ClassConstructorDescriptorImpl var8 = DescriptorFactory.createPrimaryConstructorForObject((ClassDescriptor)this, SourceElement.NO_SOURCE);
         var8.setReturnType((KotlinType)this.getDefaultType());
         return (ClassConstructorDescriptor)var8;
      } else {
         List var2 = this.classProto.getConstructorList();
         Intrinsics.checkNotNullExpressionValue(var2, "classProto.constructorList");
         Iterator var5 = ((Iterable)var2).iterator();

         Object var3;
         ProtoBuf.Constructor var4;
         Object var6;
         do {
            boolean var1 = var5.hasNext();
            var3 = null;
            if (!var1) {
               var6 = null;
               break;
            }

            var6 = var5.next();
            var4 = (ProtoBuf.Constructor)var6;
         } while(!(Flags.IS_SECONDARY.get(var4.getFlags()) ^ true));

         var4 = (ProtoBuf.Constructor)var6;
         ClassConstructorDescriptor var7 = (ClassConstructorDescriptor)var3;
         if (var4 != null) {
            var7 = this.c.getMemberDeserializer().loadConstructor(var4, true);
         }

         return var7;
      }
   }

   private final List<ClassConstructorDescriptor> computeSecondaryConstructors() {
      List var1 = this.classProto.getConstructorList();
      Intrinsics.checkNotNullExpressionValue(var1, "classProto.constructorList");
      Iterable var2 = (Iterable)var1;
      Collection var5 = (Collection)(new ArrayList());
      Iterator var6 = var2.iterator();

      while(var6.hasNext()) {
         Object var3 = var6.next();
         ProtoBuf.Constructor var4 = (ProtoBuf.Constructor)var3;
         Boolean var9 = Flags.IS_SECONDARY.get(var4.getFlags());
         Intrinsics.checkNotNullExpressionValue(var9, "IS_SECONDARY.get(it.flags)");
         if (var9) {
            var5.add(var3);
         }
      }

      var2 = (Iterable)((List)var5);
      var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var8 = var2.iterator();

      while(var8.hasNext()) {
         ProtoBuf.Constructor var7 = (ProtoBuf.Constructor)var8.next();
         MemberDeserializer var10 = this.c.getMemberDeserializer();
         Intrinsics.checkNotNullExpressionValue(var7, "it");
         var5.add(var10.loadConstructor(var7, false));
      }

      return (List)var5;
   }

   private final Collection<ClassDescriptor> computeSubclassesForSealedClass() {
      if (this.modality != Modality.SEALED) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         List var1 = this.classProto.getSealedSubclassFqNameList();
         Intrinsics.checkNotNullExpressionValue(var1, "fqNames");
         if (((Collection)var1).isEmpty() ^ true) {
            Iterable var2 = (Iterable)var1;
            Collection var6 = (Collection)(new ArrayList());
            Iterator var7 = var2.iterator();

            while(var7.hasNext()) {
               Integer var3 = (Integer)var7.next();
               DeserializationComponents var4 = this.c.getComponents();
               NameResolver var5 = this.c.getNameResolver();
               Intrinsics.checkNotNullExpressionValue(var3, "index");
               ClassDescriptor var8 = var4.deserializeClass(NameResolverUtilKt.getClassId(var5, var3));
               if (var8 != null) {
                  var6.add(var8);
               }
            }

            return (Collection)((List)var6);
         } else {
            return CliSealedClassInheritorsProvider.INSTANCE.computeSealedSubclasses((ClassDescriptor)this, false);
         }
      }
   }

   private final ValueClassRepresentation<SimpleType> computeValueClassRepresentation() {
      InlineClassRepresentation var2 = this.computeInlineClassRepresentation();
      MultiFieldValueClassRepresentation var1 = this.computeMultiFieldValueClassRepresentation();
      StringBuilder var4;
      if (var2 != null && var1 != null) {
         var4 = new StringBuilder();
         var4.append("Class cannot have both inline class representation and multi field class representation: ");
         var4.append(this);
         throw new IllegalArgumentException(var4.toString());
      } else if ((this.isValue() || this.isInline()) && var2 == null && var1 == null) {
         var4 = new StringBuilder();
         var4.append("Value class has no value class representation: ");
         var4.append(this);
         throw new IllegalArgumentException(var4.toString());
      } else {
         ValueClassRepresentation var3;
         if (var2 != null) {
            var3 = (ValueClassRepresentation)var2;
         } else {
            var3 = (ValueClassRepresentation)var1;
         }

         return var3;
      }
   }

   private final DeserializedClassMemberScope getMemberScope() {
      return (DeserializedClassMemberScope)this.memberScopeHolder.getScope(this.c.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner());
   }

   public Annotations getAnnotations() {
      return this.annotations;
   }

   public final DeserializationContext getC() {
      return this.c;
   }

   public final ProtoBuf.Class getClassProto() {
      return this.classProto;
   }

   public ClassDescriptor getCompanionObjectDescriptor() {
      return (ClassDescriptor)this.companionObjectDescriptor.invoke();
   }

   public Collection<ClassConstructorDescriptor> getConstructors() {
      return (Collection)this.constructors.invoke();
   }

   public DeclarationDescriptor getContainingDeclaration() {
      return this.containingDeclaration;
   }

   public List<ReceiverParameterDescriptor> getContextReceivers() {
      List var1 = this.classProto.getContextReceiverTypeList();
      Intrinsics.checkNotNullExpressionValue(var1, "classProto.contextReceiverTypeList");
      Iterable var2 = (Iterable)var1;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var6 = var2.iterator();

      while(var6.hasNext()) {
         ProtoBuf.Type var3 = (ProtoBuf.Type)var6.next();
         TypeDeserializer var4 = this.c.getTypeDeserializer();
         Intrinsics.checkNotNullExpressionValue(var3, "it");
         KotlinType var7 = var4.type(var3);
         var5.add(new ReceiverParameterDescriptorImpl((DeclarationDescriptor)this.getThisAsReceiverParameter(), (ReceiverValue)(new ContextClassReceiver((ClassDescriptor)this, var7, (ReceiverValue)null)), Annotations.Companion.getEMPTY()));
      }

      return (List)var5;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      return this.c.getTypeDeserializer().getOwnTypeParameters();
   }

   public ClassKind getKind() {
      return this.kind;
   }

   public final BinaryVersion getMetadataVersion() {
      return this.metadataVersion;
   }

   public Modality getModality() {
      return this.modality;
   }

   public Collection<ClassDescriptor> getSealedSubclasses() {
      return (Collection)this.sealedSubclasses.invoke();
   }

   public SourceElement getSource() {
      return this.sourceElement;
   }

   public MemberScopeImpl getStaticScope() {
      return this.staticScope;
   }

   public final ProtoContainer.Class getThisAsProtoContainer$deserialization() {
      return this.thisAsProtoContainer;
   }

   public TypeConstructor getTypeConstructor() {
      return (TypeConstructor)this.typeConstructor;
   }

   protected MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this.memberScopeHolder.getScope(var1);
   }

   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return (ClassConstructorDescriptor)this.primaryConstructor.invoke();
   }

   public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
      return (ValueClassRepresentation)this.valueClassRepresentation.invoke();
   }

   public DescriptorVisibility getVisibility() {
      return this.visibility;
   }

   public final boolean hasNestedClass$deserialization(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.getMemberScope().getClassNames$deserialization().contains(var1);
   }

   public boolean isActual() {
      return false;
   }

   public boolean isCompanionObject() {
      boolean var1;
      if (Flags.CLASS_KIND.get(this.classProto.getFlags()) == ProtoBuf.Class.Kind.COMPANION_OBJECT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isData() {
      Boolean var1 = Flags.IS_DATA.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_DATA.get(classProto.flags)");
      return var1;
   }

   public boolean isExpect() {
      Boolean var1 = Flags.IS_EXPECT_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_EXPECT_CLASS.get(classProto.flags)");
      return var1;
   }

   public boolean isExternal() {
      Boolean var1 = Flags.IS_EXTERNAL_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_EXTERNAL_CLASS.get(classProto.flags)");
      return var1;
   }

   public boolean isFun() {
      Boolean var1 = Flags.IS_FUN_INTERFACE.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_FUN_INTERFACE.get(classProto.flags)");
      return var1;
   }

   public boolean isInline() {
      Boolean var3 = Flags.IS_VALUE_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var3, "IS_VALUE_CLASS.get(classProto.flags)");
      boolean var2 = var3;
      boolean var1 = true;
      if (!var2 || !this.metadataVersion.isAtMost(1, 4, 1)) {
         var1 = false;
      }

      return var1;
   }

   public boolean isInner() {
      Boolean var1 = Flags.IS_INNER.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_INNER.get(classProto.flags)");
      return var1;
   }

   public boolean isValue() {
      Boolean var3 = Flags.IS_VALUE_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var3, "IS_VALUE_CLASS.get(classProto.flags)");
      boolean var2 = var3;
      boolean var1 = true;
      if (!var2 || !this.metadataVersion.isAtLeast(1, 4, 2)) {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("deserialized ");
      String var1;
      if (this.isExpect()) {
         var1 = "expect ";
      } else {
         var1 = "";
      }

      var2.append(var1);
      var2.append("class ");
      var2.append(this.getName());
      return var2.toString();
   }

   private final class DeserializedClassMemberScope extends DeserializedMemberScope {
      private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
      private final KotlinTypeRefiner kotlinTypeRefiner;
      private final NotNullLazyValue<Collection<KotlinType>> refinedSupertypes;
      final DeserializedClassDescriptor this$0;

      public DeserializedClassMemberScope(DeserializedClassDescriptor var1, KotlinTypeRefiner var2) {
         Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
         this.this$0 = var1;
         DeserializationContext var6 = var1.getC();
         List var4 = var1.getClassProto().getFunctionList();
         Intrinsics.checkNotNullExpressionValue(var4, "classProto.functionList");
         List var3 = var1.getClassProto().getPropertyList();
         Intrinsics.checkNotNullExpressionValue(var3, "classProto.propertyList");
         List var5 = var1.getClassProto().getTypeAliasList();
         Intrinsics.checkNotNullExpressionValue(var5, "classProto.typeAliasList");
         List var7 = var1.getClassProto().getNestedClassNameList();
         Intrinsics.checkNotNullExpressionValue(var7, "classProto.nestedClassNameList");
         Iterable var8 = (Iterable)var7;
         NameResolver var10 = var1.getC().getNameResolver();
         Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
         Iterator var11 = var8.iterator();

         while(var11.hasNext()) {
            var9.add(NameResolverUtilKt.getName(var10, ((Number)var11.next()).intValue()));
         }

         super(var6, var4, var3, var5, (Function0)(new Function0<List<? extends Name>>((List)var9) {
            final List<Name> $it;

            {
               this.$it = var1;
            }

            public final List<Name> invoke() {
               return this.$it;
            }
         }));
         this.kotlinTypeRefiner = var2;
         this.allDescriptors = this.getC().getStorageManager().createLazyValue((Function0)(new Function0<Collection<? extends DeclarationDescriptor>>(this) {
            final DeserializedClassMemberScope this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<DeclarationDescriptor> invoke() {
               return this.this$0.computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER(), (LookupLocation)NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
            }
         }));
         this.refinedSupertypes = this.getC().getStorageManager().createLazyValue((Function0)(new Function0<Collection<? extends KotlinType>>(this) {
            final DeserializedClassMemberScope this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<KotlinType> invoke() {
               return this.this$0.kotlinTypeRefiner.refineSupertypes((ClassDescriptor)this.this$0.getClassDescriptor());
            }
         }));
      }

      private final <D extends CallableMemberDescriptor> void generateFakeOverrides(Name var1, Collection<? extends D> var2, List<D> var3) {
         ArrayList var4 = new ArrayList((Collection)var3);
         this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil().generateOverridesInFunctionGroup(var1, var2, (Collection)var4, (ClassDescriptor)this.getClassDescriptor(), (OverridingStrategy)(new NonReportingOverrideStrategy(var3) {
            final List<D> $result;

            {
               this.$result = var1;
            }

            public void addFakeOverride(CallableMemberDescriptor var1) {
               Intrinsics.checkNotNullParameter(var1, "fakeOverride");
               OverridingUtil.resolveUnknownVisibilityForMember(var1, (Function1)null);
               this.$result.add(var1);
            }

            protected void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
               Intrinsics.checkNotNullParameter(var1, "fromSuper");
               Intrinsics.checkNotNullParameter(var2, "fromCurrent");
               if (var2 instanceof FunctionDescriptorImpl) {
                  ((FunctionDescriptorImpl)var2).putInUserDataMap((CallableDescriptor.UserDataKey)DeserializedDeclarationsFromSupertypeConflictDataKey.INSTANCE, var1);
               }

            }
         }));
      }

      private final DeserializedClassDescriptor getClassDescriptor() {
         return this.this$0;
      }

      protected void addEnumEntryDescriptors(Collection<DeclarationDescriptor> var1, Function1<? super Name, Boolean> var2) {
         Intrinsics.checkNotNullParameter(var1, "result");
         Intrinsics.checkNotNullParameter(var2, "nameFilter");
         EnumEntryClassDescriptors var4 = this.getClassDescriptor().enumEntries;
         Collection var5;
         if (var4 != null) {
            var5 = var4.all();
         } else {
            var5 = null;
         }

         Collection var3 = var5;
         if (var5 == null) {
            var3 = (Collection)CollectionsKt.emptyList();
         }

         var1.addAll(var3);
      }

      protected void computeNonDeclaredFunctions(Name var1, List<SimpleFunctionDescriptor> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "functions");
         ArrayList var4 = new ArrayList();
         Iterator var3 = ((Collection)this.refinedSupertypes.invoke()).iterator();

         while(var3.hasNext()) {
            var4.addAll(((KotlinType)var3.next()).getMemberScope().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.FOR_ALREADY_TRACKED));
         }

         var2.addAll(this.getC().getComponents().getAdditionalClassPartsProvider().getFunctions(var1, (ClassDescriptor)this.this$0));
         this.generateFakeOverrides(var1, (Collection)var4, var2);
      }

      protected void computeNonDeclaredProperties(Name var1, List<PropertyDescriptor> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "descriptors");
         ArrayList var3 = new ArrayList();
         Iterator var4 = ((Collection)this.refinedSupertypes.invoke()).iterator();

         while(var4.hasNext()) {
            var3.addAll(((KotlinType)var4.next()).getMemberScope().getContributedVariables(var1, (LookupLocation)NoLookupLocation.FOR_ALREADY_TRACKED));
         }

         this.generateFakeOverrides(var1, (Collection)var3, var2);
      }

      protected ClassId createClassId(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         ClassId var2 = this.this$0.classId.createNestedClassId(var1);
         Intrinsics.checkNotNullExpressionValue(var2, "classId.createNestedClassId(name)");
         return var2;
      }

      public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         this.recordLookup(var1, var2);
         EnumEntryClassDescriptors var3 = this.getClassDescriptor().enumEntries;
         if (var3 != null) {
            ClassDescriptor var4 = var3.findEnumEntry(var1);
            if (var4 != null) {
               return (ClassifierDescriptor)var4;
            }
         }

         return super.getContributedClassifier(var1, var2);
      }

      public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
         Intrinsics.checkNotNullParameter(var1, "kindFilter");
         Intrinsics.checkNotNullParameter(var2, "nameFilter");
         return (Collection)this.allDescriptors.invoke();
      }

      public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         this.recordLookup(var1, var2);
         return super.getContributedFunctions(var1, var2);
      }

      public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         this.recordLookup(var1, var2);
         return super.getContributedVariables(var1, var2);
      }

      protected Set<Name> getNonDeclaredClassifierNames() {
         Iterable var1 = (Iterable)this.getClassDescriptor().typeConstructor.getSupertypes();
         Collection var2 = (Collection)(new LinkedHashSet());
         Iterator var3 = var1.iterator();

         Collection var4;
         while(true) {
            var4 = var2;
            if (!var3.hasNext()) {
               break;
            }

            var1 = (Iterable)((KotlinType)var3.next()).getMemberScope().getClassifierNames();
            if (var1 == null) {
               var4 = null;
               break;
            }

            CollectionsKt.addAll(var2, var1);
         }

         return (Set)var4;
      }

      protected Set<Name> getNonDeclaredFunctionNames() {
         Iterable var2 = (Iterable)this.getClassDescriptor().typeConstructor.getSupertypes();
         Collection var1 = (Collection)(new LinkedHashSet());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            CollectionsKt.addAll(var1, (Iterable)((KotlinType)var3.next()).getMemberScope().getFunctionNames());
         }

         DeserializedClassDescriptor var4 = this.this$0;
         ((LinkedHashSet)var1).addAll(this.getC().getComponents().getAdditionalClassPartsProvider().getFunctionsNames((ClassDescriptor)var4));
         return (Set)var1;
      }

      protected Set<Name> getNonDeclaredVariableNames() {
         Iterable var2 = (Iterable)this.getClassDescriptor().typeConstructor.getSupertypes();
         Collection var1 = (Collection)(new LinkedHashSet());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            CollectionsKt.addAll(var1, (Iterable)((KotlinType)var3.next()).getMemberScope().getVariableNames());
         }

         return (Set)var1;
      }

      protected boolean isDeclaredFunctionAvailable(SimpleFunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "function");
         return this.getC().getComponents().getPlatformDependentDeclarationFilter().isFunctionAvailable((ClassDescriptor)this.this$0, var1);
      }

      public void recordLookup(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         UtilsKt.record(this.getC().getComponents().getLookupTracker(), var2, (ClassDescriptor)this.getClassDescriptor(), var1);
      }
   }

   private final class DeserializedClassTypeConstructor extends AbstractClassTypeConstructor {
      private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
      final DeserializedClassDescriptor this$0;

      public DeserializedClassTypeConstructor(DeserializedClassDescriptor var1) {
         super(var1.getC().getStorageManager());
         this.this$0 = var1;
         this.parameters = var1.getC().getStorageManager().createLazyValue((Function0)(new Function0<List<? extends TypeParameterDescriptor>>(var1) {
            final DeserializedClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final List<TypeParameterDescriptor> invoke() {
               return TypeParameterUtilsKt.computeConstructorTypeParameters((ClassifierDescriptorWithTypeParameters)this.this$0);
            }
         }));
      }

      protected Collection<KotlinType> computeSupertypes() {
         Iterable var3 = (Iterable)ProtoTypeTableUtilKt.supertypes(this.this$0.getClassProto(), this.this$0.getC().getTypeTable());
         DeserializedClassDescriptor var2 = this.this$0;
         Collection var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var15 = var3.iterator();

         while(var15.hasNext()) {
            ProtoBuf.Type var4 = (ProtoBuf.Type)var15.next();
            var1.add(var2.getC().getTypeDeserializer().type(var4));
         }

         var3 = (Iterable)CollectionsKt.plus((Collection)((List)var1), (Iterable)this.this$0.getC().getComponents().getAdditionalClassPartsProvider().getSupertypes((ClassDescriptor)this.this$0));
         Collection var19 = (Collection)(new ArrayList());
         Iterator var11 = var3.iterator();

         while(var11.hasNext()) {
            ClassifierDescriptor var9 = ((KotlinType)var11.next()).getConstructor().getDeclarationDescriptor();
            NotFoundClasses.MockClassDescriptor var10;
            if (var9 instanceof NotFoundClasses.MockClassDescriptor) {
               var10 = (NotFoundClasses.MockClassDescriptor)var9;
            } else {
               var10 = null;
            }

            if (var10 != null) {
               var19.add(var10);
            }
         }

         List var12 = (List)var19;
         if (((Collection)var12).isEmpty() ^ true) {
            ErrorReporter var20 = this.this$0.getC().getComponents().getErrorReporter();
            ClassDescriptor var5 = (ClassDescriptor)this.this$0;
            Iterable var14 = (Iterable)var12;
            Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10)));

            String var18;
            for(Iterator var7 = var14.iterator(); var7.hasNext(); var6.add(var18)) {
               NotFoundClasses.MockClassDescriptor var8 = (NotFoundClasses.MockClassDescriptor)var7.next();
               ClassId var16 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)var8);
               if (var16 != null) {
                  FqName var17 = var16.asSingleFqName();
                  if (var17 != null) {
                     String var13 = var17.asString();
                     var18 = var13;
                     if (var13 != null) {
                        continue;
                     }
                  }
               }

               var18 = var8.getName().asString();
            }

            var20.reportIncompleteHierarchy(var5, (List)var6);
         }

         return (Collection)CollectionsKt.toList(var3);
      }

      public DeserializedClassDescriptor getDeclarationDescriptor() {
         return this.this$0;
      }

      public List<TypeParameterDescriptor> getParameters() {
         return (List)this.parameters.invoke();
      }

      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         return (SupertypeLoopChecker)SupertypeLoopChecker.EMPTY.INSTANCE;
      }

      public boolean isDenotable() {
         return true;
      }

      public String toString() {
         String var1 = this.this$0.getName().toString();
         Intrinsics.checkNotNullExpressionValue(var1, "name.toString()");
         return var1;
      }
   }

   private final class EnumEntryClassDescriptors {
      private final MemoizedFunctionToNullable<Name, ClassDescriptor> enumEntryByName;
      private final Map<Name, ProtoBuf.EnumEntry> enumEntryProtos;
      private final NotNullLazyValue<Set<Name>> enumMemberNames;
      final DeserializedClassDescriptor this$0;

      public EnumEntryClassDescriptors(DeserializedClassDescriptor var1) {
         this.this$0 = var1;
         List var2 = var1.getClassProto().getEnumEntryList();
         Intrinsics.checkNotNullExpressionValue(var2, "classProto.enumEntryList");
         Iterable var3 = (Iterable)var2;
         Map var6 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var3, 10)), 16)));
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            Object var5 = var4.next();
            ProtoBuf.EnumEntry var7 = (ProtoBuf.EnumEntry)var5;
            var6.put(NameResolverUtilKt.getName(var1.getC().getNameResolver(), var7.getName()), var5);
         }

         this.enumEntryProtos = var6;
         this.enumEntryByName = this.this$0.getC().getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<Name, ClassDescriptor>(this, this.this$0) {
            final EnumEntryClassDescriptors this$0;
            final DeserializedClassDescriptor this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final ClassDescriptor invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "name");
               ProtoBuf.EnumEntry var2 = (ProtoBuf.EnumEntry)this.this$0.enumEntryProtos.get(var1);
               EnumEntrySyntheticClassDescriptor var5;
               if (var2 != null) {
                  DeserializedClassDescriptor var3 = this.this$1;
                  EnumEntryClassDescriptors var4 = this.this$0;
                  var5 = EnumEntrySyntheticClassDescriptor.create(var3.getC().getStorageManager(), (ClassDescriptor)var3, var1, var4.enumMemberNames, (Annotations)(new DeserializedAnnotations(var3.getC().getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(var3, var2) {
                     final ProtoBuf.EnumEntry $proto;
                     final DeserializedClassDescriptor this$0;

                     {
                        this.this$0 = var1;
                        this.$proto = var2;
                     }

                     public final List<AnnotationDescriptor> invoke() {
                        return CollectionsKt.toList((Iterable)this.this$0.getC().getComponents().getAnnotationAndConstantLoader().loadEnumEntryAnnotations((ProtoContainer)this.this$0.getThisAsProtoContainer$deserialization(), this.$proto));
                     }
                  }))), SourceElement.NO_SOURCE);
               } else {
                  var5 = null;
               }

               return (ClassDescriptor)var5;
            }
         }));
         this.enumMemberNames = this.this$0.getC().getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
            final EnumEntryClassDescriptors this$0;

            {
               this.this$0 = var1;
            }

            public final Set<Name> invoke() {
               return this.this$0.computeEnumMemberNames();
            }
         }));
      }

      private final Set<Name> computeEnumMemberNames() {
         HashSet var1 = new HashSet();
         Iterator var2 = this.this$0.getTypeConstructor().getSupertypes().iterator();

         Iterator var3;
         label43:
         while(var2.hasNext()) {
            var3 = ResolutionScope.DefaultImpls.getContributedDescriptors$default((ResolutionScope)((KotlinType)var2.next()).getMemberScope(), (DescriptorKindFilter)null, (Function1)null, 3, (Object)null).iterator();

            while(true) {
               DeclarationDescriptor var4;
               do {
                  if (!var3.hasNext()) {
                     continue label43;
                  }

                  var4 = (DeclarationDescriptor)var3.next();
               } while(!(var4 instanceof SimpleFunctionDescriptor) && !(var4 instanceof PropertyDescriptor));

               var1.add(var4.getName());
            }
         }

         List var7 = this.this$0.getClassProto().getFunctionList();
         Intrinsics.checkNotNullExpressionValue(var7, "classProto.functionList");
         Iterable var10 = (Iterable)var7;
         DeserializedClassDescriptor var8 = this.this$0;
         var3 = var10.iterator();

         while(var3.hasNext()) {
            Object var5 = var3.next();
            Collection var13 = (Collection)var1;
            ProtoBuf.Function var16 = (ProtoBuf.Function)var5;
            var13.add(NameResolverUtilKt.getName(var8.getC().getNameResolver(), var16.getName()));
         }

         Collection var6 = (Collection)var1;
         Set var9 = (Set)var6;
         List var11 = this.this$0.getClassProto().getPropertyList();
         Intrinsics.checkNotNullExpressionValue(var11, "classProto.propertyList");
         Iterable var14 = (Iterable)var11;
         DeserializedClassDescriptor var12 = this.this$0;
         Iterator var17 = var14.iterator();

         while(var17.hasNext()) {
            ProtoBuf.Property var15 = (ProtoBuf.Property)var17.next();
            var6.add(NameResolverUtilKt.getName(var12.getC().getNameResolver(), var15.getName()));
         }

         return SetsKt.plus(var9, (Iterable)var6);
      }

      public final Collection<ClassDescriptor> all() {
         Iterable var2 = (Iterable)this.enumEntryProtos.keySet();
         Collection var1 = (Collection)(new ArrayList());
         Iterator var4 = var2.iterator();

         while(var4.hasNext()) {
            ClassDescriptor var3 = this.findEnumEntry((Name)var4.next());
            if (var3 != null) {
               var1.add(var3);
            }
         }

         return (Collection)((List)var1);
      }

      public final ClassDescriptor findEnumEntry(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return (ClassDescriptor)this.enumEntryByName.invoke(var1);
      }
   }
}
