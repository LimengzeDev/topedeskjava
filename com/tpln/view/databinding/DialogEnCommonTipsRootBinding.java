package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class DialogEnCommonTipsRootBinding extends ViewDataBinding {
   public final LinearLayout llDialogEnCommonTipsRoot;

   protected DialogEnCommonTipsRootBinding(Object var1, View var2, int var3, LinearLayout var4) {
      super(var1, var2, var3);
      this.llDialogEnCommonTipsRoot = var4;
   }

   public static DialogEnCommonTipsRootBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogEnCommonTipsRootBinding bind(View var0, Object var1) {
      return (DialogEnCommonTipsRootBinding)bind(var1, var0, R.layout.dialog_en_common_tips_root);
   }

   public static DialogEnCommonTipsRootBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogEnCommonTipsRootBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogEnCommonTipsRootBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogEnCommonTipsRootBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_en_common_tips_root, var1, var2, var3);
   }

   @Deprecated
   public static DialogEnCommonTipsRootBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogEnCommonTipsRootBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_en_common_tips_root, (ViewGroup)null, false, var1);
   }
}
