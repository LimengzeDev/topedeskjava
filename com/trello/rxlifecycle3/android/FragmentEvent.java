package com.trello.rxlifecycle3.android;

public enum FragmentEvent {
   private static final FragmentEvent[] $VALUES;
   ATTACH,
   CREATE,
   CREATE_VIEW,
   DESTROY,
   DESTROY_VIEW,
   DETACH,
   PAUSE,
   RESUME,
   START,
   STOP;

   static {
      FragmentEvent var5 = new FragmentEvent("ATTACH", 0);
      ATTACH = var5;
      FragmentEvent var9 = new FragmentEvent("CREATE", 1);
      CREATE = var9;
      FragmentEvent var0 = new FragmentEvent("CREATE_VIEW", 2);
      CREATE_VIEW = var0;
      FragmentEvent var6 = new FragmentEvent("START", 3);
      START = var6;
      FragmentEvent var4 = new FragmentEvent("RESUME", 4);
      RESUME = var4;
      FragmentEvent var7 = new FragmentEvent("PAUSE", 5);
      PAUSE = var7;
      FragmentEvent var3 = new FragmentEvent("STOP", 6);
      STOP = var3;
      FragmentEvent var2 = new FragmentEvent("DESTROY_VIEW", 7);
      DESTROY_VIEW = var2;
      FragmentEvent var1 = new FragmentEvent("DESTROY", 8);
      DESTROY = var1;
      FragmentEvent var8 = new FragmentEvent("DETACH", 9);
      DETACH = var8;
      $VALUES = new FragmentEvent[]{var5, var9, var0, var6, var4, var7, var3, var2, var1, var8};
   }
}
