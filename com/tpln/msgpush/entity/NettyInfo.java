package com.tpln.msgpush.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001d"},
   d2 = {"Lcom/tpln/msgpush/entity/NettyInfo;", "", "cluster", "", "messageSource", "", "messageDest", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCluster", "()Ljava/lang/String;", "setCluster", "(Ljava/lang/String;)V", "getMessageDest", "()Ljava/lang/Integer;", "setMessageDest", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMessageSource", "setMessageSource", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tpln/msgpush/entity/NettyInfo;", "equals", "", "other", "hashCode", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NettyInfo {
   private String cluster;
   private Integer messageDest;
   private Integer messageSource;

   public NettyInfo(String var1, Integer var2, Integer var3) {
      this.cluster = var1;
      this.messageSource = var2;
      this.messageDest = var3;
   }

   // $FF: synthetic method
   public static NettyInfo copy$default(NettyInfo var0, String var1, Integer var2, Integer var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.cluster;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.messageSource;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.messageDest;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.cluster;
   }

   public final Integer component2() {
      return this.messageSource;
   }

   public final Integer component3() {
      return this.messageDest;
   }

   public final NettyInfo copy(String var1, Integer var2, Integer var3) {
      return new NettyInfo(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NettyInfo)) {
         return false;
      } else {
         NettyInfo var2 = (NettyInfo)var1;
         if (!Intrinsics.areEqual(this.cluster, var2.cluster)) {
            return false;
         } else if (!Intrinsics.areEqual(this.messageSource, var2.messageSource)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.messageDest, var2.messageDest);
         }
      }
   }

   public final String getCluster() {
      return this.cluster;
   }

   public final Integer getMessageDest() {
      return this.messageDest;
   }

   public final Integer getMessageSource() {
      return this.messageSource;
   }

   public int hashCode() {
      String var4 = this.cluster;
      int var3 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      Integer var5 = this.messageSource;
      int var2;
      if (var5 == null) {
         var2 = 0;
      } else {
         var2 = var5.hashCode();
      }

      var5 = this.messageDest;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public final void setCluster(String var1) {
      this.cluster = var1;
   }

   public final void setMessageDest(Integer var1) {
      this.messageDest = var1;
   }

   public final void setMessageSource(Integer var1) {
      this.messageSource = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NettyInfo(cluster=");
      var1.append(this.cluster);
      var1.append(", messageSource=");
      var1.append(this.messageSource);
      var1.append(", messageDest=");
      var1.append(this.messageDest);
      var1.append(')');
      return var1.toString();
   }
}
