package com.tpln.view.dialog;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogNormalLayoutBinding;
import com.tpln.view.exts.DialogKt;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\b\u00108\u001a\u00020\u0014H\u0016J\u0010\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u0002H\u0016J\b\u0010;\u001a\u00020\u000eH\u0016J\u001e\u0010<\u001a\u00020\u00002\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0086\bø\u0001\u0000J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u001bJ\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020!J&\u0010>\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0086\bø\u0001\u0000J&\u0010?\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0086\bø\u0001\u0000J\u000e\u0010@\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0014J\u000e\u0010@\u001a\u00020\u00002\u0006\u00102\u001a\u00020!J\b\u0010A\u001a\u00020\u000eH\u0016R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u0012R\"\u0010)\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010\u0018R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u0012R\u001e\u0010/\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u0010\u0018R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00102\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018R\u001c\u00105\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010#\"\u0004\b7\u0010%\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006B"},
   d2 = {"Lcom/tpln/view/dialog/NormalDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogNormalLayoutBinding;", "context", "Landroid/content/Context;", "oneChoice", "", "showClose", "oneChoiceOk", "canCancel", "showSnapBottomText", "(Landroid/content/Context;ZZZZZ)V", "closeClick", "Lkotlin/Function0;", "", "getCloseClick", "()Lkotlin/jvm/functions/Function0;", "setCloseClick", "(Lkotlin/jvm/functions/Function0;)V", "des", "", "getDes", "()Ljava/lang/Integer;", "setDes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "desSpan", "Landroid/text/SpannableString;", "getDesSpan", "()Landroid/text/SpannableString;", "setDesSpan", "(Landroid/text/SpannableString;)V", "desStr", "", "getDesStr", "()Ljava/lang/String;", "setDesStr", "(Ljava/lang/String;)V", "leftClick", "getLeftClick", "setLeftClick", "leftDes", "getLeftDes", "setLeftDes", "rightClick", "getRightClick", "setRightClick", "rightDes", "getRightDes", "setRightDes", "title", "getTitle", "setTitle", "titleStr", "getTitleStr", "setTitleStr", "getLayoutId", "initView", "binding", "initWidthHeight", "setCloseBtn", "click", "setLeftBtn", "setRightBtn", "setTitles", "show", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NormalDialog extends BaseDialog<DialogNormalLayoutBinding> {
   private final boolean canCancel;
   private Function0<Unit> closeClick;
   private Integer des;
   private SpannableString desSpan;
   private String desStr;
   private Function0<Unit> leftClick;
   private Integer leftDes;
   private final boolean oneChoice;
   private final boolean oneChoiceOk;
   private Function0<Unit> rightClick;
   private Integer rightDes;
   private final boolean showClose;
   private final boolean showSnapBottomText;
   private Integer title;
   private String titleStr;

   // $FF: synthetic method
   public static void $r8$lambda$ALPN32jyLFoGR1oKmP7_ui055TY/* $FF was: $r8$lambda$ALPN32jyLFoGR1oKmP7-ui055TY*/(NormalDialog var0, View var1) {
      show$lambda-9$lambda-6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$SjpJsuHRLwNDrqJP_K9q56dDWBY/* $FF was: $r8$lambda$SjpJsuHRLwNDrqJP-K9q56dDWBY*/(NormalDialog var0, View var1) {
      initView$lambda-13$lambda-12(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$w6wLbdBF46UvatZOXL1KQtjzX7Q(NormalDialog var0, View var1) {
      show$lambda-9$lambda-8(var0, var1);
   }

   public NormalDialog(Context var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.oneChoice = var2;
      this.showClose = var3;
      this.oneChoiceOk = var4;
      this.canCancel = var5;
      this.showSnapBottomText = var6;
   }

   // $FF: synthetic method
   public NormalDialog(Context var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7, DefaultConstructorMarker var8) {
      boolean var9 = false;
      if ((var7 & 2) != 0) {
         var2 = false;
      }

      if ((var7 & 4) != 0) {
         var3 = false;
      }

      if ((var7 & 8) != 0) {
         var4 = var9;
      }

      var9 = true;
      if ((var7 & 16) != 0) {
         var5 = true;
      }

      if ((var7 & 32) != 0) {
         var6 = var9;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   private static final void initView$lambda_13$lambda_12/* $FF was: initView$lambda-13$lambda-12*/(NormalDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.closeClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   // $FF: synthetic method
   public static NormalDialog setCloseBtn$default(NormalDialog var0, Function0 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.setCloseClick(var1);
      return var0;
   }

   // $FF: synthetic method
   public static NormalDialog setLeftBtn$default(NormalDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setLeftDes(var1);
      var0.setLeftClick(var2);
      return var0;
   }

   // $FF: synthetic method
   public static NormalDialog setRightBtn$default(NormalDialog var0, int var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.setRightDes(var1);
      var0.setRightClick(var2);
      return var0;
   }

   private static final void show$lambda_9$lambda_6/* $FF was: show$lambda-9$lambda-6*/(NormalDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
      Function0 var2 = var0.leftClick;
      if (var2 != null) {
         var2.invoke();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void show$lambda_9$lambda_8/* $FF was: show$lambda-9$lambda-8*/(NormalDialog var0, View var1) {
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
      return R.layout.dialog_normal_layout;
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

   public void initView(DialogNormalLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      var1.des.setMovementMethod(ScrollingMovementMethod.getInstance());
      TextView var5 = var1.desSnapBottom;
      Intrinsics.checkNotNullExpressionValue(var5, "desSnapBottom");
      View var8 = (View)var5;
      boolean var4 = this.showSnapBottomText;
      byte var3 = 0;
      byte var2;
      if (var4) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var8.setVisibility(var2);
      var4 = this.oneChoice;
      ViewGroup.LayoutParams var6;
      if (var4 && !this.oneChoiceOk) {
         var5 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var5, "cancel");
         var8 = (View)var5;
         var6 = var8.getLayoutParams();
         Objects.requireNonNull(var6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var6 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var6);
         ((RelativeLayout.LayoutParams)var6).addRule(13);
         var8.setLayoutParams(var6);
         var5 = var1.ok;
         Intrinsics.checkNotNullExpressionValue(var5, "ok");
         ((View)var5).setVisibility(8);
      } else if (var4 && this.oneChoiceOk) {
         var5 = var1.ok;
         Intrinsics.checkNotNullExpressionValue(var5, "ok");
         var8 = (View)var5;
         var6 = var8.getLayoutParams();
         Objects.requireNonNull(var6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var6 = (ViewGroup.LayoutParams)((RelativeLayout.LayoutParams)var6);
         RelativeLayout.LayoutParams var7 = (RelativeLayout.LayoutParams)var6;
         var7.removeRule(21);
         var7.addRule(13);
         var8.setLayoutParams(var6);
         var5 = var1.cancel;
         Intrinsics.checkNotNullExpressionValue(var5, "cancel");
         ((View)var5).setVisibility(8);
      }

      ImageView var9 = var1.close;
      Intrinsics.checkNotNullExpressionValue(var9, "close");
      var8 = (View)var9;
      var2 = var3;
      if (this.showClose ^ true) {
         var2 = 8;
      }

      var8.setVisibility(var2);
      var1.close.setOnClickListener(new NormalDialog$$ExternalSyntheticLambda1(this));
      this.setCanceledOnTouchOutside(this.canCancel);
      this.setCancelable(this.canCancel);
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 0.775F);
   }

   public final NormalDialog setCloseBtn(Function0<Unit> var1) {
      this.setCloseClick(var1);
      return this;
   }

   public final void setCloseClick(Function0<Unit> var1) {
      this.closeClick = var1;
   }

   public final NormalDialog setDes(int var1) {
      this.des = var1;
      return this;
   }

   public final NormalDialog setDes(SpannableString var1) {
      Intrinsics.checkNotNullParameter(var1, "des");
      this.desSpan = var1;
      return this;
   }

   public final NormalDialog setDes(String var1) {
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

   public final NormalDialog setLeftBtn(int var1, Function0<Unit> var2) {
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

   public final NormalDialog setRightBtn(int var1, Function0<Unit> var2) {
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

   public final void setTitle(Integer var1) {
      this.title = var1;
   }

   public final void setTitleStr(String var1) {
      this.titleStr = var1;
   }

   public final NormalDialog setTitles(int var1) {
      this.title = var1;
      return this;
   }

   public final NormalDialog setTitles(String var1) {
      Intrinsics.checkNotNullParameter(var1, "title");
      this.titleStr = var1;
      return this;
   }

   public void show() {
      DialogNormalLayoutBinding var2 = (DialogNormalLayoutBinding)this.getBinding();
      Integer var3 = this.title;
      int var1;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.title.setText(var1);
      }

      String var4 = this.titleStr;
      if (var4 != null) {
         var2.title.setText((CharSequence)var4);
      }

      if (this.title == null && this.titleStr == null) {
         TextView var5 = var2.title;
         Intrinsics.checkNotNullExpressionValue(var5, "title");
         ((View)var5).setVisibility(4);
      }

      var3 = this.des;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.des.setText(var1);
      }

      var4 = this.desStr;
      if (var4 != null) {
         var2.des.setText((CharSequence)var4);
      }

      SpannableString var6 = this.desSpan;
      if (var6 != null) {
         var2.des.setText((CharSequence)var6);
      }

      var3 = this.leftDes;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.cancel.setText(var1);
      }

      var2.cancel.setOnClickListener(new NormalDialog$$ExternalSyntheticLambda0(this));
      var3 = this.rightDes;
      if (var3 != null) {
         var1 = ((Number)var3).intValue();
         var2.ok.setText(var1);
      }

      var2.ok.setOnClickListener(new NormalDialog$$ExternalSyntheticLambda2(this));
      super.show();
   }
}
