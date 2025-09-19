package com.tpln.core.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"},
   d2 = {"Lcom/tpln/core/utils/ETPCustomException;", "Lcom/tpln/core/utils/CustomBizException;", "message", "", "(Ljava/lang/String;)V", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ETPCustomException extends CustomBizException {
   public ETPCustomException() {
      this((String)null, 1, (DefaultConstructorMarker)null);
   }

   public ETPCustomException(String var1) {
      super(var1);
   }

   // $FF: synthetic method
   public ETPCustomException(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }
}
