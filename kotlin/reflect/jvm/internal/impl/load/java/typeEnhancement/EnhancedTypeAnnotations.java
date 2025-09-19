package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;

final class EnhancedTypeAnnotations implements Annotations {
   private final FqName fqNameToMatch;

   public EnhancedTypeAnnotations(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqNameToMatch");
      super();
      this.fqNameToMatch = var1;
   }

   public EnhancedTypeAnnotationDescriptor findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      EnhancedTypeAnnotationDescriptor var2;
      if (Intrinsics.areEqual(var1, this.fqNameToMatch)) {
         var2 = EnhancedTypeAnnotationDescriptor.INSTANCE;
      } else {
         var2 = null;
      }

      return var2;
   }

   public boolean hasAnnotation(FqName var1) {
      return Annotations.DefaultImpls.hasAnnotation(this, var1);
   }

   public boolean isEmpty() {
      return false;
   }

   public Iterator<AnnotationDescriptor> iterator() {
      return CollectionsKt.emptyList().iterator();
   }
}
