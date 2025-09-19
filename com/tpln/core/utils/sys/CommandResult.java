package com.tpln.core.utils.sys;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u0005H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u000e"},
   d2 = {"Lcom/tpln/core/utils/sys/CommandResult;", "", "result", "", "successMsg", "", "errorMsg", "(ILjava/lang/String;Ljava/lang/String;)V", "getErrorMsg", "()Ljava/lang/String;", "getResult", "()I", "getSuccessMsg", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CommandResult {
   private final String errorMsg;
   private final int result;
   private final String successMsg;

   public CommandResult() {
      this(0, (String)null, (String)null, 7, (DefaultConstructorMarker)null);
   }

   public CommandResult(int var1, String var2, String var3) {
      this.result = var1;
      this.successMsg = var2;
      this.errorMsg = var3;
   }

   // $FF: synthetic method
   public CommandResult(int var1, String var2, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = 0;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   public final String getErrorMsg() {
      return this.errorMsg;
   }

   public final int getResult() {
      return this.result;
   }

   public final String getSuccessMsg() {
      return this.successMsg;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("\n                 result: ");
      var1.append(this.result);
      var1.append("\n                 successMsg: ");
      var1.append(this.successMsg);
      var1.append("\n                 errorMsg: ");
      var1.append(this.errorMsg);
      var1.append("\n                 ");
      return StringsKt.trimIndent(var1.toString());
   }
}
