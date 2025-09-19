package com.google.common.cache;

public enum RemovalCause {
   private static final RemovalCause[] $VALUES;
   COLLECTED,
   EXPIRED,
   EXPLICIT,
   REPLACED,
   SIZE;

   static {
      RemovalCause var1 = new RemovalCause("EXPLICIT", 0) {
         boolean wasEvicted() {
            return false;
         }
      };
      EXPLICIT = var1;
      RemovalCause var0 = new RemovalCause("REPLACED", 1) {
         boolean wasEvicted() {
            return false;
         }
      };
      REPLACED = var0;
      RemovalCause var4 = new RemovalCause("COLLECTED", 2) {
         boolean wasEvicted() {
            return true;
         }
      };
      COLLECTED = var4;
      RemovalCause var3 = new RemovalCause("EXPIRED", 3) {
         boolean wasEvicted() {
            return true;
         }
      };
      EXPIRED = var3;
      RemovalCause var2 = new RemovalCause("SIZE", 4) {
         boolean wasEvicted() {
            return true;
         }
      };
      SIZE = var2;
      $VALUES = new RemovalCause[]{var1, var0, var4, var3, var2};
   }

   private RemovalCause() {
   }

   // $FF: synthetic method
   RemovalCause(Object var3) {
      this();
   }

   abstract boolean wasEvicted();
}
