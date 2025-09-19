package com.tpln.webview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.webview.R;
import com.tpln.webview.WVViewModel;

public abstract class ActivityWebviewShowBinding extends ViewDataBinding {
   @Bindable
   protected WVViewModel mVm;
   public final LinearLayout rootLayout;

   protected ActivityWebviewShowBinding(Object var1, View var2, int var3, LinearLayout var4) {
      super(var1, var2, var3);
      this.rootLayout = var4;
   }

   public static ActivityWebviewShowBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityWebviewShowBinding bind(View var0, Object var1) {
      return (ActivityWebviewShowBinding)bind(var1, var0, R.layout.activity_webview_show);
   }

   public static ActivityWebviewShowBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityWebviewShowBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityWebviewShowBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityWebviewShowBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_webview_show, var1, var2, var3);
   }

   @Deprecated
   public static ActivityWebviewShowBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityWebviewShowBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_webview_show, (ViewGroup)null, false, var1);
   }

   public WVViewModel getVm() {
      return this.mVm;
   }

   public abstract void setVm(WVViewModel var1);
}
