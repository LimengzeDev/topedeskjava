package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;
import com.tpln.view.doublescrolllist.DoubleScrollListItemEntity;

public abstract class ItemDoubleScrollListRightBinding extends ViewDataBinding {
   public final LinearLayout llItemDoubleScrollListRight;
   @Bindable
   protected DoubleScrollListItemEntity mItemDoubleScrollListLeft;
   public final TextView tvItemDoubleScrollListRight;

   protected ItemDoubleScrollListRightBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5) {
      super(var1, var2, var3);
      this.llItemDoubleScrollListRight = var4;
      this.tvItemDoubleScrollListRight = var5;
   }

   public static ItemDoubleScrollListRightBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemDoubleScrollListRightBinding bind(View var0, Object var1) {
      return (ItemDoubleScrollListRightBinding)bind(var1, var0, R.layout.item_double_scroll_list_right);
   }

   public static ItemDoubleScrollListRightBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemDoubleScrollListRightBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemDoubleScrollListRightBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemDoubleScrollListRightBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_double_scroll_list_right, var1, var2, var3);
   }

   @Deprecated
   public static ItemDoubleScrollListRightBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemDoubleScrollListRightBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_double_scroll_list_right, (ViewGroup)null, false, var1);
   }

   public DoubleScrollListItemEntity getItemDoubleScrollListLeft() {
      return this.mItemDoubleScrollListLeft;
   }

   public abstract void setItemDoubleScrollListLeft(DoubleScrollListItemEntity var1);
}
