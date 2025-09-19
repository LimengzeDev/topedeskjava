package com.tpln.desktop_login.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.desktop_login.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"Lcom/tpln/desktop_login/view/GradeSpacesItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "mContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dip2px", "", "dpValue", "", "context", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class GradeSpacesItemDecoration extends RecyclerView.ItemDecoration {
   private final Context mContext;

   public GradeSpacesItemDecoration(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super();
      this.mContext = var1;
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
      if (var3.getChildAdapterPosition(var2) <= 2) {
         var1.top = 0;
      } else {
         var1.top = (int)this.mContext.getResources().getDimension(R.dimen.dp_23);
      }

   }
}
