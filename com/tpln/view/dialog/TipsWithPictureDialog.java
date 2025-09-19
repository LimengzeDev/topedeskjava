package com.tpln.view.dialog;

import android.content.Context;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogTipsWithPictureBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u001f\u001a\u00020\nH\u0016J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0002H\u0016J\b\u0010\"\u001a\u00020\u0007H\u0016R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000e¨\u0006#"},
   d2 = {"Lcom/tpln/view/dialog/TipsWithPictureDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogTipsWithPictureBinding;", "context", "Landroid/content/Context;", "okClick", "Lkotlin/Function0;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "background", "", "getBackground", "()Ljava/lang/Integer;", "setBackground", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "subTitle", "", "getSubTitle", "()Ljava/lang/String;", "setSubTitle", "(Ljava/lang/String;)V", "tipsResId", "getTipsResId", "setTipsResId", "title", "getTitle", "setTitle", "titleColor", "getTitleColor", "setTitleColor", "getLayoutId", "initView", "binding", "show", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TipsWithPictureDialog extends BaseDialog<DialogTipsWithPictureBinding> {
   private Integer background;
   private final Function0<Unit> okClick;
   private String subTitle;
   private Integer tipsResId;
   private String title;
   private Integer titleColor;

   public TipsWithPictureDialog(Context var1, Function0<Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "okClick");
      super(var1);
      this.okClick = var2;
   }

   public final Integer getBackground() {
      return this.background;
   }

   public int getLayoutId() {
      return R.layout.dialog_tips_with_picture;
   }

   public final String getSubTitle() {
      return this.subTitle;
   }

   public final Integer getTipsResId() {
      return this.tipsResId;
   }

   public final String getTitle() {
      return this.title;
   }

   public final Integer getTitleColor() {
      return this.titleColor;
   }

   public void initView(DialogTipsWithPictureBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
   }

   public final void setBackground(Integer var1) {
      this.background = var1;
   }

   public final void setSubTitle(String var1) {
      this.subTitle = var1;
   }

   public final void setTipsResId(Integer var1) {
      this.tipsResId = var1;
   }

   public final void setTitle(String var1) {
      this.title = var1;
   }

   public final void setTitleColor(Integer var1) {
      this.titleColor = var1;
   }

   public void show() {
      DialogTipsWithPictureBinding var2 = (DialogTipsWithPictureBinding)this.getBinding();
      String var3 = this.title;
      if (var3 != null) {
         var2.title.setText((CharSequence)var3);
      }

      var3 = this.subTitle;
      if (var3 != null) {
         var2.subTitle.setText((CharSequence)var3);
      }

      Integer var5 = this.background;
      int var1;
      if (var5 != null) {
         var1 = ((Number)var5).intValue();
         var2.ivDialogTipsWithPictureBackground.setBackgroundResource(var1);
      }

      var5 = this.titleColor;
      if (var5 != null) {
         var1 = ((Number)var5).intValue();
         var2.title.setTextColor(var1);
      }

      var5 = this.tipsResId;
      if (var5 != null) {
         var1 = ((Number)var5).intValue();
         var2.ivTips.setBackgroundResource(var1);
      }

      Unit var4 = (Unit)UtilExtsKt.todo(this.okClick, (Function0)(new Function0<Unit>(var2, this) {
         final DialogTipsWithPictureBinding $this_run;
         final TipsWithPictureDialog this$0;

         // $FF: synthetic method
         public static void $r8$lambda$sLyeDAhx_d2o35kzi7MVccU4jN0(TipsWithPictureDialog var0, View var1) {
            invoke$lambda-0(var0, var1);
         }

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         private static final void invoke$lambda_0/* $FF was: invoke$lambda-0*/(TipsWithPictureDialog var0, View var1) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            var0.dismiss();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }

         public final void invoke() {
            this.$this_run.btnSure.setOnClickListener(new TipsWithPictureDialog$show$1$6$$ExternalSyntheticLambda0(this.this$0));
         }
      }), (Function0)(new Function0<Unit>(var2, this) {
         final DialogTipsWithPictureBinding $this_run;
         final TipsWithPictureDialog this$0;

         // $FF: synthetic method
         public static void $r8$lambda$6LdJg7oiBjXzJjS33A956tBFWPE(TipsWithPictureDialog var0, View var1) {
            invoke$lambda-0(var0, var1);
         }

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         private static final void invoke$lambda_0/* $FF was: invoke$lambda-0*/(TipsWithPictureDialog var0, View var1) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            var0.okClick.invoke();
            var0.dismiss();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }

         public final void invoke() {
            this.$this_run.btnSure.setOnClickListener(new TipsWithPictureDialog$show$1$7$$ExternalSyntheticLambda0(this.this$0));
         }
      }));
      super.show();
   }
}
