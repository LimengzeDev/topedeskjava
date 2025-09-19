package com.tpln.view.widget.magicindicator;

public interface IPagerNavigator {
   void notifyDataSetChanged();

   void onAttachToMagicIndicator();

   void onDetachFromMagicIndicator();

   void onPageScrollStateChanged(int var1);

   void onPageScrolled(int var1, float var2, int var3);

   void onPageSelected(int var1);
}
