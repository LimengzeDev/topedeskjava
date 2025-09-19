package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class MemberDeserializer {
   private final AnnotationDeserializer annotationDeserializer;
   private final DeserializationContext c;

   public MemberDeserializer(DeserializationContext var1) {
      Intrinsics.checkNotNullParameter(var1, "c");
      super();
      this.c = var1;
      this.annotationDeserializer = new AnnotationDeserializer(var1.getComponents().getModuleDescriptor(), var1.getComponents().getNotFoundClasses());
   }

   private final ProtoContainer asProtoContainer(DeclarationDescriptor var1) {
      ProtoContainer var2;
      if (var1 instanceof PackageFragmentDescriptor) {
         var2 = (ProtoContainer)(new ProtoContainer.Package(((PackageFragmentDescriptor)var1).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), (SourceElement)this.c.getContainerSource()));
      } else if (var1 instanceof DeserializedClassDescriptor) {
         var2 = (ProtoContainer)((DeserializedClassDescriptor)var1).getThisAsProtoContainer$deserialization();
      } else {
         var2 = null;
      }

      return var2;
   }

   private final Annotations getAnnotations(MessageLite var1, int var2, AnnotatedCallableKind var3) {
      return !Flags.HAS_ANNOTATIONS.get(var2) ? Annotations.Companion.getEMPTY() : (Annotations)(new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this, var1, var3) {
         final AnnotatedCallableKind $kind;
         final MessageLite $proto;
         final MemberDeserializer this$0;

         {
            this.this$0 = var1;
            this.$proto = var2;
            this.$kind = var3;
         }

         public final List<AnnotationDescriptor> invoke() {
            MemberDeserializer var1 = this.this$0;
            ProtoContainer var5 = var1.asProtoContainer(var1.c.getContainingDeclaration());
            List var6;
            if (var5 != null) {
               MemberDeserializer var3 = this.this$0;
               MessageLite var4 = this.$proto;
               AnnotatedCallableKind var2 = this.$kind;
               var6 = CollectionsKt.toList((Iterable)var3.c.getComponents().getAnnotationAndConstantLoader().loadCallableAnnotations(var5, var4, var2));
            } else {
               var6 = null;
            }

            List var7 = var6;
            if (var6 == null) {
               var7 = CollectionsKt.emptyList();
            }

            return var7;
         }
      })));
   }

   private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
      DeclarationDescriptor var2 = this.c.getContainingDeclaration();
      boolean var1 = var2 instanceof ClassDescriptor;
      ReceiverParameterDescriptor var3 = null;
      ClassDescriptor var4;
      if (var1) {
         var4 = (ClassDescriptor)var2;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         var3 = var4.getThisAsReceiverParameter();
      }

      return var3;
   }

   private final Annotations getPropertyFieldAnnotations(ProtoBuf.Property var1, boolean var2) {
      return !Flags.HAS_ANNOTATIONS.get(var1.getFlags()) ? Annotations.Companion.getEMPTY() : (Annotations)(new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this, var2, var1) {
         final boolean $isDelegate;
         final ProtoBuf.Property $proto;
         final MemberDeserializer this$0;

         {
            this.this$0 = var1;
            this.$isDelegate = var2;
            this.$proto = var3;
         }

         public final List<AnnotationDescriptor> invoke() {
            MemberDeserializer var2 = this.this$0;
            ProtoContainer var3 = var2.asProtoContainer(var2.c.getContainingDeclaration());
            List var5;
            if (var3 != null) {
               boolean var1 = this.$isDelegate;
               var2 = this.this$0;
               ProtoBuf.Property var4 = this.$proto;
               if (var1) {
                  var5 = CollectionsKt.toList((Iterable)var2.c.getComponents().getAnnotationAndConstantLoader().loadPropertyDelegateFieldAnnotations(var3, var4));
               } else {
                  var5 = CollectionsKt.toList((Iterable)var2.c.getComponents().getAnnotationAndConstantLoader().loadPropertyBackingFieldAnnotations(var3, var4));
               }
            } else {
               var5 = null;
            }

            List var6 = var5;
            if (var5 == null) {
               var6 = CollectionsKt.emptyList();
            }

            return var6;
         }
      })));
   }

   private final Annotations getReceiverParameterAnnotations(MessageLite var1, AnnotatedCallableKind var2) {
      return (Annotations)(new DeserializedAnnotations(this.c.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this, var1, var2) {
         final AnnotatedCallableKind $kind;
         final MessageLite $proto;
         final MemberDeserializer this$0;

         {
            this.this$0 = var1;
            this.$proto = var2;
            this.$kind = var3;
         }

         public final List<AnnotationDescriptor> invoke() {
            MemberDeserializer var1 = this.this$0;
            ProtoContainer var2 = var1.asProtoContainer(var1.c.getContainingDeclaration());
            List var5;
            if (var2 != null) {
               var1 = this.this$0;
               MessageLite var4 = this.$proto;
               AnnotatedCallableKind var3 = this.$kind;
               var5 = var1.c.getComponents().getAnnotationAndConstantLoader().loadExtensionReceiverParameterAnnotations(var2, var4, var3);
            } else {
               var5 = null;
            }

            List var6 = var5;
            if (var5 == null) {
               var6 = CollectionsKt.emptyList();
            }

            return var6;
         }
      })));
   }

   private final void initializeWithCoroutinesExperimentalityStatus(DeserializedSimpleFunctionDescriptor var1, ReceiverParameterDescriptor var2, ReceiverParameterDescriptor var3, List<? extends ReceiverParameterDescriptor> var4, List<? extends TypeParameterDescriptor> var5, List<? extends ValueParameterDescriptor> var6, KotlinType var7, Modality var8, DescriptorVisibility var9, Map<? extends CallableDescriptor.UserDataKey<?>, ?> var10) {
      var1.initialize(var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private final int loadOldFlags(int var1) {
      return (var1 & 63) + (var1 >> 8 << 6);
   }

   private final ReceiverParameterDescriptor toContextReceiver(ProtoBuf.Type var1, DeserializationContext var2, CallableDescriptor var3) {
      return DescriptorFactory.createContextReceiverParameterForCallable(var3, var2.getTypeDeserializer().type(var1), Annotations.Companion.getEMPTY());
   }

   private final List<ValueParameterDescriptor> valueParameters(List<ProtoBuf.ValueParameter> var1, MessageLite var2, AnnotatedCallableKind var3) {
      DeclarationDescriptor var9 = this.c.getContainingDeclaration();
      Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
      CallableDescriptor var11 = (CallableDescriptor)var9;
      var9 = var11.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var9, "callableDescriptor.containingDeclaration");
      ProtoContainer var12 = this.asProtoContainer(var9);
      Iterable var18 = (Iterable)var1;
      Collection var17 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10)));
      Iterator var13 = var18.iterator();

      for(int var4 = 0; var13.hasNext(); ++var4) {
         Object var19 = var13.next();
         if (var4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         ProtoBuf.ValueParameter var10 = (ProtoBuf.ValueParameter)var19;
         int var5;
         if (var10.hasFlags()) {
            var5 = var10.getFlags();
         } else {
            var5 = 0;
         }

         Annotations var22;
         label30: {
            if (var12 != null) {
               Boolean var20 = Flags.HAS_ANNOTATIONS.get(var5);
               Intrinsics.checkNotNullExpressionValue(var20, "HAS_ANNOTATIONS.get(flags)");
               if (var20) {
                  var22 = (Annotations)(new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this, var12, var2, var3, var4, var10) {
                     final MessageLite $callable;
                     final ProtoContainer $containerOfCallable;
                     final int $i;
                     final AnnotatedCallableKind $kind;
                     final ProtoBuf.ValueParameter $proto;
                     final MemberDeserializer this$0;

                     {
                        this.this$0 = var1;
                        this.$containerOfCallable = var2;
                        this.$callable = var3;
                        this.$kind = var4;
                        this.$i = var5;
                        this.$proto = var6;
                     }

                     public final List<AnnotationDescriptor> invoke() {
                        return CollectionsKt.toList((Iterable)this.this$0.c.getComponents().getAnnotationAndConstantLoader().loadValueParameterAnnotations(this.$containerOfCallable, this.$callable, this.$kind, this.$i, this.$proto));
                     }
                  })));
                  break label30;
               }
            }

            var22 = Annotations.Companion.getEMPTY();
         }

         Name var15 = NameResolverUtilKt.getName(this.c.getNameResolver(), var10.getName());
         KotlinType var14 = this.c.getTypeDeserializer().type(ProtoTypeTableUtilKt.type(var10, this.c.getTypeTable()));
         Boolean var16 = Flags.DECLARES_DEFAULT_VALUE.get(var5);
         Intrinsics.checkNotNullExpressionValue(var16, "DECLARES_DEFAULT_VALUE.get(flags)");
         boolean var7 = var16;
         var16 = Flags.IS_CROSSINLINE.get(var5);
         Intrinsics.checkNotNullExpressionValue(var16, "IS_CROSSINLINE.get(flags)");
         boolean var8 = var16;
         var16 = Flags.IS_NOINLINE.get(var5);
         Intrinsics.checkNotNullExpressionValue(var16, "IS_NOINLINE.get(flags)");
         boolean var6 = var16;
         ProtoBuf.Type var21 = ProtoTypeTableUtilKt.varargElementType(var10, this.c.getTypeTable());
         KotlinType var23;
         if (var21 != null) {
            var23 = this.c.getTypeDeserializer().type(var21);
         } else {
            var23 = null;
         }

         SourceElement var24 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var24, "NO_SOURCE");
         var17.add(new ValueParameterDescriptorImpl(var11, (ValueParameterDescriptor)null, var4, var22, var15, var14, var7, var8, var6, var23, var24));
      }

      return CollectionsKt.toList((Iterable)((List)var17));
   }

   public final ClassConstructorDescriptor loadConstructor(ProtoBuf.Constructor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      DeclarationDescriptor var3 = this.c.getContainingDeclaration();
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
      ClassDescriptor var5 = (ClassDescriptor)var3;
      MessageLite var7 = (MessageLite)var1;
      DeserializedClassConstructorDescriptor var4 = new DeserializedClassConstructorDescriptor(var5, (ConstructorDescriptor)null, this.getAnnotations(var7, var1.getFlags(), AnnotatedCallableKind.FUNCTION), var2, CallableMemberDescriptor.Kind.DECLARATION, var1, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource(), (SourceElement)null, 1024, (DefaultConstructorMarker)null);
      MemberDeserializer var6 = DeserializationContext.childContext$default(this.c, (DeclarationDescriptor)var4, CollectionsKt.emptyList(), (NameResolver)null, (TypeTable)null, (VersionRequirementTable)null, (BinaryVersion)null, 60, (Object)null).getMemberDeserializer();
      List var8 = var1.getValueParameterList();
      Intrinsics.checkNotNullExpressionValue(var8, "proto.valueParameterList");
      var4.initialize(var6.valueParameters(var8, var7, AnnotatedCallableKind.FUNCTION), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var1.getFlags())));
      var4.setReturnType((KotlinType)var5.getDefaultType());
      var4.setExpect(var5.isExpect());
      var4.setHasStableParameterNames(Flags.IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES.get(var1.getFlags()) ^ true);
      return (ClassConstructorDescriptor)var4;
   }

   public final SimpleFunctionDescriptor loadFunction(ProtoBuf.Function var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      int var2;
      if (var1.hasFlags()) {
         var2 = var1.getFlags();
      } else {
         var2 = this.loadOldFlags(var1.getOldFlags());
      }

      MessageLite var5 = (MessageLite)var1;
      Annotations var6 = this.getAnnotations(var5, var2, AnnotatedCallableKind.FUNCTION);
      Annotations var3;
      if (ProtoTypeTableUtilKt.hasReceiver(var1)) {
         var3 = this.getReceiverParameterAnnotations(var5, AnnotatedCallableKind.FUNCTION);
      } else {
         var3 = Annotations.Companion.getEMPTY();
      }

      VersionRequirementTable var4;
      if (Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(this.c.getContainingDeclaration()).child(NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName())), SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
         var4 = VersionRequirementTable.Companion.getEMPTY();
      } else {
         var4 = this.c.getVersionRequirementTable();
      }

      ReceiverParameterDescriptor var13;
      DeserializedSimpleFunctionDescriptor var14;
      DeserializationContext var17;
      label39: {
         var14 = new DeserializedSimpleFunctionDescriptor(this.c.getContainingDeclaration(), (SimpleFunctionDescriptor)null, var6, NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName()), ProtoEnumFlagsUtilsKt.memberKind(ProtoEnumFlags.INSTANCE, (ProtoBuf.MemberKind)Flags.MEMBER_KIND.get(var2)), var1, this.c.getNameResolver(), this.c.getTypeTable(), var4, this.c.getContainerSource(), (SourceElement)null, 1024, (DefaultConstructorMarker)null);
         DeserializationContext var7 = this.c;
         DeclarationDescriptor var8 = (DeclarationDescriptor)var14;
         List var16 = var1.getTypeParameterList();
         Intrinsics.checkNotNullExpressionValue(var16, "proto.typeParameterList");
         var17 = DeserializationContext.childContext$default(var7, var8, var16, (NameResolver)null, (TypeTable)null, (VersionRequirementTable)null, (BinaryVersion)null, 60, (Object)null);
         ProtoBuf.Type var18 = ProtoTypeTableUtilKt.receiverType(var1, this.c.getTypeTable());
         if (var18 != null) {
            KotlinType var19 = var17.getTypeDeserializer().type(var18);
            if (var19 != null) {
               var13 = DescriptorFactory.createExtensionReceiverParameterForCallable((CallableDescriptor)var14, var19, var3);
               break label39;
            }
         }

         var13 = null;
      }

      ReceiverParameterDescriptor var20 = this.getDispatchReceiverParameter();
      List var21 = var1.getContextReceiverTypeList();
      Intrinsics.checkNotNullExpressionValue(var21, "proto.contextReceiverTypeList");
      Iterable var9 = (Iterable)var21;
      Collection var22 = (Collection)(new ArrayList());
      Iterator var23 = var9.iterator();

      while(var23.hasNext()) {
         ProtoBuf.Type var10 = (ProtoBuf.Type)var23.next();
         Intrinsics.checkNotNullExpressionValue(var10, "it");
         ReceiverParameterDescriptor var25 = this.toContextReceiver(var10, var17, (CallableDescriptor)var14);
         if (var25 != null) {
            var22.add(var25);
         }
      }

      List var11 = (List)var22;
      var21 = var17.getTypeDeserializer().getOwnTypeParameters();
      MemberDeserializer var24 = var17.getMemberDeserializer();
      List var26 = var1.getValueParameterList();
      Intrinsics.checkNotNullExpressionValue(var26, "proto.valueParameterList");
      this.initializeWithCoroutinesExperimentalityStatus(var14, var13, var20, var11, var21, var24.valueParameters(var26, var5, AnnotatedCallableKind.FUNCTION), var17.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(var1, this.c.getTypeTable())), ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality)Flags.MODALITY.get(var2)), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var2)), MapsKt.emptyMap());
      Boolean var15 = Flags.IS_OPERATOR.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_OPERATOR.get(flags)");
      var14.setOperator(var15);
      var15 = Flags.IS_INFIX.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_INFIX.get(flags)");
      var14.setInfix(var15);
      var15 = Flags.IS_EXTERNAL_FUNCTION.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_EXTERNAL_FUNCTION.get(flags)");
      var14.setExternal(var15);
      var15 = Flags.IS_INLINE.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_INLINE.get(flags)");
      var14.setInline(var15);
      var15 = Flags.IS_TAILREC.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_TAILREC.get(flags)");
      var14.setTailrec(var15);
      var15 = Flags.IS_SUSPEND.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_SUSPEND.get(flags)");
      var14.setSuspend(var15);
      var15 = Flags.IS_EXPECT_FUNCTION.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_EXPECT_FUNCTION.get(flags)");
      var14.setExpect(var15);
      var14.setHasStableParameterNames(Flags.IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES.get(var2) ^ true);
      Pair var12 = this.c.getComponents().getContractDeserializer().deserializeContractFromFunction(var1, (FunctionDescriptor)var14, this.c.getTypeTable(), var17.getTypeDeserializer());
      if (var12 != null) {
         var14.putInUserDataMap((CallableDescriptor.UserDataKey)var12.getFirst(), var12.getSecond());
      }

      return (SimpleFunctionDescriptor)var14;
   }

   public final PropertyDescriptor loadProperty(ProtoBuf.Property var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      int var2;
      if (var1.hasFlags()) {
         var2 = var1.getFlags();
      } else {
         var2 = this.loadOldFlags(var1.getOldFlags());
      }

      DeclarationDescriptor var14 = this.c.getContainingDeclaration();
      MessageLite var12 = (MessageLite)var1;
      Annotations var11 = this.getAnnotations(var12, var2, AnnotatedCallableKind.PROPERTY);
      Modality var13 = ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality)Flags.MODALITY.get(var2));
      DescriptorVisibility var10 = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var2));
      Boolean var15 = Flags.IS_VAR.get(var2);
      Intrinsics.checkNotNullExpressionValue(var15, "IS_VAR.get(flags)");
      boolean var8 = var15;
      Name var37 = NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName());
      CallableMemberDescriptor.Kind var16 = ProtoEnumFlagsUtilsKt.memberKind(ProtoEnumFlags.INSTANCE, (ProtoBuf.MemberKind)Flags.MEMBER_KIND.get(var2));
      Boolean var17 = Flags.IS_LATEINIT.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_LATEINIT.get(flags)");
      boolean var9 = var17;
      var17 = Flags.IS_CONST.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_CONST.get(flags)");
      boolean var6 = var17;
      var17 = Flags.IS_EXTERNAL_PROPERTY.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_EXTERNAL_PROPERTY.get(flags)");
      boolean var7 = var17;
      var17 = Flags.IS_DELEGATED.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_DELEGATED.get(flags)");
      boolean var5 = var17;
      var17 = Flags.IS_EXPECT_PROPERTY.get(var2);
      Intrinsics.checkNotNullExpressionValue(var17, "IS_EXPECT_PROPERTY.get(flags)");
      DeserializedPropertyDescriptor var34 = new DeserializedPropertyDescriptor(var14, (PropertyDescriptor)null, var11, var13, var10, var8, var37, var16, var9, var6, var7, var5, var17, var1, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
      DeserializationContext var21 = this.c;
      DeclarationDescriptor var31 = (DeclarationDescriptor)var34;
      List var24 = var1.getTypeParameterList();
      Intrinsics.checkNotNullExpressionValue(var24, "proto.typeParameterList");
      DeserializationContext var38 = DeserializationContext.childContext$default(var21, var31, var24, (NameResolver)null, (TypeTable)null, (VersionRequirementTable)null, (BinaryVersion)null, 60, (Object)null);
      Boolean var22 = Flags.HAS_GETTER.get(var2);
      Intrinsics.checkNotNullExpressionValue(var22, "HAS_GETTER.get(flags)");
      var5 = var22;
      Annotations var23;
      if (var5 && ProtoTypeTableUtilKt.hasReceiver(var1)) {
         var23 = this.getReceiverParameterAnnotations(var12, AnnotatedCallableKind.PROPERTY_GETTER);
      } else {
         var23 = Annotations.Companion.getEMPTY();
      }

      KotlinType var25;
      ReceiverParameterDescriptor var26;
      ClassKind var32;
      List var39;
      ReceiverParameterDescriptor var42;
      label73: {
         var25 = var38.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(var1, this.c.getTypeTable()));
         var39 = var38.getTypeDeserializer().getOwnTypeParameters();
         var42 = this.getDispatchReceiverParameter();
         ProtoBuf.Type var18 = ProtoTypeTableUtilKt.receiverType(var1, this.c.getTypeTable());
         var32 = null;
         if (var18 != null) {
            KotlinType var41 = var38.getTypeDeserializer().type(var18);
            if (var41 != null) {
               var26 = DescriptorFactory.createExtensionReceiverParameterForCallable((CallableDescriptor)var34, var41, var23);
               break label73;
            }
         }

         var26 = null;
      }

      List var43 = var1.getContextReceiverTypeList();
      Intrinsics.checkNotNullExpressionValue(var43, "proto.contextReceiverTypeList");
      Iterable var19 = (Iterable)var43;
      Collection var44 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10)));
      Iterator var20 = var19.iterator();

      while(var20.hasNext()) {
         ProtoBuf.Type var45 = (ProtoBuf.Type)var20.next();
         Intrinsics.checkNotNullExpressionValue(var45, "it");
         var44.add(this.toContextReceiver(var45, var38, (CallableDescriptor)var34));
      }

      var34.setType(var25, var39, var42, var26, (List)var44);
      var22 = Flags.HAS_ANNOTATIONS.get(var2);
      Intrinsics.checkNotNullExpressionValue(var22, "HAS_ANNOTATIONS.get(flags)");
      int var3 = Flags.getAccessorFlags(var22, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var2), (ProtoBuf.Modality)Flags.MODALITY.get(var2), false, false, false);
      PropertyGetterDescriptorImpl var27;
      PropertyGetterDescriptorImpl var35;
      if (var5) {
         int var4;
         if (var1.hasGetterFlags()) {
            var4 = var1.getGetterFlags();
         } else {
            var4 = var3;
         }

         var22 = Flags.IS_NOT_DEFAULT.get(var4);
         Intrinsics.checkNotNullExpressionValue(var22, "IS_NOT_DEFAULT.get(getterFlags)");
         var6 = var22;
         var22 = Flags.IS_EXTERNAL_ACCESSOR.get(var4);
         Intrinsics.checkNotNullExpressionValue(var22, "IS_EXTERNAL_ACCESSOR.get(getterFlags)");
         var5 = var22;
         var22 = Flags.IS_INLINE_ACCESSOR.get(var4);
         Intrinsics.checkNotNullExpressionValue(var22, "IS_INLINE_ACCESSOR.get(getterFlags)");
         var7 = var22;
         var23 = this.getAnnotations(var12, var4, AnnotatedCallableKind.PROPERTY_GETTER);
         if (var6) {
            var35 = new PropertyGetterDescriptorImpl((PropertyDescriptor)var34, var23, ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality)Flags.MODALITY.get(var4)), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var4)), var6 ^ true, var5, var7, var34.getKind(), (PropertyGetterDescriptor)null, SourceElement.NO_SOURCE);
         } else {
            var35 = DescriptorFactory.createDefaultGetter((PropertyDescriptor)var34, var23);
            Intrinsics.checkNotNullExpressionValue(var35, "{\n                Descri…nnotations)\n            }");
         }

         var35.initialize(var34.getReturnType());
         var27 = var35;
      } else {
         var35 = (PropertyGetterDescriptorImpl)null;
         var27 = null;
      }

      var22 = Flags.HAS_SETTER.get(var2);
      Intrinsics.checkNotNullExpressionValue(var22, "HAS_SETTER.get(flags)");
      PropertySetterDescriptorImpl var40;
      if (var22) {
         if (var1.hasSetterFlags()) {
            var3 = var1.getSetterFlags();
         }

         var22 = Flags.IS_NOT_DEFAULT.get(var3);
         Intrinsics.checkNotNullExpressionValue(var22, "IS_NOT_DEFAULT.get(setterFlags)");
         var6 = var22;
         var22 = Flags.IS_EXTERNAL_ACCESSOR.get(var3);
         Intrinsics.checkNotNullExpressionValue(var22, "IS_EXTERNAL_ACCESSOR.get(setterFlags)");
         var7 = var22;
         var22 = Flags.IS_INLINE_ACCESSOR.get(var3);
         Intrinsics.checkNotNullExpressionValue(var22, "IS_INLINE_ACCESSOR.get(setterFlags)");
         var5 = var22;
         var23 = this.getAnnotations(var12, var3, AnnotatedCallableKind.PROPERTY_SETTER);
         if (var6) {
            var40 = new PropertySetterDescriptorImpl((PropertyDescriptor)var34, var23, ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality)Flags.MODALITY.get(var3)), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var3)), var6 ^ true, var7, var5, var34.getKind(), (PropertySetterDescriptor)null, SourceElement.NO_SOURCE);
            var40.initialize((ValueParameterDescriptor)CollectionsKt.single(DeserializationContext.childContext$default(var38, (DeclarationDescriptor)var40, CollectionsKt.emptyList(), (NameResolver)null, (TypeTable)null, (VersionRequirementTable)null, (BinaryVersion)null, 60, (Object)null).getMemberDeserializer().valueParameters(CollectionsKt.listOf(var1.getSetterValueParameter()), var12, AnnotatedCallableKind.PROPERTY_SETTER)));
         } else {
            var40 = DescriptorFactory.createDefaultSetter((PropertyDescriptor)var34, var23, Annotations.Companion.getEMPTY());
            Intrinsics.checkNotNullExpressionValue(var40, "{\n                Descri…          )\n            }");
         }
      } else {
         var40 = (PropertySetterDescriptorImpl)null;
         var40 = null;
      }

      Boolean var28 = Flags.HAS_CONSTANT.get(var2);
      Intrinsics.checkNotNullExpressionValue(var28, "HAS_CONSTANT.get(flags)");
      if (var28) {
         var34.setCompileTimeInitializerFactory((Function0)(new Function0<NullableLazyValue<? extends ConstantValue<?>>>(this, var1, var34) {
            final DeserializedPropertyDescriptor $property;
            final ProtoBuf.Property $proto;
            final MemberDeserializer this$0;

            {
               this.this$0 = var1;
               this.$proto = var2;
               this.$property = var3;
            }

            public final NullableLazyValue<ConstantValue<?>> invoke() {
               return this.this$0.c.getStorageManager().createNullableLazyValue((Function0)(new Function0<ConstantValue<?>>(this.this$0, this.$proto, this.$property) {
                  final DeserializedPropertyDescriptor $property;
                  final ProtoBuf.Property $proto;
                  final MemberDeserializer this$0;

                  {
                     this.this$0 = var1;
                     this.$proto = var2;
                     this.$property = var3;
                  }

                  public final ConstantValue<?> invoke() {
                     MemberDeserializer var1 = this.this$0;
                     ProtoContainer var4 = var1.asProtoContainer(var1.c.getContainingDeclaration());
                     Intrinsics.checkNotNull(var4);
                     AnnotationAndConstantLoader var2 = this.this$0.c.getComponents().getAnnotationAndConstantLoader();
                     ProtoBuf.Property var3 = this.$proto;
                     KotlinType var5 = this.$property.getReturnType();
                     Intrinsics.checkNotNullExpressionValue(var5, "property.returnType");
                     return (ConstantValue)var2.loadPropertyConstant(var4, var3, var5);
                  }
               }));
            }
         }));
      }

      DeclarationDescriptor var29 = this.c.getContainingDeclaration();
      ClassDescriptor var30;
      if (var29 instanceof ClassDescriptor) {
         var30 = (ClassDescriptor)var29;
      } else {
         var30 = null;
      }

      if (var30 != null) {
         var32 = var30.getKind();
      }

      if (var32 == ClassKind.ANNOTATION_CLASS) {
         var34.setCompileTimeInitializerFactory((Function0)(new Function0<NullableLazyValue<? extends ConstantValue<?>>>(this, var1, var34) {
            final DeserializedPropertyDescriptor $property;
            final ProtoBuf.Property $proto;
            final MemberDeserializer this$0;

            {
               this.this$0 = var1;
               this.$proto = var2;
               this.$property = var3;
            }

            public final NullableLazyValue<ConstantValue<?>> invoke() {
               return this.this$0.c.getStorageManager().createNullableLazyValue((Function0)(new Function0<ConstantValue<?>>(this.this$0, this.$proto, this.$property) {
                  final DeserializedPropertyDescriptor $property;
                  final ProtoBuf.Property $proto;
                  final MemberDeserializer this$0;

                  {
                     this.this$0 = var1;
                     this.$proto = var2;
                     this.$property = var3;
                  }

                  public final ConstantValue<?> invoke() {
                     MemberDeserializer var1 = this.this$0;
                     ProtoContainer var3 = var1.asProtoContainer(var1.c.getContainingDeclaration());
                     Intrinsics.checkNotNull(var3);
                     AnnotationAndConstantLoader var4 = this.this$0.c.getComponents().getAnnotationAndConstantLoader();
                     ProtoBuf.Property var5 = this.$proto;
                     KotlinType var2 = this.$property.getReturnType();
                     Intrinsics.checkNotNullExpressionValue(var2, "property.returnType");
                     return (ConstantValue)var4.loadAnnotationDefaultValue(var3, var5, var2);
                  }
               }));
            }
         }));
      }

      PropertySetterDescriptor var46 = (PropertySetterDescriptor)var40;
      Annotations var36 = this.getPropertyFieldAnnotations(var1, false);
      PropertyDescriptor var33 = (PropertyDescriptor)var34;
      var34.initialize(var27, var46, (FieldDescriptor)(new FieldDescriptorImpl(var36, var33)), (FieldDescriptor)(new FieldDescriptorImpl(this.getPropertyFieldAnnotations(var1, true), var33)));
      return var33;
   }

   public final TypeAliasDescriptor loadTypeAlias(ProtoBuf.TypeAlias var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Annotations.Companion var2 = Annotations.Companion;
      List var3 = var1.getAnnotationList();
      Intrinsics.checkNotNullExpressionValue(var3, "proto.annotationList");
      Iterable var4 = (Iterable)var3;
      Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var5 = var4.iterator();

      while(var5.hasNext()) {
         ProtoBuf.Annotation var12 = (ProtoBuf.Annotation)var5.next();
         AnnotationDeserializer var6 = this.annotationDeserializer;
         Intrinsics.checkNotNullExpressionValue(var12, "it");
         var9.add(var6.deserializeAnnotation(var12, this.c.getNameResolver()));
      }

      Annotations var10 = var2.create((List)var9);
      DescriptorVisibility var7 = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, (ProtoBuf.Visibility)Flags.VISIBILITY.get(var1.getFlags()));
      DeserializedTypeAliasDescriptor var8 = new DeserializedTypeAliasDescriptor(this.c.getStorageManager(), this.c.getContainingDeclaration(), var10, NameResolverUtilKt.getName(this.c.getNameResolver(), var1.getName()), var7, var1, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
      DeserializationContext var14 = this.c;
      DeclarationDescriptor var13 = (DeclarationDescriptor)var8;
      var3 = var1.getTypeParameterList();
      Intrinsics.checkNotNullExpressionValue(var3, "proto.typeParameterList");
      DeserializationContext var11 = DeserializationContext.childContext$default(var14, var13, var3, (NameResolver)null, (TypeTable)null, (VersionRequirementTable)null, (BinaryVersion)null, 60, (Object)null);
      var8.initialize(var11.getTypeDeserializer().getOwnTypeParameters(), var11.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.underlyingType(var1, this.c.getTypeTable()), false), var11.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.expandedType(var1, this.c.getTypeTable()), false));
      return (TypeAliasDescriptor)var8;
   }
}
