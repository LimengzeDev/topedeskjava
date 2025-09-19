package com.tpln.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tpln.core.R.layout;

public abstract class RootLayoutBinding extends ViewDataBinding {
   public final FrameLayout flRootLayoutContent;
   public final LinearLayout llHeader;
   public final ViewStubProxy vError;

   protected RootLayoutBinding(Object var1, View var2, int var3, FrameLayout var4, LinearLayout var5, ViewStubProxy var6) {
      super(var1, var2, var3);
      this.flRootLayoutContent = var4;
      this.llHeader = var5;
      this.vError = var6;
   }

   public static RootLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static RootLayoutBinding bind(View var0, Object var1) {
      return (RootLayoutBinding)bind(var1, var0, layout.root_layout);
   }

   public static RootLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static RootLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static RootLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (RootLayoutBinding)ViewDataBinding.inflateInternal(var0, layout.root_layout, var1, var2, var3);
   }

   @Deprecated
   public static RootLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (RootLayoutBinding)ViewDataBinding.inflateInternal(var0, layout.root_layout, (ViewGroup)null, false, var1);
   }
}
