package androidx.room;

// $FF: synthetic class
public final class InvalidationTracker$$ExternalSyntheticLambda0 implements Runnable {
   public final InvalidationTracker f$0;

   // $FF: synthetic method
   public InvalidationTracker$$ExternalSyntheticLambda0(InvalidationTracker var1) {
      this.f$0 = var1;
   }

   public final void run() {
      this.f$0.onAutoCloseCallback();
   }
}
