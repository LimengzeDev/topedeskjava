package com.tpln.core.bean;

import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0010\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004R\u0018\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"},
   d2 = {"Lcom/tpln/core/bean/VersionAndZipBean;", "", "()V", "games", "", "Lcom/tpln/core/bean/VersionAndZipBean$GamesBean;", "getGames", "setGames", "", "GamesBean", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class VersionAndZipBean {
   private List<GamesBean> games;

   public final List<GamesBean> getGames() {
      return this.games;
   }

   public final void setGames(List<GamesBean> var1) {
      this.games = var1;
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"},
      d2 = {"Lcom/tpln/core/bean/VersionAndZipBean$GamesBean;", "", "()V", "gameurl", "", "getGameurl", "()Ljava/lang/String;", "setGameurl", "(Ljava/lang/String;)V", "version", "", "getVersion", "()I", "setVersion", "(I)V", "zipurl", "getZipurl", "setZipurl", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class GamesBean {
      private String gameurl;
      private int version;
      private String zipurl;

      public final String getGameurl() {
         return this.gameurl;
      }

      public final int getVersion() {
         return this.version;
      }

      public final String getZipurl() {
         return this.zipurl;
      }

      public final void setGameurl(String var1) {
         this.gameurl = var1;
      }

      public final void setVersion(int var1) {
         this.version = var1;
      }

      public final void setZipurl(String var1) {
         this.zipurl = var1;
      }
   }
}
