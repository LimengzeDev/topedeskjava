package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.desktop_login.R;

public abstract class ActivityInteriorEntranceBinding extends ViewDataBinding {
   public final ImageView btnBack;
   public final RecyclerView rvDemo;

   protected ActivityInteriorEntranceBinding(Object var1, View var2, int var3, ImageView var4, RecyclerView var5) {
      super(var1, var2, var3);
      this.btnBack = var4;
      this.rvDemo = var5;
   }

   public static ActivityInteriorEntranceBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityInteriorEntranceBinding bind(View var0, Object var1) {
      return (ActivityInteriorEntranceBinding)bind(var1, var0, R.layout.activity_interior_entrance);
   }

   public static ActivityInteriorEntranceBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityInteriorEntranceBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityInteriorEntranceBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityInteriorEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_interior_entrance, var1, var2, var3);
   }

   @Deprecated
   public static ActivityInteriorEntranceBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityInteriorEntranceBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_interior_entrance, (ViewGroup)null, false, var1);
   }
}
