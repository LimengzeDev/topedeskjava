package com.tpln.view.adapter.adapterHelper.provider;

import com.tpln.view.adapter.adapterHelper.BaseNodeAdapter;
import com.tpln.view.adapter.adapterHelper.BaseProviderMultiAdapter;
import com.tpln.view.adapter.adapterHelper.entity.node.BaseNode;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/provider/BaseNodeProvider;", "Lcom/tpln/view/adapter/adapterHelper/provider/BaseItemProvider;", "Lcom/tpln/view/adapter/adapterHelper/entity/node/BaseNode;", "()V", "getAdapter", "Lcom/tpln/view/adapter/adapterHelper/BaseNodeAdapter;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseNodeProvider extends BaseItemProvider<BaseNode> {
   public BaseNodeAdapter getAdapter() {
      BaseProviderMultiAdapter var1 = super.getAdapter();
      BaseNodeAdapter var2;
      if (var1 instanceof BaseNodeAdapter) {
         var2 = (BaseNodeAdapter)var1;
      } else {
         var2 = null;
      }

      return var2;
   }
}
