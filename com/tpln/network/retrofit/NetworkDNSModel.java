package com.tpln.network.retrofit;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"},
   d2 = {"Lcom/tpln/network/retrofit/NetworkDNSModel;", "Ljava/io/Serializable;", "retCode", "", "description", "", "content", "Lcom/tpln/network/retrofit/NetworkDNS;", "(ILjava/lang/String;Lcom/tpln/network/retrofit/NetworkDNS;)V", "getContent", "()Lcom/tpln/network/retrofit/NetworkDNS;", "getDescription", "()Ljava/lang/String;", "getRetCode", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetworkDNSModel implements Serializable {
   private final NetworkDNS content;
   private final String description;
   private final int retCode;

   public NetworkDNSModel(int var1, String var2, NetworkDNS var3) {
      Intrinsics.checkNotNullParameter(var2, "description");
      Intrinsics.checkNotNullParameter(var3, "content");
      super();
      this.retCode = var1;
      this.description = var2;
      this.content = var3;
   }

   // $FF: synthetic method
   public static NetworkDNSModel copy$default(NetworkDNSModel var0, int var1, String var2, NetworkDNS var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.retCode;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.description;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.content;
      }

      return var0.copy(var1, var2, var3);
   }

   public final int component1() {
      return this.retCode;
   }

   public final String component2() {
      return this.description;
   }

   public final NetworkDNS component3() {
      return this.content;
   }

   public final NetworkDNSModel copy(int var1, String var2, NetworkDNS var3) {
      Intrinsics.checkNotNullParameter(var2, "description");
      Intrinsics.checkNotNullParameter(var3, "content");
      return new NetworkDNSModel(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NetworkDNSModel)) {
         return false;
      } else {
         NetworkDNSModel var2 = (NetworkDNSModel)var1;
         if (this.retCode != var2.retCode) {
            return false;
         } else if (!Intrinsics.areEqual(this.description, var2.description)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.content, var2.content);
         }
      }
   }

   public final NetworkDNS getContent() {
      return this.content;
   }

   public final String getDescription() {
      return this.description;
   }

   public final int getRetCode() {
      return this.retCode;
   }

   public int hashCode() {
      return (this.retCode * 31 + this.description.hashCode()) * 31 + this.content.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NetworkDNSModel(retCode=");
      var1.append(this.retCode);
      var1.append(", description=");
      var1.append(this.description);
      var1.append(", content=");
      var1.append(this.content);
      var1.append(')');
      return var1.toString();
   }
}
