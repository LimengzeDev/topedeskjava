package com.tpln.desktop_login.updateversion;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAParser;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.network.constants.NetworkExtsKt;
import com.tpln.network.detection.task.TaskCallBack;
import com.tpln.network.detection.utils.NetDetectionUtilKt;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J@\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020(H\u0007J\u0006\u0010-\u001a\u00020#J\u0006\u0010.\u001a\u00020\u0010J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020\u001aH\u0007J\u0010\u00101\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u00010\u001fJ\u0006\u00103\u001a\u00020#J\u0006\u00104\u001a\u00020#J\u0006\u00105\u001a\u00020#J\b\u00106\u001a\u00020#H\u0002J\u0006\u00107\u001a\u00020#J\u0006\u00108\u001a\u00020#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"},
   d2 = {"Lcom/tpln/desktop_login/updateversion/VersionUpdateDesktopDialog;", "", "()V", "animationView", "Lcom/opensource/svgaplayer/SVGAImageView;", "btnUpdate", "Landroid/widget/TextView;", "ivCancel", "Landroid/view/View;", "llError", "Landroid/widget/LinearLayout;", "llProgressBar", "llTextLayout", "mContext", "Landroid/content/Context;", "mIsUpdate", "", "getMIsUpdate", "()Z", "setMIsUpdate", "(Z)V", "parser", "Lcom/opensource/svgaplayer/SVGAParser;", "pbProgressBar", "Landroid/widget/ProgressBar;", "progressLength", "", "tvCheckNet", "tvCurrentVersion", "tvTitleNumber", "updateCheckListener", "Lcom/tpln/desktop_login/updateversion/OnUpdateCheckListener;", "updateDialog", "Landroid/app/Dialog;", "applyTheme", "", "cancel", "createUpdateView", "context", "versionName", "", "content", "isForceUpdate", "isUpdate", "path", "dismiss", "isShowing", "setProgress", "progress", "setUpdateListener", "onUpdateCheckListener", "show", "showError", "showLoadingAnimation", "showNetTestFinishDialog", "stopLoaingAnimation", "update", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class VersionUpdateDesktopDialog {
   private SVGAImageView animationView;
   private TextView btnUpdate;
   private View ivCancel;
   private LinearLayout llError;
   private LinearLayout llProgressBar;
   private LinearLayout llTextLayout;
   private Context mContext;
   private boolean mIsUpdate;
   private SVGAParser parser;
   private ProgressBar pbProgressBar;
   private int progressLength;
   private TextView tvCheckNet;
   private TextView tvCurrentVersion;
   private TextView tvTitleNumber;
   private OnUpdateCheckListener updateCheckListener;
   private Dialog updateDialog;

   // $FF: synthetic method
   public static void $r8$lambda$5S68FRP44aUDOw8Tbo26DynBfi4(VersionUpdateDesktopDialog var0, DialogInterface var1) {
      createUpdateView$lambda$4$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$_2v7hFpr1W0VtWQKZzDqJvmr0fE(VersionUpdateDesktopDialog var0, DialogInterface var1) {
      createUpdateView$lambda$4$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static Dialog createUpdateView$default(VersionUpdateDesktopDialog var0, Context var1, String var2, String var3, boolean var4, boolean var5, String var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = true;
      }

      return var0.createUpdateView(var1, var2, var3, var4, var5, var6);
   }

   private static final void createUpdateView$lambda$4$lambda$1(VersionUpdateDesktopDialog var0, DialogInterface var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnUpdateCheckListener var2 = var0.updateCheckListener;
      if (var2 != null) {
         var2.cancel();
      }

   }

   private static final void createUpdateView$lambda$4$lambda$2(VersionUpdateDesktopDialog var0, DialogInterface var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnUpdateCheckListener var2 = var0.updateCheckListener;
      if (var2 != null) {
         var2.dismiss();
      }

   }

   private final void showNetTestFinishDialog() {
      Context var1 = this.mContext;
      if (var1 != null) {
         DeskTopCommonDialog var2 = new DeskTopCommonDialog(var1, var1.getString(R.string.tpLogin_check_net_dialog_tip), 0, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, var1.getString(R.string.login_i_know), false, false, 0, 0, (String)null, (String)null, 130012, (DefaultConstructorMarker)null);
         var2.setClickEvent((Function0)(new Function0<Unit>(var2) {
            final DeskTopCommonDialog $dialog;

            {
               this.$dialog = var1;
            }

            public final void invoke() {
               this.$dialog.dismiss();
            }
         }));
         var2.show();
      }

   }

   public final void applyTheme() {
      LinearLayout var1 = this.llTextLayout;
      if (var1 != null) {
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var1, "theme_common_color_translate", (String)null, 0.0F, 6, (Object)null);
      }

      TextView var2 = this.tvCurrentVersion;
      TextView var3 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tvCurrentVersion");
         var3 = null;
      }

      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_label");
      var3 = this.btnUpdate;
      if (var3 != null) {
         ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn_update");
      }

      var3 = this.btnUpdate;
      if (var3 != null) {
         ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var3, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", 40.0F), new Triple(-16842910, "theme_common_color_btn", 40.0F), new Triple(-16842919, "theme_common_color_hint", 40.0F), new Triple(16842910, "theme_common_color_hint", 40.0F)}), false, 2, (Object)null);
      }

      SVGAImageView var4 = this.animationView;
      SVGAImageView var5 = var4;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("animationView");
         var5 = null;
      }

      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_update_ic_desktop_update_version_bg", false, false, 6, (Object)null);
      ProgressBar var6 = this.pbProgressBar;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var6 = null;
      }

      ThemeExpandKt.setViewThemeProgressDrawableColor$default(var6, R.drawable.dialog_progressbar_background_desktop, "theme_common_color_white", "theme_common_color_progress_bar", (String)null, 8, (Object)null);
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

   public final Dialog createUpdateView(Context var1, String var2, String var3, boolean var4, boolean var5, String var6) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var6, "path");
      this.mIsUpdate = var5;
      this.mContext = var1;
      int var7 = R.layout.dialog_with_progress_view;
      Object var9 = null;
      Object var8 = null;
      View var11 = ViewUtilsKt.inflateView(var7, (ViewGroup)null);
      this.parser = new SVGAParser(var1);
      View var17 = var11.findViewById(R.id.tv_title);
      Intrinsics.checkNotNullExpressionValue(var17, "view.findViewById(R.id.tv_title)");
      this.tvCurrentVersion = (TextView)var17;
      var17 = var11.findViewById(R.id.tv_title_number);
      Intrinsics.checkNotNullExpressionValue(var17, "view.findViewById(id.tv_title_number)");
      this.tvTitleNumber = (TextView)var17;
      var17 = var11.findViewById(R.id.pb_progress);
      Intrinsics.checkNotNullExpressionValue(var17, "view.findViewById(id.pb_progress)");
      this.pbProgressBar = (ProgressBar)var17;
      this.llProgressBar = (LinearLayout)var11.findViewById(R.id.ll_progress);
      var17 = var11.findViewById(R.id.iv_animation_bg);
      Intrinsics.checkNotNullExpressionValue(var17, "view.findViewById(id.iv_animation_bg)");
      this.animationView = (SVGAImageView)var17;
      this.llError = (LinearLayout)var11.findViewById(R.id.ll_update_error);
      this.tvCheckNet = (TextView)var11.findViewById(R.id.tv_check_net);
      this.llTextLayout = (LinearLayout)var11.findViewById(R.id.ll_title_content);
      this.btnUpdate = (TextView)var11.findViewById(R.id.btn_update);
      var17 = var11.findViewById(R.id.btn_cancel);
      Intrinsics.checkNotNullExpressionValue(var17, "view.findViewById(id.btn_cancel)");
      this.ivCancel = var17;
      ProgressBar var10 = this.pbProgressBar;
      ProgressBar var19 = var10;
      if (var10 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var19 = null;
      }

      var19.setMax(100);
      var10 = this.pbProgressBar;
      var19 = var10;
      if (var10 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
         var19 = null;
      }

      var19.setProgress(0);
      TextView var21 = this.tvTitleNumber;
      TextView var20 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("tvTitleNumber");
         var20 = null;
      }

      label61: {
         if (var2 != null) {
            StringBuilder var22 = new StringBuilder();
            var22.append('(');
            var22.append(var2);
            var22.append(')');
            var2 = var22.toString();
            if (var2 != null) {
               break label61;
            }
         }

         var2 = "";
      }

      var20.setText((CharSequence)var2);
      TextView var13;
      if (this.mIsUpdate) {
         var20 = this.tvCurrentVersion;
         var13 = var20;
         if (var20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrentVersion");
            var13 = null;
         }

         var13.setText((CharSequence)var3);
         TextView var14 = this.tvCurrentVersion;
         var13 = var14;
         if (var14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrentVersion");
            var13 = null;
         }

         var13.setMovementMethod(ScrollingMovementMethod.getInstance());
      }

      var13 = this.btnUpdate;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
            final VersionUpdateDesktopDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.update();
            }
         })), 0, 0, false, 14, (Object)null);
      }

      View var16 = this.ivCancel;
      if (var16 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
         var16 = null;
      }

      ViewKt.clickDelay$default(var16, (Function1)((Function1)(new Function1<View, Unit>(this) {
         final VersionUpdateDesktopDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(View var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      })), 0, 0, false, 14, (Object)null);
      var13 = this.tvCheckNet;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)((Function1)(new Function1<TextView, Unit>(var1, this) {
            final Context $context;
            final VersionUpdateDesktopDialog this$0;

            {
               this.$context = var1;
               this.this$0 = var2;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (!NetDetectionUtilKt.isFinishUpload()) {
                  UIExtsKt.toast$default(this.$context, R.string.tpLogin_checking_net_tip, 0, 2, (Object)null);
               } else {
                  this.this$0.showNetTestFinishDialog();
                  NetDetectionUtilKt.netDetectionTask(NetworkExtsKt.getDomain("base"), true, (Map)(new HashMap()), (TaskCallBack)(new TaskCallBack() {
                     public void onFailed(Exception var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("登录页测试网络结束， ");
                        String var3;
                        if (var1 != null) {
                           var3 = var1.getMessage();
                        } else {
                           var3 = null;
                        }

                        var2.append(var3);
                        L.e(var2.toString());
                     }

                     public void onFinish(String var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("登录页测试网络结束， ");
                        var2.append(var1);
                        L.e(var2.toString());
                     }

                     public void onGetOSSTokenStatus(Boolean var1) {
                     }

                     public void onUpdated(String var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("登录页测试网络， ");
                        var2.append(var1);
                        L.e(var2.toString());
                     }

                     public void onUploadStatus(Boolean var1) {
                     }
                  }));
               }
            }
         })), 0, 0, false, 14, (Object)null);
      }

      Dialog var18 = new Dialog(var1, R.style.desktop_default_dialog);
      View var12;
      if (var4) {
         var18.setCancelable(false);
         var18.setCanceledOnTouchOutside(false);
         var12 = this.ivCancel;
         if (var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
            var12 = (View)var8;
         }

         var12.setVisibility(8);
      } else {
         var18.setCancelable(false);
         var18.setCanceledOnTouchOutside(false);
         var12 = this.ivCancel;
         if (var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
            var12 = (View)var9;
         }

         var12.setVisibility(0);
      }

      var18.setOnCancelListener(new VersionUpdateDesktopDialog$$ExternalSyntheticLambda0(this));
      var18.setOnDismissListener(new VersionUpdateDesktopDialog$$ExternalSyntheticLambda1(this));
      var18.setContentView(var11);
      Window var15 = var18.getWindow();
      if (var15 != null) {
         var15.getAttributes().width = ScreenUtils.getWidth();
         var15.getAttributes().height = ScreenUtils.getHeight();
         var15.setGravity(17);
      }

      this.updateDialog = var18;
      this.applyTheme();
      return this.updateDialog;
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
         if (var2 != null) {
            var2.show();
         }
      }

   }

   public final void showError() {
      LinearLayout var1 = this.llProgressBar;
      if (var1 != null) {
         UtilExtsKt.todo(var1, (Function0)null.INSTANCE, (Function0)(new Function0<Object>(this) {
            final VersionUpdateDesktopDialog this$0;

            {
               this.this$0 = var1;
            }

            public final Object invoke() {
               LinearLayout var1 = this.this$0.llProgressBar;
               if (var1 != null) {
                  var1.setVisibility(8);
               }

               var1 = this.this$0.llTextLayout;
               if (var1 != null) {
                  var1.setVisibility(0);
               }

               TextView var2 = this.this$0.btnUpdate;
               if (var2 != null) {
                  var2.setVisibility(0);
               }

               var2 = this.this$0.btnUpdate;
               if (var2 != null) {
                  var2.setText((CharSequence)ResourceUtils.getString(R.string.login_version_update_again));
               }

               var1 = this.this$0.llError;
               if (var1 != null) {
                  var1.setVisibility(8);
               }

               this.this$0.progressLength = 0;
               var2 = this.this$0.tvCheckNet;
               if (var2 != null) {
                  ViewKt.visible((View)var2);
               }

               return this.this$0.llProgressBar;
            }
         }));
      }

   }

   public final void showLoadingAnimation() {
      UtilExtsKt.todo(this.btnUpdate, (Function0)null.INSTANCE, (Function0)(new Function0<Unit>(this) {
         final VersionUpdateDesktopDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            TextView var1 = this.this$0.btnUpdate;
            if (var1 != null) {
               var1.setVisibility(8);
            }

            SVGAImageView var2 = this.this$0.animationView;
            SVGAImageView var3 = var2;
            if (var2 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("animationView");
               var3 = null;
            }

            ThemeExpandKt.loadAnimationByFilePath(var3, "dialog_is_udpating.svga");
         }
      }));
   }

   public final void stopLoaingAnimation() {
      UtilExtsKt.todo(this.btnUpdate, (Function0)null.INSTANCE, (Function0)(new Function0<Object>(this) {
         final VersionUpdateDesktopDialog this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke() {
            TextView var1 = this.this$0.btnUpdate;
            if (var1 != null) {
               var1.setVisibility(0);
            }

            SVGAImageView var3 = this.this$0.animationView;
            Object var2 = null;
            SVGAImageView var4 = var3;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("animationView");
               var4 = null;
            }

            var4.clear();
            var3 = this.this$0.animationView;
            var4 = var3;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("animationView");
               var4 = null;
            }

            var4.setImageResource(R.mipmap.ic_desktop_update_version_bg);
            var4 = this.this$0.animationView;
            if (var4 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("animationView");
               var4 = (SVGAImageView)var2;
            }

            return ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_update_ic_desktop_update_version_bg", false, false, 6, (Object)null);
         }
      }));
   }

   public final void update() {
      UtilExtsKt.todo(this.llProgressBar, (Function0)null.INSTANCE, (Function0)(new Function0<Unit>(this) {
         final VersionUpdateDesktopDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            LinearLayout var2 = this.this$0.llProgressBar;
            boolean var1;
            if (var2 != null && var2.getVisibility() == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               var2 = this.this$0.llError;
               if (var2 != null) {
                  var2.setVisibility(8);
               }

               TextView var5 = this.this$0.btnUpdate;
               if (var5 != null) {
                  var5.setVisibility(8);
               }

               var2 = this.this$0.llProgressBar;
               if (var2 != null) {
                  var2.setVisibility(0);
               }

               ProgressBar var4 = this.this$0.pbProgressBar;
               Object var3 = null;
               ProgressBar var6 = var4;
               if (var4 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
                  var6 = null;
               }

               var6.setProgress(this.this$0.progressLength);
               var6 = this.this$0.pbProgressBar;
               if (var6 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("pbProgressBar");
                  var6 = (ProgressBar)var3;
               }

               var6.setVisibility(0);
               VersionUpdateDesktopDialog var7 = this.this$0;
               var7.setProgress(var7.progressLength);
               OnUpdateCheckListener var8 = this.this$0.updateCheckListener;
               if (var8 != null) {
                  var8.update();
               }
            }

         }
      }));
   }
}
