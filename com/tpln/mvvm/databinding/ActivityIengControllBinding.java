package com.tpln.mvvm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.mvvm.R;

public abstract class ActivityIengControllBinding extends ViewDataBinding {
   public final LinearLayout content;
   public final TextView ok;
   public final ImageView tips;
   public final TextView title;

   protected ActivityIengControllBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, ImageView var6, TextView var7) {
      super(var1, var2, var3);
      this.content = var4;
      this.ok = var5;
      this.tips = var6;
      this.title = var7;
   }

   public static ActivityIengControllBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityIengControllBinding bind(View var0, Object var1) {
      return (ActivityIengControllBinding)bind(var1, var0, R.layout.activity_ieng_controll);
   }

   public static ActivityIengControllBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityIengControllBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityIengControllBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityIengControllBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_ieng_controll, var1, var2, var3);
   }

   @Deprecated
   public static ActivityIengControllBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityIengControllBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_ieng_controll, (ViewGroup)null, false, var1);
   }
}
