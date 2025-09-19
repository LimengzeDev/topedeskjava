package com.tpln.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.R.layout;

public abstract class ActivityRootLayoutBinding extends ViewDataBinding {
   public final FrameLayout content;
   public final FrameLayout footer;
   public final FrameLayout header;

   protected ActivityRootLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, FrameLayout var5, FrameLayout var6) {
      super(var1, var2, var3);
      this.content = var4;
      this.footer = var5;
      this.header = var6;
   }

   public static ActivityRootLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityRootLayoutBinding bind(View var0, Object var1) {
      return (ActivityRootLayoutBinding)bind(var1, var0, layout.activity_root_layout);
   }

   public static ActivityRootLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityRootLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityRootLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityRootLayoutBinding)ViewDataBinding.inflateInternal(var0, layout.activity_root_layout, var1, var2, var3);
   }

   @Deprecated
   public static ActivityRootLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityRootLayoutBinding)ViewDataBinding.inflateInternal(var0, layout.activity_root_layout, (ViewGroup)null, false, var1);
   }
}
