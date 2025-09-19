package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class ActivityNetCheckBinding extends ViewDataBinding {
   public final ImageView ivBack;
   public final TextView tvTitle;
   public final WebView webView;

   protected ActivityNetCheckBinding(Object var1, View var2, int var3, ImageView var4, TextView var5, WebView var6) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.tvTitle = var5;
      this.webView = var6;
   }

   public static ActivityNetCheckBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityNetCheckBinding bind(View var0, Object var1) {
      return (ActivityNetCheckBinding)bind(var1, var0, R.layout.activity_net_check);
   }

   public static ActivityNetCheckBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityNetCheckBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityNetCheckBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityNetCheckBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_net_check, var1, var2, var3);
   }

   @Deprecated
   public static ActivityNetCheckBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityNetCheckBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_net_check, (ViewGroup)null, false, var1);
   }
}
