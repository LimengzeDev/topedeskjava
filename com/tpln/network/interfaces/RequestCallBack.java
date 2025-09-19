package com.tpln.network.interfaces;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u000b¨\u0006\f"},
   d2 = {"Lcom/tpln/network/interfaces/RequestCallBack;", "T", "", "onFail", "", "errorCode", "", "errorMessage", "", "onSuccess", "data", "(Ljava/lang/Object;)V", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface RequestCallBack<T> {
   void onFail(int var1, String var2);

   void onSuccess(T var1);
}
