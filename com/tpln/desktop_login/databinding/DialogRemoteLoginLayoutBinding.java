package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class DialogRemoteLoginLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final TextView des;
   public final TextView ok;
   public final RelativeLayout rlContent;
   public final TextView title;

   protected DialogRemoteLoginLayoutBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, RelativeLayout var7, TextView var8) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.des = var5;
      this.ok = var6;
      this.rlContent = var7;
      this.title = var8;
   }

   public static DialogRemoteLoginLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogRemoteLoginLayoutBinding bind(View var0, Object var1) {
      return (DialogRemoteLoginLayoutBinding)bind(var1, var0, R.layout.dialog_remote_login_layout);
   }

   public static DialogRemoteLoginLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogRemoteLoginLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogRemoteLoginLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogRemoteLoginLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_remote_login_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogRemoteLoginLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogRemoteLoginLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_remote_login_layout, (ViewGroup)null, false, var1);
   }
}
