package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

public enum JavaTypeFlexibility {
   private static final JavaTypeFlexibility[] $VALUES = $values();
   FLEXIBLE_LOWER_BOUND,
   FLEXIBLE_UPPER_BOUND,
   INFLEXIBLE;

   // $FF: synthetic method
   private static final JavaTypeFlexibility[] $values() {
      return new JavaTypeFlexibility[]{INFLEXIBLE, FLEXIBLE_UPPER_BOUND, FLEXIBLE_LOWER_BOUND};
   }
}
