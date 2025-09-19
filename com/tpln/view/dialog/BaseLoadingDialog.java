package com.tpln.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.R;
import com.tpln.view.databinding.CommonLoadingDialogBinding;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.theme.ThemeExpandKt;
import java.lang.ref.SoftReference;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\u000e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000eJ\b\u0010 \u001a\u00020\fH\u0016J\u001a\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\fH\u0007J\u0010\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010#R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"},
   d2 = {"Lcom/tpln/view/dialog/BaseLoadingDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/CommonLoadingDialogBinding;", "context", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "pluginContext", "Landroid/content/Context;", "(Landroid/app/Activity;Landroid/content/Context;)V", "HANDLER", "Landroid/os/Handler;", "autoLoading", "", "delayTime", "", "mLottieView", "Ljava/lang/ref/SoftReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "checkLottieAlive", "", "dismiss", "getLayoutId", "", "initView", "binding", "initWidthHeight", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "setDelayTime", "delayed", "setTransparentBackground", "show", "s", "", "isCancelDialog", "updateText", "text", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseLoadingDialog extends BaseDialog<CommonLoadingDialogBinding> {
   private final Handler HANDLER;
   private boolean autoLoading;
   private long delayTime;
   private SoftReference<LottieAnimationView> mLottieView;

   // $FF: synthetic method
   public static void $r8$lambda$Acz91AyYLjNi3Mzgr_3PAthOqMo(BaseLoadingDialog var0) {
      show$lambda-4(var0);
   }

   public BaseLoadingDialog(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super((Context)var1);
      this.HANDLER = new Handler(Looper.getMainLooper());
      this.delayTime = 3000L;
   }

   public BaseLoadingDialog(Activity var1, Context var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super((Context)var1, var2);
      this.HANDLER = new Handler(Looper.getMainLooper());
      this.delayTime = 3000L;
   }

   // $FF: synthetic method
   public BaseLoadingDialog(Activity var1, Context var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private final void checkLottieAlive() {
      if (!TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieLoading()) && !TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieAnimation())) {
         SoftReference var1 = this.mLottieView;
         LottieAnimationView var2;
         if (var1 != null) {
            if (var1 != null) {
               var2 = (LottieAnimationView)var1.get();
            } else {
               var2 = null;
            }

            if (var2 != null) {
               return;
            }
         }

         var1 = new SoftReference(((CommonLoadingDialogBinding)this.getBinding()).lottieBaseLoading);
         this.mLottieView = var1;
         var2 = (LottieAnimationView)var1.get();
         if (var2 != null) {
            ((View)var2).setVisibility(0);
         }

         var1 = this.mLottieView;
         if (var1 != null) {
            var2 = (LottieAnimationView)var1.get();
            if (var2 != null) {
               ThemeExpandKt.setCustomImageAndAnimationDelegate(var2, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
            }
         }
      }

   }

   // $FF: synthetic method
   public static void show$default(BaseLoadingDialog var0, String var1, boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.show(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
      }
   }

   private static final void show$lambda_4/* $FF was: show$lambda-4*/(BaseLoadingDialog var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.dismiss();
   }

   public void dismiss() {
      Exception var10000;
      label102: {
         SoftReference var1;
         boolean var10001;
         try {
            var1 = this.mLottieView;
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label102;
         }

         LottieAnimationView var15;
         if (var1 != null) {
            try {
               var15 = (LottieAnimationView)var1.get();
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label102;
            }

            if (var15 != null) {
               try {
                  var15.cancelAnimation();
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label102;
               }
            }
         }

         try {
            var1 = this.mLottieView;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label102;
         }

         Animation var16;
         label94: {
            if (var1 != null) {
               try {
                  var15 = (LottieAnimationView)var1.get();
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label102;
               }

               if (var15 != null) {
                  try {
                     var16 = var15.getAnimation();
                     break label94;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label102;
                  }
               }
            }

            var16 = null;
         }

         if (var16 != null) {
            try {
               var1 = this.mLottieView;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label102;
            }

            if (var1 != null) {
               try {
                  var15 = (LottieAnimationView)var1.get();
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label102;
               }

               if (var15 != null) {
                  try {
                     var15.clearAnimation();
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label102;
                  }
               }
            }
         }

         try {
            var1 = this.mLottieView;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label102;
         }

         if (var1 != null) {
            try {
               var1.clear();
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label102;
            }
         }

         try {
            this.HANDLER.removeCallbacksAndMessages((Object)null);
            if (DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
               return;
            }
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label102;
         }

         try {
            super.dismiss();
            return;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var17 = var10000;
      var17.printStackTrace();
   }

   public int getLayoutId() {
      return R.layout.common_loading_dialog;
   }

   public void initView(CommonLoadingDialogBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      if (AppManagerKt.getCustomLoadingBackgroundDrawable() != null) {
         var1.dialogView.setBackground(AppManagerKt.getCustomLoadingBackgroundDrawable());
      } else if (!TextUtils.isEmpty((CharSequence)AppManagerKt.getCustomBg())) {
         int var2 = this.getContext().getResources().getIdentifier(AppManagerKt.getCustomBg(), "drawable", this.getContext().getPackageName());
         var1.dialogView.setBackgroundResource(var2);
      }

      if (AppManagerKt.getCustomTextColor() != 0) {
         var1.tipTextView.setTextColor(AppManagerKt.getCustomTextColor());
      }

      SoftReference var3 = new SoftReference(var1.lottieBaseLoading);
      this.mLottieView = var3;
      LottieAnimationView var4 = (LottieAnimationView)var3.get();
      if (var4 != null) {
         ThemeExpandKt.setCustomImageAndAnimationDelegate(var4, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
      }

      if (this.autoLoading) {
         var3 = this.mLottieView;
         if (var3 != null) {
            var4 = (LottieAnimationView)var3.get();
            if (var4 != null) {
               var4.playAnimation();
            }
         }

         this.autoLoading = false;
      }

   }

   public void initWidthHeight() {
      Context var3;
      if (Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)true)) {
         var3 = RePlugin.getHostContext();
      } else {
         var3 = this.getContext();
      }

      int var1 = var3.getResources().getConfiguration().orientation;
      SoftReference var4 = null;
      LottieAnimationView var6 = null;
      BaseDialog var9;
      ViewGroup.LayoutParams var10;
      RelativeLayout.LayoutParams var11;
      if (var1 == 2 && Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)false)) {
         var4 = this.mLottieView;
         if (var4 != null) {
            var6 = (LottieAnimationView)var4.get();
         }

         if (var6 != null) {
            var6.setScale(0.55F);
         }

         ((CommonLoadingDialogBinding)this.getBinding()).tipTextView.setTextSize(10.0F);
         var9 = (BaseDialog)this;
         Integer var7 = ResourceUtils.getDimens(R.dimen.dp_100);
         Intrinsics.checkNotNull(var7);
         DialogKt.setWidthValue(var9, var7);
         var7 = ResourceUtils.getDimens(R.dimen.dp_200);
         Intrinsics.checkNotNull(var7);
         DialogKt.setHeightValue(var9, var7);
         var10 = ((CommonLoadingDialogBinding)this.getBinding()).dialogView.getLayoutParams();
         Objects.requireNonNull(var10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var11 = (RelativeLayout.LayoutParams)var10;
         var7 = ResourceUtils.getDimens(R.dimen.dp_100);
         Intrinsics.checkNotNull(var7);
         var11.width = var7;
         var7 = ResourceUtils.getDimens(R.dimen.dp_108);
         Intrinsics.checkNotNull(var7);
         var11.height = var7;
         var11.setMargins(0, 0, 0, 0);
         ((CommonLoadingDialogBinding)this.getBinding()).dialogView.setLayoutParams((ViewGroup.LayoutParams)var11);
      } else {
         SoftReference var5 = this.mLottieView;
         var6 = var4;
         if (var5 != null) {
            var6 = (LottieAnimationView)var5.get();
         }

         if (var6 != null) {
            var6.setScale(0.9F);
         }

         ((CommonLoadingDialogBinding)this.getBinding()).tipTextView.setTextSize(18.0F);
         Integer var8;
         if (AppManagerKt.getCustomLoadingWidth() != 0) {
            var1 = ScreenUtils.dp2px((float)AppManagerKt.getCustomLoadingWidth());
         } else {
            var8 = ResourceUtils.getDimens(R.dimen.dp_180);
            Intrinsics.checkNotNull(var8);
            var1 = var8;
         }

         int var2;
         if (AppManagerKt.getCustomLoadingHeight() != 0) {
            var2 = ScreenUtils.dp2px((float)AppManagerKt.getCustomLoadingHeight());
         } else {
            var8 = ResourceUtils.getDimens(R.dimen.dp_300);
            Intrinsics.checkNotNull(var8);
            var2 = var8;
         }

         var9 = (BaseDialog)this;
         DialogKt.setWidthValue(var9, var1);
         DialogKt.setHeightValue(var9, var2);
         var10 = ((CommonLoadingDialogBinding)this.getBinding()).dialogView.getLayoutParams();
         Objects.requireNonNull(var10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var11 = (RelativeLayout.LayoutParams)var10;
         var11.width = var1;
         var11.height = -2;
         var11.setMargins(0, 0, 0, 0);
         ((CommonLoadingDialogBinding)this.getBinding()).dialogView.setLayoutParams((ViewGroup.LayoutParams)var11);
      }

      this.setCanceledOnTouchOutside(false);
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      if (this.setTransparentBackground()) {
         Window var2 = this.getWindow();
         if (var2 != null) {
            var2.setDimAmount(0.0F);
         }

         var2 = this.getWindow();
         if (var2 != null) {
            var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
         }

         var2 = this.getWindow();
         if (var2 != null) {
            var2.setGravity(17);
         }
      }

   }

   public void onDetachedFromWindow() {
      label96: {
         Exception var10000;
         label98: {
            SoftReference var1;
            boolean var10001;
            try {
               var1 = this.mLottieView;
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label98;
            }

            LottieAnimationView var14;
            if (var1 != null) {
               try {
                  var14 = (LottieAnimationView)var1.get();
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label98;
               }

               if (var14 != null) {
                  try {
                     var14.cancelAnimation();
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label98;
                  }
               }
            }

            try {
               var1 = this.mLottieView;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label98;
            }

            Animation var15;
            label81: {
               if (var1 != null) {
                  try {
                     var14 = (LottieAnimationView)var1.get();
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label98;
                  }

                  if (var14 != null) {
                     try {
                        var15 = var14.getAnimation();
                        break label81;
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label98;
                     }
                  }
               }

               var15 = null;
            }

            if (var15 != null) {
               try {
                  var1 = this.mLottieView;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label98;
               }

               if (var1 != null) {
                  try {
                     var14 = (LottieAnimationView)var1.get();
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label98;
                  }

                  if (var14 != null) {
                     try {
                        var14.clearAnimation();
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label98;
                     }
                  }
               }
            }

            try {
               var1 = this.mLottieView;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label98;
            }

            if (var1 != null) {
               try {
                  var1.clear();
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label98;
               }
            }

            try {
               this.HANDLER.removeCallbacksAndMessages((Object)null);
               break label96;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var16 = var10000;
         var16.printStackTrace();
      }

      super.onDetachedFromWindow();
   }

   public final void setDelayTime(long var1) {
      this.delayTime = var1;
   }

   public boolean setTransparentBackground() {
      boolean var1;
      if (!AppManagerKt.isIEnglish() && !AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchChannel()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final void show(String var1) {
      Intrinsics.checkNotNullParameter(var1, "s");
      show$default(this, var1, false, 2, (Object)null);
   }

   public final void show(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "s");
      BaseDialog var6 = (BaseDialog)this;
      if (!DialogKt.checkActivityIsDestroyed(var6)) {
         boolean var3 = this.isShowing();
         SoftReference var4 = null;
         CharSequence var5 = null;
         Unit var7;
         BaseLoadingDialog var8;
         if (var3) {
            this.updateText(var1);
            this.checkLottieAlive();
            var4 = this.mLottieView;
            var7 = var5;
            if (var4 != null) {
               LottieAnimationView var10 = (LottieAnimationView)var4.get();
               var7 = var5;
               if (var10 != null) {
                  if (!var10.isAnimating()) {
                     var10.playAnimation();
                  }

                  var7 = Unit.INSTANCE;
               }
            }

            if (var7 == null) {
               var8 = (BaseLoadingDialog)this;
               this.autoLoading = true;
            }
         } else {
            var5 = (CharSequence)var1;
            TextView var9;
            if (!TextUtils.isEmpty(var5)) {
               var9 = ((CommonLoadingDialogBinding)this.getBinding()).tipTextView;
               Intrinsics.checkNotNullExpressionValue(var9, "binding.tipTextView");
               ((View)var9).setVisibility(0);
               ((CommonLoadingDialogBinding)this.getBinding()).tipTextView.setText(var5);
               this.checkLottieAlive();
               SoftReference var11 = this.mLottieView;
               var7 = var4;
               if (var11 != null) {
                  LottieAnimationView var12 = (LottieAnimationView)var11.get();
                  var7 = var4;
                  if (var12 != null) {
                     var12.playAnimation();
                     var7 = Unit.INSTANCE;
                  }
               }

               if (var7 == null) {
                  var8 = (BaseLoadingDialog)this;
                  this.autoLoading = true;
               }
            } else {
               var9 = ((CommonLoadingDialogBinding)this.getBinding()).tipTextView;
               Intrinsics.checkNotNullExpressionValue(var9, "binding.tipTextView");
               ((View)var9).setVisibility(4);
            }

            if (!DialogKt.checkActivityIsDestroyed(var6)) {
               this.show();
            }
         }

         if (var2) {
            this.HANDLER.postDelayed(new BaseLoadingDialog$$ExternalSyntheticLambda0(this), this.delayTime);
         }

      }
   }

   public final void updateText(String var1) {
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         ((CommonLoadingDialogBinding)this.getBinding()).tipTextView.setText((CharSequence)var1);
         this.checkLottieAlive();
         SoftReference var4 = this.mLottieView;
         boolean var3 = false;
         boolean var2 = var3;
         LottieAnimationView var5;
         if (var4 != null) {
            var5 = (LottieAnimationView)var4.get();
            var2 = var3;
            if (var5 != null) {
               var2 = var3;
               if (!var5.isAnimating()) {
                  var2 = true;
               }
            }
         }

         if (var2) {
            var4 = this.mLottieView;
            if (var4 != null) {
               var5 = (LottieAnimationView)var4.get();
               if (var5 != null) {
                  var5.playAnimation();
               }
            }
         }

      }
   }
}
