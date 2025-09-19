package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.desktop_login.R;

public abstract class ActivityDeskLanguageSetBinding extends ViewDataBinding {
   public final ConstraintLayout clTitle;
   public final ImageView ivBack;
   public final RecyclerView rvContent;
   public final TextView tvSave;

   protected ActivityDeskLanguageSetBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, RecyclerView var6, TextView var7) {
      super(var1, var2, var3);
      this.clTitle = var4;
      this.ivBack = var5;
      this.rvContent = var6;
      this.tvSave = var7;
   }

   public static ActivityDeskLanguageSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityDeskLanguageSetBinding bind(View var0, Object var1) {
      return (ActivityDeskLanguageSetBinding)bind(var1, var0, R.layout.activity_desk_language_set);
   }

   public static ActivityDeskLanguageSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityDeskLanguageSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityDeskLanguageSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityDeskLanguageSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_desk_language_set, var1, var2, var3);
   }

   @Deprecated
   public static ActivityDeskLanguageSetBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityDeskLanguageSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_desk_language_set, (ViewGroup)null, false, var1);
   }
}
