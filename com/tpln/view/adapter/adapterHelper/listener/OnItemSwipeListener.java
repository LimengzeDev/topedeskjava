package com.tpln.view.adapter.adapterHelper.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;

public interface OnItemSwipeListener {
   void clearView(RecyclerView.ViewHolder var1, int var2);

   void onItemSwipeMoving(Canvas var1, RecyclerView.ViewHolder var2, float var3, float var4, boolean var5);

   void onItemSwipeStart(RecyclerView.ViewHolder var1, int var2);

   void onItemSwiped(RecyclerView.ViewHolder var1, int var2);
}
