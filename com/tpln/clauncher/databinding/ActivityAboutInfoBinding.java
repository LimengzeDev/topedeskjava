package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;

public abstract class ActivityAboutInfoBinding extends ViewDataBinding {
   public final Button btnNew;
   public final ImageView ivBack;
   @Bindable
   protected PersonCenterViewModel mViewModel;
   public final TextView tvIcpRecord;
   public final TextView tvTitle;
   public final TextView tvVersion;
   public final TextView tvVersionNew;
   public final TextView tvXy;

   protected ActivityAboutInfoBinding(Object var1, View var2, int var3, Button var4, ImageView var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10) {
      super(var1, var2, var3);
      this.btnNew = var4;
      this.ivBack = var5;
      this.tvIcpRecord = var6;
      this.tvTitle = var7;
      this.tvVersion = var8;
      this.tvVersionNew = var9;
      this.tvXy = var10;
   }

   public static ActivityAboutInfoBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAboutInfoBinding bind(View var0, Object var1) {
      return (ActivityAboutInfoBinding)bind(var1, var0, 2131492893);
   }

   public static ActivityAboutInfoBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAboutInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAboutInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAboutInfoBinding)ViewDataBinding.inflateInternal(var0, 2131492893, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAboutInfoBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAboutInfoBinding)ViewDataBinding.inflateInternal(var0, 2131492893, (ViewGroup)null, false, var1);
   }

   public PersonCenterViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(PersonCenterViewModel var1);
}
