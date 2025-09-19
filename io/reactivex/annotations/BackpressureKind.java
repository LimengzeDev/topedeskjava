package io.reactivex.annotations;

public enum BackpressureKind {
   private static final BackpressureKind[] $VALUES;
   ERROR,
   FULL,
   NONE,
   PASS_THROUGH,
   SPECIAL,
   UNBOUNDED_IN;

   static {
      BackpressureKind var3 = new BackpressureKind("PASS_THROUGH", 0);
      PASS_THROUGH = var3;
      BackpressureKind var2 = new BackpressureKind("FULL", 1);
      FULL = var2;
      BackpressureKind var4 = new BackpressureKind("SPECIAL", 2);
      SPECIAL = var4;
      BackpressureKind var0 = new BackpressureKind("UNBOUNDED_IN", 3);
      UNBOUNDED_IN = var0;
      BackpressureKind var1 = new BackpressureKind("ERROR", 4);
      ERROR = var1;
      BackpressureKind var5 = new BackpressureKind("NONE", 5);
      NONE = var5;
      $VALUES = new BackpressureKind[]{var3, var2, var4, var0, var1, var5};
   }
}
