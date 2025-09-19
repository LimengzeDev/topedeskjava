package com.tpln.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import com.tpln.view.widget.magicindicator.buildins.ArgbEvaluatorHolder;

public class ColorTransitionPagerTitleView extends SimplePagerTitleView {
   public ColorTransitionPagerTitleView(Context var1) {
      super(var1);
   }

   public void onDeselected(int var1, int var2) {
   }

   public void onEnter(int var1, int var2, float var3, boolean var4) {
      this.setTextColor(ArgbEvaluatorHolder.eval(var3, this.mNormalColor, this.mSelectedColor));
   }

   public void onLeave(int var1, int var2, float var3, boolean var4) {
      this.setTextColor(ArgbEvaluatorHolder.eval(var3, this.mSelectedColor, this.mNormalColor));
   }

   public void onSelected(int var1, int var2) {
   }
}
