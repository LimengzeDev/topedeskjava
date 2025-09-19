package com.tpln.network.entity;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0006\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"},
   d2 = {"Lcom/tpln/network/entity/Result;", "T", "", "()V", "Cancel", "Error", "Loading", "NoData", "NoNet", "Success", "Lcom/tpln/network/entity/Result$Loading;", "Lcom/tpln/network/entity/Result$Success;", "Lcom/tpln/network/entity/Result$Error;", "Lcom/tpln/network/entity/Result$NoNet;", "Lcom/tpln/network/entity/Result$NoData;", "Lcom/tpln/network/entity/Result$Cancel;", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class Result<T> {
   private Result() {
   }

   // $FF: synthetic method
   public Result(DefaultConstructorMarker var1) {
      this();
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"},
      d2 = {"Lcom/tpln/network/entity/Result$Cancel;", "Lcom/tpln/network/entity/Result;", "", "()V", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Cancel extends Result {
      public static final Cancel INSTANCE = new Cancel();

      private Cancel() {
         super((DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\tHÆ\u0003JB\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0006HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"},
      d2 = {"Lcom/tpln/network/entity/Result$Error;", "T", "Lcom/tpln/network/entity/Result;", "exception", "", "message", "", "data", "code", "", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Object;J)V", "getCode", "()J", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getException", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Object;J)Lcom/tpln/network/entity/Result$Error;", "equals", "", "other", "", "hashCode", "", "toString", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Error<T> extends Result<T> {
      private final long code;
      private final T data;
      private final Throwable exception;
      private final String message;

      public Error(Throwable var1, String var2, T var3, long var4) {
         super((DefaultConstructorMarker)null);
         this.exception = var1;
         this.message = var2;
         this.data = var3;
         this.code = var4;
      }

      // $FF: synthetic method
      public Error(Throwable var1, String var2, Object var3, long var4, int var6, DefaultConstructorMarker var7) {
         if ((var6 & 1) != 0) {
            var1 = null;
         }

         if ((var6 & 2) != 0) {
            var2 = null;
         }

         if ((var6 & 4) != 0) {
            var3 = null;
         }

         this(var1, var2, var3, var4);
      }

      // $FF: synthetic method
      public static Error copy$default(Error var0, Throwable var1, String var2, Object var3, long var4, int var6, Object var7) {
         if ((var6 & 1) != 0) {
            var1 = var0.exception;
         }

         if ((var6 & 2) != 0) {
            var2 = var0.message;
         }

         if ((var6 & 4) != 0) {
            var3 = var0.data;
         }

         if ((var6 & 8) != 0) {
            var4 = var0.code;
         }

         return var0.copy(var1, var2, var3, var4);
      }

      public final Throwable component1() {
         return this.exception;
      }

      public final String component2() {
         return this.message;
      }

      public final T component3() {
         return this.data;
      }

      public final long component4() {
         return this.code;
      }

      public final Error<T> copy(Throwable var1, String var2, T var3, long var4) {
         return new Error(var1, var2, var3, var4);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Error)) {
            return false;
         } else {
            Error var2 = (Error)var1;
            if (!Intrinsics.areEqual(this.exception, var2.exception)) {
               return false;
            } else if (!Intrinsics.areEqual(this.message, var2.message)) {
               return false;
            } else if (!Intrinsics.areEqual(this.data, var2.data)) {
               return false;
            } else {
               return this.code == var2.code;
            }
         }
      }

      public final long getCode() {
         return this.code;
      }

      public final T getData() {
         return this.data;
      }

      public final Throwable getException() {
         return this.exception;
      }

      public final String getMessage() {
         return this.message;
      }

      public int hashCode() {
         Throwable var4 = this.exception;
         int var3 = 0;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = var4.hashCode();
         }

         String var5 = this.message;
         int var2;
         if (var5 == null) {
            var2 = 0;
         } else {
            var2 = var5.hashCode();
         }

         Object var6 = this.data;
         if (var6 != null) {
            var3 = var6.hashCode();
         }

         return ((var1 * 31 + var2) * 31 + var3) * 31 + ExternalSyntheticBackport0.m(this.code);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Error(exception=");
         var1.append(this.exception);
         var1.append(", message=");
         var1.append(this.message);
         var1.append(", data=");
         var1.append(this.data);
         var1.append(", code=");
         var1.append(this.code);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\r\u001a\u00020\u0006HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"},
      d2 = {"Lcom/tpln/network/entity/Result$Loading;", "Lcom/tpln/network/entity/Result;", "", "showLoading", "", "isShowDialog", "", "(Ljava/lang/Integer;Z)V", "()Z", "getShowLoading", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Integer;Z)Lcom/tpln/network/entity/Result$Loading;", "equals", "other", "", "hashCode", "toString", "", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Loading extends Result {
      private final boolean isShowDialog;
      private final Integer showLoading;

      public Loading() {
         this((Integer)null, false, 3, (DefaultConstructorMarker)null);
      }

      public Loading(Integer var1, boolean var2) {
         super((DefaultConstructorMarker)null);
         this.showLoading = var1;
         this.isShowDialog = var2;
      }

      // $FF: synthetic method
      public Loading(Integer var1, boolean var2, int var3, DefaultConstructorMarker var4) {
         if ((var3 & 1) != 0) {
            var1 = null;
         }

         if ((var3 & 2) != 0) {
            var2 = false;
         }

         this(var1, var2);
      }

      // $FF: synthetic method
      public static Loading copy$default(Loading var0, Integer var1, boolean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.showLoading;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.isShowDialog;
         }

         return var0.copy(var1, var2);
      }

      public final Integer component1() {
         return this.showLoading;
      }

      public final boolean component2() {
         return this.isShowDialog;
      }

      public final Loading copy(Integer var1, boolean var2) {
         return new Loading(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Loading)) {
            return false;
         } else {
            Loading var2 = (Loading)var1;
            if (!Intrinsics.areEqual(this.showLoading, var2.showLoading)) {
               return false;
            } else {
               return this.isShowDialog == var2.isShowDialog;
            }
         }
      }

      public final Integer getShowLoading() {
         return this.showLoading;
      }

      public int hashCode() {
         Integer var4 = this.showLoading;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = var4.hashCode();
         }

         byte var3 = this.isShowDialog;
         byte var2 = var3;
         if (var3 != 0) {
            var2 = 1;
         }

         return var1 * 31 + var2;
      }

      public final boolean isShowDialog() {
         return this.isShowDialog;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Loading(showLoading=");
         var1.append(this.showLoading);
         var1.append(", isShowDialog=");
         var1.append(this.isShowDialog);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0015\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\f¨\u0006\u001d"},
      d2 = {"Lcom/tpln/network/entity/Result$NoData;", "Lcom/tpln/network/entity/Result;", "", "text", "", "drawable", "message", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getDrawable", "()Ljava/lang/Integer;", "setDrawable", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMessage", "()Ljava/lang/String;", "getText", "setText", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tpln/network/entity/Result$NoData;", "equals", "", "other", "", "hashCode", "toString", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class NoData extends Result {
      private Integer drawable;
      private final String message;
      private Integer text;

      public NoData() {
         this((Integer)null, (Integer)null, (String)null, 7, (DefaultConstructorMarker)null);
      }

      public NoData(Integer var1, Integer var2, String var3) {
         super((DefaultConstructorMarker)null);
         this.text = var1;
         this.drawable = var2;
         this.message = var3;
      }

      // $FF: synthetic method
      public NoData(Integer var1, Integer var2, String var3, int var4, DefaultConstructorMarker var5) {
         if ((var4 & 1) != 0) {
            var1 = null;
         }

         if ((var4 & 2) != 0) {
            var2 = null;
         }

         if ((var4 & 4) != 0) {
            var3 = null;
         }

         this(var1, var2, var3);
      }

      // $FF: synthetic method
      public static NoData copy$default(NoData var0, Integer var1, Integer var2, String var3, int var4, Object var5) {
         if ((var4 & 1) != 0) {
            var1 = var0.text;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.drawable;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.message;
         }

         return var0.copy(var1, var2, var3);
      }

      public final Integer component1() {
         return this.text;
      }

      public final Integer component2() {
         return this.drawable;
      }

      public final String component3() {
         return this.message;
      }

      public final NoData copy(Integer var1, Integer var2, String var3) {
         return new NoData(var1, var2, var3);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof NoData)) {
            return false;
         } else {
            NoData var2 = (NoData)var1;
            if (!Intrinsics.areEqual(this.text, var2.text)) {
               return false;
            } else if (!Intrinsics.areEqual(this.drawable, var2.drawable)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.message, var2.message);
            }
         }
      }

      public final Integer getDrawable() {
         return this.drawable;
      }

      public final String getMessage() {
         return this.message;
      }

      public final Integer getText() {
         return this.text;
      }

      public int hashCode() {
         Integer var4 = this.text;
         int var3 = 0;
         int var1;
         if (var4 == null) {
            var1 = 0;
         } else {
            var1 = var4.hashCode();
         }

         var4 = this.drawable;
         int var2;
         if (var4 == null) {
            var2 = 0;
         } else {
            var2 = var4.hashCode();
         }

         String var5 = this.message;
         if (var5 != null) {
            var3 = var5.hashCode();
         }

         return (var1 * 31 + var2) * 31 + var3;
      }

      public final void setDrawable(Integer var1) {
         this.drawable = var1;
      }

      public final void setText(Integer var1) {
         this.text = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("NoData(text=");
         var1.append(this.text);
         var1.append(", drawable=");
         var1.append(this.drawable);
         var1.append(", message=");
         var1.append(this.message);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0010"},
      d2 = {"Lcom/tpln/network/entity/Result$NoNet;", "Lcom/tpln/network/entity/Result;", "", "isShowDialog", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class NoNet extends Result {
      private final boolean isShowDialog;

      public NoNet() {
         this(false, 1, (DefaultConstructorMarker)null);
      }

      public NoNet(boolean var1) {
         super((DefaultConstructorMarker)null);
         this.isShowDialog = var1;
      }

      // $FF: synthetic method
      public NoNet(boolean var1, int var2, DefaultConstructorMarker var3) {
         if ((var2 & 1) != 0) {
            var1 = false;
         }

         this(var1);
      }

      // $FF: synthetic method
      public static NoNet copy$default(NoNet var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.isShowDialog;
         }

         return var0.copy(var1);
      }

      public final boolean component1() {
         return this.isShowDialog;
      }

      public final NoNet copy(boolean var1) {
         return new NoNet(var1);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof NoNet)) {
            return false;
         } else {
            NoNet var2 = (NoNet)var1;
            return this.isShowDialog == var2.isShowDialog;
         }
      }

      public int hashCode() {
         byte var2 = this.isShowDialog;
         byte var1 = var2;
         if (var2 != 0) {
            var1 = 1;
         }

         return var1;
      }

      public final boolean isShowDialog() {
         return this.isShowDialog;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("NoNet(isShowDialog=");
         var1.append(this.isShowDialog);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"},
      d2 = {"Lcom/tpln/network/entity/Result$Success;", "T", "Lcom/tpln/network/entity/Result;", "data", "message", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isDismissLoading", "", "()Z", "setDismissLoading", "(Z)V", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/tpln/network/entity/Result$Success;", "equals", "other", "", "hashCode", "", "toString", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Success<T> extends Result<T> {
      private final T data;
      private boolean isDismissLoading;
      private final String message;

      public Success() {
         this((Object)null, (String)null, 3, (DefaultConstructorMarker)null);
      }

      public Success(T var1, String var2) {
         super((DefaultConstructorMarker)null);
         this.data = var1;
         this.message = var2;
         this.isDismissLoading = true;
      }

      // $FF: synthetic method
      public Success(Object var1, String var2, int var3, DefaultConstructorMarker var4) {
         if ((var3 & 1) != 0) {
            var1 = null;
         }

         if ((var3 & 2) != 0) {
            var2 = null;
         }

         this(var1, var2);
      }

      // $FF: synthetic method
      public static Success copy$default(Success var0, Object var1, String var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.data;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.message;
         }

         return var0.copy(var1, var2);
      }

      public final T component1() {
         return this.data;
      }

      public final String component2() {
         return this.message;
      }

      public final Success<T> copy(T var1, String var2) {
         return new Success(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Success)) {
            return false;
         } else {
            Success var2 = (Success)var1;
            if (!Intrinsics.areEqual(this.data, var2.data)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.message, var2.message);
            }
         }
      }

      public final T getData() {
         return this.data;
      }

      public final String getMessage() {
         return this.message;
      }

      public int hashCode() {
         Object var3 = this.data;
         int var2 = 0;
         int var1;
         if (var3 == null) {
            var1 = 0;
         } else {
            var1 = var3.hashCode();
         }

         String var4 = this.message;
         if (var4 != null) {
            var2 = var4.hashCode();
         }

         return var1 * 31 + var2;
      }

      public final boolean isDismissLoading() {
         return this.isDismissLoading;
      }

      public final void setDismissLoading(boolean var1) {
         this.isDismissLoading = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Success(data=");
         var1.append(this.data);
         var1.append(", message=");
         var1.append(this.message);
         var1.append(')');
         return var1.toString();
      }
   }
}
