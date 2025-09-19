package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;
import com.tpln.view.widget.note.WaveView;

public abstract class UserLetterFragmentRecordingBinding extends ViewDataBinding {
   public final Chronometer chronometer;
   public final ImageView ivRecordingControl;
   @Bindable
   protected View.OnClickListener mListener;
   public final TextView tvRecordingOver;
   public final TextView tvRecordingRetry;
   public final WaveView waveView;

   protected UserLetterFragmentRecordingBinding(Object var1, View var2, int var3, Chronometer var4, ImageView var5, TextView var6, TextView var7, WaveView var8) {
      super(var1, var2, var3);
      this.chronometer = var4;
      this.ivRecordingControl = var5;
      this.tvRecordingOver = var6;
      this.tvRecordingRetry = var7;
      this.waveView = var8;
   }

   public static UserLetterFragmentRecordingBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static UserLetterFragmentRecordingBinding bind(View var0, Object var1) {
      return (UserLetterFragmentRecordingBinding)bind(var1, var0, R.layout.user_letter_fragment_recording);
   }

   public static UserLetterFragmentRecordingBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static UserLetterFragmentRecordingBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static UserLetterFragmentRecordingBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (UserLetterFragmentRecordingBinding)ViewDataBinding.inflateInternal(var0, R.layout.user_letter_fragment_recording, var1, var2, var3);
   }

   @Deprecated
   public static UserLetterFragmentRecordingBinding inflate(LayoutInflater var0, Object var1) {
      return (UserLetterFragmentRecordingBinding)ViewDataBinding.inflateInternal(var0, R.layout.user_letter_fragment_recording, (ViewGroup)null, false, var1);
   }

   public View.OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(View.OnClickListener var1);
}
