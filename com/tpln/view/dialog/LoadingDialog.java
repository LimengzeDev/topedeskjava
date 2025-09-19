package com.tpln.view.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogLoadingLayoutBinding;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.theme.ThemeExpandKt;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000223B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nB5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\fJ\b\u0010\u001f\u001a\u00020\tH\u0002J\b\u0010\u0007\u001a\u00020\tH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\b\u0010#\u001a\u00020\tH\u0016J\u0012\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\tH\u0016J;\u0010(\u001a\u00020\t2\n\b\u0001\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u000eH\u0016J\u000e\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u000201R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u001e¨\u00064"},
   d2 = {"Lcom/tpln/view/dialog/LoadingDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogLoadingLayoutBinding;", "context", "Landroid/content/Context;", "showLoadingIcon", "", "dismiss", "Lkotlin/Function0;", "", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "pluginContext", "(Landroid/content/Context;Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "autoLoading", "", "getAutoLoading", "()Z", "setAutoLoading", "(Z)V", "isFitSystemWindow", "setFitSystemWindow", "mLottieView", "Ljava/lang/ref/SoftReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "value", "showLoading", "getShowLoading", "()Ljava/lang/Integer;", "setShowLoading", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "checkLottieAlive", "getLayoutId", "initView", "binding", "initWidthHeight", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "setDialogInfo", "loadingStrId", "loadingResId", "widthDimensId", "heightDimensId", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setTransparentBackground", "updateLoadingStr", "loadingStr", "", "DialogCancleListener", "DialogDismissListener", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class LoadingDialog extends BaseDialog<DialogLoadingLayoutBinding> {
   private boolean autoLoading;
   private Function0<Unit> dismiss;
   private boolean isFitSystemWindow;
   private SoftReference<LottieAnimationView> mLottieView;
   private Context pluginContext;
   private Integer showLoading;
   private Integer showLoadingIcon;

   public LoadingDialog(Context var1, Context var2, Integer var3, Function0<Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var4, "dismiss");
      super(var1, var2);
      this.pluginContext = var2;
      this.showLoadingIcon = var3;
      this.dismiss = var4;
   }

   // $FF: synthetic method
   public LoadingDialog(Context var1, Context var2, Integer var3, Function0 var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3, var4);
   }

   public LoadingDialog(Context var1, Integer var2, Function0<Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var3, "dismiss");
      super(var1);
      this.showLoadingIcon = var2;
      this.dismiss = var3;
   }

   // $FF: synthetic method
   public LoadingDialog(Context var1, Integer var2, Function0 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2, var3);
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

         var1 = new SoftReference(((DialogLoadingLayoutBinding)this.getBinding()).loadLottie);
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

   public final boolean getAutoLoading() {
      return this.autoLoading;
   }

   public int getLayoutId() {
      return R.layout.dialog_loading_layout;
   }

   public final Integer getShowLoading() {
      return this.showLoading;
   }

   public void initView(DialogLoadingLayoutBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      if (this.isFitSystemWindow) {
         Window var3 = this.getWindow();
         if (var3 != null) {
            var3.addFlags(67108864);
         }

         var3 = this.getWindow();
         if (var3 != null) {
            var3.addFlags(134217728);
         }

         var3 = this.getWindow();
         WindowManager.LayoutParams var7;
         if (var3 != null) {
            var7 = var3.getAttributes();
         } else {
            var7 = null;
         }

         if (var7 != null) {
            var7.systemUiVisibility = 4871;
         }

         Window var4 = this.getWindow();
         if (var4 != null) {
            var4.setAttributes(var7);
         }
      }

      Integer var10 = this.showLoadingIcon;
      int var2;
      ImageView var6;
      if (var10 != null) {
         Number var11 = (Number)var10;
         var2 = var11.intValue();
         ImageView var8 = var1.loadIv;
         Intrinsics.checkNotNullExpressionValue(var8, "binding.loadIv");
         ((View)var8).setVisibility(0);
         var6 = var1.loadIv;
         Intrinsics.checkNotNullExpressionValue(var6, "binding.loadIv");
         ImageViewKt.showGifImage(var6, var2);
         var11.intValue();
      } else {
         LoadingDialog var12 = (LoadingDialog)this;
         ImageView var13;
         LottieAnimationView var14;
         if (!TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieLoading()) && !TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieAnimation())) {
            this.mLottieView = new SoftReference(var1.loadLottie);
            var13 = var1.loadIv;
            Intrinsics.checkNotNullExpressionValue(var13, "binding.loadIv");
            ((View)var13).setVisibility(8);
            SoftReference var16 = this.mLottieView;
            if (var16 != null) {
               var14 = (LottieAnimationView)var16.get();
            } else {
               var14 = null;
            }

            if (var14 != null) {
               Intrinsics.checkNotNullExpressionValue(var14, "get()");
               ((View)var14).setVisibility(0);
            }

            var16 = this.mLottieView;
            if (var16 != null) {
               var14 = (LottieAnimationView)var16.get();
               if (var14 != null) {
                  Intrinsics.checkNotNullExpressionValue(var14, "get()");
                  ThemeExpandKt.setCustomImageAndAnimationDelegate(var14, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
               }
            }

            if (this.autoLoading) {
               var16 = this.mLottieView;
               if (var16 != null) {
                  var14 = (LottieAnimationView)var16.get();
                  if (var14 != null) {
                     var14.playAnimation();
                  }
               }

               this.autoLoading = false;
            }

            if (AppManagerKt.getCustomLoadingBackgroundDrawable() != null) {
               var1.dialogView.setBackground(AppManagerKt.getCustomLoadingBackgroundDrawable());
            } else if (!TextUtils.isEmpty((CharSequence)AppManagerKt.getCustomBg())) {
               Context var17 = this.pluginContext;
               if (var17 != null) {
                  Intrinsics.checkNotNull(var17);
                  Resources var5 = var17.getResources();
                  StringBuilder var9 = new StringBuilder();
                  var17 = this.pluginContext;
                  Intrinsics.checkNotNull(var17);
                  var9.append(RePlugin.fetchPluginNameByClassLoader(var17.getClassLoader()));
                  var9.append(":drawable/");
                  var9.append(AppManagerKt.getCustomBg());
                  var2 = var5.getIdentifier(var9.toString(), (String)null, (String)null);
               } else {
                  var2 = this.getContext().getResources().getIdentifier(AppManagerKt.getCustomBg(), "drawable", this.getContext().getPackageName());
               }

               var1.dialogView.setBackgroundResource(var2);
            }

            if (AppManagerKt.getCustomTextColor() != 0) {
               var1.loadingTv.setTextColor(AppManagerKt.getCustomTextColor());
            }
         } else {
            var13 = var1.loadIv;
            Intrinsics.checkNotNullExpressionValue(var13, "binding.loadIv");
            ((View)var13).setVisibility(0);
            var14 = var1.loadLottie;
            Intrinsics.checkNotNullExpressionValue(var14, "binding.loadLottie");
            ((View)var14).setVisibility(8);
            String var15 = AppManagerKt.getMetaDataByString("default_loading");
            if (TextUtils.isEmpty((CharSequence)var15)) {
               var6 = var1.loadIv;
               Intrinsics.checkNotNullExpressionValue(var6, "binding.loadIv");
               ImageViewKt.showGifImage(var6, R.drawable.loading);
            } else {
               var6 = var1.loadIv;
               Intrinsics.checkNotNullExpressionValue(var6, "binding.loadIv");
               ImageViewKt.showGifImage(var6, this.getContext().getResources().getIdentifier(var15, "drawable", this.getContext().getPackageName()));
            }
         }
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
      LottieAnimationView var6 = null;
      SoftReference var4 = null;
      BaseDialog var9;
      ViewGroup.LayoutParams var10;
      RelativeLayout.LayoutParams var11;
      if (var1 == 2 && Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)false)) {
         SoftReference var5 = this.mLottieView;
         var6 = var4;
         if (var5 != null) {
            var6 = (LottieAnimationView)var5.get();
         }

         if (var6 != null) {
            var6.setScale(0.55F);
         }

         ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv.setTextSize(10.0F);
         var9 = (BaseDialog)this;
         Integer var7 = ResourceUtils.getDimens(R.dimen.dp_100);
         Intrinsics.checkNotNull(var7);
         DialogKt.setWidthValue(var9, var7);
         var7 = ResourceUtils.getDimens(R.dimen.dp_200);
         Intrinsics.checkNotNull(var7);
         DialogKt.setHeightValue(var9, var7);
         var10 = ((DialogLoadingLayoutBinding)this.getBinding()).dialogView.getLayoutParams();
         Objects.requireNonNull(var10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var11 = (RelativeLayout.LayoutParams)var10;
         var7 = ResourceUtils.getDimens(R.dimen.dp_100);
         Intrinsics.checkNotNull(var7);
         var11.width = var7;
         var7 = ResourceUtils.getDimens(R.dimen.dp_108);
         Intrinsics.checkNotNull(var7);
         var11.height = var7;
         var11.setMargins(0, 0, 0, 0);
         ((DialogLoadingLayoutBinding)this.getBinding()).dialogView.setLayoutParams((ViewGroup.LayoutParams)var11);
      } else {
         var4 = this.mLottieView;
         if (var4 != null) {
            var6 = (LottieAnimationView)var4.get();
         }

         if (var6 != null) {
            var6.setScale(0.9F);
         }

         ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv.setTextSize(18.0F);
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
         var10 = ((DialogLoadingLayoutBinding)this.getBinding()).dialogView.getLayoutParams();
         Objects.requireNonNull(var10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
         var11 = (RelativeLayout.LayoutParams)var10;
         var11.width = var1;
         var11.height = -2;
         var11.setMargins(0, 0, 0, 0);
         ((DialogLoadingLayoutBinding)this.getBinding()).dialogView.setLayoutParams((ViewGroup.LayoutParams)var11);
      }

   }

   public final boolean isFitSystemWindow() {
      return this.isFitSystemWindow;
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setOnCancelListener((DialogInterface.OnCancelListener)(new DialogCancleListener(this.dismiss)));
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
      label91: {
         Exception var10000;
         label93: {
            SoftReference var1;
            boolean var10001;
            try {
               var1 = this.mLottieView;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label93;
            }

            LottieAnimationView var13;
            if (var1 != null) {
               try {
                  var13 = (LottieAnimationView)var1.get();
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label93;
               }

               if (var13 != null) {
                  try {
                     var13.cancelAnimation();
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label93;
                  }
               }
            }

            try {
               var1 = this.mLottieView;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label93;
            }

            Animation var14;
            label76: {
               if (var1 != null) {
                  try {
                     var13 = (LottieAnimationView)var1.get();
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label93;
                  }

                  if (var13 != null) {
                     try {
                        var14 = var13.getAnimation();
                        break label76;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label93;
                     }
                  }
               }

               var14 = null;
            }

            if (var14 != null) {
               try {
                  var1 = this.mLottieView;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label93;
               }

               if (var1 != null) {
                  try {
                     var13 = (LottieAnimationView)var1.get();
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label93;
                  }

                  if (var13 != null) {
                     try {
                        var13.clearAnimation();
                     } catch (Exception var4) {
                        var10000 = var4;
                        var10001 = false;
                        break label93;
                     }
                  }
               }
            }

            try {
               var1 = this.mLottieView;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label93;
            }

            if (var1 == null) {
               break label91;
            }

            try {
               var1.clear();
               break label91;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var15 = var10000;
         var15.printStackTrace();
      }

      super.onDetachedFromWindow();
   }

   public final void setAutoLoading(boolean var1) {
      this.autoLoading = var1;
   }

   public final void setDialogInfo(Integer var1, Integer var2, Integer var3, Integer var4) {
      Context var6 = this.pluginContext;
      if (var6 == null) {
         var6 = this.getContext();
      }

      Object var7 = null;
      int var5;
      TextView var9;
      Unit var12;
      if (var1 != null) {
         TextView var8;
         String var11;
         label39: {
            var5 = ((Number)var1).intValue();
            var9 = ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv;
            Intrinsics.checkNotNullExpressionValue(var9, "binding.loadingTv");
            ((View)var9).setVisibility(0);
            var8 = ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv;
            if (var6 != null) {
               Resources var10 = var6.getResources();
               if (var10 != null) {
                  var11 = var10.getString(var5);
                  break label39;
               }
            }

            var11 = null;
         }

         var8.setText((CharSequence)var11);
         var12 = Unit.INSTANCE;
      } else {
         var12 = null;
      }

      LoadingDialog var13;
      if (var12 == null) {
         var13 = (LoadingDialog)this;
         var9 = ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv;
         Intrinsics.checkNotNullExpressionValue(var9, "binding.loadingTv");
         ((View)var9).setVisibility(8);
      }

      var12 = (Unit)var7;
      ImageView var14;
      if (var2 != null) {
         var5 = ((Number)var2).intValue();
         var14 = ((DialogLoadingLayoutBinding)this.getBinding()).loadIv;
         Intrinsics.checkNotNullExpressionValue(var14, "binding.loadIv");
         ((View)var14).setVisibility(0);
         var14 = ((DialogLoadingLayoutBinding)this.getBinding()).loadIv;
         Intrinsics.checkNotNullExpressionValue(var14, "binding.loadIv");
         ImageViewKt.showGifImage(var14, var5);
         var12 = Unit.INSTANCE;
      }

      if (var12 == null) {
         var13 = (LoadingDialog)this;
         var14 = ((DialogLoadingLayoutBinding)this.getBinding()).loadIv;
         Intrinsics.checkNotNullExpressionValue(var14, "binding.loadIv");
         ((View)var14).setVisibility(8);
      }

      BaseDialog var15;
      if (var3 != null) {
         var5 = ((Number)var3).intValue();
         var15 = (BaseDialog)this;
         var2 = ResourceUtils.getDimens(var5);
         Intrinsics.checkNotNull(var2);
         DialogKt.setWidthValue(var15, var2);
      }

      if (var4 != null) {
         var5 = ((Number)var4).intValue();
         var15 = (BaseDialog)this;
         var2 = ResourceUtils.getDimens(var5);
         Intrinsics.checkNotNull(var2);
         DialogKt.setHeightValue(var15, var2);
      }

      this.show();
   }

   public final void setFitSystemWindow(boolean var1) {
      this.isFitSystemWindow = var1;
   }

   public final void setShowLoading(Integer var1) {
      if (!this.isShowing()) {
         BaseDialog var4 = (BaseDialog)this;
         if (!DialogKt.checkActivityIsDestroyed(var4)) {
            Window var3;
            if (this.isFitSystemWindow) {
               var3 = this.getWindow();
               if (var3 != null) {
                  var3.addFlags(8);
               }
            }

            this.showLoading = var1;
            var3 = null;
            LoadingDialog var6;
            if (var1 != null) {
               Number var5 = (Number)var1;
               int var2 = var5.intValue();
               var1 = this.showLoading;
               if (var1 != null && var1 == -1) {
                  ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv.setVisibility(8);
               } else {
                  ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv.setVisibility(0);
                  ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv.setText((CharSequence)ResourceUtils.getString(var2));
               }

               var5.intValue();
            } else {
               var6 = (LoadingDialog)this;
               Context var7 = this.pluginContext;
               if (var7 == null) {
                  var7 = this.getContext();
               }

               String var9;
               TextView var13;
               label58: {
                  var13 = ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv;
                  if (var7 != null) {
                     Resources var8 = var7.getResources();
                     if (var8 != null) {
                        var9 = var8.getString(R.string.custom_loading);
                        break label58;
                     }
                  }

                  var9 = null;
               }

               var13.setText((CharSequence)var9);
            }

            if (!DialogKt.checkActivityIsDestroyed(var4)) {
               this.show();
            }

            this.checkLottieAlive();
            SoftReference var10 = this.mLottieView;
            Unit var11 = var3;
            if (var10 != null) {
               LottieAnimationView var12 = (LottieAnimationView)var10.get();
               var11 = var3;
               if (var12 != null) {
                  if (!var12.isAnimating()) {
                     var12.playAnimation();
                  }

                  var11 = Unit.INSTANCE;
               }
            }

            if (var11 == null) {
               var6 = (LoadingDialog)this;
               this.autoLoading = true;
            }

            if (this.isFitSystemWindow) {
               Window var14 = this.getWindow();
               if (var14 != null) {
                  var14.clearFlags(8);
               }
            }

         }
      }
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

   public final void updateLoadingStr(String var1) {
      Intrinsics.checkNotNullParameter(var1, "loadingStr");
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         TextView var4 = ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv;
         boolean var3 = false;
         var4.setVisibility(0);
         ((DialogLoadingLayoutBinding)this.getBinding()).loadingTv.setText((CharSequence)var1);
         this.checkLottieAlive();
         SoftReference var5 = this.mLottieView;
         boolean var2 = var3;
         LottieAnimationView var6;
         if (var5 != null) {
            var6 = (LottieAnimationView)var5.get();
            var2 = var3;
            if (var6 != null) {
               var2 = var3;
               if (!var6.isAnimating()) {
                  var2 = true;
               }
            }
         }

         if (var2) {
            var5 = this.mLottieView;
            if (var5 != null) {
               var6 = (LottieAnimationView)var5.get();
               if (var6 != null) {
                  var6.playAnimation();
               }
            }
         }

      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/tpln/view/dialog/LoadingDialog$DialogCancleListener;", "Landroid/content/DialogInterface$OnCancelListener;", "dismiss", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "dismissBlock", "Ljava/lang/ref/WeakReference;", "onCancel", "dialog", "Landroid/content/DialogInterface;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DialogCancleListener implements DialogInterface.OnCancelListener {
      private final WeakReference<Function0<Unit>> dismissBlock;

      public DialogCancleListener(Function0<Unit> var1) {
         Intrinsics.checkNotNullParameter(var1, "dismiss");
         super();
         this.dismissBlock = new WeakReference(var1);
      }

      public void onCancel(DialogInterface var1) {
         Intrinsics.checkNotNullParameter(var1, "dialog");
         Function0 var2 = (Function0)this.dismissBlock.get();
         if (var2 != null) {
            var2.invoke();
         }

      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/tpln/view/dialog/LoadingDialog$DialogDismissListener;", "Landroid/content/DialogInterface$OnDismissListener;", "dismiss", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "dismissBlock", "Ljava/lang/ref/WeakReference;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DialogDismissListener implements DialogInterface.OnDismissListener {
      private final WeakReference<Function0<Unit>> dismissBlock;

      public DialogDismissListener(Function0<Unit> var1) {
         Intrinsics.checkNotNullParameter(var1, "dismiss");
         super();
         this.dismissBlock = new WeakReference(var1);
      }

      public void onDismiss(DialogInterface var1) {
         Intrinsics.checkNotNullParameter(var1, "dialog");
         Function0 var2 = (Function0)this.dismissBlock.get();
         if (var2 != null) {
            var2.invoke();
         }

      }
   }
}
