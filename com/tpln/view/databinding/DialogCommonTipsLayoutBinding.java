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

public abstract class DialogCommonTipsLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final ImageView close;
   public final LinearLayout content;
   public final TextView des;
   public final TextView ok;
   public final ImageView tips;
   public final TextView title;

   protected DialogCommonTipsLayoutBinding(Object var1, View var2, int var3, TextView var4, ImageView var5, LinearLayout var6, TextView var7, TextView var8, ImageView var9, TextView var10) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.close = var5;
      this.content = var6;
      this.des = var7;
      this.ok = var8;
      this.tips = var9;
      this.title = var10;
   }

   public static DialogCommonTipsLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogCommonTipsLayoutBinding bind(View var0, Object var1) {
      return (DialogCommonTipsLayoutBinding)bind(var1, var0, R.layout.dialog_common_tips_layout);
   }

   public static DialogCommonTipsLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogCommonTipsLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogCommonTipsLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogCommonTipsLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_common_tips_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogCommonTipsLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogCommonTipsLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_common_tips_layout, (ViewGroup)null, false, var1);
   }
}
