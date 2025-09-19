package kotlin.reflect.jvm.internal.impl.load.java;

public enum AnnotationQualifierApplicabilityType {
   private static final AnnotationQualifierApplicabilityType[] $VALUES = $values();
   FIELD("FIELD"),
   METHOD_RETURN_TYPE("METHOD"),
   TYPE_PARAMETER("TYPE_PARAMETER"),
   TYPE_PARAMETER_BOUNDS("TYPE_USE"),
   TYPE_USE("TYPE_USE"),
   VALUE_PARAMETER("PARAMETER");

   private final String javaTarget;

   // $FF: synthetic method
   private static final AnnotationQualifierApplicabilityType[] $values() {
      return new AnnotationQualifierApplicabilityType[]{METHOD_RETURN_TYPE, VALUE_PARAMETER, FIELD, TYPE_USE, TYPE_PARAMETER_BOUNDS, TYPE_PARAMETER};
   }

   private AnnotationQualifierApplicabilityType(String var3) {
      this.javaTarget = var3;
   }

   public final String getJavaTarget() {
      return this.javaTarget;
   }
}
