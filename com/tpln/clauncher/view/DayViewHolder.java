package com.tpln.clauncher.view;

import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.databinding.LauncherItemTimeDayBinding;
import com.tpln.clauncher.dialog.TimeSelectorDialog;
import com.tpln.clauncher.dialog.TimeSelectorDialogKt;
import com.tpln.core.exts.ViewKt;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J|\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2:\u0010\u000f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eJ\u0086\u0001\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u000e2\u001c\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2:\u0010\u000f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002J@\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lcom/tpln/clauncher/view/DayViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/tpln/clauncher/databinding/LauncherItemTimeDayBinding;", "(Lcom/tpln/clauncher/databinding/LauncherItemTimeDayBinding;)V", "bind", "", "item", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayOfMonthBean;", "monthBean", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$MonthBean;", "getSelectedSchedule", "Lkotlin/Function0;", "Lkotlin/Pair;", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "selectedListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "start", "end", "currentPlanStartTime", "updateClickState", "currentDayBean", "updateSelectedState", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DayViewHolder extends RecyclerView.ViewHolder {
   private final LauncherItemTimeDayBinding itemBinding;

   public DayViewHolder(LauncherItemTimeDayBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "itemBinding");
      super(var1.getRoot());
      this.itemBinding = var1;
   }

   // $FF: synthetic method
   public static void bind$default(DayViewHolder var0, TimeSelectorDialog.DayOfMonthBean var1, TimeSelectorDialog.MonthBean var2, Function0 var3, Function2 var4, TimeSelectorDialog.DayBean var5, int var6, Object var7) {
      if ((var6 & 16) != 0) {
         var5 = null;
      }

      var0.bind(var1, var2, var3, var4, var5);
   }

   private final void updateClickState(TimeSelectorDialog.DayOfMonthBean var1, TimeSelectorDialog.MonthBean var2, TimeSelectorDialog.DayBean var3, Function0<Pair<TimeSelectorDialog.DayBean, TimeSelectorDialog.DayBean>> var4, Function2<? super TimeSelectorDialog.DayBean, ? super TimeSelectorDialog.DayBean, Unit> var5, TimeSelectorDialog.DayBean var6) {
      boolean var7;
      ConstraintLayout var8;
      label29: {
         var8 = this.itemBinding.clDay;
         var7 = true;
         if (var6 != null && var3.compareTo(var6) >= 0) {
            if (var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth() && var1.getDayBean().compareTo(var6) >= 0) {
               break label29;
            }
         } else if (var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth() && var1.getDayBean().compareTo(var3) >= 0) {
            break label29;
         }

         var7 = false;
      }

      var8.setEnabled(var7);
      ViewKt.clickDelay$default((View)this.itemBinding.clDay, (Function1)(new Function1<ConstraintLayout, Unit>(var1, var4, var5) {
         final Function0<Pair<TimeSelectorDialog.DayBean, TimeSelectorDialog.DayBean>> $getSelectedSchedule;
         final TimeSelectorDialog.DayOfMonthBean $item;
         final Function2<TimeSelectorDialog.DayBean, TimeSelectorDialog.DayBean, Unit> $selectedListener;

         {
            this.$item = var1;
            this.$getSelectedSchedule = var2;
            this.$selectedListener = var3;
         }

         public final void invoke(ConstraintLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.$item.getInPlanState() == TimeSelectorDialog.InPlanState.None) {
               Pair var2 = (Pair)this.$getSelectedSchedule.invoke();
               TimeSelectorDialog.DayBean var4 = (TimeSelectorDialog.DayBean)var2.component1();
               TimeSelectorDialog.DayBean var3 = (TimeSelectorDialog.DayBean)var2.component2();
               if (!Intrinsics.areEqual(this.$item.getDayBean(), var4)) {
                  if (!Intrinsics.areEqual(this.$item.getDayBean(), var3)) {
                     TimeSelectorDialog.DayBean var5 = null;
                     if (var4 != null && this.$item.getDayBean().compareTo(var4) < 0) {
                        this.$selectedListener.invoke(this.$item.getDayBean(), (Object)null);
                     } else {
                        if (var4 != null && var3 == null) {
                           if (!Intrinsics.areEqual(var4, this.$item.getDayBean())) {
                              if (var4.before(this.$item.getDayBean())) {
                                 var5 = this.$item.getDayBean();
                              } else {
                                 var3 = this.$item.getDayBean();
                                 var5 = var4;
                                 var4 = var3;
                              }
                           } else {
                              var4 = null;
                           }
                        } else {
                           var4 = this.$item.getDayBean();
                        }

                        this.$selectedListener.invoke(var4, var5);
                     }
                  }
               }
            }
         }
      }), 0, 0, false, 14, (Object)null);
   }

   // $FF: synthetic method
   static void updateClickState$default(DayViewHolder var0, TimeSelectorDialog.DayOfMonthBean var1, TimeSelectorDialog.MonthBean var2, TimeSelectorDialog.DayBean var3, Function0 var4, Function2 var5, TimeSelectorDialog.DayBean var6, int var7, Object var8) {
      if ((var7 & 32) != 0) {
         var6 = null;
      }

      var0.updateClickState(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static void updateSelectedState$default(DayViewHolder var0, TimeSelectorDialog.DayOfMonthBean var1, TimeSelectorDialog.MonthBean var2, Function0 var3, TimeSelectorDialog.DayBean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = null;
      }

      var0.updateSelectedState(var1, var2, var3, var4);
   }

   public final void bind(TimeSelectorDialog.DayOfMonthBean var1, TimeSelectorDialog.MonthBean var2, Function0<Pair<TimeSelectorDialog.DayBean, TimeSelectorDialog.DayBean>> var3, Function2<? super TimeSelectorDialog.DayBean, ? super TimeSelectorDialog.DayBean, Unit> var4, TimeSelectorDialog.DayBean var5) {
      Intrinsics.checkNotNullParameter(var1, "item");
      Intrinsics.checkNotNullParameter(var2, "monthBean");
      Intrinsics.checkNotNullParameter(var3, "getSelectedSchedule");
      Intrinsics.checkNotNullParameter(var4, "selectedListener");
      Calendar var6 = Calendar.getInstance();
      Intrinsics.checkNotNullExpressionValue(var6, "getInstance()");
      TimeSelectorDialog.DayBean var7 = TimeSelectorDialogKt.toDayBean(var6);
      TextView var8 = this.itemBinding.tvDay;
      CharSequence var9;
      if (Intrinsics.areEqual(var1.getDayBean(), var7)) {
         var9 = (CharSequence)super.itemView.getContext().getString(2131820820);
      } else {
         var9 = (CharSequence)String.valueOf(var1.getDayBean().getDay());
      }

      var8.setText(var9);
      this.updateSelectedState(var1, var2, var3, var5);
      this.updateClickState(var1, var2, var7, var3, var4, var5);
   }

   public final void updateSelectedState(TimeSelectorDialog.DayOfMonthBean var1, TimeSelectorDialog.MonthBean var2, Function0<Pair<TimeSelectorDialog.DayBean, TimeSelectorDialog.DayBean>> var3, TimeSelectorDialog.DayBean var4) {
      Intrinsics.checkNotNullParameter(var1, "item");
      Intrinsics.checkNotNullParameter(var2, "monthBean");
      Intrinsics.checkNotNullParameter(var3, "getSelectedSchedule");
      Calendar var6 = Calendar.getInstance();
      Intrinsics.checkNotNullExpressionValue(var6, "getInstance()");
      TimeSelectorDialog.DayBean var11 = TimeSelectorDialogKt.toDayBean(var6);
      int var5;
      if (Intrinsics.areEqual(var1.getDayBean(), var11) && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
         var5 = ContextCompat.getColor(super.itemView.getContext(), 2131099748);
      } else if (var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth() && var4 != null && var1.getDayBean().compareTo(var4) >= 0) {
         var5 = ContextCompat.getColor(super.itemView.getContext(), 2131099735);
      } else if (var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth() && var1.getDayBean().compareTo(var11) >= 0) {
         var5 = ContextCompat.getColor(super.itemView.getContext(), 2131099735);
      } else if (var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
         var5 = ContextCompat.getColor(super.itemView.getContext(), 2131099813);
      } else {
         var5 = ContextCompat.getColor(super.itemView.getContext(), 2131100117);
      }

      this.itemBinding.tvDay.setTextColor(var5);
      Pair var10 = (Pair)var3.invoke();
      TimeSelectorDialog.DayBean var9 = (TimeSelectorDialog.DayBean)var10.component1();
      var4 = (TimeSelectorDialog.DayBean)var10.component2();
      this.itemBinding.vBgSelected.setBackgroundTintList(ColorStateList.valueOf(0));
      TextView var12 = this.itemBinding.tvType;
      Intrinsics.checkNotNullExpressionValue(var12, "itemBinding.tvType");
      ViewKt.gone((View)var12);
      View var13 = this.itemBinding.vBgSelectedStart;
      Intrinsics.checkNotNullExpressionValue(var13, "itemBinding.vBgSelectedStart");
      ViewKt.gone(var13);
      var13 = this.itemBinding.vBgSelectedMid;
      Intrinsics.checkNotNullExpressionValue(var13, "itemBinding.vBgSelectedMid");
      ViewKt.gone(var13);
      var13 = this.itemBinding.vBgSelectedEnd;
      Intrinsics.checkNotNullExpressionValue(var13, "itemBinding.vBgSelectedEnd");
      ViewKt.gone(var13);
      var13 = this.itemBinding.vBgPlanStart;
      Intrinsics.checkNotNullExpressionValue(var13, "itemBinding.vBgPlanStart");
      ViewKt.gone(var13);
      var13 = this.itemBinding.vBgPlanMid;
      Intrinsics.checkNotNullExpressionValue(var13, "itemBinding.vBgPlanMid");
      ViewKt.gone(var13);
      var13 = this.itemBinding.vBgPlanEnd;
      Intrinsics.checkNotNullExpressionValue(var13, "itemBinding.vBgPlanEnd");
      ViewKt.gone(var13);
      View var7;
      TextView var8;
      if (Intrinsics.areEqual(var9, var1.getDayBean()) && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
         this.itemBinding.vBgSelected.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(super.itemView.getContext(), 2131099748)));
         if (var4 != null) {
            var7 = this.itemBinding.vBgSelectedStart;
            Intrinsics.checkNotNullExpressionValue(var7, "itemBinding.vBgSelectedStart");
            ViewKt.visible(var7);
         }

         var8 = this.itemBinding.tvType;
         Intrinsics.checkNotNullExpressionValue(var8, "itemBinding.tvType");
         ViewKt.visible((View)var8);
         this.itemBinding.tvType.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099795));
         this.itemBinding.tvType.setText((CharSequence)super.itemView.getContext().getString(2131820988));
         this.itemBinding.tvDay.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099868));
      } else if (Intrinsics.areEqual(var4, var1.getDayBean()) && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
         this.itemBinding.vBgSelected.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(super.itemView.getContext(), 2131099850)));
         var7 = this.itemBinding.vBgSelectedEnd;
         Intrinsics.checkNotNullExpressionValue(var7, "itemBinding.vBgSelectedEnd");
         ViewKt.visible(var7);
         var8 = this.itemBinding.tvType;
         Intrinsics.checkNotNullExpressionValue(var8, "itemBinding.tvType");
         ViewKt.visible((View)var8);
         this.itemBinding.tvType.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099860));
         this.itemBinding.tvType.setText((CharSequence)super.itemView.getContext().getString(2131820983));
         this.itemBinding.tvDay.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099868));
      } else {
         boolean var14;
         if (var9 != null && var9.before(var1.getDayBean())) {
            var14 = true;
         } else {
            var14 = false;
         }

         if (var14) {
            if (var4 != null && var4.after(var1.getDayBean())) {
               var14 = true;
            } else {
               var14 = false;
            }

            if (var14 && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
               var7 = this.itemBinding.vBgSelectedMid;
               Intrinsics.checkNotNullExpressionValue(var7, "itemBinding.vBgSelectedMid");
               ViewKt.visible(var7);
               return;
            }
         }

         if (var1.getInPlanState() == TimeSelectorDialog.InPlanState.Start && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
            var7 = this.itemBinding.vBgPlanStart;
            Intrinsics.checkNotNullExpressionValue(var7, "itemBinding.vBgPlanStart");
            ViewKt.visible(var7);
            this.itemBinding.tvDay.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099789));
         } else if (var1.getInPlanState() == TimeSelectorDialog.InPlanState.Middle && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
            var7 = this.itemBinding.vBgPlanMid;
            Intrinsics.checkNotNullExpressionValue(var7, "itemBinding.vBgPlanMid");
            ViewKt.visible(var7);
            this.itemBinding.tvDay.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099789));
         } else if (var1.getInPlanState() == TimeSelectorDialog.InPlanState.End && var1.getDayBean().getYear() == var2.getYear() && var1.getDayBean().getMonth() == var2.getMonth()) {
            var7 = this.itemBinding.vBgPlanEnd;
            Intrinsics.checkNotNullExpressionValue(var7, "itemBinding.vBgPlanEnd");
            ViewKt.visible(var7);
            this.itemBinding.tvDay.setTextColor(ContextCompat.getColor(super.itemView.getContext(), 2131099789));
         }
      }

   }
}
