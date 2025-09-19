package com.tpln.view.adapter.adapterHelper.module;

import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import com.tpln.view.adapter.adapterHelper.listener.OnUpFetchListener;
import com.tpln.view.adapter.adapterHelper.listener.UpFetchListenerImp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0017J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001a"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/module/BaseUpFetchModule;", "Lcom/tpln/view/adapter/adapterHelper/listener/UpFetchListenerImp;", "baseQuickAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "(Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;)V", "isUpFetchEnable", "", "()Z", "setUpFetchEnable", "(Z)V", "isUpFetching", "setUpFetching", "mUpFetchListener", "Lcom/tpln/view/adapter/adapterHelper/listener/OnUpFetchListener;", "startUpFetchPosition", "", "getStartUpFetchPosition", "()I", "setStartUpFetchPosition", "(I)V", "autoUpFetch", "", "position", "autoUpFetch$view_release", "setOnUpFetchListener", "listener", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BaseUpFetchModule implements UpFetchListenerImp {
   private final BaseQuickAdapter<?, ?> baseQuickAdapter;
   private boolean isUpFetchEnable;
   private boolean isUpFetching;
   private OnUpFetchListener mUpFetchListener;
   private int startUpFetchPosition;

   public BaseUpFetchModule(BaseQuickAdapter<?, ?> var1) {
      Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
      super();
      this.baseQuickAdapter = var1;
      this.startUpFetchPosition = 1;
   }

   public final void autoUpFetch$view_release(int var1) {
      if (this.isUpFetchEnable && !this.isUpFetching && var1 <= this.startUpFetchPosition) {
         OnUpFetchListener var2 = this.mUpFetchListener;
         if (var2 != null) {
            var2.onUpFetch();
         }
      }

   }

   public final int getStartUpFetchPosition() {
      return this.startUpFetchPosition;
   }

   public final boolean isUpFetchEnable() {
      return this.isUpFetchEnable;
   }

   public final boolean isUpFetching() {
      return this.isUpFetching;
   }

   public void setOnUpFetchListener(OnUpFetchListener var1) {
      this.mUpFetchListener = var1;
   }

   public final void setStartUpFetchPosition(int var1) {
      this.startUpFetchPosition = var1;
   }

   public final void setUpFetchEnable(boolean var1) {
      this.isUpFetchEnable = var1;
   }

   public final void setUpFetching(boolean var1) {
      this.isUpFetching = var1;
   }
}
