package com.tpln.mvvm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.mvvm.R;

public abstract class ActivityControllOldChineseBinding extends ViewDataBinding {
   public final LinearLayout content;
   public final TextView des;
   public final TextView ok;
   public final TextView title;

   protected ActivityControllOldChineseBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.content = var4;
      this.des = var5;
      this.ok = var6;
      this.title = var7;
   }

   public static ActivityControllOldChineseBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityControllOldChineseBinding bind(View var0, Object var1) {
      return (ActivityControllOldChineseBinding)bind(var1, var0, R.layout.activity_controll_old_chinese);
   }

   public static ActivityControllOldChineseBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityControllOldChineseBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityControllOldChineseBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityControllOldChineseBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_controll_old_chinese, var1, var2, var3);
   }

   @Deprecated
   public static ActivityControllOldChineseBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityControllOldChineseBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_controll_old_chinese, (ViewGroup)null, false, var1);
   }
}
