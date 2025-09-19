package kotlin.reflect.jvm.internal.impl.incremental.components;

public enum ScopeKind {
   private static final ScopeKind[] $VALUES = $values();
   CLASSIFIER,
   PACKAGE;

   // $FF: synthetic method
   private static final ScopeKind[] $values() {
      return new ScopeKind[]{PACKAGE, CLASSIFIER};
   }
}
