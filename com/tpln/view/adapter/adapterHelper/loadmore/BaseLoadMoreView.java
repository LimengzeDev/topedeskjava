package com.tpln.view.adapter.adapterHelper.loadmore;

import android.view.View;
import android.view.ViewGroup;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0014\u0010\u0013\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/loadmore/BaseLoadMoreView;", "", "()V", "convert", "", "holder", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "position", "", "loadMoreStatus", "Lcom/tpln/view/adapter/adapterHelper/loadmore/LoadMoreStatus;", "getLoadComplete", "Landroid/view/View;", "getLoadEndView", "getLoadFailView", "getLoadingView", "getRootView", "parent", "Landroid/view/ViewGroup;", "isVisible", "visible", "", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseLoadMoreView {
   private final void isVisible(View var1, boolean var2) {
      byte var3;
      if (var2) {
         var3 = 0;
      } else {
         var3 = 8;
      }

      var1.setVisibility(var3);
   }

   public void convert(BaseViewHolder var1, int var2, LoadMoreStatus var3) {
      Intrinsics.checkNotNullParameter(var1, "holder");
      Intrinsics.checkNotNullParameter(var3, "loadMoreStatus");
      var2 = BaseLoadMoreView.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 == 4) {
                  this.isVisible(this.getLoadingView(var1), false);
                  this.isVisible(this.getLoadComplete(var1), false);
                  this.isVisible(this.getLoadFailView(var1), false);
                  this.isVisible(this.getLoadEndView(var1), true);
               }
            } else {
               this.isVisible(this.getLoadingView(var1), false);
               this.isVisible(this.getLoadComplete(var1), false);
               this.isVisible(this.getLoadFailView(var1), true);
               this.isVisible(this.getLoadEndView(var1), false);
            }
         } else {
            this.isVisible(this.getLoadingView(var1), true);
            this.isVisible(this.getLoadComplete(var1), false);
            this.isVisible(this.getLoadFailView(var1), false);
            this.isVisible(this.getLoadEndView(var1), false);
         }
      } else {
         this.isVisible(this.getLoadingView(var1), false);
         this.isVisible(this.getLoadComplete(var1), true);
         this.isVisible(this.getLoadFailView(var1), false);
         this.isVisible(this.getLoadEndView(var1), false);
      }

   }

   public abstract View getLoadComplete(BaseViewHolder var1);

   public abstract View getLoadEndView(BaseViewHolder var1);

   public abstract View getLoadFailView(BaseViewHolder var1);

   public abstract View getLoadingView(BaseViewHolder var1);

   public abstract View getRootView(ViewGroup var1);

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[LoadMoreStatus.values().length];
         var0[LoadMoreStatus.Complete.ordinal()] = 1;
         var0[LoadMoreStatus.Loading.ordinal()] = 2;
         var0[LoadMoreStatus.Fail.ordinal()] = 3;
         var0[LoadMoreStatus.End.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
