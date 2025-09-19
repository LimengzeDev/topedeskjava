package kotlin.reflect.jvm.internal.impl.storage;

class SingleThreadValue<T> {
   private final Thread thread;
   private final T value;

   SingleThreadValue(T var1) {
      this.value = var1;
      this.thread = Thread.currentThread();
   }

   public T getValue() {
      if (this.hasValue()) {
         return this.value;
      } else {
         throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
      }
   }

   public boolean hasValue() {
      boolean var1;
      if (this.thread == Thread.currentThread()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
