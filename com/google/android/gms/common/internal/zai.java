package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

final class zai implements PendingResultUtil.zaa {
   public final ApiException zaf(Status var1) {
      return ApiExceptionUtil.fromStatus(var1);
   }
}
