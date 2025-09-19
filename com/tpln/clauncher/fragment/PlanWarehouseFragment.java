package com.tpln.clauncher.fragment;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.bean.Plan;
import com.tpln.clauncher.bean.PlanWarehouseCategory;
import com.tpln.clauncher.databinding.FragmentPlanWarehouseBinding;
import com.tpln.clauncher.viewmodel.AddDailyPlanViewModel;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.mvvm.fragment.UiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\f\u0010\u001b\u001a\u00020\u0017*\u00020\u001cH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/fragment/PlanWarehouseFragment;", "Lcom/tpln/mvvm/fragment/UiStateFragment;", "Lcom/tpln/clauncher/databinding/FragmentPlanWarehouseBinding;", "()V", "planAdapter", "com/tpln/clauncher/fragment/PlanWarehouseFragment$planAdapter$2$1", "getPlanAdapter", "()Lcom/tpln/clauncher/fragment/PlanWarehouseFragment$planAdapter$2$1;", "planAdapter$delegate", "Lkotlin/Lazy;", "totals", "", "Lcom/tpln/clauncher/bean/PlanWarehouseCategory;", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "onDestroy", "changeBg", "Landroid/widget/TextView;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanWarehouseFragment extends UiStateFragment<FragmentPlanWarehouseBinding> {
   private final Lazy planAdapter$delegate;
   private List<PlanWarehouseCategory> totals;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$_5XcYzZ5a_u0j63pEVlT2BDwzm4/* $FF was: $r8$lambda$-5XcYzZ5a-u0j63pEVlT2BDwzm4*/(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   public PlanWarehouseFragment() {
      // $FF: Couldn't be decompiled
   }

   private final void changeBg(TextView var1) {
      var1.setBackground(ContextCompat.getDrawable(var1.getContext(), 2131624174));
      var1.setTextColor(Color.parseColor("#FF5161FF"));
      LinearLayout var5 = ((FragmentPlanWarehouseBinding)this.getBinding()).llPlanCategory;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.llPlanCategory");
      ViewGroup var7 = (ViewGroup)var5;
      int var4 = var7.getChildCount();
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            View var6 = var7.getChildAt(var2);
            Intrinsics.checkNotNullExpressionValue(var6, "getChildAt(index)");
            if (var2 != ((FragmentPlanWarehouseBinding)this.getBinding()).llPlanCategory.indexOfChild((View)var1)) {
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type android.widget.TextView");
               TextView var8 = (TextView)var6;
               var8.setBackground(ContextCompat.getDrawable(var1.getContext(), 2131100117));
               var8.setTextColor(Color.parseColor("#FFD4D6EB"));
            }

            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

   }

   private final <undefinedtype> getPlanAdapter() {
      return (<undefinedtype>)this.planAdapter$delegate.getValue();
   }

   private final AddDailyPlanViewModel getViewModel() {
      return (AddDailyPlanViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131493029;
   }

   public void initData() {
      this.getViewModel().getPlanWarehouse();
   }

   public void initObserve() {
      LDBus.INSTANCE.observer("refresh_warehouse", (Function1)(new Function1<Object, Unit>(this) {
         final PlanWarehouseFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            <undefinedtype> var3 = this.this$0.getPlanAdapter();
            Iterator var2 = ((Iterable)var3.getMAllList()).iterator();

            while(var2.hasNext()) {
               ((Plan)var2.next()).setSelected(false);
            }

            var3.notifyDataSetChanged();
         }
      }));
      this.getViewModel().getPlanWarehouseResult().observe((LifecycleOwner)this, new PlanWarehouseFragment$$ExternalSyntheticLambda0((Function1)(new Function1<List<? extends PlanWarehouseCategory>, Unit>(this) {
         final PlanWarehouseFragment this$0;

         // $FF: synthetic method
         public static void $r8$lambda$_jBi45T9lHswR68fH0LW8J8XzRk(PlanWarehouseFragment var0, TextView var1, List var2, View var3) {
            invoke$lambda$6$lambda$3$lambda$2$lambda$1(var0, var1, var2, var3);
         }

         {
            this.this$0 = var1;
         }

         private static final void invoke$lambda$6$lambda$3$lambda$2$lambda$1(PlanWarehouseFragment var0, TextView var1, List var2, View var3) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            Intrinsics.checkNotNullParameter(var1, "$this_apply");
            var0.changeBg(var1);
            var0.getPlanAdapter().setData(((PlanWarehouseCategory)var2.get(((FragmentPlanWarehouseBinding)var0.getBinding()).llPlanCategory.indexOfChild((View)var1))).getDailyPlans());
            SensorsDataAutoTrackHelper.trackViewOnClick(var3);
         }

         public final void invoke(List<PlanWarehouseCategory> var1) {
            this.this$0.totals = var1;
            LinearLayout var5 = ((FragmentPlanWarehouseBinding)this.this$0.getBinding()).llPlanCategory;
            PlanWarehouseFragment var2 = this.this$0;
            Intrinsics.checkNotNullExpressionValue(var1, "list");
            Iterator var3 = ((Iterable)var1).iterator();

            while(var3.hasNext()) {
               PlanWarehouseCategory var4 = (PlanWarehouseCategory)var3.next();
               View var6 = LayoutInflater.from(var5.getContext()).inflate(2131493166, (ViewGroup)null);
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type android.widget.TextView");
               TextView var7 = (TextView)var6;
               LinearLayout.LayoutParams var11 = new LinearLayout.LayoutParams(ScreenUtils.dp2px(75.0F), ScreenUtils.dp2px(58.0F));
               var11.bottomMargin = ScreenUtils.dp2px(23.0F);
               var11.gravity = 1;
               var7.setText((CharSequence)var4.getPlanName());
               var7.setLineSpacing(0.0F, 0.9F);
               var7.setOnClickListener(new PlanWarehouseFragment$initObserve$2$$ExternalSyntheticLambda0(var2, var7, var1));
               var5.addView((View)var7, (ViewGroup.LayoutParams)var11);
            }

            View var9 = var5.getChildAt(0);
            var9.setBackground(ContextCompat.getDrawable(var9.getContext(), 2131624174));
            Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView)var9).setTextColor(Color.parseColor("#FF5161FF"));
            RecyclerView var10 = ((FragmentPlanWarehouseBinding)var2.getBinding()).rvPlan;
            <undefinedtype> var8 = var2.getPlanAdapter();
            var8.setData(((PlanWarehouseCategory)var1.get(0)).getDailyPlans());
            var10.setAdapter((RecyclerView.Adapter)var8);
         }
      })));
   }

   public void initView() {
   }

   public void onDestroy() {
      super.onDestroy();
      LDBus.INSTANCE.remove("refresh_warehouse");
   }
}
