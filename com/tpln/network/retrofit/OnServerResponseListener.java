package com.tpln.network.retrofit;

import com.tpln.network.entity.BaseModel;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0004H&J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH&¨\u0006\u000b"},
   d2 = {"Lcom/tpln/network/retrofit/OnServerResponseListener;", "T", "", "onError", "", "throwable", "", "onStart", "onSuccess", "t", "Lcom/tpln/network/entity/BaseModel;", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface OnServerResponseListener<T> {
   void onError(Throwable var1);

   void onStart();

   void onSuccess(BaseModel<T> var1);
}
