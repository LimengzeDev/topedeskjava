package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;

final class SignatureParts extends AbstractSignatureParts<AnnotationDescriptor> {
   private final AnnotationQualifierApplicabilityType containerApplicabilityType;
   private final LazyJavaResolverContext containerContext;
   private final boolean isCovariant;
   private final boolean skipRawTypeArguments;
   private final Annotated typeContainer;

   public SignatureParts(Annotated var1, boolean var2, LazyJavaResolverContext var3, AnnotationQualifierApplicabilityType var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var3, "containerContext");
      Intrinsics.checkNotNullParameter(var4, "containerApplicabilityType");
      super();
      this.typeContainer = var1;
      this.isCovariant = var2;
      this.containerContext = var3;
      this.containerApplicabilityType = var4;
      this.skipRawTypeArguments = var5;
   }

   // $FF: synthetic method
   public SignatureParts(Annotated var1, boolean var2, LazyJavaResolverContext var3, AnnotationQualifierApplicabilityType var4, boolean var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         var5 = false;
      }

      this(var1, var2, var3, var4, var5);
   }

   public AnnotationTypeQualifierResolver getAnnotationTypeQualifierResolver() {
      return this.containerContext.getComponents().getAnnotationTypeQualifierResolver();
   }

   public Iterable<AnnotationDescriptor> getAnnotations(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return (Iterable)((KotlinType)var1).getAnnotations();
   }

   public Iterable<AnnotationDescriptor> getContainerAnnotations() {
      Annotated var1 = this.typeContainer;
      Object var2;
      if (var1 != null) {
         var2 = var1.getAnnotations();
         if (var2 != null) {
            return (Iterable)var2;
         }
      }

      var2 = CollectionsKt.emptyList();
      return (Iterable)var2;
   }

   public AnnotationQualifierApplicabilityType getContainerApplicabilityType() {
      return this.containerApplicabilityType;
   }

   public JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers() {
      return this.containerContext.getDefaultTypeQualifiers();
   }

   public boolean getContainerIsVarargParameter() {
      Annotated var2 = this.typeContainer;
      boolean var1;
      if (var2 instanceof ValueParameterDescriptor && ((ValueParameterDescriptor)var2).getVarargElementType() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean getEnableImprovementsInStrictMode() {
      return this.containerContext.getComponents().getSettings().getTypeEnhancementImprovementsInStrictMode();
   }

   public KotlinType getEnhancedForWarnings(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return TypeWithEnhancementKt.getEnhancement((KotlinType)var1);
   }

   public boolean getForceWarning(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      boolean var2;
      if ((!(var1 instanceof PossiblyExternalAnnotationDescriptor) || !((PossiblyExternalAnnotationDescriptor)var1).isIdeExternalAnnotation()) && (!(var1 instanceof LazyJavaAnnotationDescriptor) || this.getEnableImprovementsInStrictMode() || !((LazyJavaAnnotationDescriptor)var1).isFreshlySupportedTypeUseAnnotation() && this.getContainerApplicabilityType() != AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public FqNameUnsafe getFqNameUnsafe(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      ClassDescriptor var2 = TypeUtils.getClassDescriptor((KotlinType)var1);
      FqNameUnsafe var3;
      if (var2 != null) {
         var3 = DescriptorUtils.getFqName((DeclarationDescriptor)var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public boolean getSkipRawTypeArguments() {
      return this.skipRawTypeArguments;
   }

   public TypeSystemInferenceExtensionContext getTypeSystem() {
      return (TypeSystemInferenceExtensionContext)SimpleClassicTypeSystemContext.INSTANCE;
   }

   public boolean isArrayOrPrimitiveArray(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return KotlinBuiltIns.isArrayOrPrimitiveArray((KotlinType)var1);
   }

   public boolean isCovariant() {
      return this.isCovariant;
   }

   public boolean isEqual(KotlinTypeMarker var1, KotlinTypeMarker var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "other");
      return this.containerContext.getComponents().getKotlinTypeChecker().equalTypes((KotlinType)var1, (KotlinType)var2);
   }

   public boolean isFromJava(TypeParameterMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return var1 instanceof LazyJavaTypeParameterDescriptor;
   }

   public boolean isNotNullTypeParameterCompat(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return ((KotlinType)var1).unwrap() instanceof NotNullTypeParameterImpl;
   }
}
