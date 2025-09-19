package com.github.gzuliyujiang.wheelview.contract;

import com.github.gzuliyujiang.wheelview.widget.WheelView;

public interface OnWheelChangedListener {
   void onWheelLoopFinished(WheelView var1);

   void onWheelScrollStateChanged(WheelView var1, int var2);

   void onWheelScrolled(WheelView var1, int var2);

   void onWheelSelected(WheelView var1, int var2);
}
