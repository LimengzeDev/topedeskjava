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

public abstract class FragmentAreaSetBinding extends ViewDataBinding {
   public final ImageView ivVoice;
   public final LinearLayout llAreaSet;
   public final RelativeLayout relPicker;
   public final TextView tvArea;
   public final TextView tvAreaContent;
   public final TextView tvAreaTitle;
   public final View viewSignLeft;

   protected FragmentAreaSetBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, RelativeLayout var6, TextView var7, TextView var8, TextView var9, View var10) {
      super(var1, var2, var3);
      this.ivVoice = var4;
      this.llAreaSet = var5;
      this.relPicker = var6;
      this.tvArea = var7;
      this.tvAreaContent = var8;
      this.tvAreaTitle = var9;
      this.viewSignLeft = var10;
   }

   public static FragmentAreaSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentAreaSetBinding bind(View var0, Object var1) {
      return (FragmentAreaSetBinding)bind(var1, var0, R.layout.fragment_area_set);
   }

   public static FragmentAreaSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentAreaSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentAreaSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentAreaSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_area_set, var1, var2, var3);
   }

   @Deprecated
   public static FragmentAreaSetBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentAreaSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_area_set, (ViewGroup)null, false, var1);
   }
}
