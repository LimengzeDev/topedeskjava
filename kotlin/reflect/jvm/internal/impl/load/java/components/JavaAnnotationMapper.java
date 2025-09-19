package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class JavaAnnotationMapper {
   private static final Name DEPRECATED_ANNOTATION_MESSAGE;
   public static final JavaAnnotationMapper INSTANCE = new JavaAnnotationMapper();
   private static final Name RETENTION_ANNOTATION_VALUE;
   private static final Name TARGET_ANNOTATION_ALLOWED_TARGETS;
   private static final Map<FqName, FqName> kotlinToJavaNameMap;

   static {
      Name var0 = Name.identifier("message");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"message\")");
      DEPRECATED_ANNOTATION_MESSAGE = var0;
      var0 = Name.identifier("allowedTargets");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"allowedTargets\")");
      TARGET_ANNOTATION_ALLOWED_TARGETS = var0;
      var0 = Name.identifier("value");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"value\")");
      RETENTION_ANNOTATION_VALUE = var0;
      kotlinToJavaNameMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(StandardNames.FqNames.target, JvmAnnotationNames.TARGET_ANNOTATION), TuplesKt.to(StandardNames.FqNames.retention, JvmAnnotationNames.RETENTION_ANNOTATION), TuplesKt.to(StandardNames.FqNames.mustBeDocumented, JvmAnnotationNames.DOCUMENTED_ANNOTATION)});
   }

   private JavaAnnotationMapper() {
   }

   // $FF: synthetic method
   public static AnnotationDescriptor mapOrResolveJavaAnnotation$default(JavaAnnotationMapper var0, JavaAnnotation var1, LazyJavaResolverContext var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      return var0.mapOrResolveJavaAnnotation(var1, var2, var3);
   }

   public final AnnotationDescriptor findMappedJavaAnnotation(FqName var1, JavaAnnotationOwner var2, LazyJavaResolverContext var3) {
      Intrinsics.checkNotNullParameter(var1, "kotlinName");
      Intrinsics.checkNotNullParameter(var2, "annotationOwner");
      Intrinsics.checkNotNullParameter(var3, "c");
      FqName var4;
      if (Intrinsics.areEqual(var1, StandardNames.FqNames.deprecated)) {
         var4 = JvmAnnotationNames.DEPRECATED_ANNOTATION;
         Intrinsics.checkNotNullExpressionValue(var4, "DEPRECATED_ANNOTATION");
         JavaAnnotation var8 = var2.findAnnotation(var4);
         if (var8 != null || var2.isDeprecatedInJavaDoc()) {
            return (AnnotationDescriptor)(new JavaDeprecatedAnnotationDescriptor(var8, var3));
         }
      }

      FqName var5 = (FqName)kotlinToJavaNameMap.get(var1);
      var4 = null;
      AnnotationDescriptor var6 = var4;
      if (var5 != null) {
         JavaAnnotation var7 = var2.findAnnotation(var5);
         var6 = var4;
         if (var7 != null) {
            var6 = mapOrResolveJavaAnnotation$default(INSTANCE, var7, var3, false, 4, (Object)null);
         }
      }

      return var6;
   }

   public final Name getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm() {
      return DEPRECATED_ANNOTATION_MESSAGE;
   }

   public final Name getRETENTION_ANNOTATION_VALUE$descriptors_jvm() {
      return RETENTION_ANNOTATION_VALUE;
   }

   public final Name getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm() {
      return TARGET_ANNOTATION_ALLOWED_TARGETS;
   }

   public final AnnotationDescriptor mapOrResolveJavaAnnotation(JavaAnnotation var1, LazyJavaResolverContext var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      Intrinsics.checkNotNullParameter(var2, "c");
      ClassId var4 = var1.getClassId();
      AnnotationDescriptor var5;
      if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.TARGET_ANNOTATION))) {
         var5 = (AnnotationDescriptor)(new JavaTargetAnnotationDescriptor(var1, var2));
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.RETENTION_ANNOTATION))) {
         var5 = (AnnotationDescriptor)(new JavaRetentionAnnotationDescriptor(var1, var2));
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.DOCUMENTED_ANNOTATION))) {
         var5 = (AnnotationDescriptor)(new JavaAnnotationDescriptor(var2, var1, StandardNames.FqNames.mustBeDocumented));
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.DEPRECATED_ANNOTATION))) {
         var5 = null;
      } else {
         var5 = (AnnotationDescriptor)(new LazyJavaAnnotationDescriptor(var2, var1, var3));
      }

      return var5;
   }
}
