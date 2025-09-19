package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.webview.TPWebView;

public abstract class ActivityAgreementBinding extends ViewDataBinding {
   public final ImageView ivBack;
   public final TextView tvTitle;
   public final TPWebView wvLonginAgreement;

   protected ActivityAgreementBinding(Object var1, View var2, int var3, ImageView var4, TextView var5, TPWebView var6) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.tvTitle = var5;
      this.wvLonginAgreement = var6;
   }

   public static ActivityAgreementBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAgreementBinding bind(View var0, Object var1) {
      return (ActivityAgreementBinding)bind(var1, var0, 2131492899);
   }

   public static ActivityAgreementBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAgreementBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAgreementBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAgreementBinding)ViewDataBinding.inflateInternal(var0, 2131492899, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAgreementBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAgreementBinding)ViewDataBinding.inflateInternal(var0, 2131492899, (ViewGroup)null, false, var1);
   }
}
