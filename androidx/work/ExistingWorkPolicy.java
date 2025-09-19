package androidx.work;

public enum ExistingWorkPolicy {
   private static final ExistingWorkPolicy[] $VALUES;
   APPEND,
   KEEP,
   REPLACE;

   static {
      ExistingWorkPolicy var1 = new ExistingWorkPolicy("REPLACE", 0);
      REPLACE = var1;
      ExistingWorkPolicy var2 = new ExistingWorkPolicy("KEEP", 1);
      KEEP = var2;
      ExistingWorkPolicy var0 = new ExistingWorkPolicy("APPEND", 2);
      APPEND = var0;
      $VALUES = new ExistingWorkPolicy[]{var1, var2, var0};
   }
}
