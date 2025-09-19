package com.tpln.clauncher.fragment;

import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.databinding.FragmentHistoryPlanBinding;
import com.tpln.clauncher.viewmodel.AddDailyPlanViewModel;
import com.tpln.core.utils.LDBus;
import com.tpln.mvvm.fragment.UiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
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
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"},
   d2 = {"Lcom/tpln/clauncher/fragment/HistoryPlanFragment;", "Lcom/tpln/mvvm/fragment/UiStateFragment;", "Lcom/tpln/clauncher/databinding/FragmentHistoryPlanBinding;", "()V", "planAdapter", "com/tpln/clauncher/fragment/HistoryPlanFragment$planAdapter$2$1", "getPlanAdapter", "()Lcom/tpln/clauncher/fragment/HistoryPlanFragment$planAdapter$2$1;", "planAdapter$delegate", "Lkotlin/Lazy;", "selectId", "", "totals", "", "Lcom/tpln/clauncher/bean/HistoryPlan;", "viewModel", "Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/AddDailyPlanViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "onDestroy", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class HistoryPlanFragment extends UiStateFragment<FragmentHistoryPlanBinding> {
   private final Lazy planAdapter$delegate;
   private long selectId;
   private List<HistoryPlan> totals;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static boolean $r8$lambda$afXH6fQ0FowsJA3Nw326aFWB5zg(HistoryPlanFragment var0, View var1, DragEvent var2) {
      return initView$lambda$4(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$fUwGS1YvAEdwuptognrxz1_vkdE(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$gb8ODFWekjiQSolYwA_rd8H07JI(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public HistoryPlanFragment() {
      // $FF: Couldn't be decompiled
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

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final boolean initView$lambda$4(HistoryPlanFragment var0, View var1, DragEvent var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Object var4 = var2.getLocalState();
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
      ConstraintLayout var5 = (ConstraintLayout)var4;
      int var3 = var2.getAction();
      if (var3 != 1) {
         if (var3 != 3) {
            if (var3 == 4) {
               var5.setVisibility(0);
            }
         } else {
            var3 = Integer.parseInt(var2.getClipData().getItemAt(0).getText().toString());
            List var6 = var0.totals;
            if (var6 != null) {
               HistoryPlan var7 = (HistoryPlan)CollectionsKt.getOrNull(var6, var3);
               if (var7 != null) {
                  var0.getViewModel().removeHistoryPlan(var7.getId());
                  if (var7.isSelected()) {
                     LDBus.INSTANCE.sendSpecial("deleted_plan", var7);
                  }
               }
            }
         }
      } else {
         var5.setVisibility(4);
      }

      return true;
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131493027;
   }

   public void initData() {
      this.getViewModel().getHistoryPlan();
   }

   public void initObserve() {
      LDBus.INSTANCE.observer("refresh_history", (Function1)(new Function1<Object, Unit>(this) {
         final HistoryPlanFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.selectId = 0L;
            <undefinedtype> var3 = this.this$0.getPlanAdapter();
            Iterator var2 = ((Iterable)var3.getMAllList()).iterator();

            while(var2.hasNext()) {
               ((HistoryPlan)var2.next()).setSelected(false);
            }

            var3.notifyDataSetChanged();
         }
      }));
      LiveData var1 = this.getViewModel().getHistoryPlanResult();
      LifecycleOwner var2 = (LifecycleOwner)this;
      var1.observe(var2, new HistoryPlanFragment$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends List<HistoryPlan>>, Unit>(this) {
         final HistoryPlanFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<? extends List<HistoryPlan>> var1) {
            if (var1 instanceof Result.Success) {
               HistoryPlanFragment var4 = this.this$0;
               Result.Success var5 = (Result.Success)var1;
               Object var9 = var5.getData();
               HistoryPlanFragment var7 = this.this$0;
               List var6 = (List)var9;
               HistoryPlan var10 = null;
               Object var3 = null;
               if (var6 != null) {
                  Iterator var8 = ((Iterable)var6).iterator();

                  boolean var2;
                  do {
                     var9 = var3;
                     if (!var8.hasNext()) {
                        break;
                     }

                     var9 = var8.next();
                     if (((HistoryPlan)var9).getId() == var7.selectId) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }
                  } while(!var2);

                  var10 = (HistoryPlan)var9;
               }

               if (var10 != null) {
                  var10.setSelected(true);
               }

               var4.totals = var6;
               this.this$0.getPlanAdapter().setData((List)var5.getData());
            } else if (var1 instanceof Result.NoData) {
               Group var11 = ((FragmentHistoryPlanBinding)this.this$0.getBinding()).gGroup;
               Intrinsics.checkNotNullExpressionValue(var11, "binding.gGroup");
               ((View)var11).setVisibility(8);
               TextView var12 = ((FragmentHistoryPlanBinding)this.this$0.getBinding()).tvEmpty;
               Intrinsics.checkNotNullExpressionValue(var12, "binding.tvEmpty");
               ((View)var12).setVisibility(0);
            }

         }
      })));
      this.getViewModel().removeHistoryPlanResult().observe(var2, new HistoryPlanFragment$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends String>, Unit>(this) {
         final HistoryPlanFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<String> var1) {
            if (var1 instanceof Result.Success) {
               this.this$0.getViewModel().getHistoryPlan();
            }

         }
      })));
   }

   public void initView() {
      ((FragmentHistoryPlanBinding)this.getBinding()).rvHistoryPlan.setAdapter((RecyclerView.Adapter)this.getPlanAdapter());
      ((FragmentHistoryPlanBinding)this.getBinding()).vBg.setOnDragListener(new HistoryPlanFragment$$ExternalSyntheticLambda0(this));
   }

   public void onDestroy() {
      super.onDestroy();
      LDBus.INSTANCE.remove("refresh_history");
   }
}
