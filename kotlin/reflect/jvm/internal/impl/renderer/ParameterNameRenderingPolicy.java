package kotlin.reflect.jvm.internal.impl.renderer;

public enum ParameterNameRenderingPolicy {
   private static final ParameterNameRenderingPolicy[] $VALUES = $values();
   ALL,
   NONE,
   ONLY_NON_SYNTHESIZED;

   // $FF: synthetic method
   private static final ParameterNameRenderingPolicy[] $values() {
      return new ParameterNameRenderingPolicy[]{ALL, ONLY_NON_SYNTHESIZED, NONE};
   }
}
