package com.tpln.core.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\fR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\f¨\u0006%"},
   d2 = {"Lcom/tpln/core/bean/CustomExceptionBean;", "", "errorCode", "", "errorMessage", "additionalInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdditionalInfo", "()Ljava/lang/String;", "deviceTypeName", "getDeviceTypeName", "setDeviceTypeName", "(Ljava/lang/String;)V", "getErrorCode", "getErrorMessage", "imei", "getImei", "setImei", "timestamp", "", "getTimestamp", "()J", "setTimestamp", "(J)V", "userId", "getUserId", "setUserId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CustomExceptionBean {
   private final String additionalInfo;
   private String deviceTypeName;
   private final String errorCode;
   private final String errorMessage;
   private String imei;
   private long timestamp;
   private String userId;

   public CustomExceptionBean(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "errorCode");
      Intrinsics.checkNotNullParameter(var2, "errorMessage");
      super();
      this.errorCode = var1;
      this.errorMessage = var2;
      this.additionalInfo = var3;
      this.userId = "";
      this.imei = "";
      this.deviceTypeName = "";
   }

   // $FF: synthetic method
   public CustomExceptionBean(String var1, String var2, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static CustomExceptionBean copy$default(CustomExceptionBean var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.errorCode;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.errorMessage;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.additionalInfo;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.errorCode;
   }

   public final String component2() {
      return this.errorMessage;
   }

   public final String component3() {
      return this.additionalInfo;
   }

   public final CustomExceptionBean copy(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "errorCode");
      Intrinsics.checkNotNullParameter(var2, "errorMessage");
      return new CustomExceptionBean(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CustomExceptionBean)) {
         return false;
      } else {
         CustomExceptionBean var2 = (CustomExceptionBean)var1;
         if (!Intrinsics.areEqual(this.errorCode, var2.errorCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.errorMessage, var2.errorMessage)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.additionalInfo, var2.additionalInfo);
         }
      }
   }

   public final String getAdditionalInfo() {
      return this.additionalInfo;
   }

   public final String getDeviceTypeName() {
      return this.deviceTypeName;
   }

   public final String getErrorCode() {
      return this.errorCode;
   }

   public final String getErrorMessage() {
      return this.errorMessage;
   }

   public final String getImei() {
      return this.imei;
   }

   public final long getTimestamp() {
      return this.timestamp;
   }

   public final String getUserId() {
      return this.userId;
   }

   public int hashCode() {
      int var3 = this.errorCode.hashCode();
      int var2 = this.errorMessage.hashCode();
      String var4 = this.additionalInfo;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      return (var3 * 31 + var2) * 31 + var1;
   }

   public final void setDeviceTypeName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.deviceTypeName = var1;
   }

   public final void setImei(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.imei = var1;
   }

   public final void setTimestamp(long var1) {
      this.timestamp = var1;
   }

   public final void setUserId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.userId = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CustomExceptionBean(errorCode=");
      var1.append(this.errorCode);
      var1.append(", errorMessage=");
      var1.append(this.errorMessage);
      var1.append(", additionalInfo=");
      var1.append(this.additionalInfo);
      var1.append(')');
      return var1.toString();
   }
}
