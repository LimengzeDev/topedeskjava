package com.tpln.netty;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"},
   d2 = {"Lcom/tpln/netty/RepCode;", "", "code", "", "msg", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMsg", "C101", "C102", "C103", "C104", "C105", "C106", "C107", "C108", "C109", "C110", "C111", "C112", "C113", "C114", "C115", "C116", "C117", "C118", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public enum RepCode {
   private static final RepCode[] $VALUES = $values();
   C101("101", "客户端连接成功"),
   C102("102", "客户端心跳确认"),
   C103("103", "客户端消息处理失败"),
   C104("104", "客户端连接正常断开"),
   C105("105", "客户端连接异常断开"),
   C106("106", "客户端连接心跳断开"),
   C107("107", "客户端连接未认证"),
   C108("108", "客户端认证失败，设备密码不能为空"),
   C109("109", "客户端认证失败，设备未注册"),
   C110("110", "客户端认证失败，设备密码错误"),
   C111("111", "客户端认证失败，静态服务器访问失败"),
   C112("112", "客户端配置失败，消息协议客户端来源不能小于0"),
   C113("113", "客户端配置失败，消息协议服务器来源不能小于0"),
   C114("114", "客户端配置失败，消息协议未配置"),
   C115("115", "服务器不在线"),
   C116("116", "用户强制退出，用户已在其他pad登录"),
   C117("117", "客户端配置不正确，消息与配置不一致"),
   C118("118", "用户强制退出，用户重复登录");

   private final String code;
   private final String msg;

   // $FF: synthetic method
   private static final RepCode[] $values() {
      return new RepCode[]{C101, C102, C103, C104, C105, C106, C107, C108, C109, C110, C111, C112, C113, C114, C115, C116, C117, C118};
   }

   private RepCode(String var3, String var4) {
      this.code = var3;
      this.msg = var4;
   }

   public final String getCode() {
      return this.code;
   }

   public final String getMsg() {
      return this.msg;
   }
}
