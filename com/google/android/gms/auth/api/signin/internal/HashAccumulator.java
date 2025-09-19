package com.google.android.gms.auth.api.signin.internal;

public class HashAccumulator {
   private static int zaah;
   private int zaai = 1;

   public HashAccumulator addObject(Object var1) {
      int var4 = zaah;
      int var3 = this.zaai;
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = var1.hashCode();
      }

      this.zaai = var4 * var3 + var2;
      return this;
   }

   public int hash() {
      return this.zaai;
   }

   public final HashAccumulator zaa(boolean var1) {
      this.zaai = zaah * this.zaai + var1;
      return this;
   }
}
