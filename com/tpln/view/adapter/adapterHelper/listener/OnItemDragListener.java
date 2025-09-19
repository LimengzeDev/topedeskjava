package com.tpln.view.adapter.adapterHelper.listener;

import androidx.recyclerview.widget.RecyclerView;

public interface OnItemDragListener {
   void onItemDragEnd(RecyclerView.ViewHolder var1, int var2);

   void onItemDragMoving(RecyclerView.ViewHolder var1, int var2, RecyclerView.ViewHolder var3, int var4);

   void onItemDragStart(RecyclerView.ViewHolder var1, int var2);
}
