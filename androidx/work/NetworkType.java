package androidx.work;

public enum NetworkType {
   private static final NetworkType[] $VALUES;
   CONNECTED,
   METERED,
   NOT_REQUIRED,
   NOT_ROAMING,
   UNMETERED;

   static {
      NetworkType var0 = new NetworkType("NOT_REQUIRED", 0);
      NOT_REQUIRED = var0;
      NetworkType var1 = new NetworkType("CONNECTED", 1);
      CONNECTED = var1;
      NetworkType var4 = new NetworkType("UNMETERED", 2);
      UNMETERED = var4;
      NetworkType var2 = new NetworkType("NOT_ROAMING", 3);
      NOT_ROAMING = var2;
      NetworkType var3 = new NetworkType("METERED", 4);
      METERED = var3;
      $VALUES = new NetworkType[]{var0, var1, var4, var2, var3};
   }
}
