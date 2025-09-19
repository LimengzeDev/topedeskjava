package com.tpln.netty.net;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001e"},
   d2 = {"Lcom/tpln/netty/net/RespGetNettyHost;", "Ljava/io/Serializable;", "message", "", "timestamp", "data", "", "Lcom/tpln/netty/net/Host;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTimestamp", "setTimestamp", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RespGetNettyHost implements Serializable {
   private List<Host> data;
   private String message;
   private String timestamp;

   public RespGetNettyHost(String var1, String var2, List<Host> var3) {
      this.message = var1;
      this.timestamp = var2;
      this.data = var3;
   }

   // $FF: synthetic method
   public static RespGetNettyHost copy$default(RespGetNettyHost var0, String var1, String var2, List var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.message;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.timestamp;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.data;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.message;
   }

   public final String component2() {
      return this.timestamp;
   }

   public final List<Host> component3() {
      return this.data;
   }

   public final RespGetNettyHost copy(String var1, String var2, List<Host> var3) {
      return new RespGetNettyHost(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RespGetNettyHost)) {
         return false;
      } else {
         RespGetNettyHost var2 = (RespGetNettyHost)var1;
         if (!Intrinsics.areEqual(this.message, var2.message)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timestamp, var2.timestamp)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.data, var2.data);
         }
      }
   }

   public final List<Host> getData() {
      return this.data;
   }

   public final String getMessage() {
      return this.message;
   }

   public final String getTimestamp() {
      return this.timestamp;
   }

   public int hashCode() {
      String var4 = this.message;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      var4 = this.timestamp;
      int var2;
      if (var4 == null) {
         var2 = 0;
      } else {
         var2 = var4.hashCode();
      }

      List var5 = this.data;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public final void setData(List<Host> var1) {
      this.data = var1;
   }

   public final void setMessage(String var1) {
      this.message = var1;
   }

   public final void setTimestamp(String var1) {
      this.timestamp = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RespGetNettyHost(message=");
      var1.append(this.message);
      var1.append(", timestamp=");
      var1.append(this.timestamp);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
