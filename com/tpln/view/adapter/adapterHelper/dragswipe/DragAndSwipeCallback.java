package com.tpln.view.adapter.adapterHelper.dragswipe;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.R;
import com.tpln.view.adapter.adapterHelper.module.BaseDraggableModule;

public class DragAndSwipeCallback extends ItemTouchHelper.Callback {
   private int mDragMoveFlags = 15;
   private BaseDraggableModule mDraggableModule;
   private float mMoveThreshold = 0.1F;
   private int mSwipeMoveFlags = 32;
   private float mSwipeThreshold = 0.7F;

   public DragAndSwipeCallback(BaseDraggableModule var1) {
      this.mDraggableModule = var1;
   }

   private boolean isViewCreateByAdapter(RecyclerView.ViewHolder var1) {
      int var2 = var1.getItemViewType();
      boolean var3;
      if (var2 != 268435729 && var2 != 268436002 && var2 != 268436275 && var2 != 268436821) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public void clearView(RecyclerView var1, RecyclerView.ViewHolder var2) {
      super.clearView(var1, var2);
      if (!this.isViewCreateByAdapter(var2)) {
         BaseDraggableModule var3;
         if (var2.itemView.getTag(R.id.BaseQuickAdapter_dragging_support) != null && (Boolean)var2.itemView.getTag(R.id.BaseQuickAdapter_dragging_support)) {
            var3 = this.mDraggableModule;
            if (var3 != null) {
               var3.onItemDragEnd(var2);
            }

            var2.itemView.setTag(R.id.BaseQuickAdapter_dragging_support, false);
         }

         if (var2.itemView.getTag(R.id.BaseQuickAdapter_swiping_support) != null && (Boolean)var2.itemView.getTag(R.id.BaseQuickAdapter_swiping_support)) {
            var3 = this.mDraggableModule;
            if (var3 != null) {
               var3.onItemSwipeClear(var2);
            }

            var2.itemView.setTag(R.id.BaseQuickAdapter_swiping_support, false);
         }

      }
   }

   public float getMoveThreshold(RecyclerView.ViewHolder var1) {
      return this.mMoveThreshold;
   }

   public int getMovementFlags(RecyclerView var1, RecyclerView.ViewHolder var2) {
      return this.isViewCreateByAdapter(var2) ? makeMovementFlags(0, 0) : makeMovementFlags(this.mDragMoveFlags, this.mSwipeMoveFlags);
   }

   public float getSwipeThreshold(RecyclerView.ViewHolder var1) {
      return this.mSwipeThreshold;
   }

   public boolean isItemViewSwipeEnabled() {
      BaseDraggableModule var1 = this.mDraggableModule;
      return var1 != null ? var1.isSwipeEnabled() : false;
   }

   public boolean isLongPressDragEnabled() {
      BaseDraggableModule var3 = this.mDraggableModule;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.isDragEnabled()) {
            var1 = var2;
            if (!this.mDraggableModule.hasToggleView()) {
               var1 = true;
            }
         }
      }

      return var1;
   }

   public void onChildDrawOver(Canvas var1, RecyclerView var2, RecyclerView.ViewHolder var3, float var4, float var5, int var6, boolean var7) {
      super.onChildDrawOver(var1, var2, var3, var4, var5, var6, var7);
      if (var6 == 1 && !this.isViewCreateByAdapter(var3)) {
         View var8 = var3.itemView;
         var1.save();
         if (var4 > 0.0F) {
            var1.clipRect((float)var8.getLeft(), (float)var8.getTop(), (float)var8.getLeft() + var4, (float)var8.getBottom());
            var1.translate((float)var8.getLeft(), (float)var8.getTop());
         } else {
            var1.clipRect((float)var8.getRight() + var4, (float)var8.getTop(), (float)var8.getRight(), (float)var8.getBottom());
            var1.translate((float)var8.getRight() + var4, (float)var8.getTop());
         }

         BaseDraggableModule var9 = this.mDraggableModule;
         if (var9 != null) {
            var9.onItemSwiping(var1, var3, var4, var5, var7);
         }

         var1.restore();
      }

   }

   public boolean onMove(RecyclerView var1, RecyclerView.ViewHolder var2, RecyclerView.ViewHolder var3) {
      boolean var4;
      if (var2.getItemViewType() == var3.getItemViewType()) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public void onMoved(RecyclerView var1, RecyclerView.ViewHolder var2, int var3, RecyclerView.ViewHolder var4, int var5, int var6, int var7) {
      super.onMoved(var1, var2, var3, var4, var5, var6, var7);
      BaseDraggableModule var8 = this.mDraggableModule;
      if (var8 != null) {
         var8.onItemDragMoving(var2, var4);
      }

   }

   public void onSelectedChanged(RecyclerView.ViewHolder var1, int var2) {
      Boolean var3 = true;
      BaseDraggableModule var4;
      if (var2 == 2 && !this.isViewCreateByAdapter(var1)) {
         var4 = this.mDraggableModule;
         if (var4 != null) {
            var4.onItemDragStart(var1);
         }

         var1.itemView.setTag(R.id.BaseQuickAdapter_dragging_support, var3);
      } else if (var2 == 1 && !this.isViewCreateByAdapter(var1)) {
         var4 = this.mDraggableModule;
         if (var4 != null) {
            var4.onItemSwipeStart(var1);
         }

         var1.itemView.setTag(R.id.BaseQuickAdapter_swiping_support, var3);
      }

      super.onSelectedChanged(var1, var2);
   }

   public void onSwiped(RecyclerView.ViewHolder var1, int var2) {
      if (!this.isViewCreateByAdapter(var1)) {
         BaseDraggableModule var3 = this.mDraggableModule;
         if (var3 != null) {
            var3.onItemSwiped(var1);
         }
      }

   }

   public void setDragMoveFlags(int var1) {
      this.mDragMoveFlags = var1;
   }

   public void setMoveThreshold(float var1) {
      this.mMoveThreshold = var1;
   }

   public void setSwipeMoveFlags(int var1) {
      this.mSwipeMoveFlags = var1;
   }

   public void setSwipeThreshold(float var1) {
      this.mSwipeThreshold = var1;
   }
}
