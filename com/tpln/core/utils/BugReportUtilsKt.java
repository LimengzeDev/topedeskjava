package com.tpln.core.utils;

import com.tencent.bugly.crashreport.CrashReport;
import com.tpln.core.bean.CustomExceptionBean;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.gson.JsonUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"},
   d2 = {"reportException", "", "errorCode", "", "errorMessage", "additionalInfo", "customException", "Lcom/tpln/core/utils/CustomBizException;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class BugReportUtilsKt {
   public static final void reportException(String var0, String var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "errorCode");
      Intrinsics.checkNotNullParameter(var1, "errorMessage");
      CustomExceptionBean var3 = new CustomExceptionBean(var0, var1, var2);
      var3.setTimestamp(System.currentTimeMillis());
      var3.setUserId(TPSKV.INSTANCE.getStudentId());
      var3.setImei(TPSKV.INSTANCE.getImei());
      var3.setDeviceTypeName(AppManagerKt.getDeviceType().name());
      CrashReport.postCatchedException((Throwable)(new CustomBizException(JsonUtil.INSTANCE.toJson(var3))));
   }

   public static final void reportException(String var0, String var1, String var2, CustomBizException var3) {
      Intrinsics.checkNotNullParameter(var0, "errorCode");
      Intrinsics.checkNotNullParameter(var1, "errorMessage");
      Intrinsics.checkNotNullParameter(var3, "customException");
      CustomExceptionBean var4 = new CustomExceptionBean(var0, var1, var2);
      var4.setTimestamp(System.currentTimeMillis());
      var4.setUserId(TPSKV.INSTANCE.getStudentId());
      var4.setImei(TPSKV.INSTANCE.getImei());
      var4.setDeviceTypeName(AppManagerKt.getDeviceType().name());
      var3.setMessage(JsonUtil.INSTANCE.toJson(var4));
      CrashReport.postCatchedException((Throwable)var3);
   }

   // $FF: synthetic method
   public static void reportException$default(String var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = null;
      }

      reportException(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void reportException$default(String var0, String var1, String var2, CustomBizException var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var2 = null;
      }

      reportException(var0, var1, var2, var3);
   }
}
