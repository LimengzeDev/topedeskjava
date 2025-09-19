package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class PersonalDaythinkDetailItemDetailHeaderBinding extends ViewDataBinding {
   public final LinearLayout llContent;
   public final TextView modifyTimeTv;
   public final TextView tvCreateTime;
   public final TextView tvTitle;
   public final TextView tvWordNum;

   protected PersonalDaythinkDetailItemDetailHeaderBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.llContent = var4;
      this.modifyTimeTv = var5;
      this.tvCreateTime = var6;
      this.tvTitle = var7;
      this.tvWordNum = var8;
   }

   public static PersonalDaythinkDetailItemDetailHeaderBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static PersonalDaythinkDetailItemDetailHeaderBinding bind(View var0, Object var1) {
      return (PersonalDaythinkDetailItemDetailHeaderBinding)bind(var1, var0, R.layout.personal_daythink_detail_item_detail_header);
   }

   public static PersonalDaythinkDetailItemDetailHeaderBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static PersonalDaythinkDetailItemDetailHeaderBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static PersonalDaythinkDetailItemDetailHeaderBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (PersonalDaythinkDetailItemDetailHeaderBinding)ViewDataBinding.inflateInternal(var0, R.layout.personal_daythink_detail_item_detail_header, var1, var2, var3);
   }

   @Deprecated
   public static PersonalDaythinkDetailItemDetailHeaderBinding inflate(LayoutInflater var0, Object var1) {
      return (PersonalDaythinkDetailItemDetailHeaderBinding)ViewDataBinding.inflateInternal(var0, R.layout.personal_daythink_detail_item_detail_header, (ViewGroup)null, false, var1);
   }
}
