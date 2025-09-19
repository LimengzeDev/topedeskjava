package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationMapper;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.sequences.SequencesKt;

public final class LazyJavaAnnotations implements Annotations {
   private final MemoizedFunctionToNullable<JavaAnnotation, AnnotationDescriptor> annotationDescriptors;
   private final JavaAnnotationOwner annotationOwner;
   private final boolean areAnnotationsFreshlySupported;
   private final LazyJavaResolverContext c;

   public LazyJavaAnnotations(LazyJavaResolverContext var1, JavaAnnotationOwner var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "annotationOwner");
      super();
      this.c = var1;
      this.annotationOwner = var2;
      this.areAnnotationsFreshlySupported = var3;
      this.annotationDescriptors = var1.getComponents().getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<JavaAnnotation, AnnotationDescriptor>(this) {
         final LazyJavaAnnotations this$0;

         {
            this.this$0 = var1;
         }

         public final AnnotationDescriptor invoke(JavaAnnotation var1) {
            Intrinsics.checkNotNullParameter(var1, "annotation");
            return JavaAnnotationMapper.INSTANCE.mapOrResolveJavaAnnotation(var1, this.this$0.c, this.this$0.areAnnotationsFreshlySupported);
         }
      }));
   }

   // $FF: synthetic method
   public LazyJavaAnnotations(LazyJavaResolverContext var1, JavaAnnotationOwner var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this(var1, var2, var3);
   }

   public AnnotationDescriptor findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      JavaAnnotation var2 = this.annotationOwner.findAnnotation(var1);
      AnnotationDescriptor var4;
      if (var2 != null) {
         AnnotationDescriptor var3 = (AnnotationDescriptor)((Function1)this.annotationDescriptors).invoke(var2);
         var4 = var3;
         if (var3 != null) {
            return var4;
         }
      }

      var4 = JavaAnnotationMapper.INSTANCE.findMappedJavaAnnotation(var1, this.annotationOwner, this.c);
      return var4;
   }

   public boolean hasAnnotation(FqName var1) {
      return Annotations.DefaultImpls.hasAnnotation(this, var1);
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.annotationOwner.getAnnotations().isEmpty() && !this.annotationOwner.isDeprecatedInJavaDoc()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Iterator<AnnotationDescriptor> iterator() {
      return SequencesKt.filterNotNull(SequencesKt.plus(SequencesKt.map(CollectionsKt.asSequence((Iterable)this.annotationOwner.getAnnotations()), (Function1)this.annotationDescriptors), JavaAnnotationMapper.INSTANCE.findMappedJavaAnnotation(StandardNames.FqNames.deprecated, this.annotationOwner, this.c))).iterator();
   }
}
