package com.tpln.core.base.widget.state;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieImageAsset;
import com.qihoo360.replugin.RePlugin;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.R;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0004?@ABB%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB-\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u000eH\u0016J\b\u0010'\u001a\u00020\"H\u0014J\u0010\u0010(\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010)\u001a\u00020\"JG\u0010*\u001a\u00020\"2\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010,\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u001f2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\"01H\u0007¢\u0006\u0002\u00102J#\u0010*\u001a\u00020\"2\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\b2\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u00103J\u0018\u00104\u001a\u00020\"2\u0006\u0010+\u001a\u00020\b2\b\b\u0002\u00105\u001a\u00020\bJ\u001d\u00104\u001a\u00020\"2\u0006\u0010+\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u00106J@\u00104\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010\u001f2\b\b\u0003\u00105\u001a\u00020\b2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u001f2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\"01H\u0007J!\u00108\u001a\u00020\"2\n\b\u0001\u00108\u001a\u0004\u0018\u00010\b2\b\b\u0003\u00109\u001a\u00020\b¢\u0006\u0002\u0010:J!\u00108\u001a\u00020\"2\n\b\u0001\u00108\u001a\u0004\u0018\u00010\b2\b\u00109\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u00103J\u001a\u00108\u001a\u00020\"2\b\u0010;\u001a\u0004\u0018\u00010\u001f2\b\b\u0003\u00109\u001a\u00020\bJ\u001c\u0010<\u001a\u00020\"*\u00020\u001a2\u0006\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001fH\u0002R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"},
   d2 = {"Lcom/tpln/core/base/widget/state/StatusView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mEmptyLayoutId", "mEmptyView", "Landroid/view/View;", "mErrorLayoutId", "mErrorView", "mErrorViewCreatedListener", "Lcom/tpln/core/base/widget/state/StatusView$OnViewCreatedListener;", "mLayoutInflater", "Landroid/view/LayoutInflater;", "mLoadingLayoutId", "mLoadingView", "mLoadingViewCreatedListener", "mLottieView", "Ljava/lang/ref/SoftReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "mOnRetryListener", "Lcom/tpln/core/base/widget/state/StatusView$OnRetryListener;", "mState", "checkLanguageResourcePath", "", "filePath", "inflateView", "", "typedArray", "Landroid/content/res/TypedArray;", "onClick", "v", "onDetachedFromWindow", "setOnRetryListener", "showContent", "showEmpty", "tips", "drawable", "showButton", "", "showButtonText", "todo", "Lkotlin/Function0;", "(Ljava/lang/Integer;IZLjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showError", "errorIcon", "(ILjava/lang/Integer;)V", "retry", "showLoading", "loadingIcon", "(Ljava/lang/Integer;I)V", "loadingStr", "setCustomImageAndAnimationDelegate", "lottieName", "imagePath", "Companion", "CustomImageAssetDelegate", "OnRetryListener", "OnViewCreatedListener", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class StatusView extends RelativeLayout implements View.OnClickListener {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int STATE_EMPTY = 3;
   public static final int STATE_ERROR = 2;
   public static final int STATE_FINISH = 4;
   public static final int STATE_LOADING = 1;
   public static final int STATE_NONE = 0;
   private int mEmptyLayoutId;
   private View mEmptyView;
   private int mErrorLayoutId;
   private View mErrorView;
   private final OnViewCreatedListener mErrorViewCreatedListener;
   private LayoutInflater mLayoutInflater;
   private int mLoadingLayoutId;
   private View mLoadingView;
   private final OnViewCreatedListener mLoadingViewCreatedListener;
   private SoftReference<LottieAnimationView> mLottieView;
   private OnRetryListener mOnRetryListener;
   private int mState;

   public StatusView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public StatusView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public StatusView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, var2, var3);
      this.mErrorViewCreatedListener = (OnViewCreatedListener)(new OnViewCreatedListener(this) {
         final StatusView this$0;

         {
            this.this$0 = var1;
         }

         public void onViewCreated(View var1) {
            Intrinsics.checkNotNullParameter(var1, "view");
            StatusView var2 = this.this$0;
            var2.setOnClickListener((View.OnClickListener)var2);
         }
      });
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.StatusView, var3, 0);
      Intrinsics.checkNotNullExpressionValue(var4, "context.obtainStyledAttr…tusView, defStyleAttr, 0)");
      this.inflateView(var1, var4);
   }

   public StatusView(Context var1, AttributeSet var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1, var2, var3, var4);
      this.mErrorViewCreatedListener = (OnViewCreatedListener)(new OnViewCreatedListener(this) {
         final StatusView this$0;

         {
            this.this$0 = var1;
         }

         public void onViewCreated(View var1) {
            Intrinsics.checkNotNullParameter(var1, "view");
            StatusView var2 = this.this$0;
            var2.setOnClickListener((View.OnClickListener)var2);
         }
      });
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.StatusView, var3, var4);
      Intrinsics.checkNotNullExpressionValue(var5, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
      this.inflateView(var1, var5);
   }

   // $FF: synthetic method
   public StatusView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final String checkLanguageResourcePath(String var1) {
      if ((new File(var1)).exists()) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append('-');
         var2.append(TPSKV.INSTANCE.getLanguage());
         return StringsKt.replace$default(var1, var2.toString(), "", false, 4, (Object)null);
      }
   }

   private final void inflateView(Context var1, TypedArray var2) {
      this.mLayoutInflater = LayoutInflater.from(var1);
      this.mEmptyLayoutId = var2.getResourceId(R.styleable.StatusView_emptyLayout, 0);
      this.mLoadingLayoutId = var2.getResourceId(R.styleable.StatusView_loadingLayout, 0);
      this.mErrorLayoutId = var2.getResourceId(R.styleable.StatusView_errorLayout, 0);
      var2.recycle();
   }

   private final void setCustomImageAndAnimationDelegate(LottieAnimationView var1, String var2, String var3) {
      String var6 = AppManagerKt.getAppPackageName();
      Boolean var7 = AppManagerKt.isPlugin();
      boolean var5 = true;
      if (Intrinsics.areEqual(var7, true)) {
         var6 = RePlugin.getHostContext().getApplicationContext().getPackageName();
         Intrinsics.checkNotNullExpressionValue(var6, "getHostContext().applicationContext.packageName");
      }

      StringBuilder var16 = new StringBuilder();
      var16.append(ConstantsKt.getEnvPath());
      var16.append(var6);
      var16.append("/theme_resource/drawable-");
      var16.append(TPSKV.INSTANCE.getLanguage());
      var16.append('/');
      var16.append(var3);
      var6 = var16.toString();
      var16 = new StringBuilder();
      var16.append(var6);
      var16.append(var2);
      File var17 = new File(this.checkLanguageResourcePath(var16.toString()));
      var16 = new StringBuilder();
      var16.append(var17.getParent());
      var16.append('/');
      var16.append(var3);
      String var19 = var16.toString();
      boolean var4;
      if (((CharSequence)var2).length() > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4 && var17.exists()) {
         try {
            CustomImageAssetDelegate var14 = new CustomImageAssetDelegate(var19);
            var1.setImageAssetDelegate((ImageAssetDelegate)var14);
            FileInputStream var15 = new FileInputStream(var17);
            var1.setAnimation((InputStream)var15, (String)null);
         } catch (Exception var8) {
            var8.printStackTrace();
         }
      } else {
         Exception var10000;
         label67: {
            boolean var10001;
            CharSequence var18;
            try {
               var18 = (CharSequence)var3;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label67;
            }

            var4 = var5;
            if (var18 != null) {
               label50: {
                  label49: {
                     try {
                        if (var18.length() == 0) {
                           break label49;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label67;
                     }

                     var4 = false;
                     break label50;
                  }

                  var4 = var5;
               }
            }

            if (!var4) {
               try {
                  var1.setImageAssetsFolder(var3);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label67;
               }
            }

            try {
               var1.setAnimation(var2);
               return;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         Exception var13 = var10000;
         var13.printStackTrace();
      }

   }

   // $FF: synthetic method
   public static void showEmpty$default(StatusView var0, Integer var1, int var2, boolean var3, String var4, Function0 var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = -1;
      }

      if ((var6 & 4) != 0) {
         var3 = false;
      }

      if ((var6 & 8) != 0) {
         var4 = "";
      }

      if ((var6 & 16) != 0) {
         var5 = (Function0)null.INSTANCE;
      }

      var0.showEmpty(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static void showError$default(StatusView var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = -1;
      }

      var0.showError(var1, var2);
   }

   // $FF: synthetic method
   public static void showError$default(StatusView var0, String var1, int var2, boolean var3, String var4, Function0 var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = -1;
      }

      if ((var6 & 4) != 0) {
         var3 = false;
      }

      if ((var6 & 8) != 0) {
         var4 = "";
      }

      if ((var6 & 16) != 0) {
         var5 = (Function0)null.INSTANCE;
      }

      var0.showError(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static void showLoading$default(StatusView var0, Integer var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = -1;
      }

      var0.showLoading(var1, var2);
   }

   // $FF: synthetic method
   public static void showLoading$default(StatusView var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = -1;
      }

      var0.showLoading(var1, var2);
   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "v");
      OnRetryListener var2 = this.mOnRetryListener;
      if (var2 != null) {
         var2.onRetry(var1);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDetachedFromWindow() {
      SoftReference var1 = this.mLottieView;
      LottieAnimationView var2;
      if (var1 != null) {
         var2 = (LottieAnimationView)var1.get();
         if (var2 != null) {
            var2.cancelAnimation();
         }
      }

      Animation var3;
      label29: {
         var1 = this.mLottieView;
         if (var1 != null) {
            var2 = (LottieAnimationView)var1.get();
            if (var2 != null) {
               var3 = var2.getAnimation();
               break label29;
            }
         }

         var3 = null;
      }

      if (var3 != null) {
         var1 = this.mLottieView;
         if (var1 != null) {
            var2 = (LottieAnimationView)var1.get();
            if (var2 != null) {
               var2.clearAnimation();
            }
         }
      }

      var1 = this.mLottieView;
      if (var1 != null) {
         var1.clear();
      }

      super.onDetachedFromWindow();
   }

   public final void setOnRetryListener(OnRetryListener var1) {
      this.mOnRetryListener = var1;
   }

   public final void showContent() {
      if (this.mState != 4) {
         this.mState = 4;
         if (this.getVisibility() == 0) {
            this.setVisibility(8);
            SoftReference var1 = this.mLottieView;
            LottieAnimationView var2;
            if (var1 != null) {
               var2 = (LottieAnimationView)var1.get();
               if (var2 != null) {
                  var2.cancelAnimation();
               }
            }

            Animation var3;
            label32: {
               var1 = this.mLottieView;
               if (var1 != null) {
                  var2 = (LottieAnimationView)var1.get();
                  if (var2 != null) {
                     var3 = var2.getAnimation();
                     break label32;
                  }
               }

               var3 = null;
            }

            if (var3 != null) {
               var1 = this.mLottieView;
               if (var1 != null) {
                  var2 = (LottieAnimationView)var1.get();
                  if (var2 != null) {
                     var2.clearAnimation();
                  }
               }
            }

            var1 = this.mLottieView;
            if (var1 != null) {
               var1.clear();
            }
         }

      }
   }

   public final void showEmpty(Integer var1) {
      showEmpty$default(this, var1, 0, false, (String)null, (Function0)null, 30, (Object)null);
   }

   public final void showEmpty(Integer var1, int var2) {
      showEmpty$default(this, var1, var2, false, (String)null, (Function0)null, 28, (Object)null);
   }

   public final void showEmpty(Integer var1, int var2, boolean var3) {
      showEmpty$default(this, var1, var2, var3, (String)null, (Function0)null, 24, (Object)null);
   }

   public final void showEmpty(Integer var1, int var2, boolean var3, String var4) {
      Intrinsics.checkNotNullParameter(var4, "showButtonText");
      showEmpty$default(this, var1, var2, var3, var4, (Function0)null, 16, (Object)null);
   }

   public final void showEmpty(Integer var1, int var2, boolean var3, String var4, Function0<Unit> var5) {
      Intrinsics.checkNotNullParameter(var4, "showButtonText");
      Intrinsics.checkNotNullParameter(var5, "todo");
      if (this.mState != 3) {
         Object var9 = null;
         int var6 = var2;
         String var8;
         if (var2 == -1) {
            var8 = AppManagerKt.getMetaDataByString("default_empty");
            if (!TextUtils.isEmpty((CharSequence)var8)) {
               if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
                  L.i("showEmpty，当前是插件");
                  Resources var7 = RePlugin.getHostContext().getResources();
                  StringBuilder var10 = new StringBuilder();
                  var10.append(RePlugin.getHostContext().getPackageName());
                  var10.append(":drawable/");
                  var10.append(var8);
                  var6 = var7.getIdentifier(var10.toString(), (String)null, (String)null);
               } else {
                  L.i("showEmpty，当前不是插件");
                  var6 = this.getContext().getResources().getIdentifier(var8, "drawable", this.getContext().getPackageName());
               }
            } else {
               var6 = R.drawable.data_is_empty;
            }
         }

         if (this.mOnRetryListener != null) {
            this.mOnRetryListener = null;
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 3;
         View var15 = this.mLoadingView;
         if (var15 != null) {
            var15.setVisibility(8);
         }

         var15 = this.mErrorView;
         if (var15 != null) {
            var15.setVisibility(8);
         }

         var15 = this.mEmptyView;
         if (var15 != null) {
            Intrinsics.checkNotNull(var15);
            var15.setVisibility(0);
         } else {
            var2 = this.mEmptyLayoutId;
            if (var2 != 0) {
               LayoutInflater var16 = this.mLayoutInflater;
               if (var16 != null) {
                  var15 = var16.inflate(var2, (ViewGroup)this, false);
               } else {
                  var15 = null;
               }

               this.mEmptyView = var15;
               if (var15 != null) {
                  var8 = AppManagerKt.getMetaDataByString("default_lottie_folder_empty");
                  String var22 = AppManagerKt.getMetaDataByString("default_lottie_animation_empty");
                  ImageView var11 = (ImageView)var15.findViewById(R.id.empty_iv);
                  View var12 = var15.findViewById(R.id.empty_lottie);
                  Intrinsics.checkNotNullExpressionValue(var12, "findViewById(R.id.empty_lottie)");
                  this.mLottieView = new SoftReference((LottieAnimationView)var12);
                  if (!TextUtils.isEmpty((CharSequence)var8) && !TextUtils.isEmpty((CharSequence)var22)) {
                     StringBuilder var20 = new StringBuilder();
                     var20.append("showEmpty，当前是LottieView,lottieLoading=");
                     var20.append(var8);
                     var20.append(",lottieAnimation=");
                     var20.append(var22);
                     L.i(var20.toString());
                     if (var11 != null) {
                        var11.setVisibility(8);
                     }

                     SoftReference var23 = this.mLottieView;
                     LottieAnimationView var24;
                     if (var23 != null) {
                        var24 = (LottieAnimationView)var23.get();
                     } else {
                        var24 = null;
                     }

                     if (var24 != null) {
                        var24.setVisibility(0);
                     }

                     var23 = this.mLottieView;
                     if (var23 != null) {
                        var24 = (LottieAnimationView)var23.get();
                     } else {
                        var24 = null;
                     }

                     if (var24 != null) {
                        var24.setScale(0.9F);
                     }

                     var23 = this.mLottieView;
                     if (var23 != null) {
                        var24 = (LottieAnimationView)var23.get();
                        if (var24 != null) {
                           Intrinsics.checkNotNullExpressionValue(var24, "get()");
                           this.setCustomImageAndAnimationDelegate(var24, var22, var8);
                        }
                     }

                     var23 = this.mLottieView;
                     if (var23 != null) {
                        var24 = (LottieAnimationView)var23.get();
                        if (var24 != null) {
                           var24.playAnimation();
                        }
                     }
                  } else {
                     if (var11 != null) {
                        var11.setVisibility(0);
                     }

                     SoftReference var17 = this.mLottieView;
                     LottieAnimationView var18;
                     if (var17 != null) {
                        var18 = (LottieAnimationView)var17.get();
                     } else {
                        var18 = null;
                     }

                     if (var18 != null) {
                        var18.setVisibility(8);
                     }

                     BitmapFactory.Options var21 = new BitmapFactory.Options();
                     BitmapFactory.decodeResource(var15.getResources(), var6, var21);
                     String var19 = var21.outMimeType;
                     if (var11 != null && var6 > 0) {
                        if (var19 != null && StringsKt.endsWith$default(var19, "gif", false, 2, (Object)null)) {
                           ImageViewKt.showGifImage(var11, var6);
                        } else {
                           var11.setImageResource(var6);
                        }

                        ((View)var11).setVisibility(0);
                     } else if (var11 != null) {
                        Intrinsics.checkNotNullExpressionValue(var11, "emptyIv");
                        ((View)var11).setVisibility(8);
                     }
                  }
               }

               var15 = this.mEmptyView;
               TextView var25;
               if (var15 != null) {
                  var25 = (TextView)var15.findViewById(R.id.empty_tv);
               } else {
                  var25 = null;
               }

               label136: {
                  if (var25 != null) {
                     if (var1 != null) {
                        var2 = var1;
                     } else {
                        var2 = 0;
                     }

                     if (var2 > 0) {
                        if (var1 != null) {
                           var2 = var1;
                        } else {
                           var2 = 0;
                        }

                        var25.setText(var2);
                        ((View)var25).setVisibility(0);
                        break label136;
                     }
                  }

                  if (var25 != null) {
                     ((View)var25).setVisibility(8);
                  }
               }

               if (var3) {
                  var15 = this.mEmptyView;
                  Button var13 = (Button)var9;
                  if (var15 != null) {
                     var13 = (Button)var15.findViewById(R.id.btn_empty_retry);
                  }

                  if (var13 != null) {
                     var13.setVisibility(0);
                     CharSequence var14 = (CharSequence)var4;
                     if (!TextUtils.isEmpty(var14)) {
                        var13.setText(var14);
                     }

                     ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<Button, Unit>(var5) {
                        final Function0<Unit> $todo;

                        {
                           this.$todo = var1;
                        }

                        public final void invoke(Button var1) {
                           Intrinsics.checkNotNullParameter(var1, "it");
                           this.$todo.invoke();
                        }
                     }), 0, 0, false, 14, (Object)null);
                  }
               }

               this.addView(this.mEmptyView);
            }
         }

      }
   }

   public final void showEmpty(Integer var1, Integer var2) {
      int var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = -1;
      }

      showEmpty$default(this, var1, var3, false, (String)null, (Function0)null, 28, (Object)null);
   }

   public final void showError(int var1, int var2) {
      showError$default(this, this.getContext().getResources().getString(var1), var2, false, (String)null, (Function0)null, 28, (Object)null);
   }

   public final void showError(int var1, Integer var2) {
      String var3 = this.getContext().getResources().getString(var1);
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = -1;
      }

      showError$default(this, var3, var1, false, (String)null, (Function0)null, 28, (Object)null);
   }

   public final void showError(String var1) {
      showError$default(this, var1, 0, false, (String)null, (Function0)null, 30, (Object)null);
   }

   public final void showError(String var1, int var2) {
      showError$default(this, var1, var2, false, (String)null, (Function0)null, 28, (Object)null);
   }

   public final void showError(String var1, int var2, boolean var3) {
      showError$default(this, var1, var2, var3, (String)null, (Function0)null, 24, (Object)null);
   }

   public final void showError(String var1, int var2, boolean var3, String var4) {
      Intrinsics.checkNotNullParameter(var4, "showButtonText");
      showError$default(this, var1, var2, var3, var4, (Function0)null, 16, (Object)null);
   }

   public final void showError(String var1, int var2, boolean var3, String var4, Function0<Unit> var5) {
      Intrinsics.checkNotNullParameter(var4, "showButtonText");
      Intrinsics.checkNotNullParameter(var5, "retry");
      if (this.mState != 2) {
         Object var9 = null;
         int var6 = var2;
         String var8;
         if (var2 == -1) {
            var8 = AppManagerKt.getMetaDataByString("default_error");
            if (!TextUtils.isEmpty((CharSequence)var8)) {
               if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
                  L.i("showError，当前是插件");
                  Resources var10 = RePlugin.getHostContext().getResources();
                  StringBuilder var7 = new StringBuilder();
                  var7.append(RePlugin.getHostContext().getPackageName());
                  var7.append(":drawable/");
                  var7.append(var8);
                  var6 = var10.getIdentifier(var7.toString(), (String)null, (String)null);
               } else {
                  L.i("showError，当前不是插件");
                  var6 = this.getContext().getResources().getIdentifier(var8, "drawable", this.getContext().getPackageName());
               }
            } else {
               var6 = R.drawable.ic_error;
            }
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 2;
         View var15 = this.mLoadingView;
         if (var15 != null) {
            var15.setVisibility(8);
         }

         var15 = this.mEmptyView;
         if (var15 != null) {
            var15.setVisibility(8);
         }

         var15 = this.mErrorView;
         if (var15 != null) {
            if (var15 != null) {
               var15.setVisibility(0);
            }
         } else {
            var2 = this.mErrorLayoutId;
            if (var2 != 0) {
               LayoutInflater var16 = this.mLayoutInflater;
               if (var16 != null) {
                  var15 = var16.inflate(var2, (ViewGroup)this, false);
               } else {
                  var15 = null;
               }

               this.mErrorView = var15;
               if (var15 != null) {
                  String var22 = AppManagerKt.getMetaDataByString("default_lottie_folder_error");
                  String var11 = AppManagerKt.getMetaDataByString("default_lottie_animation_error");
                  ImageView var12 = (ImageView)var15.findViewById(R.id.error_iv);
                  View var17 = var15.findViewById(R.id.error_lottie);
                  Intrinsics.checkNotNullExpressionValue(var17, "findViewById(R.id.error_lottie)");
                  this.mLottieView = new SoftReference((LottieAnimationView)var17);
                  SoftReference var18;
                  LottieAnimationView var19;
                  if (!TextUtils.isEmpty((CharSequence)var22) && !TextUtils.isEmpty((CharSequence)var11)) {
                     StringBuilder var23 = new StringBuilder();
                     var23.append("showError，当前是LottieView,lottieLoading=");
                     var23.append(var22);
                     var23.append(",lottieAnimation=");
                     var23.append(var11);
                     L.i(var23.toString());
                     if (var12 != null) {
                        var12.setVisibility(8);
                     }

                     var18 = this.mLottieView;
                     if (var18 != null) {
                        var19 = (LottieAnimationView)var18.get();
                     } else {
                        var19 = null;
                     }

                     if (var19 != null) {
                        var19.setVisibility(0);
                     }

                     var18 = this.mLottieView;
                     if (var18 != null) {
                        var19 = (LottieAnimationView)var18.get();
                     } else {
                        var19 = null;
                     }

                     if (var19 != null) {
                        var19.setScale(0.9F);
                     }

                     var18 = this.mLottieView;
                     if (var18 != null) {
                        var19 = (LottieAnimationView)var18.get();
                        if (var19 != null) {
                           Intrinsics.checkNotNullExpressionValue(var19, "get()");
                           this.setCustomImageAndAnimationDelegate(var19, var11, var22);
                        }
                     }

                     var18 = this.mLottieView;
                     if (var18 != null) {
                        var19 = (LottieAnimationView)var18.get();
                        if (var19 != null) {
                           var19.playAnimation();
                        }
                     }
                  } else {
                     if (var12 != null) {
                        var12.setVisibility(0);
                     }

                     var18 = this.mLottieView;
                     if (var18 != null) {
                        var19 = (LottieAnimationView)var18.get();
                     } else {
                        var19 = null;
                     }

                     if (var19 != null) {
                        var19.setVisibility(8);
                     }

                     BitmapFactory.Options var21 = new BitmapFactory.Options();
                     BitmapFactory.decodeResource(var15.getResources(), var6, var21);
                     var8 = var21.outMimeType;
                     if (var8 != null && StringsKt.endsWith$default(var8, "gif", false, 2, (Object)null)) {
                        Intrinsics.checkNotNullExpressionValue(var12, "errorImg");
                        ImageViewKt.showGifImage(var12, var6);
                     } else {
                        var12.setImageResource(var6);
                     }
                  }

                  this.addView(this.mErrorView, var15.getLayoutParams());
                  this.mErrorViewCreatedListener.onViewCreated(var15);
               }
            }
         }

         var15 = this.mErrorView;
         TextView var20;
         if (var15 != null) {
            var20 = (TextView)var15.findViewById(R.id.error_tv);
         } else {
            var20 = null;
         }

         if (var20 != null && var1 != null) {
            var20.setText((CharSequence)var1);
         }

         if (var3) {
            var15 = this.mErrorView;
            Button var13 = (Button)var9;
            if (var15 != null) {
               var13 = (Button)var15.findViewById(R.id.btn_error_retry);
            }

            if (var13 != null) {
               var13.setVisibility(0);
               CharSequence var14 = (CharSequence)var4;
               if (!TextUtils.isEmpty(var14)) {
                  var13.setText(var14);
               }

               ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<Button, Unit>(var5) {
                  final Function0<Unit> $retry;

                  {
                     this.$retry = var1;
                  }

                  public final void invoke(Button var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     this.$retry.invoke();
                  }
               }), 0, 0, false, 14, (Object)null);
            }
         }

      }
   }

   public final void showLoading(Integer var1, int var2) {
      if (this.mState != 1) {
         Object var5 = null;
         int var3 = var2;
         if (var2 == -1) {
            String var6 = AppManagerKt.getMetaDataByString("default_loading");
            if (!TextUtils.isEmpty((CharSequence)var6)) {
               if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
                  L.i("showLoading，当前是插件");
                  Resources var4 = RePlugin.getHostContext().getResources();
                  StringBuilder var7 = new StringBuilder();
                  var7.append(RePlugin.getHostContext().getPackageName());
                  var7.append(":drawable/");
                  var7.append(var6);
                  var3 = var4.getIdentifier(var7.toString(), (String)null, (String)null);
               } else {
                  L.i("showLoading，当前不是插件");
                  var3 = this.getContext().getResources().getIdentifier(var6, "drawable", this.getContext().getPackageName());
               }
            } else {
               var3 = R.drawable.ic_loading;
            }
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 1;
         View var10 = this.mLoadingView;
         if (var10 != null) {
            Intrinsics.checkNotNull(var10);
            var10.setVisibility(0);
         } else if (this.mLoadingLayoutId != 0) {
            LayoutInflater var11 = this.mLayoutInflater;
            Intrinsics.checkNotNull(var11);
            View var14 = var11.inflate(this.mLoadingLayoutId, (ViewGroup)this, false);
            this.mLoadingView = var14;
            if (var14 != null) {
               ImageView var17 = (ImageView)var14.findViewById(R.id.load_iv);
               var10 = var14.findViewById(R.id.load_lottie);
               Intrinsics.checkNotNullExpressionValue(var10, "findViewById(R.id.load_lottie)");
               this.mLottieView = new SoftReference((LottieAnimationView)var10);
               SoftReference var12;
               LottieAnimationView var13;
               if (!TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieLoading()) && !TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieAnimation())) {
                  StringBuilder var18 = new StringBuilder();
                  var18.append("showLoading，当前是LottieView,lottieLoading=");
                  var18.append(AppManagerKt.getLottieLoading());
                  var18.append(",lottieAnimation=");
                  var18.append(AppManagerKt.getLottieAnimation());
                  L.i(var18.toString());
                  if (var17 != null) {
                     var17.setVisibility(8);
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                  } else {
                     var13 = null;
                  }

                  if (var13 != null) {
                     var13.setVisibility(0);
                  }

                  SoftReference var19 = this.mLottieView;
                  var13 = (LottieAnimationView)var5;
                  if (var19 != null) {
                     var13 = (LottieAnimationView)var19.get();
                  }

                  if (var13 != null) {
                     var13.setScale(0.9F);
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                     if (var13 != null) {
                        Intrinsics.checkNotNullExpressionValue(var13, "get()");
                        this.setCustomImageAndAnimationDelegate(var13, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
                     }
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                     if (var13 != null) {
                        var13.playAnimation();
                     }
                  }
               } else {
                  if (var17 != null) {
                     var17.setVisibility(0);
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                  } else {
                     var13 = null;
                  }

                  if (var13 != null) {
                     var13.setVisibility(8);
                  }

                  BitmapFactory.Options var15 = new BitmapFactory.Options();
                  BitmapFactory.decodeResource(var14.getResources(), var3, var15);
                  String var16 = var15.outMimeType;
                  if (var16 != null && StringsKt.endsWith$default(var16, "gif", false, 2, (Object)null)) {
                     Intrinsics.checkNotNullExpressionValue(var17, "loadIv");
                     ImageViewKt.showGifImage(var17, var3);
                  } else {
                     var17.setImageResource(var3);
                  }
               }

               TextView var20 = (TextView)var14.findViewById(R.id.loadingTv);
               if (var20 != null) {
                  if (var1 != null && var1 != -1) {
                     var20.setVisibility(0);
                     var20.setText((CharSequence)var14.getResources().getString(var1));
                  } else {
                     var20.setVisibility(8);
                  }
               }

               this.addView(var14);
               OnViewCreatedListener var8 = this.mLoadingViewCreatedListener;
               if (var8 != null) {
                  var8.onViewCreated(var14);
               }
            }
         }

         View var9 = this.mErrorView;
         if (var9 != null) {
            Intrinsics.checkNotNull(var9);
            var9.setVisibility(8);
         }

         var9 = this.mEmptyView;
         if (var9 != null) {
            Intrinsics.checkNotNull(var9);
            var9.setVisibility(8);
         }

      }
   }

   public final void showLoading(Integer var1, Integer var2) {
      int var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = -1;
      }

      this.showLoading(var1, var3);
   }

   public final void showLoading(String var1, int var2) {
      if (this.mState != 1) {
         Object var5 = null;
         int var3 = var2;
         StringBuilder var4;
         if (var2 == -1) {
            String var7 = AppManagerKt.getMetaDataByString("default_loading");
            if (!TextUtils.isEmpty((CharSequence)var7)) {
               if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
                  L.i("showLoading，当前是插件");
                  Resources var6 = RePlugin.getHostContext().getResources();
                  var4 = new StringBuilder();
                  var4.append(RePlugin.getHostContext().getPackageName());
                  var4.append(":drawable/");
                  var4.append(var7);
                  var3 = var6.getIdentifier(var4.toString(), (String)null, (String)null);
               } else {
                  L.i("showLoading，当前不是插件");
                  var3 = this.getContext().getResources().getIdentifier(var7, "drawable", this.getContext().getPackageName());
               }
            } else {
               var3 = R.drawable.ic_loading;
            }
         }

         if (this.getVisibility() == 8) {
            this.setVisibility(0);
         }

         this.mState = 1;
         View var10 = this.mLoadingView;
         if (var10 != null) {
            Intrinsics.checkNotNull(var10);
            var10.setVisibility(0);
         } else if (this.mLoadingLayoutId != 0) {
            LayoutInflater var11 = this.mLayoutInflater;
            Intrinsics.checkNotNull(var11);
            View var14 = var11.inflate(this.mLoadingLayoutId, (ViewGroup)this, false);
            this.mLoadingView = var14;
            if (var14 != null) {
               ImageView var17 = (ImageView)var14.findViewById(R.id.load_iv);
               var10 = var14.findViewById(R.id.load_lottie);
               Intrinsics.checkNotNullExpressionValue(var10, "findViewById(R.id.load_lottie)");
               this.mLottieView = new SoftReference((LottieAnimationView)var10);
               SoftReference var12;
               LottieAnimationView var13;
               if (!TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieLoading()) && !TextUtils.isEmpty((CharSequence)AppManagerKt.getLottieAnimation())) {
                  var4 = new StringBuilder();
                  var4.append("showLoading，当前是LottieView,lottieLoading=");
                  var4.append(AppManagerKt.getLottieLoading());
                  var4.append(",lottieAnimation=");
                  var4.append(AppManagerKt.getLottieAnimation());
                  L.i(var4.toString());
                  if (var17 != null) {
                     var17.setVisibility(8);
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                  } else {
                     var13 = null;
                  }

                  if (var13 != null) {
                     var13.setVisibility(0);
                  }

                  SoftReference var18 = this.mLottieView;
                  var13 = (LottieAnimationView)var5;
                  if (var18 != null) {
                     var13 = (LottieAnimationView)var18.get();
                  }

                  if (var13 != null) {
                     var13.setScale(0.9F);
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                     if (var13 != null) {
                        Intrinsics.checkNotNullExpressionValue(var13, "get()");
                        this.setCustomImageAndAnimationDelegate(var13, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
                     }
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                     if (var13 != null) {
                        var13.playAnimation();
                     }
                  }
               } else {
                  if (var17 != null) {
                     var17.setVisibility(0);
                  }

                  var12 = this.mLottieView;
                  if (var12 != null) {
                     var13 = (LottieAnimationView)var12.get();
                  } else {
                     var13 = null;
                  }

                  if (var13 != null) {
                     var13.setVisibility(8);
                  }

                  BitmapFactory.Options var15 = new BitmapFactory.Options();
                  BitmapFactory.decodeResource(var14.getResources(), var3, var15);
                  String var16 = var15.outMimeType;
                  if (var16 != null && StringsKt.endsWith$default(var16, "gif", false, 2, (Object)null)) {
                     Intrinsics.checkNotNullExpressionValue(var17, "loadIv");
                     ImageViewKt.showGifImage(var17, var3);
                  } else {
                     var17.setImageResource(var3);
                  }
               }

               TextView var19 = (TextView)var14.findViewById(R.id.loadingTv);
               if (var19 != null) {
                  if (var1 == null) {
                     var19.setVisibility(8);
                  } else {
                     var19.setVisibility(0);
                     var19.setText((CharSequence)var1);
                  }
               }

               this.addView(var14);
               OnViewCreatedListener var8 = this.mLoadingViewCreatedListener;
               if (var8 != null) {
                  var8.onViewCreated(var14);
               }
            }
         }

         View var9 = this.mErrorView;
         if (var9 != null) {
            Intrinsics.checkNotNull(var9);
            var9.setVisibility(8);
         }

         var9 = this.mEmptyView;
         if (var9 != null) {
            Intrinsics.checkNotNull(var9);
            var9.setVisibility(8);
         }

      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lcom/tpln/core/base/widget/state/StatusView$Companion;", "", "()V", "STATE_EMPTY", "", "STATE_ERROR", "STATE_FINISH", "STATE_LOADING", "STATE_NONE", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lcom/tpln/core/base/widget/state/StatusView$CustomImageAssetDelegate;", "Lcom/airbnb/lottie/ImageAssetDelegate;", "imagePath", "", "(Ljava/lang/String;)V", "fetchBitmap", "Landroid/graphics/Bitmap;", "asset", "Lcom/airbnb/lottie/LottieImageAsset;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class CustomImageAssetDelegate implements ImageAssetDelegate {
      private final String imagePath;

      public CustomImageAssetDelegate(String var1) {
         Intrinsics.checkNotNullParameter(var1, "imagePath");
         super();
         this.imagePath = var1;
      }

      public Bitmap fetchBitmap(LottieImageAsset var1) {
         Intrinsics.checkNotNullParameter(var1, "asset");
         File var3 = new File(this.imagePath, var1.getFileName());

         IOException var10000;
         label109: {
            boolean var10001;
            Closeable var20;
            try {
               FileInputStream var2 = new FileInputStream(var3);
               var20 = (Closeable)var2;
            } catch (IOException var19) {
               var10000 = var19;
               var10001 = false;
               break label109;
            }

            Bitmap var22;
            try {
               var22 = BitmapFactory.decodeStream((InputStream)((FileInputStream)var20));
            } catch (Throwable var18) {
               Throwable var4 = var18;

               try {
                  throw var4;
               } finally {
                  try {
                     CloseableKt.closeFinally(var20, var4);
                  } catch (IOException var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label109;
                  }
               }
            }

            try {
               CloseableKt.closeFinally(var20, (Throwable)null);
               return var22;
            } catch (IOException var17) {
               var10000 = var17;
               var10001 = false;
            }
         }

         IOException var23 = var10000;
         var23.printStackTrace();
         StringBuilder var21 = new StringBuilder();
         var21.append("customImageAssetDelegate  fetchBitmap error  image=[");
         var21.append(this.imagePath);
         var21.append(var1.getFileName());
         var21.append("] error=[");
         var21.append(var23.getMessage());
         L.e(var21.toString());
         return null;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/core/base/widget/state/StatusView$OnRetryListener;", "", "onRetry", "", "view", "Landroid/view/View;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnRetryListener {
      void onRetry(View var1);
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/core/base/widget/state/StatusView$OnViewCreatedListener;", "", "onViewCreated", "", "view", "Landroid/view/View;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnViewCreatedListener {
      void onViewCreated(View var1);
   }
}
