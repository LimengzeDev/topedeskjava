package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

public enum DeprecationLevelValue {
   private static final DeprecationLevelValue[] $VALUES = $values();
   ERROR,
   HIDDEN,
   WARNING;

   // $FF: synthetic method
   private static final DeprecationLevelValue[] $values() {
      return new DeprecationLevelValue[]{WARNING, ERROR, HIDDEN};
   }
}
