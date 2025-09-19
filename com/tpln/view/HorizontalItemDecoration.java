package com.tpln.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/tpln/view/HorizontalItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "space", "", "mContext", "Landroid/content/Context;", "(ILandroid/content/Context;)V", "dip2px", "dpValue", "", "context", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HorizontalItemDecoration extends RecyclerView.ItemDecoration {
   private final int space;

   public HorizontalItemDecoration(int var1, Context var2) {
      Intrinsics.checkNotNullParameter(var2, "mContext");
      super();
      this.space = this.dip2px((float)var1, var2);
   }

   public final int dip2px(float var1, Context var2) {
      Intrinsics.checkNotNullParameter(var2, "context");
      return (int)(var1 * var2.getResources().getDisplayMetrics().density + 0.5F);
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
      Intrinsics.checkNotNullParameter(var1, "outRect");
      Intrinsics.checkNotNullParameter(var2, "view");
      Intrinsics.checkNotNullParameter(var3, "parent");
      Intrinsics.checkNotNullParameter(var4, "state");
      int var5 = var3.getChildAdapterPosition(var2);
      RecyclerView.Adapter var7 = var3.getAdapter();
      Intrinsics.checkNotNull(var7);
      int var6 = var7.getItemCount();
      if (var5 == 0) {
         var1.left = 0;
         var1.right = this.space / 2;
      } else if (var5 == var6 - 1) {
         var1.left = this.space / 2;
         var1.right = 0;
      } else {
         var1.left = this.space / 2;
         var1.right = this.space / 2;
      }

   }
}
