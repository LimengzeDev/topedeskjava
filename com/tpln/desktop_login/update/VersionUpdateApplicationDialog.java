package com.tpln.desktop_login.update;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.opensource.svgaplayer.SVGAParser;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.updateversion.OnUpdateCheckListener;
import com.tpln.view.binding.ImageViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001f\u001a\u00020 J&\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0007J\u0006\u0010&\u001a\u00020 J\u0006\u0010'\u001a\u00020\u000fJ\u001a\u0010(\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010#\u001a\u00020\u000fJ\u0010\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\u0019H\u0007J\u0010\u0010+\u001a\u00020 2\b\u0010,\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010-\u001a\u00020 J\u0006\u0010.\u001a\u00020 J\u0006\u0010/\u001a\u00020 R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"},
   d2 = {"Lcom/tpln/desktop_login/update/VersionUpdateApplicationDialog;", "", "()V", "btnRetry", "Landroid/widget/TextView;", "ivCancel", "Landroid/view/View;", "ivIcon", "Landroid/widget/ImageView;", "llError", "Landroid/view/ViewGroup;", "llTextLayout", "mContext", "Landroid/content/Context;", "mIsUpdate", "", "getMIsUpdate", "()Z", "setMIsUpdate", "(Z)V", "parser", "Lcom/opensource/svgaplayer/SVGAParser;", "pbProgressBar", "Landroid/widget/ProgressBar;", "progressLength", "", "tvProgressDialog", "updateCheckListener", "Lcom/tpln/desktop_login/updateversion/OnUpdateCheckListener;", "updateDialog", "Landroid/app/Dialog;", "cancel", "", "createUpdateView", "context", "isForceUpdate", "editionVO", "Lcom/tpln/desktop_login/bean/ApplicationItem;", "dismiss", "isShowing", "reSetContent", "setProgress", "progress", "setUpdateListener", "onUpdateCheckListener", "show", "showError", "update", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class VersionUpdateApplicationDialog {
   private TextView btnRetry;
   private View ivCancel;
   private ImageView ivIcon;
   private ViewGroup llError;
   private ViewGroup llTextLayout;
   private Context mContext;
   private boolean mIsUpdate;
   private SVGAParser parser;
   private ProgressBar pbProgressBar;
   private int progressLength;
   private TextView tvProgressDialog;
   private OnUpdateCheckListener updateCheckListener;
   private Dialog updateDialog;

   // $FF: synthetic method
   public static void $r8$lambda$X8sZ5ETfp7zbN7SK6FTKrdVOqAI(VersionUpdateApplicationDialog var0, DialogInterface var1) {
      createUpdateView$lambda$3$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$gCXCtSj5VrFgOmQ7MCGAlVTpECo(VersionUpdateApplicationDialog var0, DialogInterface var1) {
      createUpdateView$lambda$3$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static Dialog createUpdateView$default(VersionUpdateApplicationDialog var0, Context var1, boolean var2, ApplicationItem var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = true;
      }

      return var0.createUpdateView(var1, var2, var3);
   }

   private static final void createUpdateView$lambda$3$lambda$0(VersionUpdateApplicationDialog var0, DialogInterface var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnUpdateCheckListener var2 = var0.updateCheckListener;
      if (var2 != null) {
         var2.cancel();
      }

   }

   private static final void createUpdateView$lambda$3$lambda$1(VersionUpdateApplicationDialog var0, DialogInterface var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnUpdateCheckListener var2 = var0.updateCheckListener;
      if (var2 != null) {
         var2.dismiss();
      }

   }

   // $FF: synthetic method
   public static void reSetContent$default(VersionUpdateApplicationDialog var0, ApplicationItem var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = true;
      }

      var0.reSetContent(var1, var2);
   }

   public final void cancel() {
      Dialog var2 = this.updateDialog;
      boolean var1 = true;
      if (var2 == null || !var2.isShowing()) {
         var1 = false;
      }

      if (var1) {
         var2 = this.updateDialog;
         if (var2 != null) {
            var2.dismiss();
         }

         OnUpdateCheckListener var3 = this.updateCheckListener;
         if (var3 != null) {
            var3.cancel();
         }
      }

   }

   public final Dialog createUpdateView(Context var1, boolean var2, ApplicationItem var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this.mContext = var1;
      int var4 = R.layout.dialog_with_application_view;
      Object var7 = null;
      View var9 = ViewUtilsKt.inflateView(var4, (ViewGroup)null);
      this.parser = new SVGAParser(var1);
      View var6 = var9.findViewById(R.id.pb_progress);
      Intrinsics.checkNotNullExpressionValue(var6, "view.findViewById(id.pb_progress)");
      this.pbProgressBar = (ProgressBar)var6;
      var6 = var9.findViewById(R.id.ll_update_error);
      Intrinsics.checkNotNullExpressionValue(var6, "view.findViewById(id.ll_update_error)");
      this.llError = (ViewGroup)var6;
      var6 = var9.findViewById(R.id.ll_title_content);
      Intrinsics.checkNotNullExpressionValue(var6, "view.findViewById(id.ll_title_content)");
      this.llTextLayout = (ViewGroup)var6;
      this.tvProgressDialog = (TextView)var9.findViewById(R.id.tv_progress_name);
      var6 = var9.findViewById(R.id.btn_cancel);
      Intrinsics.checkNotNullExpressionValue(var6, "view.findViewById(id.btn_cancel)");
      this.ivCancel = var6;
      this.ivIcon = (ImageView)var9.findViewById(R.id.iv_download_icon);
      this.btnRetry = (TextView)var9.findViewById(R.id.btn_retry);
      ProgressBar var8 = this.pbProgressBar;
      ProgressBar var16 = var8;
      if (var8 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var16 = null;
      }

      var16.setMax(100);
      var8 = this.pbProgressBar;
      var16 = var8;
      if (var8 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var16 = null;
      }

      var16.setProgress(0);
      var6 = this.ivCancel;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
         var6 = null;
      }

      ViewKt.clickDelay$default(var6, (Function1)((Function1)(new Function1<View, Unit>(this) {
         final VersionUpdateApplicationDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(View var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      })), 0, 0, false, 14, (Object)null);
      String var17;
      if (var3 != null) {
         var17 = var3.getAppIconLink();
      } else {
         var17 = null;
      }

      if (TextUtils.isEmpty((CharSequence)var17)) {
         ImageView var12 = this.ivIcon;
         if (var12 != null) {
            var12.setImageResource(R.drawable.shape_bg_application);
         }
      } else {
         ImageView var18 = this.ivIcon;
         if (var18 != null) {
            String var13;
            if (var3 != null) {
               var13 = var3.getAppIconLink();
            } else {
               var13 = null;
            }

            ImageViewKt.bindImageUrl(var18, var13, (Integer)null);
         }
      }

      TextView var14 = this.btnRetry;
      if (var14 != null) {
         ViewKt.clickDelay$default((View)var14, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
            final VersionUpdateApplicationDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.update();
            }
         })), 0, 0, false, 14, (Object)null);
      }

      Dialog var15 = new Dialog(var1, R.style.default_dialog);
      if (var2) {
         var15.setCancelable(true);
         var15.setCanceledOnTouchOutside(false);
      } else {
         var15.setCancelable(true);
         var15.setCanceledOnTouchOutside(false);
         View var10 = this.ivCancel;
         if (var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
            var10 = (View)var7;
         }

         var10.setVisibility(0);
      }

      var15.setOnCancelListener(new VersionUpdateApplicationDialog$$ExternalSyntheticLambda0(this));
      var15.setOnDismissListener(new VersionUpdateApplicationDialog$$ExternalSyntheticLambda1(this));
      var15.setContentView(var9);
      Window var11 = var15.getWindow();
      if (var11 != null) {
         var4 = ScreenUtils.getWidth();
         int var5 = ScreenUtils.getHeight();
         var11.getAttributes().width = RangesKt.coerceAtMost(var5, var4);
         var11.getAttributes().height = RangesKt.coerceAtLeast(var5, var4);
         var11.setGravity(17);
      }

      this.updateDialog = var15;
      return var15;
   }

   public final void dismiss() {
      OnUpdateCheckListener var1 = this.updateCheckListener;
      if (var1 != null) {
         var1.dismiss();
      }

      Dialog var3 = this.updateDialog;
      if (var3 != null) {
         Context var2 = this.mContext;
         if (var2 instanceof Activity) {
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.app.Activity");
            if (!((Activity)var2).isDestroyed()) {
               var2 = this.mContext;
               Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.app.Activity");
               if (!((Activity)var2).isFinishing()) {
                  var3.dismiss();
               }
            }
         } else {
            var3.dismiss();
         }
      }

   }

   public final boolean getMIsUpdate() {
      return this.mIsUpdate;
   }

   public final boolean isShowing() {
      Dialog var2 = this.updateDialog;
      boolean var1 = true;
      if (var2 == null || !var2.isShowing()) {
         var1 = false;
      }

      return var1;
   }

   public final void reSetContent(ApplicationItem var1, boolean var2) {
      Object var4 = null;
      String var3;
      if (var1 != null) {
         var3 = var1.getAppIconLink();
      } else {
         var3 = null;
      }

      if (TextUtils.isEmpty((CharSequence)var3)) {
         ImageView var5 = this.ivIcon;
         if (var5 != null) {
            var5.setImageResource(R.drawable.shape_bg_application);
         }
      } else {
         ImageView var9 = this.ivIcon;
         if (var9 != null) {
            String var6;
            if (var1 != null) {
               var6 = var1.getAppIconLink();
            } else {
               var6 = null;
            }

            ImageViewKt.bindImageUrl(var9, var6, (Integer)null);
         }
      }

      Dialog var7 = this.updateDialog;
      if (var7 != null) {
         if (var2) {
            var7.setCancelable(true);
            var7.setCanceledOnTouchOutside(false);
         } else {
            var7.setCancelable(true);
            var7.setCanceledOnTouchOutside(false);
            View var8 = this.ivCancel;
            if (var8 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
               var8 = (View)var4;
            }

            var8.setVisibility(0);
         }
      }

   }

   public final void setMIsUpdate(boolean var1) {
      this.mIsUpdate = var1;
   }

   public final void setProgress(int var1) {
      ProgressBar var3 = this.pbProgressBar;
      ProgressBar var2 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var2 = null;
      }

      var2.setProgress(var1);
   }

   public final void setUpdateListener(OnUpdateCheckListener var1) {
      this.updateCheckListener = var1;
   }

   public final void show() {
      Context var1 = this.mContext;
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type android.app.Activity");
      if (!((Activity)var1).isFinishing()) {
         Dialog var2 = this.updateDialog;
         if (var2 != null && !var2.isShowing()) {
            var2.show();
         }
      }

   }

   public final void showError() {
      ProgressBar var3 = this.pbProgressBar;
      Object var2 = null;
      ProgressBar var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var1 = null;
      }

      var1.setVisibility(4);
      TextView var4 = this.tvProgressDialog;
      if (var4 != null) {
         var4.setVisibility(4);
      }

      ViewGroup var5 = this.llError;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("llError");
         var5 = (ViewGroup)var2;
      }

      var5.setVisibility(0);
      this.progressLength = 0;
   }

   public final void update() {
      ViewGroup var3 = this.llError;
      Object var2 = null;
      ViewGroup var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("llError");
         var1 = null;
      }

      var1.setVisibility(8);
      TextView var4 = this.tvProgressDialog;
      if (var4 != null) {
         var4.setVisibility(0);
      }

      ProgressBar var6 = this.pbProgressBar;
      ProgressBar var5 = var6;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var5 = null;
      }

      var5.setProgress(this.progressLength);
      var5 = this.pbProgressBar;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var5 = (ProgressBar)var2;
      }

      var5.setVisibility(0);
      this.setProgress(this.progressLength);
      OnUpdateCheckListener var7 = this.updateCheckListener;
      if (var7 != null) {
         var7.update();
      }

   }
}
