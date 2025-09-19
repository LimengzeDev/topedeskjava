package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.bean.AlarmTime;
import com.tpln.clauncher.bean.RingtoneDeleGate;

public abstract class ItemAlarmMusicBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   @Bindable
   protected AlarmTime mAlarmBean;
   @Bindable
   protected RingtoneDeleGate mRingtoneBean;
   public final TextView tvMusicName;

   protected ItemAlarmMusicBinding(Object var1, View var2, int var3, ConstraintLayout var4, TextView var5) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.tvMusicName = var5;
   }

   public static ItemAlarmMusicBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAlarmMusicBinding bind(View var0, Object var1) {
      return (ItemAlarmMusicBinding)bind(var1, var0, 2131493041);
   }

   public static ItemAlarmMusicBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemAlarmMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAlarmMusicBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemAlarmMusicBinding)ViewDataBinding.inflateInternal(var0, 2131493041, var1, var2, var3);
   }

   @Deprecated
   public static ItemAlarmMusicBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemAlarmMusicBinding)ViewDataBinding.inflateInternal(var0, 2131493041, (ViewGroup)null, false, var1);
   }

   public AlarmTime getAlarmBean() {
      return this.mAlarmBean;
   }

   public RingtoneDeleGate getRingtoneBean() {
      return this.mRingtoneBean;
   }

   public abstract void setAlarmBean(AlarmTime var1);

   public abstract void setRingtoneBean(RingtoneDeleGate var1);
}
