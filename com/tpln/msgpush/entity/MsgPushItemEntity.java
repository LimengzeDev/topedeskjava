package com.tpln.msgpush.entity;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0013J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0085\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\bHÖ\u0001J\t\u0010F\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001bR \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006G"},
   d2 = {"Lcom/tpln/msgpush/entity/MsgPushItemEntity;", "", "id", "", "sourceAppId", "", "destAppId", "msgType", "", "msgInnerStatus", "openPackage", "userInfo", "Lcom/tpln/msgpush/entity/UserInfo;", "gameInfo", "Lcom/tpln/msgpush/entity/GameInfo;", "nettyInfo", "Lcom/tpln/msgpush/entity/NettyInfo;", "createTime", "msgContent", "(JLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Lcom/tpln/msgpush/entity/UserInfo;Lcom/tpln/msgpush/entity/GameInfo;Lcom/tpln/msgpush/entity/NettyInfo;JLjava/lang/String;)V", "getCreateTime", "()J", "setCreateTime", "(J)V", "getDestAppId", "()Ljava/lang/String;", "setDestAppId", "(Ljava/lang/String;)V", "getGameInfo", "()Lcom/tpln/msgpush/entity/GameInfo;", "setGameInfo", "(Lcom/tpln/msgpush/entity/GameInfo;)V", "getId", "setId", "getMsgContent", "setMsgContent", "getMsgInnerStatus", "()I", "setMsgInnerStatus", "(I)V", "getMsgType", "setMsgType", "getNettyInfo", "()Lcom/tpln/msgpush/entity/NettyInfo;", "setNettyInfo", "(Lcom/tpln/msgpush/entity/NettyInfo;)V", "getOpenPackage", "setOpenPackage", "getSourceAppId", "setSourceAppId", "getUserInfo", "()Lcom/tpln/msgpush/entity/UserInfo;", "setUserInfo", "(Lcom/tpln/msgpush/entity/UserInfo;)V", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgPushItemEntity {
   private long createTime;
   private String destAppId;
   private GameInfo gameInfo;
   private long id;
   private String msgContent;
   private int msgInnerStatus;
   private int msgType;
   private NettyInfo nettyInfo;
   private String openPackage;
   private String sourceAppId;
   private UserInfo userInfo;

   public MsgPushItemEntity(long var1, String var3, String var4, int var5, int var6, String var7, UserInfo var8, GameInfo var9, NettyInfo var10, long var11, String var13) {
      this.id = var1;
      this.sourceAppId = var3;
      this.destAppId = var4;
      this.msgType = var5;
      this.msgInnerStatus = var6;
      this.openPackage = var7;
      this.userInfo = var8;
      this.gameInfo = var9;
      this.nettyInfo = var10;
      this.createTime = var11;
      this.msgContent = var13;
   }

   // $FF: synthetic method
   public MsgPushItemEntity(long var1, String var3, String var4, int var5, int var6, String var7, UserInfo var8, GameInfo var9, NettyInfo var10, long var11, String var13, int var14, DefaultConstructorMarker var15) {
      if ((var14 & 1) != 0) {
         var1 = 0L;
      }

      this(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13);
   }

   // $FF: synthetic method
   public static MsgPushItemEntity copy$default(MsgPushItemEntity var0, long var1, String var3, String var4, int var5, int var6, String var7, UserInfo var8, GameInfo var9, NettyInfo var10, long var11, String var13, int var14, Object var15) {
      if ((var14 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var14 & 2) != 0) {
         var3 = var0.sourceAppId;
      }

      if ((var14 & 4) != 0) {
         var4 = var0.destAppId;
      }

      if ((var14 & 8) != 0) {
         var5 = var0.msgType;
      }

      if ((var14 & 16) != 0) {
         var6 = var0.msgInnerStatus;
      }

      if ((var14 & 32) != 0) {
         var7 = var0.openPackage;
      }

      if ((var14 & 64) != 0) {
         var8 = var0.userInfo;
      }

      if ((var14 & 128) != 0) {
         var9 = var0.gameInfo;
      }

      if ((var14 & 256) != 0) {
         var10 = var0.nettyInfo;
      }

      if ((var14 & 512) != 0) {
         var11 = var0.createTime;
      }

      if ((var14 & 1024) != 0) {
         var13 = var0.msgContent;
      }

      return var0.copy(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13);
   }

   public final long component1() {
      return this.id;
   }

   public final long component10() {
      return this.createTime;
   }

   public final String component11() {
      return this.msgContent;
   }

   public final String component2() {
      return this.sourceAppId;
   }

   public final String component3() {
      return this.destAppId;
   }

   public final int component4() {
      return this.msgType;
   }

   public final int component5() {
      return this.msgInnerStatus;
   }

   public final String component6() {
      return this.openPackage;
   }

   public final UserInfo component7() {
      return this.userInfo;
   }

   public final GameInfo component8() {
      return this.gameInfo;
   }

   public final NettyInfo component9() {
      return this.nettyInfo;
   }

   public final MsgPushItemEntity copy(long var1, String var3, String var4, int var5, int var6, String var7, UserInfo var8, GameInfo var9, NettyInfo var10, long var11, String var13) {
      return new MsgPushItemEntity(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MsgPushItemEntity)) {
         return false;
      } else {
         MsgPushItemEntity var2 = (MsgPushItemEntity)var1;
         if (this.id != var2.id) {
            return false;
         } else if (!Intrinsics.areEqual(this.sourceAppId, var2.sourceAppId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.destAppId, var2.destAppId)) {
            return false;
         } else if (this.msgType != var2.msgType) {
            return false;
         } else if (this.msgInnerStatus != var2.msgInnerStatus) {
            return false;
         } else if (!Intrinsics.areEqual(this.openPackage, var2.openPackage)) {
            return false;
         } else if (!Intrinsics.areEqual(this.userInfo, var2.userInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameInfo, var2.gameInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.nettyInfo, var2.nettyInfo)) {
            return false;
         } else if (this.createTime != var2.createTime) {
            return false;
         } else {
            return Intrinsics.areEqual(this.msgContent, var2.msgContent);
         }
      }
   }

   public final long getCreateTime() {
      return this.createTime;
   }

   public final String getDestAppId() {
      return this.destAppId;
   }

   public final GameInfo getGameInfo() {
      return this.gameInfo;
   }

   public final long getId() {
      return this.id;
   }

   public final String getMsgContent() {
      return this.msgContent;
   }

   public final int getMsgInnerStatus() {
      return this.msgInnerStatus;
   }

   public final int getMsgType() {
      return this.msgType;
   }

   public final NettyInfo getNettyInfo() {
      return this.nettyInfo;
   }

   public final String getOpenPackage() {
      return this.openPackage;
   }

   public final String getSourceAppId() {
      return this.sourceAppId;
   }

   public final UserInfo getUserInfo() {
      return this.userInfo;
   }

   public int hashCode() {
      int var8 = ExternalSyntheticBackport0.m(this.id);
      String var12 = this.sourceAppId;
      int var7 = 0;
      int var1;
      if (var12 == null) {
         var1 = 0;
      } else {
         var1 = var12.hashCode();
      }

      var12 = this.destAppId;
      int var2;
      if (var12 == null) {
         var2 = 0;
      } else {
         var2 = var12.hashCode();
      }

      int var10 = this.msgType;
      int var9 = this.msgInnerStatus;
      var12 = this.openPackage;
      int var3;
      if (var12 == null) {
         var3 = 0;
      } else {
         var3 = var12.hashCode();
      }

      UserInfo var13 = this.userInfo;
      int var4;
      if (var13 == null) {
         var4 = 0;
      } else {
         var4 = var13.hashCode();
      }

      GameInfo var14 = this.gameInfo;
      int var5;
      if (var14 == null) {
         var5 = 0;
      } else {
         var5 = var14.hashCode();
      }

      NettyInfo var15 = this.nettyInfo;
      int var6;
      if (var15 == null) {
         var6 = 0;
      } else {
         var6 = var15.hashCode();
      }

      int var11 = ExternalSyntheticBackport0.m(this.createTime);
      var12 = this.msgContent;
      if (var12 != null) {
         var7 = var12.hashCode();
      }

      return (((((((((var8 * 31 + var1) * 31 + var2) * 31 + var10) * 31 + var9) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var11) * 31 + var7;
   }

   public final void setCreateTime(long var1) {
      this.createTime = var1;
   }

   public final void setDestAppId(String var1) {
      this.destAppId = var1;
   }

   public final void setGameInfo(GameInfo var1) {
      this.gameInfo = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setMsgContent(String var1) {
      this.msgContent = var1;
   }

   public final void setMsgInnerStatus(int var1) {
      this.msgInnerStatus = var1;
   }

   public final void setMsgType(int var1) {
      this.msgType = var1;
   }

   public final void setNettyInfo(NettyInfo var1) {
      this.nettyInfo = var1;
   }

   public final void setOpenPackage(String var1) {
      this.openPackage = var1;
   }

   public final void setSourceAppId(String var1) {
      this.sourceAppId = var1;
   }

   public final void setUserInfo(UserInfo var1) {
      this.userInfo = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MsgPushItemEntity(id=");
      var1.append(this.id);
      var1.append(", sourceAppId=");
      var1.append(this.sourceAppId);
      var1.append(", destAppId=");
      var1.append(this.destAppId);
      var1.append(", msgType=");
      var1.append(this.msgType);
      var1.append(", msgInnerStatus=");
      var1.append(this.msgInnerStatus);
      var1.append(", openPackage=");
      var1.append(this.openPackage);
      var1.append(", userInfo=");
      var1.append(this.userInfo);
      var1.append(", gameInfo=");
      var1.append(this.gameInfo);
      var1.append(", nettyInfo=");
      var1.append(this.nettyInfo);
      var1.append(", createTime=");
      var1.append(this.createTime);
      var1.append(", msgContent=");
      var1.append(this.msgContent);
      var1.append(')');
      return var1.toString();
   }
}
