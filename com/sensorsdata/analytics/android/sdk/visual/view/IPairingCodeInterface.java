package com.sensorsdata.analytics.android.sdk.visual.view;

interface IPairingCodeInterface {
   void setBottomLineHeight(int var1);

   void setBottomNormalColor(int var1);

   void setBottomSelectedColor(int var1);

   void setFigures(int var1);

   void setOnPairingCodeChangedListener(OnPairingCodeChangedListener var1);

   void setPairingCodeMargin(int var1);

   void setSelectedBackgroundColor(int var1);

   public interface OnPairingCodeChangedListener {
      void onInputCompleted(CharSequence var1);

      void onPairingCodeChanged(CharSequence var1, int var2, int var3, int var4);
   }
}
