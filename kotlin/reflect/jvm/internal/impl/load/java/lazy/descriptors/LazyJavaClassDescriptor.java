package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.MappingUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.FakePureImplementationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Set<String> PUBLIC_METHOD_NAMES_IN_OBJECT = SetsKt.setOf(new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"});
   private final ClassDescriptor additionalSupertypeClassDescriptor;
   private final Annotations annotations;
   private final LazyJavaResolverContext c;
   private final NotNullLazyValue<List<TypeParameterDescriptor>> declaredParameters;
   private final InnerClassesScopeWrapper innerClassesScope;
   private final boolean isInner;
   private final JavaClass jClass;
   private final ClassKind kind;
   private final Modality modality;
   private final Lazy moduleAnnotations$delegate;
   private final LazyJavaResolverContext outerContext;
   private final ScopesHolderForClass<LazyJavaClassMemberScope> scopeHolder;
   private final LazyJavaStaticClassScope staticScope;
   private final LazyJavaClassTypeConstructor typeConstructor;
   private final LazyJavaClassMemberScope unsubstitutedMemberScope;
   private final Visibility visibility;

   public LazyJavaClassDescriptor(LazyJavaResolverContext var1, DeclarationDescriptor var2, JavaClass var3, ClassDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "outerContext");
      Intrinsics.checkNotNullParameter(var2, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "jClass");
      super(var1.getStorageManager(), var2, var3.getName(), (SourceElement)var1.getComponents().getSourceElementFactory().source((JavaElement)var3), false);
      this.outerContext = var1;
      this.jClass = var3;
      this.additionalSupertypeClassDescriptor = var4;
      LazyJavaResolverContext var10 = ContextKt.childForClassOrPackage$default(var1, (ClassOrPackageFragmentDescriptor)this, (JavaTypeParameterListOwner)var3, 0, 4, (Object)null);
      this.c = var10;
      JavaResolverCache var8 = var10.getComponents().getJavaResolverCache();
      ClassDescriptor var7 = (ClassDescriptor)this;
      var8.recordClass(var3, var7);
      var3.getLightClassOriginKind();
      this.moduleAnnotations$delegate = LazyKt.lazy((Function0)(new Function0<List<? extends JavaAnnotation>>(this) {
         final LazyJavaClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final List<JavaAnnotation> invoke() {
            ClassId var1 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)this.this$0);
            List var2;
            if (var1 != null) {
               var2 = this.this$0.getOuterContext().getComponents().getJavaModuleResolver().getAnnotationsForModuleOwnerOfClass(var1);
            } else {
               var2 = null;
            }

            return var2;
         }
      }));
      ClassKind var9;
      if (var3.isAnnotationType()) {
         var9 = ClassKind.ANNOTATION_CLASS;
      } else if (var3.isInterface()) {
         var9 = ClassKind.INTERFACE;
      } else if (var3.isEnum()) {
         var9 = ClassKind.ENUM_CLASS;
      } else {
         var9 = ClassKind.CLASS;
      }

      this.kind = var9;
      boolean var5;
      Modality var11;
      if (!var3.isAnnotationType() && !var3.isEnum()) {
         Modality.Companion var12 = Modality.Companion;
         boolean var6 = var3.isSealed();
         if (!var3.isSealed() && !var3.isAbstract() && !var3.isInterface()) {
            var5 = false;
         } else {
            var5 = true;
         }

         var11 = var12.convertFromFlags(var6, var5, var3.isFinal() ^ true);
      } else {
         var11 = Modality.FINAL;
      }

      this.modality = var11;
      this.visibility = var3.getVisibility();
      if (var3.getOuterClass() != null && !var3.isStatic()) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.isInner = var5;
      this.typeConstructor = new LazyJavaClassTypeConstructor(this);
      if (var4 != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      LazyJavaClassMemberScope var13 = new LazyJavaClassMemberScope(var10, var7, var3, var5, (LazyJavaClassMemberScope)null, 16, (DefaultConstructorMarker)null);
      this.unsubstitutedMemberScope = var13;
      this.scopeHolder = ScopesHolderForClass.Companion.create(var7, var10.getStorageManager(), var10.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner(), (Function1)(new Function1<KotlinTypeRefiner, LazyJavaClassMemberScope>(this) {
         final LazyJavaClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final LazyJavaClassMemberScope invoke(KotlinTypeRefiner var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            LazyJavaResolverContext var3 = this.this$0.c;
            LazyJavaClassDescriptor var4 = this.this$0;
            ClassDescriptor var5 = (ClassDescriptor)var4;
            JavaClass var6 = var4.getJClass();
            boolean var2;
            if (this.this$0.additionalSupertypeClassDescriptor != null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return new LazyJavaClassMemberScope(var3, var5, var6, var2, this.this$0.unsubstitutedMemberScope);
         }
      }));
      this.innerClassesScope = new InnerClassesScopeWrapper((MemberScope)var13);
      this.staticScope = new LazyJavaStaticClassScope(var10, var3, this);
      this.annotations = LazyJavaAnnotationsKt.resolveAnnotations(var10, (JavaAnnotationOwner)var3);
      this.declaredParameters = var10.getStorageManager().createLazyValue((Function0)(new Function0<List<? extends TypeParameterDescriptor>>(this) {
         final LazyJavaClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final List<TypeParameterDescriptor> invoke() {
            Iterable var2 = (Iterable)this.this$0.getJClass().getTypeParameters();
            LazyJavaClassDescriptor var1 = this.this$0;
            Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
            Iterator var5 = var2.iterator();

            while(var5.hasNext()) {
               JavaTypeParameter var6 = (JavaTypeParameter)var5.next();
               TypeParameterDescriptor var4 = var1.c.getTypeParameterResolver().resolveTypeParameter(var6);
               if (var4 == null) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Parameter ");
                  var7.append(var6);
                  var7.append(" surely belongs to class ");
                  var7.append(var1.getJClass());
                  var7.append(", so it must be resolved");
                  throw new AssertionError(var7.toString());
               }

               var3.add(var4);
            }

            return (List)var3;
         }
      }));
   }

   // $FF: synthetic method
   public LazyJavaClassDescriptor(LazyJavaResolverContext var1, DeclarationDescriptor var2, JavaClass var3, ClassDescriptor var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   public final LazyJavaClassDescriptor copy$descriptors_jvm(JavaResolverCache var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "javaResolverCache");
      LazyJavaResolverContext var3 = this.c;
      LazyJavaResolverContext var4 = ContextKt.replaceComponents(var3, var3.getComponents().replace(var1));
      DeclarationDescriptor var5 = this.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var5, "containingDeclaration");
      return new LazyJavaClassDescriptor(var4, var5, this.jClass, var2);
   }

   public Annotations getAnnotations() {
      return this.annotations;
   }

   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   public List<ClassConstructorDescriptor> getConstructors() {
      return (List)this.unsubstitutedMemberScope.getConstructors$descriptors_jvm().invoke();
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      return (List)this.declaredParameters.invoke();
   }

   public final JavaClass getJClass() {
      return this.jClass;
   }

   public ClassKind getKind() {
      return this.kind;
   }

   public Modality getModality() {
      return this.modality;
   }

   public final List<JavaAnnotation> getModuleAnnotations() {
      return (List)this.moduleAnnotations$delegate.getValue();
   }

   public final LazyJavaResolverContext getOuterContext() {
      return this.outerContext;
   }

   public Collection<ClassDescriptor> getSealedSubclasses() {
      Collection var8;
      if (this.modality == Modality.SEALED) {
         JavaTypeAttributes var2 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 3, (Object)null);
         Iterable var1 = (Iterable)this.jClass.getPermittedTypes();
         Collection var3 = (Collection)(new ArrayList());
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            JavaClassifierType var5 = (JavaClassifierType)var4.next();
            ClassifierDescriptor var6 = this.c.getTypeResolver().transformJavaType((JavaType)var5, var2).getConstructor().getDeclarationDescriptor();
            ClassDescriptor var7;
            if (var6 instanceof ClassDescriptor) {
               var7 = (ClassDescriptor)var6;
            } else {
               var7 = null;
            }

            if (var7 != null) {
               var3.add(var7);
            }
         }

         var8 = (Collection)CollectionsKt.sortedWith((Iterable)((List)var3), (Comparator)(new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)((ClassDescriptor)var1)).asString(), (Comparable)DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)((ClassDescriptor)var2)).asString());
            }
         }));
      } else {
         var8 = (Collection)CollectionsKt.emptyList();
      }

      return var8;
   }

   public MemberScope getStaticScope() {
      return (MemberScope)this.staticScope;
   }

   public TypeConstructor getTypeConstructor() {
      return (TypeConstructor)this.typeConstructor;
   }

   public MemberScope getUnsubstitutedInnerClassesScope() {
      return (MemberScope)this.innerClassesScope;
   }

   public LazyJavaClassMemberScope getUnsubstitutedMemberScope() {
      MemberScope var1 = super.getUnsubstitutedMemberScope();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
      return (LazyJavaClassMemberScope)var1;
   }

   protected LazyJavaClassMemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return (LazyJavaClassMemberScope)this.scopeHolder.getScope(var1);
   }

   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return null;
   }

   public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
      return null;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1;
      if (Intrinsics.areEqual(this.visibility, DescriptorVisibilities.PRIVATE) && this.jClass.getOuterClass() == null) {
         var1 = JavaDescriptorVisibilities.PACKAGE_VISIBILITY;
         Intrinsics.checkNotNullExpressionValue(var1, "{\n            JavaDescri…KAGE_VISIBILITY\n        }");
      } else {
         var1 = UtilsKt.toDescriptorVisibility(this.visibility);
      }

      return var1;
   }

   public boolean isActual() {
      return false;
   }

   public boolean isCompanionObject() {
      return false;
   }

   public boolean isData() {
      return false;
   }

   public boolean isExpect() {
      return false;
   }

   public boolean isFun() {
      return false;
   }

   public boolean isInline() {
      return false;
   }

   public boolean isInner() {
      return this.isInner;
   }

   public boolean isValue() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Lazy Java class ");
      var1.append(DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)this));
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   private final class LazyJavaClassTypeConstructor extends AbstractClassTypeConstructor {
      private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
      final LazyJavaClassDescriptor this$0;

      public LazyJavaClassTypeConstructor(LazyJavaClassDescriptor var1) {
         super(var1.c.getStorageManager());
         this.this$0 = var1;
         this.parameters = var1.c.getStorageManager().createLazyValue((Function0)(new Function0<List<? extends TypeParameterDescriptor>>(var1) {
            final LazyJavaClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final List<TypeParameterDescriptor> invoke() {
               return TypeParameterUtilsKt.computeConstructorTypeParameters((ClassifierDescriptorWithTypeParameters)this.this$0);
            }
         }));
      }

      private final KotlinType getPurelyImplementedSupertype() {
         FqName var3;
         label66: {
            var3 = this.getPurelyImplementsFqNameFromAnnotation();
            if (var3 != null) {
               boolean var1;
               if (!var3.isRoot() && var3.startsWith(StandardNames.BUILT_INS_PACKAGE_NAME)) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (var1) {
                  break label66;
               }
            }

            var3 = null;
         }

         FqName var4;
         if (var3 == null) {
            FqName var5 = FakePureImplementationsProvider.INSTANCE.getPurelyImplementedInterface(DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)this.this$0));
            var4 = var5;
            if (var5 == null) {
               return null;
            }
         } else {
            var4 = var3;
         }

         ClassDescriptor var10 = DescriptorUtilsKt.resolveTopLevelClass(this.this$0.c.getModule(), var4, (LookupLocation)NoLookupLocation.FROM_JAVA_LOADER);
         if (var10 == null) {
            return null;
         } else {
            int var2 = var10.getTypeConstructor().getParameters().size();
            List var11 = this.this$0.getTypeConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var11, "getTypeConstructor().parameters");
            int var7 = var11.size();
            Collection var8;
            List var9;
            Iterator var14;
            if (var7 == var2) {
               Iterable var13 = (Iterable)var11;
               var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var13, 10)));
               var14 = var13.iterator();

               while(var14.hasNext()) {
                  TypeParameterDescriptor var15 = (TypeParameterDescriptor)var14.next();
                  var8.add(new TypeProjectionImpl(Variance.INVARIANT, (KotlinType)var15.getDefaultType()));
               }

               var9 = (List)var8;
            } else {
               if (var7 != 1 || var2 <= 1 || var3 != null) {
                  return null;
               }

               TypeProjectionImpl var12 = new TypeProjectionImpl(Variance.INVARIANT, (KotlinType)((TypeParameterDescriptor)CollectionsKt.single(var11)).getDefaultType());
               Iterable var6 = (Iterable)(new IntRange(1, var2));
               var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
               var14 = var6.iterator();

               while(var14.hasNext()) {
                  ((IntIterator)var14).nextInt();
                  var8.add(var12);
               }

               var9 = (List)var8;
            }

            return (KotlinType)KotlinTypeFactory.simpleNotNullType(TypeAttributes.Companion.getEmpty(), var10, var9);
         }
      }

      private final FqName getPurelyImplementsFqNameFromAnnotation() {
         Annotations var2 = this.this$0.getAnnotations();
         FqName var1 = JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION;
         Intrinsics.checkNotNullExpressionValue(var1, "PURELY_IMPLEMENTS_ANNOTATION");
         AnnotationDescriptor var4 = var2.findAnnotation(var1);
         Object var3 = null;
         if (var4 == null) {
            return null;
         } else {
            Object var5 = CollectionsKt.singleOrNull((Iterable)var4.getAllValueArguments().values());
            StringValue var6;
            if (var5 instanceof StringValue) {
               var6 = (StringValue)var5;
            } else {
               var6 = null;
            }

            var1 = (FqName)var3;
            if (var6 != null) {
               String var7 = (String)var6.getValue();
               if (var7 == null) {
                  var1 = (FqName)var3;
               } else {
                  if (!FqNamesUtilKt.isValidJavaFqName(var7)) {
                     return null;
                  }

                  var1 = new FqName(var7);
               }
            }

            return var1;
         }
      }

      protected Collection<KotlinType> computeSupertypes() {
         Collection var2 = this.this$0.getJClass().getSupertypes();
         ArrayList var4 = new ArrayList(var2.size());
         ArrayList var5 = new ArrayList(0);
         KotlinType var6 = this.getPurelyImplementedSupertype();
         Iterator var7 = var2.iterator();

         while(true) {
            boolean var1 = var7.hasNext();
            KotlinType var3 = null;
            TypeConstructor var9 = null;
            if (!var1) {
               Collection var17 = (Collection)var4;
               ClassDescriptor var19 = this.this$0.additionalSupertypeClassDescriptor;
               KotlinType var10 = var3;
               if (var19 != null) {
                  var10 = MappingUtilKt.createMappedTypeParametersSubstitution(var19, (ClassDescriptor)this.this$0).buildSubstitutor().substitute((KotlinType)var19.getDefaultType(), Variance.INVARIANT);
               }

               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var17, var10);
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var17, var6);
               if (((Collection)var5).isEmpty() ^ true) {
                  ErrorReporter var12 = this.this$0.c.getComponents().getErrorReporter();
                  ClassDescriptor var11 = this.getDeclarationDescriptor();
                  Iterable var15 = (Iterable)var5;
                  Collection var14 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
                  Iterator var20 = var15.iterator();

                  while(var20.hasNext()) {
                     JavaType var16 = (JavaType)var20.next();
                     Intrinsics.checkNotNull(var16, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                     var14.add(((JavaClassifierType)var16).getPresentableText());
                  }

                  var12.reportIncompleteHierarchy(var11, (List)var14);
               }

               List var13;
               if (var17.isEmpty() ^ true) {
                  var13 = CollectionsKt.toList((Iterable)var4);
               } else {
                  var13 = CollectionsKt.listOf(this.this$0.c.getModule().getBuiltIns().getAnyType());
               }

               return (Collection)var13;
            }

            JavaClassifierType var8 = (JavaClassifierType)var7.next();
            var3 = this.this$0.c.getTypeResolver().transformJavaType((JavaType)var8, JavaTypeResolverKt.toAttributes$default(TypeUsage.SUPERTYPE, false, (TypeParameterDescriptor)null, 3, (Object)null));
            var3 = this.this$0.c.getComponents().getSignatureEnhancement().enhanceSuperType(var3, this.this$0.c);
            if (var3.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses.MockClassDescriptor) {
               var5.add(var8);
            }

            TypeConstructor var18 = var3.getConstructor();
            if (var6 != null) {
               var9 = var6.getConstructor();
            }

            if (!Intrinsics.areEqual(var18, var9) && !KotlinBuiltIns.isAnyOrNullableAny(var3)) {
               var4.add(var3);
            }
         }
      }

      public ClassDescriptor getDeclarationDescriptor() {
         return (ClassDescriptor)this.this$0;
      }

      public List<TypeParameterDescriptor> getParameters() {
         return (List)this.parameters.invoke();
      }

      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         return this.this$0.c.getComponents().getSupertypeLoopChecker();
      }

      public boolean isDenotable() {
         return true;
      }

      public String toString() {
         String var1 = this.this$0.getName().asString();
         Intrinsics.checkNotNullExpressionValue(var1, "name.asString()");
         return var1;
      }
   }
}
