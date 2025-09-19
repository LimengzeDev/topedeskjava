package com.tpln.clauncher.fragment;

import android.app.Activity;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.bigkoo.pickerview.builder.TimePickerBuilder;
import com.bigkoo.pickerview.view.TimePickerView;
import com.contrarywind.view.WheelView.DividerType;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.FragmentTimeCalendarBinding;
import com.tpln.clauncher.databinding.MainItemDoneDailyPlanBinding;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.view.PieChartView;
import com.tpln.clauncher.view.weekcalendar.entity.CalendarData;
import com.tpln.clauncher.view.weekcalendar.view.WeekCalendar;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.LDBus;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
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
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u001b\u001a\u00020\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\u0006\u0010$\u001a\u00020\u001cJ\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0016J\u0012\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"},
   d2 = {"Lcom/tpln/clauncher/fragment/TimeCalendarFragment;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "Lcom/tpln/clauncher/databinding/FragmentTimeCalendarBinding;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "Lcom/tpln/clauncher/databinding/MainItemDoneDailyPlanBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "setAdapter", "(Lcom/tpln/view/adapter/BaseRVSimpleAdapter;)V", "colorList", "", "", "getColorList", "()Ljava/util/List;", "setColorList", "(Ljava/util/List;)V", "pvTime", "Lcom/bigkoo/pickerview/view/TimePickerView;", "viewModel", "Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "addChartData", "", "list", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "initObserve", "initTimePickView", "initView", "onResume", "timeToInt", "timeStr", "", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TimeCalendarFragment extends DeskTopUiStateFragment<FragmentTimeCalendarBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private BaseRVSimpleAdapter<DailyPlanItem, MainItemDoneDailyPlanBinding> adapter;
   private List<Integer> colorList;
   private TimePickerView pvTime;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$0IAtVJKQIMheZbEu7ya75BBzCDg(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$NJ51DpKVCQ4_LNdDMx_kvsybwmY/* $FF was: $r8$lambda$NJ51DpKVCQ4-LNdDMx-kvsybwmY*/(TimeCalendarFragment var0, Ref.ObjectRef var1, View var2) {
      initTimePickView$lambda$8(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Obknc0eRFAGFaAozmyXAuTQ86Rk(TimeCalendarFragment var0, View var1) {
      initView$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Pd9qKm1XQ5nCboqqTYaUIiwJEe0(Date var0, View var1) {
      initTimePickView$lambda$6(var0, var1);
   }

   // $FF: synthetic method
   public static int $r8$lambda$rPxSJrH8WmZ_q9k9SQcO_eOUZpA/* $FF was: $r8$lambda$rPxSJrH8WmZ_q9k9SQcO-eOUZpA*/(Function2 var0, Object var1, Object var2) {
      return addChartData$lambda$1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$zNUBGcwBGeGXSVUbwP3gNPd3Wks(Ref.ObjectRef var0, Date var1) {
      initTimePickView$lambda$7(var0, var1);
   }

   public TimeCalendarFragment() {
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
      this.colorList = CollectionsKt.mutableListOf(new Integer[]{-14634326, -9952629, -7644672, -3328256, -7771955, -12357307, -7489843, -9728477, -9738461, -6710887});
   }

   private final void addChartData(List<DailyPlanItem> var1) {
      boolean var2;
      if (var1 != null && !var1.isEmpty()) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1 = CollectionsKt.sortedWith((Iterable)var1, new TimeCalendarFragment$$ExternalSyntheticLambda5((Function2)null.INSTANCE));
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tpln.clauncher.bean.DailyPlanItem>");
         var1 = TypeIntrinsics.asMutableList(var1);
      }

      PieChartView var5 = ((FragmentTimeCalendarBinding)this.getBinding()).pieChartView;
      List var6 = (List)(new ArrayList());
      if (var1 != null) {
         Iterator var4 = ((Iterable)var1).iterator();

         int var3;
         for(int var10 = 0; var4.hasNext(); var10 = var3) {
            Object var7 = var4.next();
            var3 = var10 + 1;
            if (var10 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            DailyPlanItem var8 = (DailyPlanItem)var7;
            if (var10 == 0) {
               var6.add(new PieChartView.ItemType("", this.timeToInt(var8.getPlanStartTime()), "", 0));
            }

            PieChartView.ItemType var11 = new PieChartView.ItemType(var8.getPlanName(), this.timeToInt(var8.getPlanEndTime()) - this.timeToInt(var8.getPlanStartTime()), var8.getDailyPlanIcon(), var8.getPlanStatus());
            List var9 = this.colorList;
            var11.setColor(((Number)var9.get(var10 % var9.size())).intValue());
            var6.add(var11);
            if (var10 < var1.size() - 1) {
               var6.add(new PieChartView.ItemType("", this.timeToInt(((DailyPlanItem)var1.get(var3)).getPlanStartTime()) - this.timeToInt(var8.getPlanEndTime()), "", 0));
            } else if (var10 == var1.size() - 1) {
               var6.add(new PieChartView.ItemType("", 1440 - this.timeToInt(var8.getPlanEndTime()), "", 0));
            }
         }
      }

      var5.addItemTypeList(var6);
   }

   private static final int addChartData$lambda$1(Function2 var0, Object var1, Object var2) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      return ((Number)var0.invoke(var1, var2)).intValue();
   }

   private final DailyPlanViewModel getViewModel() {
      return (DailyPlanViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initTimePickView$lambda$6(Date var0, View var1) {
   }

   private static final void initTimePickView$lambda$7(Ref.ObjectRef var0, Date var1) {
      Intrinsics.checkNotNullParameter(var0, "$selectDate");
      var0.element = var1;
   }

   private static final void initTimePickView$lambda$8(TimeCalendarFragment var0, Ref.ObjectRef var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$selectDate");
      ViewKt.clickDelay$default(var2.findViewById(2131297396), (Function1)(new Function1<TextView, Unit>(var0) {
         final TimeCalendarFragment this$0;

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
         final TimeCalendarFragment this$0;

         {
            this.$selectDate = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Calendar var3 = Calendar.getInstance();
            var3.setTime((Date)this.$selectDate.element);
            ((FragmentTimeCalendarBinding)this.this$0.getBinding()).weekCalendar.showSelectDay(new CalendarData(var3.get(1), var3.get(2) + 1, var3.get(5)));
            this.this$0.getViewModel().getDailyPlanCalendar(DateUtil.INSTANCE.format(((Date)this.$selectDate.element).getTime(), "yyyy-MM-dd"));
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

   private static final void initView$lambda$5(TimeCalendarFragment var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.initTimePickView();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private final int timeToInt(String var1) {
      CharSequence var3 = (CharSequence)var1;
      boolean var2;
      if (var3 != null && !StringsKt.isBlank(var3)) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         return 0;
      } else {
         List var4 = StringsKt.split$default(var3, new String[]{":"}, false, 0, 6, (Object)null);
         return Integer.parseInt((String)var4.get(0)) * 60 + Integer.parseInt((String)var4.get(1));
      }
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public final BaseRVSimpleAdapter<DailyPlanItem, MainItemDoneDailyPlanBinding> getAdapter() {
      return this.adapter;
   }

   public final List<Integer> getColorList() {
      return this.colorList;
   }

   public int getLayoutId() {
      return 2131493036;
   }

   public void initData() {
      PieChartView var1 = ((FragmentTimeCalendarBinding)this.getBinding()).pieChartView;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.pieChartView");
      var1.setItemTextSize(18);
      this.getViewModel().getDailyPlanCalendar(DateUtil.INSTANCE.getCurrentDate("yyyy-MM-dd"));
   }

   public void initObserve() {
      LDBus var2 = LDBus.INSTANCE;
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.multiObservers(var1, "update_daily_data", (Function1)(new Function1<Object, Unit>(this) {
         final TimeCalendarFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!TextUtils.isEmpty((CharSequence)var1.toString())) {
               WeekCalendar var2 = ((FragmentTimeCalendarBinding)this.this$0.getBinding()).weekCalendar;
               Intrinsics.checkNotNullExpressionValue(var2, "binding.weekCalendar");
               if (!Intrinsics.areEqual(WeekCalendar.getTheDayOfSelected$default(var2, false, 1, (Object)null), var1.toString())) {
                  return;
               }
            }

            DailyPlanViewModel var4 = this.this$0.getViewModel();
            WeekCalendar var3 = ((FragmentTimeCalendarBinding)this.this$0.getBinding()).weekCalendar;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.weekCalendar");
            var4.getDailyPlanCalendar(WeekCalendar.getTheDayOfSelected$default(var3, false, 1, (Object)null));
         }
      }));
      BaseViewModel var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("daily_plan_calendar") != null) {
         var3.getMData().remove("daily_plan_calendar");
      }

      MutableLiveData var4 = new MutableLiveData();
      ((Map)var3.getMData()).put("daily_plan_calendar", var4);
      var4.observe(var1, new TimeCalendarFragment$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends List<? extends DailyPlanItem>>, Unit>(this) {
         final TimeCalendarFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends List<DailyPlanItem>> var1) {
            boolean var5 = var1 instanceof Result.Success;
            byte var3 = 0;
            if (var5) {
               Result.Success var6 = (Result.Success)var1;
               List var8 = (List)var6.getData();
               int var2;
               if (var8 != null) {
                  var2 = var8.size();
               } else {
                  var2 = 0;
               }

               if (var2 > 0) {
                  this.this$0.addChartData((List)var6.getData());
                  var8 = (List)var6.getData();
                  if (var8 == null) {
                     var8 = null;
                  } else {
                     Iterable var14 = (Iterable)var8;
                     Collection var10 = (Collection)(new ArrayList());
                     Iterator var7 = var14.iterator();

                     while(var7.hasNext()) {
                        Object var15 = var7.next();
                        int var4 = ((DailyPlanItem)var15).getPlanStatus();
                        boolean var11 = true;
                        if (var4 != 1) {
                           var11 = false;
                        }

                        if (var11) {
                           var10.add(var15);
                        }
                     }

                     var8 = (List)var10;
                  }

                  BaseRVSimpleAdapter var16 = this.this$0.getAdapter();
                  if (var16 != null) {
                     var16.setData(var8);
                  }

                  TextView var17 = ((FragmentTimeCalendarBinding)this.this$0.getBinding()).tvDkNum;
                  if (var8 != null) {
                     var2 = var8.size();
                  } else {
                     var2 = 0;
                  }

                  var17.setText((CharSequence)String.valueOf(var2));
                  var17 = ((FragmentTimeCalendarBinding)this.this$0.getBinding()).tvEmpty;
                  if (var8 != null) {
                     var2 = var8.size();
                  } else {
                     var2 = 0;
                  }

                  byte var13;
                  if (var2 > 0) {
                     var13 = 8;
                  } else {
                     var13 = 0;
                  }

                  var17.setVisibility(var13);
                  var2 = var3;
                  if (var8 != null) {
                     var2 = var8.size();
                  }

                  if (var2 > 0) {
                     FragmentActivity var12 = this.this$0.getActivity();
                     if (var12 != null) {
                        UtilKt.addLottieGuideView((Activity)var12, CollectionsKt.listOf("15.json"));
                        return;
                     }
                  }

                  return;
               }
            }

            BaseRVSimpleAdapter var9 = this.this$0.getAdapter();
            if (var9 != null) {
               var9.setData((List)(new ArrayList()));
            }

            ((FragmentTimeCalendarBinding)this.this$0.getBinding()).tvDkNum.setText((CharSequence)"0");
            ((FragmentTimeCalendarBinding)this.this$0.getBinding()).pieChartView.clearData();
            ((FragmentTimeCalendarBinding)this.this$0.getBinding()).tvEmpty.setVisibility(0);
         }
      })));
   }

   public final void initTimePickView() {
      Calendar var1 = Calendar.getInstance();
      Calendar var4 = Calendar.getInstance();
      Ref.ObjectRef var2 = new Ref.ObjectRef();
      var2.element = var1.getTime();
      Calendar.getInstance().set(1900, 0, 23);
      TimePickerView var3 = (new TimePickerBuilder(this.requireContext(), TimeCalendarFragment$$ExternalSyntheticLambda4.INSTANCE)).setTimeSelectChangeListener(new TimeCalendarFragment$$ExternalSyntheticLambda3(var2)).setLayoutRes(2131493163, new TimeCalendarFragment$$ExternalSyntheticLambda2(this, var2)).setType(new boolean[]{(boolean)1, (boolean)1, (boolean)1, (boolean)0, (boolean)0, (boolean)0}).setLabel(this.getResources().getString(2131821323), this.getResources().getString(2131821322), this.getResources().getString(2131821321), "", "", "").setDividerColor(0).setTextColorCenter(-1).setTextColorOut(Color.parseColor("#999999")).setDate(var4).setOutSideColor(0).setBgColor(0).setDividerType(DividerType.WRAP).setOutSideCancelable(true).setItemVisibleCount(3).setLineSpacingMultiplier(8.0F).build();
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
      ((FragmentTimeCalendarBinding)this.getBinding()).weekCalendar.setOnShowDialog(new TimeCalendarFragment$$ExternalSyntheticLambda0(this));
      ((FragmentTimeCalendarBinding)this.getBinding()).weekCalendar.setOnDateClickListener((WeekCalendar.OnDateClickListener)(new WeekCalendar.OnDateClickListener(this) {
         final TimeCalendarFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onDateClick(String var1) {
            Intrinsics.checkNotNullParameter(var1, "time");
            this.this$0.getViewModel().getDailyPlanCalendar(var1);
         }
      }));
      this.adapter = (BaseRVSimpleAdapter)(new BaseRVSimpleAdapter<DailyPlanItem, MainItemDoneDailyPlanBinding>(this, this.requireContext()) {
         final TimeCalendarFragment this$0;

         {
            this.this$0 = var1;
            Intrinsics.checkNotNullExpressionValue(var2, "requireContext()");
         }

         public void bindOtherViewIfNeed(MainItemDoneDailyPlanBinding var1, DailyPlanItem var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "binding");
            Intrinsics.checkNotNullParameter(var2, "item");
            super.bindOtherViewIfNeed((ViewDataBinding)var1, var2, var3);
            View var7 = var1.lineTop;
            byte var5 = 4;
            byte var4;
            if (var3 == 0) {
               var4 = 4;
            } else {
               var4 = 0;
            }

            var7.setVisibility(var4);
            var7 = var1.lineBottom;
            int var6 = this.getData().size();
            boolean var12 = true;
            byte var10;
            if (var3 == var6 - 1) {
               var10 = var5;
            } else {
               var10 = 0;
            }

            var7.setVisibility(var10);
            if (Integer.parseInt((String)StringsKt.split$default((CharSequence)var2.getPlanStartTime(), new String[]{":"}, false, 0, 6, (Object)null).get(0)) < 12) {
               var1.tvApm.setText((CharSequence)this.this$0.getString(2131820605));
               var1.tvApm.setBackgroundResource(2131230809);
            } else {
               var1.tvApm.setText((CharSequence)this.this$0.getString(2131821240));
               var1.tvApm.setBackgroundResource(2131230839);
            }

            ImageView var13 = var1.imgIc;
            Intrinsics.checkNotNullExpressionValue(var13, "binding.imgIc");
            ImageViewKt.showImage(var13, var2.getDailyPlanIcon());
            var1.tvTime.setText((CharSequence)var2.getPlanStartTime());
            var1.tvTime2.setText((CharSequence)var2.getTimeString());
            StringBuilder var8 = new StringBuilder();
            var8.append(this.this$0.getString(2131820813));
            String var14 = var2.getPlanPunchTime().substring(StringsKt.indexOf$default((CharSequence)var2.getPlanPunchTime(), " ", 0, false, 6, (Object)null), StringsKt.lastIndexOf$default((CharSequence)var2.getPlanPunchTime(), ":", 0, false, 6, (Object)null));
            Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String…ing(startIndex, endIndex)");
            var8.append(var14);
            var14 = var8.toString();
            var1.tvPunchTime.setText((CharSequence)var14);
            var1.tvPlanName.setText((CharSequence)var2.getPlanName());
            TextView var9 = var1.tvDkContent;
            CharSequence var15 = (CharSequence)var2.getPlanExperience();
            boolean var11 = var12;
            if (var15 != null) {
               if (StringsKt.isBlank(var15)) {
                  var11 = var12;
               } else {
                  var11 = false;
               }
            }

            if (var11) {
               var9.setVisibility(8);
            } else {
               var9.setText((CharSequence)var2.getPlanExperience());
               var9.setVisibility(0);
            }

         }
      });
      ((FragmentTimeCalendarBinding)this.getBinding()).rclData.setAdapter((RecyclerView.Adapter)this.adapter);
   }

   public void onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack$default("143922495685370419546", MapsKt.mapOf(new Pair[]{TuplesKt.to("code", "143922495685370419546"), TuplesKt.to("userId", TPSKV.INSTANCE.getStudentId())}), false, (SensorType)null, (Function0)null, (Function2)null, 56, (Object)null);
   }

   public final void setAdapter(BaseRVSimpleAdapter<DailyPlanItem, MainItemDoneDailyPlanBinding> var1) {
      this.adapter = var1;
   }

   public final void setColorList(List<Integer> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.colorList = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"},
      d2 = {"Lcom/tpln/clauncher/fragment/TimeCalendarFragment$Companion;", "", "()V", "newInstance", "Lcom/tpln/clauncher/fragment/TimeCalendarFragment;", "app_tclRelease"},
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

      public final TimeCalendarFragment newInstance() {
         return new TimeCalendarFragment();
      }
   }
}
