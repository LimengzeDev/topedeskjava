package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.Preconditions;

public class BooleanResult implements Result {
   private final Status mStatus;
   private final boolean zabg;

   public BooleanResult(Status var1, boolean var2) {
      this.mStatus = (Status)Preconditions.checkNotNull(var1, "Status must not be null");
      this.zabg = var2;
   }

   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof BooleanResult)) {
         return false;
      } else {
         BooleanResult var2 = (BooleanResult)var1;
         return this.mStatus.equals(var2.mStatus) && this.zabg == var2.zabg;
      }
   }

   public Status getStatus() {
      return this.mStatus;
   }

   public boolean getValue() {
      return this.zabg;
   }

   public final int hashCode() {
      return (this.mStatus.hashCode() + 527) * 31 + this.zabg;
   }
}
