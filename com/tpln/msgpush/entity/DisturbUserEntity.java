package com.tpln.msgpush.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"},
   d2 = {"Lcom/tpln/msgpush/entity/DisturbUserEntity;", "", "userId", "", "(Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "setUserId", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbUserEntity {
   private String userId;

   public DisturbUserEntity(String var1) {
      Intrinsics.checkNotNullParameter(var1, "userId");
      super();
      this.userId = var1;
   }

   // $FF: synthetic method
   public static DisturbUserEntity copy$default(DisturbUserEntity var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.userId;
      }

      return var0.copy(var1);
   }

   public final String component1() {
      return this.userId;
   }

   public final DisturbUserEntity copy(String var1) {
      Intrinsics.checkNotNullParameter(var1, "userId");
      return new DisturbUserEntity(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DisturbUserEntity)) {
         return false;
      } else {
         DisturbUserEntity var2 = (DisturbUserEntity)var1;
         return Intrinsics.areEqual(this.userId, var2.userId);
      }
   }

   public final String getUserId() {
      return this.userId;
   }

   public int hashCode() {
      return this.userId.hashCode();
   }

   public final void setUserId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.userId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DisturbUserEntity(userId=");
      var1.append(this.userId);
      var1.append(')');
      return var1.toString();
   }
}
