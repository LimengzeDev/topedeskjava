package kotlin.reflect.jvm.internal.impl.types.model;

public enum CaptureStatus {
   private static final CaptureStatus[] $VALUES = $values();
   FOR_INCORPORATION,
   FOR_SUBTYPING,
   FROM_EXPRESSION;

   // $FF: synthetic method
   private static final CaptureStatus[] $values() {
      return new CaptureStatus[]{FOR_SUBTYPING, FOR_INCORPORATION, FROM_EXPRESSION};
   }
}
