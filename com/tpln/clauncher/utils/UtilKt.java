package com.tpln.clauncher.utils;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ImageView.ScaleType;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.theme.ThemeExpandKt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000H\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005\u001a\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000e\u001a\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e\u001a\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0001\u001a\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0001\u001a\u0016\u0010#\u001a\n $*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u001f\u001a\u00020\u0005\u001a\u000e\u0010%\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u000e\u001a\b\u0010&\u001a\u00020\u000eH\u0002\u001a\u0010\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010(\u001a\u00020\u0005\u001a\u000e\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0001\u001a\u0016\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005\u001ah\u0010.\u001a\u00020/*\u0002002\u0006\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u00052\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020/\u0018\u0001042\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020/\u0018\u0001042\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u00020\u00192\b\b\u0002\u00109\u001a\u00020\u00012\b\b\u0002\u0010:\u001a\u00020\u0019\u001a\u0018\u0010.\u001a\u00020/*\u0002002\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050<\u001aB\u0010.\u001a\u00020/*\u00020=2\u0006\u00101\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u00020\u00192\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020/\u0018\u0001042\b\b\u0002\u00109\u001a\u00020\u00012\b\b\u0002\u0010:\u001a\u00020\u0019\u001a\u0018\u0010.\u001a\u00020/*\u00020=2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050<\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006>"},
   d2 = {"ALARM_CLOSE", "", "ALARM_OPEN", "CUSTOM_PLAN", "DEFAULT_ICON_PARAMS_URL", "", "DEFAULT_ICON_URL", "DELETED_PLAN", "EDIT_EVERYDAY", "EDIT_TODAY", "FROM", "FROM_EDIT", "FROM_NEW", "MINUTE_MILLIS_25", "", "ONE_DAY_MILLIS", "ONE_MINUTE_MILLIS", "PARENT_INVISIBLE", "PARENT_VISIBLE", "PLAN_ITEM", "REFRESH_HISTORY", "REFRESH_WAREHOUSE", "SELECTED_PLAN", "SYSTEM_PLAN", "compareEndpoint", "", "endPoint", "convertSecondsToHoursMinutes", "seconds", "ensureInOneDay", "timestamp", "format", "num", "getDayOfWeek", "day", "getSpecifiedFormatCurrentTime", "kotlin.jvm.PlatformType", "getTimePoint", "getTodayZeroMillis", "transformFrequency", "frequency", "transformTime", "delayTime", "transformTimestamp", "date", "time", "addLottieGuideView", "", "Landroid/app/Activity;", "jsonName", "content", "onFinish", "Lkotlin/Function0;", "onStart", "marginTop", "", "everShow", "repeatCount", "removed", "jsonList", "", "Landroidx/fragment/app/Fragment;", "app_tclRelease"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class UtilKt {
   public static final int ALARM_CLOSE = 0;
   public static final int ALARM_OPEN = 1;
   public static final int CUSTOM_PLAN = 1;
   public static final String DEFAULT_ICON_PARAMS_URL = "tope365-resource@plan/img/icon_moren.png";
   public static final String DEFAULT_ICON_URL = "http://resource.tope365.com/plan/img/icon_moren.png";
   public static final String DELETED_PLAN = "deleted_plan";
   public static final int EDIT_EVERYDAY = 1;
   public static final int EDIT_TODAY = 0;
   public static final String FROM = "from";
   public static final int FROM_EDIT = 1;
   public static final int FROM_NEW = 0;
   public static final long MINUTE_MILLIS_25 = 1500000L;
   public static final long ONE_DAY_MILLIS = 86400000L;
   public static final long ONE_MINUTE_MILLIS = 60000L;
   public static final int PARENT_INVISIBLE = 0;
   public static final int PARENT_VISIBLE = 1;
   public static final String PLAN_ITEM = "plan_item";
   public static final String REFRESH_HISTORY = "refresh_history";
   public static final String REFRESH_WAREHOUSE = "refresh_warehouse";
   public static final String SELECTED_PLAN = "selected_plan";
   public static final int SYSTEM_PLAN = 0;

   public static final void addLottieGuideView(Activity var0, String var1, String var2, Function0<Unit> var3, Function0<Unit> var4, float var5, boolean var6, int var7, boolean var8) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "jsonName");
      Intrinsics.checkNotNullParameter(var2, "content");
      TPS var11 = TPS.INSTANCE;
      StringBuilder var12 = new StringBuilder();
      var12.append(var1);
      var12.append(TPSKV.INSTANCE.getStudentId());
      if (((Number)var11.get(var12.toString(), 0)).intValue() != 0 && !var6) {
         if (var3 != null) {
            var3.invoke();
         }
      } else {
         if (var4 != null) {
            var4.invoke();
         }

         Context var18 = (Context)var0;
         LottieAnimationView var15 = new LottieAnimationView(var18);
         int var9 = ScreenUtils.getWidth();
         int var10 = ScreenUtils.getHeight();
         FrameLayout.LayoutParams var16 = new FrameLayout.LayoutParams(RangesKt.coerceAtMost(var9, var10), RangesKt.coerceAtLeast(var9, var10));
         if (var5 > 0.0F) {
            var16.topMargin = ScreenUtils.dp2px(var5);
         }

         var15.setLayoutParams((ViewGroup.LayoutParams)var16);
         View var17 = var0.getWindow().getDecorView();
         Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type android.view.ViewGroup");
         ViewGroup var13 = (ViewGroup)var17;
         var17 = (View)var15;
         var13.addView(var17);
         var15.setScaleType(ScaleType.FIT_XY);
         ThemeExpandKt.setCustomImageAndAnimationDelegate(var15, var1, "images");
         var15.setRepeatCount(var7);
         TextView var19 = new TextView(var18);
         FrameLayout.LayoutParams var20 = new FrameLayout.LayoutParams(-2, -2);
         var20.gravity = 17;
         var20.topMargin = ScreenUtils.dp2px(-135.0F);
         var19.setLayoutParams((ViewGroup.LayoutParams)var20);
         var19.setText((CharSequence)var2);
         var19.setTextSize(16.0F);
         var19.setTextColor(-1);
         Animator.AnimatorListener var14 = new Animator.AnimatorListener(var2, var0, var19, var8, var15, var1, var3) {
            final String $content;
            final String $jsonName;
            final Activity $let;
            final LottieAnimationView $lottieAnimationView;
            final Function0<Unit> $onFinish;
            final boolean $removed;
            final TextView $textView;

            {
               this.$content = var1;
               this.$let = var2;
               this.$textView = var3;
               this.$removed = var4;
               this.$lottieAnimationView = var5;
               this.$jsonName = var6;
               this.$onFinish = var7;
            }

            public void onAnimationCancel(Animator var1) {
            }

            public void onAnimationEnd(Animator var1) {
               if (this.$removed) {
                  this.$lottieAnimationView.removeAnimatorListener((Animator.AnimatorListener)this);
                  View var3 = this.$let.getWindow().getDecorView();
                  Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.view.ViewGroup");
                  ((ViewGroup)var3).removeView((View)this.$lottieAnimationView);
                  var3 = this.$let.getWindow().getDecorView();
                  Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.view.ViewGroup");
                  ((ViewGroup)var3).removeView((View)this.$textView);
                  TPS var4 = TPS.INSTANCE;
                  StringBuilder var2 = new StringBuilder();
                  var2.append(this.$jsonName);
                  var2.append(TPSKV.INSTANCE.getStudentId());
                  var4.set(var2.toString(), 1);
               }

               Function0 var5 = this.$onFinish;
               if (var5 != null) {
                  var5.invoke();
               }

            }

            public void onAnimationRepeat(Animator var1) {
            }

            public void onAnimationStart(Animator var1) {
               boolean var2;
               if (((CharSequence)this.$content).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  View var3 = this.$let.getWindow().getDecorView();
                  Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.view.ViewGroup");
                  ((ViewGroup)var3).addView((View)this.$textView);
               }

            }
         };
         var15.addAnimatorListener((Animator.AnimatorListener)var14);
         var15.playAnimation();
         ViewKt.clickDelay$default(var17, (Function1)(new Function1<LottieAnimationView, Unit>(var15, var14, var0, var19, var1, var3) {
            final String $jsonName;
            final <undefinedtype> $listener;
            final LottieAnimationView $lottieAnimationView;
            final Function0<Unit> $onFinish;
            final TextView $textView;
            final Activity $this_addLottieGuideView;

            {
               this.$lottieAnimationView = var1;
               this.$listener = var2;
               this.$this_addLottieGuideView = var3;
               this.$textView = var4;
               this.$jsonName = var5;
               this.$onFinish = var6;
            }

            public final void invoke(LottieAnimationView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.$lottieAnimationView.removeAnimatorListener((Animator.AnimatorListener)this.$listener);
               View var3 = this.$this_addLottieGuideView.getWindow().getDecorView();
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.view.ViewGroup");
               ((ViewGroup)var3).removeView((View)this.$lottieAnimationView);
               var3 = this.$this_addLottieGuideView.getWindow().getDecorView();
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.view.ViewGroup");
               ((ViewGroup)var3).removeView((View)this.$textView);
               TPS var2 = TPS.INSTANCE;
               StringBuilder var4 = new StringBuilder();
               var4.append(this.$jsonName);
               var4.append(TPSKV.INSTANCE.getStudentId());
               var2.set(var4.toString(), 1);
               Function0 var5 = this.$onFinish;
               if (var5 != null) {
                  var5.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

   }

   public static final void addLottieGuideView(Activity var0, List<String> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "jsonList");
      Iterator var2 = ((Iterable)CollectionsKt.reversed((Iterable)var1)).iterator();

      while(var2.hasNext()) {
         addLottieGuideView$default(var0, (String)var2.next(), (String)null, (Function0)null, (Function0)null, 0.0F, false, 0, false, 254, (Object)null);
      }

   }

   public static final void addLottieGuideView(Fragment var0, String var1, boolean var2, Function0<Unit> var3, int var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "jsonName");
      TPS var9 = TPS.INSTANCE;
      StringBuilder var8 = new StringBuilder();
      var8.append(var1);
      var8.append(TPSKV.INSTANCE.getStudentId());
      if (((Number)var9.get(var8.toString(), 0)).intValue() == 0 || var2) {
         LottieAnimationView var12 = new LottieAnimationView((Context)var0.getActivity());
         int var7 = ScreenUtils.getWidth();
         int var6 = ScreenUtils.getHeight();
         var12.setLayoutParams((ViewGroup.LayoutParams)(new FrameLayout.LayoutParams(RangesKt.coerceAtMost(var7, var6), RangesKt.coerceAtLeast(var7, var6))));
         View var13 = var0.requireActivity().getWindow().getDecorView();
         Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type android.view.ViewGroup");
         ViewGroup var10 = (ViewGroup)var13;
         var13 = (View)var12;
         var10.addView(var13);
         var12.setScaleType(ScaleType.FIT_XY);
         var12.setImageAssetsFolder("images/");
         var12.setAnimation(var1);
         var12.setRepeatCount(var4);
         Animator.AnimatorListener var11 = new Animator.AnimatorListener(var5, var12, var0, var1, var3) {
            final String $jsonName;
            final LottieAnimationView $lottieAnimationView;
            final Function0<Unit> $onFinish;
            final boolean $removed;
            final Fragment $this_addLottieGuideView;

            {
               this.$removed = var1;
               this.$lottieAnimationView = var2;
               this.$this_addLottieGuideView = var3;
               this.$jsonName = var4;
               this.$onFinish = var5;
            }

            public void onAnimationCancel(Animator var1) {
            }

            public void onAnimationEnd(Animator var1) {
               if (this.$removed) {
                  ViewGroup var2;
                  View var5;
                  label26: {
                     this.$lottieAnimationView.removeAnimatorListener((Animator.AnimatorListener)this);
                     FragmentActivity var3 = this.$this_addLottieGuideView.getActivity();
                     var2 = null;
                     if (var3 != null) {
                        Window var4 = var3.getWindow();
                        if (var4 != null) {
                           var5 = var4.getDecorView();
                           break label26;
                        }
                     }

                     var5 = null;
                  }

                  if (var5 instanceof ViewGroup) {
                     var2 = (ViewGroup)var5;
                  }

                  if (var2 != null) {
                     var2.removeView((View)this.$lottieAnimationView);
                  }

                  TPS var6 = TPS.INSTANCE;
                  StringBuilder var7 = new StringBuilder();
                  var7.append(this.$jsonName);
                  var7.append(TPSKV.INSTANCE.getStudentId());
                  var6.set(var7.toString(), 1);
               }

               Function0 var8 = this.$onFinish;
               if (var8 != null) {
                  var8.invoke();
               }

            }

            public void onAnimationRepeat(Animator var1) {
            }

            public void onAnimationStart(Animator var1) {
            }
         };
         var12.addAnimatorListener((Animator.AnimatorListener)var11);
         var12.playAnimation();
         ViewKt.clickDelay$default(var13, (Function1)(new Function1<LottieAnimationView, Unit>(var3, var0, var12, var1, var11) {
            final String $jsonName;
            final <undefinedtype> $listener;
            final LottieAnimationView $lottieAnimationView;
            final Function0<Unit> $onFinish;
            final Fragment $this_addLottieGuideView;

            {
               this.$onFinish = var1;
               this.$this_addLottieGuideView = var2;
               this.$lottieAnimationView = var3;
               this.$jsonName = var4;
               this.$listener = var5;
            }

            public final void invoke(LottieAnimationView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               Function0 var3 = this.$onFinish;
               if (var3 != null) {
                  var3.invoke();
               }

               ViewGroup var2;
               View var6;
               label23: {
                  FragmentActivity var4 = this.$this_addLottieGuideView.getActivity();
                  var2 = null;
                  if (var4 != null) {
                     Window var5 = var4.getWindow();
                     if (var5 != null) {
                        var6 = var5.getDecorView();
                        break label23;
                     }
                  }

                  var6 = null;
               }

               if (var6 instanceof ViewGroup) {
                  var2 = (ViewGroup)var6;
               }

               if (var2 != null) {
                  var2.removeView((View)this.$lottieAnimationView);
               }

               TPS var8 = TPS.INSTANCE;
               StringBuilder var7 = new StringBuilder();
               var7.append(this.$jsonName);
               var7.append(TPSKV.INSTANCE.getStudentId());
               var8.set(var7.toString(), 1);
               this.$lottieAnimationView.removeAnimatorListener((Animator.AnimatorListener)this.$listener);
            }
         }), 0, 0, false, 14, (Object)null);
      }

   }

   public static final void addLottieGuideView(Fragment var0, List<String> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "jsonList");
      Iterator var2 = ((Iterable)CollectionsKt.reversed((Iterable)var1)).iterator();

      while(var2.hasNext()) {
         addLottieGuideView$default(var0, (String)var2.next(), false, (Function0)null, 0, false, 30, (Object)null);
      }

   }

   // $FF: synthetic method
   public static void addLottieGuideView$default(Activity var0, String var1, String var2, Function0 var3, Function0 var4, float var5, boolean var6, int var7, boolean var8, int var9, Object var10) {
      if ((var9 & 2) != 0) {
         var2 = "";
      }

      var10 = null;
      if ((var9 & 4) != 0) {
         var3 = null;
      }

      if ((var9 & 8) != 0) {
         var4 = (Function0)var10;
      }

      if ((var9 & 16) != 0) {
         var5 = 0.0F;
      }

      boolean var11 = false;
      if ((var9 & 32) != 0) {
         var6 = false;
      }

      if ((var9 & 64) != 0) {
         var7 = -1;
      }

      if ((var9 & 128) != 0) {
         var8 = var11;
      }

      addLottieGuideView(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static void addLottieGuideView$default(Fragment var0, String var1, boolean var2, Function0 var3, int var4, boolean var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = false;
      }

      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = -1;
      }

      if ((var6 & 16) != 0) {
         var5 = false;
      }

      addLottieGuideView(var0, var1, var2, var3, var4, var5);
   }

   public static final boolean compareEndpoint(String var0) {
      Intrinsics.checkNotNullParameter(var0, "endPoint");
      boolean var1;
      if ((new Date()).compareTo((new SimpleDateFormat(ResourceUtils.getString(2131820965), Locale.CHINA)).parse(var0)) > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final String convertSecondsToHoursMinutes(long var0) {
      long var4 = (long)3600;
      long var2 = var0 / var4;
      var0 = var0 % var4 / (long)60;
      StringBuilder var6;
      String var7;
      if (var2 == 0L) {
         var6 = new StringBuilder();
         var6.append(var0);
         var6.append("分钟");
         var7 = var6.toString();
      } else if (var0 == 0L) {
         var6 = new StringBuilder();
         var6.append(var2);
         var6.append("小时");
         var7 = var6.toString();
      } else {
         var6 = new StringBuilder();
         var6.append(var2);
         var6.append("小时");
         var6.append(var0);
         var6.append("分钟");
         var7 = var6.toString();
      }

      return var7;
   }

   public static final long ensureInOneDay(long var0) {
      Long var3 = var0;
      boolean var2;
      if (((Number)var3).longValue() < getTodayZeroMillis() + 86400000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         var3 = null;
      }

      if (var3 != null) {
         var0 = var3;
      } else {
         var0 = getTodayZeroMillis() + 86400000L - 60000L;
      }

      return var0;
   }

   public static final String format(int var0) {
      String var2;
      if (var0 < 10) {
         StringBuilder var1 = new StringBuilder();
         var1.append('0');
         var1.append(var0);
         var2 = var1.toString();
      } else {
         var2 = String.valueOf(var0);
      }

      return var2;
   }

   public static final String getDayOfWeek(int var0) {
      Application var1;
      String var2;
      String var3;
      switch (var0) {
         case 1:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820823);
               var3 = var2;
               if (var2 != null) {
                  break;
               }
            }

            var3 = "周日";
            break;
         case 2:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820824);
               var3 = var2;
               if (var2 != null) {
                  break;
               }
            }

            var3 = "周一";
            break;
         case 3:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820825);
               var3 = var2;
               if (var2 != null) {
                  break;
               }
            }

            var3 = "周二";
            break;
         case 4:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820826);
               var3 = var2;
               if (var2 != null) {
                  break;
               }
            }

            var3 = "周三";
            break;
         case 5:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820827);
               var3 = var2;
               if (var2 != null) {
                  break;
               }
            }

            var3 = "周四";
            break;
         case 6:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820828);
               var3 = var2;
               if (var2 != null) {
                  break;
               }
            }

            var3 = "周五";
            break;
         default:
            var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var2 = var1.getString(2131820829);
               var3 = var2;
               if (var2 != null) {
                  return var3;
               }
            }

            var3 = "周六";
      }

      return var3;
   }

   public static final String getSpecifiedFormatCurrentTime(String var0) {
      Intrinsics.checkNotNullParameter(var0, "format");
      return (new SimpleDateFormat(var0, Locale.CHINA)).format(new Date());
   }

   public static final String getTimePoint(long var0) {
      String var4 = (new SimpleDateFormat(ResourceUtils.getString(2131820963), Locale.CHINA)).format(var0);
      Intrinsics.checkNotNullExpressionValue(var4, "SimpleDateFormat(getStri…(\n        timestamp\n    )");
      StringBuilder var5 = new StringBuilder();
      var5.append(' ');
      Calendar var2 = Calendar.getInstance();
      var2.setTime(new Date(var0));
      Unit var3 = Unit.INSTANCE;
      var5.append(getDayOfWeek(var2.get(7)));
      var5.append(' ');
      return StringsKt.replace$default(var4, " ", var5.toString(), false, 4, (Object)null);
   }

   private static final long getTodayZeroMillis() {
      return (System.currentTimeMillis() + (long)TimeZone.getDefault().getRawOffset()) / 86400000L * 86400000L - (long)TimeZone.getDefault().getRawOffset();
   }

   public static final String transformFrequency(String var0) {
      Intrinsics.checkNotNullParameter(var0, "frequency");
      char[] var3 = var0.toCharArray();
      Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).toCharArray()");
      if (var3.length == 1 && var3[0] == '0') {
         return ResourceUtils.getString(2131820903);
      } else if (var3.length == 7) {
         return ResourceUtils.getString(2131820947);
      } else if (var3.length == 2 && var3[0] + var3[1] == 109) {
         return ResourceUtils.getString(2131820949);
      } else {
         String[] var1 = ResourceUtils.getStringArray(2130903042);
         String[] var4 = var1;
         if (var1 == null) {
            var4 = new String[]{""};
         }

         Application var5 = AppManagerKt.getApplication();
         String var6;
         if (var5 != null) {
            String var2 = var5.getString(2131820946);
            var6 = var2;
            if (var2 != null) {
               return CollectionsKt.joinToString$default((Iterable)ArraysKt.toList(var3), (CharSequence)"、", (CharSequence)null, (CharSequence)var6, 0, (CharSequence)null, (Function1)(new Function1<Character, CharSequence>(var4) {
                  final String[] $days;

                  {
                     this.$days = var1;
                  }

                  public final CharSequence invoke(char var1) {
                     return (CharSequence)this.$days[var1 - 49];
                  }
               }), 26, (Object)null);
            }
         }

         var6 = "重复";
         return CollectionsKt.joinToString$default((Iterable)ArraysKt.toList(var3), (CharSequence)"、", (CharSequence)null, (CharSequence)var6, 0, (CharSequence)null, (Function1)(new Function1<Character, CharSequence>(var4) {
            final String[] $days;

            {
               this.$days = var1;
            }

            public final CharSequence invoke(char var1) {
               return (CharSequence)this.$days[var1 - 49];
            }
         }), 26, (Object)null);
      }
   }

   public static final String transformTime(int var0) {
      String[] var5 = ResourceUtils.getStringArray(2130903043);
      String[] var4 = var5;
      if (var5 == null) {
         var4 = new String[]{""};
      }

      int[] var6 = ResourceUtils.getIntArray(2130903044);
      int var2 = 0;
      int[] var7 = var6;
      if (var6 == null) {
         var7 = new int[0];
      }

      int var3 = var7.length;

      for(int var1 = 0; var2 < var3; ++var1) {
         if (var7[var2] == var0) {
            return var4[var1];
         }

         ++var2;
      }

      return "";
   }

   public static final long transformTimestamp(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "date");
      Intrinsics.checkNotNullParameter(var1, "time");
      SimpleDateFormat var4 = new SimpleDateFormat(ResourceUtils.getString(2131820965), Locale.CHINA);
      StringBuilder var5 = new StringBuilder();
      var5.append(var0);
      var5.append(' ');
      var5.append(var1);
      Date var6 = var4.parse(var5.toString());
      long var2;
      if (var6 != null) {
         var2 = var6.getTime();
      } else {
         var2 = 0L;
      }

      return var2;
   }
}
