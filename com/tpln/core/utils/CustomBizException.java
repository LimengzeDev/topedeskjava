package com.tpln.core.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"},
   d2 = {"Lcom/tpln/core/utils/CustomBizException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "customMessage", "getMessage", "()Ljava/lang/String;", "setMessage", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class CustomBizException extends Exception {
   private String customMessage;

   public CustomBizException() {
      this((String)null, 1, (DefaultConstructorMarker)null);
   }

   public CustomBizException(String var1) {
      this.customMessage = var1;
   }

   // $FF: synthetic method
   public CustomBizException(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   public String getMessage() {
      return this.customMessage;
   }

   public final void setMessage(String var1) {
      this.customMessage = var1;
   }
}
