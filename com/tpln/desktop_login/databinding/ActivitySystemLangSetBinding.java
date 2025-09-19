package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.contrarywind.view.WheelView;
import com.tpln.desktop_login.R;

public abstract class ActivitySystemLangSetBinding extends ViewDataBinding {
   public final ImageView ivContentBg;
   public final TextView tvNextstep;
   public final View viewAddressBg;
   public final View viewTitleTag;
   public final WheelView wvAddress;

   protected ActivitySystemLangSetBinding(Object var1, View var2, int var3, ImageView var4, TextView var5, View var6, View var7, WheelView var8) {
      super(var1, var2, var3);
      this.ivContentBg = var4;
      this.tvNextstep = var5;
      this.viewAddressBg = var6;
      this.viewTitleTag = var7;
      this.wvAddress = var8;
   }

   public static ActivitySystemLangSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivitySystemLangSetBinding bind(View var0, Object var1) {
      return (ActivitySystemLangSetBinding)bind(var1, var0, R.layout.activity_system_lang_set);
   }

   public static ActivitySystemLangSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivitySystemLangSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivitySystemLangSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivitySystemLangSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_system_lang_set, var1, var2, var3);
   }

   @Deprecated
   public static ActivitySystemLangSetBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivitySystemLangSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_system_lang_set, (ViewGroup)null, false, var1);
   }
}
