package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class FragmentSexSetBinding extends ViewDataBinding {
   public final ImageView ivVoice;
   public final LinearLayout llSexBg;
   public final LinearLayout llSexContent;
   public final TextView tvSexContent;
   public final TextView tvSexTitle;
   public final View viewSignLeft;

   protected FragmentSexSetBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, LinearLayout var6, TextView var7, TextView var8, View var9) {
      super(var1, var2, var3);
      this.ivVoice = var4;
      this.llSexBg = var5;
      this.llSexContent = var6;
      this.tvSexContent = var7;
      this.tvSexTitle = var8;
      this.viewSignLeft = var9;
   }

   public static FragmentSexSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentSexSetBinding bind(View var0, Object var1) {
      return (FragmentSexSetBinding)bind(var1, var0, R.layout.fragment_sex_set);
   }

   public static FragmentSexSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentSexSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentSexSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentSexSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_sex_set, var1, var2, var3);
   }

   @Deprecated
   public static FragmentSexSetBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentSexSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_sex_set, (ViewGroup)null, false, var1);
   }
}
