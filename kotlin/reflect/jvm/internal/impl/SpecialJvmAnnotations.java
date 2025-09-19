package kotlin.reflect.jvm.internal.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class SpecialJvmAnnotations {
   public static final SpecialJvmAnnotations INSTANCE = new SpecialJvmAnnotations();
   private static final ClassId JAVA_LANG_ANNOTATION_REPEATABLE;
   private static final Set<ClassId> SPECIAL_ANNOTATIONS;

   static {
      Iterable var1 = (Iterable)CollectionsKt.listOf(new FqName[]{JvmAnnotationNames.METADATA_FQ_NAME, JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION, JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION, JvmAnnotationNames.TARGET_ANNOTATION, JvmAnnotationNames.RETENTION_ANNOTATION, JvmAnnotationNames.DOCUMENTED_ANNOTATION});
      Collection var0 = (Collection)((Set)(new LinkedHashSet()));
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var0.add(ClassId.topLevel((FqName)var3.next()));
      }

      SPECIAL_ANNOTATIONS = (Set)var0;
      ClassId var2 = ClassId.topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION);
      Intrinsics.checkNotNullExpressionValue(var2, "topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION)");
      JAVA_LANG_ANNOTATION_REPEATABLE = var2;
   }

   private SpecialJvmAnnotations() {
   }

   public final ClassId getJAVA_LANG_ANNOTATION_REPEATABLE() {
      return JAVA_LANG_ANNOTATION_REPEATABLE;
   }

   public final Set<ClassId> getSPECIAL_ANNOTATIONS() {
      return SPECIAL_ANNOTATIONS;
   }

   public final boolean isAnnotatedWithContainerMetaAnnotation(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Ref.BooleanRef var2 = new Ref.BooleanRef();
      var1.loadClassAnnotations((KotlinJvmBinaryClass.AnnotationVisitor)(new KotlinJvmBinaryClass.AnnotationVisitor(var2) {
         final Ref.BooleanRef $result;

         {
            this.$result = var1;
         }

         public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
            Intrinsics.checkNotNullParameter(var1, "classId");
            Intrinsics.checkNotNullParameter(var2, "source");
            if (Intrinsics.areEqual(var1, JvmAbi.INSTANCE.getREPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION())) {
               this.$result.element = true;
            }

            return null;
         }

         public void visitEnd() {
         }
      }), (byte[])null);
      return var2.element;
   }
}
