package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.desktop_login.R;

public abstract class FragmentGradeSetBinding extends ViewDataBinding {
   public final ImageView ivVoice;
   public final LinearLayout llGradeBg;
   public final RecyclerView recyclerView;
   public final TextView tvGradeContent;
   public final TextView tvGradeTitle;
   public final View viewSignLeft;

   protected FragmentGradeSetBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, RecyclerView var6, TextView var7, TextView var8, View var9) {
      super(var1, var2, var3);
      this.ivVoice = var4;
      this.llGradeBg = var5;
      this.recyclerView = var6;
      this.tvGradeContent = var7;
      this.tvGradeTitle = var8;
      this.viewSignLeft = var9;
   }

   public static FragmentGradeSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentGradeSetBinding bind(View var0, Object var1) {
      return (FragmentGradeSetBinding)bind(var1, var0, R.layout.fragment_grade_set);
   }

   public static FragmentGradeSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentGradeSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentGradeSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentGradeSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_grade_set, var1, var2, var3);
   }

   @Deprecated
   public static FragmentGradeSetBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentGradeSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_grade_set, (ViewGroup)null, false, var1);
   }
}
