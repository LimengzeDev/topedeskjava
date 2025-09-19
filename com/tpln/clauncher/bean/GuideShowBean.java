package com.tpln.clauncher.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003JE\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020\nHÖ\u0001R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006,"},
   d2 = {"Lcom/tpln/clauncher/bean/GuideShowBean;", "", "type", "Lcom/tpln/clauncher/bean/ShowType;", "guideValue", "", "removed", "", "everShow", "content", "", "repeatCount", "(Lcom/tpln/clauncher/bean/ShowType;IZZLjava/lang/String;I)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getEverShow", "()Z", "setEverShow", "(Z)V", "getGuideValue", "()I", "setGuideValue", "(I)V", "getRemoved", "setRemoved", "getRepeatCount", "setRepeatCount", "getType", "()Lcom/tpln/clauncher/bean/ShowType;", "setType", "(Lcom/tpln/clauncher/bean/ShowType;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class GuideShowBean {
   private String content;
   private boolean everShow;
   private int guideValue;
   private boolean removed;
   private int repeatCount;
   private ShowType type;

   public GuideShowBean() {
      this((ShowType)null, 0, false, false, (String)null, 0, 63, (DefaultConstructorMarker)null);
   }

   public GuideShowBean(ShowType var1, int var2, boolean var3, boolean var4, String var5, int var6) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var5, "content");
      super();
      this.type = var1;
      this.guideValue = var2;
      this.removed = var3;
      this.everShow = var4;
      this.content = var5;
      this.repeatCount = var6;
   }

   // $FF: synthetic method
   public GuideShowBean(ShowType var1, int var2, boolean var3, boolean var4, String var5, int var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 1) != 0) {
         var1 = ShowType.SHOW_TYPE_GUIDE;
      }

      boolean var9 = false;
      if ((var7 & 2) != 0) {
         var2 = 0;
      }

      if ((var7 & 4) != 0) {
         var3 = false;
      }

      if ((var7 & 8) != 0) {
         var4 = var9;
      }

      if ((var7 & 16) != 0) {
         var5 = "";
      }

      if ((var7 & 32) != 0) {
         var6 = -1;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static GuideShowBean copy$default(GuideShowBean var0, ShowType var1, int var2, boolean var3, boolean var4, String var5, int var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.type;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.guideValue;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.removed;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.everShow;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.content;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.repeatCount;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   public final ShowType component1() {
      return this.type;
   }

   public final int component2() {
      return this.guideValue;
   }

   public final boolean component3() {
      return this.removed;
   }

   public final boolean component4() {
      return this.everShow;
   }

   public final String component5() {
      return this.content;
   }

   public final int component6() {
      return this.repeatCount;
   }

   public final GuideShowBean copy(ShowType var1, int var2, boolean var3, boolean var4, String var5, int var6) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var5, "content");
      return new GuideShowBean(var1, var2, var3, var4, var5, var6);
   }

   public boolean equals(Object var1) {
      int var2 = this.guideValue;
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type com.tpln.clauncher.bean.GuideShowBean");
      boolean var3;
      if (var2 == ((GuideShowBean)var1).guideValue) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final String getContent() {
      return this.content;
   }

   public final boolean getEverShow() {
      return this.everShow;
   }

   public final int getGuideValue() {
      return this.guideValue;
   }

   public final boolean getRemoved() {
      return this.removed;
   }

   public final int getRepeatCount() {
      return this.repeatCount;
   }

   public final ShowType getType() {
      return this.type;
   }

   public int hashCode() {
      int var5 = this.type.hashCode();
      int var4 = this.guideValue;
      byte var3 = this.removed;
      byte var2 = 1;
      byte var1 = var3;
      if (var3 != 0) {
         var1 = 1;
      }

      var3 = this.everShow;
      if (var3 == 0) {
         var2 = var3;
      }

      return ((((var5 * 31 + var4) * 31 + var1) * 31 + var2) * 31 + this.content.hashCode()) * 31 + this.repeatCount;
   }

   public final void setContent(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.content = var1;
   }

   public final void setEverShow(boolean var1) {
      this.everShow = var1;
   }

   public final void setGuideValue(int var1) {
      this.guideValue = var1;
   }

   public final void setRemoved(boolean var1) {
      this.removed = var1;
   }

   public final void setRepeatCount(int var1) {
      this.repeatCount = var1;
   }

   public final void setType(ShowType var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.type = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("GuideShowBean(type=");
      var1.append(this.type);
      var1.append(", guideValue=");
      var1.append(this.guideValue);
      var1.append(", removed=");
      var1.append(this.removed);
      var1.append(", everShow=");
      var1.append(this.everShow);
      var1.append(", content=");
      var1.append(this.content);
      var1.append(", repeatCount=");
      var1.append(this.repeatCount);
      var1.append(')');
      return var1.toString();
   }
}
