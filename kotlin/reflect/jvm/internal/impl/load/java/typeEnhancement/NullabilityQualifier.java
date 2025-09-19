package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

public enum NullabilityQualifier {
   private static final NullabilityQualifier[] $VALUES = $values();
   FORCE_FLEXIBILITY,
   NOT_NULL,
   NULLABLE;

   // $FF: synthetic method
   private static final NullabilityQualifier[] $values() {
      return new NullabilityQualifier[]{FORCE_FLEXIBILITY, NULLABLE, NOT_NULL};
   }
}
