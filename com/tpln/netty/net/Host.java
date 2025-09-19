package com.tpln.netty.net;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013¨\u0006="},
   d2 = {"Lcom/tpln/netty/net/Host;", "Ljava/io/Serializable;", "domain", "", "id", "clusterId", "extranetIp", "port", "serverStatus", "lastBootTime", "lastHeartBeatTime", "serverConnectCount", "clientConnectCount", "bootTimes", "connectionCount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBootTimes", "()Ljava/lang/String;", "setBootTimes", "(Ljava/lang/String;)V", "getClientConnectCount", "setClientConnectCount", "getClusterId", "setClusterId", "getConnectionCount", "setConnectionCount", "getDomain", "getExtranetIp", "setExtranetIp", "getId", "setId", "getLastBootTime", "setLastBootTime", "getLastHeartBeatTime", "setLastHeartBeatTime", "getPort", "setPort", "getServerConnectCount", "setServerConnectCount", "getServerStatus", "setServerStatus", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Host implements Serializable {
   private String bootTimes;
   private String clientConnectCount;
   private String clusterId;
   private String connectionCount;
   private final String domain;
   private String extranetIp;
   private String id;
   private String lastBootTime;
   private String lastHeartBeatTime;
   private String port;
   private String serverConnectCount;
   private String serverStatus;

   public Host(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12) {
      this.domain = var1;
      this.id = var2;
      this.clusterId = var3;
      this.extranetIp = var4;
      this.port = var5;
      this.serverStatus = var6;
      this.lastBootTime = var7;
      this.lastHeartBeatTime = var8;
      this.serverConnectCount = var9;
      this.clientConnectCount = var10;
      this.bootTimes = var11;
      this.connectionCount = var12;
   }

   // $FF: synthetic method
   public static Host copy$default(Host var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12, int var13, Object var14) {
      if ((var13 & 1) != 0) {
         var1 = var0.domain;
      }

      if ((var13 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var13 & 4) != 0) {
         var3 = var0.clusterId;
      }

      if ((var13 & 8) != 0) {
         var4 = var0.extranetIp;
      }

      if ((var13 & 16) != 0) {
         var5 = var0.port;
      }

      if ((var13 & 32) != 0) {
         var6 = var0.serverStatus;
      }

      if ((var13 & 64) != 0) {
         var7 = var0.lastBootTime;
      }

      if ((var13 & 128) != 0) {
         var8 = var0.lastHeartBeatTime;
      }

      if ((var13 & 256) != 0) {
         var9 = var0.serverConnectCount;
      }

      if ((var13 & 512) != 0) {
         var10 = var0.clientConnectCount;
      }

      if ((var13 & 1024) != 0) {
         var11 = var0.bootTimes;
      }

      if ((var13 & 2048) != 0) {
         var12 = var0.connectionCount;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public final String component1() {
      return this.domain;
   }

   public final String component10() {
      return this.clientConnectCount;
   }

   public final String component11() {
      return this.bootTimes;
   }

   public final String component12() {
      return this.connectionCount;
   }

   public final String component2() {
      return this.id;
   }

   public final String component3() {
      return this.clusterId;
   }

   public final String component4() {
      return this.extranetIp;
   }

   public final String component5() {
      return this.port;
   }

   public final String component6() {
      return this.serverStatus;
   }

   public final String component7() {
      return this.lastBootTime;
   }

   public final String component8() {
      return this.lastHeartBeatTime;
   }

   public final String component9() {
      return this.serverConnectCount;
   }

   public final Host copy(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, String var12) {
      return new Host(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Host)) {
         return false;
      } else {
         Host var2 = (Host)var1;
         if (!Intrinsics.areEqual(this.domain, var2.domain)) {
            return false;
         } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.clusterId, var2.clusterId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.extranetIp, var2.extranetIp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.port, var2.port)) {
            return false;
         } else if (!Intrinsics.areEqual(this.serverStatus, var2.serverStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.lastBootTime, var2.lastBootTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.lastHeartBeatTime, var2.lastHeartBeatTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.serverConnectCount, var2.serverConnectCount)) {
            return false;
         } else if (!Intrinsics.areEqual(this.clientConnectCount, var2.clientConnectCount)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bootTimes, var2.bootTimes)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.connectionCount, var2.connectionCount);
         }
      }
   }

   public final String getBootTimes() {
      return this.bootTimes;
   }

   public final String getClientConnectCount() {
      return this.clientConnectCount;
   }

   public final String getClusterId() {
      return this.clusterId;
   }

   public final String getConnectionCount() {
      return this.connectionCount;
   }

   public final String getDomain() {
      return this.domain;
   }

   public final String getExtranetIp() {
      return this.extranetIp;
   }

   public final String getId() {
      return this.id;
   }

   public final String getLastBootTime() {
      return this.lastBootTime;
   }

   public final String getLastHeartBeatTime() {
      return this.lastHeartBeatTime;
   }

   public final String getPort() {
      return this.port;
   }

   public final String getServerConnectCount() {
      return this.serverConnectCount;
   }

   public final String getServerStatus() {
      return this.serverStatus;
   }

   public int hashCode() {
      String var13 = this.domain;
      int var12 = 0;
      int var1;
      if (var13 == null) {
         var1 = 0;
      } else {
         var1 = var13.hashCode();
      }

      var13 = this.id;
      int var2;
      if (var13 == null) {
         var2 = 0;
      } else {
         var2 = var13.hashCode();
      }

      var13 = this.clusterId;
      int var3;
      if (var13 == null) {
         var3 = 0;
      } else {
         var3 = var13.hashCode();
      }

      var13 = this.extranetIp;
      int var4;
      if (var13 == null) {
         var4 = 0;
      } else {
         var4 = var13.hashCode();
      }

      var13 = this.port;
      int var5;
      if (var13 == null) {
         var5 = 0;
      } else {
         var5 = var13.hashCode();
      }

      var13 = this.serverStatus;
      int var6;
      if (var13 == null) {
         var6 = 0;
      } else {
         var6 = var13.hashCode();
      }

      var13 = this.lastBootTime;
      int var7;
      if (var13 == null) {
         var7 = 0;
      } else {
         var7 = var13.hashCode();
      }

      var13 = this.lastHeartBeatTime;
      int var8;
      if (var13 == null) {
         var8 = 0;
      } else {
         var8 = var13.hashCode();
      }

      var13 = this.serverConnectCount;
      int var9;
      if (var13 == null) {
         var9 = 0;
      } else {
         var9 = var13.hashCode();
      }

      var13 = this.clientConnectCount;
      int var10;
      if (var13 == null) {
         var10 = 0;
      } else {
         var10 = var13.hashCode();
      }

      var13 = this.bootTimes;
      int var11;
      if (var13 == null) {
         var11 = 0;
      } else {
         var11 = var13.hashCode();
      }

      var13 = this.connectionCount;
      if (var13 != null) {
         var12 = var13.hashCode();
      }

      return ((((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12;
   }

   public final void setBootTimes(String var1) {
      this.bootTimes = var1;
   }

   public final void setClientConnectCount(String var1) {
      this.clientConnectCount = var1;
   }

   public final void setClusterId(String var1) {
      this.clusterId = var1;
   }

   public final void setConnectionCount(String var1) {
      this.connectionCount = var1;
   }

   public final void setExtranetIp(String var1) {
      this.extranetIp = var1;
   }

   public final void setId(String var1) {
      this.id = var1;
   }

   public final void setLastBootTime(String var1) {
      this.lastBootTime = var1;
   }

   public final void setLastHeartBeatTime(String var1) {
      this.lastHeartBeatTime = var1;
   }

   public final void setPort(String var1) {
      this.port = var1;
   }

   public final void setServerConnectCount(String var1) {
      this.serverConnectCount = var1;
   }

   public final void setServerStatus(String var1) {
      this.serverStatus = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Host(domain=");
      var1.append(this.domain);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(", clusterId=");
      var1.append(this.clusterId);
      var1.append(", extranetIp=");
      var1.append(this.extranetIp);
      var1.append(", port=");
      var1.append(this.port);
      var1.append(", serverStatus=");
      var1.append(this.serverStatus);
      var1.append(", lastBootTime=");
      var1.append(this.lastBootTime);
      var1.append(", lastHeartBeatTime=");
      var1.append(this.lastHeartBeatTime);
      var1.append(", serverConnectCount=");
      var1.append(this.serverConnectCount);
      var1.append(", clientConnectCount=");
      var1.append(this.clientConnectCount);
      var1.append(", bootTimes=");
      var1.append(this.bootTimes);
      var1.append(", connectionCount=");
      var1.append(this.connectionCount);
      var1.append(')');
      return var1.toString();
   }
}
