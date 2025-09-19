package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.webview.TPWebView;

public abstract class ActivityAgreementWebBinding extends ViewDataBinding {
   public final TextView btnSure;
   public final ImageView ivAgreeState;
   public final ImageView ivBgRoot;
   public final ImageView ivLoginBack;
   public final LinearLayout llAgree;
   public final RelativeLayout llContainer;
   public final TextView tvAgree;
   public final TPWebView wvLonginAgreement;

   protected ActivityAgreementWebBinding(Object var1, View var2, int var3, TextView var4, ImageView var5, ImageView var6, ImageView var7, LinearLayout var8, RelativeLayout var9, TextView var10, TPWebView var11) {
      super(var1, var2, var3);
      this.btnSure = var4;
      this.ivAgreeState = var5;
      this.ivBgRoot = var6;
      this.ivLoginBack = var7;
      this.llAgree = var8;
      this.llContainer = var9;
      this.tvAgree = var10;
      this.wvLonginAgreement = var11;
   }

   public static ActivityAgreementWebBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAgreementWebBinding bind(View var0, Object var1) {
      return (ActivityAgreementWebBinding)bind(var1, var0, R.layout.activity_agreement_web);
   }

   public static ActivityAgreementWebBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAgreementWebBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAgreementWebBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAgreementWebBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_agreement_web, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAgreementWebBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAgreementWebBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_agreement_web, (ViewGroup)null, false, var1);
   }
}
