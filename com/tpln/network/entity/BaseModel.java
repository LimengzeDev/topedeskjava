package com.tpln.network.entity;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u008b\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0002\u0010\u0013J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\t\u0010(\u001a\u00020\u0011HÆ\u0003J\t\u0010)\u001a\u00020\u0011HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0004HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u009a\u0001\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0011HÖ\u0001J\t\u00108\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015¨\u00069"},
   d2 = {"Lcom/tpln/network/entity/BaseModel;", "T", "Ljava/io/Serializable;", "code", "", "message", "", "totalRows", "tablestore", "data", "timestampStr", "path", "timestamp", "httpStatus", "success", "", "executeTime", "", "currentTime", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZII)V", "getCode", "()J", "getCurrentTime", "()I", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getExecuteTime", "getHttpStatus", "()Ljava/lang/String;", "getMessage", "getPath", "getSuccess", "()Z", "getTablestore", "getTimestamp", "getTimestampStr", "getTotalRows", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;JLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZII)Lcom/tpln/network/entity/BaseModel;", "equals", "other", "", "hashCode", "toString", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BaseModel<T> implements Serializable {
   private final long code;
   private final int currentTime;
   private final T data;
   private final int executeTime;
   private final String httpStatus;
   private final String message;
   private final String path;
   private final boolean success;
   private final String tablestore;
   private final String timestamp;
   private final String timestampStr;
   private final long totalRows;

   public BaseModel() {
      this(0L, (String)null, 0L, (String)null, (Object)null, (String)null, (String)null, (String)null, (String)null, false, 0, 0, 4095, (DefaultConstructorMarker)null);
   }

   public BaseModel(long var1, String var3, long var4, String var6, T var7, String var8, String var9, String var10, String var11, boolean var12, int var13, int var14) {
      this.code = var1;
      this.message = var3;
      this.totalRows = var4;
      this.tablestore = var6;
      this.data = var7;
      this.timestampStr = var8;
      this.path = var9;
      this.timestamp = var10;
      this.httpStatus = var11;
      this.success = var12;
      this.executeTime = var13;
      this.currentTime = var14;
   }

   // $FF: synthetic method
   public BaseModel(long var1, String var3, long var4, String var6, Object var7, String var8, String var9, String var10, String var11, boolean var12, int var13, int var14, int var15, DefaultConstructorMarker var16) {
      long var18 = 0L;
      if ((var15 & 1) != 0) {
         var1 = 0L;
      }

      var16 = null;
      if ((var15 & 2) != 0) {
         var3 = null;
      }

      if ((var15 & 4) != 0) {
         var4 = var18;
      }

      if ((var15 & 8) != 0) {
         var6 = null;
      }

      if ((var15 & 16) != 0) {
         var7 = null;
      }

      if ((var15 & 32) != 0) {
         var8 = null;
      }

      if ((var15 & 64) != 0) {
         var9 = null;
      }

      if ((var15 & 128) != 0) {
         var10 = null;
      }

      if ((var15 & 256) != 0) {
         var11 = var16;
      }

      byte var17 = 0;
      if ((var15 & 512) != 0) {
         var12 = false;
      }

      if ((var15 & 1024) != 0) {
         var13 = 0;
      }

      if ((var15 & 2048) != 0) {
         var14 = var17;
      }

      this(var1, var3, var4, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   // $FF: synthetic method
   public static BaseModel copy$default(BaseModel var0, long var1, String var3, long var4, String var6, Object var7, String var8, String var9, String var10, String var11, boolean var12, int var13, int var14, int var15, Object var16) {
      if ((var15 & 1) != 0) {
         var1 = var0.code;
      }

      if ((var15 & 2) != 0) {
         var3 = var0.message;
      }

      if ((var15 & 4) != 0) {
         var4 = var0.totalRows;
      }

      if ((var15 & 8) != 0) {
         var6 = var0.tablestore;
      }

      if ((var15 & 16) != 0) {
         var7 = var0.data;
      }

      if ((var15 & 32) != 0) {
         var8 = var0.timestampStr;
      }

      if ((var15 & 64) != 0) {
         var9 = var0.path;
      }

      if ((var15 & 128) != 0) {
         var10 = var0.timestamp;
      }

      if ((var15 & 256) != 0) {
         var11 = var0.httpStatus;
      }

      if ((var15 & 512) != 0) {
         var12 = var0.success;
      }

      if ((var15 & 1024) != 0) {
         var13 = var0.executeTime;
      }

      if ((var15 & 2048) != 0) {
         var14 = var0.currentTime;
      }

      return var0.copy(var1, var3, var4, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public final long component1() {
      return this.code;
   }

   public final boolean component10() {
      return this.success;
   }

   public final int component11() {
      return this.executeTime;
   }

   public final int component12() {
      return this.currentTime;
   }

   public final String component2() {
      return this.message;
   }

   public final long component3() {
      return this.totalRows;
   }

   public final String component4() {
      return this.tablestore;
   }

   public final T component5() {
      return this.data;
   }

   public final String component6() {
      return this.timestampStr;
   }

   public final String component7() {
      return this.path;
   }

   public final String component8() {
      return this.timestamp;
   }

   public final String component9() {
      return this.httpStatus;
   }

   public final BaseModel<T> copy(long var1, String var3, long var4, String var6, T var7, String var8, String var9, String var10, String var11, boolean var12, int var13, int var14) {
      return new BaseModel(var1, var3, var4, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BaseModel)) {
         return false;
      } else {
         BaseModel var2 = (BaseModel)var1;
         if (this.code != var2.code) {
            return false;
         } else if (!Intrinsics.areEqual(this.message, var2.message)) {
            return false;
         } else if (this.totalRows != var2.totalRows) {
            return false;
         } else if (!Intrinsics.areEqual(this.tablestore, var2.tablestore)) {
            return false;
         } else if (!Intrinsics.areEqual(this.data, var2.data)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timestampStr, var2.timestampStr)) {
            return false;
         } else if (!Intrinsics.areEqual(this.path, var2.path)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timestamp, var2.timestamp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.httpStatus, var2.httpStatus)) {
            return false;
         } else if (this.success != var2.success) {
            return false;
         } else if (this.executeTime != var2.executeTime) {
            return false;
         } else {
            return this.currentTime == var2.currentTime;
         }
      }
   }

   public final long getCode() {
      return this.code;
   }

   public final int getCurrentTime() {
      return this.currentTime;
   }

   public final T getData() {
      return this.data;
   }

   public final int getExecuteTime() {
      return this.executeTime;
   }

   public final String getHttpStatus() {
      return this.httpStatus;
   }

   public final String getMessage() {
      return this.message;
   }

   public final String getPath() {
      return this.path;
   }

   public final boolean getSuccess() {
      return this.success;
   }

   public final String getTablestore() {
      return this.tablestore;
   }

   public final String getTimestamp() {
      return this.timestamp;
   }

   public final String getTimestampStr() {
      return this.timestampStr;
   }

   public final long getTotalRows() {
      return this.totalRows;
   }

   public int hashCode() {
      int var10 = ExternalSyntheticBackport0.m(this.code);
      String var12 = this.message;
      int var7 = 0;
      int var1;
      if (var12 == null) {
         var1 = 0;
      } else {
         var1 = var12.hashCode();
      }

      int var11 = ExternalSyntheticBackport0.m(this.totalRows);
      var12 = this.tablestore;
      int var2;
      if (var12 == null) {
         var2 = 0;
      } else {
         var2 = var12.hashCode();
      }

      Object var13 = this.data;
      int var3;
      if (var13 == null) {
         var3 = 0;
      } else {
         var3 = var13.hashCode();
      }

      var12 = this.timestampStr;
      int var4;
      if (var12 == null) {
         var4 = 0;
      } else {
         var4 = var12.hashCode();
      }

      var12 = this.path;
      int var5;
      if (var12 == null) {
         var5 = 0;
      } else {
         var5 = var12.hashCode();
      }

      var12 = this.timestamp;
      int var6;
      if (var12 == null) {
         var6 = 0;
      } else {
         var6 = var12.hashCode();
      }

      var12 = this.httpStatus;
      if (var12 != null) {
         var7 = var12.hashCode();
      }

      byte var9 = this.success;
      byte var8 = var9;
      if (var9 != 0) {
         var8 = 1;
      }

      return ((((((((((var10 * 31 + var1) * 31 + var11) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + this.executeTime) * 31 + this.currentTime;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BaseModel(code=");
      var1.append(this.code);
      var1.append(", message=");
      var1.append(this.message);
      var1.append(", totalRows=");
      var1.append(this.totalRows);
      var1.append(", tablestore=");
      var1.append(this.tablestore);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(", timestampStr=");
      var1.append(this.timestampStr);
      var1.append(", path=");
      var1.append(this.path);
      var1.append(", timestamp=");
      var1.append(this.timestamp);
      var1.append(", httpStatus=");
      var1.append(this.httpStatus);
      var1.append(", success=");
      var1.append(this.success);
      var1.append(", executeTime=");
      var1.append(this.executeTime);
      var1.append(", currentTime=");
      var1.append(this.currentTime);
      var1.append(')');
      return var1.toString();
   }
}
