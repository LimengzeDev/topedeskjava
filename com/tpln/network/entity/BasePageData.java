package com.tpln.network.entity;

import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"},
   d2 = {"Lcom/tpln/network/entity/BasePageData;", "T", "", "()V", "records", "", "getRecords", "()Ljava/util/List;", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class BasePageData<T> {
   private final List<T> records;

   public final List<T> getRecords() {
      return this.records;
   }
}
