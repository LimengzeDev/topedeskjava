package com.tpln.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0013"},
   d2 = {"Lcom/tpln/view/RecyclerViewSpacesItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "top", "", "left", "bottom", "right", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RecyclerViewSpacesItemDecoration extends RecyclerView.ItemDecoration {
   private final Integer bottom;
   private final Integer left;
   private final Integer right;
   private final Integer top;

   public RecyclerViewSpacesItemDecoration() {
      this((Integer)null, (Integer)null, (Integer)null, (Integer)null, 15, (DefaultConstructorMarker)null);
   }

   public RecyclerViewSpacesItemDecoration(Integer var1, Integer var2, Integer var3, Integer var4) {
      this.top = var1;
      this.left = var2;
      this.bottom = var3;
      this.right = var4;
   }

   // $FF: synthetic method
   public RecyclerViewSpacesItemDecoration(Integer var1, Integer var2, Integer var3, Integer var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
      Intrinsics.checkNotNullParameter(var1, "outRect");
      Intrinsics.checkNotNullParameter(var2, "view");
      Intrinsics.checkNotNullParameter(var3, "parent");
      Intrinsics.checkNotNullParameter(var4, "state");
      Integer var5 = this.top;
      if (var5 != null) {
         var1.top = ((Number)var5).intValue();
      }

      var5 = this.left;
      if (var5 != null) {
         var1.left = ((Number)var5).intValue();
      }

      var5 = this.bottom;
      if (var5 != null) {
         var1.bottom = ((Number)var5).intValue();
      }

      var5 = this.right;
      if (var5 != null) {
         var1.right = ((Number)var5).intValue();
      }

   }
}
