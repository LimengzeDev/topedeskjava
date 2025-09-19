package io.reactivex;

public enum BackpressureStrategy {
   private static final BackpressureStrategy[] $VALUES;
   BUFFER,
   DROP,
   ERROR,
   LATEST,
   MISSING;

   static {
      BackpressureStrategy var4 = new BackpressureStrategy("MISSING", 0);
      MISSING = var4;
      BackpressureStrategy var3 = new BackpressureStrategy("ERROR", 1);
      ERROR = var3;
      BackpressureStrategy var0 = new BackpressureStrategy("BUFFER", 2);
      BUFFER = var0;
      BackpressureStrategy var1 = new BackpressureStrategy("DROP", 3);
      DROP = var1;
      BackpressureStrategy var2 = new BackpressureStrategy("LATEST", 4);
      LATEST = var2;
      $VALUES = new BackpressureStrategy[]{var4, var3, var0, var1, var2};
   }
}
