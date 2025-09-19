package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"},
   d2 = {"Lcom/tpln/clauncher/bean/RenewFormH5Url;", "", "isShow", "", "url", "", "(ILjava/lang/String;)V", "()I", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RenewFormH5Url {
   private final int isShow;
   private final String url;

   public RenewFormH5Url(int var1, String var2) {
      this.isShow = var1;
      this.url = var2;
   }

   // $FF: synthetic method
   public static RenewFormH5Url copy$default(RenewFormH5Url var0, int var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.isShow;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.url;
      }

      return var0.copy(var1, var2);
   }

   public final int component1() {
      return this.isShow;
   }

   public final String component2() {
      return this.url;
   }

   public final RenewFormH5Url copy(int var1, String var2) {
      return new RenewFormH5Url(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RenewFormH5Url)) {
         return false;
      } else {
         RenewFormH5Url var2 = (RenewFormH5Url)var1;
         if (this.isShow != var2.isShow) {
            return false;
         } else {
            return Intrinsics.areEqual(this.url, var2.url);
         }
      }
   }

   public final String getUrl() {
      return this.url;
   }

   public int hashCode() {
      int var2 = this.isShow;
      String var3 = this.url;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return var2 * 31 + var1;
   }

   public final int isShow() {
      return this.isShow;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RenewFormH5Url(isShow=");
      var1.append(this.isShow);
      var1.append(", url=");
      var1.append(this.url);
      var1.append(')');
      return var1.toString();
   }
}
