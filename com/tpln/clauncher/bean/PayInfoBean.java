package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"},
   d2 = {"Lcom/tpln/clauncher/bean/PayInfoBean;", "", "renewFormH5Url", "Lcom/tpln/clauncher/bean/RenewFormH5Url;", "rechargeFormH5Url", "(Lcom/tpln/clauncher/bean/RenewFormH5Url;Lcom/tpln/clauncher/bean/RenewFormH5Url;)V", "getRechargeFormH5Url", "()Lcom/tpln/clauncher/bean/RenewFormH5Url;", "getRenewFormH5Url", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PayInfoBean {
   private final RenewFormH5Url rechargeFormH5Url;
   private final RenewFormH5Url renewFormH5Url;

   public PayInfoBean(RenewFormH5Url var1, RenewFormH5Url var2) {
      Intrinsics.checkNotNullParameter(var1, "renewFormH5Url");
      Intrinsics.checkNotNullParameter(var2, "rechargeFormH5Url");
      super();
      this.renewFormH5Url = var1;
      this.rechargeFormH5Url = var2;
   }

   // $FF: synthetic method
   public static PayInfoBean copy$default(PayInfoBean var0, RenewFormH5Url var1, RenewFormH5Url var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.renewFormH5Url;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.rechargeFormH5Url;
      }

      return var0.copy(var1, var2);
   }

   public final RenewFormH5Url component1() {
      return this.renewFormH5Url;
   }

   public final RenewFormH5Url component2() {
      return this.rechargeFormH5Url;
   }

   public final PayInfoBean copy(RenewFormH5Url var1, RenewFormH5Url var2) {
      Intrinsics.checkNotNullParameter(var1, "renewFormH5Url");
      Intrinsics.checkNotNullParameter(var2, "rechargeFormH5Url");
      return new PayInfoBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PayInfoBean)) {
         return false;
      } else {
         PayInfoBean var2 = (PayInfoBean)var1;
         if (!Intrinsics.areEqual(this.renewFormH5Url, var2.renewFormH5Url)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.rechargeFormH5Url, var2.rechargeFormH5Url);
         }
      }
   }

   public final RenewFormH5Url getRechargeFormH5Url() {
      return this.rechargeFormH5Url;
   }

   public final RenewFormH5Url getRenewFormH5Url() {
      return this.renewFormH5Url;
   }

   public int hashCode() {
      return this.renewFormH5Url.hashCode() * 31 + this.rechargeFormH5Url.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PayInfoBean(renewFormH5Url=");
      var1.append(this.renewFormH5Url);
      var1.append(", rechargeFormH5Url=");
      var1.append(this.rechargeFormH5Url);
      var1.append(')');
      return var1.toString();
   }
}
