package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.alibaba.android.arouter.launcher.ARouter;
import com.android.deskclock.provider.Ringtone;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.bean.AlarmTime;
import com.tpln.clauncher.bean.ChosenDay;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.IPlan;
import com.tpln.clauncher.bean.IconCategory;
import com.tpln.clauncher.bean.Plan;
import com.tpln.clauncher.bean.PlanType;
import com.tpln.clauncher.bean.RingtoneDeleGate;
import com.tpln.clauncher.bean.SubmitPlan;
import com.tpln.clauncher.databinding.ActivityAddDailyPlanBinding;
import com.tpln.clauncher.dialog.AlarmMusicDialog;
import com.tpln.clauncher.dialog.AlarmTimeDialog;
import com.tpln.clauncher.dialog.IconDialog;
import com.tpln.clauncher.dialog.PlanRepositoryDialog;
import com.tpln.clauncher.dialog.RepeatDialog;
import com.tpln.clauncher.dialog.TimeDialog;
import com.tpln.clauncher.utils.RepeatMode;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.viewmodel.AddDailyPlanViewModel;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.GlideHelper;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

@Metadata(
   d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020\u000bH\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u000208H\u0002J\b\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020;H\u0016J\b\u0010=\u001a\u00020;H\u0016J\b\u0010>\u001a\u00020;H\u0014J\b\u0010?\u001a\u00020;H\u0002J\b\u0010@\u001a\u00020;H\u0002J\b\u0010A\u001a\u00020;H\u0002J\b\u0010B\u001a\u00020;H\u0002J\u0010\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020;H\u0002J\b\u0010G\u001a\u00020;H\u0002J\u0010\u0010H\u001a\u00020;2\u0006\u0010I\u001a\u00020EH\u0002J\u0010\u0010J\u001a\u00020;2\u0006\u0010D\u001a\u00020KH\u0002J\b\u0010L\u001a\u00020;H\u0002J\b\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u00020PH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b#\u0010$R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b(\u0010)R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b1\u00102¨\u0006Q"},
   d2 = {"Lcom/tpln/clauncher/activity/AddDailyPlanActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAddDailyPlanBinding;", "()V", "alarmMusicDialog", "Lcom/tpln/clauncher/dialog/AlarmMusicDialog;", "getAlarmMusicDialog", "()Lcom/tpln/clauncher/dialog/AlarmMusicDialog;", "alarmMusicDialog$delegate", "Lkotlin/Lazy;", "alarmTime", "", "alarmTimeDialog", "Lcom/tpln/clauncher/dialog/AlarmTimeDialog;", "getAlarmTimeDialog", "()Lcom/tpln/clauncher/dialog/AlarmTimeDialog;", "alarmTimeDialog$delegate", "deprecatedDialog", "com/tpln/clauncher/activity/AddDailyPlanActivity$deprecatedDialog$2$1", "getDeprecatedDialog", "()Lcom/tpln/clauncher/activity/AddDailyPlanActivity$deprecatedDialog$2$1;", "deprecatedDialog$delegate", "editPlan", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "isAlarmOpen", "", "isEnableDateSelect", "isParentVisible", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "kotlin.jvm.PlatformType", "onSureClick", "Landroid/view/View$OnClickListener;", "planRepositoryDialog", "Lcom/tpln/clauncher/dialog/PlanRepositoryDialog;", "getPlanRepositoryDialog", "()Lcom/tpln/clauncher/dialog/PlanRepositoryDialog;", "planRepositoryDialog$delegate", "repeatDialog", "Lcom/tpln/clauncher/dialog/RepeatDialog;", "getRepeatDialog", "()Lcom/tpln/clauncher/dialog/RepeatDialog;", "repeatDialog$delegate", "repeatMode", "Lcom/tpln/clauncher/utils/RepeatMode;", "submitPlan", "Lcom/tpln/clauncher/bean/SubmitPlan;", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getUiTimePoint", "", "time", "initData", "", "initObserve", "initView", "onResume", "reCalculateEndTime", "reCalculateWarnTime", "setAlarmToggleBg", "setParentToggleBg", "setSubmitPlan", "it", "Lcom/tpln/clauncher/bean/IPlan;", "setTimePeriod", "setTimeUI", "setUi", "plan", "showTimeUiByPlanType", "Lcom/tpln/clauncher/bean/PlanType;", "submit", "timeDialog", "Lcom/tpln/clauncher/dialog/TimeDialog;", "transferEditToHistory", "Lcom/tpln/clauncher/bean/HistoryPlan;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AddDailyPlanActivity extends DeskTopUiStateActivity<ActivityAddDailyPlanBinding> {
   private final Lazy alarmMusicDialog$delegate;
   private int alarmTime;
   private final Lazy alarmTimeDialog$delegate;
   private final Lazy deprecatedDialog$delegate;
   private DailyPlanItem editPlan;
   private boolean isAlarmOpen;
   private boolean isEnableDateSelect;
   private boolean isParentVisible;
   private ClockProvider mProvider;
   private final View.OnClickListener onSureClick;
   private final Lazy planRepositoryDialog$delegate;
   private final Lazy repeatDialog$delegate;
   private final RepeatMode repeatMode;
   private final SubmitPlan submitPlan;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$36kzantRrzgrzkCDasuOMUayhyA(Function1 var0, Object var1) {
      initObserve$lambda$6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$8XX2HBpqbLQklNRXdTVsoSq4Cc0(Function1 var0, Object var1) {
      initObserve$lambda$7(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$9fyOgdA8Zf_szbO2BE3_iSzXgdA/* $FF was: $r8$lambda$9fyOgdA8Zf-szbO2BE3_iSzXgdA*/(AddDailyPlanActivity var0, View var1) {
      onSureClick$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$hl47cjBwGKee7inrydmWyKUn6_c/* $FF was: $r8$lambda$hl47cjBwGKee7inrydmWyKUn6-c*/(Function1 var0, Object var1) {
      initObserve$lambda$8(var0, var1);
   }

   public AddDailyPlanActivity() {
      // $FF: Couldn't be decompiled
   }

   private final AlarmMusicDialog getAlarmMusicDialog() {
      return (AlarmMusicDialog)this.alarmMusicDialog$delegate.getValue();
   }

   private final AlarmTimeDialog getAlarmTimeDialog() {
      return (AlarmTimeDialog)this.alarmTimeDialog$delegate.getValue();
   }

   private final <undefinedtype> getDeprecatedDialog() {
      return (<undefinedtype>)this.deprecatedDialog$delegate.getValue();
   }

   private final PlanRepositoryDialog getPlanRepositoryDialog() {
      return (PlanRepositoryDialog)this.planRepositoryDialog$delegate.getValue();
   }

   private final RepeatDialog getRepeatDialog() {
      return (RepeatDialog)this.repeatDialog$delegate.getValue();
   }

   private final String getUiTimePoint(String var1) {
      String var2 = this.getString(2131820964);
      Intrinsics.checkNotNullExpressionValue(var2, "getString(R.string.launcher_time_format_yyyy)");
      var2 = UtilKt.getSpecifiedFormatCurrentTime(var2);
      this.submitPlan.setRulePlanStartDate(var2);
      this.submitPlan.setRulePlanEndDate(var2);
      Intrinsics.checkNotNullExpressionValue(var2, "getSpecifiedFormatCurren…Date = this\n            }");
      return UtilKt.getTimePoint(UtilKt.transformTimestamp(var2, var1));
   }

   private final AddDailyPlanViewModel getViewModel() {
      return (AddDailyPlanViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$6(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$7(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$8(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void onSureClick$lambda$0(AddDailyPlanActivity var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Editable var3 = ((ActivityAddDailyPlanBinding)var0.getBinding()).etPlanName.getText();
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etPlanName.text");
      boolean var2;
      if (StringsKt.trim((CharSequence)var3).length() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         UIExtsKt.toast$default((Activity)var0, var0.getString(2131820897), 0, 2, (Object)null);
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(var0.submitPlan.getRulePlanEndDate());
         var4.append(' ');
         var4.append(var0.submitPlan.getRulePlanEndTime());
         if (UtilKt.compareEndpoint(var4.toString()) && TextUtils.equals((CharSequence)var0.submitPlan.getFrequency(), (CharSequence)"0")) {
            var0.getDeprecatedDialog().show();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else {
            var0.submit();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }
      }
   }

   private final void reCalculateEndTime() {
      if (!TextUtils.equals((CharSequence)this.submitPlan.getFrequency(), (CharSequence)"0")) {
         SubmitPlan var4;
         String var5;
         label22: {
            var4 = this.submitPlan;
            DailyPlanItem var3 = this.editPlan;
            if (var3 != null) {
               Object var2 = null;
               DailyPlanItem var1 = var3;
               if (var3 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("editPlan");
                  var1 = null;
               }

               if (!TextUtils.equals((CharSequence)var1.getRulePlanEndDate(), (CharSequence)this.getString(2131820846))) {
                  var1 = this.editPlan;
                  if (var1 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("editPlan");
                     var1 = (DailyPlanItem)var2;
                  }

                  var5 = var1.getRulePlanEndDate();
                  break label22;
               }
            }

            var5 = this.getString(2131820846);
         }

         var4.setRulePlanEndDate(var5);
      }

   }

   private final void reCalculateWarnTime() {
      List var4;
      label26: {
         String var2 = this.submitPlan.getRulePlanStartTime();
         if (var2 != null) {
            var4 = StringsKt.split$default((CharSequence)var2, new String[]{":"}, false, 0, 6, (Object)null);
            if (var4 != null) {
               Iterable var3 = (Iterable)var4;
               Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
               Iterator var6 = var3.iterator();

               while(var6.hasNext()) {
                  var5.add(Integer.parseInt((String)var6.next()));
               }

               var4 = (List)var5;
               break label26;
            }
         }

         var4 = CollectionsKt.emptyList();
      }

      int var1 = ((Number)var4.get(0)).intValue() * 60 + ((Number)var4.get(1)).intValue() + this.alarmTime;
      if (var1 <= 0) {
         this.submitPlan.setRulePlanWarnTime("00:00");
      } else {
         SubmitPlan var7 = this.submitPlan;
         StringBuilder var8 = new StringBuilder();
         var8.append(UtilKt.format(var1 / 60));
         var8.append(':');
         var8.append(UtilKt.format(var1 % 60));
         var7.setRulePlanWarnTime(var8.toString());
      }

   }

   private final void setAlarmToggleBg() {
      ActivityAddDailyPlanBinding var2 = (ActivityAddDailyPlanBinding)this.getBinding();
      ImageView var3 = var2.ivAlarmToggle;
      int var1;
      if (this.isAlarmOpen) {
         var1 = 2131624130;
      } else {
         var1 = 2131624129;
      }

      var3.setImageResource(var1);
      Group var5 = var2.gAlarm;
      Intrinsics.checkNotNullExpressionValue(var5, "gAlarm");
      View var6 = (View)var5;
      byte var4;
      if (this.isAlarmOpen) {
         var4 = 0;
      } else {
         var4 = 8;
      }

      var6.setVisibility(var4);
   }

   private final void setParentToggleBg() {
      ImageView var2 = ((ActivityAddDailyPlanBinding)this.getBinding()).ivParentToggle;
      int var1;
      if (this.isParentVisible) {
         var1 = 2131624130;
      } else {
         var1 = 2131624129;
      }

      var2.setImageResource(var1);
   }

   private final void setSubmitPlan(IPlan var1) {
      SubmitPlan var2;
      if (var1 instanceof Plan) {
         var2 = this.submitPlan;
         var2.setFrequency("0");
         Plan var3 = (Plan)var1;
         var2.setRuleDailyPlanIcon(var3.getDailyPlanIcon());
         var2.setRulePlanExecutionTime(1500);
         var2.setRulePlanMark(0);
         var2.setRulePlanName(var3.getPlanName());
         var2.setRulePlanVisibleStatus(0);
         var2.setRulePlanWarnDelayTime(0);
         var2.setRulePlanWarnTimeScope(0);
         var2.setRulePlanWarnMusicCode((Integer)null);
         var2.setRulePlanWarnSwitch(0);
      } else if (var1 instanceof HistoryPlan) {
         var2 = this.submitPlan;
         HistoryPlan var4 = (HistoryPlan)var1;
         var2.setFrequency(var4.getFrequency());
         var2.setRuleDailyPlanIcon(String.valueOf(var4.getPlanIconUrl()));
         var2.setRulePlanMark(1);
         var2.setRulePlanName(var4.getPlanName());
         var2.setRulePlanVisibleStatus(var4.getPlanVisibleStatus());
         var2.setRulePlanWarnDelayTime(var4.getPlanWarnDelayTime());
         var2.setRulePlanWarnMusicCode(var4.getPlanWarnMusicCode());
         var2.setRulePlanWarnSwitch(var4.getPlanWarnSwitch());
         var2.setRulePlanStartDate(var4.getRulePlanStartDate());
         var2.setRulePlanStartTime(var4.getPlanStartTime());
         var2.setRulePlanEndDate(var4.getRulePlanEndDate());
         var2.setRulePlanEndTime(var4.getPlanEndTime());
         var2.setUserPlanRuleId(var4.getUserPlanRuleId());
         var2.setRulePlanWarnTimeScope(var4.getPlanWarnTimeScope());
      }

   }

   private final void setTimePeriod() {
      long var1 = System.currentTimeMillis();
      Group var5 = ((ActivityAddDailyPlanBinding)this.getBinding()).gTimer;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.gTimer");
      ViewKt.visible((View)var5);
      TextView var9 = ((ActivityAddDailyPlanBinding)this.getBinding()).tvDotTimer;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.tvDotTimer");
      ViewKt.gone((View)var9);
      var9 = ((ActivityAddDailyPlanBinding)this.getBinding()).tvPeriodStartTimer;
      String var8 = UtilKt.getTimePoint(var1);
      SubmitPlan var7 = this.submitPlan;
      CharSequence var6 = (CharSequence)var8;
      var8 = var8.substring(StringsKt.lastIndexOf$default(var6, " ", 0, false, 6, (Object)null) + 1);
      Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).substring(startIndex)");
      var7.setRulePlanStartTime(var8);
      var7 = this.submitPlan;
      var8 = this.getString(2131820964);
      Intrinsics.checkNotNullExpressionValue(var8, "getString(R.string.launcher_time_format_yyyy)");
      var7.setRulePlanStartDate(UtilKt.getSpecifiedFormatCurrentTime(var8));
      var9.setText(var6);
      var9 = ((ActivityAddDailyPlanBinding)this.getBinding()).tvPeriodEndTimer;
      var1 += 1500000L;
      var8 = UtilKt.getTimePoint(UtilKt.ensureInOneDay(var1));
      var7 = this.submitPlan;
      var6 = (CharSequence)var8;
      var8 = var8.substring(StringsKt.lastIndexOf$default(var6, " ", 0, false, 6, (Object)null) + 1);
      Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).substring(startIndex)");
      var7.setRulePlanEndTime(var8);
      SubmitPlan var11 = this.submitPlan;
      String var10 = this.getString(2131820964);
      Intrinsics.checkNotNullExpressionValue(var10, "getString(R.string.launcher_time_format_yyyy)");
      var11.setRulePlanEndDate(UtilKt.getSpecifiedFormatCurrentTime(var10));
      var7 = this.submitPlan;
      long var3 = (UtilKt.ensureInOneDay(var1) - System.currentTimeMillis()) / (long)1000;
      var1 = (long)60;
      var7.setRulePlanExecutionTime((int)((var3 / var1 + 1L) * var1));
      var9.setText(var6);
   }

   private final void setTimeUI() {
      if (this.editPlan != null) {
         IPlan var4 = (IPlan)this.transferEditToHistory();
         this.setSubmitPlan(var4);
         SubmitPlan var5 = this.submitPlan;
         DailyPlanItem var3 = this.editPlan;
         Object var2 = null;
         DailyPlanItem var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         var5.setRulePlanMark(var1.getPlanMark());
         var5 = this.submitPlan;
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         var5.setPlanDate(var1.getPlanDate());
         var5 = this.submitPlan;
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         var5.setRulePlanStartDate(var1.getPlanDate());
         this.setUi(var4);
         ActivityAddDailyPlanBinding var8 = (ActivityAddDailyPlanBinding)this.getBinding();
         TextView var7 = var8.tvPeriodStartTimer;
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         String var6 = String.valueOf(var1.getPlanDate());
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         var7.setText((CharSequence)UtilKt.getTimePoint(UtilKt.transformTimestamp(var6, var1.getPlanStartTime())));
         var7 = var8.tvPeriodEndTimer;
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         String var9 = String.valueOf(var1.getPlanDate());
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         var7.setText((CharSequence)UtilKt.getTimePoint(UtilKt.transformTimestamp(var9, var1.getPlanEndTime())));
         var3 = this.editPlan;
         var1 = var3;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         this.isEnableDateSelect = TextUtils.equals((CharSequence)var1.getFrequency(), (CharSequence)"0");
         var1 = this.editPlan;
         if (var1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = (DailyPlanItem)var2;
         }

         Integer var10 = var1.getUpdateMethod();
         if (var10 != null && var10 == 0 && !this.isEnableDateSelect) {
            ImageView var11 = ((ActivityAddDailyPlanBinding)this.getBinding()).ivSelectRepeat;
            var11.setImageResource(2131624128);
            var11.setEnabled(false);
         }
      } else {
         this.setTimePeriod();
      }

   }

   private final void setUi(IPlan var1) {
      boolean var3 = var1 instanceof Plan;
      Plan var5 = null;
      Iterable var4 = null;
      String var10;
      ImageView var11;
      TextView var17;
      if (var3) {
         this.isAlarmOpen = false;
         this.isParentVisible = false;
         ActivityAddDailyPlanBinding var6 = (ActivityAddDailyPlanBinding)this.getBinding();
         var6.tvIsRepeat.setText((CharSequence)this.getString(2131820903));
         EditText var7 = var6.etPlanName;
         var5 = (Plan)var1;
         var7.setText((CharSequence)var5.getPlanName());
         var6.tvTextNum.setText((CharSequence)this.getString(2131820936, new Object[]{var5.getPlanName().length()}));
         var17 = var6.tvAlarmMusicSpec;
         Ringtone var8 = (Ringtone)CollectionsKt.firstOrNull(this.mProvider.getRingtone());
         var10 = var4;
         if (var8 != null) {
            var10 = var8.getTitle();
         }

         var17.setText((CharSequence)var10);
         var6.tvAlarmTimeSpec.setText((CharSequence)this.getString(2131820803));
         var11 = var6.ivIconSelector;
         Intrinsics.checkNotNullExpressionValue(var11, "ivIconSelector");
         ImageViewKt.showImage(var11, var5.getDailyPlanIconOrigin());
      } else if (var1 instanceof HistoryPlan) {
         HistoryPlan var16 = (HistoryPlan)var1;
         if (var16.getPlanWarnSwitch() == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.isAlarmOpen = var3;
         if (var16.getPlanVisibleStatus() == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.isParentVisible = var3;
         ActivityAddDailyPlanBinding var18 = (ActivityAddDailyPlanBinding)this.getBinding();
         var18.tvIsRepeat.setText((CharSequence)UtilKt.transformFrequency(var16.getFrequency()));
         var18.etPlanName.setText((CharSequence)var16.getPlanName());
         var18.tvTextNum.setText((CharSequence)this.getString(2131820936, new Object[]{var16.getPlanName().length()}));
         if (this.editPlan == null) {
            var17 = var18.tvAlarmMusicSpec;
            var4 = (Iterable)this.mProvider.getRingtone();
            Collection var12 = (Collection)(new ArrayList());
            Iterator var13 = var4.iterator();

            while(var13.hasNext()) {
               Object var9 = var13.next();
               boolean var2;
               if (((Ringtone)var9).getId() == var16.getPlanWarnMusicCode()) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  var12.add(var9);
               }
            }

            List var14 = (List)var12;
            if (!Boolean.valueOf(true ^ ((Collection)var14).isEmpty())) {
               var14 = null;
            }

            var10 = var5;
            if (var14 != null) {
               Ringtone var15 = (Ringtone)var14.get(0);
               var10 = var5;
               if (var15 != null) {
                  var10 = var15.getTitle();
               }
            }

            var17.setText((CharSequence)var10);
         }

         var18.tvAlarmTimeSpec.setText((CharSequence)UtilKt.transformTime(var16.getPlanWarnTimeScope()));
         var11 = var18.ivIconSelector;
         Intrinsics.checkNotNullExpressionValue(var11, "ivIconSelector");
         ImageViewKt.showImage(var11, var16.getPlanIconUrl());
      }

      this.setAlarmToggleBg();
      this.setParentToggleBg();
   }

   private final void showTimeUiByPlanType(PlanType var1) {
      ActivityAddDailyPlanBinding var2 = (ActivityAddDailyPlanBinding)this.getBinding();
      TextView var3;
      if (var1.isDot()) {
         var3 = var2.tvDotTimer;
         Intrinsics.checkNotNullExpressionValue(var3, "showTimeUiByPlanType$lambda$20$lambda$19");
         ViewKt.visible((View)var3);
         var3.setText((CharSequence)var1.getTimes().get(0));
         Group var4 = var2.gTimer;
         Intrinsics.checkNotNullExpressionValue(var4, "gTimer");
         ViewKt.gone((View)var4);
      } else {
         var3 = var2.tvDotTimer;
         Intrinsics.checkNotNullExpressionValue(var3, "tvDotTimer");
         ViewKt.gone((View)var3);
         Group var5 = var2.gTimer;
         Intrinsics.checkNotNullExpressionValue(var5, "gTimer");
         ViewKt.visible((View)var5);
         var2.tvPeriodStartTimer.setText((CharSequence)var1.getTimes().get(0));
         var2.tvPeriodEndTimer.setText((CharSequence)var1.getTimes().get(1));
      }

   }

   private final void submit() {
      this.reCalculateWarnTime();
      this.reCalculateEndTime();
      DailyPlanItem var2 = this.editPlan;
      if (var2 != null) {
         SubmitPlan var3 = this.submitPlan;
         DailyPlanItem var1 = var2;
         if (var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var1 = null;
         }

         var3.setUpdateMethod(var1.getUpdateMethod());
         this.getViewModel().submitEditPlan(this.submitPlan);
      } else {
         this.getViewModel().submitNewPlan(this.submitPlan);
      }

   }

   private final TimeDialog timeDialog() {
      return new TimeDialog(this.getViewModel(), (FragmentActivity)this, this.submitPlan.getUserPlanRuleId(), this.isEnableDateSelect, (Function1)(new Function1<PlanType, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(PlanType var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.showTimeUiByPlanType(var1);
            SubmitPlan var2 = this.this$0.submitPlan;
            String var3 = (new SimpleDateFormat(this.this$0.getString(2131820964), Locale.CHINA)).format(var1.getCurrentDate());
            var2.setRulePlanStartDate(var3);
            var2.setRulePlanEndDate(var3);
            var3 = (String)var1.getTimes().get(var1.isDot() ^ 1);
            var3 = var3.substring(StringsKt.lastIndexOf$default((CharSequence)var3, " ", 0, false, 6, (Object)null) + 1);
            Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).substring(startIndex)");
            var2.setRulePlanEndTime(var3);
            var3 = (String)var1.getTimes().get(0);
            var3 = var3.substring(StringsKt.lastIndexOf$default((CharSequence)var3, " ", 0, false, 6, (Object)null) + 1);
            Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).substring(startIndex)");
            var2.setRulePlanStartTime(var3);
            var2.setRulePlanExecutionTime(var1.getDuration());
         }
      }));
   }

   private final HistoryPlan transferEditToHistory() {
      DailyPlanItem var11 = this.editPlan;
      Object var10 = null;
      DailyPlanItem var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      long var5 = var9.getId();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var12 = var9.getFrequency();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var13 = var9.getPlanEndTime();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var14 = var9.getPlanStartTime();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      int var4 = var9.getPlanVisibleStatus();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      int var2 = var9.getPlanWarnSwitch();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      int var1 = var9.getPlanWarnMusicCode();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      int var3 = var9.getPlanWarnDelayTime();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var15 = var9.getDailyPlanIcon();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var16 = var9.getPlanName();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var17 = var9.getRulePlanEndDate();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      String var18 = var9.getRulePlanStartDate();
      var11 = this.editPlan;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = null;
      }

      long var7 = var9.getUserPlanRuleId();
      var9 = this.editPlan;
      if (var9 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editPlan");
         var9 = (DailyPlanItem)var10;
      }

      return new HistoryPlan(var5, var12, var13, var14, var4, var2, var1, var3, var15, var16, var17, var18, var7, false, false, var9.getPlanWarnTimeScope(), 24576, (DefaultConstructorMarker)null);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492895;
   }

   public void initData() {
      StringBuilder var1 = new StringBuilder();
      var1.append("当前语言：\n ");
      var1.append(TPSKV.INSTANCE.getLanguage());
      L.d(var1.toString());
      var1 = new StringBuilder();
      var1.append("美国英语：\n ");
      var1.append(Locale.US);
      L.d(var1.toString());
      SensorUtilsKt.bindTrack$default("143922495685361832697", MapsKt.mapOf(new Pair[]{TuplesKt.to("code", "143922495685361832697"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
   }

   public void initObserve() {
      LiveData var2 = this.getViewModel().getIconResult();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new AddDailyPlanActivity$$ExternalSyntheticLambda1((Function1)(new Function1<List<IconCategory>, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<IconCategory> var1) {
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var1, (Continuation)null) {
               final List<IconCategory> $it;
               Object L$0;
               Object L$1;
               int label;
               final AddDailyPlanActivity this$0;

               {
                  this.this$0 = var1;
                  this.$it = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$it, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  List var3;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var3 = (List)this.L$1;
                     AddDailyPlanActivity var10 = (AddDailyPlanActivity)this.L$0;
                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     AddDailyPlanActivity var7 = this.this$0;
                     var3 = this.$it;
                     this.L$0 = var7;
                     this.L$1 = var3;
                     this.label = 1;
                     Continuation var8 = (Continuation)this;
                     SafeContinuation var5 = new SafeContinuation(IntrinsicsKt.intercepted(var8));
                     Continuation var6 = (Continuation)var5;
                     FragmentActivity var16 = (FragmentActivity)var7;
                     Intrinsics.checkNotNullExpressionValue(var3, "it");
                     (new IconDialog(var16, var3, var6)).show();
                     Object var11 = var5.getOrThrow();
                     if (var11 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(var8);
                     }

                     var1 = var11;
                     if (var11 == var4) {
                        return var4;
                     }
                  }

                  AddDailyPlanActivity var12 = this.this$0;
                  String var9 = (String)var1;
                  ImageView var15 = ((ActivityAddDailyPlanBinding)var12.getBinding()).ivIconSelector;
                  Intrinsics.checkNotNullExpressionValue(var15, "binding.ivIconSelector");
                  String var13;
                  if (var9 == null) {
                     var13 = "http://resource.tope365.com/plan/img/icon_moren.png";
                  } else {
                     var13 = var9;
                  }

                  ImageViewKt.showImage(var15, var13);
                  SubmitPlan var14 = var12.submitPlan;
                  var13 = var9;
                  if (var9 == null) {
                     var13 = "http://resource.tope365.com/plan/img/icon_moren.png";
                  }

                  var14.setRuleDailyPlanIcon(var13);
                  return Unit.INSTANCE;
               }
            }), 3, (Object)null);
         }
      })));
      this.getViewModel().submitEditPlanResult().observe(var1, new AddDailyPlanActivity$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends String>, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<String> var1) {
            if (var1 instanceof Result.Success) {
               AddDailyPlanActivity var5 = this.this$0;
               UIExtsKt.toast$default((Activity)var5, var5.getString(2131820844), 0, 2, (Object)null);
               LDBus var4 = LDBus.INSTANCE;
               boolean var2 = Intrinsics.areEqual(this.this$0.submitPlan.getFrequency(), "0");
               String var3 = "";
               String var6 = var3;
               if (var2) {
                  var6 = this.this$0.submitPlan.getPlanDate();
                  if (var6 == null) {
                     var6 = var3;
                  }
               }

               var4.sendSpecial("update_daily_data", var6);
               this.this$0.finish();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().submitNewPlanResult().observe(var1, new AddDailyPlanActivity$$ExternalSyntheticLambda3((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               String var5;
               if (this.this$0.submitPlan.getRulePlanMark() == 1) {
                  var5 = this.this$0.getString(2131820941);
               } else {
                  var5 = this.this$0.getString(2131820935);
               }

               SensorUtilsKt.bindTrack$default("143922495685363055702", MapsKt.mapOf(new Pair[]{TuplesKt.to("plan_type", var5), TuplesKt.to("code", "143922495685363055702"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
               AddDailyPlanActivity var6 = this.this$0;
               UIExtsKt.toast$default((Activity)var6, var6.getString(2131820899), 0, 2, (Object)null);
               LDBus var4 = LDBus.INSTANCE;
               boolean var2 = Intrinsics.areEqual(this.this$0.submitPlan.getFrequency(), "0");
               String var3 = "";
               var5 = var3;
               if (var2) {
                  var5 = this.this$0.submitPlan.getRulePlanStartDate();
                  if (var5 == null) {
                     var5 = var3;
                  }
               }

               var4.sendSpecial("update_daily_data", var5);
               this.this$0.finish();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      UtilKt.addLottieGuideView((Activity)this, CollectionsKt.listOf(new String[]{"07.json", "08.json", "14.json"}));
      ActivityAddDailyPlanBinding var1 = (ActivityAddDailyPlanBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvRepository, (Function1)(new Function1<TextView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getPlanRepositoryDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      ImageView var3 = var1.ivIconSelector;
      GlideHelper var2 = GlideHelper.INSTANCE;
      ((RequestBuilder)Glide.with(var3.getContext()).load("http://resource.tope365.com/plan/img/icon_moren.png").placeholder(2131624123)).into(var3);
      ViewKt.clickDelay$default((View)var3, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getViewModel().getIcon();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default(var1.vTimeBg, (Function1)(new Function1<View, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(View var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.timeDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivSelectRepeat, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getRepeatDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivParentToggle, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            AddDailyPlanActivity var2 = this.this$0;
            var2.isParentVisible = var2.isParentVisible ^ true;
            this.this$0.setParentToggleBg();
            this.this$0.submitPlan.setRulePlanVisibleStatus(this.this$0.isParentVisible);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivAlarmToggle, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            AddDailyPlanActivity var2 = this.this$0;
            var2.isAlarmOpen = var2.isAlarmOpen ^ true;
            this.this$0.setAlarmToggleBg();
            this.this$0.submitPlan.setRulePlanWarnSwitch(this.this$0.isAlarmOpen);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivAlarmMusic, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getAlarmMusicDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvAlarmMusicSpec, (Function1)(new Function1<TextView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getAlarmMusicDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivAlarmTime, (Function1)(new Function1<ImageView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getAlarmTimeDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvAlarmTimeSpec, (Function1)(new Function1<TextView, Unit>(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getAlarmTimeDialog().show();
         }
      }), 0, 0, false, 14, (Object)null);
      EditText var6 = var1.etPlanName;
      Intrinsics.checkNotNullExpressionValue(var6, "etPlanName");
      ((TextView)var6).addTextChangedListener((TextWatcher)(new TextWatcher(var1, this) {
         final ActivityAddDailyPlanBinding $this_apply$inlined;
         final AddDailyPlanActivity this$0;

         public {
            this.$this_apply$inlined = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            TextView var3 = this.$this_apply$inlined.tvTextNum;
            AddDailyPlanActivity var4 = this.this$0;
            Integer var2;
            if (var1 != null) {
               var2 = var1.length();
            } else {
               var2 = null;
            }

            var3.setText((CharSequence)var4.getString(2131820936, new Object[]{var2}));
            this.this$0.submitPlan.setRulePlanName(String.valueOf(var1));
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      }));
      ViewKt.clickDelay$default((View)var1.ivSure, this.onSureClick, 1000, 0, false, 12, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivEditSure, this.onSureClick, 1000, 0, false, 12, (Object)null);
      Intent var7 = this.getIntent();
      var1.setFrom(var7.getIntExtra("from", 0));
      Serializable var4 = var7.getSerializableExtra("plan_item");
      if (var4 != null) {
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type com.tpln.clauncher.bean.DailyPlanItem");
         DailyPlanItem var8 = (DailyPlanItem)var4;
         this.editPlan = var8;
         DailyPlanItem var5 = var8;
         if (var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editPlan");
            var5 = null;
         }

         this.alarmTime = var5.getPlanWarnTimeScope();
      }

      this.setTimeUI();
   }

   protected void onResume() {
      super.onResume();
      this.mProvider.bind((Context)this, (ConnectionCallback)(new ConnectionCallback(this) {
         final AddDailyPlanActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onConnection() {
            TextView var4;
            String var14;
            if (this.this$0.editPlan != null) {
               if (((Collection)this.this$0.mProvider.getRingtone()).isEmpty() ^ true) {
                  TextView var7 = ((ActivityAddDailyPlanBinding)this.this$0.getBinding()).tvAlarmMusicSpec;
                  Iterable var3 = (Iterable)this.this$0.mProvider.getRingtone();
                  AddDailyPlanActivity var8 = this.this$0;
                  Iterator var9 = var3.iterator();

                  Object var12;
                  while(true) {
                     boolean var2 = var9.hasNext();
                     var4 = null;
                     if (!var2) {
                        var12 = null;
                        break;
                     }

                     Object var5 = var9.next();
                     int var1 = ((Ringtone)var5).getId();
                     DailyPlanItem var6 = var8.editPlan;
                     DailyPlanItem var11 = var6;
                     if (var6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editPlan");
                        var11 = null;
                     }

                     boolean var10;
                     if (var1 == var11.getPlanWarnMusicCode()) {
                        var10 = true;
                     } else {
                        var10 = false;
                     }

                     if (var10) {
                        var12 = var5;
                        break;
                     }
                  }

                  Ringtone var13 = (Ringtone)var12;
                  var14 = var4;
                  if (var13 != null) {
                     var14 = var13.getTitle();
                  }

                  var7.setText((CharSequence)var14);
               }
            } else if (((Collection)this.this$0.mProvider.getRingtone()).isEmpty() ^ true) {
               label43: {
                  var4 = ((ActivityAddDailyPlanBinding)this.this$0.getBinding()).tvAlarmMusicSpec;
                  Ringtone var15 = (Ringtone)CollectionsKt.getOrNull(this.this$0.mProvider.getRingtone(), 0);
                  if (var15 != null) {
                     var14 = var15.getTitle();
                     if (var14 != null) {
                        break label43;
                     }
                  }

                  var14 = "";
               }

               var4.setText((CharSequence)var14);
            }

         }

         public void onDisConnection() {
         }
      }));
   }
}
