package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.view.NoScrollViewPager;
import com.tpln.desktop_login.viewmodel.InfoSetViewModel;

public abstract class ActivityInfoSetBinding extends ViewDataBinding {
   public final ImageView ivInfosetBack;
   public final ImageView ivInfosetLaststep;
   @Bindable
   protected InfoSetViewModel mInfoSetViewModel;
   public final RelativeLayout rlInfoSetContent;
   public final RelativeLayout rlInfoSetRoot;
   public final TextView tvInfosetNextstep;
   public final NoScrollViewPager vpInfoSet;

   protected ActivityInfoSetBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, RelativeLayout var6, RelativeLayout var7, TextView var8, NoScrollViewPager var9) {
      super(var1, var2, var3);
      this.ivInfosetBack = var4;
      this.ivInfosetLaststep = var5;
      this.rlInfoSetContent = var6;
      this.rlInfoSetRoot = var7;
      this.tvInfosetNextstep = var8;
      this.vpInfoSet = var9;
   }

   public static ActivityInfoSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityInfoSetBinding bind(View var0, Object var1) {
      return (ActivityInfoSetBinding)bind(var1, var0, R.layout.activity_info_set);
   }

   public static ActivityInfoSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityInfoSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityInfoSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityInfoSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_info_set, var1, var2, var3);
   }

   @Deprecated
   public static ActivityInfoSetBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityInfoSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_info_set, (ViewGroup)null, false, var1);
   }

   public InfoSetViewModel getInfoSetViewModel() {
      return this.mInfoSetViewModel;
   }

   public abstract void setInfoSetViewModel(InfoSetViewModel var1);
}
