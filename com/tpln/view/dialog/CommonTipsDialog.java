package com.tpln.view.dialog;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogCommonTipsLayoutBinding;
import com.tpln.view.exts.DialogKt;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bBM\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\rJ\b\u0010;\u001a\u00020\u0016H\u0016J\u0010\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u0002H\u0016J\b\u0010>\u001a\u00020\u0010H\u0016J\u001e\u0010?\u001a\u00020\u00002\u0010\b\n\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0086\bø\u0001\u0000J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u001dJ\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020#J&\u0010A\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\n\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0086\bø\u0001\u0000J&\u0010B\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0010\b\n\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0086\bø\u0001\u0000J\u000e\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u0016J\u000e\u0010E\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0016J\u000e\u0010E\u001a\u00020\u00002\u0006\u00105\u001a\u00020#J\b\u0010F\u001a\u00020\u0010H\u0016R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014R\"\u0010+\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001aR\u0012\u0010.\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0012\"\u0004\b1\u0010\u0014R\u001e\u00102\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b3\u0010\u0018\"\u0004\b4\u0010\u001aR\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b6\u0010\u0018\"\u0004\b7\u0010\u001aR\u001c\u00108\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010%\"\u0004\b:\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006G"},
   d2 = {"Lcom/tpln/view/dialog/CommonTipsDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogCommonTipsLayoutBinding;", "context", "Landroid/content/Context;", "oneChoice", "", "showClose", "blueStyle", "oneChoiceOk", "canCancel", "(Landroid/content/Context;ZZZZZ)V", "pluginContext", "(Landroid/content/Context;Landroid/content/Context;ZZZZZ)V", "closeClick", "Lkotlin/Function0;", "", "getCloseClick", "()Lkotlin/jvm/functions/Function0;", "setCloseClick", "(Lkotlin/jvm/functions/Function0;)V", "des", "", "getDes", "()Ljava/lang/Integer;", "setDes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "desSpan", "Landroid/text/SpannableString;", "getDesSpan", "()Landroid/text/SpannableString;", "setDesSpan", "(Landroid/text/SpannableString;)V", "desStr", "", "getDesStr", "()Ljava/lang/String;", "setDesStr", "(Ljava/lang/String;)V", "leftClick", "getLeftClick", "setLeftClick", "leftDes", "getLeftDes", "setLeftDes", "mTipsResId", "rightClick", "getRightClick", "setRightClick", "rightDes", "getRightDes", "setRightDes", "title", "getTitle", "setTitle", "titleStr", "getTitleStr", "setTitleStr", "getLayoutId", "initView", "binding", "initWidthHeight", "setCloseBtn", "click", "setLeftBtn", "setRightBtn", "setTipsResId", "tipsResId", "setTitles", "show", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CommonTipsDialog extends BaseDialog<DialogCommonTipsLayoutBinding> {
   private boolean blueStyle;
   private boolean canCancel;
   private Function0<Unit> closeClick;
   private Integer des;
   private SpannableString desSpan;
   private String desStr;
   private Function0<Unit> leftClick;
   private Integer leftDes;
   private Integer mTipsResId;
   private boolean oneChoice;
   private boolean oneChoiceOk;
   private Function0<Unit> rightClick;
   private Integer rightDes;
   private boolean showClose;
   private Integer title;
   private String titleStr;

   // $FF: synthetic method
   public static void $r8$lambda$Y6eC8k9E_p6Cj0x_HAnGwzXAbIM/* $FF was: $r8$lambda$Y6eC8k9E-p6Cj0x-HAnGwzXAbIM*/(CommonTipsDialog var0, View var1) {
      initView$lambda-6$lambda-2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$wQlTavVI0sg_gOKm_gU8DxSfGWo/* $FF was: $r8$lambda$wQlTavVI0sg-gOKm-gU8DxSfGWo*/(CommonTipsDialog var0, View var1) {
      show$lambda-18$lambda-15(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$z_b8K7CT48FbmXGfsKc9DbJwbLY(CommonTipsDialog var0, View var1) {
      show$lambda-18$lambda-17(var0, var1);
   }

   public CommonTipsDialog(Context var1, Context var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, var2);
      this.blueStyle = true;
      this.canCancel = true;
      this.oneChoice = var3;
      this.showClose = var4;
      this.blueStyle = var5;
      this.oneChoiceOk = var6;
      this.canCancel = var7;
   }

   // $FF: synthetic method
   public CommonTipsDialog(Context var1, Context var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, int var8, DefaultConstructorMarker var9) {
      if ((var8 & 2) != 0) {
         var2 = null;
      }

      boolean var10 = false;
      if ((var8 & 4) != 0) {
         var3 = false;
      }

      if ((var8 & 8) != 0) {
         var4 = false;
      }

      boolean var11 = true;
      if ((var8 & 16) != 0) {
         var5 = true;
      }

      if ((var8 & 32) != 0) {
         var6 = var10;
      }

      if ((var8 & 64) != 0) {
         var7 = var11;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   public CommonTipsDialog(Context var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.blueStyle = true;
      this.canCancel = true;
      this.oneChoice = var2;
      this.showClose = var3;
      this.blueStyle = var4;
      this.oneChoiceOk = var5;
      this.canCancel = var6;
   }

   // $FF: synthetic method
   public CommonTipsDialog(Context var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7, DefaultConstructorMarker var8) {
      boolean var9 = false;
      if ((var7 & 2) != 0) {
         var2 = false;
      }

      if ((var7 & 4) != 0) {
         var3 = false;
      }

      boolean var10 = true;
      if ((var7 & 8) != 0) {
         var4 = true;
      }

      if ((var7 & 16) != 0) {
         var5 = var9;
      }

      if ((var7 & 32) != 0) {
         var6 = var10;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   private static final void initView$lambda_6$lambda_2/* $FF was: initView$lambda-6$lambda-2*/(CommonTipsDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.closeClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   // $FF: synthetic method
   public static CommonTipsDialog setCloseBtn$default(CommonTipsDialog var0, Function0 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.setCloseClick(var1);
      return var0;
   }

   // $FF: synthetic method
   public static CommonTipsDialog setLeftBtn$default(CommonTipsDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setLeftDes(var1);
      var0.setLeftClick(var2);
      return var0;
   }

   // $FF: synthetic method
   public static CommonTipsDialog setRightBtn$default(CommonTipsDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setRightDes(var1);
      var0.setRightClick(var2);
      return var0;
   }

   private static final void show$lambda_18$lambda_15/* $FF was: show$lambda-18$lambda-15*/(CommonTipsDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.leftClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void show$lambda_18$lambda_17/* $FF was: show$lambda-18$lambda-17*/(CommonTipsDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.rightClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final Function0<Unit> getCloseClick() {
      return this.closeClick;
   }

   public final Integer getDes() {
      return this.des;
   }

   public final SpannableString getDesSpan() {
      return this.desSpan;
   }

   public final String getDesStr() {
      return this.desStr;
   }

   public int getLayoutId() {
      return R.layout.dialog_common_tips_layout;
   }

   public final Function0<Unit> getLeftClick() {
      return this.leftClick;
   }

   public final Integer getLeftDes() {
      return this.leftDes;
   }

   public final Function0<Unit> getRightClick() {
      return this.rightClick;
   }

   public final Integer getRightDes() {
      return this.rightDes;
   }

   public final Integer getTitle() {
      return this.title;
   }

   public final String getTitleStr() {
      return this.titleStr;
   }

   public void initView(DialogCommonTipsLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      boolean var3 = this.oneChoice;
      int var2 = 8;
      TextView var4;
      ViewGroup.LayoutParams var5;
      View var9;
      if (var3 && !this.oneChoiceOk) {
         var4 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var4, "cancel");
         var9 = (View)var4;
         var5 = var9.getLayoutParams();
         Objects.requireNonNull(var5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var5 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var5);
         ((RelativeLayout.LayoutParams)var5).addRule(13);
         var9.setLayoutParams(var5);
         var4 = var1.ok;
         Intrinsics.checkNotNullExpressionValue(var4, "ok");
         ((View)var4).setVisibility(8);
      } else if (var3 && this.oneChoiceOk) {
         var4 = var1.ok;
         Intrinsics.checkNotNullExpressionValue(var4, "ok");
         var9 = (View)var4;
         var5 = var9.getLayoutParams();
         Objects.requireNonNull(var5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var5 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var5);
         RelativeLayout.LayoutParams var6 = (RelativeLayout.LayoutParams)var5;
         var6.removeRule(21);
         var6.addRule(13);
         var9.setLayoutParams(var5);
         var4 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var4, "cancel");
         ((View)var4).setVisibility(8);
      }

      ImageView var10 = var1.close;
      Intrinsics.checkNotNullExpressionValue(var10, "close");
      var9 = (View)var10;
      if (!(this.showClose ^ true)) {
         var2 = 0;
      }

      var9.setVisibility(var2);
      var1.close.setOnClickListener(new CommonTipsDialog$$ExternalSyntheticLambda0(this));
      Integer var11;
      if (!this.blueStyle) {
         var1.cancel.setBackground(ResourceUtils.getDrawale(R.drawable.selector_common_btn_left_bg));
         var1.ok.setBackground(ResourceUtils.getDrawale(R.drawable.selector_common_btn_bg));
         var11 = ResourceUtils.getColor(R.color.color_FF6749);
         if (var11 != null) {
            var2 = ((Number)var11).intValue();
            var1.cancel.setTextColor(var2);
         }
      } else {
         var11 = ResourceUtils.getColor(R.color.color_FF6749);
         if (var11 != null) {
            var2 = ((Number)var11).intValue();
            var1.cancel.setTextColor(var2);
         }
      }

      ImageView var7 = var1.tips;
      Intrinsics.checkNotNullExpressionValue(var7, "tips");
      View var8 = (View)var7;
      ViewGroup.LayoutParams var12 = var8.getLayoutParams();
      Objects.requireNonNull(var12, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
      var12 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var12);
      ((RelativeLayout.LayoutParams)var12).width = (int)((float)ScreenUtils.getWidth() * 0.775F);
      var8.setLayoutParams(var12);
      this.setCanceledOnTouchOutside(this.canCancel);
      this.setCancelable(this.canCancel);
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 0.775F);
   }

   public final CommonTipsDialog setCloseBtn(Function0<Unit> var1) {
      this.setCloseClick(var1);
      return this;
   }

   public final void setCloseClick(Function0<Unit> var1) {
      this.closeClick = var1;
   }

   public final CommonTipsDialog setDes(int var1) {
      this.des = var1;
      return this;
   }

   public final CommonTipsDialog setDes(SpannableString var1) {
      Intrinsics.checkNotNullParameter(var1, "des");
      this.desSpan = var1;
      return this;
   }

   public final CommonTipsDialog setDes(String var1) {
      Intrinsics.checkNotNullParameter(var1, "des");
      this.desStr = var1;
      return this;
   }

   public final void setDes(Integer var1) {
      this.des = var1;
   }

   public final void setDesSpan(SpannableString var1) {
      this.desSpan = var1;
   }

   public final void setDesStr(String var1) {
      this.desStr = var1;
   }

   public final CommonTipsDialog setLeftBtn(int var1, Function0<Unit> var2) {
      this.setLeftDes(var1);
      this.setLeftClick(var2);
      return this;
   }

   public final void setLeftClick(Function0<Unit> var1) {
      this.leftClick = var1;
   }

   public final void setLeftDes(Integer var1) {
      this.leftDes = var1;
   }

   public final CommonTipsDialog setRightBtn(int var1, Function0<Unit> var2) {
      this.setRightDes(var1);
      this.setRightClick(var2);
      return this;
   }

   public final void setRightClick(Function0<Unit> var1) {
      this.rightClick = var1;
   }

   public final void setRightDes(Integer var1) {
      this.rightDes = var1;
   }

   public final void setTipsResId(int var1) {
      this.mTipsResId = var1;
   }

   public final void setTitle(Integer var1) {
      this.title = var1;
   }

   public final void setTitleStr(String var1) {
      this.titleStr = var1;
   }

   public final CommonTipsDialog setTitles(int var1) {
      this.title = var1;
      return this;
   }

   public final CommonTipsDialog setTitles(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      this.titleStr = var1;
      return this;
   }

   public void show() {
      DialogCommonTipsLayoutBinding var3 = (DialogCommonTipsLayoutBinding)this.getBinding();
      Integer var2 = this.title;
      int var1;
      if (var2 != null) {
         var1 = ((Number)var2).intValue();
         var3.title.setText(var1);
      }

      String var4 = this.titleStr;
      if (var4 != null) {
         var3.title.setText((CharSequence)var4);
      }

      if (this.title == null && this.titleStr == null) {
         TextView var5 = var3.title;
         Intrinsics.checkNotNullExpressionValue(var5, "title");
         ((View)var5).setVisibility(4);
      }

      var2 = this.des;
      if (var2 != null) {
         var1 = ((Number)var2).intValue();
         var3.des.setText(var1);
      }

      var4 = this.desStr;
      if (var4 != null) {
         var3.des.setText((CharSequence)var4);
      }

      SpannableString var6 = this.desSpan;
      if (var6 != null) {
         var3.des.setText((CharSequence)var6);
      }

      var2 = this.mTipsResId;
      Unit var7;
      if (var2 != null) {
         var1 = ((Number)var2).intValue();
         var3.tips.setBackground(ResourceUtils.getDrawale(var1));
         var7 = Unit.INSTANCE;
      } else {
         var7 = null;
      }

      if (var7 == null) {
         var3.tips.setBackground(ResourceUtils.getDrawale(R.drawable.alert_tips));
      }

      var2 = this.leftDes;
      if (var2 != null) {
         var1 = ((Number)var2).intValue();
         var3.cancel.setText(var1);
      }

      var3.cancel.setOnClickListener(new CommonTipsDialog$$ExternalSyntheticLambda1(this));
      var2 = this.rightDes;
      if (var2 != null) {
         var1 = ((Number)var2).intValue();
         var3.ok.setText(var1);
      }

      var3.ok.setOnClickListener(new CommonTipsDialog$$ExternalSyntheticLambda2(this));
      super.show();
   }
}
