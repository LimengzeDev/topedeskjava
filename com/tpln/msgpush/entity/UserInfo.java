package com.tpln.msgpush.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006%"},
   d2 = {"Lcom/tpln/msgpush/entity/UserInfo;", "", "sourceUserId", "", "sourceUserName", "sourceUserAvatar", "targetUserId", "targetUserName", "targetUserAvatar", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSourceUserAvatar", "()Ljava/lang/String;", "setSourceUserAvatar", "(Ljava/lang/String;)V", "getSourceUserId", "setSourceUserId", "getSourceUserName", "setSourceUserName", "getTargetUserAvatar", "setTargetUserAvatar", "getTargetUserId", "setTargetUserId", "getTargetUserName", "setTargetUserName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class UserInfo {
   private String sourceUserAvatar;
   private String sourceUserId;
   private String sourceUserName;
   private String targetUserAvatar;
   private String targetUserId;
   private String targetUserName;

   public UserInfo(String var1, String var2, String var3, String var4, String var5, String var6) {
      this.sourceUserId = var1;
      this.sourceUserName = var2;
      this.sourceUserAvatar = var3;
      this.targetUserId = var4;
      this.targetUserName = var5;
      this.targetUserAvatar = var6;
   }

   // $FF: synthetic method
   public static UserInfo copy$default(UserInfo var0, String var1, String var2, String var3, String var4, String var5, String var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.sourceUserId;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.sourceUserName;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.sourceUserAvatar;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.targetUserId;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.targetUserName;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.targetUserAvatar;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   public final String component1() {
      return this.sourceUserId;
   }

   public final String component2() {
      return this.sourceUserName;
   }

   public final String component3() {
      return this.sourceUserAvatar;
   }

   public final String component4() {
      return this.targetUserId;
   }

   public final String component5() {
      return this.targetUserName;
   }

   public final String component6() {
      return this.targetUserAvatar;
   }

   public final UserInfo copy(String var1, String var2, String var3, String var4, String var5, String var6) {
      return new UserInfo(var1, var2, var3, var4, var5, var6);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof UserInfo)) {
         return false;
      } else {
         UserInfo var2 = (UserInfo)var1;
         if (!Intrinsics.areEqual(this.sourceUserId, var2.sourceUserId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.sourceUserName, var2.sourceUserName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.sourceUserAvatar, var2.sourceUserAvatar)) {
            return false;
         } else if (!Intrinsics.areEqual(this.targetUserId, var2.targetUserId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.targetUserName, var2.targetUserName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.targetUserAvatar, var2.targetUserAvatar);
         }
      }
   }

   public final String getSourceUserAvatar() {
      return this.sourceUserAvatar;
   }

   public final String getSourceUserId() {
      return this.sourceUserId;
   }

   public final String getSourceUserName() {
      return this.sourceUserName;
   }

   public final String getTargetUserAvatar() {
      return this.targetUserAvatar;
   }

   public final String getTargetUserId() {
      return this.targetUserId;
   }

   public final String getTargetUserName() {
      return this.targetUserName;
   }

   public int hashCode() {
      String var7 = this.sourceUserId;
      int var6 = 0;
      int var1;
      if (var7 == null) {
         var1 = 0;
      } else {
         var1 = var7.hashCode();
      }

      var7 = this.sourceUserName;
      int var2;
      if (var7 == null) {
         var2 = 0;
      } else {
         var2 = var7.hashCode();
      }

      var7 = this.sourceUserAvatar;
      int var3;
      if (var7 == null) {
         var3 = 0;
      } else {
         var3 = var7.hashCode();
      }

      var7 = this.targetUserId;
      int var4;
      if (var7 == null) {
         var4 = 0;
      } else {
         var4 = var7.hashCode();
      }

      var7 = this.targetUserName;
      int var5;
      if (var7 == null) {
         var5 = 0;
      } else {
         var5 = var7.hashCode();
      }

      var7 = this.targetUserAvatar;
      if (var7 != null) {
         var6 = var7.hashCode();
      }

      return ((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6;
   }

   public final void setSourceUserAvatar(String var1) {
      this.sourceUserAvatar = var1;
   }

   public final void setSourceUserId(String var1) {
      this.sourceUserId = var1;
   }

   public final void setSourceUserName(String var1) {
      this.sourceUserName = var1;
   }

   public final void setTargetUserAvatar(String var1) {
      this.targetUserAvatar = var1;
   }

   public final void setTargetUserId(String var1) {
      this.targetUserId = var1;
   }

   public final void setTargetUserName(String var1) {
      this.targetUserName = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UserInfo(sourceUserId=");
      var1.append(this.sourceUserId);
      var1.append(", sourceUserName=");
      var1.append(this.sourceUserName);
      var1.append(", sourceUserAvatar=");
      var1.append(this.sourceUserAvatar);
      var1.append(", targetUserId=");
      var1.append(this.targetUserId);
      var1.append(", targetUserName=");
      var1.append(this.targetUserName);
      var1.append(", targetUserAvatar=");
      var1.append(this.targetUserAvatar);
      var1.append(')');
      return var1.toString();
   }
}
