package kotlin.reflect.jvm.internal.impl.renderer;

public enum PropertyAccessorRenderingPolicy {
   private static final PropertyAccessorRenderingPolicy[] $VALUES = $values();
   DEBUG,
   NONE,
   PRETTY;

   // $FF: synthetic method
   private static final PropertyAccessorRenderingPolicy[] $values() {
      return new PropertyAccessorRenderingPolicy[]{PRETTY, DEBUG, NONE};
   }
}
