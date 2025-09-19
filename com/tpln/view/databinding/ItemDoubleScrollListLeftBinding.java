package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;
import com.tpln.view.doublescrolllist.DoubleScrollListItemEntity;

public abstract class ItemDoubleScrollListLeftBinding extends ViewDataBinding {
   @Bindable
   protected DoubleScrollListItemEntity mItemDoubleScrollListLeft;
   public final TextView tvItemDoubleScrollListLeft;

   protected ItemDoubleScrollListLeftBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvItemDoubleScrollListLeft = var4;
   }

   public static ItemDoubleScrollListLeftBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemDoubleScrollListLeftBinding bind(View var0, Object var1) {
      return (ItemDoubleScrollListLeftBinding)bind(var1, var0, R.layout.item_double_scroll_list_left);
   }

   public static ItemDoubleScrollListLeftBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemDoubleScrollListLeftBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemDoubleScrollListLeftBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemDoubleScrollListLeftBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_double_scroll_list_left, var1, var2, var3);
   }

   @Deprecated
   public static ItemDoubleScrollListLeftBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemDoubleScrollListLeftBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_double_scroll_list_left, (ViewGroup)null, false, var1);
   }

   public DoubleScrollListItemEntity getItemDoubleScrollListLeft() {
      return this.mItemDoubleScrollListLeft;
   }

   public abstract void setItemDoubleScrollListLeft(DoubleScrollListItemEntity var1);
}
