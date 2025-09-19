package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public final class LazyJavaClassMemberScope extends LazyJavaScope {
   private final NotNullLazyValue<List<ClassConstructorDescriptor>> constructors;
   private final NotNullLazyValue<Map<Name, JavaField>> enumEntryIndex;
   private final JavaClass jClass;
   private final NotNullLazyValue<Set<Name>> nestedClassIndex;
   private final MemoizedFunctionToNullable<Name, ClassDescriptorBase> nestedClasses;
   private final ClassDescriptor ownerDescriptor;
   private final boolean skipRefinement;

   public LazyJavaClassMemberScope(LazyJavaResolverContext var1, ClassDescriptor var2, JavaClass var3, boolean var4, LazyJavaClassMemberScope var5) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "ownerDescriptor");
      Intrinsics.checkNotNullParameter(var3, "jClass");
      super(var1, (LazyJavaScope)var5);
      this.ownerDescriptor = var2;
      this.jClass = var3;
      this.skipRefinement = var4;
      this.constructors = var1.getStorageManager().createLazyValue((Function0)(new Function0<List<? extends ClassConstructorDescriptor>>(this, var1) {
         final LazyJavaResolverContext $c;
         final LazyJavaClassMemberScope this$0;

         {
            this.this$0 = var1;
            this.$c = var2;
         }

         public final List<ClassConstructorDescriptor> invoke() {
            Collection var3 = this.this$0.jClass.getConstructors();
            ArrayList var2 = new ArrayList(var3.size());
            Iterator var8 = var3.iterator();

            while(var8.hasNext()) {
               JavaConstructor var4 = (JavaConstructor)var8.next();
               var2.add(this.this$0.resolveConstructor(var4));
            }

            if (this.this$0.jClass.isRecord()) {
               boolean var1;
               ClassConstructorDescriptor var9;
               label46: {
                  var9 = this.this$0.createDefaultRecordConstructor();
                  FunctionDescriptor var10 = (FunctionDescriptor)var9;
                  var1 = false;
                  String var11 = MethodSignatureMappingKt.computeJvmDescriptor$default(var10, false, false, 2, (Object)null);
                  Iterable var5 = (Iterable)var2;
                  if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
                     Iterator var13 = var5.iterator();

                     while(var13.hasNext()) {
                        if (Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)((ClassConstructorDescriptor)var13.next()), false, false, 2, (Object)null), var11)) {
                           break label46;
                        }
                     }
                  }

                  var1 = true;
               }

               if (var1) {
                  var2.add(var9);
                  this.$c.getComponents().getJavaResolverCache().recordConstructor((JavaElement)this.this$0.jClass, (ConstructorDescriptor)var9);
               }
            }

            this.$c.getComponents().getSyntheticPartsProvider().generateConstructors(this.this$0.getOwnerDescriptor(), (List)var2);
            SignatureEnhancement var12 = this.$c.getComponents().getSignatureEnhancement();
            LazyJavaResolverContext var14 = this.$c;
            var3 = (Collection)var2;
            LazyJavaClassMemberScope var6 = this.this$0;
            Collection var7 = var3;
            if (var3.isEmpty()) {
               var7 = (Collection)CollectionsKt.listOfNotNull(var6.createDefaultConstructor());
            }

            return CollectionsKt.toList((Iterable)var12.enhanceSignatures(var14, var7));
         }
      }));
      this.nestedClassIndex = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaClassMemberScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return CollectionsKt.toSet((Iterable)this.this$0.jClass.getInnerClassNames());
         }
      }));
      this.enumEntryIndex = var1.getStorageManager().createLazyValue((Function0)(new Function0<Map<Name, ? extends JavaField>>(this) {
         final LazyJavaClassMemberScope this$0;

         {
            this.this$0 = var1;
         }

         public final Map<Name, JavaField> invoke() {
            Iterable var2 = (Iterable)this.this$0.jClass.getFields();
            Collection var1 = (Collection)(new ArrayList());
            Iterator var3 = var2.iterator();

            Object var5;
            while(var3.hasNext()) {
               var5 = var3.next();
               if (((JavaField)var5).isEnumEntry()) {
                  var1.add(var5);
               }
            }

            var2 = (Iterable)((List)var1);
            Map var4 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var2, 10)), 16)));
            var3 = var2.iterator();

            while(var3.hasNext()) {
               var5 = var3.next();
               var4.put(((JavaField)var5).getName(), var5);
            }

            return var4;
         }
      }));
      this.nestedClasses = var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<Name, ClassDescriptorBase>(this, var1) {
         final LazyJavaResolverContext $c;
         final LazyJavaClassMemberScope this$0;

         {
            this.this$0 = var1;
            this.$c = var2;
         }

         public final ClassDescriptorBase invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            boolean var2 = ((Set)this.this$0.nestedClassIndex.invoke()).contains(var1);
            EnumEntrySyntheticClassDescriptor var3 = null;
            JavaClassFinder var4 = null;
            ClassDescriptorBase var6;
            if (!var2) {
               JavaField var5 = (JavaField)((Map)this.this$0.enumEntryIndex.invoke()).get(var1);
               var3 = var4;
               if (var5 != null) {
                  NotNullLazyValue var9 = this.$c.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this.this$0) {
                     final LazyJavaClassMemberScope this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final Set<Name> invoke() {
                        return SetsKt.plus(this.this$0.getFunctionNames(), (Iterable)this.this$0.getVariableNames());
                     }
                  }));
                  var3 = EnumEntrySyntheticClassDescriptor.create(this.$c.getStorageManager(), this.this$0.getOwnerDescriptor(), var1, var9, LazyJavaAnnotationsKt.resolveAnnotations(this.$c, (JavaAnnotationOwner)var5), (SourceElement)this.$c.getComponents().getSourceElementFactory().source((JavaElement)var5));
               }

               var6 = (ClassDescriptorBase)var3;
            } else {
               var4 = this.$c.getComponents().getFinder();
               ClassId var12 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)this.this$0.getOwnerDescriptor());
               Intrinsics.checkNotNull(var12);
               ClassId var7 = var12.createNestedClassId(var1);
               Intrinsics.checkNotNullExpressionValue(var7, "ownerDescriptor.classId!…createNestedClassId(name)");
               JavaClass var10 = var4.findClass(new JavaClassFinder.Request(var7, (byte[])null, this.this$0.jClass, 2, (DefaultConstructorMarker)null));
               LazyJavaClassDescriptor var8 = var3;
               if (var10 != null) {
                  LazyJavaResolverContext var11 = this.$c;
                  var8 = new LazyJavaClassDescriptor(var11, (DeclarationDescriptor)this.this$0.getOwnerDescriptor(), var10, (ClassDescriptor)null, 8, (DefaultConstructorMarker)null);
                  var11.getComponents().getJavaClassesTracker().reportClass((JavaClassDescriptor)var8);
               }

               var6 = (ClassDescriptorBase)var8;
            }

            return var6;
         }
      }));
   }

   // $FF: synthetic method
   public LazyJavaClassMemberScope(LazyJavaResolverContext var1, ClassDescriptor var2, JavaClass var3, boolean var4, LazyJavaClassMemberScope var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   private final void addAnnotationValueParameter(List<ValueParameterDescriptor> var1, ConstructorDescriptor var2, int var3, JavaMethod var4, KotlinType var5, KotlinType var6) {
      CallableDescriptor var8 = (CallableDescriptor)var2;
      Annotations var9 = Annotations.Companion.getEMPTY();
      Name var10 = var4.getName();
      var5 = TypeUtils.makeNotNullable(var5);
      Intrinsics.checkNotNullExpressionValue(var5, "makeNotNullable(returnType)");
      boolean var7 = var4.getHasAnnotationParameterDefaultValue();
      KotlinType var11;
      if (var6 != null) {
         var11 = TypeUtils.makeNotNullable(var6);
      } else {
         var11 = null;
      }

      var1.add(new ValueParameterDescriptorImpl(var8, (ValueParameterDescriptor)null, var3, var9, var10, var5, var7, false, false, var11, (SourceElement)this.getC().getComponents().getSourceElementFactory().source((JavaElement)var4)));
   }

   private final void addFunctionFromSupertypes(Collection<SimpleFunctionDescriptor> var1, Name var2, Collection<? extends SimpleFunctionDescriptor> var3, boolean var4) {
      Collection var8 = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(var2, var3, var1, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
      Intrinsics.checkNotNullExpressionValue(var8, "resolveOverridesForNonSt….overridingUtil\n        )");
      if (!var4) {
         var1.addAll(var8);
      } else {
         Iterable var9 = (Iterable)var8;
         List var5 = CollectionsKt.plus(var1, var9);
         var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));

         SimpleFunctionDescriptor var10;
         for(Iterator var6 = var9.iterator(); var6.hasNext(); var3.add(var10)) {
            var10 = (SimpleFunctionDescriptor)var6.next();
            SimpleFunctionDescriptor var7 = (SimpleFunctionDescriptor)SpecialBuiltinMembers.getOverriddenSpecialBuiltin((CallableMemberDescriptor)var10);
            if (var7 == null) {
               Intrinsics.checkNotNullExpressionValue(var10, "resolvedOverride");
            } else {
               Intrinsics.checkNotNullExpressionValue(var10, "resolvedOverride");
               var10 = this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(var10, (CallableDescriptor)var7, (Collection)var5);
            }
         }

         var1.addAll((Collection)((List)var3));
      }

   }

   private final void addOverriddenSpecialMethods(Name var1, Collection<? extends SimpleFunctionDescriptor> var2, Collection<? extends SimpleFunctionDescriptor> var3, Collection<SimpleFunctionDescriptor> var4, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var5) {
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         SimpleFunctionDescriptor var6 = (SimpleFunctionDescriptor)var7.next();
         kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.obtainOverrideForBuiltinWithDifferentJvmName(var6, var5, var1, var2));
         kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.obtainOverrideForBuiltInWithErasedValueParametersInJava(var6, var5, var2));
         kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.obtainOverrideForSuspend(var6, var5));
      }

   }

   private final void addPropertyOverrideByMethod(Set<? extends PropertyDescriptor> var1, Collection<PropertyDescriptor> var2, Set<PropertyDescriptor> var3, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var4) {
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         PropertyDescriptor var6 = (PropertyDescriptor)var5.next();
         JavaPropertyDescriptor var7 = this.createPropertyDescriptorByMethods(var6, var4);
         if (var7 != null) {
            var2.add(var7);
            if (var3 != null) {
               var3.add(var6);
            }
            break;
         }
      }

   }

   private final void computeAnnotationProperties(Name var1, Collection<PropertyDescriptor> var2) {
      JavaMethod var3 = (JavaMethod)CollectionsKt.singleOrNull((Iterable)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).findMethodsByName(var1));
      if (var3 != null) {
         var2.add(createPropertyDescriptorWithDefaultGetter$default(this, var3, (KotlinType)null, Modality.FINAL, 2, (Object)null));
      }
   }

   private final Collection<KotlinType> computeSupertypes() {
      if (this.skipRefinement) {
         Collection var1 = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
         Intrinsics.checkNotNullExpressionValue(var1, "ownerDescriptor.typeConstructor.supertypes");
         return var1;
      } else {
         return this.getC().getComponents().getKotlinTypeChecker().getKotlinTypeRefiner().refineSupertypes(this.getOwnerDescriptor());
      }
   }

   private final List<ValueParameterDescriptor> createAnnotationConstructorParameters(ClassConstructorDescriptorImpl var1) {
      Collection var4 = this.jClass.getMethods();
      ArrayList var5 = new ArrayList(var4.size());
      TypeUsage var6 = TypeUsage.COMMON;
      byte var2 = 1;
      JavaTypeAttributes var14 = JavaTypeResolverKt.toAttributes$default(var6, true, (TypeParameterDescriptor)null, 2, (Object)null);
      Iterable var8 = (Iterable)var4;
      ArrayList var10 = new ArrayList();
      ArrayList var7 = new ArrayList();
      Iterator var9 = var8.iterator();

      while(var9.hasNext()) {
         Object var20 = var9.next();
         if (Intrinsics.areEqual(((JavaMethod)var20).getName(), JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
            var10.add(var20);
         } else {
            var7.add(var20);
         }
      }

      Pair var17 = new Pair(var10, var7);
      List var11 = (List)var17.component1();
      List var18 = (List)var17.component2();
      var11.size();
      JavaMethod var21 = (JavaMethod)CollectionsKt.firstOrNull(var11);
      if (var21 != null) {
         JavaType var23 = var21.getReturnType();
         Pair var13;
         if (var23 instanceof JavaArrayType) {
            JavaTypeResolver var12 = this.getC().getTypeResolver();
            JavaArrayType var24 = (JavaArrayType)var23;
            var13 = new Pair(var12.transformArrayType(var24, var14, true), this.getC().getTypeResolver().transformJavaType(var24.getComponentType(), var14));
         } else {
            var13 = new Pair(this.getC().getTypeResolver().transformJavaType(var23, var14), (Object)null);
         }

         KotlinType var25 = (KotlinType)var13.component1();
         KotlinType var15 = (KotlinType)var13.component2();
         this.addAnnotationValueParameter((List)var5, (ConstructorDescriptor)var1, 0, var21, var25, var15);
      }

      int var3 = 0;
      if (var21 == null) {
         var2 = 0;
      }

      for(Iterator var19 = var18.iterator(); var19.hasNext(); ++var3) {
         JavaMethod var16 = (JavaMethod)var19.next();
         KotlinType var22 = this.getC().getTypeResolver().transformJavaType(var16.getReturnType(), var14);
         this.addAnnotationValueParameter((List)var5, (ConstructorDescriptor)var1, var3 + var2, var16, var22, (KotlinType)null);
      }

      return (List)var5;
   }

   private final ClassConstructorDescriptor createDefaultConstructor() {
      boolean var1 = this.jClass.isAnnotationType();
      if ((this.jClass.isInterface() || !this.jClass.hasDefaultConstructor()) && !var1) {
         return null;
      } else {
         ClassDescriptor var3 = this.getOwnerDescriptor();
         JavaClassConstructorDescriptor var4 = JavaClassConstructorDescriptor.createJavaConstructor(var3, Annotations.Companion.getEMPTY(), true, (SourceElement)this.getC().getComponents().getSourceElementFactory().source((JavaElement)this.jClass));
         Intrinsics.checkNotNullExpressionValue(var4, "createJavaConstructor(\n ….source(jClass)\n        )");
         List var2;
         if (var1) {
            var2 = this.createAnnotationConstructorParameters((ClassConstructorDescriptorImpl)var4);
         } else {
            var2 = Collections.emptyList();
         }

         var4.setHasSynthesizedParameterNames(false);
         var4.initialize(var2, this.getConstructorVisibility(var3));
         var4.setHasStableParameterNames(true);
         var4.setReturnType((KotlinType)var3.getDefaultType());
         this.getC().getComponents().getJavaResolverCache().recordConstructor((JavaElement)this.jClass, (ConstructorDescriptor)var4);
         return (ClassConstructorDescriptor)var4;
      }
   }

   private final ClassConstructorDescriptor createDefaultRecordConstructor() {
      ClassDescriptor var1 = this.getOwnerDescriptor();
      JavaClassConstructorDescriptor var2 = JavaClassConstructorDescriptor.createJavaConstructor(var1, Annotations.Companion.getEMPTY(), true, (SourceElement)this.getC().getComponents().getSourceElementFactory().source((JavaElement)this.jClass));
      Intrinsics.checkNotNullExpressionValue(var2, "createJavaConstructor(\n ….source(jClass)\n        )");
      List var3 = this.createRecordConstructorParameters((ClassConstructorDescriptorImpl)var2);
      var2.setHasSynthesizedParameterNames(false);
      var2.initialize(var3, this.getConstructorVisibility(var1));
      var2.setHasStableParameterNames(false);
      var2.setReturnType((KotlinType)var1.getDefaultType());
      return (ClassConstructorDescriptor)var2;
   }

   private final SimpleFunctionDescriptor createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(SimpleFunctionDescriptor var1, CallableDescriptor var2, Collection<? extends SimpleFunctionDescriptor> var3) {
      boolean var4;
      label45: {
         Iterable var9 = (Iterable)var3;
         boolean var6 = var9 instanceof Collection;
         boolean var5 = false;
         if (!var6 || !((Collection)var9).isEmpty()) {
            Iterator var10 = var9.iterator();

            while(var10.hasNext()) {
               SimpleFunctionDescriptor var7 = (SimpleFunctionDescriptor)var10.next();
               if (!Intrinsics.areEqual(var1, var7) && var7.getInitialSignatureDescriptor() == null && this.doesOverride((CallableDescriptor)var7, var2)) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var4) {
                  var4 = var5;
                  break label45;
               }
            }
         }

         var4 = true;
      }

      if (!var4) {
         FunctionDescriptor var8 = var1.newCopyBuilder().setHiddenToOvercomeSignatureClash().build();
         Intrinsics.checkNotNull(var8);
         var1 = (SimpleFunctionDescriptor)var8;
      }

      return var1;
   }

   private final SimpleFunctionDescriptor createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(FunctionDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "overridden.name");
      Iterator var5 = ((Iterable)var2.invoke(var4)).iterator();

      Object var7;
      do {
         boolean var3 = var5.hasNext();
         var4 = null;
         if (!var3) {
            var7 = null;
            break;
         }

         var7 = var5.next();
      } while(!this.hasSameJvmDescriptorButDoesNotOverride((SimpleFunctionDescriptor)var7, var1));

      SimpleFunctionDescriptor var12 = (SimpleFunctionDescriptor)var7;
      SimpleFunctionDescriptor var8 = var4;
      if (var12 != null) {
         FunctionDescriptor.CopyBuilder var9 = var12.newCopyBuilder();
         List var10 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var10, "overridden.valueParameters");
         Iterable var6 = (Iterable)var10;
         Collection var11 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
         Iterator var14 = var6.iterator();

         while(var14.hasNext()) {
            var11.add(((ValueParameterDescriptor)var14.next()).getType());
         }

         var11 = (Collection)((List)var11);
         List var13 = var12.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var13, "override.valueParameters");
         var9.setValueParameters(UtilKt.copyValueParameters(var11, (Collection)var13, (CallableDescriptor)var1));
         var9.setSignatureChange();
         var9.setPreserveSourceElement();
         var9.putUserData(JavaMethodDescriptor.HAS_ERASED_VALUE_PARAMETERS, true);
         var8 = (SimpleFunctionDescriptor)var9.build();
      }

      return var8;
   }

   private final JavaPropertyDescriptor createPropertyDescriptorByMethods(PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      boolean var3 = this.doesClassOverridesProperty(var1, var2);
      Object var4 = null;
      if (!var3) {
         return null;
      } else {
         SimpleFunctionDescriptor var6 = this.findGetterOverride(var1, var2);
         Intrinsics.checkNotNull(var6);
         SimpleFunctionDescriptor var12;
         if (var1.isVar()) {
            var12 = this.findSetterOverride(var1, var2);
            Intrinsics.checkNotNull(var12);
         } else {
            var12 = null;
         }

         if (var12 != null) {
            var12.getModality();
            var6.getModality();
         }

         JavaForKotlinOverridePropertyDescriptor var5 = new JavaForKotlinOverridePropertyDescriptor(this.getOwnerDescriptor(), var6, var12, var1);
         KotlinType var9 = var6.getReturnType();
         Intrinsics.checkNotNull(var9);
         var5.setType(var9, CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), (ReceiverParameterDescriptor)null, CollectionsKt.emptyList());
         PropertyDescriptor var8 = (PropertyDescriptor)var5;
         PropertyGetterDescriptorImpl var7 = DescriptorFactory.createGetter(var8, var6.getAnnotations(), false, false, false, var6.getSource());
         var7.setInitialSignatureDescriptor((FunctionDescriptor)var6);
         var7.initialize(var5.getType());
         Intrinsics.checkNotNullExpressionValue(var7, "createGetter(\n          …escriptor.type)\n        }");
         PropertySetterDescriptorImpl var10 = (PropertySetterDescriptorImpl)var4;
         if (var12 != null) {
            List var11 = var12.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var11, "setterMethod.valueParameters");
            ValueParameterDescriptor var13 = (ValueParameterDescriptor)CollectionsKt.firstOrNull(var11);
            if (var13 == null) {
               StringBuilder var14 = new StringBuilder();
               var14.append("No parameter found for ");
               var14.append(var12);
               throw new AssertionError(var14.toString());
            }

            var10 = DescriptorFactory.createSetter(var8, var12.getAnnotations(), var13.getAnnotations(), false, false, false, var12.getVisibility(), var12.getSource());
            var10.setInitialSignatureDescriptor((FunctionDescriptor)var12);
         }

         var5.initialize(var7, (PropertySetterDescriptor)var10);
         return (JavaPropertyDescriptor)var5;
      }
   }

   private final JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter(JavaMethod var1, KotlinType var2, Modality var3) {
      Annotations var4 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), (JavaAnnotationOwner)var1);
      JavaPropertyDescriptor var5 = JavaPropertyDescriptor.create((DeclarationDescriptor)this.getOwnerDescriptor(), var4, var3, UtilsKt.toDescriptorVisibility(var1.getVisibility()), false, var1.getName(), (SourceElement)this.getC().getComponents().getSourceElementFactory().source((JavaElement)var1), false);
      Intrinsics.checkNotNullExpressionValue(var5, "create(\n            owne…inal = */ false\n        )");
      PropertyGetterDescriptorImpl var6 = DescriptorFactory.createDefaultGetter((PropertyDescriptor)var5, Annotations.Companion.getEMPTY());
      Intrinsics.checkNotNullExpressionValue(var6, "createDefaultGetter(prop…iptor, Annotations.EMPTY)");
      var5.initialize(var6, (PropertySetterDescriptor)null);
      if (var2 == null) {
         var2 = this.computeMethodReturnType(var1, ContextKt.childForMethod$default(this.getC(), (DeclarationDescriptor)var5, (JavaTypeParameterListOwner)var1, 0, 4, (Object)null));
      }

      var5.setType(var2, CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), (ReceiverParameterDescriptor)null, CollectionsKt.emptyList());
      var6.initialize(var2);
      return var5;
   }

   // $FF: synthetic method
   static JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter$default(LazyJavaClassMemberScope var0, JavaMethod var1, KotlinType var2, Modality var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      return var0.createPropertyDescriptorWithDefaultGetter(var1, var2, var3);
   }

   private final List<ValueParameterDescriptor> createRecordConstructorParameters(ClassConstructorDescriptorImpl var1) {
      Collection var3 = this.jClass.getRecordComponents();
      ArrayList var4 = new ArrayList(var3.size());
      JavaTypeAttributes var5 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 2, (Object)null);
      Iterator var6 = var3.iterator();

      for(int var2 = 0; var6.hasNext(); ++var2) {
         JavaRecordComponent var8 = (JavaRecordComponent)var6.next();
         KotlinType var7 = this.getC().getTypeResolver().transformJavaType(var8.getType(), var5);
         KotlinType var9;
         if (var8.isVararg()) {
            var9 = this.getC().getComponents().getModule().getBuiltIns().getArrayElementType(var7);
         } else {
            var9 = null;
         }

         var4.add(new ValueParameterDescriptorImpl((CallableDescriptor)var1, (ValueParameterDescriptor)null, var2, Annotations.Companion.getEMPTY(), var8.getName(), var7, false, false, false, var9, (SourceElement)this.getC().getComponents().getSourceElementFactory().source((JavaElement)var8)));
      }

      return (List)var4;
   }

   private final SimpleFunctionDescriptor createRenamedCopy(SimpleFunctionDescriptor var1, Name var2) {
      FunctionDescriptor.CopyBuilder var3 = var1.newCopyBuilder();
      var3.setName(var2);
      var3.setSignatureChange();
      var3.setPreserveSourceElement();
      FunctionDescriptor var4 = var3.build();
      Intrinsics.checkNotNull(var4);
      return (SimpleFunctionDescriptor)var4;
   }

   private final SimpleFunctionDescriptor createSuspendView(SimpleFunctionDescriptor var1) {
      List var2 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var2, "valueParameters");
      ValueParameterDescriptor var3 = (ValueParameterDescriptor)CollectionsKt.lastOrNull(var2);
      if (var3 != null) {
         FqName var8;
         label34: {
            ClassifierDescriptor var5 = var3.getType().getConstructor().getDeclarationDescriptor();
            if (var5 != null) {
               FqNameUnsafe var6 = DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)var5);
               if (var6 != null) {
                  if (!var6.isSafe()) {
                     var6 = null;
                  }

                  if (var6 != null) {
                     var8 = var6.toSafe();
                     break label34;
                  }
               }
            }

            var8 = null;
         }

         ValueParameterDescriptor var9;
         if (Intrinsics.areEqual(var8, StandardNames.CONTINUATION_INTERFACE_FQ_NAME)) {
            var9 = var3;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            FunctionDescriptor.CopyBuilder var7 = var1.newCopyBuilder();
            List var4 = var1.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var4, "valueParameters");
            var1 = (SimpleFunctionDescriptor)var7.setValueParameters(CollectionsKt.dropLast(var4, 1)).setReturnType(((TypeProjection)var9.getType().getArguments().get(0)).getType()).build();
            SimpleFunctionDescriptorImpl var10 = (SimpleFunctionDescriptorImpl)var1;
            if (var10 != null) {
               var10.setSuspend(true);
            }

            return var1;
         }
      }

      return null;
   }

   private final boolean doesClassOverridesProperty(PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      boolean var3 = JavaDescriptorUtilKt.isJavaField(var1);
      boolean var4 = false;
      if (var3) {
         return false;
      } else {
         SimpleFunctionDescriptor var5 = this.findGetterOverride(var1, var2);
         SimpleFunctionDescriptor var6 = this.findSetterOverride(var1, var2);
         if (var5 == null) {
            return false;
         } else if (!var1.isVar()) {
            return true;
         } else {
            var3 = var4;
            if (var6 != null) {
               var3 = var4;
               if (var6.getModality() == var5.getModality()) {
                  var3 = true;
               }
            }

            return var3;
         }
      }
   }

   private final boolean doesOverride(CallableDescriptor var1, CallableDescriptor var2) {
      OverridingUtil var4 = OverridingUtil.DEFAULT;
      boolean var3 = true;
      OverridingUtil.OverrideCompatibilityInfo.Result var5 = var4.isOverridableByWithoutExternalConditions(var2, var1, true).getResult();
      Intrinsics.checkNotNullExpressionValue(var5, "DEFAULT.isOverridableByW…iptor, this, true).result");
      if (var5 != OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE || JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(var2, var1)) {
         var3 = false;
      }

      return var3;
   }

   private final boolean doesOverrideRenamedBuiltins(SimpleFunctionDescriptor var1) {
      SpecialGenericSignatures.Companion var5 = SpecialGenericSignatures.Companion;
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "name");
      var4 = var5.getBuiltinFunctionNamesByJvmName(var4);
      boolean var3 = false;
      if (var4 == null) {
         return false;
      } else {
         Iterable var6 = (Iterable)this.getFunctionsFromSupertypes(var4);
         Collection var10 = (Collection)(new ArrayList());
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            Object var12 = var7.next();
            if (SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName((CallableMemberDescriptor)((SimpleFunctionDescriptor)var12))) {
               var10.add(var12);
            }
         }

         List var11 = (List)var10;
         if (var11.isEmpty()) {
            return false;
         } else {
            var1 = this.createRenamedCopy(var1, var4);
            Iterable var8 = (Iterable)var11;
            boolean var2;
            if (var8 instanceof Collection && ((Collection)var8).isEmpty()) {
               var2 = var3;
            } else {
               Iterator var9 = var8.iterator();

               while(true) {
                  var2 = var3;
                  if (!var9.hasNext()) {
                     break;
                  }

                  if (this.doesOverrideRenamedDescriptor((SimpleFunctionDescriptor)var9.next(), (FunctionDescriptor)var1)) {
                     var2 = true;
                     break;
                  }
               }
            }

            return var2;
         }
      }
   }

   private final boolean doesOverrideRenamedDescriptor(SimpleFunctionDescriptor var1, FunctionDescriptor var2) {
      FunctionDescriptor var3 = var2;
      if (BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(var1)) {
         var3 = var2.getOriginal();
      }

      Intrinsics.checkNotNullExpressionValue(var3, "if (superDescriptor.isRe…iginal else subDescriptor");
      return this.doesOverride((CallableDescriptor)var3, (CallableDescriptor)var1);
   }

   private final boolean doesOverrideSuspendFunction(SimpleFunctionDescriptor var1) {
      SimpleFunctionDescriptor var5 = this.createSuspendView(var1);
      boolean var4 = false;
      if (var5 == null) {
         return false;
      } else {
         Name var7 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var7, "name");
         Iterable var8 = (Iterable)this.getFunctionsFromSupertypes(var7);
         boolean var3;
         if (var8 instanceof Collection && ((Collection)var8).isEmpty()) {
            var3 = var4;
         } else {
            Iterator var9 = var8.iterator();

            while(true) {
               var3 = var4;
               if (!var9.hasNext()) {
                  break;
               }

               SimpleFunctionDescriptor var6 = (SimpleFunctionDescriptor)var9.next();
               boolean var2;
               if (var6.isSuspend() && this.doesOverride((CallableDescriptor)var5, (CallableDescriptor)var6)) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  var3 = true;
                  break;
               }
            }
         }

         return var3;
      }
   }

   private final SimpleFunctionDescriptor findGetterByName(PropertyDescriptor var1, String var2, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var3) {
      Name var8 = Name.identifier(var2);
      Intrinsics.checkNotNullExpressionValue(var8, "identifier(getterName)");
      Iterator var6 = ((Iterable)var3.invoke(var8)).iterator();

      SimpleFunctionDescriptor var9;
      do {
         boolean var4 = var6.hasNext();
         var9 = null;
         var3 = null;
         if (!var4) {
            break;
         }

         SimpleFunctionDescriptor var5 = (SimpleFunctionDescriptor)var6.next();
         if (var5.getValueParameters().size() != 0) {
            var9 = var3;
         } else {
            KotlinTypeChecker var10 = KotlinTypeChecker.DEFAULT;
            KotlinType var7 = var5.getReturnType();
            if (var7 == null) {
               var4 = false;
            } else {
               var4 = var10.isSubtypeOf(var7, var1.getType());
            }

            var9 = var3;
            if (var4) {
               var9 = var5;
            }
         }
      } while(var9 == null);

      return var9;
   }

   private final SimpleFunctionDescriptor findGetterOverride(PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      PropertyGetterDescriptor var3 = var1.getGetter();
      String var4 = null;
      if (var3 != null) {
         var3 = (PropertyGetterDescriptor)SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName((CallableMemberDescriptor)var3);
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var4 = ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName((CallableMemberDescriptor)var3);
      }

      if (var4 != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(this.getOwnerDescriptor(), (CallableDescriptor)var3)) {
         return this.findGetterByName(var1, var4, var2);
      } else {
         String var5 = var1.getName().asString();
         Intrinsics.checkNotNullExpressionValue(var5, "name.asString()");
         return this.findGetterByName(var1, JvmAbi.getterName(var5), var2);
      }
   }

   private final SimpleFunctionDescriptor findSetterOverride(PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      String var4 = var1.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var4, "name.asString()");
      Name var11 = Name.identifier(JvmAbi.setterName(var4));
      Intrinsics.checkNotNullExpressionValue(var11, "identifier(JvmAbi.setterName(name.asString()))");
      Iterator var6 = ((Iterable)var2.invoke(var11)).iterator();

      SimpleFunctionDescriptor var9;
      do {
         boolean var3 = var6.hasNext();
         var9 = null;
         var4 = null;
         if (!var3) {
            break;
         }

         SimpleFunctionDescriptor var5 = (SimpleFunctionDescriptor)var6.next();
         if (var5.getValueParameters().size() != 1) {
            var9 = var4;
         } else {
            KotlinType var10 = var5.getReturnType();
            if (var10 == null) {
               var9 = var4;
            } else if (!KotlinBuiltIns.isUnit(var10)) {
               var9 = var4;
            } else {
               KotlinTypeChecker var8 = KotlinTypeChecker.DEFAULT;
               List var7 = var5.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var7, "descriptor.valueParameters");
               var9 = var4;
               if (var8.equalTypes(((ValueParameterDescriptor)CollectionsKt.single(var7)).getType(), var1.getType())) {
                  var9 = var5;
               }
            }
         }
      } while(var9 == null);

      return var9;
   }

   private final DescriptorVisibility getConstructorVisibility(ClassDescriptor var1) {
      DescriptorVisibility var2 = var1.getVisibility();
      Intrinsics.checkNotNullExpressionValue(var2, "classDescriptor.visibility");
      DescriptorVisibility var3 = var2;
      if (Intrinsics.areEqual(var2, JavaDescriptorVisibilities.PROTECTED_STATIC_VISIBILITY)) {
         var3 = JavaDescriptorVisibilities.PROTECTED_AND_PACKAGE;
         Intrinsics.checkNotNullExpressionValue(var3, "PROTECTED_AND_PACKAGE");
      }

      return var3;
   }

   private final Set<SimpleFunctionDescriptor> getFunctionsFromSupertypes(Name var1) {
      Iterable var3 = (Iterable)this.computeSupertypes();
      Collection var2 = (Collection)(new LinkedHashSet());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         CollectionsKt.addAll(var2, (Iterable)((KotlinType)var4.next()).getMemberScope().getContributedFunctions(var1, (LookupLocation)NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
      }

      return (Set)var2;
   }

   private final Set<PropertyDescriptor> getPropertiesFromSupertypes(Name var1) {
      Iterable var3 = (Iterable)this.computeSupertypes();
      Collection var2 = (Collection)(new ArrayList());
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         Iterable var5 = (Iterable)((KotlinType)var7.next()).getMemberScope().getContributedVariables(var1, (LookupLocation)NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
         Iterator var6 = var5.iterator();

         while(var6.hasNext()) {
            var4.add((PropertyDescriptor)var6.next());
         }

         CollectionsKt.addAll(var2, (Iterable)((List)var4));
      }

      return CollectionsKt.toSet((Iterable)((List)var2));
   }

   private final boolean hasSameJvmDescriptorButDoesNotOverride(SimpleFunctionDescriptor var1, FunctionDescriptor var2) {
      FunctionDescriptor var5 = (FunctionDescriptor)var1;
      boolean var4 = false;
      String var6 = MethodSignatureMappingKt.computeJvmDescriptor$default(var5, false, false, 2, (Object)null);
      var5 = var2.getOriginal();
      Intrinsics.checkNotNullExpressionValue(var5, "builtinWithErasedParameters.original");
      boolean var3 = var4;
      if (Intrinsics.areEqual(var6, MethodSignatureMappingKt.computeJvmDescriptor$default(var5, false, false, 2, (Object)null))) {
         var3 = var4;
         if (!this.doesOverride((CallableDescriptor)var1, (CallableDescriptor)var2)) {
            var3 = true;
         }
      }

      return var3;
   }

   private final boolean isVisibleAsFunctionInCurrentClass(SimpleFunctionDescriptor var1) {
      boolean var2;
      boolean var3;
      label83: {
         Name var5 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "function.name");
         Iterable var8 = (Iterable)PropertiesConventionUtilKt.getPropertyNamesCandidatesByAccessorName(var5);
         boolean var4 = var8 instanceof Collection;
         var3 = true;
         if (!var4 || !((Collection)var8).isEmpty()) {
            Iterator var9 = var8.iterator();

            while(var9.hasNext()) {
               label84: {
                  Iterable var6 = (Iterable)this.getPropertiesFromSupertypes((Name)var9.next());
                  if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
                     Iterator var10 = var6.iterator();

                     while(var10.hasNext()) {
                        label55: {
                           label54: {
                              PropertyDescriptor var7 = (PropertyDescriptor)var10.next();
                              if (this.doesClassOverridesProperty(var7, (Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(var1, this) {
                                 final SimpleFunctionDescriptor $function;
                                 final LazyJavaClassMemberScope this$0;

                                 {
                                    this.$function = var1;
                                    this.this$0 = var2;
                                 }

                                 public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                                    Intrinsics.checkNotNullParameter(var1, "accessorName");
                                    Collection var2;
                                    if (Intrinsics.areEqual(this.$function.getName(), var1)) {
                                       var2 = (Collection)CollectionsKt.listOf(this.$function);
                                    } else {
                                       var2 = (Collection)CollectionsKt.plus(this.this$0.searchMethodsByNameWithoutBuiltinMagic(var1), (Iterable)this.this$0.searchMethodsInSupertypesWithoutBuiltinMagic(var1));
                                    }

                                    return var2;
                                 }
                              }))) {
                                 if (var7.isVar()) {
                                    break label54;
                                 }

                                 String var11 = var1.getName().asString();
                                 Intrinsics.checkNotNullExpressionValue(var11, "function.name.asString()");
                                 if (!JvmAbi.isSetterName(var11)) {
                                    break label54;
                                 }
                              }

                              var2 = false;
                              break label55;
                           }

                           var2 = true;
                        }

                        if (var2) {
                           var2 = true;
                           break label84;
                        }
                     }
                  }

                  var2 = false;
               }

               if (var2) {
                  var2 = true;
                  break label83;
               }
            }
         }

         var2 = false;
      }

      if (var2) {
         return false;
      } else {
         if (this.doesOverrideRenamedBuiltins(var1) || this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(var1) || this.doesOverrideSuspendFunction(var1)) {
            var3 = false;
         }

         return var3;
      }
   }

   private final SimpleFunctionDescriptor obtainOverrideForBuiltInWithErasedValueParametersInJava(SimpleFunctionDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2, Collection<? extends SimpleFunctionDescriptor> var3) {
      FunctionDescriptor var5 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)var1);
      Object var4 = null;
      if (var5 == null) {
         return null;
      } else {
         SimpleFunctionDescriptor var6 = this.createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(var5, var2);
         var1 = (SimpleFunctionDescriptor)var4;
         if (var6 != null) {
            if (!this.isVisibleAsFunctionInCurrentClass(var6)) {
               var6 = null;
            }

            var1 = (SimpleFunctionDescriptor)var4;
            if (var6 != null) {
               var1 = this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(var6, (CallableDescriptor)var5, var3);
            }
         }

         return var1;
      }
   }

   private final SimpleFunctionDescriptor obtainOverrideForBuiltinWithDifferentJvmName(SimpleFunctionDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2, Name var3, Collection<? extends SimpleFunctionDescriptor> var4) {
      var1 = (SimpleFunctionDescriptor)SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName((CallableMemberDescriptor)var1);
      if (var1 == null) {
         return null;
      } else {
         String var5 = SpecialBuiltinMembers.getJvmMethodNameIfSpecial((CallableMemberDescriptor)var1);
         Intrinsics.checkNotNull(var5);
         Name var6 = Name.identifier(var5);
         Intrinsics.checkNotNullExpressionValue(var6, "identifier(nameInJava)");
         Iterator var7 = ((Collection)var2.invoke(var6)).iterator();

         SimpleFunctionDescriptor var8;
         do {
            if (!var7.hasNext()) {
               return null;
            }

            var8 = this.createRenamedCopy((SimpleFunctionDescriptor)var7.next(), var3);
         } while(!this.doesOverrideRenamedDescriptor(var1, (FunctionDescriptor)var8));

         return this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(var8, (CallableDescriptor)var1, var4);
      }
   }

   private final SimpleFunctionDescriptor obtainOverrideForSuspend(SimpleFunctionDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2) {
      boolean var3 = var1.isSuspend();
      Object var4 = null;
      if (!var3) {
         return null;
      } else {
         Name var5 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "descriptor.name");
         Iterator var6 = ((Iterable)var2.invoke(var5)).iterator();

         SimpleFunctionDescriptor var7;
         do {
            var7 = (SimpleFunctionDescriptor)var4;
            if (!var6.hasNext()) {
               break;
            }

            var7 = this.createSuspendView((SimpleFunctionDescriptor)var6.next());
            if (var7 == null || !this.doesOverride((CallableDescriptor)var7, (CallableDescriptor)var1)) {
               var7 = null;
            }
         } while(var7 == null);

         return var7;
      }
   }

   private final JavaClassConstructorDescriptor resolveConstructor(JavaConstructor var1) {
      ClassDescriptor var3 = this.getOwnerDescriptor();
      Annotations var4 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), (JavaAnnotationOwner)var1);
      JavaSourceElementFactory var5 = this.getC().getComponents().getSourceElementFactory();
      JavaElement var2 = (JavaElement)var1;
      JavaClassConstructorDescriptor var12 = JavaClassConstructorDescriptor.createJavaConstructor(var3, var4, false, (SourceElement)var5.source(var2));
      Intrinsics.checkNotNullExpressionValue(var12, "createJavaConstructor(\n …ce(constructor)\n        )");
      LazyJavaResolverContext var6 = ContextKt.childForMethod(this.getC(), (DeclarationDescriptor)var12, (JavaTypeParameterListOwner)var1, var3.getDeclaredTypeParameters().size());
      LazyJavaScope.ResolvedValueParameters var13 = this.resolveValueParameters(var6, (FunctionDescriptor)var12, var1.getValueParameters());
      List var7 = var3.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var7, "classDescriptor.declaredTypeParameters");
      Collection var8 = (Collection)var7;
      Iterable var9 = (Iterable)var1.getTypeParameters();
      Collection var14 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
      Iterator var15 = var9.iterator();

      while(var15.hasNext()) {
         JavaTypeParameter var10 = (JavaTypeParameter)var15.next();
         TypeParameterDescriptor var11 = var6.getTypeParameterResolver().resolveTypeParameter(var10);
         Intrinsics.checkNotNull(var11);
         var14.add(var11);
      }

      var7 = CollectionsKt.plus(var8, (Iterable)((List)var14));
      var12.initialize(var13.getDescriptors(), UtilsKt.toDescriptorVisibility(var1.getVisibility()), var7);
      var12.setHasStableParameterNames(false);
      var12.setHasSynthesizedParameterNames(var13.getHasSynthesizedNames());
      var12.setReturnType((KotlinType)var3.getDefaultType());
      var6.getComponents().getJavaResolverCache().recordConstructor(var2, (ConstructorDescriptor)var12);
      return var12;
   }

   private final JavaMethodDescriptor resolveRecordComponentToFunctionDescriptor(JavaRecordComponent var1) {
      Annotations var2 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), (JavaAnnotationOwner)var1);
      JavaMethodDescriptor var4 = JavaMethodDescriptor.createJavaMethod((DeclarationDescriptor)this.getOwnerDescriptor(), var2, var1.getName(), (SourceElement)this.getC().getComponents().getSourceElementFactory().source((JavaElement)var1), true);
      Intrinsics.checkNotNullExpressionValue(var4, "createJavaMethod(\n      …omponent), true\n        )");
      JavaTypeAttributes var3 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 2, (Object)null);
      KotlinType var5 = this.getC().getTypeResolver().transformJavaType(var1.getType(), var3);
      var4.initialize((ReceiverParameterDescriptor)null, this.getDispatchReceiverParameter(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), var5, Modality.Companion.convertFromFlags(false, false, true), DescriptorVisibilities.PUBLIC, (Map)null);
      var4.setParameterNamesStatus(false, false);
      this.getC().getComponents().getJavaResolverCache().recordMethod((JavaMember)var1, (SimpleFunctionDescriptor)var4);
      return var4;
   }

   private final Collection<SimpleFunctionDescriptor> searchMethodsByNameWithoutBuiltinMagic(Name var1) {
      Iterable var2 = (Iterable)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).findMethodsByName(var1);
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         var3.add(this.resolveMethodToFunctionDescriptor((JavaMethod)var4.next()));
      }

      return (Collection)((List)var3);
   }

   private final Collection<SimpleFunctionDescriptor> searchMethodsInSupertypesWithoutBuiltinMagic(Name var1) {
      Iterable var3 = (Iterable)this.getFunctionsFromSupertypes(var1);
      Collection var6 = (Collection)(new ArrayList());
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         Object var4 = var5.next();
         SimpleFunctionDescriptor var7 = (SimpleFunctionDescriptor)var4;
         boolean var2;
         if (!SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName((CallableMemberDescriptor)var7) && BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)var7) == null) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (!var2) {
            var6.add(var4);
         }
      }

      return (Collection)((List)var6);
   }

   private final boolean shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(SimpleFunctionDescriptor var1) {
      BuiltinMethodsWithSpecialGenericSignature var5 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "name");
      boolean var2 = var5.getSameAsBuiltinMethodWithErasedValueParameters(var4);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var4 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var4, "name");
         Iterable var9 = (Iterable)this.getFunctionsFromSupertypes(var4);
         Collection var7 = (Collection)(new ArrayList());
         Iterator var11 = var9.iterator();

         while(var11.hasNext()) {
            FunctionDescriptor var6 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)((SimpleFunctionDescriptor)var11.next()));
            if (var6 != null) {
               var7.add(var6);
            }
         }

         Iterable var8 = (Iterable)((List)var7);
         if (var8 instanceof Collection && ((Collection)var8).isEmpty()) {
            var2 = var3;
         } else {
            Iterator var10 = var8.iterator();

            while(true) {
               var2 = var3;
               if (!var10.hasNext()) {
                  break;
               }

               if (this.hasSameJvmDescriptorButDoesNotOverride(var1, (FunctionDescriptor)var10.next())) {
                  var2 = true;
                  break;
               }
            }
         }

         return var2;
      }
   }

   protected Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.plus((Set)this.nestedClassIndex.invoke(), (Iterable)((Map)this.enumEntryIndex.invoke()).keySet());
   }

   protected LinkedHashSet<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Collection var3 = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
      Intrinsics.checkNotNullExpressionValue(var3, "ownerDescriptor.typeConstructor.supertypes");
      Iterable var4 = (Iterable)var3;
      var3 = (Collection)(new LinkedHashSet());
      Iterator var6 = var4.iterator();

      while(var6.hasNext()) {
         CollectionsKt.addAll(var3, (Iterable)((KotlinType)var6.next()).getMemberScope().getFunctionNames());
      }

      LinkedHashSet var5 = (LinkedHashSet)var3;
      var5.addAll((Collection)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getMethodNames());
      var5.addAll((Collection)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getRecordComponentNames());
      var5.addAll((Collection)this.computeClassNames(var1, var2));
      var5.addAll((Collection)this.getC().getComponents().getSyntheticPartsProvider().getMethodNames(this.getOwnerDescriptor()));
      return var5;
   }

   protected void computeImplicitlyDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      if (this.jClass.isRecord() && ((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).findRecordComponentByName(var2) != null) {
         Iterable var6 = (Iterable)var1;
         boolean var5 = ((Collection)var6).isEmpty();
         boolean var4 = true;
         boolean var3;
         if (var5) {
            var3 = var4;
         } else {
            Iterator var7 = var6.iterator();

            while(true) {
               var3 = var4;
               if (!var7.hasNext()) {
                  break;
               }

               if (((SimpleFunctionDescriptor)var7.next()).getValueParameters().isEmpty()) {
                  var3 = false;
                  break;
               }
            }
         }

         if (var3) {
            JavaRecordComponent var8 = ((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).findRecordComponentByName(var2);
            Intrinsics.checkNotNull(var8);
            var1.add(this.resolveRecordComponentToFunctionDescriptor(var8));
         }
      }

      this.getC().getComponents().getSyntheticPartsProvider().generateMethods(this.getOwnerDescriptor(), var2, var1);
   }

   protected ClassDeclaredMemberIndex computeMemberIndex() {
      return new ClassDeclaredMemberIndex(this.jClass, (Function1)null.INSTANCE);
   }

   protected void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      Set var5 = this.getFunctionsFromSupertypes(var2);
      Iterator var6;
      Collection var10;
      if (!SpecialGenericSignatures.Companion.getSameAsRenamedInJvmBuiltin(var2) && !BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(var2)) {
         boolean var3;
         Iterable var4;
         label54: {
            var4 = (Iterable)var5;
            if (!(var4 instanceof Collection) || !((Collection)var4).isEmpty()) {
               var6 = var4.iterator();

               while(var6.hasNext()) {
                  if (((FunctionDescriptor)var6.next()).isSuspend()) {
                     var3 = false;
                     break label54;
                  }
               }
            }

            var3 = true;
         }

         if (var3) {
            var10 = (Collection)(new ArrayList());
            var6 = var4.iterator();

            while(var6.hasNext()) {
               Object var9 = var6.next();
               if (this.isVisibleAsFunctionInCurrentClass((SimpleFunctionDescriptor)var9)) {
                  var10.add(var9);
               }
            }

            this.addFunctionFromSupertypes(var1, var2, (Collection)((List)var10), false);
            return;
         }
      }

      SmartSet var8 = SmartSet.Companion.create();
      Collection var11 = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(var2, (Collection)var5, (Collection)CollectionsKt.emptyList(), this.getOwnerDescriptor(), ErrorReporter.DO_NOTHING, this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
      Intrinsics.checkNotNullExpressionValue(var11, "resolveOverridesForNonSt….overridingUtil\n        )");
      this.addOverriddenSpecialMethods(var2, var1, var11, var1, (Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
         public final String getName() {
            return "searchMethodsByNameWithoutBuiltinMagic";
         }

         public final KDeclarationContainer getOwner() {
            return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(LazyJavaClassMemberScope.class);
         }

         public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
         }

         public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "p0");
            return ((LazyJavaClassMemberScope)this.receiver).searchMethodsByNameWithoutBuiltinMagic(var1);
         }
      }));
      this.addOverriddenSpecialMethods(var2, var1, var11, (Collection)var8, (Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
         public final String getName() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
         }

         public final KDeclarationContainer getOwner() {
            return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(LazyJavaClassMemberScope.class);
         }

         public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
         }

         public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "p0");
            return ((LazyJavaClassMemberScope)this.receiver).searchMethodsInSupertypesWithoutBuiltinMagic(var1);
         }
      }));
      Iterable var12 = (Iterable)var5;
      var10 = (Collection)(new ArrayList());
      var6 = var12.iterator();

      while(var6.hasNext()) {
         Object var7 = var6.next();
         if (this.isVisibleAsFunctionInCurrentClass((SimpleFunctionDescriptor)var7)) {
            var10.add(var7);
         }
      }

      this.addFunctionFromSupertypes(var1, var2, (Collection)CollectionsKt.plus((Collection)((List)var10), (Iterable)var8), true);
   }

   protected void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "result");
      if (this.jClass.isAnnotationType()) {
         this.computeAnnotationProperties(var1, var2);
      }

      Set var5 = this.getPropertiesFromSupertypes(var1);
      if (!var5.isEmpty()) {
         SmartSet var3 = SmartSet.Companion.create();
         SmartSet var4 = SmartSet.Companion.create();
         this.addPropertyOverrideByMethod(var5, var2, (Set)var3, (Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
            final LazyJavaClassMemberScope this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return this.this$0.searchMethodsByNameWithoutBuiltinMagic(var1);
            }
         }));
         this.addPropertyOverrideByMethod(SetsKt.minus(var5, (Iterable)var3), (Collection)var4, (Set)null, (Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
            final LazyJavaClassMemberScope this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return this.this$0.searchMethodsInSupertypesWithoutBuiltinMagic(var1);
            }
         }));
         Collection var6 = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(var1, (Collection)SetsKt.plus(var5, (Iterable)var4), var2, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
         Intrinsics.checkNotNullExpressionValue(var6, "resolveOverridesForNonSt…rridingUtil\n            )");
         var2.addAll(var6);
      }
   }

   protected Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      if (this.jClass.isAnnotationType()) {
         return this.getFunctionNames();
      } else {
         LinkedHashSet var4 = new LinkedHashSet((Collection)((DeclaredMemberIndex)this.getDeclaredMemberIndex().invoke()).getFieldNames());
         Collection var5 = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
         Intrinsics.checkNotNullExpressionValue(var5, "ownerDescriptor.typeConstructor.supertypes");
         Iterator var3 = ((Iterable)var5).iterator();

         while(var3.hasNext()) {
            Iterable var6 = (Iterable)((KotlinType)var3.next()).getMemberScope().getVariableNames();
            CollectionsKt.addAll((Collection)var4, var6);
         }

         return (Set)((Collection)var4);
      }
   }

   public final NotNullLazyValue<List<ClassConstructorDescriptor>> getConstructors$descriptors_jvm() {
      return this.constructors;
   }

   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      LazyJavaClassMemberScope var4 = (LazyJavaClassMemberScope)this.getMainScope();
      ClassifierDescriptor var3;
      if (var4 != null) {
         MemoizedFunctionToNullable var5 = var4.nestedClasses;
         if (var5 != null) {
            ClassDescriptorBase var6 = (ClassDescriptorBase)var5.invoke(var1);
            if (var6 != null) {
               var3 = (ClassifierDescriptor)var6;
               return var3;
            }
         }
      }

      var3 = (ClassifierDescriptor)this.nestedClasses.invoke(var1);
      return var3;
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

   protected ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return DescriptorUtils.getDispatchReceiverParameterIfNeeded((DeclarationDescriptor)this.getOwnerDescriptor());
   }

   protected ClassDescriptor getOwnerDescriptor() {
      return this.ownerDescriptor;
   }

   protected boolean isVisibleAsFunction(JavaMethodDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return this.jClass.isAnnotationType() ? false : this.isVisibleAsFunctionInCurrentClass((SimpleFunctionDescriptor)var1);
   }

   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      kotlin.reflect.jvm.internal.impl.incremental.UtilsKt.record(this.getC().getComponents().getLookupTracker(), var2, this.getOwnerDescriptor(), var1);
   }

   protected LazyJavaScope.MethodSignatureData resolveMethodSignature(JavaMethod var1, List<? extends TypeParameterDescriptor> var2, KotlinType var3, List<? extends ValueParameterDescriptor> var4) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Intrinsics.checkNotNullParameter(var2, "methodTypeParameters");
      Intrinsics.checkNotNullParameter(var3, "returnType");
      Intrinsics.checkNotNullParameter(var4, "valueParameters");
      SignaturePropagator.PropagatedSignature var6 = this.getC().getComponents().getSignaturePropagator().resolvePropagatedSignature(var1, this.getOwnerDescriptor(), var3, (KotlinType)null, var4, var2);
      Intrinsics.checkNotNullExpressionValue(var6, "c.components.signaturePr…dTypeParameters\n        )");
      KotlinType var11 = var6.getReturnType();
      Intrinsics.checkNotNullExpressionValue(var11, "propagated.returnType");
      KotlinType var9 = var6.getReceiverType();
      List var8 = var6.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var8, "propagated.valueParameters");
      List var10 = var6.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var10, "propagated.typeParameters");
      boolean var5 = var6.hasStableParameterNames();
      List var7 = var6.getErrors();
      Intrinsics.checkNotNullExpressionValue(var7, "propagated.errors");
      return new LazyJavaScope.MethodSignatureData(var11, var9, var8, var10, var5, var7);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Lazy Java member scope for ");
      var1.append(this.jClass.getFqName());
      return var1.toString();
   }
}
