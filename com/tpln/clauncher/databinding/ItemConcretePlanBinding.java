package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.Icon;
import com.tpln.clauncher.bean.Plan;

public abstract class ItemConcretePlanBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   public final ImageView ivPlanBg;
   public final ImageView ivPlanIcon;
   @Bindable
   protected Plan mBean;
   @Bindable
   protected HistoryPlan mHistoryBean;
   @Bindable
   protected Icon mIconBean;
   public final TextView tvPlanName;

   protected ItemConcretePlanBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, ImageView var6, TextView var7) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.ivPlanBg = var5;
      this.ivPlanIcon = var6;
      this.tvPlanName = var7;
   }

   public static ItemConcretePlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemConcretePlanBinding bind(View var0, Object var1) {
      return (ItemConcretePlanBinding)bind(var1, var0, 2131493044);
   }

   public static ItemConcretePlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemConcretePlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemConcretePlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemConcretePlanBinding)ViewDataBinding.inflateInternal(var0, 2131493044, var1, var2, var3);
   }

   @Deprecated
   public static ItemConcretePlanBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemConcretePlanBinding)ViewDataBinding.inflateInternal(var0, 2131493044, (ViewGroup)null, false, var1);
   }

   public Plan getBean() {
      return this.mBean;
   }

   public HistoryPlan getHistoryBean() {
      return this.mHistoryBean;
   }

   public Icon getIconBean() {
      return this.mIconBean;
   }

   public abstract void setBean(Plan var1);

   public abstract void setHistoryBean(HistoryPlan var1);

   public abstract void setIconBean(Icon var1);
}
