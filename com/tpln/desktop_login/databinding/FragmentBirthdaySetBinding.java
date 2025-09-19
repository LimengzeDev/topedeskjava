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

public abstract class FragmentBirthdaySetBinding extends ViewDataBinding {
   public final ImageView ivVoice;
   public final LinearLayout llBirthdaySet;
   public final RelativeLayout relPicker;
   public final TextView tvBirthdayContent;
   public final TextView tvBirthdayEnd;
   public final TextView tvBirthdayStart;
   public final TextView tvBirthdayTitle;
   public final TextView tvYearsOld;
   public final View viewSignLeft;

   protected FragmentBirthdaySetBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, RelativeLayout var6, TextView var7, TextView var8, TextView var9, TextView var10, TextView var11, View var12) {
      super(var1, var2, var3);
      this.ivVoice = var4;
      this.llBirthdaySet = var5;
      this.relPicker = var6;
      this.tvBirthdayContent = var7;
      this.tvBirthdayEnd = var8;
      this.tvBirthdayStart = var9;
      this.tvBirthdayTitle = var10;
      this.tvYearsOld = var11;
      this.viewSignLeft = var12;
   }

   public static FragmentBirthdaySetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentBirthdaySetBinding bind(View var0, Object var1) {
      return (FragmentBirthdaySetBinding)bind(var1, var0, R.layout.fragment_birthday_set);
   }

   public static FragmentBirthdaySetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentBirthdaySetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentBirthdaySetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentBirthdaySetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_birthday_set, var1, var2, var3);
   }

   @Deprecated
   public static FragmentBirthdaySetBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentBirthdaySetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_birthday_set, (ViewGroup)null, false, var1);
   }
}
