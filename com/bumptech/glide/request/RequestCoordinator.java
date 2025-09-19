package com.bumptech.glide.request;

public interface RequestCoordinator {
   boolean canNotifyCleared(Request var1);

   boolean canNotifyStatusChanged(Request var1);

   boolean canSetImage(Request var1);

   RequestCoordinator getRoot();

   boolean isAnyResourceSet();

   void onRequestFailed(Request var1);

   void onRequestSuccess(Request var1);

   public static enum RequestState {
      private static final RequestState[] $VALUES;
      CLEARED,
      FAILED,
      PAUSED,
      RUNNING,
      SUCCESS;

      private final boolean isComplete;

      static {
         RequestState var4 = new RequestState("RUNNING", 0, false);
         RUNNING = var4;
         RequestState var0 = new RequestState("PAUSED", 1, false);
         PAUSED = var0;
         RequestState var3 = new RequestState("CLEARED", 2, false);
         CLEARED = var3;
         RequestState var2 = new RequestState("SUCCESS", 3, true);
         SUCCESS = var2;
         RequestState var1 = new RequestState("FAILED", 4, true);
         FAILED = var1;
         $VALUES = new RequestState[]{var4, var0, var3, var2, var1};
      }

      private RequestState(boolean var3) {
         this.isComplete = var3;
      }

      boolean isComplete() {
         return this.isComplete;
      }
   }
}
