package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class AnnotationsImpl implements Annotations {
   private final List<AnnotationDescriptor> annotations;

   public AnnotationsImpl(List<? extends AnnotationDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      super();
      this.annotations = var1;
   }

   public AnnotationDescriptor findAnnotation(FqName var1) {
      return Annotations.DefaultImpls.findAnnotation(this, var1);
   }

   public boolean hasAnnotation(FqName var1) {
      return Annotations.DefaultImpls.hasAnnotation(this, var1);
   }

   public boolean isEmpty() {
      return this.annotations.isEmpty();
   }

   public Iterator<AnnotationDescriptor> iterator() {
      return this.annotations.iterator();
   }

   public String toString() {
      return this.annotations.toString();
   }
}
