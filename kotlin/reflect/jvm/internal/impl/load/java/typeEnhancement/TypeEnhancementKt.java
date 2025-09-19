package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class TypeEnhancementKt {
   private static final EnhancedTypeAnnotations ENHANCED_MUTABILITY_ANNOTATIONS;
   private static final EnhancedTypeAnnotations ENHANCED_NULLABILITY_ANNOTATIONS;

   static {
      FqName var0 = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
      Intrinsics.checkNotNullExpressionValue(var0, "ENHANCED_NULLABILITY_ANNOTATION");
      ENHANCED_NULLABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(var0);
      var0 = JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION;
      Intrinsics.checkNotNullExpressionValue(var0, "ENHANCED_MUTABILITY_ANNOTATION");
      ENHANCED_MUTABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(var0);
   }

   // $FF: synthetic method
   public static final Annotations access$compositeAnnotationsOrSingle(List var0) {
      return compositeAnnotationsOrSingle(var0);
   }

   // $FF: synthetic method
   public static final ClassifierDescriptor access$enhanceMutability(ClassifierDescriptor var0, JavaTypeQualifiers var1, TypeComponentPosition var2) {
      return enhanceMutability(var0, var1, var2);
   }

   // $FF: synthetic method
   public static final EnhancedTypeAnnotations access$getENHANCED_MUTABILITY_ANNOTATIONS$p() {
      return ENHANCED_MUTABILITY_ANNOTATIONS;
   }

   // $FF: synthetic method
   public static final EnhancedTypeAnnotations access$getENHANCED_NULLABILITY_ANNOTATIONS$p() {
      return ENHANCED_NULLABILITY_ANNOTATIONS;
   }

   // $FF: synthetic method
   public static final Boolean access$getEnhancedNullability(JavaTypeQualifiers var0, TypeComponentPosition var1) {
      return getEnhancedNullability(var0, var1);
   }

   private static final Annotations compositeAnnotationsOrSingle(List<? extends Annotations> var0) {
      int var1 = var0.size();
      if (var1 != 0) {
         Annotations var2;
         if (var1 != 1) {
            var2 = (Annotations)(new CompositeAnnotations(CollectionsKt.toList((Iterable)var0)));
         } else {
            var2 = (Annotations)CollectionsKt.single(var0);
         }

         return var2;
      } else {
         throw new IllegalStateException("At least one Annotations object expected".toString());
      }
   }

   private static final ClassifierDescriptor enhanceMutability(ClassifierDescriptor var0, JavaTypeQualifiers var1, TypeComponentPosition var2) {
      JavaToKotlinClassMapper var6 = JavaToKotlinClassMapper.INSTANCE;
      boolean var3 = TypeComponentPositionKt.shouldEnhance(var2);
      Object var5 = null;
      ClassifierDescriptor var4;
      if (!var3) {
         var4 = (ClassifierDescriptor)var5;
      } else if (!(var0 instanceof ClassDescriptor)) {
         var4 = (ClassifierDescriptor)var5;
      } else {
         if (var1.getMutability() == MutabilityQualifier.READ_ONLY && var2 == TypeComponentPosition.FLEXIBLE_LOWER) {
            ClassDescriptor var8 = (ClassDescriptor)var0;
            if (var6.isMutable(var8)) {
               var4 = (ClassifierDescriptor)var6.convertMutableToReadOnly(var8);
               return var4;
            }
         }

         var4 = (ClassifierDescriptor)var5;
         if (var1.getMutability() == MutabilityQualifier.MUTABLE) {
            var4 = (ClassifierDescriptor)var5;
            if (var2 == TypeComponentPosition.FLEXIBLE_UPPER) {
               ClassDescriptor var7 = (ClassDescriptor)var0;
               var4 = (ClassifierDescriptor)var5;
               if (var6.isReadOnly(var7)) {
                  var4 = (ClassifierDescriptor)var6.convertReadOnlyToMutable(var7);
               }
            }
         }
      }

      return var4;
   }

   private static final Boolean getEnhancedNullability(JavaTypeQualifiers var0, TypeComponentPosition var1) {
      boolean var3 = TypeComponentPositionKt.shouldEnhance(var1);
      var1 = null;
      if (!var3) {
         return null;
      } else {
         NullabilityQualifier var4 = var0.getNullability();
         int var2;
         if (var4 == null) {
            var2 = -1;
         } else {
            var2 = TypeEnhancementKt.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
         }

         Boolean var5;
         if (var2 != 1) {
            if (var2 != 2) {
               var5 = var1;
            } else {
               var5 = false;
            }
         } else {
            var5 = true;
         }

         return var5;
      }
   }

   public static final boolean hasEnhancedNullability(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeEnhancementUtilsKt.hasEnhancedNullability((TypeSystemCommonBackendContext)SimpleClassicTypeSystemContext.INSTANCE, (KotlinTypeMarker)var0);
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[NullabilityQualifier.values().length];
         var0[NullabilityQualifier.NULLABLE.ordinal()] = 1;
         var0[NullabilityQualifier.NOT_NULL.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
