package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class LazyJavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {
   static final KProperty<Object>[] $$delegatedProperties;
   private final NotNullLazyValue allValueArguments$delegate;
   private final LazyJavaResolverContext c;
   private final NullableLazyValue fqName$delegate;
   private final boolean isFreshlySupportedTypeUseAnnotation;
   private final boolean isIdeExternalAnnotation;
   private final JavaAnnotation javaAnnotation;
   private final JavaSourceElement source;
   private final NotNullLazyValue type$delegate;

   static {
      Class var0 = LazyJavaAnnotationDescriptor.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "allValueArguments", "getAllValueArguments()Ljava/util/Map;")))};
   }

   public LazyJavaAnnotationDescriptor(LazyJavaResolverContext var1, JavaAnnotation var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "javaAnnotation");
      super();
      this.c = var1;
      this.javaAnnotation = var2;
      this.fqName$delegate = var1.getStorageManager().createNullableLazyValue((Function0)(new Function0<FqName>(this) {
         final LazyJavaAnnotationDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final FqName invoke() {
            ClassId var1 = this.this$0.javaAnnotation.getClassId();
            FqName var2;
            if (var1 != null) {
               var2 = var1.asSingleFqName();
            } else {
               var2 = null;
            }

            return var2;
         }
      }));
      this.type$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<SimpleType>(this) {
         final LazyJavaAnnotationDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final SimpleType invoke() {
            FqName var3 = this.this$0.getFqName();
            if (var3 == null) {
               return (SimpleType)ErrorUtils.createErrorType(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, this.this$0.javaAnnotation.toString());
            } else {
               ClassDescriptor var2 = JavaToKotlinClassMapper.mapJavaToKotlin$default(JavaToKotlinClassMapper.INSTANCE, var3, this.this$0.c.getModule().getBuiltIns(), (Integer)null, 4, (Object)null);
               ClassDescriptor var1 = var2;
               if (var2 == null) {
                  JavaClass var4 = this.this$0.javaAnnotation.resolve();
                  if (var4 != null) {
                     var2 = this.this$0.c.getComponents().getModuleClassResolver().resolveClass(var4);
                  } else {
                     var2 = null;
                  }

                  var1 = var2;
                  if (var2 == null) {
                     var1 = this.this$0.createTypeForMissingDependencies(var3);
                  }
               }

               return var1.getDefaultType();
            }
         }
      }));
      this.source = var1.getComponents().getSourceElementFactory().source((JavaElement)var2);
      this.allValueArguments$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Map<Name, ? extends ConstantValue<?>>>(this) {
         final LazyJavaAnnotationDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final Map<Name, ConstantValue<?>> invoke() {
            Iterable var1 = (Iterable)this.this$0.javaAnnotation.getArguments();
            LazyJavaAnnotationDescriptor var4 = this.this$0;
            Collection var3 = (Collection)(new ArrayList());
            Iterator var5 = var1.iterator();

            while(var5.hasNext()) {
               JavaAnnotationArgument var6 = (JavaAnnotationArgument)var5.next();
               Name var2 = var6.getName();
               Name var7 = var2;
               if (var2 == null) {
                  var7 = JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME;
               }

               ConstantValue var8 = var4.resolveAnnotationArgument(var6);
               Pair var9;
               if (var8 != null) {
                  var9 = TuplesKt.to(var7, var8);
               } else {
                  var9 = null;
               }

               if (var9 != null) {
                  var3.add(var9);
               }
            }

            return MapsKt.toMap((Iterable)((List)var3));
         }
      }));
      this.isIdeExternalAnnotation = var2.isIdeExternalAnnotation();
      if (!var2.isFreshlySupportedTypeUseAnnotation() && !var3) {
         var3 = false;
      } else {
         var3 = true;
      }

      this.isFreshlySupportedTypeUseAnnotation = var3;
   }

   // $FF: synthetic method
   public LazyJavaAnnotationDescriptor(LazyJavaResolverContext var1, JavaAnnotation var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this(var1, var2, var3);
   }

   private final ClassDescriptor createTypeForMissingDependencies(FqName var1) {
      ModuleDescriptor var2 = this.c.getModule();
      ClassId var3 = ClassId.topLevel(var1);
      Intrinsics.checkNotNullExpressionValue(var3, "topLevel(fqName)");
      return FindClassInModuleKt.findNonGenericClassAcrossDependencies(var2, var3, this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses());
   }

   private final ConstantValue<?> resolveAnnotationArgument(JavaAnnotationArgument var1) {
      ConstantValue var4;
      if (var1 instanceof JavaLiteralAnnotationArgument) {
         var4 = ConstantValueFactory.INSTANCE.createConstantValue(((JavaLiteralAnnotationArgument)var1).getValue());
      } else if (var1 instanceof JavaEnumValueAnnotationArgument) {
         JavaEnumValueAnnotationArgument var5 = (JavaEnumValueAnnotationArgument)var1;
         var4 = this.resolveFromEnumValue(var5.getEnumClassId(), var5.getEntryName());
      } else if (var1 instanceof JavaArrayAnnotationArgument) {
         JavaArrayAnnotationArgument var3 = (JavaArrayAnnotationArgument)var1;
         Name var2 = var3.getName();
         Name var6 = var2;
         if (var2 == null) {
            var6 = JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME;
         }

         Intrinsics.checkNotNullExpressionValue(var6, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
         var4 = this.resolveFromArray(var6, var3.getElements());
      } else if (var1 instanceof JavaAnnotationAsAnnotationArgument) {
         var4 = this.resolveFromAnnotation(((JavaAnnotationAsAnnotationArgument)var1).getAnnotation());
      } else if (var1 instanceof JavaClassObjectAnnotationArgument) {
         var4 = this.resolveFromJavaClassObjectType(((JavaClassObjectAnnotationArgument)var1).getReferencedType());
      } else {
         var4 = null;
      }

      return var4;
   }

   private final ConstantValue<?> resolveFromAnnotation(JavaAnnotation var1) {
      return (ConstantValue)(new AnnotationValue((AnnotationDescriptor)(new LazyJavaAnnotationDescriptor(this.c, var1, false, 4, (DefaultConstructorMarker)null))));
   }

   private final ConstantValue<?> resolveFromArray(Name var1, List<? extends JavaAnnotationArgument> var2) {
      SimpleType var3 = this.getType();
      Intrinsics.checkNotNullExpressionValue(var3, "type");
      if (KotlinTypeKt.isError((KotlinType)var3)) {
         return null;
      } else {
         KotlinType var7;
         label25: {
            ClassDescriptor var10 = DescriptorUtilsKt.getAnnotationClass((AnnotationDescriptor)this);
            Intrinsics.checkNotNull(var10);
            ValueParameterDescriptor var6 = DescriptorResolverUtils.getAnnotationParameterByName(var1, var10);
            if (var6 != null) {
               KotlinType var11 = var6.getType();
               var7 = var11;
               if (var11 != null) {
                  break label25;
               }
            }

            var7 = (KotlinType)this.c.getComponents().getModule().getBuiltIns().getArrayType(Variance.INVARIANT, (KotlinType)ErrorUtils.createErrorType(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT));
         }

         Intrinsics.checkNotNullExpressionValue(var7, "DescriptorResolverUtils.…GUMENT)\n                )");
         Iterable var8 = (Iterable)var2;
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));

         ConstantValue var9;
         for(Iterator var5 = var8.iterator(); var5.hasNext(); var4.add(var9)) {
            ConstantValue var12 = this.resolveAnnotationArgument((JavaAnnotationArgument)var5.next());
            var9 = var12;
            if (var12 == null) {
               var9 = (ConstantValue)(new NullValue());
            }
         }

         var2 = (List)var4;
         return (ConstantValue)ConstantValueFactory.INSTANCE.createArrayValue(var2, var7);
      }
   }

   private final ConstantValue<?> resolveFromEnumValue(ClassId var1, Name var2) {
      return var1 != null && var2 != null ? (ConstantValue)(new EnumValue(var1, var2)) : null;
   }

   private final ConstantValue<?> resolveFromJavaClassObjectType(JavaType var1) {
      return KClassValue.Companion.create(this.c.getTypeResolver().transformJavaType(var1, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 3, (Object)null)));
   }

   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      return (Map)StorageKt.getValue((NotNullLazyValue)this.allValueArguments$delegate, this, $$delegatedProperties[2]);
   }

   public FqName getFqName() {
      return (FqName)StorageKt.getValue((NullableLazyValue)this.fqName$delegate, this, $$delegatedProperties[0]);
   }

   public JavaSourceElement getSource() {
      return this.source;
   }

   public SimpleType getType() {
      return (SimpleType)StorageKt.getValue((NotNullLazyValue)this.type$delegate, this, $$delegatedProperties[1]);
   }

   public final boolean isFreshlySupportedTypeUseAnnotation() {
      return this.isFreshlySupportedTypeUseAnnotation;
   }

   public boolean isIdeExternalAnnotation() {
      return this.isIdeExternalAnnotation;
   }

   public String toString() {
      return DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.FQ_NAMES_IN_TYPES, (AnnotationDescriptor)this, (AnnotationUseSiteTarget)null, 2, (Object)null);
   }
}
