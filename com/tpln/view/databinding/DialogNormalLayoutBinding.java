package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class DialogNormalLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final ImageView close;
   public final LinearLayout content;
   public final TextView des;
   public final TextView desSnapBottom;
   public final TextView ok;
   public final TextView title;

   protected DialogNormalLayoutBinding(Object var1, View var2, int var3, TextView var4, ImageView var5, LinearLayout var6, TextView var7, TextView var8, TextView var9, TextView var10) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.close = var5;
      this.content = var6;
      this.des = var7;
      this.desSnapBottom = var8;
      this.ok = var9;
      this.title = var10;
   }

   public static DialogNormalLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogNormalLayoutBinding bind(View var0, Object var1) {
      return (DialogNormalLayoutBinding)bind(var1, var0, R.layout.dialog_normal_layout);
   }

   public static DialogNormalLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogNormalLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogNormalLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogNormalLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_normal_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogNormalLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogNormalLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_normal_layout, (ViewGroup)null, false, var1);
   }
}
