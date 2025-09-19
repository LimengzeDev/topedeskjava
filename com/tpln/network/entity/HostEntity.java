package com.tpln.network.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/tpln/network/entity/HostEntity;", "", "host", "", "suffix", "(Ljava/lang/String;Ljava/lang/String;)V", "getHost", "()Ljava/lang/String;", "getSuffix", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HostEntity {
   private final String host;
   private final String suffix;

   public HostEntity(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "host");
      Intrinsics.checkNotNullParameter(var2, "suffix");
      super();
      this.host = var1;
      this.suffix = var2;
   }

   // $FF: synthetic method
   public static HostEntity copy$default(HostEntity var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.host;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.suffix;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.host;
   }

   public final String component2() {
      return this.suffix;
   }

   public final HostEntity copy(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "host");
      Intrinsics.checkNotNullParameter(var2, "suffix");
      return new HostEntity(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof HostEntity)) {
         return false;
      } else {
         HostEntity var2 = (HostEntity)var1;
         if (!Intrinsics.areEqual(this.host, var2.host)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.suffix, var2.suffix);
         }
      }
   }

   public final String getHost() {
      return this.host;
   }

   public final String getSuffix() {
      return this.suffix;
   }

   public int hashCode() {
      return this.host.hashCode() * 31 + this.suffix.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HostEntity(host=");
      var1.append(this.host);
      var1.append(", suffix=");
      var1.append(this.suffix);
      var1.append(')');
      return var1.toString();
   }
}
