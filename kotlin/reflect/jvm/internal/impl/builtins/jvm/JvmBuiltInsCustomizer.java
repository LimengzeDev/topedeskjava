package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {
   static final KProperty<Object>[] $$delegatedProperties;
   private final NotNullLazyValue cloneableType$delegate;
   private final JavaToKotlinClassMapper j2kClassMapper;
   private final CacheWithNotNullValues<FqName, ClassDescriptor> javaAnalogueClassesWithCustomSupertypeCache;
   private final KotlinType mockSerializableType;
   private final ModuleDescriptor moduleDescriptor;
   private final NotNullLazyValue notConsideredDeprecation$delegate;
   private final NotNullLazyValue settings$delegate;

   static {
      Class var0 = JvmBuiltInsCustomizer.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;")))};
   }

   public JvmBuiltInsCustomizer(ModuleDescriptor var1, StorageManager var2, Function0<JvmBuiltIns.Settings> var3) {
      Intrinsics.checkNotNullParameter(var1, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "settingsComputation");
      super();
      this.moduleDescriptor = var1;
      this.j2kClassMapper = JavaToKotlinClassMapper.INSTANCE;
      this.settings$delegate = var2.createLazyValue(var3);
      this.mockSerializableType = this.createMockJavaIoSerializableType(var2);
      this.cloneableType$delegate = var2.createLazyValue((Function0)(new Function0<SimpleType>(this, var2) {
         final StorageManager $storageManager;
         final JvmBuiltInsCustomizer this$0;

         {
            this.this$0 = var1;
            this.$storageManager = var2;
         }

         public final SimpleType invoke() {
            return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.this$0.getSettings().getOwnerModuleDescriptor(), JvmBuiltInClassDescriptorFactory.Companion.getCLONEABLE_CLASS_ID(), new NotFoundClasses(this.$storageManager, this.this$0.getSettings().getOwnerModuleDescriptor())).getDefaultType();
         }
      }));
      this.javaAnalogueClassesWithCustomSupertypeCache = var2.createCacheWithNotNullValues();
      this.notConsideredDeprecation$delegate = var2.createLazyValue((Function0)(new Function0<Annotations>(this) {
         final JvmBuiltInsCustomizer this$0;

         {
            this.this$0 = var1;
         }

         public final Annotations invoke() {
            AnnotationDescriptor var1 = AnnotationUtilKt.createDeprecatedAnnotation$default(this.this$0.moduleDescriptor.getBuiltIns(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", (String)null, (String)null, 6, (Object)null);
            return Annotations.Companion.create(CollectionsKt.listOf(var1));
         }
      }));
   }

   private final SimpleFunctionDescriptor createCloneForArray(DeserializedClassDescriptor var1, SimpleFunctionDescriptor var2) {
      FunctionDescriptor.CopyBuilder var4 = var2.newCopyBuilder();
      var4.setOwner((DeclarationDescriptor)var1);
      var4.setVisibility(DescriptorVisibilities.PUBLIC);
      var4.setReturnType((KotlinType)var1.getDefaultType());
      var4.setDispatchReceiverParameter(var1.getThisAsReceiverParameter());
      FunctionDescriptor var3 = var4.build();
      Intrinsics.checkNotNull(var3);
      return (SimpleFunctionDescriptor)var3;
   }

   private final KotlinType createMockJavaIoSerializableType(StorageManager var1) {
      PackageFragmentDescriptorImpl var2 = new PackageFragmentDescriptorImpl(this.moduleDescriptor, new FqName("java.io")) {
         public MemberScope.Empty getMemberScope() {
            return MemberScope.Empty.INSTANCE;
         }
      };
      List var3 = CollectionsKt.listOf(new LazyWrappedType(var1, (Function0)(new Function0<KotlinType>(this) {
         final JvmBuiltInsCustomizer this$0;

         {
            this.this$0 = var1;
         }

         public final KotlinType invoke() {
            SimpleType var1 = this.this$0.moduleDescriptor.getBuiltIns().getAnyType();
            Intrinsics.checkNotNullExpressionValue(var1, "moduleDescriptor.builtIns.anyType");
            return (KotlinType)var1;
         }
      })));
      ClassDescriptorImpl var4 = new ClassDescriptorImpl((DeclarationDescriptor)var2, Name.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, (Collection)var3, SourceElement.NO_SOURCE, false, var1);
      var4.initialize((MemberScope)MemberScope.Empty.INSTANCE, SetsKt.emptySet(), (ClassConstructorDescriptor)null);
      SimpleType var5 = var4.getDefaultType();
      Intrinsics.checkNotNullExpressionValue(var5, "mockSerializableClass.defaultType");
      return (KotlinType)var5;
   }

   private final Collection<SimpleFunctionDescriptor> getAdditionalFunctions(ClassDescriptor var1, Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      LazyJavaClassDescriptor var8 = this.getJavaAnalogue(var1);
      if (var8 == null) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         JavaToKotlinClassMapper var6 = this.j2kClassMapper;
         DeclarationDescriptor var7 = (DeclarationDescriptor)var8;
         Iterable var11 = (Iterable)var6.mapPlatformClass(DescriptorUtilsKt.getFqNameSafe(var7), FallbackBuiltIns.Companion.getInstance());
         ClassDescriptor var9 = (ClassDescriptor)CollectionsKt.lastOrNull(var11);
         if (var9 == null) {
            return (Collection)CollectionsKt.emptyList();
         } else {
            SmartSet.Companion var10 = SmartSet.Companion;
            Collection var16 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            Iterator var26 = var11.iterator();

            while(var26.hasNext()) {
               var16.add(DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)((ClassDescriptor)var26.next())));
            }

            SmartSet var17 = var10.create((Collection)((List)var16));
            boolean var5 = this.j2kClassMapper.isMutable(var1);
            MemberScope var12 = ((ClassDescriptor)this.javaAnalogueClassesWithCustomSupertypeCache.computeIfAbsent(DescriptorUtilsKt.getFqNameSafe(var7), (Function0)(new Function0<ClassDescriptor>(var8, var9) {
               final LazyJavaClassDescriptor $javaAnalogueDescriptor;
               final ClassDescriptor $kotlinMutableClassIfContainer;

               {
                  this.$javaAnalogueDescriptor = var1;
                  this.$kotlinMutableClassIfContainer = var2;
               }

               public final ClassDescriptor invoke() {
                  LazyJavaClassDescriptor var2 = this.$javaAnalogueDescriptor;
                  JavaResolverCache var1 = JavaResolverCache.EMPTY;
                  Intrinsics.checkNotNullExpressionValue(var1, "EMPTY");
                  return (ClassDescriptor)var2.copy$descriptors_jvm(var1, this.$kotlinMutableClassIfContainer);
               }
            }))).getUnsubstitutedMemberScope();
            Intrinsics.checkNotNullExpressionValue(var12, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
            Iterable var14 = (Iterable)var2.invoke(var12);
            Collection var13 = (Collection)(new ArrayList());
            Iterator var18 = var14.iterator();

            while(var18.hasNext()) {
               boolean var3;
               Object var15;
               label58: {
                  var15 = var18.next();
                  SimpleFunctionDescriptor var19 = (SimpleFunctionDescriptor)var15;
                  CallableMemberDescriptor.Kind var23 = var19.getKind();
                  CallableMemberDescriptor.Kind var20 = CallableMemberDescriptor.Kind.DECLARATION;
                  boolean var4 = true;
                  if (var23 == var20 && var19.getVisibility().isPublicAPI() && !KotlinBuiltIns.isDeprecated((DeclarationDescriptor)var19)) {
                     label75: {
                        Collection var21 = var19.getOverriddenDescriptors();
                        Intrinsics.checkNotNullExpressionValue(var21, "analogueMember.overriddenDescriptors");
                        Iterable var22 = (Iterable)var21;
                        if (!(var22 instanceof Collection) || !((Collection)var22).isEmpty()) {
                           Iterator var24 = var22.iterator();

                           while(var24.hasNext()) {
                              DeclarationDescriptor var25 = ((FunctionDescriptor)var24.next()).getContainingDeclaration();
                              Intrinsics.checkNotNullExpressionValue(var25, "it.containingDeclaration");
                              if (var17.contains(DescriptorUtilsKt.getFqNameSafe(var25))) {
                                 var3 = true;
                                 break label75;
                              }
                           }
                        }

                        var3 = false;
                     }

                     if (!var3 && !this.isMutabilityViolation(var19, var5)) {
                        var3 = var4;
                        break label58;
                     }
                  }

                  var3 = false;
               }

               if (var3) {
                  var13.add(var15);
               }
            }

            return (Collection)((List)var13);
         }
      }
   }

   private final SimpleType getCloneableType() {
      return (SimpleType)StorageKt.getValue((NotNullLazyValue)this.cloneableType$delegate, this, $$delegatedProperties[1]);
   }

   private static final boolean getConstructors$isEffectivelyTheSameAs(ConstructorDescriptor var0, TypeSubstitutor var1, ConstructorDescriptor var2) {
      boolean var3;
      if (OverridingUtil.getBothWaysOverridability((CallableDescriptor)var0, (CallableDescriptor)var2.substitute(var1)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private final LazyJavaClassDescriptor getJavaAnalogue(ClassDescriptor var1) {
      boolean var2 = KotlinBuiltIns.isAny(var1);
      Object var3 = null;
      if (var2) {
         return null;
      } else {
         DeclarationDescriptor var5 = (DeclarationDescriptor)var1;
         if (!KotlinBuiltIns.isUnderKotlinPackage(var5)) {
            return null;
         } else {
            FqNameUnsafe var6 = DescriptorUtilsKt.getFqNameUnsafe(var5);
            if (!var6.isSafe()) {
               return null;
            } else {
               ClassId var4 = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(var6);
               LazyJavaClassDescriptor var7 = (LazyJavaClassDescriptor)var3;
               if (var4 != null) {
                  FqName var8 = var4.asSingleFqName();
                  if (var8 == null) {
                     var7 = (LazyJavaClassDescriptor)var3;
                  } else {
                     ClassDescriptor var9 = DescriptorUtilKt.resolveClassByFqName(this.getSettings().getOwnerModuleDescriptor(), var8, (LookupLocation)NoLookupLocation.FROM_BUILTINS);
                     var7 = (LazyJavaClassDescriptor)var3;
                     if (var9 instanceof LazyJavaClassDescriptor) {
                        var7 = (LazyJavaClassDescriptor)var9;
                     }
                  }
               }

               return var7;
            }
         }
      }
   }

   private final JDKMemberStatus getJdkMethodStatus(FunctionDescriptor var1) {
      DeclarationDescriptor var2 = var1.getContainingDeclaration();
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
      ClassDescriptor var6 = (ClassDescriptor)var2;
      String var4 = MethodSignatureMappingKt.computeJvmDescriptor$default(var1, false, false, 3, (Object)null);
      Ref.ObjectRef var3 = new Ref.ObjectRef();
      Object var5 = DFS.dfs((Collection)CollectionsKt.listOf(var6), (DFS.Neighbors)(new DFS.Neighbors(this) {
         final JvmBuiltInsCustomizer this$0;

         {
            this.this$0 = var1;
         }

         public final Iterable<ClassDescriptor> getNeighbors(ClassDescriptor var1) {
            Collection var6 = var1.getTypeConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var6, "it.typeConstructor.supertypes");
            Iterable var7 = (Iterable)var6;
            JvmBuiltInsCustomizer var3 = this.this$0;
            Collection var4 = (Collection)(new ArrayList());
            Iterator var5 = var7.iterator();

            while(var5.hasNext()) {
               ClassifierDescriptor var8 = ((KotlinType)var5.next()).getConstructor().getDeclarationDescriptor();
               LazyJavaClassDescriptor var2 = null;
               if (var8 != null) {
                  var8 = var8.getOriginal();
               } else {
                  var8 = null;
               }

               if (var8 instanceof ClassDescriptor) {
                  var1 = (ClassDescriptor)var8;
               } else {
                  var1 = null;
               }

               if (var1 != null) {
                  var2 = var3.getJavaAnalogue(var1);
               }

               if (var2 != null) {
                  var4.add(var2);
               }
            }

            return (Iterable)((List)var4);
         }
      }), (DFS.NodeHandler)(new DFS.AbstractNodeHandler<ClassDescriptor, JDKMemberStatus>(var4, var3) {
         final String $jvmDescriptor;
         final Ref.ObjectRef<JDKMemberStatus> $result;

         {
            this.$jvmDescriptor = var1;
            this.$result = var2;
         }

         public boolean beforeChildren(ClassDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "javaClassDescriptor");
            String var3 = MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, var1, this.$jvmDescriptor);
            if (JvmBuiltInsSignatures.INSTANCE.getHIDDEN_METHOD_SIGNATURES().contains(var3)) {
               this.$result.element = JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN;
            } else if (JvmBuiltInsSignatures.INSTANCE.getVISIBLE_METHOD_SIGNATURES().contains(var3)) {
               this.$result.element = JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE;
            } else if (JvmBuiltInsSignatures.INSTANCE.getDROP_LIST_METHOD_SIGNATURES().contains(var3)) {
               this.$result.element = JvmBuiltInsCustomizer.JDKMemberStatus.DROP;
            }

            boolean var2;
            if (this.$result.element == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public JDKMemberStatus result() {
            JDKMemberStatus var2 = (JDKMemberStatus)this.$result.element;
            JDKMemberStatus var1 = var2;
            if (var2 == null) {
               var1 = JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED;
            }

            return var1;
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var5, "private fun FunctionDesc…ERED\n            })\n    }");
      return (JDKMemberStatus)var5;
   }

   private final Annotations getNotConsideredDeprecation() {
      return (Annotations)StorageKt.getValue((NotNullLazyValue)this.notConsideredDeprecation$delegate, this, $$delegatedProperties[2]);
   }

   private final JvmBuiltIns.Settings getSettings() {
      return (JvmBuiltIns.Settings)StorageKt.getValue((NotNullLazyValue)this.settings$delegate, this, $$delegatedProperties[0]);
   }

   private final boolean isMutabilityViolation(SimpleFunctionDescriptor var1, boolean var2) {
      DeclarationDescriptor var3 = var1.getContainingDeclaration();
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
      ClassDescriptor var6 = (ClassDescriptor)var3;
      String var4 = MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)var1, false, false, 3, (Object)null);
      if (var2 ^ JvmBuiltInsSignatures.INSTANCE.getMUTABLE_METHOD_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, var6, var4))) {
         return true;
      } else {
         Boolean var5 = DFS.ifAny((Collection)CollectionsKt.listOf(var1), (DFS.Neighbors)null.INSTANCE, (Function1)(new Function1<CallableMemberDescriptor, Boolean>(this) {
            final JvmBuiltInsCustomizer this$0;

            {
               this.this$0 = var1;
            }

            public final Boolean invoke(CallableMemberDescriptor var1) {
               boolean var2;
               if (var1.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
                  JavaToKotlinClassMapper var3 = this.this$0.j2kClassMapper;
                  DeclarationDescriptor var4 = var1.getContainingDeclaration();
                  Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                  if (var3.isMutable((ClassDescriptor)var4)) {
                     var2 = true;
                     return var2;
                  }
               }

               var2 = false;
               return var2;
            }
         }));
         Intrinsics.checkNotNullExpressionValue(var5, "private fun SimpleFuncti…scriptor)\n        }\n    }");
         return var5;
      }
   }

   private final boolean isTrivialCopyConstructorFor(ConstructorDescriptor var1, ClassDescriptor var2) {
      int var3 = var1.getValueParameters().size();
      boolean var4 = true;
      if (var3 == 1) {
         List var5 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "valueParameters");
         ClassifierDescriptor var6 = ((ValueParameterDescriptor)CollectionsKt.single(var5)).getType().getConstructor().getDeclarationDescriptor();
         FqNameUnsafe var7;
         if (var6 != null) {
            var7 = DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)var6);
         } else {
            var7 = null;
         }

         if (Intrinsics.areEqual(var7, DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)var2))) {
            return var4;
         }
      }

      var4 = false;
      return var4;
   }

   public Collection<ClassConstructorDescriptor> getConstructors(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      if (var1.getKind() == ClassKind.CLASS && this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         LazyJavaClassDescriptor var9 = this.getJavaAnalogue(var1);
         if (var9 == null) {
            return (Collection)CollectionsKt.emptyList();
         } else {
            ClassDescriptor var8 = JavaToKotlinClassMapper.mapJavaToKotlin$default(this.j2kClassMapper, DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)var9), FallbackBuiltIns.Companion.getInstance(), (Integer)null, 4, (Object)null);
            if (var8 == null) {
               return (Collection)CollectionsKt.emptyList();
            } else {
               ClassDescriptor var6 = (ClassDescriptor)var9;
               TypeSubstitutor var7 = MappingUtilKt.createMappedTypeParametersSubstitution(var8, var6).buildSubstitutor();
               Iterable var10 = (Iterable)var9.getConstructors();
               Collection var16 = (Collection)(new ArrayList());
               Iterator var19 = var10.iterator();

               while(true) {
                  boolean var5 = var19.hasNext();
                  boolean var4 = false;
                  if (!var5) {
                     Iterable var17 = (Iterable)((List)var16);
                     Collection var15 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10)));
                     Iterator var18 = var17.iterator();

                     while(var18.hasNext()) {
                        ClassConstructorDescriptor var20 = (ClassConstructorDescriptor)var18.next();
                        FunctionDescriptor.CopyBuilder var22 = var20.newCopyBuilder();
                        var22.setOwner((DeclarationDescriptor)var1);
                        var22.setReturnType((KotlinType)var1.getDefaultType());
                        var22.setPreserveSourceElement();
                        var22.setSubstitution(var7.getSubstitution());
                        if (!JvmBuiltInsSignatures.INSTANCE.getVISIBLE_CONSTRUCTOR_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, var6, MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)var20, false, false, 3, (Object)null)))) {
                           var22.setAdditionalAnnotations(this.getNotConsideredDeprecation());
                        }

                        FunctionDescriptor var21 = var22.build();
                        Intrinsics.checkNotNull(var21, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                        var15.add((ClassConstructorDescriptor)var21);
                     }

                     return (Collection)((List)var15);
                  }

                  Object var12 = var19.next();
                  ClassConstructorDescriptor var11 = (ClassConstructorDescriptor)var12;
                  boolean var3 = var4;
                  if (var11.getVisibility().isPublicAPI()) {
                     boolean var2;
                     label83: {
                        Collection var13 = var8.getConstructors();
                        Intrinsics.checkNotNullExpressionValue(var13, "defaultKotlinVersion.constructors");
                        Iterable var23 = (Iterable)var13;
                        if (!(var23 instanceof Collection) || !((Collection)var23).isEmpty()) {
                           Iterator var24 = var23.iterator();

                           while(var24.hasNext()) {
                              ClassConstructorDescriptor var14 = (ClassConstructorDescriptor)var24.next();
                              Intrinsics.checkNotNullExpressionValue(var14, "it");
                              if (getConstructors$isEffectivelyTheSameAs((ConstructorDescriptor)var14, var7, (ConstructorDescriptor)var11)) {
                                 var2 = false;
                                 break label83;
                              }
                           }
                        }

                        var2 = true;
                     }

                     var3 = var4;
                     if (var2) {
                        var3 = var4;
                        if (!this.isTrivialCopyConstructorFor((ConstructorDescriptor)var11, var1)) {
                           var3 = var4;
                           if (!KotlinBuiltIns.isDeprecated((DeclarationDescriptor)var11)) {
                              var3 = var4;
                              if (!JvmBuiltInsSignatures.INSTANCE.getHIDDEN_CONSTRUCTOR_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, var6, MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)var11, false, false, 3, (Object)null)))) {
                                 var3 = true;
                              }
                           }
                        }
                     }
                  }

                  if (var3) {
                     var16.add(var12);
                  }
               }
            }
         }
      } else {
         return (Collection)CollectionsKt.emptyList();
      }
   }

   public Collection<SimpleFunctionDescriptor> getFunctions(Name var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "classDescriptor");
      boolean var4 = Intrinsics.areEqual(var1, CloneableClassScope.Companion.getCLONE_NAME());
      boolean var3 = true;
      if (var4 && var2 instanceof DeserializedClassDescriptor && KotlinBuiltIns.isArrayOrPrimitiveArray(var2)) {
         DeserializedClassDescriptor var11 = (DeserializedClassDescriptor)var2;
         List var14 = var11.getClassProto().getFunctionList();
         Intrinsics.checkNotNullExpressionValue(var14, "classDescriptor.classProto.functionList");
         Iterable var15 = (Iterable)var14;
         if (!(var15 instanceof Collection) || !((Collection)var15).isEmpty()) {
            Iterator var16 = var15.iterator();

            while(var16.hasNext()) {
               ProtoBuf.Function var17 = (ProtoBuf.Function)var16.next();
               if (Intrinsics.areEqual(NameResolverUtilKt.getName(var11.getC().getNameResolver(), var17.getName()), CloneableClassScope.Companion.getCLONE_NAME())) {
                  return var3 ? (Collection)CollectionsKt.emptyList() : (Collection)CollectionsKt.listOf(this.createCloneForArray(var11, (SimpleFunctionDescriptor)CollectionsKt.single((Iterable)this.getCloneableType().getMemberScope().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.FROM_BUILTINS))));
               }
            }
         }

         var3 = false;
         return var3 ? (Collection)CollectionsKt.emptyList() : (Collection)CollectionsKt.listOf(this.createCloneForArray(var11, (SimpleFunctionDescriptor)CollectionsKt.single((Iterable)this.getCloneableType().getMemberScope().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.FROM_BUILTINS))));
      } else if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         return (Collection)CollectionsKt.emptyList();
      } else {
         Iterable var8 = (Iterable)this.getAdditionalFunctions(var2, (Function1)(new Function1<MemberScope, Collection<? extends SimpleFunctionDescriptor>>(var1) {
            final Name $name;

            {
               this.$name = var1;
            }

            public final Collection<SimpleFunctionDescriptor> invoke(MemberScope var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return var1.getContributedFunctions(this.$name, (LookupLocation)NoLookupLocation.FROM_BUILTINS);
            }
         }));
         Collection var5 = (Collection)(new ArrayList());
         Iterator var6 = var8.iterator();

         while(var6.hasNext()) {
            SimpleFunctionDescriptor var9;
            label61: {
               var9 = (SimpleFunctionDescriptor)var6.next();
               DeclarationDescriptor var7 = var9.getContainingDeclaration();
               Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
               FunctionDescriptor var18 = var9.substitute(MappingUtilKt.createMappedTypeParametersSubstitution((ClassDescriptor)var7, var2).buildSubstitutor());
               Intrinsics.checkNotNull(var18, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
               FunctionDescriptor.CopyBuilder var19 = ((SimpleFunctionDescriptor)var18).newCopyBuilder();
               var19.setOwner((DeclarationDescriptor)var2);
               var19.setDispatchReceiverParameter(var2.getThisAsReceiverParameter());
               var19.setPreserveSourceElement();
               JDKMemberStatus var10 = this.getJdkMethodStatus((FunctionDescriptor)var9);
               int var13 = JvmBuiltInsCustomizer.WhenMappings.$EnumSwitchMapping$0[var10.ordinal()];
               var9 = null;
               if (var13 != 1) {
                  if (var13 != 2) {
                     if (var13 == 3) {
                        break label61;
                     }
                  } else {
                     var19.setAdditionalAnnotations(this.getNotConsideredDeprecation());
                  }
               } else {
                  if (ModalityUtilsKt.isFinalClass(var2)) {
                     break label61;
                  }

                  var19.setHiddenForResolutionEverywhereBesideSupercalls();
               }

               FunctionDescriptor var12 = var19.build();
               Intrinsics.checkNotNull(var12);
               var9 = (SimpleFunctionDescriptor)var12;
            }

            if (var9 != null) {
               var5.add(var9);
            }
         }

         return (Collection)((List)var5);
      }
   }

   public Set<Name> getFunctionsNames(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         return SetsKt.emptySet();
      } else {
         LazyJavaClassDescriptor var3 = this.getJavaAnalogue(var1);
         Set var5;
         if (var3 != null) {
            LazyJavaClassMemberScope var4 = var3.getUnsubstitutedMemberScope();
            if (var4 != null) {
               Set var2 = var4.getFunctionNames();
               var5 = var2;
               if (var2 != null) {
                  return var5;
               }
            }
         }

         var5 = SetsKt.emptySet();
         return var5;
      }
   }

   public Collection<KotlinType> getSupertypes(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      FqNameUnsafe var2 = DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)var1);
      Collection var4;
      if (JvmBuiltInsSignatures.INSTANCE.isArrayOrPrimitiveArray(var2)) {
         SimpleType var3 = this.getCloneableType();
         Intrinsics.checkNotNullExpressionValue(var3, "cloneableType");
         var4 = (Collection)CollectionsKt.listOf(new KotlinType[]{(KotlinType)var3, this.mockSerializableType});
      } else if (JvmBuiltInsSignatures.INSTANCE.isSerializableInJava(var2)) {
         var4 = (Collection)CollectionsKt.listOf(this.mockSerializableType);
      } else {
         var4 = (Collection)CollectionsKt.emptyList();
      }

      return var4;
   }

   public boolean isFunctionAvailable(ClassDescriptor var1, SimpleFunctionDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      Intrinsics.checkNotNullParameter(var2, "functionDescriptor");
      LazyJavaClassDescriptor var4 = this.getJavaAnalogue(var1);
      boolean var3 = true;
      if (var4 == null) {
         return true;
      } else if (!var2.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME())) {
         return true;
      } else if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         return false;
      } else {
         String var5 = MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)var2, false, false, 3, (Object)null);
         LazyJavaClassMemberScope var9 = var4.getUnsubstitutedMemberScope();
         Name var6 = var2.getName();
         Intrinsics.checkNotNullExpressionValue(var6, "functionDescriptor.name");
         Iterable var7 = (Iterable)var9.getContributedFunctions(var6, (LookupLocation)NoLookupLocation.FROM_BUILTINS);
         if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
            Iterator var8 = var7.iterator();

            while(var8.hasNext()) {
               if (Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)((SimpleFunctionDescriptor)var8.next()), false, false, 3, (Object)null), var5)) {
                  return var3;
               }
            }
         }

         var3 = false;
         return var3;
      }
   }

   private static enum JDKMemberStatus {
      private static final JDKMemberStatus[] $VALUES = $values();
      DROP,
      HIDDEN,
      NOT_CONSIDERED,
      VISIBLE;

      // $FF: synthetic method
      private static final JDKMemberStatus[] $values() {
         return new JDKMemberStatus[]{HIDDEN, VISIBLE, NOT_CONSIDERED, DROP};
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[JvmBuiltInsCustomizer.JDKMemberStatus.values().length];
         var0[JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN.ordinal()] = 1;
         var0[JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 2;
         var0[JvmBuiltInsCustomizer.JDKMemberStatus.DROP.ordinal()] = 3;
         var0[JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
