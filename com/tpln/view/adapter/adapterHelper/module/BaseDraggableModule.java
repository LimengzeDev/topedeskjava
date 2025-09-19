package com.tpln.view.adapter.adapterHelper.module;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.view.R;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.dragswipe.DragAndSwipeCallback;
import com.tpln.view.adapter.adapterHelper.listener.DraggableListenerImp;
import com.tpln.view.adapter.adapterHelper.listener.OnItemDragListener;
import com.tpln.view.adapter.adapterHelper.listener.OnItemSwipeListener;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0016\u0018\u0000 [2\u00020\u0001:\u0001[B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u000e\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u0010\u0010=\u001a\u0002042\u0006\u0010>\u001a\u00020?H\u0004J\b\u0010@\u001a\u00020\u0006H\u0016J\u0010\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u000204H\u0002J\b\u0010C\u001a\u00020:H\u0002J\u0015\u0010D\u001a\u00020:2\u0006\u0010E\u001a\u00020FH\u0000¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0018\u0010I\u001a\u00020:2\u0006\u0010J\u001a\u00020?2\u0006\u0010K\u001a\u00020?H\u0016J\u0010\u0010L\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010M\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010N\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010O\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J4\u0010P\u001a\u00020:2\b\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0006H\u0016J\u0012\u0010W\u001a\u00020:2\b\u0010X\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010Y\u001a\u00020:2\b\u0010Z\u001a\u0004\u0018\u00010\"H\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006\\"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule;", "Lcom/tpln/view/adapter/adapterHelper/listener/DraggableListenerImp;", "baseQuickAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "(Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;)V", "isDragEnabled", "", "()Z", "setDragEnabled", "(Z)V", "value", "isDragOnLongPressEnabled", "setDragOnLongPressEnabled", "isSwipeEnabled", "setSwipeEnabled", "itemTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/ItemTouchHelper;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/ItemTouchHelper;)V", "itemTouchHelperCallback", "Lcom/tpln/view/adapter/adapterHelper/dragswipe/DragAndSwipeCallback;", "getItemTouchHelperCallback", "()Lcom/tpln/view/adapter/adapterHelper/dragswipe/DragAndSwipeCallback;", "setItemTouchHelperCallback", "(Lcom/tpln/view/adapter/adapterHelper/dragswipe/DragAndSwipeCallback;)V", "mOnItemDragListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemDragListener;", "getMOnItemDragListener", "()Lcom/tpln/view/adapter/adapterHelper/listener/OnItemDragListener;", "setMOnItemDragListener", "(Lcom/tpln/view/adapter/adapterHelper/listener/OnItemDragListener;)V", "mOnItemSwipeListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnItemSwipeListener;", "getMOnItemSwipeListener", "()Lcom/tpln/view/adapter/adapterHelper/listener/OnItemSwipeListener;", "setMOnItemSwipeListener", "(Lcom/tpln/view/adapter/adapterHelper/listener/OnItemSwipeListener;)V", "mOnToggleViewLongClickListener", "Landroid/view/View$OnLongClickListener;", "getMOnToggleViewLongClickListener", "()Landroid/view/View$OnLongClickListener;", "setMOnToggleViewLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "mOnToggleViewTouchListener", "Landroid/view/View$OnTouchListener;", "getMOnToggleViewTouchListener", "()Landroid/view/View$OnTouchListener;", "setMOnToggleViewTouchListener", "(Landroid/view/View$OnTouchListener;)V", "toggleViewId", "", "getToggleViewId", "()I", "setToggleViewId", "(I)V", "attachToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewHolderPosition", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "hasToggleView", "inRange", "position", "initItemTouch", "initView", "holder", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "initView$view_release", "onItemDragEnd", "onItemDragMoving", "source", "target", "onItemDragStart", "onItemSwipeClear", "onItemSwipeStart", "onItemSwiped", "onItemSwiping", "canvas", "Landroid/graphics/Canvas;", "dX", "", "dY", "isCurrentlyActive", "setOnItemDragListener", "onItemDragListener", "setOnItemSwipeListener", "onItemSwipeListener", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseDraggableModule implements DraggableListenerImp {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int NO_TOGGLE_VIEW = 0;
   private final BaseQuickAdapter<?, ?> baseQuickAdapter;
   private boolean isDragEnabled;
   private boolean isDragOnLongPressEnabled;
   private boolean isSwipeEnabled;
   public ItemTouchHelper itemTouchHelper;
   public DragAndSwipeCallback itemTouchHelperCallback;
   private OnItemDragListener mOnItemDragListener;
   private OnItemSwipeListener mOnItemSwipeListener;
   private View.OnLongClickListener mOnToggleViewLongClickListener;
   private View.OnTouchListener mOnToggleViewTouchListener;
   private int toggleViewId;

   // $FF: synthetic method
   public static boolean $r8$lambda$Mk5Pffl445BXA7HY_zn7GVEhNSA(BaseDraggableModule var0, View var1, MotionEvent var2) {
      return _set_isDragOnLongPressEnabled_$lambda-1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$RbjCF_lJSRnSOjg6JqCeOPTeNak/* $FF was: $r8$lambda$RbjCF-lJSRnSOjg6JqCeOPTeNak*/(BaseDraggableModule var0, View var1) {
      return _set_isDragOnLongPressEnabled_$lambda-0(var0, var1);
   }

   public BaseDraggableModule(BaseQuickAdapter<?, ?> var1) {
      Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
      super();
      this.baseQuickAdapter = var1;
      this.initItemTouch();
      this.isDragOnLongPressEnabled = true;
   }

   private static final boolean _set_isDragOnLongPressEnabled_$lambda_0/* $FF was: _set_isDragOnLongPressEnabled_$lambda-0*/(BaseDraggableModule var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var0.isDragEnabled) {
         ItemTouchHelper var2 = var0.getItemTouchHelper();
         Object var3 = var1.getTag(R.id.BaseQuickAdapter_viewholder_support);
         Objects.requireNonNull(var3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
         var2.startDrag((RecyclerView.ViewHolder)var3);
      }

      return true;
   }

   private static final boolean _set_isDragOnLongPressEnabled_$lambda_1/* $FF was: _set_isDragOnLongPressEnabled_$lambda-1*/(BaseDraggableModule var0, View var1, MotionEvent var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      boolean var3;
      if (var2.getAction() == 0 && !var0.isDragOnLongPressEnabled()) {
         if (var0.isDragEnabled) {
            ItemTouchHelper var4 = var0.getItemTouchHelper();
            Object var5 = var1.getTag(R.id.BaseQuickAdapter_viewholder_support);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
            var4.startDrag((RecyclerView.ViewHolder)var5);
         }

         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private final boolean inRange(int var1) {
      boolean var2;
      if (var1 >= 0 && var1 < this.baseQuickAdapter.getData().size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final void initItemTouch() {
      this.setItemTouchHelperCallback(new DragAndSwipeCallback(this));
      this.setItemTouchHelper(new ItemTouchHelper((ItemTouchHelper.Callback)this.getItemTouchHelperCallback()));
   }

   public final void attachToRecyclerView(RecyclerView var1) {
      Intrinsics.checkNotNullParameter(var1, "recyclerView");
      this.getItemTouchHelper().attachToRecyclerView(var1);
   }

   public final ItemTouchHelper getItemTouchHelper() {
      ItemTouchHelper var1 = this.itemTouchHelper;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelper");
         return null;
      }
   }

   public final DragAndSwipeCallback getItemTouchHelperCallback() {
      DragAndSwipeCallback var1 = this.itemTouchHelperCallback;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
         return null;
      }
   }

   protected final OnItemDragListener getMOnItemDragListener() {
      return this.mOnItemDragListener;
   }

   protected final OnItemSwipeListener getMOnItemSwipeListener() {
      return this.mOnItemSwipeListener;
   }

   protected final View.OnLongClickListener getMOnToggleViewLongClickListener() {
      return this.mOnToggleViewLongClickListener;
   }

   protected final View.OnTouchListener getMOnToggleViewTouchListener() {
      return this.mOnToggleViewTouchListener;
   }

   public final int getToggleViewId() {
      return this.toggleViewId;
   }

   protected final int getViewHolderPosition(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      return var1.getAdapterPosition() - this.baseQuickAdapter.getHeaderLayoutCount();
   }

   public boolean hasToggleView() {
      boolean var1;
      if (this.toggleViewId != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void initView$view_release(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      if (this.isDragEnabled && this.hasToggleView()) {
         View var2 = var1.itemView.findViewById(this.toggleViewId);
         if (var2 != null) {
            var2.setTag(R.id.BaseQuickAdapter_viewholder_support, var1);
            if (this.isDragOnLongPressEnabled()) {
               var2.setOnLongClickListener(this.mOnToggleViewLongClickListener);
            } else {
               var2.setOnTouchListener(this.mOnToggleViewTouchListener);
            }
         }
      }

   }

   public final boolean isDragEnabled() {
      return this.isDragEnabled;
   }

   public boolean isDragOnLongPressEnabled() {
      return this.isDragOnLongPressEnabled;
   }

   public final boolean isSwipeEnabled() {
      return this.isSwipeEnabled;
   }

   public void onItemDragEnd(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      OnItemDragListener var2 = this.mOnItemDragListener;
      if (var2 != null) {
         var2.onItemDragEnd(var1, this.getViewHolderPosition(var1));
      }

   }

   public void onItemDragMoving(RecyclerView.ViewHolder var1, RecyclerView.ViewHolder var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      int var3 = this.getViewHolderPosition(var1);
      int var6 = this.getViewHolderPosition(var2);
      if (this.inRange(var3) && this.inRange(var6)) {
         int var4;
         int var5;
         if (var3 < var6) {
            for(var4 = var3; var4 < var6; var4 = var5) {
               List var7 = this.baseQuickAdapter.getData();
               var5 = var4 + 1;
               Collections.swap(var7, var4, var5);
            }
         } else {
            var5 = var6 + 1;
            if (var5 <= var3) {
               var4 = var3;

               while(true) {
                  Collections.swap(this.baseQuickAdapter.getData(), var4, var4 - 1);
                  if (var4 == var5) {
                     break;
                  }

                  --var4;
               }
            }
         }

         this.baseQuickAdapter.notifyItemMoved(var1.getAdapterPosition(), var2.getAdapterPosition());
      }

      OnItemDragListener var8 = this.mOnItemDragListener;
      if (var8 != null) {
         var8.onItemDragMoving(var1, var3, var2, var6);
      }

   }

   public void onItemDragStart(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      OnItemDragListener var2 = this.mOnItemDragListener;
      if (var2 != null) {
         var2.onItemDragStart(var1, this.getViewHolderPosition(var1));
      }

   }

   public void onItemSwipeClear(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      if (this.isSwipeEnabled) {
         OnItemSwipeListener var2 = this.mOnItemSwipeListener;
         if (var2 != null) {
            var2.clearView(var1, this.getViewHolderPosition(var1));
         }
      }

   }

   public void onItemSwipeStart(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      if (this.isSwipeEnabled) {
         OnItemSwipeListener var2 = this.mOnItemSwipeListener;
         if (var2 != null) {
            var2.onItemSwipeStart(var1, this.getViewHolderPosition(var1));
         }
      }

   }

   public void onItemSwiped(RecyclerView.ViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      int var2 = this.getViewHolderPosition(var1);
      if (this.inRange(var2)) {
         this.baseQuickAdapter.getData().remove(var2);
         this.baseQuickAdapter.notifyItemRemoved(var1.getAdapterPosition());
         if (this.isSwipeEnabled) {
            OnItemSwipeListener var3 = this.mOnItemSwipeListener;
            if (var3 != null) {
               var3.onItemSwiped(var1, var2);
            }
         }
      }

   }

   public void onItemSwiping(Canvas var1, RecyclerView.ViewHolder var2, float var3, float var4, boolean var5) {
      if (this.isSwipeEnabled) {
         OnItemSwipeListener var6 = this.mOnItemSwipeListener;
         if (var6 != null) {
            var6.onItemSwipeMoving(var1, var2, var3, var4, var5);
         }
      }

   }

   public final void setDragEnabled(boolean var1) {
      this.isDragEnabled = var1;
   }

   public void setDragOnLongPressEnabled(boolean var1) {
      this.isDragOnLongPressEnabled = var1;
      if (var1) {
         this.mOnToggleViewTouchListener = null;
         this.mOnToggleViewLongClickListener = new BaseDraggableModule$$ExternalSyntheticLambda0(this);
      } else {
         this.mOnToggleViewTouchListener = new BaseDraggableModule$$ExternalSyntheticLambda1(this);
         this.mOnToggleViewLongClickListener = null;
      }

   }

   public final void setItemTouchHelper(ItemTouchHelper var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.itemTouchHelper = var1;
   }

   public final void setItemTouchHelperCallback(DragAndSwipeCallback var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.itemTouchHelperCallback = var1;
   }

   protected final void setMOnItemDragListener(OnItemDragListener var1) {
      this.mOnItemDragListener = var1;
   }

   protected final void setMOnItemSwipeListener(OnItemSwipeListener var1) {
      this.mOnItemSwipeListener = var1;
   }

   protected final void setMOnToggleViewLongClickListener(View.OnLongClickListener var1) {
      this.mOnToggleViewLongClickListener = var1;
   }

   protected final void setMOnToggleViewTouchListener(View.OnTouchListener var1) {
      this.mOnToggleViewTouchListener = var1;
   }

   public void setOnItemDragListener(OnItemDragListener var1) {
      this.mOnItemDragListener = var1;
   }

   public void setOnItemSwipeListener(OnItemSwipeListener var1) {
      this.mOnItemSwipeListener = var1;
   }

   public final void setSwipeEnabled(boolean var1) {
      this.isSwipeEnabled = var1;
   }

   public final void setToggleViewId(int var1) {
      this.toggleViewId = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule$Companion;", "", "()V", "NO_TOGGLE_VIEW", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
