package kotlin.reflect.jvm.internal.impl.renderer;

public enum OverrideRenderingPolicy {
   private static final OverrideRenderingPolicy[] $VALUES = $values();
   RENDER_OPEN,
   RENDER_OPEN_OVERRIDE,
   RENDER_OVERRIDE;

   // $FF: synthetic method
   private static final OverrideRenderingPolicy[] $values() {
      return new OverrideRenderingPolicy[]{RENDER_OVERRIDE, RENDER_OPEN, RENDER_OPEN_OVERRIDE};
   }
}
