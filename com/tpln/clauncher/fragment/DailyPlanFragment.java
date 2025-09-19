package com.tpln.clauncher.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tpln.clauncher.activity.AddDailyPlanActivity;
import com.tpln.clauncher.adapter.PagerAdapter;
import com.tpln.clauncher.databinding.ActivityDailyPlanHomeBinding;
import com.tpln.clauncher.utils.UtilKt;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;
import com.tpln.core.exts.FragmentKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.mvvm.fragment.UiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/tpln/clauncher/fragment/DailyPlanFragment;", "Lcom/tpln/mvvm/fragment/UiStateFragment;", "Lcom/tpln/clauncher/databinding/ActivityDailyPlanHomeBinding;", "()V", "viewModel", "Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/DailyPlanViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DailyPlanFragment extends UiStateFragment<ActivityDailyPlanHomeBinding> {
   private final Lazy viewModel$delegate;

   public DailyPlanFragment() {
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

   private final DailyPlanViewModel getViewModel() {
      return (DailyPlanViewModel)this.viewModel$delegate.getValue();
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492907;
   }

   public void initData() {
      FragmentActivity var1 = this.getActivity();
      if (var1 != null) {
         UtilKt.addLottieGuideView((Activity)var1, CollectionsKt.listOf(new String[]{"02.json", "03.json", "04.json", "09.json", "11.json"}));
      }

      ((ActivityDailyPlanHomeBinding)this.getBinding()).setViewModel(this.getViewModel());
      ((ActivityDailyPlanHomeBinding)this.getBinding()).pager.setUserInputEnabled(false);
      ViewPager2 var3 = ((ActivityDailyPlanHomeBinding)this.getBinding()).pager;
      FragmentManager var4 = this.getParentFragmentManager();
      Intrinsics.checkNotNullExpressionValue(var4, "parentFragmentManager");
      Lifecycle var2 = this.getLifecycle();
      Intrinsics.checkNotNullExpressionValue(var2, "lifecycle");
      var3.setAdapter((RecyclerView.Adapter)(new PagerAdapter(var4, var2, CollectionsKt.listOf(new DeskTopUiStateFragment[]{(DeskTopUiStateFragment)DailyPlanListFragment.Companion.newInstance(), (DeskTopUiStateFragment)TimeCalendarFragment.Companion.newInstance()}))));
      ViewKt.clickDelay$default((View)((ActivityDailyPlanHomeBinding)this.getBinding()).tvPlanList, (Function1)(new Function1<TextView, Unit>(this) {
         final DailyPlanFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).pager.setCurrentItem(0);
            Context var2 = this.this$0.getContext();
            if (var2 != null) {
               DailyPlanFragment var4 = this.this$0;
               TextView var3 = ((ActivityDailyPlanHomeBinding)var4.getBinding()).tvTimeCalendar;
               Drawable var6 = ContextCompat.getDrawable(var2, 2131624165);
               if (var6 != null) {
                  var6.setBounds(0, 0, var6.getMinimumWidth(), var6.getMinimumHeight());
                  Unit var5 = Unit.INSTANCE;
               } else {
                  var6 = null;
               }

               var3.setCompoundDrawables((Drawable)null, (Drawable)null, var6, (Drawable)null);
               var3 = ((ActivityDailyPlanHomeBinding)var4.getBinding()).tvPlanList;
               var6 = ContextCompat.getDrawable(var2, 2131624162);
               if (var6 != null) {
                  var6.setBounds(0, 0, var6.getMinimumWidth(), var6.getMinimumHeight());
               } else {
                  var6 = null;
               }

               var3.setCompoundDrawables(var6, (Drawable)null, (Drawable)null, (Drawable)null);
            }

            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).tvPlanList.setTextColor(Color.parseColor("#ff666666"));
            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).tvTimeCalendar.setTextColor(Color.parseColor("#ff999999"));
            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).tvTitle.setText((CharSequence)this.this$0.getString(2131821165));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((ActivityDailyPlanHomeBinding)this.getBinding()).tvTimeCalendar, (Function1)(new Function1<TextView, Unit>(this) {
         final DailyPlanFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).pager.setCurrentItem(1);
            Context var2 = this.this$0.getContext();
            if (var2 != null) {
               DailyPlanFragment var4 = this.this$0;
               TextView var3 = ((ActivityDailyPlanHomeBinding)var4.getBinding()).tvPlanList;
               Drawable var5 = ContextCompat.getDrawable(var2, 2131624163);
               if (var5 != null) {
                  var5.setBounds(0, 0, var5.getMinimumWidth(), var5.getMinimumHeight());
               } else {
                  var5 = null;
               }

               var3.setCompoundDrawables(var5, (Drawable)null, (Drawable)null, (Drawable)null);
               var3 = ((ActivityDailyPlanHomeBinding)var4.getBinding()).tvTimeCalendar;
               var5 = ContextCompat.getDrawable(var2, 2131624164);
               if (var5 != null) {
                  var5.setBounds(0, 0, var5.getMinimumWidth(), var5.getMinimumHeight());
                  Unit var6 = Unit.INSTANCE;
               } else {
                  var5 = null;
               }

               var3.setCompoundDrawables((Drawable)null, (Drawable)null, var5, (Drawable)null);
            }

            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).tvPlanList.setTextColor(Color.parseColor("#ff999999"));
            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).tvTimeCalendar.setTextColor(Color.parseColor("#ff666666"));
            ((ActivityDailyPlanHomeBinding)this.this$0.getBinding()).tvTitle.setText((CharSequence)this.this$0.getString(2131821281));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((ActivityDailyPlanHomeBinding)this.getBinding()).imgAdd, (Function1)(new Function1<ImageView, Unit>(this) {
         final DailyPlanFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            FragmentKt.open((Fragment)this.this$0, AddDailyPlanActivity.class, (new Intent()).putExtra("from", 0));
         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initObserve() {
   }

   public void initView() {
      Bundle var2 = this.getArguments();
      boolean var1 = true;
      if (var2 == null || !var2.getBoolean("intent_show_title")) {
         var1 = false;
      }

      if (var1) {
         TextView var3 = ((ActivityDailyPlanHomeBinding)this.getBinding()).tvTitle;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.tvTitle");
         ViewKt.visible((View)var3);
      }

   }
}
