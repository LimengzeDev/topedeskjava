package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;
import com.tpln.view.widget.StrokeTextView;

public abstract class DialogLandscapeGameChildTwoBinding extends ViewDataBinding {
   public final ConstraintLayout bgDialogCommonGame;
   public final StrokeTextView btnDialogEnCommonTipsAcceptStroke;
   public final StrokeTextView btnDialogEnCommonTipsCancelStroke;
   public final LinearLayout llDialogEnCommonTipsAccept;
   public final TextView tvDialogEnCommonTipsContent;
   public final TextView tvDialogEnCommonTipsTitle;

   protected DialogLandscapeGameChildTwoBinding(Object var1, View var2, int var3, ConstraintLayout var4, StrokeTextView var5, StrokeTextView var6, LinearLayout var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.bgDialogCommonGame = var4;
      this.btnDialogEnCommonTipsAcceptStroke = var5;
      this.btnDialogEnCommonTipsCancelStroke = var6;
      this.llDialogEnCommonTipsAccept = var7;
      this.tvDialogEnCommonTipsContent = var8;
      this.tvDialogEnCommonTipsTitle = var9;
   }

   public static DialogLandscapeGameChildTwoBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogLandscapeGameChildTwoBinding bind(View var0, Object var1) {
      return (DialogLandscapeGameChildTwoBinding)bind(var1, var0, R.layout.dialog_landscape_game_child_two);
   }

   public static DialogLandscapeGameChildTwoBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogLandscapeGameChildTwoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogLandscapeGameChildTwoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogLandscapeGameChildTwoBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_landscape_game_child_two, var1, var2, var3);
   }

   @Deprecated
   public static DialogLandscapeGameChildTwoBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogLandscapeGameChildTwoBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_landscape_game_child_two, (ViewGroup)null, false, var1);
   }
}
