package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.databinding.ActivityPlanHomeBinding;
import com.tpln.clauncher.fragment.DailyPlanFragment;
import com.tpln.clauncher.fragment.PlanWeekFragment;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.base.DeskTopStateLessActivity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/tpln/clauncher/activity/PlanHomeActivity;", "Lcom/tpln/desktop_login/base/DeskTopStateLessActivity;", "Lcom/tpln/clauncher/databinding/ActivityPlanHomeBinding;", "()V", "planId", "", "planWeekFragment", "Lcom/tpln/clauncher/fragment/PlanWeekFragment;", "getLayoutId", "", "initData", "", "initObserve", "initView", "Companion", "FragmentAdapter", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PlanHomeActivity extends DeskTopStateLessActivity<ActivityPlanHomeBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String INTENT_PLAN_TYPE = "intent_plan_type";
   public static final String INTENT_SHOW_CREATE_FINISH = "intent_show_create_finish";
   public static final String INTENT_SHOW_TITLE = "intent_show_title";
   public static final String PLAN_DAILY = "plan_daily";
   public static final String PLAN_ID = "plan_id";
   public static final String PLAN_WEEK = "plan_week";
   private String planId;
   private PlanWeekFragment planWeekFragment;

   // $FF: synthetic method
   public static void $r8$lambda$o7FptDinz4TAwBN0I0RnkMw071s(PlanHomeActivity var0, RadioGroup var1, int var2) {
      initView$lambda$3(var0, var1, var2);
   }

   private static final void initView$lambda$3(PlanHomeActivity var0, RadioGroup var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      switch (var2) {
         case 2131297085:
            ((ActivityPlanHomeBinding)var0.getBinding()).pager.setCurrentItem(0);
            break;
         case 2131297086:
            ((ActivityPlanHomeBinding)var0.getBinding()).pager.setCurrentItem(1);
            PlanWeekFragment var3 = var0.planWeekFragment;
            if (var3 != null) {
               var3.refreshData();
            }
      }

      SensorsDataAutoTrackHelper.trackRadioGroup(var1, var2);
   }

   public int getLayoutId() {
      return 2131492918;
   }

   public void initData() {
   }

   public void initObserve() {
   }

   public void initView() {
      FragmentManager var1 = this.getSupportFragmentManager();
      Intrinsics.checkNotNullExpressionValue(var1, "supportFragmentManager");
      Lifecycle var2 = this.getLifecycle();
      Intrinsics.checkNotNullExpressionValue(var2, "lifecycle");
      FragmentAdapter var3 = new FragmentAdapter(this, var1, var2);
      Intent var5 = this.getIntent();
      if (var5 != null) {
         this.planId = var5.getStringExtra("plan_id");
      }

      if (this.getIntent().getStringExtra("intent_plan_type") == null) {
         RadioGroup var6 = ((ActivityPlanHomeBinding)this.getBinding()).rgPlan;
         Intrinsics.checkNotNullExpressionValue(var6, "binding.rgPlan");
         ViewKt.gone((View)var6);
         ImageView var7 = ((ActivityPlanHomeBinding)this.getBinding()).ivTabStart;
         Intrinsics.checkNotNullExpressionValue(var7, "binding.ivTabStart");
         ViewKt.gone((View)var7);
         DailyPlanFragment var8 = new DailyPlanFragment();
         Bundle var9 = new Bundle();
         var9.putBoolean("intent_show_title", true);
         var8.setArguments(var9);
         var3.addFragment((Fragment)var8);
      } else {
         var3.addFragment((Fragment)(new DailyPlanFragment()));
         PlanWeekFragment.Companion var4 = PlanWeekFragment.Companion;
         String var10 = this.planId;
         String var11 = var10;
         if (var10 == null) {
            var11 = "";
         }

         PlanWeekFragment var12 = var4.newInstance(var11, this.getIntent().getBooleanExtra("intent_show_create_finish", false));
         this.planWeekFragment = var12;
         if (var12 != null) {
            var3.addFragment((Fragment)var12);
         }
      }

      ((ActivityPlanHomeBinding)this.getBinding()).pager.setAdapter((RecyclerView.Adapter)var3);
      ((ActivityPlanHomeBinding)this.getBinding()).pager.setUserInputEnabled(false);
      if (Intrinsics.areEqual(this.getIntent().getStringExtra("intent_plan_type"), "plan_week")) {
         ((ActivityPlanHomeBinding)this.getBinding()).rgPlan.check(2131297086);
         ((ActivityPlanHomeBinding)this.getBinding()).pager.setCurrentItem(1, false);
      }

      ((ActivityPlanHomeBinding)this.getBinding()).rgPlan.setOnCheckedChangeListener(new PlanHomeActivity$$ExternalSyntheticLambda0(this));
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"},
      d2 = {"Lcom/tpln/clauncher/activity/PlanHomeActivity$Companion;", "", "()V", "INTENT_PLAN_TYPE", "", "INTENT_SHOW_CREATE_FINISH", "INTENT_SHOW_TITLE", "PLAN_DAILY", "PLAN_ID", "PLAN_WEEK", "start", "", "activity", "Landroid/app/Activity;", "planType", "planId", "app_tclRelease"},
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

      // $FF: synthetic method
      public static void start$default(Companion var0, Activity var1, String var2, String var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         var0.start(var1, var2, var3);
      }

      public final void start(Activity var1, String var2, String var3) {
         Intrinsics.checkNotNullParameter(var1, "activity");
         Intrinsics.checkNotNullParameter(var2, "planType");
         Intent var4 = new Intent((Context)var1, PlanHomeActivity.class);
         var4.putExtra("intent_plan_type", var2);
         var4.putExtra("plan_id", var3);
         var1.startActivity(var4);
      }
   }

   @Metadata(
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/tpln/clauncher/activity/PlanHomeActivity$FragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Lcom/tpln/clauncher/activity/PlanHomeActivity;Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "fragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "addFragment", "", "fragment", "createFragment", "position", "", "getItemCount", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class FragmentAdapter extends FragmentStateAdapter {
      private final ArrayList<Fragment> fragmentList;
      final PlanHomeActivity this$0;

      public FragmentAdapter(PlanHomeActivity var1, FragmentManager var2, Lifecycle var3) {
         Intrinsics.checkNotNullParameter(var2, "fm");
         Intrinsics.checkNotNullParameter(var3, "lifecycle");
         this.this$0 = var1;
         super(var2, var3);
         this.fragmentList = new ArrayList();
      }

      public final void addFragment(Fragment var1) {
         Intrinsics.checkNotNullParameter(var1, "fragment");
         this.fragmentList.add(var1);
      }

      public Fragment createFragment(int var1) {
         Object var2 = this.fragmentList.get(var1);
         Intrinsics.checkNotNullExpressionValue(var2, "fragmentList[position]");
         return (Fragment)var2;
      }

      public int getItemCount() {
         return this.fragmentList.size();
      }
   }
}
