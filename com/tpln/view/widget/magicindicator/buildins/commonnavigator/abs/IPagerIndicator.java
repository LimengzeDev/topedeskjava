package com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs;

import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public interface IPagerIndicator {
   void onPageScrollStateChanged(int var1);

   void onPageScrolled(int var1, float var2, int var3);

   void onPageSelected(int var1);

   void onPositionDataProvide(List<PositionData> var1);
}
