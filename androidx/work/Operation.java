package androidx.work;

import androidx.lifecycle.LiveData;
import com.google.common.util.concurrent.ListenableFuture;

public interface Operation {
   State.IN_PROGRESS IN_PROGRESS = new State.IN_PROGRESS();
   State.SUCCESS SUCCESS = new State.SUCCESS();

   ListenableFuture<State.SUCCESS> getResult();

   LiveData<State> getState();

   public abstract static class State {
      State() {
      }

      public static final class FAILURE extends State {
         private final Throwable mThrowable;

         public FAILURE(Throwable var1) {
            this.mThrowable = var1;
         }

         public Throwable getThrowable() {
            return this.mThrowable;
         }

         public String toString() {
            return String.format("FAILURE (%s)", this.mThrowable.getMessage());
         }
      }

      public static final class IN_PROGRESS extends State {
         private IN_PROGRESS() {
         }

         // $FF: synthetic method
         IN_PROGRESS(Object var1) {
            this();
         }

         public String toString() {
            return "IN_PROGRESS";
         }
      }

      public static final class SUCCESS extends State {
         private SUCCESS() {
         }

         // $FF: synthetic method
         SUCCESS(Object var1) {
            this();
         }

         public String toString() {
            return "SUCCESS";
         }
      }
   }
}
