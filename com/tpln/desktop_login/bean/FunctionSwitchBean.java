package com.tpln.desktop_login.bean;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"},
   d2 = {"Lcom/tpln/desktop_login/bean/FunctionSwitchBean;", "", "()V", "functionCode", "", "getFunctionCode", "()Ljava/lang/String;", "setFunctionCode", "(Ljava/lang/String;)V", "switchStatus", "", "getSwitchStatus", "()Ljava/lang/Integer;", "setSwitchStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class FunctionSwitchBean {
   private String functionCode = "";
   private Integer switchStatus = 0;

   public final String getFunctionCode() {
      return this.functionCode;
   }

   public final Integer getSwitchStatus() {
      return this.switchStatus;
   }

   public final void setFunctionCode(String var1) {
      this.functionCode = var1;
   }

   public final void setSwitchStatus(Integer var1) {
      this.switchStatus = var1;
   }
}
