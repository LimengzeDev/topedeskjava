package com.google.android.flexbox;

import android.os.Parcelable;

interface FlexItem extends Parcelable {
   float FLEX_BASIS_PERCENT_DEFAULT = -1.0F;
   float FLEX_GROW_DEFAULT = 0.0F;
   float FLEX_SHRINK_DEFAULT = 1.0F;
   float FLEX_SHRINK_NOT_SET = 0.0F;
   int MAX_SIZE = 16777215;
   int ORDER_DEFAULT = 1;

   int getAlignSelf();

   float getFlexBasisPercent();

   float getFlexGrow();

   float getFlexShrink();

   int getHeight();

   int getMarginBottom();

   int getMarginEnd();

   int getMarginLeft();

   int getMarginRight();

   int getMarginStart();

   int getMarginTop();

   int getMaxHeight();

   int getMaxWidth();

   int getMinHeight();

   int getMinWidth();

   int getOrder();

   int getWidth();

   boolean isWrapBefore();

   void setAlignSelf(int var1);

   void setFlexBasisPercent(float var1);

   void setFlexGrow(float var1);

   void setFlexShrink(float var1);

   void setHeight(int var1);

   void setMaxHeight(int var1);

   void setMaxWidth(int var1);

   void setMinHeight(int var1);

   void setMinWidth(int var1);

   void setOrder(int var1);

   void setWidth(int var1);

   void setWrapBefore(boolean var1);
}
