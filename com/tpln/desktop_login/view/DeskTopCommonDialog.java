package com.tpln.desktop_login.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.DialogDesktopCommonBinding;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\b\u0016\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001JB»\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0019J\b\u0010E\u001a\u00020 H\u0002J\b\u0010F\u001a\u00020\bH\u0016J\u0010\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020\u0002H\u0016J\b\u0010I\u001a\u00020 H\u0016R\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001bR\u0013\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0016\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010/\"\u0004\b>\u0010?R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b@\u00108R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/R\u0011\u0010B\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bC\u00108R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u001b¨\u0006K"},
   d2 = {"Lcom/tpln/desktop_login/view/DeskTopCommonDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/desktop_login/databinding/DialogDesktopCommonBinding;", "mContext", "Landroid/content/Context;", "resourceString", "", "titleString", "", "resourceStringBuilder", "Landroid/text/SpannableStringBuilder;", "textColor", "once", "", "two", "close", "leftString", "rightString", "middleString", "canClose", "gravityCenter", "selfHeight", "selfMargin", "size", "titleContent", "(Landroid/content/Context;Ljava/lang/String;ILandroid/text/SpannableStringBuilder;IZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZIILjava/lang/String;Ljava/lang/String;)V", "getCanClose", "()Z", "setCanClose", "(Z)V", "clickEvent", "Lkotlin/Function0;", "", "getClickEvent", "()Lkotlin/jvm/functions/Function0;", "setClickEvent", "(Lkotlin/jvm/functions/Function0;)V", "clickTwoEvent", "Lkotlin/Function1;", "getClickTwoEvent", "()Lkotlin/jvm/functions/Function1;", "setClickTwoEvent", "(Lkotlin/jvm/functions/Function1;)V", "getClose", "setClose", "getGravityCenter", "getLeftString", "()Ljava/lang/String;", "getMiddleString", "getOnce", "resourceStr", "getResourceStr", "getResourceStringBuilder", "()Landroid/text/SpannableStringBuilder;", "getRightString", "getSelfHeight", "()I", "setSelfHeight", "(I)V", "getSelfMargin", "setSelfMargin", "getSize", "setSize", "(Ljava/lang/String;)V", "getTextColor", "getTitleContent", "titleStr", "getTitleStr", "getTwo", "applyTheme", "getLayoutId", "initView", "binding", "initWidthHeight", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public class DeskTopCommonDialog extends BaseDialog<DialogDesktopCommonBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int OPTION_FIRST = 0;
   private static final int OPTION_SECOND = 1;
   private boolean canClose;
   private Function0<Unit> clickEvent;
   private Function1<? super Integer, Unit> clickTwoEvent;
   private boolean close;
   private final boolean gravityCenter;
   private final String leftString;
   private final String middleString;
   private final boolean once;
   private final String resourceStr;
   private final SpannableStringBuilder resourceStringBuilder;
   private final String rightString;
   private int selfHeight;
   private int selfMargin;
   private String size;
   private final int textColor;
   private final String titleContent;
   private final int titleStr;
   private final boolean two;

   public DeskTopCommonDialog(Context var1, String var2, int var3, SpannableStringBuilder var4, int var5, boolean var6, boolean var7, boolean var8, String var9, String var10, String var11, boolean var12, boolean var13, int var14, int var15, String var16, String var17) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super(var1);
      this.resourceStringBuilder = var4;
      this.textColor = var5;
      this.once = var6;
      this.two = var7;
      this.close = var8;
      this.leftString = var9;
      this.rightString = var10;
      this.middleString = var11;
      this.canClose = var12;
      this.gravityCenter = var13;
      this.selfHeight = var14;
      this.selfMargin = var15;
      this.size = var16;
      this.titleContent = var17;
      this.resourceStr = var2;
      this.titleStr = var3;
   }

   // $FF: synthetic method
   public DeskTopCommonDialog(Context var1, String var2, int var3, SpannableStringBuilder var4, int var5, boolean var6, boolean var7, boolean var8, String var9, String var10, String var11, boolean var12, boolean var13, int var14, int var15, String var16, String var17, int var18, DefaultConstructorMarker var19) {
      if ((var18 & 2) != 0) {
         var2 = null;
      }

      byte var20 = 0;
      if ((var18 & 4) != 0) {
         var3 = 0;
      }

      if ((var18 & 8) != 0) {
         var4 = null;
      }

      if ((var18 & 16) != 0) {
         var5 = 0;
      }

      if ((var18 & 32) != 0) {
         var6 = false;
      }

      if ((var18 & 64) != 0) {
         var7 = false;
      }

      if ((var18 & 128) != 0) {
         var8 = false;
      }

      if ((var18 & 256) != 0) {
         var9 = null;
      }

      if ((var18 & 512) != 0) {
         var10 = null;
      }

      if ((var18 & 1024) != 0) {
         var11 = null;
      }

      if ((var18 & 2048) != 0) {
         var12 = true;
      }

      if ((var18 & 4096) != 0) {
         var13 = false;
      }

      if ((var18 & 8192) != 0) {
         var14 = 0;
      }

      if ((var18 & 16384) != 0) {
         var15 = var20;
      }

      if (('耀' & var18) != 0) {
         var16 = null;
      }

      if ((var18 & 65536) != 0) {
         var17 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
   }

   private final void applyTheme() {
      RelativeLayout var1 = ((DialogDesktopCommonBinding)this.getBinding()).rlContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      TextView var3 = ((DialogDesktopCommonBinding)this.getBinding()).dialogDesktopLeft;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.dialogDesktopLeft");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      var3 = ((DialogDesktopCommonBinding)this.getBinding()).dialogDesktopLeft;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.dialogDesktopLeft");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, (String)null, "theme_common_color_stroke", 2.0F, 1, (Object)null);
      var3 = ((DialogDesktopCommonBinding)this.getBinding()).dialogDesktopRight;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.dialogDesktopRight");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      var3 = ((DialogDesktopCommonBinding)this.getBinding()).dialogDesktopRight;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.dialogDesktopRight");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
      var3 = ((DialogDesktopCommonBinding)this.getBinding()).dialogDesktopTvConfirm;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.dialogDesktopTvConfirm");
      View var2 = (View)var3;
      Float var4 = 40.0F;
      ThemeExpandKt.setViewThemeSelectorDrawable$default(var2, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", var4), new Triple(-16842919, "theme_common_color_hint", var4)}), false, 2, (Object)null);
      var3 = ((DialogDesktopCommonBinding)this.getBinding()).dialogDesktopTvConfirm;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.dialogDesktopTvConfirm");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
   }

   public final boolean getCanClose() {
      return this.canClose;
   }

   public final Function0<Unit> getClickEvent() {
      return this.clickEvent;
   }

   public final Function1<Integer, Unit> getClickTwoEvent() {
      return this.clickTwoEvent;
   }

   public final boolean getClose() {
      return this.close;
   }

   public final boolean getGravityCenter() {
      return this.gravityCenter;
   }

   public int getLayoutId() {
      return R.layout.dialog_desktop_common;
   }

   public final String getLeftString() {
      return this.leftString;
   }

   public final String getMiddleString() {
      return this.middleString;
   }

   public final boolean getOnce() {
      return this.once;
   }

   public final String getResourceStr() {
      return this.resourceStr;
   }

   public final SpannableStringBuilder getResourceStringBuilder() {
      return this.resourceStringBuilder;
   }

   public final String getRightString() {
      return this.rightString;
   }

   public final int getSelfHeight() {
      return this.selfHeight;
   }

   public final int getSelfMargin() {
      return this.selfMargin;
   }

   public final String getSize() {
      return this.size;
   }

   public final int getTextColor() {
      return this.textColor;
   }

   public final String getTitleContent() {
      return this.titleContent;
   }

   public final int getTitleStr() {
      return this.titleStr;
   }

   public final boolean getTwo() {
      return this.two;
   }

   public void initView(DialogDesktopCommonBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      if (!this.once && !this.two) {
         this.canClose = false;
      }

      if (!this.canClose) {
         this.setCanceledOnTouchOutside(true);
         this.setCancelable(true);
      }

      ViewKt.clickDelay$default((View)var1.dialogDesktopTvConfirm, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final DeskTopCommonDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function0 var2 = this.this$0.getClickEvent();
            if (var2 != null) {
               Unit var3 = (Unit)var2.invoke();
            }

            this.this$0.dismiss();
         }
      })), 0, 0, false, 14, (Object)null);
      String var3 = this.titleContent;
      Unit var7;
      if (var3 != null) {
         var1.tvDrChooseTitle.setText((CharSequence)var3);
         var7 = Unit.INSTANCE;
      } else {
         var7 = null;
      }

      if (var7 == null && this.titleStr != 0) {
         var1.tvDrChooseTitle.setText(this.titleStr);
      }

      if (this.resourceStr != null) {
         var1.dialogDesktopTvTitle.setText((CharSequence)this.resourceStr);
      }

      if (this.resourceStringBuilder != null) {
         var1.dialogDesktopTvTitle.setText((CharSequence)this.resourceStringBuilder);
      }

      if (this.textColor != 0) {
         var1.dialogDesktopTvTitle.setTextColor(this.textColor);
      }

      if (this.once) {
         var1.dialogDesktopTvConfirm.setVisibility(0);
      }

      if (this.middleString != null) {
         var1.dialogDesktopTvConfirm.setText((CharSequence)this.middleString);
      }

      if (this.two) {
         var1.dialogDesktopLeft.setVisibility(0);
         var1.dialogDesktopRight.setVisibility(0);
         ViewKt.clickDelay$default((View)var1.dialogDesktopLeft, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
            final DeskTopCommonDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               Function1 var2 = this.this$0.getClickTwoEvent();
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke(DeskTopCommonDialog.Companion.getOPTION_FIRST());
               }

            }
         })), 0, 0, false, 14, (Object)null);
         ViewKt.clickDelay$default((View)var1.dialogDesktopRight, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
            final DeskTopCommonDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               Function1 var2 = this.this$0.getClickTwoEvent();
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke(DeskTopCommonDialog.Companion.getOPTION_SECOND());
               }

            }
         })), 0, 0, false, 14, (Object)null);
      }

      if (this.leftString != null) {
         var1.dialogDesktopLeft.setText((CharSequence)this.leftString);
      }

      if (this.rightString != null) {
         var1.dialogDesktopRight.setText((CharSequence)this.rightString);
      }

      if (this.close) {
         var1.ivCloseRight.setVisibility(0);
         ViewKt.clickDelay$default((View)var1.ivCloseRight, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
            final DeskTopCommonDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.dismiss();
            }
         })), 0, 0, false, 14, (Object)null);
      }

      if (this.gravityCenter) {
         var1.dialogDesktopTvTitle.setGravity(17);
      }

      int var2;
      ViewGroup.LayoutParams var8;
      if (this.selfHeight != 0) {
         var8 = var1.llDrChooseTitle.getLayoutParams();
         Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         RelativeLayout.LayoutParams var4 = (RelativeLayout.LayoutParams)var8;
         Integer var10 = ResourceUtils.getDimens(this.selfHeight);
         if (var10 != null) {
            var2 = var10;
         } else {
            var2 = 0;
         }

         var4.topMargin = var2;
      }

      if (this.selfMargin != 0) {
         var8 = var1.dialogDesktopTvTitle.getLayoutParams();
         Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
         LinearLayout.LayoutParams var12 = (LinearLayout.LayoutParams)var8;
         Integer var9 = ResourceUtils.getDimens(this.selfMargin);
         if (var9 != null) {
            var2 = var9;
         } else {
            var2 = 0;
         }

         var12.topMargin = var2;
      }

      if (this.size != null) {
         var1.dialogDesktopTvsmall.setVisibility(0);
         TextView var11 = var1.dialogDesktopTvsmall;
         StringCompanionObject var5 = StringCompanionObject.INSTANCE;
         var3 = ResourceUtils.getString(R.string.common_download_size);
         String var6 = var3;
         if (var3 == null) {
            var6 = "";
         }

         var6 = String.format(var6, Arrays.copyOf(new Object[]{this.size}, 1));
         Intrinsics.checkNotNullExpressionValue(var6, "format(format, *args)");
         var11.setText((CharSequence)var6);
      }

      this.applyTheme();
   }

   public void initWidthHeight() {
      Window var1 = this.getWindow();
      Integer var3 = null;
      WindowManager.LayoutParams var5;
      if (var1 != null) {
         var5 = var1.getAttributes();
      } else {
         var5 = null;
      }

      Integer var2;
      if (var5 != null) {
         Integer var4 = ResourceUtils.getDimens(R.dimen.dp_473);
         var2 = var4;
         if (var4 == null) {
            var2 = 0;
         }

         var5.width = var2;
      }

      Window var6 = this.getWindow();
      var5 = var3;
      if (var6 != null) {
         var5 = var6.getAttributes();
      }

      if (var5 != null) {
         var3 = ResourceUtils.getDimens(R.dimen.dp_399);
         var2 = var3;
         if (var3 == null) {
            var2 = 0;
         }

         var5.height = var2;
      }

   }

   public final void setCanClose(boolean var1) {
      this.canClose = var1;
   }

   public final void setClickEvent(Function0<Unit> var1) {
      this.clickEvent = var1;
   }

   public final void setClickTwoEvent(Function1<? super Integer, Unit> var1) {
      this.clickTwoEvent = var1;
   }

   public final void setClose(boolean var1) {
      this.close = var1;
   }

   public final void setSelfHeight(int var1) {
      this.selfHeight = var1;
   }

   public final void setSelfMargin(int var1) {
      this.selfMargin = var1;
   }

   public final void setSize(String var1) {
      this.size = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"},
      d2 = {"Lcom/tpln/desktop_login/view/DeskTopCommonDialog$Companion;", "", "()V", "OPTION_FIRST", "", "getOPTION_FIRST", "()I", "OPTION_SECOND", "getOPTION_SECOND", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final int getOPTION_FIRST() {
         return DeskTopCommonDialog.OPTION_FIRST;
      }

      public final int getOPTION_SECOND() {
         return DeskTopCommonDialog.OPTION_SECOND;
      }
   }
}
