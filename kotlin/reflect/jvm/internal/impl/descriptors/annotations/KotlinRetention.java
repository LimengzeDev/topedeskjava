package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

public enum KotlinRetention {
   private static final KotlinRetention[] $VALUES = $values();
   BINARY,
   RUNTIME,
   SOURCE;

   // $FF: synthetic method
   private static final KotlinRetention[] $values() {
      return new KotlinRetention[]{RUNTIME, BINARY, SOURCE};
   }
}
