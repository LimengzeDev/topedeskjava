package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ViewPopBinding extends ViewDataBinding {
   @Bindable
   protected String mNoonStr;
   @Bindable
   protected String mTimeStr;
   public final TextView tvDelete;
   public final TextView tvEdit;

   protected ViewPopBinding(Object var1, View var2, int var3, TextView var4, TextView var5) {
      super(var1, var2, var3);
      this.tvDelete = var4;
      this.tvEdit = var5;
   }

   public static ViewPopBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ViewPopBinding bind(View var0, Object var1) {
      return (ViewPopBinding)bind(var1, var0, 2131493202);
   }

   public static ViewPopBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ViewPopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ViewPopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ViewPopBinding)ViewDataBinding.inflateInternal(var0, 2131493202, var1, var2, var3);
   }

   @Deprecated
   public static ViewPopBinding inflate(LayoutInflater var0, Object var1) {
      return (ViewPopBinding)ViewDataBinding.inflateInternal(var0, 2131493202, (ViewGroup)null, false, var1);
   }

   public String getNoonStr() {
      return this.mNoonStr;
   }

   public String getTimeStr() {
      return this.mTimeStr;
   }

   public abstract void setNoonStr(String var1);

   public abstract void setTimeStr(String var1);
}
