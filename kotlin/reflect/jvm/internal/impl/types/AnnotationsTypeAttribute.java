package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;

public final class AnnotationsTypeAttribute extends TypeAttribute<AnnotationsTypeAttribute> {
   private final Annotations annotations;

   public AnnotationsTypeAttribute(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      super();
      this.annotations = var1;
   }

   public AnnotationsTypeAttribute add(AnnotationsTypeAttribute var1) {
      return var1 == null ? this : new AnnotationsTypeAttribute(AnnotationsKt.composeAnnotations(this.annotations, var1.annotations));
   }

   public boolean equals(Object var1) {
      return !(var1 instanceof AnnotationsTypeAttribute) ? false : Intrinsics.areEqual(((AnnotationsTypeAttribute)var1).annotations, this.annotations);
   }

   public final Annotations getAnnotations() {
      return this.annotations;
   }

   public KClass<? extends AnnotationsTypeAttribute> getKey() {
      return Reflection.getOrCreateKotlinClass(AnnotationsTypeAttribute.class);
   }

   public int hashCode() {
      return this.annotations.hashCode();
   }

   public AnnotationsTypeAttribute intersect(AnnotationsTypeAttribute var1) {
      if (Intrinsics.areEqual(var1, this)) {
         var1 = this;
      } else {
         var1 = null;
      }

      return var1;
   }
}
