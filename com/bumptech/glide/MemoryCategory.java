package com.bumptech.glide;

public enum MemoryCategory {
   private static final MemoryCategory[] $VALUES;
   HIGH,
   LOW,
   NORMAL;

   private final float multiplier;

   static {
      MemoryCategory var1 = new MemoryCategory("LOW", 0, 0.5F);
      LOW = var1;
      MemoryCategory var0 = new MemoryCategory("NORMAL", 1, 1.0F);
      NORMAL = var0;
      MemoryCategory var2 = new MemoryCategory("HIGH", 2, 1.5F);
      HIGH = var2;
      $VALUES = new MemoryCategory[]{var1, var0, var2};
   }

   private MemoryCategory(float var3) {
      this.multiplier = var3;
   }

   public float getMultiplier() {
      return this.multiplier;
   }
}
