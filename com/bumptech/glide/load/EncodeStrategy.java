package com.bumptech.glide.load;

public enum EncodeStrategy {
   private static final EncodeStrategy[] $VALUES;
   NONE,
   SOURCE,
   TRANSFORMED;

   static {
      EncodeStrategy var2 = new EncodeStrategy("SOURCE", 0);
      SOURCE = var2;
      EncodeStrategy var0 = new EncodeStrategy("TRANSFORMED", 1);
      TRANSFORMED = var0;
      EncodeStrategy var1 = new EncodeStrategy("NONE", 2);
      NONE = var1;
      $VALUES = new EncodeStrategy[]{var2, var0, var1};
   }
}
