package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.view.TimePickerView;
import com.contrarywind.view.WheelView.DividerType;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.bean.DetermineStatus;
import com.tpln.clauncher.bean.PlanType;
import com.tpln.clauncher.databinding.DialogTimeSelectBinding;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.viewmodel.AddDailyPlanViewModel;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000*\u0001'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BN\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\u0002\u0010\u0012J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\nH\u0002J\b\u0010,\u001a\u00020\u001dH\u0016J\u0010\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0002H\u0016J\b\u0010/\u001a\u00020\u0011H\u0016J\u0010\u00100\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u00101\u001a\u00020\u0011H\u0002J\b\u00102\u001a\u00020\u0011H\u0002J\u0010\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u000205H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R,\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010 R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(¨\u00066"},
   d2 = {"Lcom/tpln/clauncher/dialog/TimeDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogTimeSelectBinding;", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "activity", "Landroidx/fragment/app/FragmentActivity;", "userPlanRuleId", "", "isEnableDateSelect", "", "block", "Lkotlin/Function1;", "Lcom/tpln/clauncher/bean/PlanType;", "Lkotlin/ParameterName;", "name", "planType", "", "(Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;Landroidx/fragment/app/FragmentActivity;Ljava/lang/Long;ZLkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getBlock", "()Lkotlin/jvm/functions/Function1;", "calendar", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "dateDialog", "Lcom/bigkoo/pickerview/view/TimePickerView;", "duration", "", "formatter", "Lcom/github/gzuliyujiang/wheelview/contract/WheelFormatter;", "()Z", "getUserPlanRuleId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "wheelChangedListener", "com/tpln/clauncher/dialog/TimeDialog$wheelChangedListener$1", "Lcom/tpln/clauncher/dialog/TimeDialog$wheelChangedListener$1;", "getFormatTime", "", "start", "getLayoutId", "initView", "binding", "initWidthHeight", "setDate", "setTimeWheelView", "showDateDialog", "showToast", "it", "Lcom/tpln/clauncher/bean/DetermineStatus;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TimeDialog extends BaseDialog<DialogTimeSelectBinding> {
   private final FragmentActivity activity;
   private final Function1<PlanType, Unit> block;
   private final Calendar calendar;
   private TimePickerView dateDialog;
   private int duration;
   private final WheelFormatter formatter;
   private final boolean isEnableDateSelect;
   private final Long userPlanRuleId;
   private final AddDailyPlanViewModel viewModel;
   private final <undefinedtype> wheelChangedListener;

   // $FF: synthetic method
   public static String $r8$lambda$8n4GF_1Fj7yj8wLORIhzoNFZnhk(Object var0) {
      return formatter$lambda$0(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$QullKwUZQuzz3tYmAxowIRwvk9I(Function1 var0, Object var1) {
      initView$lambda$8(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ZXTH_UgHQfQT9B3QEC8F2GUKVsY(TimeDialog var0, View var1) {
      showDateDialog$lambda$18(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$pL1V9QCMuHtVRw798RtGz2jCmg0(TimeDialog var0, Date var1, View var2) {
      showDateDialog$lambda$17(var0, var1, var2);
   }

   public TimeDialog(AddDailyPlanViewModel var1, FragmentActivity var2, Long var3, boolean var4, Function1<? super PlanType, Unit> var5) {
      Intrinsics.checkNotNullParameter(var1, "viewModel");
      Intrinsics.checkNotNullParameter(var2, "activity");
      Intrinsics.checkNotNullParameter(var5, "block");
      super((Context)var2, 2131886306);
      this.viewModel = var1;
      this.activity = var2;
      this.userPlanRuleId = var3;
      this.isEnableDateSelect = var4;
      this.block = var5;
      this.calendar = Calendar.getInstance();
      this.duration = 25;
      this.formatter = TimeDialog$$ExternalSyntheticLambda3.INSTANCE;
      this.wheelChangedListener = new OnWheelChangedListener(this) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onWheelLoopFinished(WheelView var1) {
         }

         public void onWheelScrollStateChanged(WheelView var1, int var2) {
         }

         public void onWheelScrolled(WheelView var1, int var2) {
         }

         public void onWheelSelected(WheelView var1, int var2) {
            ViewDataBinding var4 = this.this$0.getBinding();
            TimeDialog var6 = this.this$0;
            DialogTimeSelectBinding var9 = (DialogTimeSelectBinding)var4;
            var6.duration = var9.nwvThird.getCurrentPosition() * 60 + var9.nwvFourth.getCurrentPosition() - (var9.nwvFirst.getCurrentPosition() * 60 + var9.nwvSecond.getCurrentPosition());
            TextView var7;
            if (var6.duration < 0) {
               var9.setPositive(false);
               var7 = var9.lTitle.tvOk;
               var7.setEnabled(false);
               var7.setTextColor(Color.parseColor("#FFD0CFE9"));
            } else {
               var2 = var6.duration / 60;
               int var3 = var6.duration % 60;
               TextView var5 = var9.tvTips;
               CharSequence var8;
               if (var2 == 0) {
                  var8 = (CharSequence)var6.getActivity().getString(2131820838, new Object[]{var3});
               } else if (var3 == 0) {
                  var8 = (CharSequence)var6.getActivity().getString(2131820837, new Object[]{var2});
               } else {
                  var8 = (CharSequence)var6.getActivity().getString(2131820836, new Object[]{var2, var3});
               }

               var5.setText(var8);
               var9.setPositive(true);
               var7 = var9.lTitle.tvOk;
               var7.setEnabled(true);
               var7.setTextColor(Color.parseColor("#FF5161FF"));
            }

         }
      };
   }

   // $FF: synthetic method
   public TimeDialog(AddDailyPlanViewModel var1, FragmentActivity var2, Long var3, boolean var4, Function1 var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 4) != 0) {
         var3 = null;
      }

      if ((var6 & 8) != 0) {
         var4 = true;
      }

      this(var1, var2, var3, var4, var5);
   }

   private static final String formatter$lambda$0(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "it");
      Integer var1 = (Integer)var0;
      String var2;
      if (((Number)var0).intValue() < 10) {
         StringBuilder var3 = new StringBuilder();
         var3.append('0');
         var3.append(var0);
         var2 = var3.toString();
      } else {
         var2 = String.valueOf(var0);
      }

      return var2;
   }

   private final String getFormatTime(boolean var1) {
      FragmentActivity var3 = this.activity;
      String var6 = UtilKt.format(this.calendar.get(2) + 1);
      String var4 = UtilKt.format(this.calendar.get(5));
      String var5 = UtilKt.getDayOfWeek(this.calendar.get(7));
      DialogTimeSelectBinding var2 = (DialogTimeSelectBinding)this.getBinding();
      NumberWheelView var8;
      if (var1) {
         var8 = var2.nwvFirst;
      } else {
         var8 = var2.nwvThird;
      }

      String var7 = UtilKt.format(var8.getCurrentPosition());
      if (var1) {
         var8 = ((DialogTimeSelectBinding)this.getBinding()).nwvSecond;
      } else {
         var8 = ((DialogTimeSelectBinding)this.getBinding()).nwvFourth;
      }

      String var9 = var3.getString(2131820848, new Object[]{var6, var4, var5, var7, UtilKt.format(var8.getCurrentPosition())});
      Intrinsics.checkNotNullExpressionValue(var9, "activity.getString(\n    …rrentPosition),\n        )");
      return var9;
   }

   private static final void initView$lambda$8(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final String setDate(Calendar var1) {
      String var2 = TPSKV.INSTANCE.getLanguage();
      String var3;
      if (!Intrinsics.areEqual(var2, "en_US") && !Intrinsics.areEqual(var2, "th_TH")) {
         var3 = this.activity.getString(2131820819, new Object[]{var1.get(1), var1.get(2) + 1, var1.get(5), UtilKt.getDayOfWeek(var1.get(7))});
         Intrinsics.checkNotNullExpressionValue(var3, "activity.getString(\n    …t(Calendar.DAY_OF_WEEK)))");
         return var3;
      } else {
         var3 = this.activity.getString(2131820819, new Object[]{var1.get(5), var1.get(2) + 1, var1.get(1), UtilKt.getDayOfWeek(var1.get(7))});
         Intrinsics.checkNotNullExpressionValue(var3, "activity.getString(\n    …t(Calendar.DAY_OF_WEEK)))");
         return var3;
      }
   }

   private final void setTimeWheelView() {
      Serializable var5 = this.activity.getIntent().getSerializableExtra("plan_item");
      DailyPlanItem var9;
      if (var5 instanceof DailyPlanItem) {
         var9 = (DailyPlanItem)var5;
      } else {
         var9 = null;
      }

      int var1;
      byte var2;
      int var3;
      DialogTimeSelectBinding var6;
      NumberWheelView var7;
      String var8;
      label65: {
         this.calendar.setTime(new Date());
         var6 = (DialogTimeSelectBinding)this.getBinding();
         var3 = this.calendar.get(11);
         var7 = var6.nwvFirst;
         var2 = 23;
         var7.setRange(0, 23, 1);
         var7.setFormatter(this.formatter);
         if (var9 != null) {
            var8 = var9.getPlanStartTime();
            if (var8 != null) {
               var8 = var8.substring(0, 2);
               Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String…ing(startIndex, endIndex)");
               if (var8 != null) {
                  var1 = Integer.parseInt(var8);
                  break label65;
               }
            }
         }

         var1 = var3;
      }

      label59: {
         var7.setDefaultPosition(var1);
         var7.setOnWheelChangedListener((OnWheelChangedListener)this.wheelChangedListener);
         var7 = var6.nwvSecond;
         var7.setRange(0, 59, 1);
         var7.setFormatter(this.formatter);
         if (var9 != null) {
            var8 = var9.getPlanStartTime();
            if (var8 != null) {
               var8 = var8.substring(var8.length() - 2, var8.length());
               Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String…ing(startIndex, endIndex)");
               if (var8 != null) {
                  var1 = Integer.parseInt(var8);
                  break label59;
               }
            }
         }

         var1 = this.calendar.get(12);
      }

      int var4;
      label69: {
         var7.setDefaultPosition(var1);
         var7.setOnWheelChangedListener((OnWheelChangedListener)this.wheelChangedListener);
         this.calendar.add(12, 25);
         var4 = this.calendar.get(11);
         var7 = var6.nwvFourth;
         var7.setRange(0, 59, 1);
         var7.setFormatter(this.formatter);
         if (var9 != null) {
            var8 = var9.getPlanEndTime();
            if (var8 != null) {
               var8 = var8.substring(var8.length() - 2, var8.length());
               Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String…ing(startIndex, endIndex)");
               if (var8 != null) {
                  var1 = Integer.parseInt(var8);
                  break label69;
               }
            }
         }

         if (var3 == 23 && var4 == 0) {
            var1 = 59;
         } else {
            var1 = this.calendar.get(12);
         }
      }

      NumberWheelView var10;
      label70: {
         var7.setDefaultPosition(var1);
         var7.setOnWheelChangedListener((OnWheelChangedListener)this.wheelChangedListener);
         var10 = var6.nwvThird;
         var10.setRange(0, 23, 1);
         var10.setFormatter(this.formatter);
         if (var9 != null) {
            String var11 = var9.getPlanEndTime();
            if (var11 != null) {
               var11 = var11.substring(0, 2);
               Intrinsics.checkNotNullExpressionValue(var11, "this as java.lang.String…ing(startIndex, endIndex)");
               if (var11 != null) {
                  var1 = Integer.parseInt(var11);
                  break label70;
               }
            }
         }

         if (var3 == 23 && var4 == 0) {
            var1 = var2;
         } else {
            var1 = this.calendar.get(11);
         }
      }

      var10.setDefaultPosition(var1);
      var10.setOnWheelChangedListener((OnWheelChangedListener)this.wheelChangedListener);
   }

   private final void showDateDialog() {
      String var2 = TPSKV.INSTANCE.getLanguage();
      boolean var1;
      if (!Intrinsics.areEqual(var2, "en_US") && !Intrinsics.areEqual(var2, "th_TH")) {
         var1 = false;
      } else {
         var1 = true;
      }

      TimePickerView var3 = (new TimePickerBuilder((Context)this.activity, new TimeDialog$$ExternalSyntheticLambda2(this))).setType(new boolean[]{(boolean)1, (boolean)1, (boolean)1, (boolean)0, (boolean)0, (boolean)0}).setLabel(this.activity.getResources().getString(2131821323), this.activity.getResources().getString(2131821322), this.activity.getResources().getString(2131821321), "", "", "").setDividerColor(0).isInternationalWheel(var1).setTextColorCenter(-1).setTextColorOut(Color.parseColor("#999999")).setDate(this.calendar).setOutSideColor(0).setBgColor(0).setOutSideCancelable(false).setDividerType(DividerType.WRAP).setItemVisibleCount(3).setLineSpacingMultiplier(8.0F).setLayoutRes(2131493163, new TimeDialog$$ExternalSyntheticLambda1(this)).build();
      Intrinsics.checkNotNullExpressionValue(var3, "TimePickerBuilder(activi…   }\n            .build()");
      this.dateDialog = var3;
      TimePickerView var4 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("dateDialog");
         var4 = null;
      }

      var4.setKeyBackCancelable(true);
      this.dismiss();
      var4.show();
   }

   private static final void showDateDialog$lambda$17(TimeDialog var0, Date var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      TextView var5 = ((DialogTimeSelectBinding)var0.getBinding()).tvDate;
      Calendar var3 = var0.calendar;
      var3.setTime(var1);
      Unit var4 = Unit.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(var3, "calendar.apply {\n       …time = date\n            }");
      var5.setText((CharSequence)var0.setDate(var3));
   }

   private static final void showDateDialog$lambda$18(TimeDialog var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ViewKt.clickDelay$default(var1.findViewById(2131297396), (Function1)(new Function1<TextView, Unit>(var0) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            TimePickerView var2 = this.this$0.dateDialog;
            TimePickerView var3 = var2;
            if (var2 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("dateDialog");
               var3 = null;
            }

            var3.dismiss();
            this.this$0.show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default(var1.findViewById(2131297610), (Function1)(new Function1<TextView, Unit>(var0) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            TimePickerView var3 = this.this$0.dateDialog;
            Object var2 = null;
            TimePickerView var4 = var3;
            if (var3 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("dateDialog");
               var4 = null;
            }

            var4.dismiss();
            this.this$0.show();
            var4 = this.this$0.dateDialog;
            if (var4 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("dateDialog");
               var4 = (TimePickerView)var2;
            }

            var4.returnData();
         }
      }), 0, 0, false, 14, (Object)null);
   }

   private final void showToast(DetermineStatus var1) {
      Toast var6 = new Toast(this.getContext().getApplicationContext());
      var6.setDuration(0);
      var6.setGravity(17, 0, 0);
      LayoutInflater var5 = LayoutInflater.from(this.getContext());
      String var4 = null;
      View var8 = var5.inflate(2131493204, (ViewGroup)null);
      TextView var7 = (TextView)var8.findViewById(2131297484);
      var7.setLayoutParams((ViewGroup.LayoutParams)(new LinearLayout.LayoutParams(ScreenUtils.dp2px(530.0F), ScreenUtils.dp2px(75.0F))));
      String var14 = CollectionsKt.joinToString$default((Iterable)var1.getPlanNameList(), (CharSequence)"、", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      boolean var2;
      if (var14.length() <= 6) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var4 = var14;
      }

      var14 = var4;
      String var9;
      if (var4 == null) {
         StringBuilder var13 = new StringBuilder();
         var9 = CollectionsKt.joinToString$default((Iterable)var1.getPlanNameList(), (CharSequence)"、", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null).substring(0, 6);
         Intrinsics.checkNotNullExpressionValue(var9, "this as java.lang.String…ing(startIndex, endIndex)");
         var13.append(var9);
         var13.append("...");
         var14 = var13.toString();
      }

      var9 = var7.getContext().getString(2131820962, new Object[]{var14});
      Intrinsics.checkNotNullExpressionValue(var9, "context.getString(\n     …anNames\n                )");
      CharSequence var10 = (CharSequence)var9;
      int var12 = StringsKt.indexOf$default(var10, var14, 0, false, 6, (Object)null);
      int var3 = var14.length();
      SpannableStringBuilder var11 = new SpannableStringBuilder(var10);
      var11.setSpan(new ForegroundColorSpan(Color.parseColor("#FFFD4A4A")), var12, var3 + var12, 17);
      var7.setText((CharSequence)var11);
      var6.setView(var8);
      var6.show();
   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final Function1<PlanType, Unit> getBlock() {
      return this.block;
   }

   public int getLayoutId() {
      return 2131493003;
   }

   public final Long getUserPlanRuleId() {
      return this.userPlanRuleId;
   }

   public final AddDailyPlanViewModel getViewModel() {
      return this.viewModel;
   }

   public void initView(DialogTimeSelectBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.viewModel.determineTimeResult().observe((LifecycleOwner)this.activity, new TimeDialog$$ExternalSyntheticLambda0((Function1)(new Function1<DetermineStatus, Unit>(this) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(DetermineStatus var1) {
            TimeDialog var4;
            if (var1.getDetermineStatus()) {
               this.this$0.dismiss();
               if (!this.this$0.isEnableDateSelect()) {
                  Serializable var5 = this.this$0.getActivity().getIntent().getSerializableExtra("plan_item");
                  if (var5 != null) {
                     var4 = this.this$0;
                     DailyPlanItem var6 = (DailyPlanItem)var5;
                     Calendar var9 = var4.calendar;
                     Date var7 = (new SimpleDateFormat(ResourceUtils.getString(2131820964), Locale.CHINA)).parse(var6.getPlanDate());
                     long var2;
                     if (var7 != null) {
                        var2 = var7.getTime();
                     } else {
                        var2 = 0L;
                     }

                     var9.setTime(new Date(var2));
                  }
               }

               Function1 var10 = this.this$0.getBlock();
               PlanType var8;
               if (this.this$0.duration == 0) {
                  var8 = new PlanType(true, this.this$0.calendar.getTime(), this.this$0.duration * 60, CollectionsKt.listOf(this.this$0.getFormatTime(true)));
               } else {
                  var8 = new PlanType(false, this.this$0.calendar.getTime(), this.this$0.duration * 60, CollectionsKt.listOf(new String[]{this.this$0.getFormatTime(true), this.this$0.getFormatTime(false)}));
               }

               var10.invoke(var8);
            } else {
               var4 = this.this$0;
               Intrinsics.checkNotNullExpressionValue(var1, "it");
               var4.showToast(var1);
            }

         }
      })));
      var1.setPositive(true);
      var1.lTitle.tvTitle.setText((CharSequence)this.activity.getString(2131820958));
      ViewKt.clickDelay$default((View)var1.lTitle.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.lTitle.tvOk, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final DialogTimeSelectBinding $binding;
         final TimeDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            String var2 = (new SimpleDateFormat(this.this$0.getActivity().getString(2131820964), Locale.CHINA)).format(this.this$0.calendar.getTime());
            StringBuilder var4 = new StringBuilder();
            var4.append(var2);
            var4.append(' ');
            var4.append(UtilKt.format(this.$binding.nwvFirst.getCurrentPosition()));
            var4.append(':');
            var4.append(UtilKt.format(this.$binding.nwvSecond.getCurrentPosition()));
            var4.append(":00");
            String var5 = var4.toString();
            StringBuilder var3 = new StringBuilder();
            var3.append(var2);
            var3.append(' ');
            var3.append(UtilKt.format(this.$binding.nwvThird.getCurrentPosition()));
            var3.append(':');
            var3.append(UtilKt.format(this.$binding.nwvFourth.getCurrentPosition()));
            var3.append(":00");
            var2 = var3.toString();
            this.this$0.getViewModel().determineTime(var5, var2, this.this$0.getUserPlanRuleId());
         }
      }), 0, 0, false, 14, (Object)null);
      ImageView var5 = var1.ivSelectTime;
      int var2;
      if (this.isEnableDateSelect) {
         var2 = 2131624127;
      } else {
         var1.ivSelectTime.setEnabled(false);
         var2 = 2131624128;
      }

      var5.setBackgroundResource(var2);
      ViewKt.clickDelay$default((View)var5, (Function1)(new Function1<ImageView, Unit>(this) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.showDateDialog();
         }
      }), 0, 0, false, 14, (Object)null);
      TextView var8 = var1.tvDate;
      Calendar var9;
      if (!this.isEnableDateSelect) {
         Serializable var6 = this.activity.getIntent().getSerializableExtra("plan_item");
         if (var6 != null) {
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type com.tpln.clauncher.bean.DailyPlanItem");
            DailyPlanItem var7 = (DailyPlanItem)var6;
            var9 = this.calendar;
            Date var10 = (new SimpleDateFormat(ResourceUtils.getString(2131820964), Locale.CHINA)).parse(var7.getPlanDate());
            long var3;
            if (var10 != null) {
               var3 = var10.getTime();
            } else {
               var3 = 0L;
            }

            var9.setTime(new Date(var3));
         }
      }

      var9 = this.calendar;
      Intrinsics.checkNotNullExpressionValue(var9, "calendar");
      var8.setText((CharSequence)this.setDate(var9));
      var1.tvDate.setEnabled(this.isEnableDateSelect);
      ViewKt.clickDelay$default((View)var8, (Function1)(new Function1<TextView, Unit>(this) {
         final TimeDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.showDateDialog();
         }
      }), 0, 0, false, 14, (Object)null);
      this.setTimeWheelView();
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.58F);
      Window var2 = this.getWindow();
      WindowManager.LayoutParams var3;
      if (var2 != null) {
         var3 = var2.getAttributes();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var3.gravity = 80;
      }

      var2 = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final boolean isEnableDateSelect() {
      return this.isEnableDateSelect;
   }
}
