package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.sequences.SequencesKt;

public final class TypeDeserializer {
   private final DeserializationContext c;
   private final Function1<Integer, ClassifierDescriptor> classifierDescriptors;
   private final String containerPresentableName;
   private final String debugName;
   private final TypeDeserializer parent;
   private final Function1<Integer, ClassifierDescriptor> typeAliasDescriptors;
   private final Map<Integer, TypeParameterDescriptor> typeParameterDescriptors;

   public TypeDeserializer(DeserializationContext var1, TypeDeserializer var2, List<ProtoBuf.TypeParameter> var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var3, "typeParameterProtos");
      Intrinsics.checkNotNullParameter(var4, "debugName");
      Intrinsics.checkNotNullParameter(var5, "containerPresentableName");
      super();
      this.c = var1;
      this.parent = var2;
      this.debugName = var4;
      this.containerPresentableName = var5;
      this.classifierDescriptors = (Function1)var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<Integer, ClassifierDescriptor>(this) {
         final TypeDeserializer this$0;

         {
            this.this$0 = var1;
         }

         public final ClassifierDescriptor invoke(int var1) {
            return this.this$0.computeClassifierDescriptor(var1);
         }
      }));
      this.typeAliasDescriptors = (Function1)var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<Integer, ClassifierDescriptor>(this) {
         final TypeDeserializer this$0;

         {
            this.this$0 = var1;
         }

         public final ClassifierDescriptor invoke(int var1) {
            return this.this$0.computeTypeAliasDescriptor(var1);
         }
      }));
      Map var7;
      if (var3.isEmpty()) {
         var7 = MapsKt.emptyMap();
      } else {
         LinkedHashMap var8 = new LinkedHashMap();
         Iterator var10 = var3.iterator();

         for(int var6 = 0; var10.hasNext(); ++var6) {
            ProtoBuf.TypeParameter var9 = (ProtoBuf.TypeParameter)var10.next();
            ((Map)var8).put(var9.getId(), new DeserializedTypeParameterDescriptor(this.c, var9, var6));
         }

         var7 = (Map)var8;
      }

      this.typeParameterDescriptors = var7;
   }

   private final ClassifierDescriptor computeClassifierDescriptor(int var1) {
      ClassId var2 = NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1);
      return var2.isLocal() ? (ClassifierDescriptor)this.c.getComponents().deserializeClass(var2) : FindClassInModuleKt.findClassifierAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), var2);
   }

   private final SimpleType computeLocalClassifierReplacementType(int var1) {
      return NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1).isLocal() ? this.c.getComponents().getLocalClassifierTypeSettings().getReplacementTypeForLocalClassifiers() : null;
   }

   private final ClassifierDescriptor computeTypeAliasDescriptor(int var1) {
      ClassId var2 = NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1);
      return var2.isLocal() ? null : (ClassifierDescriptor)FindClassInModuleKt.findTypeAliasAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), var2);
   }

   private final SimpleType createSimpleSuspendFunctionType(KotlinType var1, KotlinType var2) {
      KotlinBuiltIns var5 = TypeUtilsKt.getBuiltIns(var1);
      Annotations var6 = var1.getAnnotations();
      KotlinType var7 = FunctionTypesKt.getReceiverTypeFromFunctionType(var1);
      List var4 = FunctionTypesKt.getContextReceiverTypesFromFunctionType(var1);
      Iterable var8 = (Iterable)CollectionsKt.dropLast(FunctionTypesKt.getValueParameterTypesFromFunctionType(var1), 1);
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
      Iterator var9 = var8.iterator();

      while(var9.hasNext()) {
         var3.add(((TypeProjection)var9.next()).getType());
      }

      return FunctionTypesKt.createFunctionType(var5, var6, var7, var4, (List)var3, (List)null, var2, true).makeNullableAsSpecified(var1.isMarkedNullable());
   }

   private final SimpleType createSuspendFunctionType(TypeAttributes var1, TypeConstructor var2, List<? extends TypeProjection> var3, boolean var4) {
      int var5 = var2.getParameters().size() - var3.size();
      TypeConstructor var6 = null;
      SimpleType var7;
      if (var5 != 0) {
         if (var5 != 1) {
            var7 = var6;
         } else {
            var5 = var3.size() - 1;
            if (var5 >= 0) {
               var6 = var2.getBuiltIns().getSuspendFunction(var5).getTypeConstructor();
               Intrinsics.checkNotNullExpressionValue(var6, "functionTypeConstructor.…on(arity).typeConstructor");
               var7 = KotlinTypeFactory.simpleType$default(var1, var6, var3, var4, (KotlinTypeRefiner)null, 16, (Object)null);
            } else {
               var7 = (SimpleType)null;
               var7 = var6;
            }
         }
      } else {
         var7 = this.createSuspendFunctionTypeForBasicCase(var1, var2, var3, var4);
      }

      SimpleType var8 = var7;
      if (var7 == null) {
         var8 = (SimpleType)ErrorUtils.INSTANCE.createErrorTypeWithArguments(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, var3, var2);
      }

      return var8;
   }

   private final SimpleType createSuspendFunctionTypeForBasicCase(TypeAttributes var1, TypeConstructor var2, List<? extends TypeProjection> var3, boolean var4) {
      KotlinType var5 = (KotlinType)KotlinTypeFactory.simpleType$default(var1, var2, var3, var4, (KotlinTypeRefiner)null, 16, (Object)null);
      SimpleType var6;
      if (!FunctionTypesKt.isFunctionType(var5)) {
         var6 = null;
      } else {
         var6 = this.transformRuntimeFunctionTypeToSuspendFunction(var5);
      }

      return var6;
   }

   private final TypeParameterDescriptor loadTypeParameter(int var1) {
      TypeParameterDescriptor var3 = (TypeParameterDescriptor)this.typeParameterDescriptors.get(var1);
      TypeParameterDescriptor var2 = var3;
      if (var3 == null) {
         TypeDeserializer var4 = this.parent;
         if (var4 != null) {
            var2 = var4.loadTypeParameter(var1);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   private static final List<ProtoBuf.Type.Argument> simpleType$collectAllArguments(ProtoBuf.Type var0, TypeDeserializer var1) {
      List var2 = var0.getArgumentList();
      Intrinsics.checkNotNullExpressionValue(var2, "argumentList");
      Collection var5 = (Collection)var2;
      var0 = ProtoTypeTableUtilKt.outerType(var0, var1.c.getTypeTable());
      List var3;
      if (var0 != null) {
         var3 = simpleType$collectAllArguments(var0, var1);
      } else {
         var3 = null;
      }

      List var4 = var3;
      if (var3 == null) {
         var4 = CollectionsKt.emptyList();
      }

      return CollectionsKt.plus(var5, (Iterable)var4);
   }

   // $FF: synthetic method
   public static SimpleType simpleType$default(TypeDeserializer var0, ProtoBuf.Type var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = true;
      }

      return var0.simpleType(var1, var2);
   }

   private final TypeAttributes toAttributes(List<? extends TypeAttributeTranslator> var1, Annotations var2, TypeConstructor var3, DeclarationDescriptor var4) {
      Iterable var5 = (Iterable)var1;
      Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
      Iterator var6 = var5.iterator();

      while(var6.hasNext()) {
         var7.add(((TypeAttributeTranslator)var6.next()).toAttributes(var2, var3, var4));
      }

      var1 = CollectionsKt.flatten((Iterable)((List)var7));
      return TypeAttributes.Companion.create(var1);
   }

   private final SimpleType transformRuntimeFunctionTypeToSuspendFunction(KotlinType var1) {
      TypeProjection var2 = (TypeProjection)CollectionsKt.lastOrNull(FunctionTypesKt.getValueParameterTypesFromFunctionType(var1));
      Object var3 = null;
      if (var2 != null) {
         KotlinType var4 = var2.getType();
         if (var4 != null) {
            ClassifierDescriptor var6 = var4.getConstructor().getDeclarationDescriptor();
            FqName var7;
            if (var6 != null) {
               var7 = DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)var6);
            } else {
               var7 = null;
            }

            if (var4.getArguments().size() == 1 && (Intrinsics.areEqual(var7, StandardNames.CONTINUATION_INTERFACE_FQ_NAME) || Intrinsics.areEqual(var7, TypeDeserializerKt.access$getEXPERIMENTAL_CONTINUATION_FQ_NAME$p()))) {
               KotlinType var5 = ((TypeProjection)CollectionsKt.single(var4.getArguments())).getType();
               Intrinsics.checkNotNullExpressionValue(var5, "continuationArgumentType.arguments.single().type");
               DeclarationDescriptor var9 = this.c.getContainingDeclaration();
               DeclarationDescriptor var8 = var9;
               if (!(var9 instanceof CallableDescriptor)) {
                  var8 = null;
               }

               CallableDescriptor var10 = (CallableDescriptor)var8;
               var7 = (FqName)var3;
               if (var10 != null) {
                  var7 = DescriptorUtilsKt.fqNameOrNull((DeclarationDescriptor)var10);
               }

               if (Intrinsics.areEqual(var7, SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
                  return this.createSimpleSuspendFunctionType(var1, var5);
               }

               return this.createSimpleSuspendFunctionType(var1, var5);
            }

            return (SimpleType)var1;
         }
      }

      return null;
   }

   private final TypeProjection typeArgument(TypeParameterDescriptor var1, ProtoBuf.Type.Argument var2) {
      if (var2.getProjection() == ProtoBuf.Type.Argument.Projection.STAR) {
         TypeProjection var6;
         if (var1 == null) {
            var6 = (TypeProjection)(new StarProjectionForAbsentTypeParameter(this.c.getComponents().getModuleDescriptor().getBuiltIns()));
         } else {
            var6 = (TypeProjection)(new StarProjectionImpl(var1));
         }

         return var6;
      } else {
         ProtoEnumFlags var4 = ProtoEnumFlags.INSTANCE;
         ProtoBuf.Type.Argument.Projection var3 = var2.getProjection();
         Intrinsics.checkNotNullExpressionValue(var3, "typeArgumentProto.projection");
         Variance var5 = var4.variance(var3);
         ProtoBuf.Type var7 = ProtoTypeTableUtilKt.type(var2, this.c.getTypeTable());
         return var7 == null ? (TypeProjection)(new TypeProjectionImpl((KotlinType)ErrorUtils.createErrorType(ErrorTypeKind.NO_RECORDED_TYPE, var2.toString()))) : (TypeProjection)(new TypeProjectionImpl(var5, this.type(var7)));
      }
   }

   private final TypeConstructor typeConstructor(ProtoBuf.Type var1) {
      ClassifierDescriptor var2;
      ClassifierDescriptor var3;
      if (var1.hasClassName()) {
         var3 = (ClassifierDescriptor)this.classifierDescriptors.invoke(var1.getClassName());
         var2 = var3;
         if (var3 == null) {
            var2 = (ClassifierDescriptor)typeConstructor$notFoundClass(this, var1, var1.getClassName());
         }
      } else if (var1.hasTypeParameter()) {
         TypeParameterDescriptor var6 = this.loadTypeParameter(var1.getTypeParameter());
         if (var6 == null) {
            return (TypeConstructor)ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(var1.getTypeParameter()), this.containerPresentableName);
         }

         var2 = (ClassifierDescriptor)var6;
      } else if (var1.hasTypeParameterName()) {
         String var8 = this.c.getNameResolver().getString(var1.getTypeParameterName());
         Iterator var9 = ((Iterable)this.getOwnTypeParameters()).iterator();

         Object var4;
         do {
            if (!var9.hasNext()) {
               var4 = null;
               break;
            }

            var4 = var9.next();
         } while(!Intrinsics.areEqual(((TypeParameterDescriptor)var4).getName().asString(), var8));

         TypeParameterDescriptor var5 = (TypeParameterDescriptor)var4;
         if (var5 == null) {
            return (TypeConstructor)ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, var8, this.c.getContainingDeclaration().toString());
         }

         var2 = (ClassifierDescriptor)var5;
      } else {
         if (!var1.hasTypeAliasName()) {
            return (TypeConstructor)ErrorUtils.INSTANCE.createErrorTypeConstructor(ErrorTypeKind.UNKNOWN_TYPE);
         }

         var3 = (ClassifierDescriptor)this.typeAliasDescriptors.invoke(var1.getTypeAliasName());
         var2 = var3;
         if (var3 == null) {
            var2 = (ClassifierDescriptor)typeConstructor$notFoundClass(this, var1, var1.getTypeAliasName());
         }
      }

      TypeConstructor var7 = var2.getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var7, "classifier.typeConstructor");
      return var7;
   }

   private static final ClassDescriptor typeConstructor$notFoundClass(TypeDeserializer var0, ProtoBuf.Type var1, int var2) {
      ClassId var3 = NameResolverUtilKt.getClassId(var0.c.getNameResolver(), var2);
      List var4 = SequencesKt.toMutableList(SequencesKt.map(SequencesKt.generateSequence(var1, (Function1)(new Function1<ProtoBuf.Type, ProtoBuf.Type>(var0) {
         final TypeDeserializer this$0;

         {
            this.this$0 = var1;
         }

         public final ProtoBuf.Type invoke(ProtoBuf.Type var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return ProtoTypeTableUtilKt.outerType(var1, this.this$0.c.getTypeTable());
         }
      })), (Function1)null.INSTANCE));
      var2 = SequencesKt.count(SequencesKt.generateSequence(var3, (Function1)null.INSTANCE));

      while(var4.size() < var2) {
         var4.add(0);
      }

      return var0.c.getComponents().getNotFoundClasses().getClass(var3, var4);
   }

   public final List<TypeParameterDescriptor> getOwnTypeParameters() {
      return CollectionsKt.toList((Iterable)this.typeParameterDescriptors.values());
   }

   public final SimpleType simpleType(ProtoBuf.Type var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      SimpleType var6;
      if (var1.hasClassName()) {
         var6 = this.computeLocalClassifierReplacementType(var1.getClassName());
      } else if (var1.hasTypeAliasName()) {
         var6 = this.computeLocalClassifierReplacementType(var1.getTypeAliasName());
      } else {
         var6 = null;
      }

      if (var6 != null) {
         return var6;
      } else {
         TypeConstructor var15 = this.typeConstructor(var1);
         boolean var5 = ErrorUtils.isError((DeclarationDescriptor)var15.getDeclarationDescriptor());
         boolean var4 = true;
         if (var5) {
            return (SimpleType)ErrorUtils.INSTANCE.createErrorType(ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, var15, var15.toString());
         } else {
            DeserializedAnnotations var7 = new DeserializedAnnotations(this.c.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this, var1) {
               final ProtoBuf.Type $proto;
               final TypeDeserializer this$0;

               {
                  this.this$0 = var1;
                  this.$proto = var2;
               }

               public final List<AnnotationDescriptor> invoke() {
                  return this.this$0.c.getComponents().getAnnotationAndConstantLoader().loadTypeAnnotations(this.$proto, this.this$0.c.getNameResolver());
               }
            }));
            TypeAttributes var8 = this.toAttributes(this.c.getComponents().getTypeAttributeTranslators(), (Annotations)var7, var15, this.c.getContainingDeclaration());
            Iterable var10 = (Iterable)simpleType$collectAllArguments(var1, this);
            Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10)));
            Iterator var25 = var10.iterator();

            for(int var3 = 0; var25.hasNext(); ++var3) {
               Object var11 = var25.next();
               if (var3 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               ProtoBuf.Type.Argument var27 = (ProtoBuf.Type.Argument)var11;
               List var12 = var15.getParameters();
               Intrinsics.checkNotNullExpressionValue(var12, "constructor.parameters");
               var9.add(this.typeArgument((TypeParameterDescriptor)CollectionsKt.getOrNull(var12, var3), var27));
            }

            List var23 = CollectionsKt.toList((Iterable)((List)var9));
            ClassifierDescriptor var26 = var15.getDeclarationDescriptor();
            SimpleType var17;
            if (var2 && var26 instanceof TypeAliasDescriptor) {
               KotlinTypeFactory var20 = KotlinTypeFactory.INSTANCE;
               SimpleType var21 = KotlinTypeFactory.computeExpandedType((TypeAliasDescriptor)var26, var23);
               TypeAttributes var22 = this.toAttributes(this.c.getComponents().getTypeAttributeTranslators(), Annotations.Companion.create(CollectionsKt.plus((Iterable)var7, (Iterable)var21.getAnnotations())), var15, this.c.getContainingDeclaration());
               var2 = var4;
               if (!KotlinTypeKt.isNullable((KotlinType)var21)) {
                  if (var1.getNullable()) {
                     var2 = var4;
                  } else {
                     var2 = false;
                  }
               }

               var6 = var21.makeNullableAsSpecified(var2).replaceAttributes(var22);
            } else {
               Boolean var16 = Flags.SUSPEND_TYPE.get(var1.getFlags());
               Intrinsics.checkNotNullExpressionValue(var16, "SUSPEND_TYPE.get(proto.flags)");
               if (var16) {
                  var6 = this.createSuspendFunctionType(var8, var15, var23, var1.getNullable());
               } else {
                  var17 = KotlinTypeFactory.simpleType$default(var8, var15, var23, var1.getNullable(), (KotlinTypeRefiner)null, 16, (Object)null);
                  Boolean var18 = Flags.DEFINITELY_NOT_NULL_TYPE.get(var1.getFlags());
                  Intrinsics.checkNotNullExpressionValue(var18, "DEFINITELY_NOT_NULL_TYPE.get(proto.flags)");
                  var6 = var17;
                  if (var18) {
                     DefinitelyNotNullType var19 = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$default(DefinitelyNotNullType.Companion, (UnwrappedType)var17, false, 2, (Object)null);
                     if (var19 == null) {
                        StringBuilder var13 = new StringBuilder();
                        var13.append("null DefinitelyNotNullType for '");
                        var13.append(var17);
                        var13.append('\'');
                        throw new IllegalStateException(var13.toString().toString());
                     }

                     var6 = (SimpleType)var19;
                  }
               }
            }

            ProtoBuf.Type var24 = ProtoTypeTableUtilKt.abbreviatedType(var1, this.c.getTypeTable());
            var17 = var6;
            if (var24 != null) {
               var17 = SpecialTypesKt.withAbbreviation(var6, this.simpleType(var24, false));
               if (var17 == null) {
                  var17 = var6;
               }
            }

            if (var1.hasClassName()) {
               ClassId var14 = NameResolverUtilKt.getClassId(this.c.getNameResolver(), var1.getClassName());
               return this.c.getComponents().getPlatformDependentTypeTransformer().transformPlatformType(var14, var17);
            } else {
               return var17;
            }
         }
      }
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.debugName);
      String var1;
      if (this.parent == null) {
         var1 = "";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(". Child of ");
         var3.append(this.parent.debugName);
         var1 = var3.toString();
      }

      var2.append(var1);
      return var2.toString();
   }

   public final KotlinType type(ProtoBuf.Type var1) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      if (var1.hasFlexibleTypeCapabilitiesId()) {
         String var2 = this.c.getNameResolver().getString(var1.getFlexibleTypeCapabilitiesId());
         SimpleType var3 = simpleType$default(this, var1, false, 2, (Object)null);
         ProtoBuf.Type var4 = ProtoTypeTableUtilKt.flexibleUpperBound(var1, this.c.getTypeTable());
         Intrinsics.checkNotNull(var4);
         SimpleType var5 = simpleType$default(this, var4, false, 2, (Object)null);
         return this.c.getComponents().getFlexibleTypeDeserializer().create(var1, var2, var3, var5);
      } else {
         return (KotlinType)this.simpleType(var1, true);
      }
   }
}
