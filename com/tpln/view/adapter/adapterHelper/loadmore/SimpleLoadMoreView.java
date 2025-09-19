package com.tpln.view.adapter.adapterHelper.loadmore;

import android.view.View;
import android.view.ViewGroup;
import com.tpln.view.R;
import com.tpln.view.adapter.adapterHelper.util.AdapterUtilsKt;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/loadmore/SimpleLoadMoreView;", "Lcom/tpln/view/adapter/adapterHelper/loadmore/BaseLoadMoreView;", "()V", "getLoadComplete", "Landroid/view/View;", "holder", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "getLoadEndView", "getLoadFailView", "getLoadingView", "getRootView", "parent", "Landroid/view/ViewGroup;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SimpleLoadMoreView extends BaseLoadMoreView {
   public View getLoadComplete(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      return var1.getView(R.id.load_more_load_complete_view);
   }

   public View getLoadEndView(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      return var1.getView(R.id.load_more_load_end_view);
   }

   public View getLoadFailView(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      return var1.getView(R.id.load_more_load_fail_view);
   }

   public View getLoadingView(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      return var1.getView(R.id.load_more_loading_view);
   }

   public View getRootView(ViewGroup var1) {
      Intrinsics.checkNotNullParameter(var1, "parent");
      return AdapterUtilsKt.getItemView(var1, R.layout.brvah_quick_view_load_more);
   }
}
