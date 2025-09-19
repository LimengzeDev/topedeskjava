package com.bumptech.glide;

public enum Priority {
   private static final Priority[] $VALUES;
   HIGH,
   IMMEDIATE,
   LOW,
   NORMAL;

   static {
      Priority var1 = new Priority("IMMEDIATE", 0);
      IMMEDIATE = var1;
      Priority var0 = new Priority("HIGH", 1);
      HIGH = var0;
      Priority var3 = new Priority("NORMAL", 2);
      NORMAL = var3;
      Priority var2 = new Priority("LOW", 3);
      LOW = var2;
      $VALUES = new Priority[]{var1, var0, var3, var2};
   }
}
