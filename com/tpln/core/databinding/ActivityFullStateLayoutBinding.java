package com.tpln.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.R.layout;
import com.tpln.core.base.widget.state.StatusView;

public abstract class ActivityFullStateLayoutBinding extends ViewDataBinding {
   public final FrameLayout content;
   public final StatusView stateView;

   protected ActivityFullStateLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, StatusView var5) {
      super(var1, var2, var3);
      this.content = var4;
      this.stateView = var5;
   }

   public static ActivityFullStateLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityFullStateLayoutBinding bind(View var0, Object var1) {
      return (ActivityFullStateLayoutBinding)bind(var1, var0, layout.activity_full_state_layout);
   }

   public static ActivityFullStateLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityFullStateLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityFullStateLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityFullStateLayoutBinding)ViewDataBinding.inflateInternal(var0, layout.activity_full_state_layout, var1, var2, var3);
   }

   @Deprecated
   public static ActivityFullStateLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityFullStateLayoutBinding)ViewDataBinding.inflateInternal(var0, layout.activity_full_state_layout, (ViewGroup)null, false, var1);
   }
}
