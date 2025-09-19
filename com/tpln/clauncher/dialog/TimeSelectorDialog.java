package com.tpln.clauncher.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.databinding.LauncherDialogTimeSelectorBinding;
import com.tpln.clauncher.databinding.LauncherItemTimeDayBinding;
import com.tpln.clauncher.databinding.LauncherItemTimeMonthBinding;
import com.tpln.clauncher.view.DayViewHolder;
import com.tpln.clauncher.view.WeekCalendarToast;
import com.tpln.core.exts.ContextKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

@Metadata(
   d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006>?@ABCB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J,\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00072\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007H\u0002J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007H\u0002J\b\u00102\u001a\u00020/H\u0016J\u0010\u00103\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u0002H\u0016J\b\u00105\u001a\u00020\u0014H\u0016J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020 0\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007H\u0002J>\u00107\u001a\u00020\u001426\u0010\r\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000eJ\u0016\u00108\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fJ\u0014\u00109\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007J\u0010\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020\u0014H\u0002R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR>\u0010\r\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0019\u0010\nR!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001d\u0010\nR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000RO\u0010\"\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b#\u0010$R\u0010\u0010&\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b)\u0010*¨\u0006D"},
   d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/LauncherDialogTimeSelectorBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapterList", "", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayAdapter;", "getAdapterList", "()Ljava/util/List;", "adapterList$delegate", "Lkotlin/Lazy;", "confirmListener", "Lkotlin/Function2;", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "Lkotlin/ParameterName;", "name", "start", "end", "", "currentPlanEndTime", "currentPlanStartTime", "monthList", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$MonthBean;", "getMonthList", "monthList$delegate", "monthViewList", "Lcom/tpln/clauncher/databinding/LauncherItemTimeMonthBinding;", "getMonthViewList", "monthViewList$delegate", "planList", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$PlanDuration;", "selectedEnd", "selectedListener", "getSelectedListener", "()Lkotlin/jvm/functions/Function2;", "selectedListener$delegate", "selectedStart", "selectorToast", "Lcom/tpln/clauncher/view/WeekCalendarToast;", "getSelectorToast", "()Lcom/tpln/clauncher/view/WeekCalendarToast;", "selectorToast$delegate", "calculateDayListOfMonth", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayOfMonthBean;", "year", "", "month", "calculateMonthList", "getLayoutId", "initView", "binding", "initWidthHeight", "mergePlans", "setConfirmListener", "setCurrentPlanTime", "setPlanList", "showToast", "message", "", "updatePopupState", "DayAdapter", "DayBean", "DayOfMonthBean", "InPlanState", "MonthBean", "PlanDuration", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TimeSelectorDialog extends BaseDialog<LauncherDialogTimeSelectorBinding> {
   private final Lazy adapterList$delegate;
   private Function2<? super DayBean, ? super DayBean, Unit> confirmListener;
   private DayBean currentPlanEndTime;
   private DayBean currentPlanStartTime;
   private final Lazy monthList$delegate;
   private final Lazy monthViewList$delegate;
   private List<PlanDuration> planList;
   private DayBean selectedEnd;
   private final Lazy selectedListener$delegate;
   private DayBean selectedStart;
   private final Lazy selectorToast$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$Ji2FMGOD2NAw7LPHyLnGJeCtpy8(LauncherDialogTimeSelectorBinding var0, NestedScrollView var1, int var2, int var3, int var4, int var5) {
      initView$lambda$0(var0, var1, var2, var3, var4, var5);
   }

   public TimeSelectorDialog(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.planList = CollectionsKt.emptyList();
      this.monthList$delegate = LazyKt.lazy((Function0)(new Function0<List<? extends MonthBean>>(this) {
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
         }

         public final List<MonthBean> invoke() {
            return this.this$0.calculateMonthList();
         }
      }));
      this.selectorToast$delegate = LazyKt.lazy((Function0)(new Function0<WeekCalendarToast>(var1) {
         final Context $context;

         {
            this.$context = var1;
         }

         public final WeekCalendarToast invoke() {
            return new WeekCalendarToast(this.$context);
         }
      }));
      this.confirmListener = (Function2)null.INSTANCE;
      this.adapterList$delegate = LazyKt.lazy((Function0)(new Function0<List<? extends DayAdapter>>(this) {
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
         }

         public final List<DayAdapter> invoke() {
            return CollectionsKt.listOf(new DayAdapter[]{new DayAdapter((Function0)(new Function0<Pair<? extends DayBean, ? extends DayBean>>(this.this$0) {
               final TimeSelectorDialog this$0;

               {
                  this.this$0 = var1;
               }

               public final Pair<DayBean, DayBean> invoke() {
                  return new Pair(this.this$0.selectedStart, this.this$0.selectedEnd);
               }
            }), this.this$0.getSelectedListener(), this.this$0.currentPlanStartTime), new DayAdapter((Function0)(new Function0<Pair<? extends DayBean, ? extends DayBean>>(this.this$0) {
               final TimeSelectorDialog this$0;

               {
                  this.this$0 = var1;
               }

               public final Pair<DayBean, DayBean> invoke() {
                  return new Pair(this.this$0.selectedStart, this.this$0.selectedEnd);
               }
            }), this.this$0.getSelectedListener(), this.this$0.currentPlanStartTime), new DayAdapter((Function0)(new Function0<Pair<? extends DayBean, ? extends DayBean>>(this.this$0) {
               final TimeSelectorDialog this$0;

               {
                  this.this$0 = var1;
               }

               public final Pair<DayBean, DayBean> invoke() {
                  return new Pair(this.this$0.selectedStart, this.this$0.selectedEnd);
               }
            }), this.this$0.getSelectedListener(), this.this$0.currentPlanStartTime)});
         }
      }));
      this.monthViewList$delegate = LazyKt.lazy((Function0)(new Function0<List<? extends LauncherItemTimeMonthBinding>>(this) {
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
         }

         public final List<LauncherItemTimeMonthBinding> invoke() {
            return CollectionsKt.listOf(new LauncherItemTimeMonthBinding[]{((LauncherDialogTimeSelectorBinding)this.this$0.getBinding()).vMonthFirst, ((LauncherDialogTimeSelectorBinding)this.this$0.getBinding()).vMonthSecond, ((LauncherDialogTimeSelectorBinding)this.this$0.getBinding()).vMonthThird});
         }
      }));
      this.selectedListener$delegate = LazyKt.lazy((Function0)(new Function0<Function2<? super DayBean, ? super DayBean, ? extends Unit>>(this, var1) {
         final Context $context;
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
            this.$context = var2;
         }

         public final Function2<DayBean, DayBean, Unit> invoke() {
            return (Function2)(new Function2<DayBean, DayBean, Unit>(this.this$0, this.$context) {
               final Context $context;
               final TimeSelectorDialog this$0;

               {
                  this.this$0 = var1;
                  this.$context = var2;
               }

               public final void invoke(DayBean var1, DayBean var2) {
                  TimeSelectorDialog var6 = this.this$0;
                  Context var7 = this.$context;
                  Iterator var8 = ((Iterable)var6.getAdapterList()).iterator();

                  boolean var3;
                  while(true) {
                     boolean var5 = var8.hasNext();
                     boolean var4 = true;
                     if (!var5) {
                        var3 = false;
                        break;
                     }

                     label109: {
                        List var9 = ((DayAdapter)var8.next()).getCurrentList();
                        Intrinsics.checkNotNullExpressionValue(var9, "dayAdapter.currentList");
                        Iterable var15 = (Iterable)var9;
                        if (!(var15 instanceof Collection) || !((Collection)var15).isEmpty()) {
                           Iterator var16 = var15.iterator();

                           while(var16.hasNext()) {
                              label87: {
                                 label86: {
                                    DayOfMonthBean var10 = (DayOfMonthBean)var16.next();
                                    if (var10.getInPlanState() != TimeSelectorDialog.InPlanState.None) {
                                       if (Intrinsics.areEqual(var10.getDayBean(), var1) || Intrinsics.areEqual(var10.getDayBean(), var2)) {
                                          break label86;
                                       }

                                       if (var1 != null && var1.before(var10.getDayBean())) {
                                          var3 = true;
                                       } else {
                                          var3 = false;
                                       }

                                       if (var3) {
                                          if (var2 != null && var2.after(var10.getDayBean())) {
                                             var3 = true;
                                          } else {
                                             var3 = false;
                                          }

                                          if (var3) {
                                             break label86;
                                          }
                                       }
                                    }

                                    var3 = false;
                                    break label87;
                                 }

                                 var3 = true;
                              }

                              if (var3) {
                                 var3 = true;
                                 break label109;
                              }
                           }
                        }

                        var3 = false;
                     }

                     if (var3) {
                        var3 = var4;
                        break;
                     }
                  }

                  String var11;
                  if (var3) {
                     var11 = var7.getString(2131820909);
                     Intrinsics.checkNotNullExpressionValue(var11, "context.getString(R.stri…launcher_period_has_plan)");
                     var6.showToast(var11);
                     var6.selectedStart = var2;
                     var6.selectedEnd = null;
                  } else if (var1 != null && var2 != null) {
                     Calendar var14 = TimeSelectorDialogKt.toCalendar(var1);
                     if (Math.abs(TimeSelectorDialogKt.toCalendar(var2).getTimeInMillis() - var14.getTimeInMillis()) / (long)86400000 + 1L > 60L) {
                        var11 = var7.getString(2131820910);
                        Intrinsics.checkNotNullExpressionValue(var11, "context.getString(R.stri…er_period_not_in_60_days)");
                        var6.showToast(var11);
                     } else {
                        var6.selectedStart = var1;
                        var6.selectedEnd = var2;
                     }
                  } else {
                     var6.selectedStart = var1;
                     var6.selectedEnd = var2;
                  }

                  var6.updatePopupState();
                  Iterator var13 = ((Iterable)var6.getAdapterList()).iterator();

                  while(var13.hasNext()) {
                     DayAdapter var12 = (DayAdapter)var13.next();
                     var12.notifyItemRangeChanged(0, var12.getItemCount(), 0);
                  }

               }
            });
         }
      }));
   }

   private final List<DayOfMonthBean> calculateDayListOfMonth(int var1, int var2, List<PlanDuration> var3) {
      Calendar var10 = Calendar.getInstance();
      var10.set(1, var1);
      var10.set(2, var2);
      var10.set(5, 1);
      int var5 = var10.getActualMaximum(5);
      int var4 = 2 - var10.get(7);
      var1 = var4;
      if (var4 > 0) {
         var1 = -6;
      }

      var10.add(5, var1);
      List var8 = (List)(new ArrayList());
      boolean var12 = false;

      while(true) {
         boolean var6;
         Iterable var7;
         DayBean var9;
         Iterator var11;
         boolean var13;
         label120: {
            var9 = new DayBean(var10.get(1), var10.get(2), var10.get(5));
            var7 = (Iterable)var3;
            var6 = var7 instanceof Collection;
            if (!var6 || !((Collection)var7).isEmpty()) {
               var11 = var7.iterator();

               while(var11.hasNext()) {
                  if (Intrinsics.areEqual(var9, ((PlanDuration)var11.next()).getStart())) {
                     var13 = true;
                     break label120;
                  }
               }
            }

            var13 = false;
         }

         InPlanState var15;
         if (var13) {
            var15 = TimeSelectorDialog.InPlanState.Start;
         } else {
            label121: {
               if (!var6 || !((Collection)var7).isEmpty()) {
                  var11 = var7.iterator();

                  while(var11.hasNext()) {
                     if (Intrinsics.areEqual(var9, ((PlanDuration)var11.next()).getEnd())) {
                        var13 = true;
                        break label121;
                     }
                  }
               }

               var13 = false;
            }

            if (var13) {
               var15 = TimeSelectorDialog.InPlanState.End;
            } else {
               label122: {
                  if (!var6 || !((Collection)var7).isEmpty()) {
                     Iterator var14 = var7.iterator();

                     while(var14.hasNext()) {
                        PlanDuration var16 = (PlanDuration)var14.next();
                        if (var9.after(var16.getStart()) && var9.before(var16.getEnd())) {
                           var13 = true;
                        } else {
                           var13 = false;
                        }

                        if (var13) {
                           var13 = true;
                           break label122;
                        }
                     }
                  }

                  var13 = false;
               }

               if (var13) {
                  var15 = TimeSelectorDialog.InPlanState.Middle;
               } else {
                  var15 = TimeSelectorDialog.InPlanState.None;
               }
            }
         }

         var8.add(new DayOfMonthBean(var9, var15));
         var13 = var12;
         if (var10.get(2) == var2) {
            var13 = var12;
            if (var10.get(5) == var5) {
               var13 = true;
            }
         }

         if (var13 && var10.get(7) == 1) {
            return var8;
         }

         var10.add(5, 1);
         var12 = var13;
      }
   }

   private final List<MonthBean> calculateMonthList() {
      Calendar var4 = Calendar.getInstance();
      List var5 = (List)(new ArrayList());

      for(int var1 = 0; var1 < 3; ++var1) {
         int var2 = var4.get(1);
         int var3 = var4.get(2);
         var5.add(new MonthBean(var2, var3, this.calculateDayListOfMonth(var2, var3, this.planList)));
         var4.add(2, 1);
      }

      return var5;
   }

   private final List<DayAdapter> getAdapterList() {
      return (List)this.adapterList$delegate.getValue();
   }

   private final List<MonthBean> getMonthList() {
      return (List)this.monthList$delegate.getValue();
   }

   private final List<LauncherItemTimeMonthBinding> getMonthViewList() {
      return (List)this.monthViewList$delegate.getValue();
   }

   private final Function2<DayBean, DayBean, Unit> getSelectedListener() {
      return (Function2)this.selectedListener$delegate.getValue();
   }

   private final WeekCalendarToast getSelectorToast() {
      return (WeekCalendarToast)this.selectorToast$delegate.getValue();
   }

   private static final void initView$lambda$0(LauncherDialogTimeSelectorBinding var0, NestedScrollView var1, int var2, int var3, int var4, int var5) {
      Intrinsics.checkNotNullParameter(var0, "$binding");
      if (var3 != var5) {
         TextView var7 = var0.tvSelectEndPopup;
         Intrinsics.checkNotNullExpressionValue(var7, "binding.tvSelectEndPopup");
         if (ViewKt.isVisible((View)var7)) {
            var7 = var0.tvSelectEndPopup;
            Intrinsics.checkNotNullExpressionValue(var7, "binding.tvSelectEndPopup");
            ViewKt.gone((View)var7);
            ImageView var6 = var0.ivSelectEndPopup;
            Intrinsics.checkNotNullExpressionValue(var6, "binding.ivSelectEndPopup");
            ViewKt.gone((View)var6);
         }
      }

   }

   private final List<PlanDuration> mergePlans(List<PlanDuration> var1) {
      if (var1.isEmpty()) {
         return var1;
      } else {
         List var5 = CollectionsKt.sortedWith((Iterable)var1, (Comparator)(new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)((PlanDuration)var1).getStart(), (Comparable)((PlanDuration)var2).getStart());
            }
         }));
         List var4 = (List)(new ArrayList());
         PlanDuration var6 = (PlanDuration)var5.get(0);
         int var3 = var5.size();

         for(int var2 = 1; var2 < var3; ++var2) {
            if (var6.getEnd().compareTo(((PlanDuration)var5.get(var2)).getStart().addDay(-1)) >= 0) {
               var6 = new PlanDuration(var6.getStart(), ((PlanDuration)var5.get(var2)).getEnd());
            } else {
               var4.add(var6);
               var6 = (PlanDuration)var5.get(var2);
            }
         }

         var4.add(var6);
         return var4;
      }
   }

   private final void showToast(String var1) {
      if (this.getSelectorToast().isShowing()) {
         this.getSelectorToast().cancel();
      }

      this.getSelectorToast().setMessage(var1);
      this.getSelectorToast().show();
   }

   private final void updatePopupState() {
      TextView var9;
      ImageView var15;
      if (this.selectedStart != null && this.selectedEnd == null) {
         TimeSelectorDialog var16 = (TimeSelectorDialog)this;
         Iterator var17 = ((Iterable)this.getMonthList()).iterator();
         byte var4 = 0;
         int var2 = 0;

         while(true) {
            if (!var17.hasNext()) {
               var9 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup;
               Intrinsics.checkNotNullExpressionValue(var9, "binding.tvSelectEndPopup");
               ViewKt.gone((View)var9);
               var15 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup;
               Intrinsics.checkNotNullExpressionValue(var15, "binding.ivSelectEndPopup");
               ViewKt.gone((View)var15);
               break;
            }

            Object var10 = var17.next();
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            MonthBean var11 = (MonthBean)var10;
            Iterator var18 = var11.getDayList().iterator();
            int var1 = 0;

            while(true) {
               if (!var18.hasNext()) {
                  var1 = -1;
                  break;
               }

               DayOfMonthBean var12 = (DayOfMonthBean)var18.next();
               boolean var3;
               if (var12.getDayBean().getYear() == var11.getYear() && var12.getDayBean().getMonth() == var11.getMonth() && Intrinsics.areEqual(var12.getDayBean(), this.selectedStart)) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  break;
               }

               ++var1;
            }

            if (var1 >= 0) {
               RecyclerView.LayoutManager var20 = ((LauncherItemTimeMonthBinding)this.getMonthViewList().get(var2)).rvDays.getLayoutManager();
               if (var20 != null) {
                  View var21 = var20.findViewByPosition(var1);
                  if (var21 != null) {
                     int[] var26 = new int[2];
                     var21.getLocationOnScreen(var26);
                     int[] var19 = new int[2];
                     ((LauncherDialogTimeSelectorBinding)this.getBinding()).vSplit.getLocationOnScreen(var19);
                     if (var26[1] >= var19[1]) {
                        var9 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup;
                        Intrinsics.checkNotNullExpressionValue(var9, "binding.tvSelectEndPopup");
                        ViewKt.visible((View)var9);
                        var15 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup;
                        Intrinsics.checkNotNullExpressionValue(var15, "binding.ivSelectEndPopup");
                        ViewKt.visible((View)var15);
                        ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup.measure(0, 0);
                        ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup.measure(0, 0);
                        ViewGroup.LayoutParams var22 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup.getLayoutParams();
                        boolean var8 = var22 instanceof FrameLayout.LayoutParams;
                        var10 = null;
                        FrameLayout.LayoutParams var24;
                        if (var8) {
                           var24 = (FrameLayout.LayoutParams)var22;
                        } else {
                           var24 = null;
                        }

                        int var14 = var26[0];
                        int var5 = (var21.getWidth() - ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup.getMeasuredWidth()) / 2;
                        Context var13;
                        Integer var27;
                        if (var24 != null) {
                           var13 = this.getContext();
                           Intrinsics.checkNotNullExpressionValue(var13, "context");
                           var27 = ContextKt.getDimens(var13, 2131165403);
                           if (var27 != null) {
                              var1 = var27;
                           } else {
                              var1 = 0;
                           }

                           int var6 = ScreenUtils.getScreenWidth();
                           int var7 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup.getMeasuredWidth();
                           var13 = this.getContext();
                           Intrinsics.checkNotNullExpressionValue(var13, "context");
                           var27 = ContextKt.getDimens(var13, 2131165403);
                           if (var27 != null) {
                              var2 = var27;
                           } else {
                              var2 = 0;
                           }

                           var24.setMarginStart(RangesKt.coerceIn(var14 + var5, var1, var6 - var7 - var2));
                        }

                        if (var24 != null) {
                           var5 = var26[1];
                           var14 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup.getMeasuredHeight();
                           var2 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup.getMeasuredHeight();
                           var13 = this.getContext();
                           Intrinsics.checkNotNullExpressionValue(var13, "context");
                           var27 = ContextKt.getDimens(var13, 2131165719);
                           if (var27 != null) {
                              var1 = var27;
                           } else {
                              var1 = 0;
                           }

                           var24.topMargin = var5 - var14 - var2 - var1;
                        }

                        ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup.setLayoutParams((ViewGroup.LayoutParams)var24);
                        ViewGroup.LayoutParams var28 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup.getLayoutParams();
                        var24 = (FrameLayout.LayoutParams)var10;
                        if (var28 instanceof FrameLayout.LayoutParams) {
                           var24 = (FrameLayout.LayoutParams)var28;
                        }

                        var2 = var26[0];
                        var1 = (var21.getWidth() - ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup.getMeasuredWidth()) / 2;
                        if (var24 != null) {
                           var24.setMarginStart(var2 + var1);
                        }

                        if (var24 != null) {
                           var14 = var26[1];
                           var2 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup.getMeasuredHeight();
                           Context var23 = this.getContext();
                           Intrinsics.checkNotNullExpressionValue(var23, "context");
                           Integer var25 = ContextKt.getDimens(var23, 2131165719);
                           var1 = var4;
                           if (var25 != null) {
                              var1 = var25;
                           }

                           var24.topMargin = var14 - var2 - var1;
                        }

                        ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup.setLayoutParams((ViewGroup.LayoutParams)var24);
                     }
                     break;
                  }
               }
            }

            ++var2;
         }
      } else {
         var9 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).tvSelectEndPopup;
         Intrinsics.checkNotNullExpressionValue(var9, "binding.tvSelectEndPopup");
         ViewKt.gone((View)var9);
         var15 = ((LauncherDialogTimeSelectorBinding)this.getBinding()).ivSelectEndPopup;
         Intrinsics.checkNotNullExpressionValue(var15, "binding.ivSelectEndPopup");
         ViewKt.gone((View)var15);
      }

   }

   public int getLayoutId() {
      return 2131493073;
   }

   public void initView(LauncherDialogTimeSelectorBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      ViewKt.clickDelay$default((View)var1.tvCancel, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final LauncherDialogTimeSelectorBinding $binding;
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getSelectedListener().invoke((Object)null, (Object)null);
            this.$binding.nsvContainer.scrollTo(0, 0);
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvConfirm, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final LauncherDialogTimeSelectorBinding $binding;
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            DayBean var2 = this.this$0.selectedStart;
            if (var2 != null) {
               TimeSelectorDialog var3 = this.this$0;
               LauncherDialogTimeSelectorBinding var4 = this.$binding;
               DayBean var7 = var3.selectedEnd;
               if (var7 != null) {
                  Calendar var5 = Calendar.getInstance();
                  Intrinsics.checkNotNullExpressionValue(var5, "getInstance()");
                  if (var7.before(TimeSelectorDialogKt.toDayBean(var5))) {
                     Context var6 = var3.getContext();
                     Intrinsics.checkNotNullExpressionValue(var6, "context");
                     (new ConfirmTipDialog(var6)).setOnConfirmListener((Function1)(new Function1<Boolean, Unit>(var3, var2, var7, var4) {
                        final LauncherDialogTimeSelectorBinding $binding;
                        final DayBean $selectedEnd;
                        final DayBean $selectedStart;
                        final TimeSelectorDialog this$0;

                        {
                           this.this$0 = var1;
                           this.$selectedStart = var2;
                           this.$selectedEnd = var3;
                           this.$binding = var4;
                        }

                        public final void invoke(boolean var1) {
                           this.this$0.confirmListener.invoke(this.$selectedStart, this.$selectedEnd);
                           this.this$0.getSelectedListener().invoke((Object)null, (Object)null);
                           this.$binding.nsvContainer.scrollTo(0, 0);
                           this.this$0.dismiss();
                        }
                     })).buildPlantSelectTimeContent().show();
                  } else {
                     var3.confirmListener.invoke(var2, var7);
                     var3.getSelectedListener().invoke((Object)null, (Object)null);
                     var4.nsvContainer.scrollTo(0, 0);
                     var3.dismiss();
                  }
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default(var1.getRoot(), (Function1)(new Function1<View, Unit>(this, var1) {
         final LauncherDialogTimeSelectorBinding $binding;
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(View var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getSelectedListener().invoke((Object)null, (Object)null);
            this.$binding.nsvContainer.scrollTo(0, 0);
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      var1.nsvContainer.setOnScrollChangeListener(new TimeSelectorDialog$$ExternalSyntheticLambda0(var1));
      BuildersKt.launch$default(CoroutineScopeKt.MainScope(), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final LauncherDialogTimeSelectorBinding $binding;
         int I$0;
         Object L$0;
         Object L$1;
         int label;
         final TimeSelectorDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$binding, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            int var2;
            Iterator var4;
            Object var6;
            TimeSelectorDialog var8;
            label38: {
               var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var2 = this.I$0;
                     var4 = (Iterator)this.L$1;
                     TimeSelectorDialog var5 = (TimeSelectorDialog)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var8 = var5;
                     break label38;
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  Continuation var9 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(10L, var9) == var6) {
                     return var6;
                  }
               }

               Iterable var11 = (Iterable)this.this$0.getMonthList();
               var8 = this.this$0;
               var4 = var11.iterator();
            }

            int var3;
            for(var2 = 0; var4.hasNext(); var2 = var3) {
               Object var12 = var4.next();
               var3 = var2 + 1;
               if (var2 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               MonthBean var13 = (MonthBean)var12;
               if (var2 > 0) {
                  View var7 = ((LauncherItemTimeMonthBinding)var8.getMonthViewList().get(var2)).vSplit;
                  Intrinsics.checkNotNullExpressionValue(var7, "monthViewList[index].vSplit");
                  ViewKt.visible(var7);
               }

               ((LauncherItemTimeMonthBinding)var8.getMonthViewList().get(var2)).tvYearMonth.setText((CharSequence)var8.getContext().getString(2131821000, new Object[]{String.valueOf(var13.getYear()), String.valueOf(var13.getMonth() + 1)}));
               Group var14 = ((LauncherItemTimeMonthBinding)var8.getMonthViewList().get(var2)).groupWeek;
               Intrinsics.checkNotNullExpressionValue(var14, "monthViewList[index].groupWeek");
               ViewKt.visible((View)var14);
               ((DayAdapter)var8.getAdapterList().get(var2)).setMonthBean(var13);
               ((LauncherItemTimeMonthBinding)var8.getMonthViewList().get(var2)).rvDays.setAdapter((RecyclerView.Adapter)var8.getAdapterList().get(var2));
               ((LauncherItemTimeMonthBinding)var8.getMonthViewList().get(var2)).rvDays.setLayoutManager((RecyclerView.LayoutManager)(new GridLayoutManager(var8.getContext(), 7)));
               ((DayAdapter)var8.getAdapterList().get(var2)).submitList(var13.getDayList());
               this.L$0 = var8;
               this.L$1 = var4;
               this.I$0 = var3;
               this.label = 2;
               if (DelayKt.delay(200L, this) == var6) {
                  return var6;
               }
            }

            TextView var10 = this.$binding.tvRemind;
            Intrinsics.checkNotNullExpressionValue(var10, "binding.tvRemind");
            ViewKt.visible((View)var10);
            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeightValue(var1, ScreenUtils.INSTANCE.getFullScreenHeight());
   }

   public final void setConfirmListener(Function2<? super DayBean, ? super DayBean, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "confirmListener");
      this.confirmListener = var1;
   }

   public final void setCurrentPlanTime(DayBean var1, DayBean var2) {
      Intrinsics.checkNotNullParameter(var1, "currentPlanStartTime");
      Intrinsics.checkNotNullParameter(var2, "currentPlanEndTime");
      this.currentPlanStartTime = var1;
      this.currentPlanEndTime = var2;
   }

   public final void setPlanList(List<PlanDuration> var1) {
      Intrinsics.checkNotNullParameter(var1, "planList");
      this.planList = this.mergePlans(var1);
   }

   @Metadata(
      d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bk\u0012\u001c\u0010\u0004\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005\u0012:\u0010\b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J&\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0004\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016RB\u0010\b\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"},
      d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayOfMonthBean;", "Lcom/tpln/clauncher/view/DayViewHolder;", "getSelectedSchedule", "Lkotlin/Function0;", "Lkotlin/Pair;", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "selectedListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "start", "end", "", "currentPlanStartTime", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;)V", "monthBean", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$MonthBean;", "getMonthBean", "()Lcom/tpln/clauncher/dialog/TimeSelectorDialog$MonthBean;", "setMonthBean", "(Lcom/tpln/clauncher/dialog/TimeSelectorDialog$MonthBean;)V", "onBindViewHolder", "holder", "position", "", "payloads", "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class DayAdapter extends ListAdapter<DayOfMonthBean, DayViewHolder> {
      private DayBean currentPlanStartTime;
      private Function0<Pair<DayBean, DayBean>> getSelectedSchedule;
      private MonthBean monthBean;
      private Function2<? super DayBean, ? super DayBean, Unit> selectedListener;

      public DayAdapter(Function0<Pair<DayBean, DayBean>> var1, Function2<? super DayBean, ? super DayBean, Unit> var2, DayBean var3) {
         Intrinsics.checkNotNullParameter(var1, "getSelectedSchedule");
         Intrinsics.checkNotNullParameter(var2, "selectedListener");
         super((DiffUtil.ItemCallback)(new DiffUtil.ItemCallback<DayOfMonthBean>() {
            public boolean areContentsTheSame(DayOfMonthBean var1, DayOfMonthBean var2) {
               Intrinsics.checkNotNullParameter(var1, "p0");
               Intrinsics.checkNotNullParameter(var2, "p1");
               boolean var3;
               if (var1.getDayBean().getYear() == var2.getDayBean().getYear() && var1.getDayBean().getMonth() == var2.getDayBean().getMonth() && var1.getDayBean().getDay() == var2.getDayBean().getDay() && var1.getInPlanState() == var2.getInPlanState()) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               return var3;
            }

            public boolean areItemsTheSame(DayOfMonthBean var1, DayOfMonthBean var2) {
               Intrinsics.checkNotNullParameter(var1, "p0");
               Intrinsics.checkNotNullParameter(var2, "p1");
               boolean var3;
               if (var1.getDayBean().getYear() == var2.getDayBean().getYear() && var1.getDayBean().getMonth() == var2.getDayBean().getMonth() && var1.getDayBean().getDay() == var2.getDayBean().getDay() && var1.getInPlanState() == var2.getInPlanState()) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               return var3;
            }
         }));
         this.getSelectedSchedule = var1;
         this.selectedListener = var2;
         this.currentPlanStartTime = var3;
         this.monthBean = new MonthBean(0, 0, CollectionsKt.emptyList());
      }

      // $FF: synthetic method
      public DayAdapter(Function0 var1, Function2 var2, DayBean var3, int var4, DefaultConstructorMarker var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         this(var1, var2, var3);
      }

      public final MonthBean getMonthBean() {
         return this.monthBean;
      }

      public void onBindViewHolder(DayViewHolder var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "holder");
         Object var3 = this.getItem(var2);
         Intrinsics.checkNotNullExpressionValue(var3, "getItem(position)");
         var1.bind((DayOfMonthBean)var3, this.monthBean, this.getSelectedSchedule, this.selectedListener, this.currentPlanStartTime);
      }

      public void onBindViewHolder(DayViewHolder var1, int var2, List<Object> var3) {
         Intrinsics.checkNotNullParameter(var1, "holder");
         Intrinsics.checkNotNullParameter(var3, "payloads");
         if (var3.isEmpty()) {
            this.onBindViewHolder(var1, var2);
         } else {
            Object var4 = this.getItem(var2);
            Intrinsics.checkNotNullExpressionValue(var4, "getItem(position)");
            var1.updateSelectedState((DayOfMonthBean)var4, this.monthBean, this.getSelectedSchedule, this.currentPlanStartTime);
         }

      }

      public DayViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "parent");
         LauncherItemTimeDayBinding var3 = LauncherItemTimeDayBinding.inflate(LayoutInflater.from(var1.getContext()), var1, false);
         Intrinsics.checkNotNullExpressionValue(var3, "inflate(\n               …  false\n                )");
         return new DayViewHolder(var3);
      }

      public final void setMonthBean(MonthBean var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.monthBean = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0000J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0000J\u0011\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u001c"},
      d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "", "year", "", "month", "day", "(III)V", "getDay", "()I", "getMonth", "getYear", "addDay", "dayCount", "after", "", "dayBean", "before", "compareTo", "other", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "toString", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class DayBean implements Comparable<DayBean> {
      private final int day;
      private final int month;
      private final int year;

      public DayBean(int var1, int var2, int var3) {
         this.year = var1;
         this.month = var2;
         this.day = var3;
      }

      // $FF: synthetic method
      public static DayBean copy$default(DayBean var0, int var1, int var2, int var3, int var4, Object var5) {
         if ((var4 & 1) != 0) {
            var1 = var0.year;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.month;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.day;
         }

         return var0.copy(var1, var2, var3);
      }

      public final DayBean addDay(int var1) {
         Calendar var2 = TimeSelectorDialogKt.toCalendar(this);
         var2.add(5, var1);
         return TimeSelectorDialogKt.toDayBean(var2);
      }

      public final boolean after(DayBean var1) {
         Intrinsics.checkNotNullParameter(var1, "dayBean");
         int var3 = this.year;
         int var2 = var1.year;
         boolean var4;
         if (var3 > var2 || var3 == var2 && this.month > var1.month || var3 == var2 && this.month == var1.month && this.day >= var1.day) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      }

      public final boolean before(DayBean var1) {
         Intrinsics.checkNotNullParameter(var1, "dayBean");
         int var2 = this.year;
         int var3 = var1.year;
         boolean var4;
         if (var2 < var3 || var2 == var3 && this.month < var1.month || var2 == var3 && this.month == var1.month && this.day <= var1.day) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      }

      public int compareTo(DayBean var1) {
         Intrinsics.checkNotNullParameter(var1, "other");
         int var2 = this.year;
         int var3 = var1.year;
         if (var2 == var3) {
            var2 = this.month;
            var3 = var1.month;
            if (var2 == var3) {
               var2 = this.day - var1.day;
               return var2;
            }
         }

         var2 -= var3;
         return var2;
      }

      public final int component1() {
         return this.year;
      }

      public final int component2() {
         return this.month;
      }

      public final int component3() {
         return this.day;
      }

      public final DayBean copy(int var1, int var2, int var3) {
         return new DayBean(var1, var2, var3);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof DayBean)) {
            return false;
         } else {
            DayBean var2 = (DayBean)var1;
            if (this.year != var2.year) {
               return false;
            } else if (this.month != var2.month) {
               return false;
            } else {
               return this.day == var2.day;
            }
         }
      }

      public final int getDay() {
         return this.day;
      }

      public final int getMonth() {
         return this.month;
      }

      public final int getYear() {
         return this.year;
      }

      public int hashCode() {
         return (this.year * 31 + this.month) * 31 + this.day;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("DayBean(year=");
         var1.append(this.year);
         var1.append(", month=");
         var1.append(this.month);
         var1.append(", day=");
         var1.append(this.day);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"},
      d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayOfMonthBean;", "", "dayBean", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "inPlanState", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$InPlanState;", "(Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;Lcom/tpln/clauncher/dialog/TimeSelectorDialog$InPlanState;)V", "getDayBean", "()Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "getInPlanState", "()Lcom/tpln/clauncher/dialog/TimeSelectorDialog$InPlanState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class DayOfMonthBean {
      private final DayBean dayBean;
      private final InPlanState inPlanState;

      public DayOfMonthBean(DayBean var1, InPlanState var2) {
         Intrinsics.checkNotNullParameter(var1, "dayBean");
         Intrinsics.checkNotNullParameter(var2, "inPlanState");
         super();
         this.dayBean = var1;
         this.inPlanState = var2;
      }

      // $FF: synthetic method
      public static DayOfMonthBean copy$default(DayOfMonthBean var0, DayBean var1, InPlanState var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.dayBean;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.inPlanState;
         }

         return var0.copy(var1, var2);
      }

      public final DayBean component1() {
         return this.dayBean;
      }

      public final InPlanState component2() {
         return this.inPlanState;
      }

      public final DayOfMonthBean copy(DayBean var1, InPlanState var2) {
         Intrinsics.checkNotNullParameter(var1, "dayBean");
         Intrinsics.checkNotNullParameter(var2, "inPlanState");
         return new DayOfMonthBean(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof DayOfMonthBean)) {
            return false;
         } else {
            DayOfMonthBean var2 = (DayOfMonthBean)var1;
            if (!Intrinsics.areEqual(this.dayBean, var2.dayBean)) {
               return false;
            } else {
               return this.inPlanState == var2.inPlanState;
            }
         }
      }

      public final DayBean getDayBean() {
         return this.dayBean;
      }

      public final InPlanState getInPlanState() {
         return this.inPlanState;
      }

      public int hashCode() {
         return this.dayBean.hashCode() * 31 + this.inPlanState.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("DayOfMonthBean(dayBean=");
         var1.append(this.dayBean);
         var1.append(", inPlanState=");
         var1.append(this.inPlanState);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog$InPlanState;", "", "(Ljava/lang/String;I)V", "Middle", "Start", "End", "None", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum InPlanState {
      private static final InPlanState[] $VALUES = $values();
      End,
      Middle,
      None,
      Start;

      // $FF: synthetic method
      private static final InPlanState[] $values() {
         return new InPlanState[]{Middle, Start, End, None};
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"},
      d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog$MonthBean;", "", "year", "", "month", "dayList", "", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayOfMonthBean;", "(IILjava/util/List;)V", "getDayList", "()Ljava/util/List;", "getMonth", "()I", "getYear", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class MonthBean {
      private final List<DayOfMonthBean> dayList;
      private final int month;
      private final int year;

      public MonthBean(int var1, int var2, List<DayOfMonthBean> var3) {
         Intrinsics.checkNotNullParameter(var3, "dayList");
         super();
         this.year = var1;
         this.month = var2;
         this.dayList = var3;
      }

      // $FF: synthetic method
      public static MonthBean copy$default(MonthBean var0, int var1, int var2, List var3, int var4, Object var5) {
         if ((var4 & 1) != 0) {
            var1 = var0.year;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.month;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.dayList;
         }

         return var0.copy(var1, var2, var3);
      }

      public final int component1() {
         return this.year;
      }

      public final int component2() {
         return this.month;
      }

      public final List<DayOfMonthBean> component3() {
         return this.dayList;
      }

      public final MonthBean copy(int var1, int var2, List<DayOfMonthBean> var3) {
         Intrinsics.checkNotNullParameter(var3, "dayList");
         return new MonthBean(var1, var2, var3);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MonthBean)) {
            return false;
         } else {
            MonthBean var2 = (MonthBean)var1;
            if (this.year != var2.year) {
               return false;
            } else if (this.month != var2.month) {
               return false;
            } else {
               return Intrinsics.areEqual(this.dayList, var2.dayList);
            }
         }
      }

      public final List<DayOfMonthBean> getDayList() {
         return this.dayList;
      }

      public final int getMonth() {
         return this.month;
      }

      public final int getYear() {
         return this.year;
      }

      public int hashCode() {
         return (this.year * 31 + this.month) * 31 + this.dayList.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("MonthBean(year=");
         var1.append(this.year);
         var1.append(", month=");
         var1.append(this.month);
         var1.append(", dayList=");
         var1.append(this.dayList);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"},
      d2 = {"Lcom/tpln/clauncher/dialog/TimeSelectorDialog$PlanDuration;", "", "start", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "end", "(Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;)V", "getEnd", "()Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "getStart", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class PlanDuration {
      private final DayBean end;
      private final DayBean start;

      public PlanDuration(DayBean var1, DayBean var2) {
         Intrinsics.checkNotNullParameter(var1, "start");
         Intrinsics.checkNotNullParameter(var2, "end");
         super();
         this.start = var1;
         this.end = var2;
      }

      // $FF: synthetic method
      public static PlanDuration copy$default(PlanDuration var0, DayBean var1, DayBean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.start;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.end;
         }

         return var0.copy(var1, var2);
      }

      public final DayBean component1() {
         return this.start;
      }

      public final DayBean component2() {
         return this.end;
      }

      public final PlanDuration copy(DayBean var1, DayBean var2) {
         Intrinsics.checkNotNullParameter(var1, "start");
         Intrinsics.checkNotNullParameter(var2, "end");
         return new PlanDuration(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof PlanDuration)) {
            return false;
         } else {
            PlanDuration var2 = (PlanDuration)var1;
            if (!Intrinsics.areEqual(this.start, var2.start)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.end, var2.end);
            }
         }
      }

      public final DayBean getEnd() {
         return this.end;
      }

      public final DayBean getStart() {
         return this.start;
      }

      public int hashCode() {
         return this.start.hashCode() * 31 + this.end.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("PlanDuration(start=");
         var1.append(this.start);
         var1.append(", end=");
         var1.append(this.end);
         var1.append(')');
         return var1.toString();
      }
   }
}
