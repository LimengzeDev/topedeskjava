package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class PersonalLetterItemWriteRecordBinding extends ViewDataBinding {
   public final ImageView ivRecordControl;
   public final LinearLayout llRecordControl;
   public final ImageView llRecordDelete;
   @Bindable
   protected View.OnClickListener mListener;
   public final RelativeLayout relRecordContent;
   public final SeekBar seekBar;
   public final Chronometer tvEndTime;
   public final Chronometer tvStartTime;

   protected PersonalLetterItemWriteRecordBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, ImageView var6, RelativeLayout var7, SeekBar var8, Chronometer var9, Chronometer var10) {
      super(var1, var2, var3);
      this.ivRecordControl = var4;
      this.llRecordControl = var5;
      this.llRecordDelete = var6;
      this.relRecordContent = var7;
      this.seekBar = var8;
      this.tvEndTime = var9;
      this.tvStartTime = var10;
   }

   public static PersonalLetterItemWriteRecordBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static PersonalLetterItemWriteRecordBinding bind(View var0, Object var1) {
      return (PersonalLetterItemWriteRecordBinding)bind(var1, var0, R.layout.personal_letter_item_write_record);
   }

   public static PersonalLetterItemWriteRecordBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static PersonalLetterItemWriteRecordBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static PersonalLetterItemWriteRecordBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (PersonalLetterItemWriteRecordBinding)ViewDataBinding.inflateInternal(var0, R.layout.personal_letter_item_write_record, var1, var2, var3);
   }

   @Deprecated
   public static PersonalLetterItemWriteRecordBinding inflate(LayoutInflater var0, Object var1) {
      return (PersonalLetterItemWriteRecordBinding)ViewDataBinding.inflateInternal(var0, R.layout.personal_letter_item_write_record, (ViewGroup)null, false, var1);
   }

   public View.OnClickListener getListener() {
      return this.mListener;
   }

   public abstract void setListener(View.OnClickListener var1);
}
