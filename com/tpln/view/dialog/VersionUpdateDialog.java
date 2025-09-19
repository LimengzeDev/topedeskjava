package com.tpln.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.view.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0002J2\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0007J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u001fJ\u0010\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u0007H\u0007J\u000e\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0007J\u0010\u0010*\u001a\u00020!2\b\u0010+\u001a\u0004\u0018\u00010\u0014J\u0006\u0010,\u001a\u00020!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."},
   d2 = {"Lcom/tpln/view/dialog/VersionUpdateDialog;", "Landroid/view/View$OnClickListener;", "()V", "btnLeft", "Landroid/widget/Button;", "btnRight", "mTipsResId", "", "Ljava/lang/Integer;", "pbProgressBar", "Landroid/widget/ProgressBar;", "progressLength", "tips", "Landroid/widget/ImageView;", "tvContent", "Landroid/widget/TextView;", "tvCurrentVersion", "tvNewVersion", "tvProgress", "updateCheckListener", "Lcom/tpln/view/dialog/VersionUpdateDialog$OnUpdateCheckListener;", "updateDialog", "Landroid/app/Dialog;", "createUpdateView", "context", "Landroid/content/Context;", "oldVersion", "", "newVersion", "content", "isForceUpdate", "", "dismiss", "", "isShowing", "onClick", "v", "Landroid/view/View;", "setProgress", "progress", "setTipsResId", "tipsResId", "setUpdateListener", "onUpdateCheckListener", "show", "OnUpdateCheckListener", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class VersionUpdateDialog implements View.OnClickListener {
   private Button btnLeft;
   private Button btnRight;
   private Integer mTipsResId;
   private ProgressBar pbProgressBar;
   private int progressLength;
   private ImageView tips;
   private TextView tvContent;
   private TextView tvCurrentVersion;
   private TextView tvNewVersion;
   private TextView tvProgress;
   private OnUpdateCheckListener updateCheckListener;
   private Dialog updateDialog;

   // $FF: synthetic method
   public static void $r8$lambda$FILtqipuLuCBoN8tSrHLVuCU1gE(VersionUpdateDialog var0, DialogInterface var1) {
      createUpdateView$lambda-4$lambda-3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$tbJrOvs3T_9aEO7UTP0gvgD4azk(VersionUpdateDialog var0, DialogInterface var1) {
      createUpdateView$lambda-4$lambda-2(var0, var1);
   }

   // $FF: synthetic method
   public static Dialog createUpdateView$default(VersionUpdateDialog var0, Context var1, String var2, String var3, String var4, boolean var5, int var6, Object var7) {
      if ((var6 & 16) != 0) {
         var5 = true;
      }

      return var0.createUpdateView(var1, var2, var3, var4, var5);
   }

   private static final void createUpdateView$lambda_4$lambda_2/* $FF was: createUpdateView$lambda-4$lambda-2*/(VersionUpdateDialog var0, DialogInterface var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnUpdateCheckListener var2 = var0.updateCheckListener;
      if (var2 != null) {
         var2.cancel();
      }

   }

   private static final void createUpdateView$lambda_4$lambda_3/* $FF was: createUpdateView$lambda-4$lambda-3*/(VersionUpdateDialog var0, DialogInterface var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnUpdateCheckListener var2 = var0.updateCheckListener;
      if (var2 != null) {
         var2.dismiss();
      }

   }

   public final Dialog createUpdateView(Context var1, String var2, String var3, String var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "oldVersion");
      Intrinsics.checkNotNullParameter(var3, "newVersion");
      Intrinsics.checkNotNullParameter(var4, "content");
      int var6 = R.layout.dialog_with_progress;
      Object var8 = null;
      Object var9 = null;
      View var11 = ViewUtilsKt.inflateView(var6, (ViewGroup)null);
      View var7 = var11.findViewById(R.id.tv_title);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.tv_title)");
      this.tvCurrentVersion = (TextView)var7;
      var7 = var11.findViewById(R.id.tv_subtitle);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.tv_subtitle)");
      this.tvNewVersion = (TextView)var7;
      var7 = var11.findViewById(R.id.tv_info);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.tv_info)");
      this.tvContent = (TextView)var7;
      var7 = var11.findViewById(R.id.tv_progress);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.tv_progress)");
      this.tvProgress = (TextView)var7;
      var7 = var11.findViewById(R.id.pb_progress);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.pb_progress)");
      this.pbProgressBar = (ProgressBar)var7;
      var7 = var11.findViewById(R.id.iv_dialog_with_progress_xi);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.iv_dialog_with_progress_xi)");
      this.tips = (ImageView)var7;
      var7 = var11.findViewById(R.id.btn_left);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.btn_left)");
      this.btnLeft = (Button)var7;
      var7 = var11.findViewById(R.id.btn_right);
      Intrinsics.checkNotNullExpressionValue(var7, "view.findViewById(R.id.btn_right)");
      this.btnRight = (Button)var7;
      ProgressBar var10 = this.pbProgressBar;
      ProgressBar var21 = var10;
      if (var10 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var21 = null;
      }

      var21.setMax(100);
      var10 = this.pbProgressBar;
      var21 = var10;
      if (var10 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var21 = null;
      }

      var21.setProgress(0);
      TextView var22 = this.tvCurrentVersion;
      TextView var24 = var22;
      if (var22 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tvCurrentVersion");
         var24 = null;
      }

      StringBuilder var23 = new StringBuilder();
      var23.append(var1.getResources().getString(R.string.login_version_now));
      var23.append(var2);
      var24.setText((CharSequence)var23.toString());
      var24 = this.tvNewVersion;
      TextView var14 = var24;
      if (var24 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tvNewVersion");
         var14 = null;
      }

      StringBuilder var25 = new StringBuilder();
      var25.append(var1.getResources().getString(R.string.login_version_new));
      var25.append(var3);
      var14.setText((CharSequence)var25.toString());
      TextView var15 = this.tvContent;
      var14 = var15;
      if (var15 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tvContent");
         var14 = null;
      }

      StringBuilder var16 = new StringBuilder();
      var16.append(var1.getResources().getString(R.string.login_version_new_info));
      var16.append(var4);
      var14.setText((CharSequence)var16.toString());
      Button var17 = this.btnLeft;
      Button var18 = var17;
      if (var17 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("btnLeft");
         var18 = null;
      }

      View.OnClickListener var19 = (View.OnClickListener)this;
      var18.setOnClickListener(var19);
      var17 = this.btnRight;
      var18 = var17;
      if (var17 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("btnRight");
         var18 = null;
      }

      var18.setOnClickListener(var19);
      Dialog var12 = new Dialog(var1, R.style.default_dialog);
      this.updateDialog = var12;
      Button var13;
      if (var5) {
         var12.setCancelable(false);
         var12.setCanceledOnTouchOutside(false);
         var13 = this.btnRight;
         if (var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRight");
            var13 = (Button)var9;
         }

         var13.setVisibility(8);
      } else {
         var12.setCancelable(true);
         var12.setCanceledOnTouchOutside(false);
         var13 = this.btnRight;
         if (var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnRight");
            var13 = (Button)var8;
         }

         var13.setVisibility(0);
      }

      var12 = this.updateDialog;
      if (var12 != null) {
         var12.setOnCancelListener(new VersionUpdateDialog$$ExternalSyntheticLambda0(this));
         var12.setOnDismissListener(new VersionUpdateDialog$$ExternalSyntheticLambda1(this));
         var12.setContentView(var11);
      }

      var12 = this.updateDialog;
      if (var12 != null) {
         Window var20 = var12.getWindow();
         if (var20 != null) {
            var20.setGravity(17);
         }
      }

      var12 = this.updateDialog;
      Intrinsics.checkNotNull(var12);
      return var12;
   }

   public final void dismiss() {
      OnUpdateCheckListener var1 = this.updateCheckListener;
      if (var1 != null) {
         var1.dismiss();
      }

      Dialog var2 = this.updateDialog;
      if (var2 != null) {
         var2.dismiss();
      }

   }

   public final boolean isShowing() {
      Dialog var2 = this.updateDialog;
      boolean var1 = true;
      if (var2 == null || !var2.isShowing()) {
         var1 = false;
      }

      return var1;
   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "v");
      int var4 = var1.getId();
      int var2 = R.id.btn_left;
      boolean var3 = false;
      if (var4 == var2) {
         OnUpdateCheckListener var8 = this.updateCheckListener;
         if (var8 != null) {
            ProgressBar var7 = this.pbProgressBar;
            Object var6 = null;
            ProgressBar var5 = var7;
            if (var7 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
               var5 = null;
            }

            var5.setProgress(this.progressLength);
            var5 = this.pbProgressBar;
            if (var5 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
               var5 = (ProgressBar)var6;
            }

            var5.setVisibility(0);
            this.setProgress(this.progressLength);
            var8.update();
         }
      } else if (var4 == R.id.btn_right) {
         Dialog var10 = this.updateDialog;
         boolean var9 = var3;
         if (var10 != null) {
            var9 = var3;
            if (var10.isShowing()) {
               var9 = true;
            }
         }

         if (var9) {
            var10 = this.updateDialog;
            if (var10 != null) {
               var10.dismiss();
            }

            OnUpdateCheckListener var11 = this.updateCheckListener;
            if (var11 != null) {
               var11.cancel();
            }
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final void setProgress(int var1) {
      ProgressBar var4 = this.pbProgressBar;
      StringBuilder var3 = null;
      ProgressBar var2 = var4;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var2 = null;
      }

      var2.setProgress(var1);
      if (this.tvProgress == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
      }

      if (this.progressLength <= var1) {
         this.progressLength = var1;
         TextView var5 = this.tvProgress;
         if (var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            var5 = var3;
         }

         var3 = new StringBuilder();
         var3.append(this.progressLength);
         var3.append('%');
         var5.setText((CharSequence)var3.toString());
      }

   }

   public final void setTipsResId(int var1) {
      this.mTipsResId = var1;
   }

   public final void setUpdateListener(OnUpdateCheckListener var1) {
      this.updateCheckListener = var1;
   }

   public final void show() {
      Integer var2 = this.mTipsResId;
      Object var3 = null;
      ImageView var6;
      Unit var7;
      if (var2 != null) {
         int var1 = ((Number)var2).intValue();
         ImageView var4 = this.tips;
         var6 = var4;
         if (var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
            var6 = null;
         }

         var6.setBackground(ResourceUtils.getDrawale(var1));
         var7 = Unit.INSTANCE;
      } else {
         var7 = null;
      }

      if (var7 == null) {
         VersionUpdateDialog var8 = (VersionUpdateDialog)this;
         var6 = this.tips;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tips");
            var6 = (ImageView)var3;
         }

         var6.setBackground(ResourceUtils.getDrawale(R.drawable.alert_tips));
      }

      Dialog var5 = this.updateDialog;
      if (var5 != null && !var5.isShowing()) {
         var5.show();
      }

   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/view/dialog/VersionUpdateDialog$OnUpdateCheckListener;", "", "cancel", "", "dismiss", "update", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnUpdateCheckListener {
      void cancel();

      void dismiss();

      void update();
   }
}
