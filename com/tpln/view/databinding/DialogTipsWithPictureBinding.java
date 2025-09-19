package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class DialogTipsWithPictureBinding extends ViewDataBinding {
   public final Button btnSure;
   public final ConstraintLayout clDialogTipsWithPictureBackground;
   public final ImageView ivDialogTipsWithPictureBackground;
   public final ImageView ivTips;
   public final TextView subTitle;
   public final TextView title;

   protected DialogTipsWithPictureBinding(Object var1, View var2, int var3, Button var4, ConstraintLayout var5, ImageView var6, ImageView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.btnSure = var4;
      this.clDialogTipsWithPictureBackground = var5;
      this.ivDialogTipsWithPictureBackground = var6;
      this.ivTips = var7;
      this.subTitle = var8;
      this.title = var9;
   }

   public static DialogTipsWithPictureBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogTipsWithPictureBinding bind(View var0, Object var1) {
      return (DialogTipsWithPictureBinding)bind(var1, var0, R.layout.dialog_tips_with_picture);
   }

   public static DialogTipsWithPictureBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogTipsWithPictureBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogTipsWithPictureBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogTipsWithPictureBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_tips_with_picture, var1, var2, var3);
   }

   @Deprecated
   public static DialogTipsWithPictureBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogTipsWithPictureBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_tips_with_picture, (ViewGroup)null, false, var1);
   }
}
