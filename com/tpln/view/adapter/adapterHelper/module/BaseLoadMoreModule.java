package com.tpln.view.adapter.adapterHelper.module;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.listener.LoadMoreListenerImp;
import com.tpln.view.adapter.adapterHelper.listener.OnLoadMoreListener;
import com.tpln.view.adapter.adapterHelper.loadmore.BaseLoadMoreView;
import com.tpln.view.adapter.adapterHelper.loadmore.LoadMoreStatus;
import com.tpln.view.adapter.adapterHelper.viewholder.BaseViewHolder;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020 H\u0000¢\u0006\u0002\b-J\u0006\u0010.\u001a\u00020+J\u0012\u0010/\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u0006\u00102\u001a\u00020\u0006J\b\u00103\u001a\u00020+H\u0002J\u0010\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u000206H\u0002J\u0006\u00107\u001a\u00020+J\u0012\u00108\u001a\u00020+2\b\b\u0002\u00109\u001a\u00020\u0006H\u0007J\u0006\u0010:\u001a\u00020+J\u0006\u0010;\u001a\u00020+J\r\u0010<\u001a\u00020+H\u0000¢\u0006\u0002\b=J\u0012\u0010>\u001a\u00020+2\b\u0010?\u001a\u0004\u0018\u00010$H\u0016J\u0015\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020BH\u0000¢\u0006\u0002\bCR\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010&\u001a\u00020 2\u0006\u0010\r\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010)¨\u0006D"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;", "Lcom/tpln/view/adapter/adapterHelper/listener/LoadMoreListenerImp;", "baseQuickAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "(Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;)V", "enableLoadMoreEndClick", "", "getEnableLoadMoreEndClick", "()Z", "setEnableLoadMoreEndClick", "(Z)V", "isAutoLoadMore", "setAutoLoadMore", "value", "isEnableLoadMore", "setEnableLoadMore", "isEnableLoadMoreIfNotFullPage", "setEnableLoadMoreIfNotFullPage", "<set-?>", "isLoadEndMoreGone", "isLoading", "Lcom/tpln/view/adapter/adapterHelper/loadmore/LoadMoreStatus;", "loadMoreStatus", "getLoadMoreStatus", "()Lcom/tpln/view/adapter/adapterHelper/loadmore/LoadMoreStatus;", "loadMoreView", "Lcom/tpln/view/adapter/adapterHelper/loadmore/BaseLoadMoreView;", "getLoadMoreView", "()Lcom/tpln/view/adapter/adapterHelper/loadmore/BaseLoadMoreView;", "setLoadMoreView", "(Lcom/tpln/view/adapter/adapterHelper/loadmore/BaseLoadMoreView;)V", "loadMoreViewPosition", "", "getLoadMoreViewPosition", "()I", "mLoadMoreListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnLoadMoreListener;", "mNextLoadEnable", "preLoadNumber", "getPreLoadNumber", "setPreLoadNumber", "(I)V", "autoLoadMore", "", "position", "autoLoadMore$view_release", "checkDisableLoadMoreIfNotFullPage", "getTheBiggestNumber", "numbers", "", "hasLoadMoreView", "invokeLoadMoreListener", "isFullScreen", "llm", "Landroidx/recyclerview/widget/LinearLayoutManager;", "loadMoreComplete", "loadMoreEnd", "gone", "loadMoreFail", "loadMoreToLoading", "reset", "reset$view_release", "setOnLoadMoreListener", "listener", "setupViewHolder", "viewHolder", "Lcom/tpln/view/adapter/adapterHelper/viewholder/BaseViewHolder;", "setupViewHolder$view_release", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseLoadMoreModule implements LoadMoreListenerImp {
   private final BaseQuickAdapter<?, ?> baseQuickAdapter;
   private boolean enableLoadMoreEndClick;
   private boolean isAutoLoadMore;
   private boolean isEnableLoadMore;
   private boolean isEnableLoadMoreIfNotFullPage;
   private boolean isLoadEndMoreGone;
   private LoadMoreStatus loadMoreStatus;
   private BaseLoadMoreView loadMoreView;
   private OnLoadMoreListener mLoadMoreListener;
   private boolean mNextLoadEnable;
   private int preLoadNumber;

   // $FF: synthetic method
   public static void $r8$lambda$5oJ9OkxmizuE8fd8_O6EUgNF_Tc(RecyclerView.LayoutManager var0, BaseLoadMoreModule var1) {
      checkDisableLoadMoreIfNotFullPage$lambda-5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$PXQYXHZmEgGcJXcWCF5v16Z9n94(BaseLoadMoreModule var0) {
      invokeLoadMoreListener$lambda-3$lambda-2(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$YsVxi2fwQr8R9qpQxUl_0xayMlY/* $FF was: $r8$lambda$YsVxi2fwQr8R9qpQxUl-0xayMlY*/(BaseLoadMoreModule var0, View var1) {
      setupViewHolder$lambda-1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$sc5_Dcpg1g2W9fu72wPFHqqkpLA(BaseLoadMoreModule var0, RecyclerView.LayoutManager var1) {
      checkDisableLoadMoreIfNotFullPage$lambda-4(var0, var1);
   }

   public BaseLoadMoreModule(BaseQuickAdapter<?, ?> var1) {
      Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
      super();
      this.baseQuickAdapter = var1;
      this.mNextLoadEnable = true;
      this.loadMoreStatus = LoadMoreStatus.Complete;
      this.loadMoreView = LoadMoreModuleConfig.getDefLoadMoreView();
      this.isAutoLoadMore = true;
      this.isEnableLoadMoreIfNotFullPage = true;
      this.preLoadNumber = 1;
   }

   private static final void checkDisableLoadMoreIfNotFullPage$lambda_4/* $FF was: checkDisableLoadMoreIfNotFullPage$lambda-4*/(BaseLoadMoreModule var0, RecyclerView.LayoutManager var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$manager");
      if (var0.isFullScreen((LinearLayoutManager)var1)) {
         var0.mNextLoadEnable = true;
      }

   }

   private static final void checkDisableLoadMoreIfNotFullPage$lambda_5/* $FF was: checkDisableLoadMoreIfNotFullPage$lambda-5*/(RecyclerView.LayoutManager var0, BaseLoadMoreModule var1) {
      Intrinsics.checkNotNullParameter(var0, "$manager");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      StaggeredGridLayoutManager var3 = (StaggeredGridLayoutManager)var0;
      int[] var2 = new int[var3.getSpanCount()];
      var3.findLastCompletelyVisibleItemPositions(var2);
      if (var1.getTheBiggestNumber(var2) + 1 != var1.baseQuickAdapter.getItemCount()) {
         var1.mNextLoadEnable = true;
      }

   }

   private final int getTheBiggestNumber(int[] var1) {
      int var2 = -1;
      int var4 = var2;
      if (var1 != null) {
         int var3 = var1.length;
         byte var8 = 0;
         boolean var7;
         if (var3 == 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (var7) {
            var4 = var2;
         } else {
            int var6 = var1.length;
            var3 = var8;

            while(true) {
               var4 = var2;
               if (var3 >= var6) {
                  break;
               }

               int var5 = var1[var3];
               var4 = var2;
               if (var5 > var2) {
                  var4 = var5;
               }

               ++var3;
               var2 = var4;
            }
         }
      }

      return var4;
   }

   private final void invokeLoadMoreListener() {
      this.loadMoreStatus = LoadMoreStatus.Loading;
      RecyclerView var1 = this.baseQuickAdapter.getMRecyclerView$view_release();
      if (var1 != null) {
         var1.post(new BaseLoadMoreModule$$ExternalSyntheticLambda2(this));
      } else {
         OnLoadMoreListener var2 = this.mLoadMoreListener;
         if (var2 != null) {
            var2.onLoadMore();
         }
      }

   }

   private static final void invokeLoadMoreListener$lambda_3$lambda_2/* $FF was: invokeLoadMoreListener$lambda-3$lambda-2*/(BaseLoadMoreModule var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      OnLoadMoreListener var1 = var0.mLoadMoreListener;
      if (var1 != null) {
         var1.onLoadMore();
      }

   }

   private final boolean isFullScreen(LinearLayoutManager var1) {
      int var2 = var1.findLastCompletelyVisibleItemPosition();
      boolean var4 = true;
      boolean var3 = var4;
      if (var2 + 1 == this.baseQuickAdapter.getItemCount()) {
         if (var1.findFirstCompletelyVisibleItemPosition() != 0) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      return var3;
   }

   // $FF: synthetic method
   public static void loadMoreEnd$default(BaseLoadMoreModule var0, boolean var1, int var2, Object var3) {
      if (var3 == null) {
         if ((var2 & 1) != 0) {
            var1 = false;
         }

         var0.loadMoreEnd(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
      }
   }

   private static final void setupViewHolder$lambda_1/* $FF was: setupViewHolder$lambda-1*/(BaseLoadMoreModule var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var0.loadMoreStatus == LoadMoreStatus.Fail) {
         var0.loadMoreToLoading();
      } else if (var0.loadMoreStatus == LoadMoreStatus.Complete) {
         var0.loadMoreToLoading();
      } else if (var0.enableLoadMoreEndClick && var0.loadMoreStatus == LoadMoreStatus.End) {
         var0.loadMoreToLoading();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public final void autoLoadMore$view_release(int var1) {
      if (this.isAutoLoadMore) {
         if (this.hasLoadMoreView()) {
            if (var1 >= this.baseQuickAdapter.getItemCount() - this.preLoadNumber) {
               if (this.loadMoreStatus == LoadMoreStatus.Complete) {
                  if (this.loadMoreStatus != LoadMoreStatus.Loading) {
                     if (this.mNextLoadEnable) {
                        this.invokeLoadMoreListener();
                     }
                  }
               }
            }
         }
      }
   }

   public final void checkDisableLoadMoreIfNotFullPage() {
      if (!this.isEnableLoadMoreIfNotFullPage) {
         this.mNextLoadEnable = false;
         RecyclerView var2 = this.baseQuickAdapter.getMRecyclerView$view_release();
         if (var2 != null) {
            RecyclerView.LayoutManager var1 = var2.getLayoutManager();
            if (var1 != null) {
               if (var1 instanceof LinearLayoutManager) {
                  var2.postDelayed(new BaseLoadMoreModule$$ExternalSyntheticLambda3(this, var1), 50L);
               } else if (var1 instanceof StaggeredGridLayoutManager) {
                  var2.postDelayed(new BaseLoadMoreModule$$ExternalSyntheticLambda1(var1, this), 50L);
               }

            }
         }
      }
   }

   public final boolean getEnableLoadMoreEndClick() {
      return this.enableLoadMoreEndClick;
   }

   public final LoadMoreStatus getLoadMoreStatus() {
      return this.loadMoreStatus;
   }

   public final BaseLoadMoreView getLoadMoreView() {
      return this.loadMoreView;
   }

   public final int getLoadMoreViewPosition() {
      if (this.baseQuickAdapter.hasEmptyView()) {
         return -1;
      } else {
         BaseQuickAdapter var1 = this.baseQuickAdapter;
         return var1.getHeaderLayoutCount() + var1.getData().size() + var1.getFooterLayoutCount();
      }
   }

   public final int getPreLoadNumber() {
      return this.preLoadNumber;
   }

   public final boolean hasLoadMoreView() {
      if (this.mLoadMoreListener != null && this.isEnableLoadMore) {
         return this.loadMoreStatus == LoadMoreStatus.End && this.isLoadEndMoreGone ? false : ((Collection)this.baseQuickAdapter.getData()).isEmpty() ^ true;
      } else {
         return false;
      }
   }

   public final boolean isAutoLoadMore() {
      return this.isAutoLoadMore;
   }

   public final boolean isEnableLoadMore() {
      return this.isEnableLoadMore;
   }

   public final boolean isEnableLoadMoreIfNotFullPage() {
      return this.isEnableLoadMoreIfNotFullPage;
   }

   public final boolean isLoadEndMoreGone() {
      return this.isLoadEndMoreGone;
   }

   public final boolean isLoading() {
      boolean var1;
      if (this.loadMoreStatus == LoadMoreStatus.Loading) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void loadMoreComplete() {
      if (this.hasLoadMoreView()) {
         this.loadMoreStatus = LoadMoreStatus.Complete;
         this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
         this.checkDisableLoadMoreIfNotFullPage();
      }
   }

   public final void loadMoreEnd() {
      loadMoreEnd$default(this, false, 1, (Object)null);
   }

   public final void loadMoreEnd(boolean var1) {
      if (this.hasLoadMoreView()) {
         this.isLoadEndMoreGone = var1;
         this.loadMoreStatus = LoadMoreStatus.End;
         if (var1) {
            this.baseQuickAdapter.notifyItemRemoved(this.getLoadMoreViewPosition());
         } else {
            this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
         }

      }
   }

   public final void loadMoreFail() {
      if (this.hasLoadMoreView()) {
         this.loadMoreStatus = LoadMoreStatus.Fail;
         this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
      }
   }

   public final void loadMoreToLoading() {
      if (this.loadMoreStatus != LoadMoreStatus.Loading) {
         this.loadMoreStatus = LoadMoreStatus.Loading;
         this.baseQuickAdapter.notifyItemChanged(this.getLoadMoreViewPosition());
         this.invokeLoadMoreListener();
      }
   }

   public final void reset$view_release() {
      if (this.mLoadMoreListener != null) {
         this.setEnableLoadMore(true);
         this.loadMoreStatus = LoadMoreStatus.Complete;
      }

   }

   public final void setAutoLoadMore(boolean var1) {
      this.isAutoLoadMore = var1;
   }

   public final void setEnableLoadMore(boolean var1) {
      boolean var2 = this.hasLoadMoreView();
      this.isEnableLoadMore = var1;
      var1 = this.hasLoadMoreView();
      if (var2) {
         if (!var1) {
            this.baseQuickAdapter.notifyItemRemoved(this.getLoadMoreViewPosition());
         }
      } else if (var1) {
         this.loadMoreStatus = LoadMoreStatus.Complete;
         this.baseQuickAdapter.notifyItemInserted(this.getLoadMoreViewPosition());
      }

   }

   public final void setEnableLoadMoreEndClick(boolean var1) {
      this.enableLoadMoreEndClick = var1;
   }

   public final void setEnableLoadMoreIfNotFullPage(boolean var1) {
      this.isEnableLoadMoreIfNotFullPage = var1;
   }

   public final void setLoadMoreView(BaseLoadMoreView var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.loadMoreView = var1;
   }

   public void setOnLoadMoreListener(OnLoadMoreListener var1) {
      this.mLoadMoreListener = var1;
      this.setEnableLoadMore(true);
   }

   public final void setPreLoadNumber(int var1) {
      if (var1 > 1) {
         this.preLoadNumber = var1;
      }

   }

   public final void setupViewHolder$view_release(BaseViewHolder var1) {
      Intrinsics.checkNotNullParameter(var1, "viewHolder");
      var1.itemView.setOnClickListener(new BaseLoadMoreModule$$ExternalSyntheticLambda0(this));
   }
}
