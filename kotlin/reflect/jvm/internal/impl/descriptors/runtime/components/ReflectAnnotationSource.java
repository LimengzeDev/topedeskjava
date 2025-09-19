package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;

public final class ReflectAnnotationSource implements SourceElement {
   private final Annotation annotation;

   public ReflectAnnotationSource(Annotation var1) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      super();
      this.annotation = var1;
   }

   public final Annotation getAnnotation() {
      return this.annotation;
   }

   public SourceFile getContainingFile() {
      SourceFile var1 = SourceFile.NO_SOURCE_FILE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE_FILE");
      return var1;
   }
}
