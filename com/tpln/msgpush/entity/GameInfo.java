package com.tpln.msgpush.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jz\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u000bHÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011¨\u00065"},
   d2 = {"Lcom/tpln/msgpush/entity/GameInfo;", "", "gameName", "", "gameLevel", "gameId", "gameType", "gameTypeName", "gameCompleteTime", "gameRoomId", "promiseTime", "", "teamType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getGameCompleteTime", "()Ljava/lang/String;", "setGameCompleteTime", "(Ljava/lang/String;)V", "getGameId", "setGameId", "getGameLevel", "setGameLevel", "getGameName", "setGameName", "getGameRoomId", "setGameRoomId", "getGameType", "setGameType", "getGameTypeName", "setGameTypeName", "getPromiseTime", "()Ljava/lang/Integer;", "setPromiseTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTeamType", "setTeamType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tpln/msgpush/entity/GameInfo;", "equals", "", "other", "hashCode", "toString", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GameInfo {
   private String gameCompleteTime;
   private String gameId;
   private String gameLevel;
   private String gameName;
   private String gameRoomId;
   private String gameType;
   private String gameTypeName;
   private Integer promiseTime;
   private String teamType;

   public GameInfo(String var1, String var2, String var3, String var4, String var5, String var6, String var7, Integer var8, String var9) {
      this.gameName = var1;
      this.gameLevel = var2;
      this.gameId = var3;
      this.gameType = var4;
      this.gameTypeName = var5;
      this.gameCompleteTime = var6;
      this.gameRoomId = var7;
      this.promiseTime = var8;
      this.teamType = var9;
   }

   // $FF: synthetic method
   public static GameInfo copy$default(GameInfo var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, Integer var8, String var9, int var10, Object var11) {
      if ((var10 & 1) != 0) {
         var1 = var0.gameName;
      }

      if ((var10 & 2) != 0) {
         var2 = var0.gameLevel;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.gameId;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.gameType;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.gameTypeName;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.gameCompleteTime;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.gameRoomId;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.promiseTime;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.teamType;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public final String component1() {
      return this.gameName;
   }

   public final String component2() {
      return this.gameLevel;
   }

   public final String component3() {
      return this.gameId;
   }

   public final String component4() {
      return this.gameType;
   }

   public final String component5() {
      return this.gameTypeName;
   }

   public final String component6() {
      return this.gameCompleteTime;
   }

   public final String component7() {
      return this.gameRoomId;
   }

   public final Integer component8() {
      return this.promiseTime;
   }

   public final String component9() {
      return this.teamType;
   }

   public final GameInfo copy(String var1, String var2, String var3, String var4, String var5, String var6, String var7, Integer var8, String var9) {
      return new GameInfo(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof GameInfo)) {
         return false;
      } else {
         GameInfo var2 = (GameInfo)var1;
         if (!Intrinsics.areEqual(this.gameName, var2.gameName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameLevel, var2.gameLevel)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameId, var2.gameId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameType, var2.gameType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameTypeName, var2.gameTypeName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameCompleteTime, var2.gameCompleteTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.gameRoomId, var2.gameRoomId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.promiseTime, var2.promiseTime)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.teamType, var2.teamType);
         }
      }
   }

   public final String getGameCompleteTime() {
      return this.gameCompleteTime;
   }

   public final String getGameId() {
      return this.gameId;
   }

   public final String getGameLevel() {
      return this.gameLevel;
   }

   public final String getGameName() {
      return this.gameName;
   }

   public final String getGameRoomId() {
      return this.gameRoomId;
   }

   public final String getGameType() {
      return this.gameType;
   }

   public final String getGameTypeName() {
      return this.gameTypeName;
   }

   public final Integer getPromiseTime() {
      return this.promiseTime;
   }

   public final String getTeamType() {
      return this.teamType;
   }

   public int hashCode() {
      String var10 = this.gameName;
      int var9 = 0;
      int var1;
      if (var10 == null) {
         var1 = 0;
      } else {
         var1 = var10.hashCode();
      }

      var10 = this.gameLevel;
      int var2;
      if (var10 == null) {
         var2 = 0;
      } else {
         var2 = var10.hashCode();
      }

      var10 = this.gameId;
      int var3;
      if (var10 == null) {
         var3 = 0;
      } else {
         var3 = var10.hashCode();
      }

      var10 = this.gameType;
      int var4;
      if (var10 == null) {
         var4 = 0;
      } else {
         var4 = var10.hashCode();
      }

      var10 = this.gameTypeName;
      int var5;
      if (var10 == null) {
         var5 = 0;
      } else {
         var5 = var10.hashCode();
      }

      var10 = this.gameCompleteTime;
      int var6;
      if (var10 == null) {
         var6 = 0;
      } else {
         var6 = var10.hashCode();
      }

      var10 = this.gameRoomId;
      int var7;
      if (var10 == null) {
         var7 = 0;
      } else {
         var7 = var10.hashCode();
      }

      Integer var11 = this.promiseTime;
      int var8;
      if (var11 == null) {
         var8 = 0;
      } else {
         var8 = var11.hashCode();
      }

      var10 = this.teamType;
      if (var10 != null) {
         var9 = var10.hashCode();
      }

      return (((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9;
   }

   public final void setGameCompleteTime(String var1) {
      this.gameCompleteTime = var1;
   }

   public final void setGameId(String var1) {
      this.gameId = var1;
   }

   public final void setGameLevel(String var1) {
      this.gameLevel = var1;
   }

   public final void setGameName(String var1) {
      this.gameName = var1;
   }

   public final void setGameRoomId(String var1) {
      this.gameRoomId = var1;
   }

   public final void setGameType(String var1) {
      this.gameType = var1;
   }

   public final void setGameTypeName(String var1) {
      this.gameTypeName = var1;
   }

   public final void setPromiseTime(Integer var1) {
      this.promiseTime = var1;
   }

   public final void setTeamType(String var1) {
      this.teamType = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("GameInfo(gameName=");
      var1.append(this.gameName);
      var1.append(", gameLevel=");
      var1.append(this.gameLevel);
      var1.append(", gameId=");
      var1.append(this.gameId);
      var1.append(", gameType=");
      var1.append(this.gameType);
      var1.append(", gameTypeName=");
      var1.append(this.gameTypeName);
      var1.append(", gameCompleteTime=");
      var1.append(this.gameCompleteTime);
      var1.append(", gameRoomId=");
      var1.append(this.gameRoomId);
      var1.append(", promiseTime=");
      var1.append(this.promiseTime);
      var1.append(", teamType=");
      var1.append(this.teamType);
      var1.append(')');
      return var1.toString();
   }
}
