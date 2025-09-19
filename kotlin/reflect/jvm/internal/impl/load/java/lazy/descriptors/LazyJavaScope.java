package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public abstract class LazyJavaScope extends MemberScopeImpl {
   static final KProperty<Object>[] $$delegatedProperties;
   private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
   private final LazyJavaResolverContext c;
   private final NotNullLazyValue classNamesLazy$delegate;
   private final MemoizedFunctionToNullable<Name, PropertyDescriptor> declaredField;
   private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> declaredFunctions;
   private final NotNullLazyValue<DeclaredMemberIndex> declaredMemberIndex;
   private final NotNullLazyValue functionNamesLazy$delegate;
   private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
   private final LazyJavaScope mainScope;
   private final MemoizedFunctionToNotNull<Name, List<PropertyDescriptor>> properties;
   private final NotNullLazyValue propertyNamesLazy$delegate;

   static {
      Class var0 = LazyJavaScope.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;")))};
   }

   public LazyJavaScope(LazyJavaResolverContext var1, LazyJavaScope var2) {
      Intrinsics.checkNotNullParameter(var1, "c");
      super();
      this.c = var1;
      this.mainScope = var2;
      this.allDescriptors = var1.getStorageManager().createRecursionTolerantLazyValue((Function0)(new Function0<Collection<? extends DeclarationDescriptor>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Collection<DeclarationDescriptor> invoke() {
            return (Collection)this.this$0.computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER());
         }
      }), CollectionsKt.emptyList());
      this.declaredMemberIndex = var1.getStorageManager().createLazyValue((Function0)(new Function0<DeclaredMemberIndex>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final DeclaredMemberIndex invoke() {
            return this.this$0.computeMemberIndex();
         }
      }));
      this.declaredFunctions = var1.getStorageManager().createMemoizedFunction((Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            if (this.this$0.getMainScope() != null) {
               return (Collection)this.this$0.getMainScope().declaredFunctions.invoke(var1);
            } else {
               List var2 = (List)(new ArrayList());
               Iterator var4 = ((DeclaredMemberIndex)this.this$0.getDeclaredMemberIndex().invoke()).findMethodsByName(var1).iterator();

               while(var4.hasNext()) {
                  JavaMethod var5 = (JavaMethod)var4.next();
                  JavaMethodDescriptor var3 = this.this$0.resolveMethodToFunctionDescriptor(var5);
                  if (this.this$0.isVisibleAsFunction(var3)) {
                     this.this$0.getC().getComponents().getJavaResolverCache().recordMethod((JavaMember)var5, (SimpleFunctionDescriptor)var3);
                     var2.add(var3);
                  }
               }

               LazyJavaScope var7 = this.this$0;
               Collection var6 = (Collection)var2;
               var7.computeImplicitlyDeclaredFunctions(var6, var1);
               return var6;
            }
         }
      }));
      this.declaredField = var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<Name, PropertyDescriptor>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final PropertyDescriptor invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            if (this.this$0.getMainScope() != null) {
               return (PropertyDescriptor)this.this$0.getMainScope().declaredField.invoke(var1);
            } else {
               JavaField var2 = ((DeclaredMemberIndex)this.this$0.getDeclaredMemberIndex().invoke()).findFieldByName(var1);
               PropertyDescriptor var3;
               if (var2 != null && !var2.isEnumEntry()) {
                  var3 = this.this$0.resolveProperty(var2);
               } else {
                  var3 = null;
               }

               return var3;
            }
         }
      }));
      this.functions = var1.getStorageManager().createMemoizedFunction((Function1)(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            LinkedHashSet var3 = new LinkedHashSet((Collection)this.this$0.declaredFunctions.invoke(var1));
            this.this$0.retainMostSpecificMethods((Set)var3);
            LazyJavaScope var2 = this.this$0;
            Collection var4 = (Collection)var3;
            var2.computeNonDeclaredFunctions(var4, var1);
            return (Collection)CollectionsKt.toList((Iterable)this.this$0.getC().getComponents().getSignatureEnhancement().enhanceSignatures(this.this$0.getC(), var4));
         }
      }));
      this.functionNamesLazy$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return this.this$0.computeFunctionNames(DescriptorKindFilter.FUNCTIONS, (Function1)null);
         }
      }));
      this.propertyNamesLazy$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return this.this$0.computePropertyNames(DescriptorKindFilter.VARIABLES, (Function1)null);
         }
      }));
      this.classNamesLazy$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return this.this$0.computeClassNames(DescriptorKindFilter.CLASSIFIERS, (Function1)null);
         }
      }));
      this.properties = var1.getStorageManager().createMemoizedFunction((Function1)(new Function1<Name, List<? extends PropertyDescriptor>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final List<PropertyDescriptor> invoke(Name var1) {
            Intrinsics.checkNotNullParameter(var1, "name");
            ArrayList var3 = new ArrayList();
            Collection var2 = (Collection)var3;
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var2, this.this$0.declaredField.invoke(var1));
            this.this$0.computeNonDeclaredProperties(var1, var2);
            List var4;
            if (DescriptorUtils.isAnnotationClass(this.this$0.getOwnerDescriptor())) {
               var4 = CollectionsKt.toList((Iterable)var3);
            } else {
               var4 = CollectionsKt.toList((Iterable)this.this$0.getC().getComponents().getSignatureEnhancement().enhanceSignatures(this.this$0.getC(), var2));
            }

            return var4;
         }
      }));
   }

   // $FF: synthetic method
   public LazyJavaScope(LazyJavaResolverContext var1, LazyJavaScope var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private final PropertyDescriptorImpl createPropertyDescriptor(JavaField var1) {
      boolean var2 = var1.isFinal();
      Annotations var3 = LazyJavaAnnotationsKt.resolveAnnotations(this.c, (JavaAnnotationOwner)var1);
      JavaPropertyDescriptor var4 = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), var3, Modality.FINAL, UtilsKt.toDescriptorVisibility(var1.getVisibility()), var2 ^ true, var1.getName(), (SourceElement)this.c.getComponents().getSourceElementFactory().source((JavaElement)var1), this.isFinalStatic(var1));
      Intrinsics.checkNotNullExpressionValue(var4, "create(\n            owne…d.isFinalStatic\n        )");
      return (PropertyDescriptorImpl)var4;
   }

   private final Set<Name> getClassNamesLazy() {
      return (Set)StorageKt.getValue((NotNullLazyValue)this.classNamesLazy$delegate, this, $$delegatedProperties[2]);
   }

   private final Set<Name> getFunctionNamesLazy() {
      return (Set)StorageKt.getValue((NotNullLazyValue)this.functionNamesLazy$delegate, this, $$delegatedProperties[0]);
   }

   private final Set<Name> getPropertyNamesLazy() {
      return (Set)StorageKt.getValue((NotNullLazyValue)this.propertyNamesLazy$delegate, this, $$delegatedProperties[1]);
   }

   private final KotlinType getPropertyType(JavaField var1) {
      boolean var2;
      KotlinType var8;
      label19: {
         JavaTypeResolver var5 = this.c.getTypeResolver();
         JavaType var4 = var1.getType();
         TypeUsage var6 = TypeUsage.COMMON;
         boolean var3 = false;
         var8 = var5.transformJavaType(var4, JavaTypeResolverKt.toAttributes$default(var6, false, (TypeParameterDescriptor)null, 3, (Object)null));
         if (!KotlinBuiltIns.isPrimitiveType(var8)) {
            var2 = var3;
            if (!KotlinBuiltIns.isString(var8)) {
               break label19;
            }
         }

         var2 = var3;
         if (this.isFinalStatic(var1)) {
            var2 = var3;
            if (var1.getHasConstantNotNullInitializer()) {
               var2 = true;
            }
         }
      }

      if (var2) {
         KotlinType var7 = TypeUtils.makeNotNullable(var8);
         Intrinsics.checkNotNullExpressionValue(var7, "makeNotNullable(propertyType)");
         return var7;
      } else {
         return var8;
      }
   }

   private final boolean isFinalStatic(JavaField var1) {
      boolean var2;
      if (var1.isFinal() && var1.isStatic()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final PropertyDescriptor resolveProperty(JavaField var1) {
      PropertyDescriptorImpl var3 = this.createPropertyDescriptor(var1);
      var3.initialize((PropertyGetterDescriptorImpl)null, (PropertySetterDescriptor)null, (FieldDescriptor)null, (FieldDescriptor)null);
      var3.setType(this.getPropertyType(var1), CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), (ReceiverParameterDescriptor)null, CollectionsKt.emptyList());
      if (DescriptorUtils.shouldRecordInitializerForProperty((VariableDescriptor)var3, var3.getType())) {
         var3.setCompileTimeInitializerFactory((Function0)(new Function0<NullableLazyValue<? extends ConstantValue<?>>>(this, var1, var3) {
            final JavaField $field;
            final PropertyDescriptorImpl $propertyDescriptor;
            final LazyJavaScope this$0;

            {
               this.this$0 = var1;
               this.$field = var2;
               this.$propertyDescriptor = var3;
            }

            public final NullableLazyValue<ConstantValue<?>> invoke() {
               return this.this$0.getC().getStorageManager().createNullableLazyValue((Function0)(new Function0<ConstantValue<?>>(this.this$0, this.$field, this.$propertyDescriptor) {
                  final JavaField $field;
                  final PropertyDescriptorImpl $propertyDescriptor;
                  final LazyJavaScope this$0;

                  {
                     this.this$0 = var1;
                     this.$field = var2;
                     this.$propertyDescriptor = var3;
                  }

                  public final ConstantValue<?> invoke() {
                     return this.this$0.getC().getComponents().getJavaPropertyInitializerEvaluator().getInitializerConstant(this.$field, (PropertyDescriptor)this.$propertyDescriptor);
                  }
               }));
            }
         }));
      }

      JavaResolverCache var2 = this.c.getComponents().getJavaResolverCache();
      PropertyDescriptor var4 = (PropertyDescriptor)var3;
      var2.recordField(var1, var4);
      return var4;
   }

   private final void retainMostSpecificMethods(Set<SimpleFunctionDescriptor> var1) {
      Iterable var2 = (Iterable)var1;
      Map var4 = (Map)(new LinkedHashMap());

      Object var6;
      Object var8;
      for(Iterator var7 = var2.iterator(); var7.hasNext(); ((List)var8).add(var6)) {
         var6 = var7.next();
         String var5 = MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)((SimpleFunctionDescriptor)var6), false, false, 2, (Object)null);
         Object var3 = var4.get(var5);
         var8 = var3;
         if (var3 == null) {
            var8 = (List)(new ArrayList());
            var4.put(var5, var8);
         }
      }

      Iterator var9 = var4.values().iterator();

      while(var9.hasNext()) {
         List var10 = (List)var9.next();
         if (var10.size() != 1) {
            Collection var12 = (Collection)var10;
            Collection var11 = OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(var12, (Function1)null.INSTANCE);
            var1.removeAll(var12);
            var1.addAll(var11);
         }
      }

   }

   protected abstract Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   protected final List<DeclarationDescriptor> computeDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      NoLookupLocation var3 = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
      LinkedHashSet var4 = new LinkedHashSet();
      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
         Iterator var5 = this.computeClassNames(var1, var2).iterator();

         while(var5.hasNext()) {
            Name var6 = (Name)var5.next();
            if ((Boolean)var2.invoke(var6)) {
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull((Collection)var4, this.getContributedClassifier(var6, (LookupLocation)var3));
            }
         }
      }

      Name var8;
      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK()) && !var1.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
         Iterator var9 = this.computeFunctionNames(var1, var2).iterator();

         while(var9.hasNext()) {
            var8 = (Name)var9.next();
            if ((Boolean)var2.invoke(var8)) {
               var4.addAll(this.getContributedFunctions(var8, (LookupLocation)var3));
            }
         }
      }

      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK()) && !var1.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
         Iterator var7 = this.computePropertyNames(var1, var2).iterator();

         while(var7.hasNext()) {
            var8 = (Name)var7.next();
            if ((Boolean)var2.invoke(var8)) {
               var4.addAll(this.getContributedVariables(var8, (LookupLocation)var3));
            }
         }
      }

      return CollectionsKt.toList((Iterable)var4);
   }

   protected abstract Set<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   protected void computeImplicitlyDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
   }

   protected abstract DeclaredMemberIndex computeMemberIndex();

   protected final KotlinType computeMethodReturnType(JavaMethod var1, LazyJavaResolverContext var2) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Intrinsics.checkNotNullParameter(var2, "c");
      boolean var3 = var1.getContainingClass().isAnnotationType();
      JavaTypeAttributes var4 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, var3, (TypeParameterDescriptor)null, 2, (Object)null);
      return var2.getTypeResolver().transformJavaType(var1.getReturnType(), var4);
   }

   protected abstract void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2);

   protected abstract void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2);

   protected abstract Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   protected final NotNullLazyValue<Collection<DeclarationDescriptor>> getAllDescriptors() {
      return this.allDescriptors;
   }

   protected final LazyJavaResolverContext getC() {
      return this.c;
   }

   public Set<Name> getClassifierNames() {
      return this.getClassNamesLazy();
   }

   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return (Collection)this.allDescriptors.invoke();
   }

   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return !this.getFunctionNames().contains(var1) ? (Collection)CollectionsKt.emptyList() : (Collection)this.functions.invoke(var1);
   }

   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return !this.getVariableNames().contains(var1) ? (Collection)CollectionsKt.emptyList() : (Collection)this.properties.invoke(var1);
   }

   protected final NotNullLazyValue<DeclaredMemberIndex> getDeclaredMemberIndex() {
      return this.declaredMemberIndex;
   }

   protected abstract ReceiverParameterDescriptor getDispatchReceiverParameter();

   public Set<Name> getFunctionNames() {
      return this.getFunctionNamesLazy();
   }

   protected final LazyJavaScope getMainScope() {
      return this.mainScope;
   }

   protected abstract DeclarationDescriptor getOwnerDescriptor();

   public Set<Name> getVariableNames() {
      return this.getPropertyNamesLazy();
   }

   protected boolean isVisibleAsFunction(JavaMethodDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return true;
   }

   protected abstract MethodSignatureData resolveMethodSignature(JavaMethod var1, List<? extends TypeParameterDescriptor> var2, KotlinType var3, List<? extends ValueParameterDescriptor> var4);

   protected final JavaMethodDescriptor resolveMethodToFunctionDescriptor(JavaMethod var1) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Annotations var6 = LazyJavaAnnotationsKt.resolveAnnotations(this.c, (JavaAnnotationOwner)var1);
      DeclarationDescriptor var5 = this.getOwnerDescriptor();
      Name var3 = var1.getName();
      SourceElement var4 = (SourceElement)this.c.getComponents().getSourceElementFactory().source((JavaElement)var1);
      boolean var2;
      if (((DeclaredMemberIndex)this.declaredMemberIndex.invoke()).findRecordComponentByName(var1.getName()) != null && var1.getValueParameters().isEmpty()) {
         var2 = true;
      } else {
         var2 = false;
      }

      JavaMethodDescriptor var19 = JavaMethodDescriptor.createJavaMethod(var5, var6, var3, var4, var2);
      Intrinsics.checkNotNullExpressionValue(var19, "createJavaMethod(\n      …eters.isEmpty()\n        )");
      LazyJavaResolverContext var21 = ContextKt.childForMethod$default(this.c, (DeclarationDescriptor)var19, (JavaTypeParameterListOwner)var1, 0, 4, (Object)null);
      Iterable var22 = (Iterable)var1.getTypeParameters();
      Collection var16 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var22, 10)));
      Iterator var23 = var22.iterator();

      while(var23.hasNext()) {
         JavaTypeParameter var7 = (JavaTypeParameter)var23.next();
         TypeParameterDescriptor var25 = var21.getTypeParameterResolver().resolveTypeParameter(var7);
         Intrinsics.checkNotNull(var25);
         var16.add(var25);
      }

      List var17 = (List)var16;
      ResolvedValueParameters var24 = this.resolveValueParameters(var21, (FunctionDescriptor)var19, var1.getValueParameters());
      MethodSignatureData var26 = this.resolveMethodSignature(var1, var17, this.computeMethodReturnType(var1, var21), var24.getDescriptors());
      KotlinType var18 = var26.getReceiverType();
      ReceiverParameterDescriptor var20;
      if (var18 != null) {
         var20 = DescriptorFactory.createExtensionReceiverParameterForCallable((CallableDescriptor)var19, var18, Annotations.Companion.getEMPTY());
      } else {
         var20 = null;
      }

      ReceiverParameterDescriptor var11 = this.getDispatchReceiverParameter();
      List var9 = CollectionsKt.emptyList();
      List var13 = var26.getTypeParameters();
      List var8 = var26.getValueParameters();
      KotlinType var10 = var26.getReturnType();
      Modality var12 = Modality.Companion.convertFromFlags(false, var1.isAbstract(), var1.isFinal() ^ true);
      DescriptorVisibility var14 = UtilsKt.toDescriptorVisibility(var1.getVisibility());
      Map var15;
      if (var26.getReceiverType() != null) {
         var15 = MapsKt.mapOf(TuplesKt.to(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER, CollectionsKt.first(var24.getDescriptors())));
      } else {
         var15 = MapsKt.emptyMap();
      }

      var19.initialize(var20, var11, var9, var13, var8, var10, var12, var14, var15);
      var19.setParameterNamesStatus(var26.getHasStableParameterNames(), var24.getHasSynthesizedNames());
      if (((Collection)var26.getErrors()).isEmpty() ^ true) {
         var21.getComponents().getSignaturePropagator().reportSignatureErrors((CallableMemberDescriptor)var19, var26.getErrors());
      }

      return var19;
   }

   protected final ResolvedValueParameters resolveValueParameters(LazyJavaResolverContext var1, FunctionDescriptor var2, List<? extends JavaValueParameter> var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "function");
      Intrinsics.checkNotNullParameter(var3, "jValueParameters");
      Iterable var7 = CollectionsKt.withIndex((Iterable)var3);
      Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
      Iterator var11 = var7.iterator();

      boolean var5;
      boolean var6;
      for(var5 = false; var11.hasNext(); var5 = var6) {
         IndexedValue var16 = (IndexedValue)var11.next();
         int var4 = var16.component1();
         JavaValueParameter var10 = (JavaValueParameter)var16.component2();
         Annotations var12 = LazyJavaAnnotationsKt.resolveAnnotations(var1, (JavaAnnotationOwner)var10);
         TypeUsage var8 = TypeUsage.COMMON;
         JavaArrayType var17 = null;
         JavaTypeAttributes var18 = JavaTypeResolverKt.toAttributes$default(var8, false, (TypeParameterDescriptor)null, 3, (Object)null);
         Pair var21;
         if (var10.isVararg()) {
            JavaType var13 = var10.getType();
            if (var13 instanceof JavaArrayType) {
               var17 = (JavaArrayType)var13;
            }

            if (var17 == null) {
               StringBuilder var15 = new StringBuilder();
               var15.append("Vararg parameter should be an array: ");
               var15.append(var10);
               throw new AssertionError(var15.toString());
            }

            KotlinType var20 = var1.getTypeResolver().transformArrayType(var17, var18, true);
            var21 = TuplesKt.to(var20, var1.getModule().getBuiltIns().getArrayElementType(var20));
         } else {
            var21 = TuplesKt.to(var1.getTypeResolver().transformJavaType(var10.getType(), var18), (Object)null);
         }

         KotlinType var24 = (KotlinType)var21.component1();
         KotlinType var14 = (KotlinType)var21.component2();
         Name var22;
         if (Intrinsics.areEqual(var2.getName().asString(), "equals") && var3.size() == 1 && Intrinsics.areEqual(var1.getModule().getBuiltIns().getNullableAnyType(), var24)) {
            var22 = Name.identifier("other");
            var6 = var5;
         } else {
            Name var19 = var10.getName();
            if (var19 == null) {
               var5 = true;
            }

            var6 = var5;
            var22 = var19;
            if (var19 == null) {
               StringBuilder var23 = new StringBuilder();
               var23.append('p');
               var23.append(var4);
               var22 = Name.identifier(var23.toString());
               Intrinsics.checkNotNullExpressionValue(var22, "identifier(\"p$index\")");
               var6 = var5;
            }
         }

         Intrinsics.checkNotNullExpressionValue(var22, "if (function.name.asStri…(\"p$index\")\n            }");
         var9.add(new ValueParameterDescriptorImpl((CallableDescriptor)var2, (ValueParameterDescriptor)null, var4, var12, var22, var24, false, false, false, var14, (SourceElement)var1.getComponents().getSourceElementFactory().source((JavaElement)var10)));
      }

      return new ResolvedValueParameters(CollectionsKt.toList((Iterable)((List)var9)), var5);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Lazy scope for ");
      var1.append(this.getOwnerDescriptor());
      return var1.toString();
   }

   protected static final class MethodSignatureData {
      private final List<String> errors;
      private final boolean hasStableParameterNames;
      private final KotlinType receiverType;
      private final KotlinType returnType;
      private final List<TypeParameterDescriptor> typeParameters;
      private final List<ValueParameterDescriptor> valueParameters;

      public MethodSignatureData(KotlinType var1, KotlinType var2, List<? extends ValueParameterDescriptor> var3, List<? extends TypeParameterDescriptor> var4, boolean var5, List<String> var6) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var3, "valueParameters");
         Intrinsics.checkNotNullParameter(var4, "typeParameters");
         Intrinsics.checkNotNullParameter(var6, "errors");
         super();
         this.returnType = var1;
         this.receiverType = var2;
         this.valueParameters = var3;
         this.typeParameters = var4;
         this.hasStableParameterNames = var5;
         this.errors = var6;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MethodSignatureData)) {
            return false;
         } else {
            MethodSignatureData var2 = (MethodSignatureData)var1;
            if (!Intrinsics.areEqual(this.returnType, var2.returnType)) {
               return false;
            } else if (!Intrinsics.areEqual(this.receiverType, var2.receiverType)) {
               return false;
            } else if (!Intrinsics.areEqual(this.valueParameters, var2.valueParameters)) {
               return false;
            } else if (!Intrinsics.areEqual(this.typeParameters, var2.typeParameters)) {
               return false;
            } else if (this.hasStableParameterNames != var2.hasStableParameterNames) {
               return false;
            } else {
               return Intrinsics.areEqual(this.errors, var2.errors);
            }
         }
      }

      public final List<String> getErrors() {
         return this.errors;
      }

      public final boolean getHasStableParameterNames() {
         return this.hasStableParameterNames;
      }

      public final KotlinType getReceiverType() {
         return this.receiverType;
      }

      public final KotlinType getReturnType() {
         return this.returnType;
      }

      public final List<TypeParameterDescriptor> getTypeParameters() {
         return this.typeParameters;
      }

      public final List<ValueParameterDescriptor> getValueParameters() {
         return this.valueParameters;
      }

      public int hashCode() {
         int var4 = this.returnType.hashCode();
         KotlinType var7 = this.receiverType;
         int var1;
         if (var7 == null) {
            var1 = 0;
         } else {
            var1 = var7.hashCode();
         }

         int var6 = this.valueParameters.hashCode();
         int var5 = this.typeParameters.hashCode();
         byte var3 = this.hasStableParameterNames;
         byte var2 = var3;
         if (var3 != 0) {
            var2 = 1;
         }

         return ((((var4 * 31 + var1) * 31 + var6) * 31 + var5) * 31 + var2) * 31 + this.errors.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("MethodSignatureData(returnType=");
         var1.append(this.returnType);
         var1.append(", receiverType=");
         var1.append(this.receiverType);
         var1.append(", valueParameters=");
         var1.append(this.valueParameters);
         var1.append(", typeParameters=");
         var1.append(this.typeParameters);
         var1.append(", hasStableParameterNames=");
         var1.append(this.hasStableParameterNames);
         var1.append(", errors=");
         var1.append(this.errors);
         var1.append(')');
         return var1.toString();
      }
   }

   protected static final class ResolvedValueParameters {
      private final List<ValueParameterDescriptor> descriptors;
      private final boolean hasSynthesizedNames;

      public ResolvedValueParameters(List<? extends ValueParameterDescriptor> var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptors");
         super();
         this.descriptors = var1;
         this.hasSynthesizedNames = var2;
      }

      public final List<ValueParameterDescriptor> getDescriptors() {
         return this.descriptors;
      }

      public final boolean getHasSynthesizedNames() {
         return this.hasSynthesizedNames;
      }
   }
}
