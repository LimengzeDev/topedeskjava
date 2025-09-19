package com.tpln.view.adapter.adapterHelper;

import com.tpln.view.adapter.adapterHelper.module.BaseDraggableModule;
import com.tpln.view.adapter.adapterHelper.module.BaseLoadMoreModule;
import com.tpln.view.adapter.adapterHelper.module.BaseUpFetchModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H\u0016J\u0018\u0010\b\u001a\u00020\t2\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005H\u0016¨\u0006\n"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapterModuleImp;", "", "addDraggableModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseDraggableModule;", "baseQuickAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "addLoadMoreModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseLoadMoreModule;", "addUpFetchModule", "Lcom/tpln/view/adapter/adapterHelper/module/BaseUpFetchModule;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
interface BaseQuickAdapterModuleImp {
   BaseDraggableModule addDraggableModule(BaseQuickAdapter<?, ?> var1);

   BaseLoadMoreModule addLoadMoreModule(BaseQuickAdapter<?, ?> var1);

   BaseUpFetchModule addUpFetchModule(BaseQuickAdapter<?, ?> var1);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      public static BaseDraggableModule addDraggableModule(BaseQuickAdapterModuleImp var0, BaseQuickAdapter<?, ?> var1) {
         Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
         return new BaseDraggableModule(var1);
      }

      public static BaseLoadMoreModule addLoadMoreModule(BaseQuickAdapterModuleImp var0, BaseQuickAdapter<?, ?> var1) {
         Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
         return new BaseLoadMoreModule(var1);
      }

      public static BaseUpFetchModule addUpFetchModule(BaseQuickAdapterModuleImp var0, BaseQuickAdapter<?, ?> var1) {
         Intrinsics.checkNotNullParameter(var1, "baseQuickAdapter");
         return new BaseUpFetchModule(var1);
      }
   }
}
