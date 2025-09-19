package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;
import com.tpln.view.widget.StrokeTextView;

public abstract class DialogLandscapeGameChildOneBinding extends ViewDataBinding {
   public final ConstraintLayout bgDialogCommonGame;
   public final StrokeTextView btnDialogEnCommonTipsAcceptStroke;
   public final TextView tvDialogEnCommonTipsContent;
   public final TextView tvDialogEnCommonTipsTitle;

   protected DialogLandscapeGameChildOneBinding(Object var1, View var2, int var3, ConstraintLayout var4, StrokeTextView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.bgDialogCommonGame = var4;
      this.btnDialogEnCommonTipsAcceptStroke = var5;
      this.tvDialogEnCommonTipsContent = var6;
      this.tvDialogEnCommonTipsTitle = var7;
   }

   public static DialogLandscapeGameChildOneBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogLandscapeGameChildOneBinding bind(View var0, Object var1) {
      return (DialogLandscapeGameChildOneBinding)bind(var1, var0, R.layout.dialog_landscape_game_child_one);
   }

   public static DialogLandscapeGameChildOneBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogLandscapeGameChildOneBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogLandscapeGameChildOneBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogLandscapeGameChildOneBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_landscape_game_child_one, var1, var2, var3);
   }

   @Deprecated
   public static DialogLandscapeGameChildOneBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogLandscapeGameChildOneBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_landscape_game_child_one, (ViewGroup)null, false, var1);
   }
}
