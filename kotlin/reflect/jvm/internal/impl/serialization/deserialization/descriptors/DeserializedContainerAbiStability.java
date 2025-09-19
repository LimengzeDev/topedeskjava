package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

public enum DeserializedContainerAbiStability {
   private static final DeserializedContainerAbiStability[] $VALUES = $values();
   FIR_UNSTABLE,
   IR_UNSTABLE,
   STABLE;

   // $FF: synthetic method
   private static final DeserializedContainerAbiStability[] $values() {
      return new DeserializedContainerAbiStability[]{STABLE, FIR_UNSTABLE, IR_UNSTABLE};
   }
}
