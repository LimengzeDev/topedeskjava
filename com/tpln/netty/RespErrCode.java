package com.tpln.netty;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"},
   d2 = {"Lcom/tpln/netty/RespErrCode;", "", "code", "", "msg", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "ERR_1", "ERR_2", "ERR_3", "ERR_4", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum RespErrCode {
   private static final RespErrCode[] $VALUES = $values();
   ERR_1(-1, "socket通道不通"),
   ERR_2(-2, "发送失败"),
   ERR_3(-3, "socket已连接，但没有验证成功, 可以尝试重新初始化"),
   ERR_4(-4, "没有获取到设备注册码");

   private final int code;
   private final String msg;

   // $FF: synthetic method
   private static final RespErrCode[] $values() {
      return new RespErrCode[]{ERR_1, ERR_2, ERR_3, ERR_4};
   }

   private RespErrCode(int var3, String var4) {
      this.code = var3;
      this.msg = var4;
   }

   public final int getCode() {
      return this.code;
   }

   public final String getMsg() {
      return this.msg;
   }
}
