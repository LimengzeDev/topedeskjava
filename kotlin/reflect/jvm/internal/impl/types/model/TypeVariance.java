package kotlin.reflect.jvm.internal.impl.types.model;

public enum TypeVariance {
   private static final TypeVariance[] $VALUES = $values();
   IN("in"),
   INV(""),
   OUT("out");

   private final String presentation;

   // $FF: synthetic method
   private static final TypeVariance[] $values() {
      return new TypeVariance[]{IN, OUT, INV};
   }

   private TypeVariance(String var3) {
      this.presentation = var3;
   }

   public String toString() {
      return this.presentation;
   }
}
