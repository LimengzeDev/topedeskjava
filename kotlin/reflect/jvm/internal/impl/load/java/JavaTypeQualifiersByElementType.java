package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

public final class JavaTypeQualifiersByElementType {
   private final EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> defaultQualifiers;

   public JavaTypeQualifiersByElementType(EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> var1) {
      Intrinsics.checkNotNullParameter(var1, "defaultQualifiers");
      super();
      this.defaultQualifiers = var1;
   }

   public final JavaDefaultQualifiers get(AnnotationQualifierApplicabilityType var1) {
      return (JavaDefaultQualifiers)this.defaultQualifiers.get(var1);
   }

   public final EnumMap<AnnotationQualifierApplicabilityType, JavaDefaultQualifiers> getDefaultQualifiers() {
      return this.defaultQualifiers;
   }
}
