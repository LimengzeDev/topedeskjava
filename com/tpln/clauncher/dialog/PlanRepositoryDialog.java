package com.tpln.clauncher.dialog;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.IPlan;
import com.tpln.clauncher.databinding.DialogPlanRepositoryBinding;
import com.tpln.clauncher.fragment.HistoryPlanFragment;
import com.tpln.clauncher.fragment.PlanWarehouseFragment;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.LDBus;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\u0010\tJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0002J\u001a\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("},
   d2 = {"Lcom/tpln/clauncher/dialog/PlanRepositoryDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogPlanRepositoryBinding;", "activity", "Landroidx/fragment/app/FragmentActivity;", "block", "Lkotlin/Function1;", "Lcom/tpln/clauncher/bean/IPlan;", "", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getBlock", "()Lkotlin/jvm/functions/Function1;", "fragments", "", "Landroidx/fragment/app/Fragment;", "plan", "tab1Str", "", "getTab1Str", "()Ljava/lang/String;", "tab2Str", "getTab2Str", "tabTitles", "getLayoutId", "", "getTabView", "Landroid/view/View;", "position", "initView", "binding", "initWidthHeight", "onDetachedFromWindow", "setTabLayoutStyle", "setTabUi", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "select", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanRepositoryDialog extends BaseDialog<DialogPlanRepositoryBinding> {
   private final FragmentActivity activity;
   private final Function1<IPlan, Unit> block;
   private final List<Fragment> fragments;
   private IPlan plan;
   private final String tab1Str;
   private final String tab2Str;
   private final List<String> tabTitles;

   // $FF: synthetic method
   public static void $r8$lambda$8VDyzdKhbdxLPn39XLkHe4VuZp0(PlanRepositoryDialog var0, TabLayout.Tab var1, int var2) {
      initView$lambda$2$lambda$1(var0, var1, var2);
   }

   public PlanRepositoryDialog(FragmentActivity var1, Function1<? super IPlan, Unit> var2) {
      String var5;
      String var6;
      label19: {
         Intrinsics.checkNotNullParameter(var1, "activity");
         Intrinsics.checkNotNullParameter(var2, "block");
         super((Context)var1, 2131886306);
         this.activity = var1;
         this.block = var2;
         this.fragments = CollectionsKt.mutableListOf(new Fragment[]{(Fragment)(new PlanWarehouseFragment()), (Fragment)(new HistoryPlanFragment())});
         Application var4 = AppManagerKt.getApplication();
         if (var4 != null) {
            var6 = var4.getString(2131820935);
            var5 = var6;
            if (var6 != null) {
               break label19;
            }
         }

         var5 = "计划库";
      }

      label14: {
         this.tab1Str = var5;
         Application var7 = AppManagerKt.getApplication();
         if (var7 != null) {
            String var3 = var7.getString(2131820927);
            var6 = var3;
            if (var3 != null) {
               break label14;
            }
         }

         var6 = "历史计划";
      }

      this.tab2Str = var6;
      this.tabTitles = CollectionsKt.mutableListOf(new String[]{var5, var6});
   }

   private final View getTabView(int var1) {
      View var2 = LayoutInflater.from(this.getContext()).inflate(2131493167, (ViewGroup)null);
      ((TextView)var2.findViewById(2131297613)).setText((CharSequence)this.tabTitles.get(var1));
      return var2;
   }

   private static final void initView$lambda$2$lambda$1(PlanRepositoryDialog var0, TabLayout.Tab var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "tab");
      var1.setText((CharSequence)var0.tabTitles.get(var2));
   }

   private final void setTabLayoutStyle() {
      TabLayout var4 = ((DialogPlanRepositoryBinding)this.getBinding()).tlPlan;
      int var2 = var4.getTabCount();

      TabLayout.Tab var3;
      for(int var1 = 0; var1 < var2; ++var1) {
         var3 = var4.getTabAt(var1);
         if (var3 != null) {
            var3.setCustomView(this.getTabView(var1));
         }
      }

      var3 = var4.getTabAt(0);
      if (var3 != null) {
         this.setTabUi(var3, true);
      }

   }

   private final void setTabUi(TabLayout.Tab var1, boolean var2) {
      if (var1 != null) {
         View var5 = var1.getCustomView();
         if (var5 != null) {
            TextView var3 = (TextView)var5.findViewById(2131297613);
            Drawable var6;
            if (var2) {
               var3.setTextColor(ContextCompat.getColor(var3.getContext(), 2131099758));
               var6 = ContextCompat.getDrawable(var3.getContext(), 2131231143);
            } else {
               var3.setTextColor(ContextCompat.getColor(var3.getContext(), 2131099868));
               var6 = null;
               Drawable var4 = (Drawable)null;
            }

            var3.setBackground(var6);
         }
      }

   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final Function1<IPlan, Unit> getBlock() {
      return this.block;
   }

   public int getLayoutId() {
      return 2131492993;
   }

   public final String getTab1Str() {
      return this.tab1Str;
   }

   public final String getTab2Str() {
      return this.tab2Str;
   }

   public void initView(DialogPlanRepositoryBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      LDBus.INSTANCE.observer("selected_plan", (Function1)(new Function1<Object, Unit>(this) {
         final PlanRepositoryDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.plan = (IPlan)var1;
         }
      }));
      LDBus.INSTANCE.observer("deleted_plan", (Function1)(new Function1<Object, Unit>(this) {
         final PlanRepositoryDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            HistoryPlan var6 = (HistoryPlan)var1;
            if (this.this$0.plan != null) {
               IPlan var5 = this.this$0.plan;
               Object var4 = null;
               IPlan var7 = var5;
               if (var5 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("plan");
                  var7 = null;
               }

               HistoryPlan var8;
               if (var7 instanceof HistoryPlan) {
                  var8 = (HistoryPlan)var7;
               } else {
                  var8 = null;
               }

               boolean var3 = false;
               boolean var2 = var3;
               if (var8 != null) {
                  var2 = var3;
                  if (var8.getId() == var6.getId()) {
                     var2 = true;
                  }
               }

               if (var2) {
                  var7 = this.this$0.plan;
                  if (var7 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("plan");
                     var7 = (IPlan)var4;
                  }

                  ((HistoryPlan)var7).setDeleted(true);
               }
            }

         }
      }));
      ViewPager2 var2 = var1.vpPlan;
      var2.setAdapter((RecyclerView.Adapter)(new FragmentStateAdapter(this, this.activity) {
         final PlanRepositoryDialog this$0;

         {
            this.this$0 = var1;
         }

         public Fragment createFragment(int var1) {
            return (Fragment)this.this$0.fragments.get(var1);
         }

         public int getItemCount() {
            return this.this$0.fragments.size();
         }
      }));
      var2.setOffscreenPageLimit(this.fragments.size());
      var1.tlPlan.addOnTabSelectedListener((TabLayout.OnTabSelectedListener)(new TabLayout.OnTabSelectedListener(this) {
         final PlanRepositoryDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onTabReselected(TabLayout.Tab var1) {
         }

         public void onTabSelected(TabLayout.Tab var1) {
            this.this$0.setTabUi(var1, true);
            SensorsDataAutoTrackHelper.trackTabLayoutSelected(this, var1);
         }

         public void onTabUnselected(TabLayout.Tab var1) {
            this.this$0.setTabUi(var1, false);
         }
      }));
      (new TabLayoutMediator(var1.tlPlan, var1.vpPlan, new PlanRepositoryDialog$$ExternalSyntheticLambda0(this))).attach();
      this.setTabLayoutStyle();
      ViewKt.clickDelay$default((View)var1.lTitle.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanRepositoryDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.lTitle.tvOk, (Function1)(new Function1<TextView, Unit>(this) {
         final PlanRepositoryDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            IPlan var5 = this.this$0.plan;
            Object var3 = null;
            if (var5 != null) {
               IPlan var4 = this.this$0.plan;
               var5 = var4;
               if (var4 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("plan");
                  var5 = null;
               }

               HistoryPlan var6;
               if (var5 instanceof HistoryPlan) {
                  var6 = (HistoryPlan)var5;
               } else {
                  var6 = null;
               }

               boolean var2 = true;
               if (var6 == null || !var6.isDeleted()) {
                  var2 = false;
               }

               if (!var2) {
                  Function1 var7 = this.this$0.getBlock();
                  var5 = this.this$0.plan;
                  if (var5 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("plan");
                     var5 = (IPlan)var3;
                  }

                  var7.invoke(var5);
                  this.this$0.dismiss();
                  return;
               }
            }

            UIExtsKt.toast$default((Activity)this.this$0.getActivity(), this.this$0.getActivity().getString(2131820944), 0, 2, (Object)null);
         }
      }), 0, 0, false, 14, (Object)null);
      var1.lTitle.tvTitle.setText((CharSequence)this.activity.getString(2131820955));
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

   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      LDBus.INSTANCE.remove("selected_plan");
      LDBus.INSTANCE.remove("deleted_plan");
   }
}
