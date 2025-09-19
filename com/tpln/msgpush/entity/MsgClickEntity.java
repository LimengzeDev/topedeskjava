package com.tpln.msgpush.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"},
   d2 = {"Lcom/tpln/msgpush/entity/MsgClickEntity;", "", "appId", "", "packageName", "pushData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "getPackageName", "setPackageName", "getPushData", "setPushData", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgClickEntity {
   private String appId;
   private String packageName;
   private String pushData;

   public MsgClickEntity(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "appId");
      Intrinsics.checkNotNullParameter(var2, "packageName");
      Intrinsics.checkNotNullParameter(var3, "pushData");
      super();
      this.appId = var1;
      this.packageName = var2;
      this.pushData = var3;
   }

   // $FF: synthetic method
   public static MsgClickEntity copy$default(MsgClickEntity var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.appId;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.packageName;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.pushData;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.appId;
   }

   public final String component2() {
      return this.packageName;
   }

   public final String component3() {
      return this.pushData;
   }

   public final MsgClickEntity copy(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "appId");
      Intrinsics.checkNotNullParameter(var2, "packageName");
      Intrinsics.checkNotNullParameter(var3, "pushData");
      return new MsgClickEntity(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MsgClickEntity)) {
         return false;
      } else {
         MsgClickEntity var2 = (MsgClickEntity)var1;
         if (!Intrinsics.areEqual(this.appId, var2.appId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.pushData, var2.pushData);
         }
      }
   }

   public final String getAppId() {
      return this.appId;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getPushData() {
      return this.pushData;
   }

   public int hashCode() {
      return (this.appId.hashCode() * 31 + this.packageName.hashCode()) * 31 + this.pushData.hashCode();
   }

   public final void setAppId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.appId = var1;
   }

   public final void setPackageName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.packageName = var1;
   }

   public final void setPushData(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.pushData = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MsgClickEntity(appId=");
      var1.append(this.appId);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", pushData=");
      var1.append(this.pushData);
      var1.append(')');
      return var1.toString();
   }
}
