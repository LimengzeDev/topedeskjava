package com.tpln.core.exts;

import android.animation.AnimatorSet;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.R.string;
import com.tpln.core.utils.animator.AnimationUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001e\u0010\u0007\u001a\u00020\b*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0001\u001aK\u0010\r\u001a\u00020\u000e\"\b\b\u0000\u0010\u000f*\u00020\t*\u0002H\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u00020\u000e0\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016\u001a?\u0010\r\u001a\u00020\u000e\"\b\b\u0000\u0010\u000f*\u00020\t*\u0002H\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0019\u001aK\u0010\u001a\u001a\u00020\u000e\"\b\b\u0000\u0010\u000f*\u00020\t*\u0002H\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u00020\u000e0\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016\u001a\n\u0010\u001b\u001a\u00020\u000e*\u00020\t\u001a\n\u0010\u001c\u001a\u00020\u000e*\u00020\t\u001a\n\u0010\u001d\u001a\u00020\u0015*\u00020\t\u001a\u0016\u0010\u001e\u001a\u00020\u000e*\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!\u001a\u0016\u0010\"\u001a\u00020\u000e*\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!\u001a\u0012\u0010#\u001a\u00020\u000e*\u00020\t2\u0006\u0010$\u001a\u00020\u0015\u001a\n\u0010%\u001a\u00020\u000e*\u00020\t\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"},
   d2 = {"DEFAULT_DELAY_TIME", "", "getDEFAULT_DELAY_TIME", "()I", "setDEFAULT_DELAY_TIME", "(I)V", "viewClickKey", "animShake", "Landroid/animation/AnimatorSet;", "Landroid/view/View;", "durationTime", "", "repeatCounts", "clickDelay", "", "T", "block", "Lkotlin/Function1;", "delayTime", "tipsWord", "isShowTips", "", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;IIZ)V", "listener", "Landroid/view/View$OnClickListener;", "(Landroid/view/View;Landroid/view/View$OnClickListener;IIZ)V", "clickDelayCheckNet", "gone", "inVisible", "isVisible", "setHtml", "Landroid/widget/TextView;", "txt", "", "setNotNullText", "visibility", "isVisibility", "visible", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ViewKt {
   private static volatile int DEFAULT_DELAY_TIME;
   public static final int viewClickKey = 1029201920;

   // $FF: synthetic method
   public static void $r8$lambda$0gOq_UqNOYuN4PVM1VKfWWKV2gw(View var0, int var1, View.OnClickListener var2, boolean var3, int var4, View var5) {
      clickDelay$lambda-4$lambda-3(var0, var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static void $r8$lambda$FZEIeCwFWN_EHYcQkJHaJsgXqus/* $FF was: $r8$lambda$FZEIeCwFWN-EHYcQkJHaJsgXqus*/(int var0, Function1 var1, boolean var2, int var3, View var4) {
      clickDelayCheckNet$lambda-2(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void $r8$lambda$v9WBs_lFzhmW_M5v_Art43M1V0Q/* $FF was: $r8$lambda$v9WBs-lFzhmW-M5v_Art43M1V0Q*/(int var0, Function1 var1, boolean var2, int var3, View var4) {
      clickDelay$lambda-1(var0, var1, var2, var3, var4);
   }

   public static final AnimatorSet animShake(View var0, long var1, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (new AnimationUtil()).shake(var0, var1, var3);
   }

   // $FF: synthetic method
   public static AnimatorSet animShake$default(View var0, long var1, int var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = 1000L;
      }

      if ((var4 & 2) != 0) {
         var3 = -1;
      }

      return animShake(var0, var1, var3);
   }

   public static final <T extends View> void clickDelay(T var0, View.OnClickListener var1, int var2, int var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "listener");
      var0.setOnClickListener(new ViewKt$$ExternalSyntheticLambda2(var0, var2, var1, var4, var3));
   }

   public static final <T extends View> void clickDelay(T var0, Function1<? super T, Unit> var1, int var2, int var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "block");
      var0.setOnClickListener(new ViewKt$$ExternalSyntheticLambda1(var2, var1, var4, var3));
   }

   // $FF: synthetic method
   public static void clickDelay$default(View var0, View.OnClickListener var1, int var2, int var3, boolean var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = DEFAULT_DELAY_TIME;
      }

      if ((var5 & 4) != 0) {
         var3 = -1;
      }

      if ((var5 & 8) != 0) {
         var4 = true;
      }

      clickDelay(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void clickDelay$default(View var0, Function1 var1, int var2, int var3, boolean var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = DEFAULT_DELAY_TIME;
      }

      if ((var5 & 4) != 0) {
         var3 = -1;
      }

      if ((var5 & 8) != 0) {
         var4 = true;
      }

      clickDelay(var0, var1, var2, var3, var4);
   }

   private static final void clickDelay$lambda_1/* $FF was: clickDelay$lambda-1*/(int var0, Function1 var1, boolean var2, int var3, View var4) {
      Intrinsics.checkNotNullParameter(var1, "$block");
      Long var7 = (Long)var4.getTag(1029201920);
      long var5 = System.currentTimeMillis();
      if (var7 != null && Math.abs(var5 - var7) <= (long)var0) {
         if (var2) {
            var0 = var3;
            if (var3 == -1) {
               var0 = string.please_wait_moment;
            }

            UIExtsKt.globalToast$default(var0, 0, 2, (Object)null);
         }
      } else {
         var4.setTag(1029201920, var5);
         if (var4 == null) {
            NullPointerException var8 = new NullPointerException("null cannot be cast to non-null type T of com.tpln.core.exts.ViewKt.clickDelay$lambda-1");
            SensorsDataAutoTrackHelper.trackViewOnClick(var4);
            throw var8;
         }

         var1.invoke(var4);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var4);
   }

   private static final void clickDelay$lambda_4$lambda_3/* $FF was: clickDelay$lambda-4$lambda-3*/(View var0, int var1, View.OnClickListener var2, boolean var3, int var4, View var5) {
      Intrinsics.checkNotNullParameter(var0, "$this_apply");
      Intrinsics.checkNotNullParameter(var2, "$listener");
      Long var8 = (Long)var0.getTag(1029201920);
      long var6 = System.currentTimeMillis();
      if (var8 != null && Math.abs(var6 - var8) <= (long)var1) {
         if (var3) {
            var1 = var4;
            if (var4 == -1) {
               var1 = string.please_wait_moment;
            }

            UIExtsKt.globalToast$default(var1, 0, 2, (Object)null);
         }
      } else {
         var0.setTag(1029201920, var6);
         var2.onClick(var0);
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var5);
   }

   public static final <T extends View> void clickDelayCheckNet(T var0, Function1<? super T, Unit> var1, int var2, int var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "block");
      var0.setOnClickListener(new ViewKt$$ExternalSyntheticLambda0(var2, var1, var4, var3));
   }

   // $FF: synthetic method
   public static void clickDelayCheckNet$default(View var0, Function1 var1, int var2, int var3, boolean var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = DEFAULT_DELAY_TIME;
      }

      if ((var5 & 4) != 0) {
         var3 = -1;
      }

      if ((var5 & 8) != 0) {
         var4 = true;
      }

      clickDelayCheckNet(var0, var1, var2, var3, var4);
   }

   private static final void clickDelayCheckNet$lambda_2/* $FF was: clickDelayCheckNet$lambda-2*/(int var0, Function1 var1, boolean var2, int var3, View var4) {
      Intrinsics.checkNotNullParameter(var1, "$block");
      if (!NetworkUtilsKt.isNetConnected()) {
         UIExtsKt.globalToast$default(string.no_net_toast, 0, 2, (Object)null);
      } else {
         Long var7 = (Long)var4.getTag(1029201920);
         long var5 = System.currentTimeMillis();
         if (var7 != null && Math.abs(var5 - var7) <= (long)var0) {
            if (var2) {
               var0 = var3;
               if (var3 == -1) {
                  var0 = string.please_wait_moment;
               }

               UIExtsKt.globalToast$default(var0, 0, 2, (Object)null);
            }
         } else {
            var4.setTag(1029201920, var5);
            if (var4 == null) {
               NullPointerException var8 = new NullPointerException("null cannot be cast to non-null type T of com.tpln.core.exts.ViewKt.clickDelayCheckNet$lambda-2");
               SensorsDataAutoTrackHelper.trackViewOnClick(var4);
               throw var8;
            }

            var1.invoke(var4);
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var4);
   }

   public static final int getDEFAULT_DELAY_TIME() {
      return DEFAULT_DELAY_TIME;
   }

   public static final void gone(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setVisibility(8);
   }

   public static final void inVisible(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setVisibility(4);
   }

   public static final boolean isVisible(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final void setDEFAULT_DELAY_TIME(int var0) {
      DEFAULT_DELAY_TIME = var0;
   }

   public static final void setHtml(TextView var0, String var1) {
      if (var0 != null) {
         CharSequence var3;
         label15: {
            if (var1 != null) {
               Spanned var2 = Html.fromHtml(var1);
               if (var2 != null) {
                  var3 = (CharSequence)var2;
                  break label15;
               }
            }

            var3 = (CharSequence)"";
         }

         var0.setText(var3);
      }

   }

   public static final void setNotNullText(TextView var0, String var1) {
      if (var0 != null) {
         var0.setText((CharSequence)var1);
      }

   }

   public static final void visibility(View var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte var2;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var0.setVisibility(var2);
   }

   public static final void visible(View var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.setVisibility(0);
   }
}
