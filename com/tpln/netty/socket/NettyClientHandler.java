package com.tpln.netty.socket;

import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.netty.RepCode;
import com.tpln.netty.TpNetty;
import com.tpln.netty.pd.TopeProto2ResponseBody;
import com.tpln.netty.util.NetUti;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0014J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0007R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lcom/tpln/netty/socket/NettyClientHandler;", "Lio/netty/channel/SimpleChannelInboundHandler;", "", "messageSource", "", "(I)V", "mManager", "Lcom/tpln/netty/socket/NettyClientHandlerManager;", "getMManager", "()Lcom/tpln/netty/socket/NettyClientHandlerManager;", "setMManager", "(Lcom/tpln/netty/socket/NettyClientHandlerManager;)V", "channelActive", "", "ctx", "Lio/netty/channel/ChannelHandlerContext;", "channelInactive", "channelRead0", "channelHandlerContext", "baseMsg", "decode", "da", "exceptionCaught", "cause", "", "setManager", "manager", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NettyClientHandler extends SimpleChannelInboundHandler<byte[]> {
   private NettyClientHandlerManager mManager;
   private final int messageSource;

   public NettyClientHandler(int var1) {
      this.messageSource = var1;
   }

   private final void decode(byte[] var1) {
      NetUti var4 = NetUti.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("receive ser Msg,msg:");
      var3.append(JsonUtil.INSTANCE.toJson(var1));
      var4.nettLog(var3.toString());

      Exception var10000;
      label365: {
         boolean var10001;
         String var45;
         NettyClient var50;
         label345: {
            byte[] var49;
            try {
               if (var1.length == 36) {
                  var49 = ArraysKt.copyOfRange(var1, 33, var1.length);
                  var45 = new String(var49, Charsets.UTF_8);
                  var4 = NetUti.INSTANCE;
                  var3 = new StringBuilder();
                  var3.append("receive ser Msg code== ");
                  var3.append(var45);
                  var4.nettLog(var3.toString());
                  if (Intrinsics.areEqual(var45, RepCode.C102.getCode())) {
                     return;
                  }
                  break label345;
               }
            } catch (Exception var43) {
               var10000 = var43;
               var10001 = false;
               break label365;
            }

            try {
               if (var1.length < 33) {
                  NetUti.INSTANCE.nettLog("receive ser Msg but size < 33");
                  return;
               }
            } catch (Exception var42) {
               var10000 = var42;
               var10001 = false;
               break label365;
            }

            TopeProto2ResponseBody.ResponseBody var44;
            try {
               NetUti var5 = NetUti.INSTANCE;
               var3 = new StringBuilder();
               var3.append("receive ser Msg size == ");
               var3.append(var1.length);
               var3.append(",content=");
               String var51 = new String(var1, Charsets.UTF_8);
               var3.append(var51);
               var5.nettLog(var3.toString());
               var44 = TopeProto2ResponseBody.ResponseBody.parseFrom(ArraysKt.copyOfRange(var1, 33, var1.length));
               var4 = NetUti.INSTANCE;
               StringBuilder var54 = new StringBuilder();
               var54.append("receive ser Msg - url == ");
               var54.append(var44.getUrl());
               var54.append(" , code == ");
               var54.append(var44.getCode());
               var54.append(" , message == ");
               var54.append(var44.getMessage());
               var54.append(" , dataSize == ");
               var54.append(var44.getData().size());
               var54.append(", data == ");
               var49 = var44.getData().toByteArray();
               Intrinsics.checkNotNullExpressionValue(var49, "resp.data.toByteArray()");
               String var6 = new String(var49, Charsets.UTF_8);
               var54.append(var6);
               var4.nettLog(var54.toString());
               var50 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
            } catch (Exception var41) {
               var10000 = var41;
               var10001 = false;
               break label365;
            }

            if (var50 == null) {
               return;
            }

            SocketResp var53;
            try {
               var53 = var50.getSocketResp();
            } catch (Exception var40) {
               var10000 = var40;
               var10001 = false;
               break label365;
            }

            if (var53 == null) {
               return;
            }

            try {
               String var52 = var44.getUrl();
               Intrinsics.checkNotNullExpressionValue(var52, "resp.url");
               var1 = var44.getData().toByteArray();
               Intrinsics.checkNotNullExpressionValue(var1, "resp.data.toByteArray()");
               var53.dispatchResp(var52, var1);
               return;
            } catch (Exception var39) {
               var10000 = var39;
               var10001 = false;
               break label365;
            }
         }

         int var2;
         NettyClientHandlerManager var55;
         label366: {
            NettyClientHandlerManager var46;
            try {
               if (!Intrinsics.areEqual(var45, RepCode.C101.getCode())) {
                  break label366;
               }

               var46 = this.mManager;
            } catch (Exception var38) {
               var10000 = var38;
               var10001 = false;
               break label365;
            }

            if (var46 != null) {
               try {
                  var46.setMIsChannelActiveAndAuth(true);
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label365;
               }
            }

            try {
               var55 = this.mManager;
            } catch (Exception var17) {
               var10000 = var17;
               var10001 = false;
               break label365;
            }

            if (var55 != null) {
               Integer var47;
               try {
                  var47 = StringsKt.toIntOrNull(RepCode.C101.getCode());
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label365;
               }

               if (var47 != null) {
                  try {
                     var2 = var47;
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label365;
                  }
               } else {
                  var2 = 101;
               }

               try {
                  var55.callBackResult(true, var2, RepCode.C101.getMsg());
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label365;
               }
            }

            return;
         }

         RepCode var48;
         label349: {
            try {
               if (Intrinsics.areEqual(var45, RepCode.C103.getCode())) {
                  var48 = RepCode.C103;
                  break label349;
               }
            } catch (Exception var29) {
               var10000 = var29;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C104.getCode())) {
                  var48 = RepCode.C104;
                  break label349;
               }
            } catch (Exception var37) {
               var10000 = var37;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C105.getCode())) {
                  var48 = RepCode.C105;
                  break label349;
               }
            } catch (Exception var28) {
               var10000 = var28;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C106.getCode())) {
                  var48 = RepCode.C106;
                  break label349;
               }
            } catch (Exception var36) {
               var10000 = var36;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C107.getCode())) {
                  var48 = RepCode.C107;
                  break label349;
               }
            } catch (Exception var27) {
               var10000 = var27;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C108.getCode())) {
                  var48 = RepCode.C108;
                  break label349;
               }
            } catch (Exception var35) {
               var10000 = var35;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C109.getCode())) {
                  var48 = RepCode.C109;
                  break label349;
               }
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C110.getCode())) {
                  var48 = RepCode.C110;
                  break label349;
               }
            } catch (Exception var34) {
               var10000 = var34;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C111.getCode())) {
                  var48 = RepCode.C111;
                  break label349;
               }
            } catch (Exception var25) {
               var10000 = var25;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C112.getCode())) {
                  var48 = RepCode.C112;
                  break label349;
               }
            } catch (Exception var33) {
               var10000 = var33;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C113.getCode())) {
                  var48 = RepCode.C113;
                  break label349;
               }
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C114.getCode())) {
                  var48 = RepCode.C114;
                  break label349;
               }
            } catch (Exception var32) {
               var10000 = var32;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C115.getCode())) {
                  var48 = RepCode.C115;
                  break label349;
               }
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C116.getCode())) {
                  var48 = RepCode.C116;
                  break label349;
               }
            } catch (Exception var31) {
               var10000 = var31;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C117.getCode())) {
                  var48 = RepCode.C117;
                  break label349;
               }
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label365;
            }

            try {
               if (Intrinsics.areEqual(var45, RepCode.C118.getCode())) {
                  var48 = RepCode.C118;
                  break label349;
               }
            } catch (Exception var30) {
               var10000 = var30;
               var10001 = false;
               break label365;
            }

            var48 = null;
         }

         if (var48 != null) {
            label228: {
               try {
                  if (var48 == RepCode.C115) {
                     break label228;
                  }

                  var55 = this.mManager;
               } catch (Exception var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label365;
               }

               if (var55 != null) {
                  try {
                     var55.setMIsChannelActiveAndAuth(false);
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label365;
                  }
               }
            }

            label222: {
               try {
                  if (var48 != RepCode.C106) {
                     break label222;
                  }

                  var50 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
               } catch (Exception var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label365;
               }

               if (var50 != null) {
                  try {
                     var50.backReadAndWriteTime();
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label365;
                  }
               }
            }

            NettyClientHandlerManager var56;
            try {
               var56 = this.mManager;
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label365;
            }

            if (var56 != null) {
               Integer var58;
               try {
                  var58 = StringsKt.toIntOrNull(var48.getCode());
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label365;
               }

               if (var58 != null) {
                  try {
                     var2 = var58;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label365;
                  }
               } else {
                  var2 = 0;
               }

               try {
                  var56.callBackResult(false, var2, var48.getMsg());
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label365;
               }
            }

            try {
               if (var48 != RepCode.C118 && var48 != RepCode.C116) {
                  return;
               }
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label365;
            }

            try {
               TpNetty.INSTANCE.logOut();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label365;
            }
         }

         return;
      }

      Exception var59 = var10000;
      var59.printStackTrace();
      NetUti var60 = NetUti.INSTANCE;
      StringBuilder var57 = new StringBuilder();
      var57.append("netty exception ");
      var57.append(var59.getMessage());
      var60.nettLog(var57.toString());
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      Intrinsics.checkNotNullParameter(var1, "ctx");
      super.channelActive(var1);
      NettyClientHandlerManager var2 = this.mManager;
      if (var2 != null) {
         var2.setMIsChannelActive(true);
      }

      NetUti.INSTANCE.nettLog("服务端回调连接成功channelActive");
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      Intrinsics.checkNotNullParameter(var1, "ctx");
      super.channelInactive(var1);
      NettyClientHandlerManager var2 = this.mManager;
      if (var2 != null) {
         var2.setMIsChannelActive(false);
      }

      NetUti.INSTANCE.nettLog("channelInactive");
      NettyClient var3 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var3 != null) {
         var3.disconnect("channelInactive");
      }

      Thread.sleep(3000L);
      NetUti.INSTANCE.nettLog("重连");
      var2 = this.mManager;
      if (var2 != null) {
         var2.callBackResult(false, -1, "与服务端断开 channelInactive");
      }

      var3 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var3 != null) {
         var3.connect();
      }

   }

   protected void channelRead0(ChannelHandlerContext var1, byte[] var2) {
      Intrinsics.checkNotNullParameter(var1, "channelHandlerContext");
      Intrinsics.checkNotNullParameter(var2, "baseMsg");
      NettyClient var3 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var3 != null) {
         var3.updateReadAndWriteTime();
      }

      this.decode(var2);
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      Intrinsics.checkNotNullParameter(var1, "ctx");
      Intrinsics.checkNotNullParameter(var2, "cause");
      NetUti.INSTANCE.nettLog("出现异常了。。。。。。。。。。。。。");
      var2.printStackTrace();
      NetUti var3 = NetUti.INSTANCE;
      String var6 = var2.getMessage();
      Intrinsics.checkNotNull(var6);
      var3.nettLog(var6);
      Channel var7 = var1.channel();
      if (var7 != null && var7.isActive()) {
         var1.close();
      }

      NettyClientHandlerManager var4 = this.mManager;
      if (var4 != null) {
         var4.callBackResult(false, -1, "出现异常了 exceptionCaught");
      }

      var4 = this.mManager;
      if (var4 != null) {
         var4.setMIsChannelActive(false);
      }

      NettyClient var5 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var5 != null) {
         var5.disconnect("异常重连");
      }

      var5 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var5 != null) {
         var5.connect();
      }

   }

   public final NettyClientHandlerManager getMManager() {
      return this.mManager;
   }

   public final void setMManager(NettyClientHandlerManager var1) {
      this.mManager = var1;
   }

   public final void setManager(NettyClientHandlerManager var1) {
      Intrinsics.checkNotNullParameter(var1, "manager");
      this.mManager = var1;
   }
}
