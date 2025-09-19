package com.google.android.flexbox;

import android.view.View;
import java.util.List;

interface FlexContainer {
   int NOT_SET = -1;

   void addView(View var1);

   void addView(View var1, int var2);

   int getAlignContent();

   int getAlignItems();

   int getChildHeightMeasureSpec(int var1, int var2, int var3);

   int getChildWidthMeasureSpec(int var1, int var2, int var3);

   int getDecorationLengthCrossAxis(View var1);

   int getDecorationLengthMainAxis(View var1, int var2, int var3);

   int getFlexDirection();

   View getFlexItemAt(int var1);

   int getFlexItemCount();

   List<FlexLine> getFlexLines();

   List<FlexLine> getFlexLinesInternal();

   int getFlexWrap();

   int getJustifyContent();

   int getLargestMainSize();

   int getMaxLine();

   int getPaddingBottom();

   int getPaddingEnd();

   int getPaddingLeft();

   int getPaddingRight();

   int getPaddingStart();

   int getPaddingTop();

   View getReorderedFlexItemAt(int var1);

   int getSumOfCrossSize();

   boolean isMainAxisDirectionHorizontal();

   void onNewFlexItemAdded(View var1, int var2, int var3, FlexLine var4);

   void onNewFlexLineAdded(FlexLine var1);

   void removeAllViews();

   void removeViewAt(int var1);

   void setAlignContent(int var1);

   void setAlignItems(int var1);

   void setFlexDirection(int var1);

   void setFlexLines(List<FlexLine> var1);

   void setFlexWrap(int var1);

   void setJustifyContent(int var1);

   void setMaxLine(int var1);

   void updateViewCache(int var1, View var2);
}
