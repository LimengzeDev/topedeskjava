package com.tpln.network.retrofit;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"},
   d2 = {"Lcom/tpln/network/retrofit/NetworkDNS;", "Ljava/io/Serializable;", "localIp", "", "ldns", "ipOperator", "ipProvince", "dnsOperator", "dnsProvince", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDnsOperator", "()Ljava/lang/String;", "getDnsProvince", "getIpOperator", "getIpProvince", "getLdns", "getLocalIp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetworkDNS implements Serializable {
   private final String dnsOperator;
   private final String dnsProvince;
   private final String ipOperator;
   private final String ipProvince;
   private final String ldns;
   private final String localIp;

   public NetworkDNS(String var1, String var2, String var3, String var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var1, "localIp");
      Intrinsics.checkNotNullParameter(var2, "ldns");
      Intrinsics.checkNotNullParameter(var3, "ipOperator");
      Intrinsics.checkNotNullParameter(var4, "ipProvince");
      Intrinsics.checkNotNullParameter(var5, "dnsOperator");
      Intrinsics.checkNotNullParameter(var6, "dnsProvince");
      super();
      this.localIp = var1;
      this.ldns = var2;
      this.ipOperator = var3;
      this.ipProvince = var4;
      this.dnsOperator = var5;
      this.dnsProvince = var6;
   }

   // $FF: synthetic method
   public static NetworkDNS copy$default(NetworkDNS var0, String var1, String var2, String var3, String var4, String var5, String var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.localIp;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.ldns;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.ipOperator;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.ipProvince;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.dnsOperator;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.dnsProvince;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   public final String component1() {
      return this.localIp;
   }

   public final String component2() {
      return this.ldns;
   }

   public final String component3() {
      return this.ipOperator;
   }

   public final String component4() {
      return this.ipProvince;
   }

   public final String component5() {
      return this.dnsOperator;
   }

   public final String component6() {
      return this.dnsProvince;
   }

   public final NetworkDNS copy(String var1, String var2, String var3, String var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var1, "localIp");
      Intrinsics.checkNotNullParameter(var2, "ldns");
      Intrinsics.checkNotNullParameter(var3, "ipOperator");
      Intrinsics.checkNotNullParameter(var4, "ipProvince");
      Intrinsics.checkNotNullParameter(var5, "dnsOperator");
      Intrinsics.checkNotNullParameter(var6, "dnsProvince");
      return new NetworkDNS(var1, var2, var3, var4, var5, var6);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NetworkDNS)) {
         return false;
      } else {
         NetworkDNS var2 = (NetworkDNS)var1;
         if (!Intrinsics.areEqual(this.localIp, var2.localIp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ldns, var2.ldns)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ipOperator, var2.ipOperator)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ipProvince, var2.ipProvince)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dnsOperator, var2.dnsOperator)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.dnsProvince, var2.dnsProvince);
         }
      }
   }

   public final String getDnsOperator() {
      return this.dnsOperator;
   }

   public final String getDnsProvince() {
      return this.dnsProvince;
   }

   public final String getIpOperator() {
      return this.ipOperator;
   }

   public final String getIpProvince() {
      return this.ipProvince;
   }

   public final String getLdns() {
      return this.ldns;
   }

   public final String getLocalIp() {
      return this.localIp;
   }

   public int hashCode() {
      return ((((this.localIp.hashCode() * 31 + this.ldns.hashCode()) * 31 + this.ipOperator.hashCode()) * 31 + this.ipProvince.hashCode()) * 31 + this.dnsOperator.hashCode()) * 31 + this.dnsProvince.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NetworkDNS(localIp=");
      var1.append(this.localIp);
      var1.append(", ldns=");
      var1.append(this.ldns);
      var1.append(", ipOperator=");
      var1.append(this.ipOperator);
      var1.append(", ipProvince=");
      var1.append(this.ipProvince);
      var1.append(", dnsOperator=");
      var1.append(this.dnsOperator);
      var1.append(", dnsProvince=");
      var1.append(this.dnsProvince);
      var1.append(')');
      return var1.toString();
   }
}
