package com.alibaba.sdk.android.oss.callback;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;

public interface OSSCompletedCallback<T1 extends OSSRequest, T2 extends OSSResult> {
   void onFailure(T1 var1, ClientException var2, ServiceException var3);

   void onSuccess(T1 var1, T2 var2);
}
