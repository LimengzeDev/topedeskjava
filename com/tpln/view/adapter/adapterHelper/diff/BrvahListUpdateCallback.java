package com.tpln.view.adapter.adapterHelper.diff;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.module.BaseLoadMoreModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahListUpdateCallback;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "mAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "(Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;)V", "onChanged", "", "position", "", "count", "payload", "", "onInserted", "onMoved", "fromPosition", "toPosition", "onRemoved", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BrvahListUpdateCallback implements ListUpdateCallback {
   private final BaseQuickAdapter<?, ?> mAdapter;

   public BrvahListUpdateCallback(BaseQuickAdapter<?, ?> var1) {
      Intrinsics.checkNotNullParameter(var1, "mAdapter");
      super();
      this.mAdapter = var1;
   }

   public void onChanged(int var1, int var2, Object var3) {
      BaseQuickAdapter var4 = this.mAdapter;
      var4.notifyItemRangeChanged(var1 + var4.getHeaderLayoutCount(), var2, var3);
   }

   public void onInserted(int var1, int var2) {
      BaseQuickAdapter var3 = this.mAdapter;
      var3.notifyItemRangeInserted(var1 + var3.getHeaderLayoutCount(), var2);
   }

   public void onMoved(int var1, int var2) {
      BaseQuickAdapter var3 = this.mAdapter;
      var3.notifyItemMoved(var1 + var3.getHeaderLayoutCount(), var2 + this.mAdapter.getHeaderLayoutCount());
   }

   public void onRemoved(int var1, int var2) {
      BaseLoadMoreModule var5 = this.mAdapter.getMLoadMoreModule$view_release();
      boolean var4 = false;
      boolean var3 = var4;
      if (var5 != null) {
         var3 = var4;
         if (var5.hasLoadMoreView()) {
            var3 = true;
         }
      }

      BaseQuickAdapter var6;
      if (var3 && this.mAdapter.getItemCount() == 0) {
         var6 = this.mAdapter;
         var6.notifyItemRangeRemoved(var1 + var6.getHeaderLayoutCount(), var2 + 1);
      } else {
         var6 = this.mAdapter;
         var6.notifyItemRangeRemoved(var1 + var6.getHeaderLayoutCount(), var2);
      }

   }
}
