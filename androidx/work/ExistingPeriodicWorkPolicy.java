package androidx.work;

public enum ExistingPeriodicWorkPolicy {
   private static final ExistingPeriodicWorkPolicy[] $VALUES;
   KEEP,
   REPLACE;

   static {
      ExistingPeriodicWorkPolicy var1 = new ExistingPeriodicWorkPolicy("REPLACE", 0);
      REPLACE = var1;
      ExistingPeriodicWorkPolicy var0 = new ExistingPeriodicWorkPolicy("KEEP", 1);
      KEEP = var0;
      $VALUES = new ExistingPeriodicWorkPolicy[]{var1, var0};
   }
}
