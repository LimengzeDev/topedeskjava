package com.tpln.clauncher.bean;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"},
   d2 = {"Lcom/tpln/clauncher/bean/SystemPortrait;", "", "()V", "id", "", "getId", "()I", "setId", "(I)V", "portraitUrl", "", "getPortraitUrl", "()Ljava/lang/String;", "setPortraitUrl", "(Ljava/lang/String;)V", "revealPortraitUrl", "getRevealPortraitUrl", "setRevealPortraitUrl", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SystemPortrait {
   private int id;
   private String portraitUrl;
   private String revealPortraitUrl;

   public final int getId() {
      return this.id;
   }

   public final String getPortraitUrl() {
      return this.portraitUrl;
   }

   public final String getRevealPortraitUrl() {
      return this.revealPortraitUrl;
   }

   public final void setId(int var1) {
      this.id = var1;
   }

   public final void setPortraitUrl(String var1) {
      this.portraitUrl = var1;
   }

   public final void setRevealPortraitUrl(String var1) {
      this.revealPortraitUrl = var1;
   }
}
