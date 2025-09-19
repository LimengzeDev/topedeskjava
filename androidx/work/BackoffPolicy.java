package androidx.work;

public enum BackoffPolicy {
   private static final BackoffPolicy[] $VALUES;
   EXPONENTIAL,
   LINEAR;

   static {
      BackoffPolicy var0 = new BackoffPolicy("EXPONENTIAL", 0);
      EXPONENTIAL = var0;
      BackoffPolicy var1 = new BackoffPolicy("LINEAR", 1);
      LINEAR = var1;
      $VALUES = new BackoffPolicy[]{var0, var1};
   }
}
