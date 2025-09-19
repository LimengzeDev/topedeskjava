package com.tpln.desktop_login.infoset;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.LoginActivity;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.GradeInfo;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.bean.StuInfo;
import com.tpln.desktop_login.bean.StuInfoUpdate;
import com.tpln.desktop_login.databinding.ActivityInfoSetBinding;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.desktop_login.view.NoScrollViewPager;
import com.tpln.desktop_login.viewmodel.InfoSetViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u000203H\u0002J\b\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u00020\fH\u0016J\b\u00108\u001a\u000203H\u0016J\b\u00109\u001a\u000203H\u0016J\b\u0010:\u001a\u000203H\u0016J\b\u0010;\u001a\u000203H\u0016J\u0010\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u000203H\u0014J\u0010\u0010@\u001a\u0002032\u0006\u0010A\u001a\u00020\fH\u0016J \u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020\f2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\fH\u0016J\u0010\u0010G\u001a\u0002032\u0006\u0010C\u001a\u00020\fH\u0016J\b\u0010H\u001a\u000203H\u0014J\b\u0010I\u001a\u000203H\u0002J\b\u0010J\u001a\u000203H\u0002J\b\u0010K\u001a\u000203H\u0002J\u0010\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020\u0007H\u0002J\u0006\u0010N\u001a\u000203J\u0006\u0010O\u001a\u000203J\b\u0010P\u001a\u000203H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/¨\u0006Q"},
   d2 = {"Lcom/tpln/desktop_login/infoset/InfoSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityInfoSetBinding;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "Landroid/view/View$OnClickListener;", "()V", "areaName", "", "areaPalying", "", "birthdatPalying", "cityID", "", "countyID", "currentAge", "currentPageIndex", "dialog", "Lcom/tpln/desktop_login/view/DeskTopCommonDialog;", "firsLoad", "gender", "gradeList", "", "Lcom/tpln/desktop_login/bean/GradeInfo;", "gradePalying", "infoSetPagerAdapter", "Lcom/tpln/desktop_login/infoset/InfoSetPagerBaseAdapter;", "isActive", "isShouldUpdateAll", "loginBean", "Lcom/tpln/desktop_login/bean/LoginBean;", "getLoginBean", "()Lcom/tpln/desktop_login/bean/LoginBean;", "setLoginBean", "(Lcom/tpln/desktop_login/bean/LoginBean;)V", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "getMediaPlayerUtil", "()Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "provinceID", "realGradeId", "realGradeName", "selectDate", "sexPalying", "studySection", "viewModel", "Lcom/tpln/desktop_login/viewmodel/InfoSetViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/InfoSetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyTheme", "", "backOrToLogin", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "initObserve", "initView", "onBackPressed", "onClick", "v", "Landroid/view/View;", "onDestroy", "onPageScrollStateChanged", "state", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "onPause", "showBackDialog", "showErrorGradeDialog", "showOneChanceDialog", "startMediaPlayer", "path", "startVoice", "stopMediaPlayer", "stopVoice", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class InfoSetActivity extends DeskTopUiStateActivity<ActivityInfoSetBinding> implements ViewPager.OnPageChangeListener, View.OnClickListener {
   private String areaName;
   private boolean areaPalying;
   private boolean birthdatPalying;
   private int cityID;
   private int countyID;
   private int currentAge;
   private int currentPageIndex;
   private DeskTopCommonDialog dialog;
   private boolean firsLoad;
   private int gender;
   private List<GradeInfo> gradeList;
   private boolean gradePalying;
   private InfoSetPagerBaseAdapter infoSetPagerAdapter;
   private boolean isActive;
   private boolean isShouldUpdateAll;
   private LoginBean loginBean;
   private final MediaPlayerUtil mediaPlayerUtil;
   private int provinceID;
   private String realGradeId;
   private String realGradeName;
   private String selectDate;
   private boolean sexPalying;
   private int studySection;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$7l7Q3JwllDpDQqF23oVcZJepDKE(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$NzV8UutGwo0A5OohXi8Qk_s2ipg/* $FF was: $r8$lambda$NzV8UutGwo0A5OohXi8Qk-s2ipg*/(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   public InfoSetActivity() {
      ComponentActivity var1 = (ComponentActivity)this;
      Function0 var2 = (Function0)null;
      var2 = (Function0)(new Function0<ViewModelProvider.Factory>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(InfoSetViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = this.$this_viewModels.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "viewModelStore");
            return var1;
         }
      }), var2));
      this.firsLoad = true;
      this.sexPalying = true;
      this.areaPalying = true;
      this.birthdatPalying = true;
      this.gradePalying = true;
      this.realGradeId = "";
      this.realGradeName = "";
      this.areaName = "";
      this.isActive = true;
      this.isShouldUpdateAll = true;
      this.mediaPlayerUtil = new MediaPlayerUtil(true, (Function0)null, (Function2)null, (Function2)null, (Function0)null, (Function3)null, 62, (DefaultConstructorMarker)null);
   }

   private final void applyTheme() {
      RelativeLayout var1 = ((ActivityInfoSetBinding)this.getBinding()).rlInfoSetRoot;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlInfoSetRoot");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_register", false, false, 6, (Object)null);
      ImageView var2 = ((ActivityInfoSetBinding)this.getBinding()).ivInfosetBack;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivInfosetBack");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_back_yellow", false, false, 6, (Object)null);
      var1 = ((ActivityInfoSetBinding)this.getBinding()).rlInfoSetContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlInfoSetContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_register_container", false, false, 6, (Object)null);
      TextView var3 = ((ActivityInfoSetBinding)this.getBinding()).tvInfosetNextstep;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvInfosetNextstep");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_btn_bg", false, false, 6, (Object)null);
      var3 = ((ActivityInfoSetBinding)this.getBinding()).tvInfosetNextstep;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvInfosetNextstep");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      var2 = ((ActivityInfoSetBinding)this.getBinding()).ivInfosetLaststep;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivInfosetLaststep");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_bg_info_set_back", false, false, 6, (Object)null);
      NoScrollViewPager var4 = ((ActivityInfoSetBinding)this.getBinding()).vpInfoSet;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.vpInfoSet");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_transparent");
   }

   private final void backOrToLogin() {
      this.finish();
   }

   private final InfoSetViewModel getViewModel() {
      return (InfoSetViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void showBackDialog() {
      this.stopMediaPlayer();
      DeskTopCommonDialog var3 = this.dialog;
      if (var3 != null) {
         var3.dismiss();
      }

      String var5 = this.getResources().getString(R.string.Login_info_exit);
      String var6 = this.getResources().getString(R.string.cancel);
      String var4 = this.getResources().getString(R.string.commmon_confirm);
      int var2 = R.string.warn_prompt;
      int var1 = R.dimen.dp_129;
      var3 = new DeskTopCommonDialog((Context)this, var5, var2, (SpannableStringBuilder)null, 0, false, true, false, var6, var4, (String)null, false, false, var1, 0, (String)null, (String)null, 122040, (DefaultConstructorMarker)null);
      this.dialog = var3;
      var3.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(this) {
         final InfoSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Unit invoke(int var1) {
            DeskTopCommonDialog var2;
            Unit var3;
            if (var1 == DeskTopCommonDialog.Companion.getOPTION_FIRST()) {
               var2 = this.this$0.dialog;
               if (var2 != null) {
                  var2.dismiss();
                  var3 = Unit.INSTANCE;
               } else {
                  var3 = null;
               }
            } else {
               var2 = this.this$0.dialog;
               if (var2 != null) {
                  var2.dismiss();
               }

               this.this$0.backOrToLogin();
               var3 = Unit.INSTANCE;
            }

            return var3;
         }
      }));
      var3 = this.dialog;
      if (var3 != null) {
         var3.show();
      }

   }

   private final void showErrorGradeDialog() {
      DeskTopCommonDialog var3 = this.dialog;
      if (var3 != null) {
         var3.dismiss();
      }

      String var5 = this.getResources().getString(R.string.Login_info_submit_birthday);
      String var6 = this.getResources().getString(R.string.cancel);
      String var4 = this.getResources().getString(R.string.ok);
      int var1 = R.string.warn_prompt;
      int var2 = R.dimen.dp_129;
      var3 = new DeskTopCommonDialog((Context)this, var5, var1, (SpannableStringBuilder)null, 0, false, true, false, var6, var4, (String)null, false, false, var2, 0, (String)null, (String)null, 122040, (DefaultConstructorMarker)null);
      this.dialog = var3;
      var3.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(this) {
         final InfoSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Unit invoke(int var1) {
            DeskTopCommonDialog var2;
            Unit var3;
            if (var1 == DeskTopCommonDialog.Companion.getOPTION_FIRST()) {
               var2 = this.this$0.dialog;
               if (var2 != null) {
                  var2.dismiss();
                  var3 = Unit.INSTANCE;
               } else {
                  var3 = null;
               }
            } else {
               var2 = this.this$0.dialog;
               if (var2 != null) {
                  var2.dismiss();
               }

               this.this$0.showOneChanceDialog();
               var3 = Unit.INSTANCE;
            }

            return var3;
         }
      }));
      var3 = this.dialog;
      if (var3 != null) {
         var3.show();
      }

   }

   private final void showOneChanceDialog() {
      StringBuilder var3 = new StringBuilder();
      var3.append("age:");
      var3.append(this.currentAge);
      L.e(var3.toString());
      this.stopMediaPlayer();
      this.stopVoice();
      if (this.isShouldUpdateAll) {
         InfoSetPagerBaseAdapter var6 = this.infoSetPagerAdapter;
         Fragment var7;
         if (var6 != null) {
            var7 = var6.getCurrentFragment();
         } else {
            var7 = null;
         }

         Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.GradeSetFragment");
         ((GradeSetFragment)var7).stopVoice();
      }

      DeskTopCommonDialog var8 = this.dialog;
      if (var8 != null) {
         var8.dismiss();
      }

      String var9 = this.getResources().getString(R.string.Login_info_sumit);
      String var5 = this.getResources().getString(R.string.cancel);
      String var4 = this.getResources().getString(R.string.ok);
      int var2 = R.string.warn_prompt;
      int var1 = R.dimen.dp_129;
      var8 = new DeskTopCommonDialog((Context)this, var9, var2, (SpannableStringBuilder)null, 0, false, true, false, var5, var4, (String)null, false, false, var1, 0, (String)null, (String)null, 122040, (DefaultConstructorMarker)null);
      this.dialog = var8;
      var8.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(this) {
         final InfoSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Unit invoke(int var1) {
            int var2 = DeskTopCommonDialog.Companion.getOPTION_FIRST();
            Unit var3 = null;
            if (var1 == var2) {
               DeskTopCommonDialog var4 = this.this$0.dialog;
               if (var4 != null) {
                  var4.dismiss();
                  var3 = Unit.INSTANCE;
               }
            } else {
               DeskTopCommonDialog var10 = this.this$0.dialog;
               if (var10 != null) {
                  var10.dismiss();
               }

               String var12;
               if (!this.this$0.isShouldUpdateAll) {
                  LoginBean var11 = this.this$0.getLoginBean();
                  if (var11 != null) {
                     var12 = var11.getBirthday();
                  } else {
                     var12 = null;
                  }

                  String var5;
                  InfoSetActivity var6;
                  String var13;
                  label90: {
                     UtilExtsKt.nullTo(var12, (Function0)(new Function0<String>(this.this$0) {
                        final InfoSetActivity this$0;

                        {
                           this.this$0 = var1;
                        }

                        public final String invoke() {
                           LoginBean var1 = this.this$0.getLoginBean();
                           if (var1 != null) {
                              var1.setBirthday("");
                           }

                           var1 = this.this$0.getLoginBean();
                           String var2;
                           if (var1 != null) {
                              var2 = var1.getBirthday();
                           } else {
                              var2 = null;
                           }

                           return var2;
                        }
                     }));
                     var6 = this.this$0;
                     var11 = var6.getLoginBean();
                     var13 = "";
                     if (var11 != null) {
                        var5 = var11.getBirthday();
                        var12 = var5;
                        if (var5 != null) {
                           break label90;
                        }
                     }

                     var12 = "";
                  }

                  var6.selectDate = var12;
                  var11 = this.this$0.getLoginBean();
                  if (var11 != null) {
                     var12 = var11.getGender();
                  } else {
                     var12 = null;
                  }

                  UtilExtsKt.nullTo(var12, (Function0)(new Function0<String>(this.this$0) {
                     final InfoSetActivity this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final String invoke() {
                        LoginBean var1 = this.this$0.getLoginBean();
                        String var2 = "";
                        if (var1 != null) {
                           var1.setGender("");
                        }

                        LoginBean var3 = this.this$0.getLoginBean();
                        String var4 = var2;
                        if (var3 != null) {
                           var4 = var3.getGender();
                           if (var4 == null) {
                              var4 = var2;
                           }
                        }

                        return var4;
                     }
                  }));

                  label84: {
                     label99: {
                        boolean var10001;
                        try {
                           var6 = this.this$0;
                           var11 = var6.getLoginBean();
                        } catch (Exception var9) {
                           var10001 = false;
                           break label99;
                        }

                        label79: {
                           if (var11 != null) {
                              try {
                                 var5 = var11.getGender();
                              } catch (Exception var8) {
                                 var10001 = false;
                                 break label99;
                              }

                              var12 = var5;
                              if (var5 != null) {
                                 break label79;
                              }
                           }

                           var12 = "0";
                        }

                        try {
                           var6.gender = Integer.parseInt(var12);
                           break label84;
                        } catch (Exception var7) {
                           var10001 = false;
                        }
                     }

                     this.this$0.gender = 0;
                  }

                  var11 = this.this$0.getLoginBean();
                  if (var11 != null) {
                     var12 = var11.getRealGradeId();
                  } else {
                     var12 = null;
                  }

                  UtilExtsKt.nullTo(var12, (Function0)(new Function0<String>(this.this$0) {
                     final InfoSetActivity this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final String invoke() {
                        LoginBean var1 = this.this$0.getLoginBean();
                        if (var1 != null) {
                           var1.setRealGradeId("");
                        }

                        var1 = this.this$0.getLoginBean();
                        String var2;
                        if (var1 != null) {
                           var2 = var1.getRealGradeId();
                        } else {
                           var2 = null;
                        }

                        return var2;
                     }
                  }));
                  InfoSetActivity var15 = this.this$0;
                  LoginBean var16 = var15.getLoginBean();
                  var12 = var13;
                  if (var16 != null) {
                     var12 = var16.getRealGradeId();
                     if (var12 == null) {
                        var12 = var13;
                     }
                  }

                  var15.realGradeId = var12;
               }

               if (!this.this$0.isShouldUpdateAll) {
                  InfoSetPagerBaseAdapter var17 = this.this$0.infoSetPagerAdapter;
                  Fragment var18;
                  if (var17 != null) {
                     var18 = var17.getCurrentFragment();
                  } else {
                     var18 = null;
                  }

                  Intrinsics.checkNotNull(var18, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.AreaSetFragment");
                  AreaSetFragment var19 = (AreaSetFragment)var18;
                  var19.resetAreaInfo();
                  this.this$0.provinceID = var19.getProvinceID();
                  this.this$0.cityID = var19.getCityID();
                  this.this$0.countyID = var19.getCountyID();
                  this.this$0.areaName = var19.getAreaName();
               }

               InfoSetViewModel var14 = this.this$0.getViewModel();
               var12 = this.this$0.selectDate;
               if (var12 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("selectDate");
                  var12 = null;
               }

               var14.updateInfoInfo(var12, this.this$0.gender, 1, this.this$0.realGradeId, this.this$0.cityID, this.this$0.countyID, this.this$0.provinceID);
               var3 = Unit.INSTANCE;
            }

            return var3;
         }
      }));
      var8 = this.dialog;
      if (var8 != null) {
         var8.show();
      }

   }

   private final void startMediaPlayer(String var1) {
      Application var2 = AppManagerKt.getApplication();
      if (var2 != null) {
         AssetManager var4 = var2.getAssets();
         if (var4 != null) {
            AssetFileDescriptor var3 = var4.openFd(var1);
            Intrinsics.checkNotNullExpressionValue(var3, "it.openFd(path)");
            this.mediaPlayerUtil.playAssetFileDescriptor(var3);
         }
      }

   }

   private final void stopVoice() {
      if (this.isShouldUpdateAll) {
         UtilExtsKt.todo(this.gradeList, (Function0)(new Function0<Unit>(this) {
            final InfoSetActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               UIExtsKt.toast((Activity)this.this$0, R.string.data_error);
            }
         }), (Function0)(new Function0<Unit>(this) {
            final InfoSetActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               int var1 = ((ActivityInfoSetBinding)this.this$0.getBinding()).vpInfoSet.getCurrentItem();
               InfoSetPagerBaseAdapter var3 = null;
               Object var5 = null;
               InfoSetPagerBaseAdapter var4 = null;
               Fragment var2 = null;
               if (var1 != 0) {
                  if (var1 != 1) {
                     if (var1 != 2) {
                        if (var1 == 3) {
                           var3 = this.this$0.infoSetPagerAdapter;
                           if (var3 != null) {
                              var2 = var3.getCurrentFragment();
                           }

                           Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.GradeSetFragment");
                           ((GradeSetFragment)var2).stopVoice();
                        }
                     } else {
                        var4 = this.this$0.infoSetPagerAdapter;
                        var2 = var3;
                        if (var4 != null) {
                           var2 = var4.getCurrentFragment();
                        }

                        Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.BirthdaySetFragment");
                        ((BirthdaySetFragment)var2).stopVoice();
                     }
                  } else {
                     var3 = this.this$0.infoSetPagerAdapter;
                     var2 = (Fragment)var5;
                     if (var3 != null) {
                        var2 = var3.getCurrentFragment();
                     }

                     Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.AreaSetFragment");
                     ((AreaSetFragment)var2).stopVoice();
                  }
               } else {
                  var3 = this.this$0.infoSetPagerAdapter;
                  var2 = var4;
                  if (var3 != null) {
                     var2 = var3.getCurrentFragment();
                  }

                  Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.SexSetFragment");
                  ((SexSetFragment)var2).stopVoice();
               }

            }
         }));
      } else if (((ActivityInfoSetBinding)this.getBinding()).vpInfoSet.getCurrentItem() == 0) {
         InfoSetPagerBaseAdapter var1 = this.infoSetPagerAdapter;
         Fragment var2;
         if (var1 != null) {
            var2 = var1.getCurrentFragment();
         } else {
            var2 = null;
         }

         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.AreaSetFragment");
         ((AreaSetFragment)var2).stopVoice();
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return R.layout.activity_info_set;
   }

   public final LoginBean getLoginBean() {
      return this.loginBean;
   }

   public final MediaPlayerUtil getMediaPlayerUtil() {
      return this.mediaPlayerUtil;
   }

   public void initData() {
      LoginBean var2 = (LoginBean)this.getIntent().getParcelableExtra("LoginBean");
      this.loginBean = var2;
      String var3;
      if (var2 != null) {
         var3 = var2.getRealGradeId();
      } else {
         var3 = null;
      }

      boolean var1 = StringsKt.equals$default(var3, "0", false, 2, (Object)null);
      this.isShouldUpdateAll = var1;
      if (var1) {
         this.getViewModel().getGradeInfo();
      } else {
         FragmentManager var4 = this.getSupportFragmentManager();
         Intrinsics.checkNotNullExpressionValue(var4, "supportFragmentManager");
         this.infoSetPagerAdapter = (InfoSetPagerBaseAdapter)(new InfoSetPagerOnlyAreaAdapter(var4));
         ((ActivityInfoSetBinding)this.getBinding()).vpInfoSet.setAdapter((PagerAdapter)this.infoSetPagerAdapter);
         ((ActivityInfoSetBinding)this.getBinding()).tvInfosetNextstep.setText((CharSequence)this.getResources().getString(R.string.tpLogin_infoset_submit));
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            int label;
            final InfoSetActivity this$0;

            {
               this.this$0 = var1;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.this$0, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  Continuation var4 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(1000L, var4) == var3) {
                     return var3;
                  }
               }

               if (this.this$0.areaPalying && this.this$0.isActive) {
                  this.this$0.startVoice();
                  this.this$0.areaPalying = false;
               }

               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      }

   }

   public void initObserve() {
      LiveData var2 = this.getViewModel().getGradeInfoData();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new InfoSetActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends StuInfo>, Unit>(this) {
         final InfoSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<StuInfo> var1) {
            if (var1 instanceof Result.Success) {
               StuInfo var3 = (StuInfo)((Result.Success)var1).getData();
               List var4;
               if (var3 != null) {
                  var4 = var3.getGradeList();
               } else {
                  var4 = null;
               }

               InfoSetActivity var2 = this.this$0;
               var2.gradeList = var4;
               InfoSetPagerAdapter var6;
               if (var2.gradeList != null) {
                  FragmentManager var5 = var2.getSupportFragmentManager();
                  Intrinsics.checkNotNullExpressionValue(var5, "supportFragmentManager");
                  var6 = new InfoSetPagerAdapter(var5);
               } else {
                  var6 = null;
               }

               var2.infoSetPagerAdapter = (InfoSetPagerBaseAdapter)var6;
               ((ActivityInfoSetBinding)var2.getBinding()).vpInfoSet.setAdapter((PagerAdapter)var2.infoSetPagerAdapter);
               ((ActivityInfoSetBinding)var2.getBinding()).vpInfoSet.setOffscreenPageLimit(4);
               BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)var2), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, (Continuation)null) {
                  int label;
                  final InfoSetActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        Continuation var4 = (Continuation)this;
                        this.label = 1;
                        if (DelayKt.delay(1000L, var4) == var3) {
                           return var3;
                        }
                     }

                     if (this.this$0.sexPalying && this.this$0.isActive) {
                        this.this$0.startVoice();
                        this.this$0.sexPalying = false;
                     }

                     return Unit.INSTANCE;
                  }
               }), 2, (Object)null);
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().updateInfoInfoData().observe(var1, new InfoSetActivity$$ExternalSyntheticLambda1((Function1)(new Function1<StuInfoUpdate, Unit>(this) {
         final InfoSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(StuInfoUpdate var1) {
            LoginBean var2 = this.this$0.getLoginBean();
            if (var2 != null) {
               var2.setRealGradeId(this.this$0.realGradeId);
            }

            var2 = this.this$0.getLoginBean();
            if (var2 != null) {
               var2.setRealGradeName(this.this$0.realGradeName);
            }

            var2 = this.this$0.getLoginBean();
            if (var2 != null) {
               var2.setStudySection(this.this$0.studySection);
            }

            var2 = this.this$0.getLoginBean();
            if (var2 != null) {
               var2.setChild(var1.isChild());
            }

            LoginBean var4 = this.this$0.getLoginBean();
            var2 = null;
            String var5;
            if (var4 != null) {
               String var3 = this.this$0.selectDate;
               var5 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("selectDate");
                  var5 = null;
               }

               var4.setBirthday(var5);
            }

            LoginBean var6 = this.this$0.getLoginBean();
            if (var6 != null) {
               var6.setGender(String.valueOf(this.this$0.gender));
            }

            var6 = this.this$0.getLoginBean();
            if (var6 != null) {
               var6.setProvinceId(this.this$0.provinceID);
            }

            var6 = this.this$0.getLoginBean();
            if (var6 != null) {
               var6.setCityId(this.this$0.cityID);
            }

            var6 = this.this$0.getLoginBean();
            if (var6 != null) {
               var6.setCountyId(this.this$0.countyID);
            }

            LoginUtils.Companion.saveUserInfo(this.this$0.getLoginBean(), false, (String)null, (String)null);
            TPSKV var7 = TPSKV.INSTANCE;
            var5 = this.this$0.selectDate;
            if (var5 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("selectDate");
               var5 = var2;
            }

            var7.setBirthday(var5);
            TPSKV.INSTANCE.setAge(this.this$0.currentAge);
            TPSKV.INSTANCE.setGender(String.valueOf(this.this$0.gender));
            TPSKV.INSTANCE.setArea(this.this$0.areaName);
            LoginUtils.Companion.toHomeOrOther$default(LoginUtils.Companion, this.this$0.getLoginBean(), (Activity)this.this$0, (LoginActivity)null, false, 8, (Object)null);
            this.this$0.finish();
         }
      })));
   }

   public void initView() {
      ActivityInfoSetBinding var1 = (ActivityInfoSetBinding)this.getBinding();
      var1.setInfoSetViewModel(this.getViewModel());
      ImageView var2 = var1.ivInfosetBack;
      View.OnClickListener var3 = (View.OnClickListener)this;
      var2.setOnClickListener(var3);
      var1.vpInfoSet.addOnPageChangeListener((ViewPager.OnPageChangeListener)this);
      var1.ivInfosetLaststep.setOnClickListener(var3);
      var1.tvInfosetNextstep.setOnClickListener(var3);
      this.applyTheme();
   }

   public void onBackPressed() {
      DeskTopCommonDialog var3 = this.dialog;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.isShowing()) {
            var1 = true;
         }
      }

      if (var1 ^ true) {
         this.showBackDialog();
      }

   }

   public void onClick(View var1) {
      Intrinsics.checkNotNullParameter(var1, "v");
      int var2 = var1.getId();
      if (var2 == R.id.iv_infoset_back) {
         this.showBackDialog();
      } else {
         NoScrollViewPager var5;
         if (var2 == R.id.iv_infoset_laststep) {
            this.stopVoice();
            this.stopMediaPlayer();
            var5 = ((ActivityInfoSetBinding)this.getBinding()).vpInfoSet;
            var2 = this.currentPageIndex - 1;
            this.currentPageIndex = var2;
            var5.setCurrentItem(var2);
         } else if (var2 == R.id.tv_infoset_nextstep) {
            if (this.isShouldUpdateAll) {
               this.stopMediaPlayer();
               var2 = this.currentPageIndex;
               Fragment var8 = null;
               InfoSetPagerBaseAdapter var6 = null;
               InfoSetPagerBaseAdapter var9;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 == 3) {
                           var9 = this.infoSetPagerAdapter;
                           if (var9 != null) {
                              var8 = var9.getCurrentFragment();
                           } else {
                              var8 = null;
                           }

                           Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.GradeSetFragment");
                           GradeInfo var10 = ((GradeSetFragment)var8).getCurrentGradeInfo();
                           if (var10 == null) {
                              UIExtsKt.toast$default((Activity)((Activity)this), "请选择年级", 0, 2, (Object)null);
                              SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                              return;
                           }

                           int var3 = var10.getEndAge();
                           var2 = var10.getStartAge();
                           this.realGradeId = var10.getRealGradeId();
                           this.realGradeName = var10.getRealGradeName();
                           this.studySection = var10.getStudySection();
                           int var4 = this.currentAge;
                           if (var4 == 0) {
                              if (var4 != var2 - 1) {
                                 this.showErrorGradeDialog();
                              } else {
                                 this.showOneChanceDialog();
                              }
                           } else if (var4 >= var2 && var4 <= var3) {
                              this.showOneChanceDialog();
                           } else {
                              this.showErrorGradeDialog();
                           }
                        }
                     } else {
                        InfoSetPagerBaseAdapter var7 = this.infoSetPagerAdapter;
                        var8 = var6;
                        if (var7 != null) {
                           var8 = var7.getCurrentFragment();
                        }

                        Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.BirthdaySetFragment");
                        BirthdaySetFragment var11 = (BirthdaySetFragment)var8;
                        var11.stopVoice();
                        this.selectDate = var11.getSelectBirth();
                        this.currentAge = var11.getCurrentAge();
                        var5 = ((ActivityInfoSetBinding)this.getBinding()).vpInfoSet;
                        var2 = this.currentPageIndex + 1;
                        this.currentPageIndex = var2;
                        var5.setCurrentItem(var2);
                     }
                  } else {
                     var6 = this.infoSetPagerAdapter;
                     if (var6 != null) {
                        var8 = var6.getCurrentFragment();
                     }

                     Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.AreaSetFragment");
                     AreaSetFragment var12 = (AreaSetFragment)var8;
                     this.provinceID = var12.getProvinceID();
                     this.cityID = var12.getCityID();
                     this.countyID = var12.getCountyID();
                     this.areaName = var12.getAreaName();
                     var12.stopVoice();
                     var5 = ((ActivityInfoSetBinding)this.getBinding()).vpInfoSet;
                     var2 = this.currentPageIndex + 1;
                     this.currentPageIndex = var2;
                     var5.setCurrentItem(var2);
                  }
               } else {
                  var9 = this.infoSetPagerAdapter;
                  if (var9 == null) {
                     SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                     return;
                  }

                  if (var9 != null) {
                     var8 = var9.getCurrentFragment();
                  } else {
                     var8 = null;
                  }

                  Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.SexSetFragment");
                  SexSetFragment var13 = (SexSetFragment)var8;
                  var2 = var13.getUserSex();
                  this.gender = var2;
                  if (var2 == 0) {
                     UIExtsKt.toast$default((Activity)((Activity)this), "请选择性别", 0, 2, (Object)null);
                  } else {
                     var13.stopVoice();
                     var5 = ((ActivityInfoSetBinding)this.getBinding()).vpInfoSet;
                     var2 = this.currentPageIndex + 1;
                     this.currentPageIndex = var2;
                     var5.setCurrentItem(var2);
                  }
               }
            } else {
               this.stopMediaPlayer();
               this.showOneChanceDialog();
            }
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      super.onDestroy();
      this.mediaPlayerUtil.destroy();
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
   }

   public void onPageSelected(int var1) {
      this.currentPageIndex = var1;
      if (this.isShouldUpdateAll) {
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 == 3 && this.gradePalying) {
                     this.startVoice();
                     this.gradePalying = false;
                  }
               } else if (this.birthdatPalying) {
                  this.startVoice();
                  this.birthdatPalying = false;
               }
            } else if (this.areaPalying) {
               this.startVoice();
               this.areaPalying = false;
            }
         } else if (this.sexPalying) {
            this.startVoice();
            this.sexPalying = false;
         }

         if (var1 == 0) {
            ((ActivityInfoSetBinding)this.getBinding()).ivInfosetLaststep.setVisibility(8);
         } else {
            ((ActivityInfoSetBinding)this.getBinding()).ivInfosetLaststep.setVisibility(0);
         }

         if (var1 == 3) {
            if (this.firsLoad) {
               InfoSetPagerBaseAdapter var2 = this.infoSetPagerAdapter;
               Fragment var3;
               if (var2 != null) {
                  var3 = var2.getCurrentFragment();
               } else {
                  var3 = null;
               }

               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type com.tpln.desktop_login.infoset.GradeSetFragment");
               ((GradeSetFragment)var3).setDatas(this.gradeList);
               this.firsLoad = false;
            }

            ((ActivityInfoSetBinding)this.getBinding()).tvInfosetNextstep.setText((CharSequence)this.getResources().getString(R.string.tpLogin_infoset_submit));
         } else {
            ((ActivityInfoSetBinding)this.getBinding()).tvInfosetNextstep.setText((CharSequence)this.getResources().getString(R.string.next_step));
         }
      } else {
         if (var1 == 0 && this.areaPalying) {
            this.startVoice();
            this.areaPalying = false;
         }

         ((ActivityInfoSetBinding)this.getBinding()).ivInfosetLaststep.setVisibility(8);
         ((ActivityInfoSetBinding)this.getBinding()).tvInfosetNextstep.setText((CharSequence)this.getResources().getString(R.string.tpLogin_infoset_submit));
      }

   }

   protected void onPause() {
      this.isActive = false;
      this.stopMediaPlayer();
      super.onPause();
   }

   public final void setLoginBean(LoginBean var1) {
      this.loginBean = var1;
   }

   public final void startVoice() {
      this.startMediaPlayer("wav/personal/desktop_infoset_0.mp3");
   }

   public final void stopMediaPlayer() {
      this.stopVoice();
      this.mediaPlayerUtil.pause();
   }
}
