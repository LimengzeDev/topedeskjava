package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class ItemInteriorEntranceBinding extends ViewDataBinding {
   public final AppCompatTextView tvDemoName;

   protected ItemInteriorEntranceBinding(Object var1, View var2, int var3, AppCompatTextView var4) {
      super(var1, var2, var3);
      this.tvDemoName = var4;
   }

   public static ItemInteriorEntranceBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemInteriorEntranceBinding bind(View var0, Object var1) {
      return (ItemInteriorEntranceBinding)bind(var1, var0, R.layout.item_interior_entrance);
   }

   public static ItemInteriorEntranceBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemInteriorEntranceBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemInteriorEntranceBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemInteriorEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_interior_entrance, var1, var2, var3);
   }

   @Deprecated
   public static ItemInteriorEntranceBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemInteriorEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_interior_entrance, (ViewGroup)null, false, var1);
   }
}
