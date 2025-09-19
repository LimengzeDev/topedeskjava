package com.tpln.clauncher.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.view.TimePickerView;
import com.contrarywind.view.WheelView.DividerType;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.activity.AddDailyPlanActivity;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.FragmentDailyPlanListBinding;
import com.tpln.clauncher.dialog.ClockInCancelDialog;
import com.tpln.clauncher.dialog.ClockInCancelWithNoteDialog;
import com.tpln.clauncher.dialog.ClockInEditDialog;
import com.tpln.clauncher.dialog.ClockInResultDialog;
import com.tpln.clauncher.dialog.EditPlanDialog;
import com.tpln.clauncher.view.DailyPlanListView;
import com.tpln.clauncher.view.weekcalendar.entity.CalendarData;
import com.tpln.clauncher.view.weekcalendar.view.WeekCalendar;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0006\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0016\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/fragment/DailyPlanListFragment;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "Lcom/tpln/clauncher/databinding/FragmentDailyPlanListBinding;", "()V", "pvTime", "Lcom/bigkoo/pickerview/view/TimePickerView;", "viewModel", "Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "enableClockIn", "", "getLayoutId", "initData", "", "initObserve", "initTimePickView", "initView", "onDestroy", "onResume", "showEditDialog", "experienceStatus", "item", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanListFragment extends DeskTopUiStateFragment<FragmentDailyPlanListBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private TimePickerView pvTime;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$97xtiblPQAuaUdT0i7TmorT9DKM(Date var0, View var1) {
      initTimePickView$lambda$9(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$TFJUuW7vuLgshCj6HATZs7Sw9l4(Function1 var0, Object var1) {
      initObserve$lambda$6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$UpCEcG9rMGyNHR1OXAUEGtoCcNg(Function1 var0, Object var1) {
      initObserve$lambda$4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$VRwnWDMCu_XWShdLgQR4eyQsCGM/* $FF was: $r8$lambda$VRwnWDMCu-XWShdLgQR4eyQsCGM*/(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$WiJpaoozEsNw8_WtPaRCNSFyWx4/* $FF was: $r8$lambda$WiJpaoozEsNw8-WtPaRCNSFyWx4*/(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$XQuUWK2A_cet_pucophSne3T1cc/* $FF was: $r8$lambda$XQuUWK2A-cet-pucophSne3T1cc*/(Function1 var0, Object var1) {
      initObserve$lambda$3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$YICcSPQwOsuW6hZLzmNEttQZso8(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$dJiR2os1hu6YxgfTgTfOZCUklkg(DailyPlanListFragment var0, CompoundButton var1, boolean var2) {
      initView$lambda$8(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$l4EWdnKlhaPbdKQZclh_aRYeSNE(DailyPlanListFragment var0, View var1) {
      initView$lambda$7(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$qPqrwlVwBQ93kPYBwlHMeGHhx7E(DailyPlanListFragment var0, Ref.ObjectRef var1, View var2) {
      initTimePickView$lambda$11(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$x4ocQrisBpP0JujTx4C57wmqxxw(Function1 var0, Object var1) {
      initObserve$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$y9ioyqW3hxx12IsLkUKUFunExLc(Ref.ObjectRef var0, Date var1) {
      initTimePickView$lambda$10(var0, var1);
   }

   public DailyPlanListFragment() {
      Fragment var2 = (Fragment)this;
      Function0 var1 = (Function0)null;
      this.viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(var2, Reflection.getOrCreateKotlinClass(DailyPlanViewModel.class), (Function0)(new Function0<ViewModelStore>(var2) {
         final Fragment $this_activityViewModels;

         public {
            this.$this_activityViewModels = var1;
         }

         public final ViewModelStore invoke() {
            FragmentActivity var1 = this.$this_activityViewModels.requireActivity();
            Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
            ViewModelStore var2 = var1.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var2, "requireActivity().viewModelStore");
            return var2;
         }
      }), (Function0)(new Function0<ViewModelProvider.Factory>(var2) {
         final Fragment $this_activityViewModels;

         public {
            this.$this_activityViewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            FragmentActivity var1 = this.$this_activityViewModels.requireActivity();
            Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
            return var1.getDefaultViewModelProviderFactory();
         }
      }));
   }

   private final int enableClockIn() {
      String var1 = (new SimpleDateFormat("yyyy-MM-dd")).format(new Date());
      Date var3 = (new SimpleDateFormat("yyyy-MM-dd")).parse(var1);
      WeekCalendar var2 = ((FragmentDailyPlanListBinding)this.getBinding()).weekCalendar;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.weekCalendar");
      String var4 = WeekCalendar.getTheDayOfSelected$default(var2, false, 1, (Object)null);
      Date var5 = (new SimpleDateFormat("yyyy-MM-dd")).parse(var4);
      if (var3.after(var5)) {
         return 1;
      } else {
         return var3.before(var5) ? 2 : 0;
      }
   }

   private final DailyPlanViewModel getViewModel() {
      return (DailyPlanViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$3(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$4(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$5(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$6(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initTimePickView$lambda$10(Ref.ObjectRef var0, Date var1) {
      Intrinsics.checkNotNullParameter(var0, "$selectDate");
      var0.element = var1;
   }

   private static final void initTimePickView$lambda$11(DailyPlanListFragment var0, Ref.ObjectRef var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$selectDate");
      ViewKt.clickDelay$default(var2.findViewById(2131297396), (Function1)(new Function1<TextView, Unit>(var0) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            TimePickerView var2 = this.this$0.pvTime;
            TimePickerView var3 = var2;
            if (var2 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("pvTime");
               var3 = null;
            }

            var3.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default(var2.findViewById(2131297610), (Function1)(new Function1<TextView, Unit>(var1, var0) {
         final Ref.ObjectRef<Date> $selectDate;
         final DailyPlanListFragment this$0;

         {
            this.$selectDate = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Calendar var3 = Calendar.getInstance();
            var3.setTime((Date)this.$selectDate.element);
            ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.showSelectDay(new CalendarData(var3.get(1), var3.get(2) + 1, var3.get(5)));
            this.this$0.getViewModel().getDailyPlan(DateUtil.INSTANCE.format(((Date)this.$selectDate.element).getTime(), "yyyy-MM-dd"));
            TimePickerView var2 = this.this$0.pvTime;
            TimePickerView var4 = var2;
            if (var2 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("pvTime");
               var4 = null;
            }

            var4.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
   }

   private static final void initTimePickView$lambda$9(Date var0, View var1) {
   }

   private static final void initView$lambda$7(DailyPlanListFragment var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.initTimePickView();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void initView$lambda$8(DailyPlanListFragment var0, CompoundButton var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (!var1.isPressed()) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         ((FragmentDailyPlanListBinding)var0.getBinding()).dailyPlanListView.selectAllItem(var2);
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131493025;
   }

   public void initData() {
      ((FragmentDailyPlanListBinding)this.getBinding()).setViewModel(this.getViewModel());
      this.getViewModel().getDailyPlan(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"));
   }

   public void initObserve() {
      MutableLiveData var2 = this.getViewModel().getEditModel();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda9((Function1)(new Function1<Boolean, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Boolean var1) {
            WeekCalendar var2 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
            Intrinsics.checkNotNullExpressionValue(var2, "binding.weekCalendar");
            if (Intrinsics.areEqual(WeekCalendar.getTheDayOfSelected$default(var2, false, 1, (Object)null), DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"))) {
               Intrinsics.checkNotNullExpressionValue(var1, "it");
               if (var1) {
                  ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockIn.setImageResource(2131623981);
               } else {
                  ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockIn.setImageResource(2131623980);
               }

               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockIn.setClickable(true);
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockInCommit.setImageResource(2131623984);
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockInCommit.setClickable(false);
            } else {
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockIn.setImageResource(2131623984);
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockIn.setClickable(false);
            }

         }
      })));
      LDBus.INSTANCE.multiObservers(var1, "update_daily_data", (Function1)(new Function1<Object, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (TextUtils.isEmpty((CharSequence)var1.toString()) || Intrinsics.areEqual(((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.getTheDayOfSelected(true), var1.toString())) {
               DailyPlanViewModel var2 = this.this$0.getViewModel();
               WeekCalendar var3 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.weekCalendar");
               var2.getDailyPlan(WeekCalendar.getTheDayOfSelected$default(var3, false, 1, (Object)null));
            }

         }
      }));
      BaseViewModel var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("daily_plan_list") != null) {
         var3.getMData().remove("daily_plan_list");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("daily_plan_list", var2);
      var2.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda6((Function1)(new Function1<Result<? extends List<? extends DailyPlanItem>>, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends List<DailyPlanItem>> var1) {
            MutableLiveData var3 = this.this$0.getViewModel().getEditModel();
            boolean var2 = false;
            var3.setValue(false);
            ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.closeEditModel();
            DailyPlanListView var4;
            if (var1 instanceof Result.Success) {
               List var5;
               label18: {
                  var4 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView;
                  var5 = (List)((Result.Success)var1).getData();
                  if (var5 != null) {
                     List var7 = CollectionsKt.toMutableList((Collection)var5);
                     var5 = var7;
                     if (var7 != null) {
                        break label18;
                     }
                  }

                  var5 = (List)(new ArrayList());
               }

               var4.addPlans(var5);
            } else {
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.addPlans((List)(new ArrayList()));
            }

            FragmentDailyPlanListBinding var8 = (FragmentDailyPlanListBinding)this.this$0.getBinding();
            var4 = var8.dailyPlanListView;
            CalendarData var6 = var8.weekCalendar.obtainTheDayOfSelected();
            if (var6 != null) {
               var2 = var6.isBefore(var8.weekCalendar.obtainToday());
            }

            var4.setPreToday(var2);
         }
      })));
      BaseViewModel var4 = (BaseViewModel)this.getViewModel();
      if (var4.getMData().get("clock_in_single") != null) {
         var4.getMData().remove("clock_in_single");
      }

      MutableLiveData var5 = new MutableLiveData();
      ((Map)var4.getMData()).put("clock_in_single", var5);
      var5.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda7((Function1)(new Function1<Result<? extends Object>, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends Object> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = true;
            if (var4) {
               LDBus.INSTANCE.sendSpecial("update_daily_data", ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.getTheDayOfSelected(true));
               DailyPlanListFragment var7 = this.this$0;
               UIExtsKt.toast$default((Fragment)var7, var7.getString(2131820652), 0, 2, (Object)null);
            } else if (var1 instanceof Result.Error) {
               Fragment var5 = (Fragment)this.this$0;
               Result.Error var6 = (Result.Error)var1;
               CharSequence var8 = (CharSequence)var6.getMessage();
               boolean var2 = var3;
               if (var8 != null) {
                  if (StringsKt.isBlank(var8)) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }

               String var9;
               if (var2) {
                  var9 = this.this$0.getString(2131820651);
               } else {
                  var9 = var6.getMessage();
               }

               UIExtsKt.toast$default(var5, var9, 0, 2, (Object)null);
            }

         }
      })));
      var4 = (BaseViewModel)this.getViewModel();
      if (var4.getMData().get("update_experience") != null) {
         var4.getMData().remove("update_experience");
      }

      var5 = new MutableLiveData();
      ((Map)var4.getMData()).put("update_experience", var5);
      var5.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda8((Function1)(new Function1<Result<? extends Object>, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends Object> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = true;
            if (var4) {
               LDBus.INSTANCE.sendSpecial("update_daily_data", ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.getTheDayOfSelected(true));
               DailyPlanListFragment var7 = this.this$0;
               UIExtsKt.toast$default((Fragment)var7, var7.getString(2131820729), 0, 2, (Object)null);
            } else if (var1 instanceof Result.Error) {
               Fragment var5 = (Fragment)this.this$0;
               Result.Error var8 = (Result.Error)var1;
               CharSequence var6 = (CharSequence)var8.getMessage();
               boolean var2 = var3;
               if (var6 != null) {
                  if (StringsKt.isBlank(var6)) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }

               String var9;
               if (var2) {
                  var9 = this.this$0.getString(2131820728);
               } else {
                  var9 = var8.getMessage();
               }

               UIExtsKt.toast$default(var5, var9, 0, 2, (Object)null);
            }

         }
      })));
      var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("clock_in_mutiple") != null) {
         var3.getMData().remove("clock_in_mutiple");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("clock_in_mutiple", var2);
      var2.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda5((Function1)(new Function1<Result<? extends Object>, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends Object> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = true;
            if (var4) {
               Context var7 = this.this$0.requireContext();
               Intrinsics.checkNotNullExpressionValue(var7, "requireContext()");
               (new ClockInResultDialog(var7, ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.getSelectUserPlanRule())).show();
               this.this$0.getViewModel().getEditModel().setValue(false);
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.closeEditModel();
               LDBus.INSTANCE.sendSpecial("update_daily_data", ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.getTheDayOfSelected(true));
            } else if (var1 instanceof Result.Error) {
               Fragment var5 = (Fragment)this.this$0;
               Result.Error var8 = (Result.Error)var1;
               CharSequence var6 = (CharSequence)var8.getMessage();
               boolean var2 = var3;
               if (var6 != null) {
                  if (StringsKt.isBlank(var6)) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }

               String var9;
               if (var2) {
                  var9 = this.this$0.getString(2131820651);
               } else {
                  var9 = var8.getMessage();
               }

               UIExtsKt.toast$default(var5, var9, 0, 2, (Object)null);
            }

         }
      })));
      var4 = (BaseViewModel)this.getViewModel();
      if (var4.getMData().get("daily_plan_delete") != null) {
         var4.getMData().remove("daily_plan_delete");
      }

      var5 = new MutableLiveData();
      ((Map)var4.getMData()).put("daily_plan_delete", var5);
      var5.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda10((Function1)(new Function1<Result<? extends Object>, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends Object> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = true;
            if (var4) {
               DailyPlanListFragment var7 = this.this$0;
               UIExtsKt.toast$default((Fragment)var7, var7.getString(2131820719), 0, 2, (Object)null);
               LDBus.INSTANCE.sendSpecial("update_daily_data", ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.getTheDayOfSelected(true));
            } else if (var1 instanceof Result.Error) {
               Fragment var5 = (Fragment)this.this$0;
               Result.Error var8 = (Result.Error)var1;
               CharSequence var6 = (CharSequence)var8.getMessage();
               boolean var2 = var3;
               if (var6 != null) {
                  if (StringsKt.isBlank(var6)) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }

               String var9;
               if (var2) {
                  var9 = this.this$0.getString(2131820718);
               } else {
                  var9 = var8.getMessage();
               }

               UIExtsKt.toast$default(var5, var9, 0, 2, (Object)null);
            }

         }
      })));
      var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("daily_plan_cancel") != null) {
         var3.getMData().remove("daily_plan_cancel");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("daily_plan_cancel", var2);
      var2.observe(var1, new DailyPlanListFragment$$ExternalSyntheticLambda4((Function1)(new Function1<Result<? extends Object>, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends Object> var1) {
            boolean var4 = var1 instanceof Result.Success;
            boolean var3 = true;
            if (var4) {
               LDBus.INSTANCE.sendSpecial("update_daily_data", ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar.getTheDayOfSelected(true));
            } else if (var1 instanceof Result.Error) {
               Fragment var5 = (Fragment)this.this$0;
               Result.Error var6 = (Result.Error)var1;
               CharSequence var7 = (CharSequence)var6.getMessage();
               boolean var2 = var3;
               if (var7 != null) {
                  if (StringsKt.isBlank(var7)) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }

               String var8;
               if (var2) {
                  var8 = this.this$0.getString(2131820636);
               } else {
                  var8 = var6.getMessage();
               }

               UIExtsKt.toast$default(var5, var8, 0, 2, (Object)null);
            }

         }
      })));
   }

   public final void initTimePickView() {
      Calendar var1 = Calendar.getInstance();
      Calendar var4 = Calendar.getInstance();
      Ref.ObjectRef var2 = new Ref.ObjectRef();
      var2.element = var1.getTime();
      Calendar.getInstance().set(1900, 0, 23);
      TimePickerView var3 = (new TimePickerBuilder(this.requireContext(), DailyPlanListFragment$$ExternalSyntheticLambda2.INSTANCE)).setTimeSelectChangeListener(new DailyPlanListFragment$$ExternalSyntheticLambda1(var2)).setLayoutRes(2131493163, new DailyPlanListFragment$$ExternalSyntheticLambda11(this, var2)).setType(new boolean[]{(boolean)1, (boolean)1, (boolean)1, (boolean)0, (boolean)0, (boolean)0}).setLabel(this.getResources().getString(2131821323), this.getResources().getString(2131821322), this.getResources().getString(2131821321), "", "", "").setDividerColor(0).setTextColorCenter(-1).setTextColorOut(Color.parseColor("#999999")).setDate(var4).setOutSideColor(0).setBgColor(0).setDividerType(DividerType.WRAP).setOutSideCancelable(true).setItemVisibleCount(3).setLineSpacingMultiplier(8.0F).build();
      Intrinsics.checkNotNullExpressionValue(var3, "TimePickerBuilder(\n     …(8f)\n            .build()");
      this.pvTime = var3;
      var2 = null;
      TimePickerView var5 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pvTime");
         var5 = null;
      }

      var5.setDate(var4);
      var3 = this.pvTime;
      var5 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pvTime");
         var5 = null;
      }

      var5.setKeyBackCancelable(true);
      var5 = this.pvTime;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pvTime");
         var5 = var2;
      }

      var5.show();
   }

   public void initView() {
      ((FragmentDailyPlanListBinding)this.getBinding()).weekCalendar.setOnShowDialog(new DailyPlanListFragment$$ExternalSyntheticLambda0(this));
      ((FragmentDailyPlanListBinding)this.getBinding()).weekCalendar.setOnDateClickListener((WeekCalendar.OnDateClickListener)(new WeekCalendar.OnDateClickListener(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onDateClick(String var1) {
            Intrinsics.checkNotNullParameter(var1, "time");
            this.this$0.getViewModel().getDailyPlan(var1);
         }
      }));
      ViewKt.clickDelay$default((View)((FragmentDailyPlanListBinding)this.getBinding()).imgClockIn, (Function1)(new Function1<ImageView, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            boolean var2;
            DailyPlanListFragment var5;
            label42: {
               Intrinsics.checkNotNullParameter(var1, "it");
               Iterable var3 = (Iterable)((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.getData();
               var5 = this.this$0;
               if (!(var3 instanceof Collection) || !((Collection)var3).isEmpty()) {
                  Iterator var7 = var3.iterator();

                  while(var7.hasNext()) {
                     DailyPlanItem var4 = (DailyPlanItem)var7.next();
                     if (((FragmentDailyPlanListBinding)var5.getBinding()).dailyPlanListView.isEnableClockIn(var4)) {
                        var2 = false;
                        break label42;
                     }
                  }
               }

               var2 = true;
            }

            if (var2) {
               var5 = this.this$0;
               UIExtsKt.toast$default((Fragment)var5, var5.getString(2131820901), 0, 2, (Object)null);
            } else {
               MutableLiveData var9 = this.this$0.getViewModel().getEditModel();
               Boolean var8 = (Boolean)this.this$0.getViewModel().getEditModel().getValue();
               Boolean var6 = var8;
               if (var8 == null) {
                  var6 = false;
               }

               var9.setValue(var6 ^ true);
               if (Intrinsics.areEqual(this.this$0.getViewModel().getEditModel().getValue(), true)) {
                  ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.openEditModel();
               } else {
                  ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.closeEditModel();
               }

            }
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((FragmentDailyPlanListBinding)this.getBinding()).imgClockInCommit, (Function1)(new Function1<ImageView, Unit>(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            DailyPlanViewModel var6 = this.this$0.getViewModel();
            WeekCalendar var2 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
            Intrinsics.checkNotNullExpressionValue(var2, "binding.weekCalendar");
            String var3 = WeekCalendar.getTheDayOfSelected$default(var2, false, 1, (Object)null);
            List var7 = (List)(new ArrayList());
            Iterator var5 = ((Iterable)((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.getSelectUserPlanRule()).iterator();

            while(var5.hasNext()) {
               DailyPlanItem var4 = (DailyPlanItem)var5.next();
               var7.add(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("planMark", var4.getPlanMark()), TuplesKt.to("planName", var4.getPlanName()), TuplesKt.to("userPlanRuleIds", var4.getUserPlanRuleId())}));
            }

            Unit var8 = Unit.INSTANCE;
            var6.clockInMultiple(var3, var7);
         }
      }), 0, 0, false, 14, (Object)null);
      ((FragmentDailyPlanListBinding)this.getBinding()).cbAll.setOnCheckedChangeListener(new DailyPlanListFragment$$ExternalSyntheticLambda3(this));
      ((FragmentDailyPlanListBinding)this.getBinding()).dailyPlanListView.setViewListener((DailyPlanListView.ViewListener)(new DailyPlanListView.ViewListener(this) {
         final DailyPlanListFragment this$0;

         {
            this.this$0 = var1;
         }

         public void checkAll(boolean var1) {
            ((FragmentDailyPlanListBinding)this.this$0.getBinding()).cbAll.setChecked(var1);
            CheckBox var3 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).cbAll;
            int var2;
            if (var1) {
               var2 = 2131821264;
            } else {
               var2 = 2131821263;
            }

            var3.setText((CharSequence)ResourceUtils.getString(var2));
            if (((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.getSelectUserPlanRule().isEmpty()) {
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockInCommit.setImageResource(2131623984);
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockInCommit.setClickable(false);
            } else {
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockInCommit.setImageResource(2131623980);
               ((FragmentDailyPlanListBinding)this.this$0.getBinding()).imgClockInCommit.setClickable(true);
            }

         }

         public void onClockInClick(DailyPlanItem var1) {
            Intrinsics.checkNotNullParameter(var1, "item");
            int var2 = var1.getPlanStatus();
            boolean var3 = true;
            DailyPlanListFragment var5;
            if (var2 == 1) {
               if (var1.getPlanMark() == 4) {
                  var5 = this.this$0;
                  UIExtsKt.toast$default((Fragment)var5, var5.getString(2131820650), 0, 2, (Object)null);
                  return;
               }

               CharSequence var4 = (CharSequence)var1.getPlanExperience();
               boolean var6 = var3;
               if (var4 != null) {
                  if (StringsKt.isBlank(var4)) {
                     var6 = var3;
                  } else {
                     var6 = false;
                  }
               }

               FragmentActivity var7;
               if (var6) {
                  var7 = this.this$0.requireActivity();
                  Intrinsics.checkNotNullExpressionValue(var7, "requireActivity()");
                  (new ClockInCancelDialog((Context)var7, var1, (Function0)(new Function0<Unit>(this.this$0, var1) {
                     final DailyPlanItem $item;
                     final DailyPlanListFragment this$0;

                     {
                        this.this$0 = var1;
                        this.$item = var2;
                     }

                     public final void invoke() {
                        DailyPlanViewModel var2 = this.this$0.getViewModel();
                        WeekCalendar var1 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
                        Intrinsics.checkNotNullExpressionValue(var1, "binding.weekCalendar");
                        var2.cancelDailyPlan(WeekCalendar.getTheDayOfSelected$default(var1, false, 1, (Object)null), this.$item.getUserPlanRuleId(), this.$item.getPlanMark());
                     }
                  }), (Function0)(new Function0<Unit>(var1, this.this$0) {
                     final DailyPlanItem $item;
                     final DailyPlanListFragment this$0;

                     {
                        this.$item = var1;
                        this.this$0 = var2;
                     }

                     public final void invoke() {
                        this.$item.setPlanExperience("");
                        this.this$0.showEditDialog(1, this.$item);
                     }
                  }))).show();
               } else {
                  var7 = this.this$0.requireActivity();
                  Intrinsics.checkNotNullExpressionValue(var7, "requireActivity()");
                  (new ClockInCancelWithNoteDialog((Context)var7, var1, (Function0)(new Function0<Unit>(this.this$0, var1) {
                     final DailyPlanItem $item;
                     final DailyPlanListFragment this$0;

                     {
                        this.this$0 = var1;
                        this.$item = var2;
                     }

                     public final void invoke() {
                        DailyPlanViewModel var1 = this.this$0.getViewModel();
                        WeekCalendar var2 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
                        Intrinsics.checkNotNullExpressionValue(var2, "binding.weekCalendar");
                        var1.cancelDailyPlan(WeekCalendar.getTheDayOfSelected$default(var2, false, 1, (Object)null), this.$item.getUserPlanRuleId(), this.$item.getPlanMark());
                     }
                  }), (Function0)(new Function0<Unit>(this.this$0, var1) {
                     final DailyPlanItem $item;
                     final DailyPlanListFragment this$0;

                     {
                        this.this$0 = var1;
                        this.$item = var2;
                     }

                     public final void invoke() {
                        this.this$0.showEditDialog(1, this.$item);
                     }
                  }))).show();
               }
            } else if (this.this$0.enableClockIn() == 0) {
               this.this$0.showEditDialog(0, var1);
            } else {
               var5 = this.this$0;
               UIExtsKt.toast$default((Fragment)var5, var5.getString(2131820908), 0, 2, (Object)null);
            }

         }

         public void onDeleteClick(int var1, DailyPlanItem var2) {
            Intrinsics.checkNotNullParameter(var2, "item");
            DailyPlanViewModel var3 = this.this$0.getViewModel();
            WeekCalendar var4 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.weekCalendar");
            var3.deleteDailyPlan(WeekCalendar.getTheDayOfSelected$default(var4, false, 1, (Object)null), var1, var2.getPlanMark(), var2.getUserPlanRuleId());
         }

         public void onEditClick(DailyPlanItem var1) {
            Intrinsics.checkNotNullParameter(var1, "item");
            if (TextUtils.equals((CharSequence)var1.getFrequency(), (CharSequence)"0")) {
               DailyPlanListFragment var2 = this.this$0;
               Intent var3 = new Intent((Context)this.this$0.requireActivity(), AddDailyPlanActivity.class);
               DailyPlanListFragment var4 = this.this$0;
               var3.putExtra("from", 1);
               WeekCalendar var7 = ((FragmentDailyPlanListBinding)var4.getBinding()).weekCalendar;
               Intrinsics.checkNotNullExpressionValue(var7, "binding.weekCalendar");
               var1.setPlanDate(WeekCalendar.getTheDayOfSelected$default(var7, false, 1, (Object)null));
               Unit var8 = Unit.INSTANCE;
               var3.putExtra("plan_item", (Serializable)var1);
               var2.startActivity(var3);
            } else {
               Context var5 = this.this$0.requireContext();
               Intrinsics.checkNotNullExpressionValue(var5, "requireContext()");
               WeekCalendar var6 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
               Intrinsics.checkNotNullExpressionValue(var6, "binding.weekCalendar");
               var1.setPlanDate(WeekCalendar.getTheDayOfSelected$default(var6, false, 1, (Object)null));
               (new EditPlanDialog(var5, var1)).show();
            }

         }
      }));
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final DailyPlanListFragment this$0;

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
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               Continuation var6 = (Continuation)this;
               this.label = 1;
               if (DelayKt.delay(200L, var6) == var3) {
                  return var3;
               }
            }

            CoroutineContext var5 = (CoroutineContext)Dispatchers.getMain();
            Function2 var7 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
               int label;
               final DailyPlanListFragment this$0;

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
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     ((FragmentDailyPlanListBinding)this.this$0.getBinding()).dailyPlanListView.scrollToCurrentTime();
                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            });
            Continuation var4 = (Continuation)this;
            this.label = 2;
            if (BuildersKt.withContext(var5, var7, var4) == var3) {
               return var3;
            } else {
               return Unit.INSTANCE;
            }
         }
      }), 2, (Object)null);
   }

   public void onDestroy() {
      super.onDestroy();
      ((FragmentDailyPlanListBinding)this.getBinding()).dailyPlanListView.onDestroy();
   }

   public void onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack$default("143922495685360512145", MapsKt.mapOf(new Pair[]{TuplesKt.to("code", "143922495685360512145"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
   }

   public final void showEditDialog(int var1, DailyPlanItem var2) {
      Intrinsics.checkNotNullParameter(var2, "item");
      FragmentActivity var3 = this.requireActivity();
      Intrinsics.checkNotNullExpressionValue(var3, "requireActivity()");
      (new ClockInEditDialog((Context)var3, var1, var2, (Function1)(new Function1<String, Unit>(var1, this, var2) {
         final int $experienceStatus;
         final DailyPlanItem $item;
         final DailyPlanListFragment this$0;

         {
            this.$experienceStatus = var1;
            this.this$0 = var2;
            this.$item = var3;
         }

         public final void invoke(String var1) {
            Intrinsics.checkNotNullParameter(var1, "content");
            DailyPlanViewModel var2;
            WeekCalendar var3;
            if (this.$experienceStatus == 0) {
               var2 = this.this$0.getViewModel();
               var3 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.weekCalendar");
               var2.clockInSingle(WeekCalendar.getTheDayOfSelected$default(var3, false, 1, (Object)null), var1, this.$item.getPlanMark(), this.$item.getPlanName(), this.$item.getUserPlanRuleId());
            } else {
               var2 = this.this$0.getViewModel();
               var3 = ((FragmentDailyPlanListBinding)this.this$0.getBinding()).weekCalendar;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.weekCalendar");
               var2.updateExperience(WeekCalendar.getTheDayOfSelected$default(var3, false, 1, (Object)null), var1, this.$item.getPlanMark(), this.$item.getUserPlanRuleId());
            }

         }
      }))).show();
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"},
      d2 = {"Lcom/tpln/clauncher/fragment/DailyPlanListFragment$Companion;", "", "()V", "newInstance", "Lcom/tpln/clauncher/fragment/DailyPlanListFragment;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final DailyPlanListFragment newInstance() {
         return new DailyPlanListFragment();
      }
   }
}
