package com.google.common.collect;

public enum BoundType {
   private static final BoundType[] $VALUES;
   CLOSED,
   OPEN;

   final boolean inclusive;

   static {
      BoundType var0 = new BoundType("OPEN", 0, false);
      OPEN = var0;
      BoundType var1 = new BoundType("CLOSED", 1, true);
      CLOSED = var1;
      $VALUES = new BoundType[]{var0, var1};
   }

   private BoundType(boolean var3) {
      this.inclusive = var3;
   }

   static BoundType forBoolean(boolean var0) {
      BoundType var1;
      if (var0) {
         var1 = CLOSED;
      } else {
         var1 = OPEN;
      }

      return var1;
   }

   BoundType flip() {
      return forBoolean(this.inclusive ^ true);
   }
}
