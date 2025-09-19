package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bigkoo.pickerview.adapter.ArrayWheelAdapter;
import com.contrarywind.adapter.WheelAdapter;
import com.contrarywind.view.WheelView;
import com.contrarywind.view.WheelView.DividerType;
import com.tpln.clauncher.bean.MonthWeekInfo;
import com.tpln.clauncher.bean.WeekPlanInfo;
import com.tpln.clauncher.bean.YearWeekInfo;
import com.tpln.clauncher.databinding.DialogAllWeekPlanBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u000e*\u0001\u0019\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\u0010\u000eJ\b\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0002H\u0016J\b\u0010$\u001a\u00020\rH\u0016J\b\u0010%\u001a\u00020\rH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u0006&"},
   d2 = {"Lcom/tpln/clauncher/dialog/AllWeekPlanDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogAllWeekPlanBinding;", "activity", "Landroidx/fragment/app/FragmentActivity;", "allWeekPlan", "", "Lcom/tpln/clauncher/bean/YearWeekInfo;", "planId", "", "onItemClick", "Lkotlin/Function1;", "Lcom/tpln/clauncher/bean/WeekPlanInfo;", "", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getAllWeekPlan", "()Ljava/util/List;", "currentYear", "currentYearIndex", "", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "planAdapter", "com/tpln/clauncher/dialog/AllWeekPlanDialog$planAdapter$2$1", "getPlanAdapter", "()Lcom/tpln/clauncher/dialog/AllWeekPlanDialog$planAdapter$2$1;", "planAdapter$delegate", "Lkotlin/Lazy;", "getPlanId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLayoutId", "initView", "binding", "initWidthHeight", "updateMonth", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AllWeekPlanDialog extends BaseDialog<DialogAllWeekPlanBinding> {
   private final FragmentActivity activity;
   private final List<YearWeekInfo> allWeekPlan;
   private YearWeekInfo currentYear;
   private int currentYearIndex;
   private final Function1<WeekPlanInfo, Unit> onItemClick;
   private final Lazy planAdapter$delegate;
   private final Long planId;

   // $FF: synthetic method
   public static void $r8$lambda$dMyzkcWYek9ZIwSSk9jMOBqUHws(AllWeekPlanDialog var0, int var1) {
      initView$lambda$6$lambda$5(var0, var1);
   }

   public AllWeekPlanDialog(FragmentActivity var1, List<YearWeekInfo> var2, Long var3, Function1<? super WeekPlanInfo, Unit> var4) {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getPlanAdapter() {
      return (<undefinedtype>)this.planAdapter$delegate.getValue();
   }

   private static final void initView$lambda$6$lambda$5(AllWeekPlanDialog var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.getPlanAdapter().getMAllList().clear();
      YearWeekInfo var2 = var0.currentYear;
      if (var2 != null) {
         List var3 = var2.getMonthMenuList();
         if (var3 != null) {
            MonthWeekInfo var4 = (MonthWeekInfo)CollectionsKt.getOrNull(var3, var1);
            if (var4 != null) {
               var3 = var4.getWeekMenuList();
               if (var3 != null) {
                  var0.getPlanAdapter().addMoreData(var3);
               }
            }
         }
      }

   }

   private final void updateMonth() {
      List var4 = (List)(new ArrayList());
      YearWeekInfo var5 = this.currentYear;
      byte var2 = 0;
      byte var3 = 0;
      int var1;
      List var9;
      Iterator var11;
      if (var5 != null) {
         var9 = var5.getMonthMenuList();
         if (var9 != null) {
            var11 = ((Iterable)var9).iterator();

            while(var11.hasNext()) {
               Integer var6 = ((MonthWeekInfo)var11.next()).getMonth();
               if (var6 != null) {
                  var1 = ((Number)var6).intValue();
                  String var12 = this.activity.getString(2131820883, new Object[]{String.valueOf(var1)});
                  Intrinsics.checkNotNullExpressionValue(var12, "activity.getString(R.str…th_ext, month.toString())");
                  var4.add(var12);
               }
            }
         }
      }

      ((DialogAllWeekPlanBinding)this.getBinding()).wvMonth.setAdapter((WheelAdapter)(new ArrayWheelAdapter(var4)));
      WheelView var7 = ((DialogAllWeekPlanBinding)this.getBinding()).wvMonth;
      var5 = this.currentYear;
      var1 = var2;
      if (var5 != null) {
         var9 = var5.getMonthMenuList();
         var1 = var2;
         if (var9 != null) {
            var11 = var9.iterator();
            var1 = var3;

            while(true) {
               if (!var11.hasNext()) {
                  var1 = -1;
                  break;
               }

               if (((MonthWeekInfo)var11.next()).getCurrent()) {
                  break;
               }

               ++var1;
            }
         }
      }

      var7.setCurrentItem(var1);
      YearWeekInfo var8 = this.currentYear;
      if (var8 != null) {
         var4 = var8.getMonthMenuList();
         if (var4 != null) {
            MonthWeekInfo var10 = (MonthWeekInfo)CollectionsKt.getOrNull(var4, ((DialogAllWeekPlanBinding)this.getBinding()).wvMonth.getCurrentItem());
            if (var10 != null) {
               var4 = var10.getWeekMenuList();
               if (var4 != null) {
                  this.getPlanAdapter().getMAllList().clear();
                  this.getPlanAdapter().addMoreData(var4);
               }
            }
         }
      }

   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final List<YearWeekInfo> getAllWeekPlan() {
      return this.allWeekPlan;
   }

   public int getLayoutId() {
      return 2131492957;
   }

   public final Function1<WeekPlanInfo, Unit> getOnItemClick() {
      return this.onItemClick;
   }

   public final Long getPlanId() {
      return this.planId;
   }

   public void initView(DialogAllWeekPlanBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCancelable(true);
      this.setCanceledOnTouchOutside(true);
      var1.rvWeek.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this.activity)));
      var1.rvWeek.setAdapter((RecyclerView.Adapter)this.getPlanAdapter());
      YearWeekInfo var3;
      Iterator var4;
      if (this.planId != null) {
         var4 = ((Iterable)this.allWeekPlan).iterator();

         label68:
         while(true) {
            label66:
            while(true) {
               List var5;
               do {
                  if (!var4.hasNext()) {
                     break label68;
                  }

                  var3 = (YearWeekInfo)var4.next();
                  var5 = var3.getMonthMenuList();
               } while(var5 == null);

               Iterator var6 = ((Iterable)var5).iterator();

               while(true) {
                  List var7;
                  MonthWeekInfo var11;
                  do {
                     if (!var6.hasNext()) {
                        continue label66;
                     }

                     var11 = (MonthWeekInfo)var6.next();
                     var7 = var11.getWeekMenuList();
                  } while(var7 == null);

                  Iterator var8 = ((Iterable)var7).iterator();

                  while(var8.hasNext()) {
                     WeekPlanInfo var16 = (WeekPlanInfo)var8.next();
                     if (Intrinsics.areEqual(this.planId, var16.getPlanId())) {
                        this.currentYearIndex = this.allWeekPlan.indexOf(var3);
                        var11.setCurrent(true);
                        var3.setCurrent(true);
                        continue label66;
                     }
                  }
               }
            }
         }
      }

      Iterator var12 = ((Iterable)this.allWeekPlan).iterator();

      Object var9;
      do {
         boolean var2 = var12.hasNext();
         var4 = null;
         if (!var2) {
            var9 = null;
            break;
         }

         var9 = var12.next();
      } while(!((YearWeekInfo)var9).getCurrent());

      YearWeekInfo var13 = (YearWeekInfo)var9;
      var3 = var13;
      if (var13 == null) {
         var3 = (YearWeekInfo)CollectionsKt.firstOrNull(this.allWeekPlan);
      }

      this.currentYear = var3;
      TextView var14 = var1.tvYear;
      FragmentActivity var15 = this.activity;
      YearWeekInfo var17 = this.currentYear;
      Integer var10 = var4;
      if (var17 != null) {
         var10 = var17.getYear();
      }

      var14.setText((CharSequence)var15.getString(2131820999, new Object[]{String.valueOf(var10)}));
      var1.wvMonth.setItemsVisibleCount(7);
      var1.wvMonth.setDividerColor(0);
      var1.wvMonth.setDividerType(DividerType.FILL);
      var1.wvMonth.setCyclic(false);
      this.updateMonth();
      var1.wvMonth.setOnItemSelectedListener(new AllWeekPlanDialog$$ExternalSyntheticLambda0(this));
      if (this.currentYearIndex - 1 < 0) {
         var1.ivWeekPrev.setEnabled(false);
         var1.ivWeekPrev.setImageResource(2131623998);
      }

      if (this.currentYearIndex + 1 >= this.allWeekPlan.size()) {
         var1.ivWeekNext.setEnabled(false);
         var1.ivWeekNext.setImageResource(2131623996);
      }

      ViewKt.clickDelay$default((View)var1.ivWeekPrev, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final DialogAllWeekPlanBinding $this_apply;
         final AllWeekPlanDialog this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            AllWeekPlanDialog var2 = this.this$0;
            List var4 = var2.getAllWeekPlan();
            AllWeekPlanDialog var3 = this.this$0;
            var3.currentYearIndex = var3.currentYearIndex - 1;
            var2.currentYear = (YearWeekInfo)CollectionsKt.getOrNull(var4, var3.currentYearIndex);
            TextView var7 = this.$this_apply.tvYear;
            FragmentActivity var8 = this.this$0.getActivity();
            YearWeekInfo var5 = this.this$0.currentYear;
            Integer var6;
            if (var5 != null) {
               var6 = var5.getYear();
            } else {
               var6 = null;
            }

            var7.setText((CharSequence)var8.getString(2131820999, new Object[]{String.valueOf(var6)}));
            this.this$0.updateMonth();
            if (this.this$0.currentYearIndex - 1 < 0) {
               this.$this_apply.ivWeekPrev.setEnabled(false);
               this.$this_apply.ivWeekPrev.setImageResource(2131623998);
            }

            if (!this.$this_apply.ivWeekNext.isEnabled()) {
               this.$this_apply.ivWeekNext.setEnabled(true);
               this.$this_apply.ivWeekNext.setImageResource(2131623995);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivWeekNext, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final DialogAllWeekPlanBinding $this_apply;
         final AllWeekPlanDialog this$0;

         {
            this.this$0 = var1;
            this.$this_apply = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            AllWeekPlanDialog var2 = this.this$0;
            List var4 = var2.getAllWeekPlan();
            AllWeekPlanDialog var3 = this.this$0;
            var3.currentYearIndex = var3.currentYearIndex + 1;
            var2.currentYear = (YearWeekInfo)CollectionsKt.getOrNull(var4, var3.currentYearIndex);
            TextView var8 = this.$this_apply.tvYear;
            FragmentActivity var7 = this.this$0.getActivity();
            YearWeekInfo var5 = this.this$0.currentYear;
            Integer var6;
            if (var5 != null) {
               var6 = var5.getYear();
            } else {
               var6 = null;
            }

            var8.setText((CharSequence)var7.getString(2131820999, new Object[]{String.valueOf(var6)}));
            this.this$0.updateMonth();
            if (this.this$0.currentYearIndex + 1 >= this.this$0.getAllWeekPlan().size()) {
               this.$this_apply.ivWeekNext.setEnabled(false);
               this.$this_apply.ivWeekNext.setImageResource(2131623996);
            }

            if (!this.$this_apply.ivWeekPrev.isEnabled()) {
               this.$this_apply.ivWeekPrev.setEnabled(true);
               this.$this_apply.ivWeekPrev.setImageResource(2131623997);
            }

         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.62F);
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
}
