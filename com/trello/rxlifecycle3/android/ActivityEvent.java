package com.trello.rxlifecycle3.android;

public enum ActivityEvent {
   private static final ActivityEvent[] $VALUES;
   CREATE,
   DESTROY,
   PAUSE,
   RESUME,
   START,
   STOP;

   static {
      ActivityEvent var0 = new ActivityEvent("CREATE", 0);
      CREATE = var0;
      ActivityEvent var4 = new ActivityEvent("START", 1);
      START = var4;
      ActivityEvent var3 = new ActivityEvent("RESUME", 2);
      RESUME = var3;
      ActivityEvent var5 = new ActivityEvent("PAUSE", 3);
      PAUSE = var5;
      ActivityEvent var2 = new ActivityEvent("STOP", 4);
      STOP = var2;
      ActivityEvent var1 = new ActivityEvent("DESTROY", 5);
      DESTROY = var1;
      $VALUES = new ActivityEvent[]{var0, var4, var3, var5, var2, var1};
   }
}
