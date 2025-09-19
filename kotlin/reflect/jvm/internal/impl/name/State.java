package kotlin.reflect.jvm.internal.impl.name;

enum State {
   private static final State[] $VALUES = $values();
   AFTER_DOT,
   BEGINNING,
   MIDDLE;

   // $FF: synthetic method
   private static final State[] $values() {
      return new State[]{BEGINNING, MIDDLE, AFTER_DOT};
   }
}
