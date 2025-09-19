package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class DialogDesktopCommonBinding extends ViewDataBinding {
   public final TextView dialogDesktopLeft;
   public final TextView dialogDesktopRight;
   public final TextView dialogDesktopTvConfirm;
   public final TextView dialogDesktopTvTitle;
   public final TextView dialogDesktopTvsmall;
   public final ImageView ivCloseRight;
   public final LinearLayout llDrChooseTitle;
   public final RelativeLayout rlContent;
   public final TextView tvDrChooseTitle;

   protected DialogDesktopCommonBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, TextView var7, TextView var8, ImageView var9, LinearLayout var10, RelativeLayout var11, TextView var12) {
      super(var1, var2, var3);
      this.dialogDesktopLeft = var4;
      this.dialogDesktopRight = var5;
      this.dialogDesktopTvConfirm = var6;
      this.dialogDesktopTvTitle = var7;
      this.dialogDesktopTvsmall = var8;
      this.ivCloseRight = var9;
      this.llDrChooseTitle = var10;
      this.rlContent = var11;
      this.tvDrChooseTitle = var12;
   }

   public static DialogDesktopCommonBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDesktopCommonBinding bind(View var0, Object var1) {
      return (DialogDesktopCommonBinding)bind(var1, var0, R.layout.dialog_desktop_common);
   }

   public static DialogDesktopCommonBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogDesktopCommonBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDesktopCommonBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogDesktopCommonBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_desktop_common, var1, var2, var3);
   }

   @Deprecated
   public static DialogDesktopCommonBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogDesktopCommonBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_desktop_common, (ViewGroup)null, false, var1);
   }
}
