package com.tpln.view.dialog;

import android.text.SpannableStringBuilder;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.view.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\bHÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003JM\u0010_\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010`\u001a\u00020\u00182\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\rHÖ\u0001J\t\u0010c\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u001e\u0010!\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010'\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011R\u001c\u0010*\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u00101\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR\u001e\u00104\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R\u001c\u00107\u001a\u0004\u0018\u000108X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR\u001a\u0010?\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010\u001cR\u001c\u0010A\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0016\"\u0004\bC\u0010-R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u000f\"\u0004\bH\u0010\u0011R\u001a\u0010I\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0016R\u001e\u0010N\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\bO\u0010#\"\u0004\bP\u0010%R\u001a\u0010Q\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u000f\"\u0004\bS\u0010\u0011R\u001e\u0010T\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\bU\u0010#\"\u0004\bV\u0010%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010X¨\u0006d"},
   d2 = {"Lcom/tpln/view/dialog/DialogEnCommonInput;", "", "type", "Lcom/tpln/view/dialog/DialogEnCommonType;", "title", "", "content", "style", "Lcom/tpln/view/dialog/DialogStyles;", "sureTips", "cancelTips", "(Lcom/tpln/view/dialog/DialogEnCommonType;Ljava/lang/String;Ljava/lang/String;Lcom/tpln/view/dialog/DialogStyles;Ljava/lang/String;Ljava/lang/String;)V", "cancelBackground", "", "getCancelBackground", "()I", "setCancelBackground", "(I)V", "cancelTextColor", "getCancelTextColor", "setCancelTextColor", "getCancelTips", "()Ljava/lang/String;", "cancelable", "", "getCancelable", "()Z", "setCancelable", "(Z)V", "canceledOnTouchOutside", "getCanceledOnTouchOutside", "setCanceledOnTouchOutside", "getContent", "contentColor", "getContentColor", "()Ljava/lang/Integer;", "setContentColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "contentGravity", "getContentGravity", "setContentGravity", "contentHtml", "getContentHtml", "setContentHtml", "(Ljava/lang/String;)V", "contentIsHtml", "getContentIsHtml", "setContentIsHtml", "contentIsSpannableStringBuilder", "getContentIsSpannableStringBuilder", "setContentIsSpannableStringBuilder", "contentSize", "getContentSize", "setContentSize", "contentSpan", "Landroid/text/SpannableStringBuilder;", "getContentSpan", "()Landroid/text/SpannableStringBuilder;", "setContentSpan", "(Landroid/text/SpannableStringBuilder;)V", "isCanAutoDismiss", "setCanAutoDismiss", "isCanPlay", "setCanPlay", "playUrl", "getPlayUrl", "setPlayUrl", "getStyle", "()Lcom/tpln/view/dialog/DialogStyles;", "sureBackground", "getSureBackground", "setSureBackground", "sureTextColor", "getSureTextColor", "setSureTextColor", "getSureTips", "getTitle", "titleColor", "getTitleColor", "setTitleColor", "titleGravity", "getTitleGravity", "setTitleGravity", "titleSize", "getTitleSize", "setTitleSize", "getType", "()Lcom/tpln/view/dialog/DialogEnCommonType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DialogEnCommonInput {
   private int cancelBackground;
   private int cancelTextColor;
   private final String cancelTips;
   private boolean cancelable;
   private boolean canceledOnTouchOutside;
   private final String content;
   private Integer contentColor;
   private int contentGravity;
   private String contentHtml;
   private boolean contentIsHtml;
   private boolean contentIsSpannableStringBuilder;
   private Integer contentSize;
   private SpannableStringBuilder contentSpan;
   private boolean isCanAutoDismiss;
   private boolean isCanPlay;
   private String playUrl;
   private final DialogStyles style;
   private int sureBackground;
   private int sureTextColor;
   private final String sureTips;
   private final String title;
   private Integer titleColor;
   private int titleGravity;
   private Integer titleSize;
   private final DialogEnCommonType type;

   public DialogEnCommonInput() {
      this((DialogEnCommonType)null, (String)null, (String)null, (DialogStyles)null, (String)null, (String)null, 63, (DefaultConstructorMarker)null);
   }

   public DialogEnCommonInput(DialogEnCommonType var1, String var2, String var3, DialogStyles var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var4, "style");
      super();
      this.type = var1;
      this.title = var2;
      this.content = var3;
      this.style = var4;
      this.sureTips = var5;
      this.cancelTips = var6;
      this.titleGravity = 17;
      this.contentGravity = 8388611;
      this.canceledOnTouchOutside = true;
      this.cancelable = true;
      this.isCanPlay = true;
      this.isCanAutoDismiss = true;
   }

   // $FF: synthetic method
   public DialogEnCommonInput(DialogEnCommonType var1, String var2, String var3, DialogStyles var4, String var5, String var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 1) != 0) {
         var1 = DialogEnCommonType.ONE;
      }

      if ((var7 & 2) != 0) {
         var2 = ResourceUtils.getString(R.string.prompt);
      }

      if ((var7 & 4) != 0) {
         var3 = ResourceUtils.getString(R.string.please_wait_moment);
      }

      if ((var7 & 8) != 0) {
         var4 = DialogStyles.BLUE;
      }

      if ((var7 & 16) != 0) {
         var5 = null;
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static DialogEnCommonInput copy$default(DialogEnCommonInput var0, DialogEnCommonType var1, String var2, String var3, DialogStyles var4, String var5, String var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.type;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.title;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.content;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.style;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.sureTips;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.cancelTips;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   public final DialogEnCommonType component1() {
      return this.type;
   }

   public final String component2() {
      return this.title;
   }

   public final String component3() {
      return this.content;
   }

   public final DialogStyles component4() {
      return this.style;
   }

   public final String component5() {
      return this.sureTips;
   }

   public final String component6() {
      return this.cancelTips;
   }

   public final DialogEnCommonInput copy(DialogEnCommonType var1, String var2, String var3, DialogStyles var4, String var5, String var6) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var4, "style");
      return new DialogEnCommonInput(var1, var2, var3, var4, var5, var6);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DialogEnCommonInput)) {
         return false;
      } else {
         DialogEnCommonInput var2 = (DialogEnCommonInput)var1;
         if (this.type != var2.type) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.title, (Object)var2.title)) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.content, (Object)var2.content)) {
            return false;
         } else if (this.style != var2.style) {
            return false;
         } else if (!Intrinsics.areEqual((Object)this.sureTips, (Object)var2.sureTips)) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.cancelTips, (Object)var2.cancelTips);
         }
      }
   }

   public final int getCancelBackground() {
      return this.cancelBackground;
   }

   public final int getCancelTextColor() {
      return this.cancelTextColor;
   }

   public final String getCancelTips() {
      return this.cancelTips;
   }

   public final boolean getCancelable() {
      return this.cancelable;
   }

   public final boolean getCanceledOnTouchOutside() {
      return this.canceledOnTouchOutside;
   }

   public final String getContent() {
      return this.content;
   }

   public final Integer getContentColor() {
      return this.contentColor;
   }

   public final int getContentGravity() {
      return this.contentGravity;
   }

   public final String getContentHtml() {
      return this.contentHtml;
   }

   public final boolean getContentIsHtml() {
      return this.contentIsHtml;
   }

   public final boolean getContentIsSpannableStringBuilder() {
      return this.contentIsSpannableStringBuilder;
   }

   public final Integer getContentSize() {
      return this.contentSize;
   }

   public final SpannableStringBuilder getContentSpan() {
      return this.contentSpan;
   }

   public final String getPlayUrl() {
      return this.playUrl;
   }

   public final DialogStyles getStyle() {
      return this.style;
   }

   public final int getSureBackground() {
      return this.sureBackground;
   }

   public final int getSureTextColor() {
      return this.sureTextColor;
   }

   public final String getSureTips() {
      return this.sureTips;
   }

   public final String getTitle() {
      return this.title;
   }

   public final Integer getTitleColor() {
      return this.titleColor;
   }

   public final int getTitleGravity() {
      return this.titleGravity;
   }

   public final Integer getTitleSize() {
      return this.titleSize;
   }

   public final DialogEnCommonType getType() {
      return this.type;
   }

   public int hashCode() {
      int var5 = this.type.hashCode();
      String var7 = this.title;
      int var4 = 0;
      int var1;
      if (var7 == null) {
         var1 = 0;
      } else {
         var1 = var7.hashCode();
      }

      var7 = this.content;
      int var2;
      if (var7 == null) {
         var2 = 0;
      } else {
         var2 = var7.hashCode();
      }

      int var6 = this.style.hashCode();
      var7 = this.sureTips;
      int var3;
      if (var7 == null) {
         var3 = 0;
      } else {
         var3 = var7.hashCode();
      }

      var7 = this.cancelTips;
      if (var7 != null) {
         var4 = var7.hashCode();
      }

      return ((((var5 * 31 + var1) * 31 + var2) * 31 + var6) * 31 + var3) * 31 + var4;
   }

   public final boolean isCanAutoDismiss() {
      return this.isCanAutoDismiss;
   }

   public final boolean isCanPlay() {
      return this.isCanPlay;
   }

   public final void setCanAutoDismiss(boolean var1) {
      this.isCanAutoDismiss = var1;
   }

   public final void setCanPlay(boolean var1) {
      this.isCanPlay = var1;
   }

   public final void setCancelBackground(int var1) {
      this.cancelBackground = var1;
   }

   public final void setCancelTextColor(int var1) {
      this.cancelTextColor = var1;
   }

   public final void setCancelable(boolean var1) {
      this.cancelable = var1;
   }

   public final void setCanceledOnTouchOutside(boolean var1) {
      this.canceledOnTouchOutside = var1;
   }

   public final void setContentColor(Integer var1) {
      this.contentColor = var1;
   }

   public final void setContentGravity(int var1) {
      this.contentGravity = var1;
   }

   public final void setContentHtml(String var1) {
      this.contentHtml = var1;
   }

   public final void setContentIsHtml(boolean var1) {
      this.contentIsHtml = var1;
   }

   public final void setContentIsSpannableStringBuilder(boolean var1) {
      this.contentIsSpannableStringBuilder = var1;
   }

   public final void setContentSize(Integer var1) {
      this.contentSize = var1;
   }

   public final void setContentSpan(SpannableStringBuilder var1) {
      this.contentSpan = var1;
   }

   public final void setPlayUrl(String var1) {
      this.playUrl = var1;
   }

   public final void setSureBackground(int var1) {
      this.sureBackground = var1;
   }

   public final void setSureTextColor(int var1) {
      this.sureTextColor = var1;
   }

   public final void setTitleColor(Integer var1) {
      this.titleColor = var1;
   }

   public final void setTitleGravity(int var1) {
      this.titleGravity = var1;
   }

   public final void setTitleSize(Integer var1) {
      this.titleSize = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DialogEnCommonInput(type=");
      var1.append(this.type);
      var1.append(", title=");
      var1.append(this.title);
      var1.append(", content=");
      var1.append(this.content);
      var1.append(", style=");
      var1.append(this.style);
      var1.append(", sureTips=");
      var1.append(this.sureTips);
      var1.append(", cancelTips=");
      var1.append(this.cancelTips);
      var1.append(')');
      return var1.toString();
   }
}
