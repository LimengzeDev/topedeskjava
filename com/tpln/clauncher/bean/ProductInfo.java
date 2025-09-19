package com.tpln.clauncher.bean;

import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"},
   d2 = {"Lcom/tpln/clauncher/bean/ProductInfo;", "", "()V", "userProductVOList", "", "Lcom/tpln/clauncher/bean/ProductVO;", "getUserProductVOList", "()Ljava/util/List;", "setUserProductVOList", "(Ljava/util/List;)V", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ProductInfo {
   private List<ProductVO> userProductVOList;

   public final List<ProductVO> getUserProductVOList() {
      return this.userProductVOList;
   }

   public final void setUserProductVOList(List<ProductVO> var1) {
      this.userProductVOList = var1;
   }
}
