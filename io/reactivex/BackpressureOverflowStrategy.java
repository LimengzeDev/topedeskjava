package io.reactivex;

public enum BackpressureOverflowStrategy {
   private static final BackpressureOverflowStrategy[] $VALUES;
   DROP_LATEST,
   DROP_OLDEST,
   ERROR;

   static {
      BackpressureOverflowStrategy var1 = new BackpressureOverflowStrategy("ERROR", 0);
      ERROR = var1;
      BackpressureOverflowStrategy var2 = new BackpressureOverflowStrategy("DROP_OLDEST", 1);
      DROP_OLDEST = var2;
      BackpressureOverflowStrategy var0 = new BackpressureOverflowStrategy("DROP_LATEST", 2);
      DROP_LATEST = var0;
      $VALUES = new BackpressureOverflowStrategy[]{var1, var2, var0};
   }
}
