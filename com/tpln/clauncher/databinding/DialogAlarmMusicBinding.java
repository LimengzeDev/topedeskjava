package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class DialogAlarmMusicBinding extends ViewDataBinding {
   public final LayoutDialogTitleBinding lTitle;
   public final RecyclerView rvMusic;
   public final View vLine;

   protected DialogAlarmMusicBinding(Object var1, View var2, int var3, LayoutDialogTitleBinding var4, RecyclerView var5, View var6) {
      super(var1, var2, var3);
      this.lTitle = var4;
      this.rvMusic = var5;
      this.vLine = var6;
   }

   public static DialogAlarmMusicBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogAlarmMusicBinding bind(View var0, Object var1) {
      return (DialogAlarmMusicBinding)bind(var1, var0, 2131492954);
   }

   public static DialogAlarmMusicBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogAlarmMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogAlarmMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogAlarmMusicBinding)ViewDataBinding.inflateInternal(var0, 2131492954, var1, var2, var3);
   }

   @Deprecated
   public static DialogAlarmMusicBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogAlarmMusicBinding)ViewDataBinding.inflateInternal(var0, 2131492954, (ViewGroup)null, false, var1);
   }
}
