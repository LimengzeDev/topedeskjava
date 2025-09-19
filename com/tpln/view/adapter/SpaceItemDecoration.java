package com.tpln.view.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.utils.ScreenUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/view/adapter/SpaceItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "divider", "", "space", "spanCount", "includeEdge", "", "(IIIZ)V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SpaceItemDecoration extends RecyclerView.ItemDecoration {
   private final int divider;
   private final boolean includeEdge;
   private final int space;
   private final int spanCount;

   public SpaceItemDecoration(int var1, int var2, int var3, boolean var4) {
      this.divider = var1;
      this.space = var2;
      this.spanCount = var3;
      this.includeEdge = var4;
   }

   // $FF: synthetic method
   public SpaceItemDecoration(int var1, int var2, int var3, boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = 0;
      }

      if ((var5 & 4) != 0) {
         var3 = 1;
      }

      if ((var5 & 8) != 0) {
         var4 = false;
      }

      this(var1, var2, var3, var4);
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
      Intrinsics.checkNotNullParameter(var1, "outRect");
      Intrinsics.checkNotNullParameter(var2, "view");
      Intrinsics.checkNotNullParameter(var3, "parent");
      Intrinsics.checkNotNullParameter(var4, "state");
      var1.bottom = ScreenUtils.dp2px((float)this.divider);
      if (this.space != 0) {
         int var6 = var3.getChildAdapterPosition(var2);
         int var5 = this.spanCount;
         var6 %= var5;
         if (var6 != 0) {
            if (var6 == 1) {
               var1.left = this.space / var5;
               var1.right = this.space;
            }
         } else {
            var1.left = this.space;
            var1.right = this.space / this.spanCount;
         }
      }

   }
}
