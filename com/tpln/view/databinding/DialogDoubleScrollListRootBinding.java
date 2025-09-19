package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.R;

public abstract class DialogDoubleScrollListRootBinding extends ViewDataBinding {
   public final RecyclerView rvDialogDoubleScrollListRootLeft;
   public final RecyclerView rvDialogDoubleScrollListRootRight;

   protected DialogDoubleScrollListRootBinding(Object var1, View var2, int var3, RecyclerView var4, RecyclerView var5) {
      super(var1, var2, var3);
      this.rvDialogDoubleScrollListRootLeft = var4;
      this.rvDialogDoubleScrollListRootRight = var5;
   }

   public static DialogDoubleScrollListRootBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDoubleScrollListRootBinding bind(View var0, Object var1) {
      return (DialogDoubleScrollListRootBinding)bind(var1, var0, R.layout.dialog_double_scroll_list_root);
   }

   public static DialogDoubleScrollListRootBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogDoubleScrollListRootBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDoubleScrollListRootBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogDoubleScrollListRootBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_double_scroll_list_root, var1, var2, var3);
   }

   @Deprecated
   public static DialogDoubleScrollListRootBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogDoubleScrollListRootBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_double_scroll_list_root, (ViewGroup)null, false, var1);
   }
}
