package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class DialogEnPrimaryPayNewwalLayoutBinding extends ViewDataBinding {
   public final TextView tvHi;
   public final TextView tvLeftBtn;
   public final TextView tvModulesName;
   public final TextView tvPayDesc;
   public final TextView tvPrimaryProDesc;
   public final TextView tvRightBtn;

   protected DialogEnPrimaryPayNewwalLayoutBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, TextView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.tvHi = var4;
      this.tvLeftBtn = var5;
      this.tvModulesName = var6;
      this.tvPayDesc = var7;
      this.tvPrimaryProDesc = var8;
      this.tvRightBtn = var9;
   }

   public static DialogEnPrimaryPayNewwalLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogEnPrimaryPayNewwalLayoutBinding bind(View var0, Object var1) {
      return (DialogEnPrimaryPayNewwalLayoutBinding)bind(var1, var0, R.layout.dialog_en_primary_pay_newwal_layout);
   }

   public static DialogEnPrimaryPayNewwalLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogEnPrimaryPayNewwalLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogEnPrimaryPayNewwalLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogEnPrimaryPayNewwalLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_en_primary_pay_newwal_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogEnPrimaryPayNewwalLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogEnPrimaryPayNewwalLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_en_primary_pay_newwal_layout, (ViewGroup)null, false, var1);
   }
}
