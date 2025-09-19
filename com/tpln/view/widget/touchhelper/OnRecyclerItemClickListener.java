package com.tpln.view.widget.touchhelper;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;

public abstract class OnRecyclerItemClickListener implements RecyclerView.OnItemTouchListener {
   private GestureDetectorCompat mGestureDetector;
   private RecyclerView recyclerView;

   public OnRecyclerItemClickListener(RecyclerView var1) {
      this.recyclerView = var1;
      this.mGestureDetector = new GestureDetectorCompat(var1.getContext(), new ItemTouchHelperGestureListener(this));
   }

   public boolean onInterceptTouchEvent(RecyclerView var1, MotionEvent var2) {
      this.mGestureDetector.onTouchEvent(var2);
      return false;
   }

   public abstract void onItemClick(RecyclerView.ViewHolder var1);

   public abstract void onItemLongClick(RecyclerView.ViewHolder var1);

   public void onRequestDisallowInterceptTouchEvent(boolean var1) {
   }

   public void onTouchEvent(RecyclerView var1, MotionEvent var2) {
      this.mGestureDetector.onTouchEvent(var2);
   }

   private class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {
      final OnRecyclerItemClickListener this$0;

      private ItemTouchHelperGestureListener(OnRecyclerItemClickListener var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ItemTouchHelperGestureListener(OnRecyclerItemClickListener var1, Object var2) {
         this(var1);
      }

      public void onLongPress(MotionEvent var1) {
         View var2 = this.this$0.recyclerView.findChildViewUnder(var1.getX(), var1.getY());
         if (var2 != null) {
            RecyclerView.ViewHolder var3 = this.this$0.recyclerView.getChildViewHolder(var2);
            this.this$0.onItemLongClick(var3);
         }

      }

      public boolean onSingleTapUp(MotionEvent var1) {
         View var2 = this.this$0.recyclerView.findChildViewUnder(var1.getX(), var1.getY());
         if (var2 != null) {
            RecyclerView.ViewHolder var3 = this.this$0.recyclerView.getChildViewHolder(var2);
            this.this$0.onItemClick(var3);
         }

         return true;
      }
   }
}
