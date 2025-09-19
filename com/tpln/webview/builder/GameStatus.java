package com.tpln.webview.builder;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"},
   d2 = {"Lcom/tpln/webview/builder/GameStatus;", "", "index", "", "aliasName", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getAliasName", "()Ljava/lang/String;", "getIndex", "()I", "ON_START_WND", "ON_STOP_WND", "ON_GAME_START", "ON_GAME_STOP", "ON_RESUME", "ON_PAUSE", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum GameStatus {
   private static final GameStatus[] $VALUES = $values();
   ON_GAME_START(3, "onGameStart"),
   ON_GAME_STOP(4, "onGameStop"),
   ON_PAUSE(6, "onPause"),
   ON_RESUME(5, "onResume"),
   ON_START_WND(1, "onStartWnd"),
   ON_STOP_WND(2, "onStopWnd");

   private final String aliasName;
   private final int index;

   // $FF: synthetic method
   private static final GameStatus[] $values() {
      return new GameStatus[]{ON_START_WND, ON_STOP_WND, ON_GAME_START, ON_GAME_STOP, ON_RESUME, ON_PAUSE};
   }

   private GameStatus(int var3, String var4) {
      this.index = var3;
      this.aliasName = var4;
   }

   public final String getAliasName() {
      return this.aliasName;
   }

   public final int getIndex() {
      return this.index;
   }
}
