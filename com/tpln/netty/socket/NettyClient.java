package com.tpln.netty.socket;

import com.google.protobuf.ByteString;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.netty.RespErrCode;
import com.tpln.netty.TpNetty;
import com.tpln.netty.TpNettyConstants;
import com.tpln.netty.net.ApiService;
import com.tpln.netty.pd.TopeProto2RequestBody;
import com.tpln.netty.util.MsgType;
import com.tpln.netty.util.NetUti;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.HashedWheelTimer;
import io.netty.util.concurrent.GenericFutureListener;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u0000 X2\u00020\u0001:\u0002XYB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u000e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020@J\u0006\u0010D\u001a\u00020@J\u0006\u0010E\u001a\u00020@J\u0006\u0010F\u001a\u00020@J\u000e\u0010G\u001a\u00020@2\u0006\u0010H\u001a\u00020\u0005J\u0006\u0010I\u001a\u000202J\u0006\u0010J\u001a\u00020'J\u0006\u0010K\u001a\u00020'J\u0006\u0010L\u001a\u00020@J\u000e\u0010M\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010M\u001a\u00020@2\u0006\u0010A\u001a\u00020BJ\u0012\u0010N\u001a\u00020@2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007J&\u0010O\u001a\u00020@2\u0006\u0010P\u001a\u00020Q2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0005J\u0018\u0010T\u001a\u00020@2\u0006\u0010%\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0003H\u0002J\u000e\u0010U\u001a\u00020@2\u0006\u0010V\u001a\u00020'J\u0006\u0010W\u001a\u00020@R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b&\u0010(R\u001a\u0010)\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010 R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00104\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u000e\u00109\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Z"},
   d2 = {"Lcom/tpln/netty/socket/NettyClient;", "", "messageSource_", "", "cluster_", "", "callBack_", "Lcom/tpln/netty/socket/NettyConnectListener;", "messageDest_", "(ILjava/lang/String;Lcom/tpln/netty/socket/NettyConnectListener;I)V", "TAG", "getTAG", "()Ljava/lang/String;", "TAG$delegate", "Lkotlin/Lazy;", "apiService", "Lcom/tpln/netty/net/ApiService;", "getApiService", "()Lcom/tpln/netty/net/ApiService;", "apiService$delegate", "callBack", "getCallBack", "()Lcom/tpln/netty/socket/NettyConnectListener;", "channelFutureListener", "Lio/netty/channel/ChannelFutureListener;", "cluster", "getCluster", "communicationTimeDuration", "", "getCommunicationTimeDuration", "()J", "setCommunicationTimeDuration", "(J)V", "eventLoopGroup", "Lio/netty/channel/EventLoopGroup;", "future", "Lio/netty/channel/ChannelFuture;", "host", "isConnectedAndAuth", "", "()Z", "lastCommunicationTime", "getLastCommunicationTime", "setLastCommunicationTime", "mConnectedCallback", "Lcom/tpln/netty/socket/NettyClient$ConnectedCallback;", "mIsConnecting", "mManager", "Lcom/tpln/netty/socket/NettyClientHandlerManager;", "mResp", "Lcom/tpln/netty/socket/SocketResp;", "mUserIsOnline", "messageDest", "getMessageDest", "()I", "messageSource", "getMessageSource", "port", "reconnectCount", "socketChannel", "Lio/netty/channel/socket/SocketChannel;", "timer", "Lio/netty/util/HashedWheelTimer;", "addRespListener", "", "callback", "Lcom/tpln/netty/socket/SocketResListener;", "backReadAndWriteTime", "clearListener", "connect", "connected", "disconnect", "where", "getSocketResp", "getUserIsOnline", "isPingTimeOut", "ping", "removeRespListener", "requestHost", "send", "byteArray", "", "listener", "url", "setHost", "setUserIsOnline", "isOnline", "updateReadAndWriteTime", "Companion", "ConnectedCallback", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NettyClient {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Lazy TAG$delegate;
   private final Lazy apiService$delegate;
   private final NettyConnectListener callBack;
   private final ChannelFutureListener channelFutureListener;
   private final String cluster;
   private long communicationTimeDuration;
   private EventLoopGroup eventLoopGroup;
   private ChannelFuture future;
   private String host;
   private long lastCommunicationTime;
   private ConnectedCallback mConnectedCallback;
   private boolean mIsConnecting;
   private final NettyClientHandlerManager mManager;
   private final SocketResp mResp;
   private boolean mUserIsOnline;
   private final int messageDest;
   private final int messageSource;
   private int port;
   private int reconnectCount;
   private SocketChannel socketChannel;
   private HashedWheelTimer timer;

   // $FF: synthetic method
   public static void $r8$lambda$3xzSgiHkl5Zuc_Vx0eiguqiHEV0(NettyClient var0) {
      channelFutureListener$lambda-1$lambda-0(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$V9GNLOfJLDWhdcTwVL59oKFQL0Q(ChannelFuture var0) {
      connected$lambda-6$lambda-5(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$W4fgFAHZiRFy6_I5pZZ52yFQkJg/* $FF was: $r8$lambda$W4fgFAHZiRFy6-I5pZZ52yFQkJg*/(NettyClient var0, SocketResListener var1, ChannelFuture var2) {
      send$lambda-10(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$l6JI9rVrmGJUHcFjdAB_bqUmDQw(NettyClient var0, ChannelFuture var1) {
      channelFutureListener$lambda-1(var0, var1);
   }

   public NettyClient(int var1, String var2, NettyConnectListener var3, int var4) {
      Intrinsics.checkNotNullParameter(var2, "cluster_");
      super();
      this.port = 8981;
      this.host = "";
      this.mResp = new SocketResp();
      this.mManager = new NettyClientHandlerManager();
      this.apiService$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.messageSource = var1;
      this.messageDest = var4;
      this.cluster = var2;
      this.callBack = var3;
      this.TAG$delegate = LazyKt.lazy((Function0)(new Function0<String>(this) {
         final NettyClient this$0;

         {
            this.this$0 = var1;
         }

         public final String invoke() {
            StringBuilder var1 = new StringBuilder();
            var1.append("NettyClient-");
            var1.append(this.this$0.hashCode());
            return var1.toString();
         }
      }));
      this.mConnectedCallback = (ConnectedCallback)(new ConnectedCallback(this) {
         final NettyClient this$0;

         {
            this.this$0 = var1;
         }

         public void onConnected() {
            this.this$0.connected();
            NetUti.INSTANCE.nettLog("onConnected");
         }
      });
      this.channelFutureListener = new NettyClient$$ExternalSyntheticLambda0(this);
   }

   // $FF: synthetic method
   public NettyClient(int var1, String var2, NettyConnectListener var3, int var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = 1;
      }

      this(var1, var2, var3, var4);
   }

   private static final void channelFutureListener$lambda_1/* $FF was: channelFutureListener$lambda-1*/(NettyClient var0, ChannelFuture var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var1 = var0.future;
      boolean var2 = true;
      if (var1 == null || !var1.isSuccess()) {
         var2 = false;
      }

      StringBuilder var3 = null;
      Channel var5 = null;
      if (var2) {
         NetUti var4 = NetUti.INSTANCE;
         var3 = new StringBuilder();
         var3.append(var0.getTAG());
         var3.append(" 连接socket:");
         var3.append(var0.cluster);
         var3.append(" host:");
         var3.append(var0.host);
         var3.append("  port:");
         var3.append(var0.port);
         var3.append("  messageSource:");
         var3.append(var0.messageSource);
         var3.append(" connect success !");
         var4.nettLog(var3.toString());
         var0.reconnectCount = 0;
         ChannelFuture var7 = var0.future;
         if (var7 != null) {
            var5 = var7.channel();
         }

         Objects.requireNonNull(var5, "null cannot be cast to non-null type io.netty.channel.socket.SocketChannel");
         var0.socketChannel = (SocketChannel)var5;
         Thread.sleep(200L);
         var0.mConnectedCallback.onConnected();
      } else {
         var0.mIsConnecting = false;
         NetUti.INSTANCE.nettLog("连接失败 connect failed !");
         if (var0.reconnectCount > 10) {
            NetUti.INSTANCE.nettLog("connect failed with max retry times 10,do nothing and return");
            var0.reconnectCount = 0;
            return;
         }

         ChannelFuture var8 = var0.future;
         EventLoop var6 = var3;
         if (var8 != null) {
            Channel var9 = var8.channel();
            var6 = var3;
            if (var9 != null) {
               var6 = var9.eventLoop();
            }
         }

         if (var6 != null) {
            var6.schedule(new NettyClient$$ExternalSyntheticLambda3(var0), 5L, TimeUnit.SECONDS);
         }
      }

   }

   private static final void channelFutureListener$lambda_1$lambda_0/* $FF was: channelFutureListener$lambda-1$lambda-0*/(NettyClient var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      NetUti var2 = NetUti.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("netty reconnect...");
      var1.append(var0.reconnectCount);
      var2.nettLog(var1.toString());
      var0.updateReadAndWriteTime();
      var0.connect();
      ++var0.reconnectCount;
   }

   private static final void connected$lambda_6$lambda_5/* $FF was: connected$lambda-6$lambda-5*/(ChannelFuture var0) {
      if (var0.isSuccess()) {
         NetUti.INSTANCE.nettLog("send success");
      } else {
         NetUti var1 = NetUti.INSTANCE;
         StringBuilder var2 = new StringBuilder();
         var2.append("send fail,reason is {}");
         var2.append(var0.cause().getMessage());
         var1.nettLog(var2.toString());
      }

   }

   private final ApiService getApiService() {
      return (ApiService)this.apiService$delegate.getValue();
   }

   // $FF: synthetic method
   public static void requestHost$default(NettyClient var0, NettyConnectListener var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.requestHost(var1);
   }

   // $FF: synthetic method
   public static void send$default(NettyClient var0, byte[] var1, SocketResListener var2, String var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      var0.send(var1, var2, var3);
   }

   private static final void send$lambda_10/* $FF was: send$lambda-10*/(NettyClient var0, SocketResListener var1, ChannelFuture var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.updateReadAndWriteTime();
      if (var2.isSuccess()) {
         NetUti.INSTANCE.nettLog("send success");
      } else {
         if (var1 != null) {
            var1.onResponse(RespErrCode.ERR_2.getCode(), (byte[])null);
         }

         if (var1 != null) {
            var0.mResp.removeListener(var1);
         }

         NetUti var4 = NetUti.INSTANCE;
         StringBuilder var3 = new StringBuilder();
         var3.append("send fail,reason is {}");
         var3.append(var2.cause().getMessage());
         var4.nettLog(var3.toString());
      }

   }

   private final void setHost(String var1, int var2) {
      this.host = var1;
      this.port = var2;
   }

   public final void addRespListener(SocketResListener var1) {
      Intrinsics.checkNotNullParameter(var1, "callback");
      this.mResp.addListener(var1);
   }

   public final void backReadAndWriteTime() {
      NetUti var2 = NetUti.INSTANCE;
      StringBuilder var1 = new StringBuilder();
      var1.append("-----回退上次读写时间，减");
      var1.append(this.communicationTimeDuration);
      var1.append(" 毫秒-----");
      var2.nettLog(var1.toString());
      this.lastCommunicationTime -= this.communicationTimeDuration;
      this.communicationTimeDuration = 0L;
   }

   public final void clearListener() {
      this.mResp.clearListener();
      this.mManager.clearListener();
   }

   public final void connect() {
      // $FF: Couldn't be decompiled
   }

   public final void connected() {
      this.mIsConnecting = false;
      this.mManager.setMIsChannelActive(true);

      Exception var10000;
      label49: {
         String var1;
         boolean var10001;
         try {
            var1 = TpNettyConstants.INSTANCE.getRegistrationCode();
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label49;
         }

         if (var1 == null) {
            return;
         }

         byte[] var8;
         SocketChannel var12;
         try {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1);
            var2.append(',');
            var2.append(TpNettyConstants.INSTANCE.getCurrentAppId());
            var2.append(',');
            var2.append(TpNettyConstants.INSTANCE.getCurrentProductPower());
            var2.append(',');
            var2.append(TpNettyConstants.INSTANCE.getCurrentChannel());
            var2.append(',');
            var2.append(AppManagerKt.getTPVersionCode());
            var1 = var2.toString();
            NetUti var3 = NetUti.INSTANCE;
            var2 = new StringBuilder();
            var2.append(this.getTAG());
            var2.append(" 发送连接报文:");
            var2.append(this.cluster);
            var2.append(" host:");
            var2.append(this.host);
            var2.append("  port:");
            var2.append(this.port);
            var2.append("  messageSource:");
            var2.append(this.messageSource);
            var2.append(" messageDest:");
            var2.append(this.messageDest);
            var2.append(" ,msg=");
            var2.append(var1);
            var3.nettLog(var2.toString());
            NetUti var11 = NetUti.INSTANCE;
            Charset var13 = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(var13, "forName(\"UTF-8\")");
            var8 = var1.getBytes(var13);
            Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).getBytes(charset)");
            var8 = var11.packMsg(var8, MsgType.TYPE_CONNECT, this.messageSource, this.messageDest);
            var12 = this.socketChannel;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label49;
         }

         if (var12 == null || var12 == null) {
            return;
         }

         ChannelFuture var9;
         try {
            var9 = var12.writeAndFlush(var8);
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label49;
         }

         if (var9 == null) {
            return;
         }

         try {
            var9.addListener((GenericFutureListener)NettyClient$$ExternalSyntheticLambda2.INSTANCE);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      NetUti.INSTANCE.nettLog(var10.toString());
   }

   public final void disconnect(String var1) {
      Intrinsics.checkNotNullParameter(var1, "where");
      NetUti var2 = NetUti.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append("disconnect ");
      var3.append(var1);
      var2.nettLog(var3.toString());
      this.mManager.setMIsChannelActive(false);
      this.mIsConnecting = false;

      Exception var10000;
      label47: {
         SocketChannel var9;
         boolean var10001;
         try {
            var9 = this.socketChannel;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label47;
         }

         if (var9 != null) {
            try {
               var9.close();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label47;
            }
         }

         EventLoopGroup var10;
         try {
            this.socketChannel = null;
            var10 = this.eventLoopGroup;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label47;
         }

         if (var10 != null) {
            try {
               var10.shutdownGracefully();
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label47;
            }
         }

         try {
            this.eventLoopGroup = null;
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var11 = var10000;
      var11.printStackTrace();
   }

   public final NettyConnectListener getCallBack() {
      return this.callBack;
   }

   public final String getCluster() {
      return this.cluster;
   }

   public final long getCommunicationTimeDuration() {
      return this.communicationTimeDuration;
   }

   public final long getLastCommunicationTime() {
      return this.lastCommunicationTime;
   }

   public final int getMessageDest() {
      return this.messageDest;
   }

   public final int getMessageSource() {
      return this.messageSource;
   }

   public final SocketResp getSocketResp() {
      return this.mResp;
   }

   public final String getTAG() {
      return (String)this.TAG$delegate.getValue();
   }

   public final boolean getUserIsOnline() {
      return this.mUserIsOnline;
   }

   public final boolean isConnectedAndAuth() {
      return this.mManager.getMIsChannelActiveAndAuth();
   }

   public final boolean isPingTimeOut() {
      boolean var1;
      if (System.currentTimeMillis() - this.lastCommunicationTime > 20000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void ping() {
      if (this.mManager.getMIsChannelActiveAndAuth()) {
         Exception var10000;
         label37: {
            boolean var10001;
            byte[] var6;
            SocketChannel var9;
            try {
               NetUti.INSTANCE.nettLog("ping");
               NetUti var1 = NetUti.INSTANCE;
               Charset var2 = Charset.forName("UTF-8");
               Intrinsics.checkNotNullExpressionValue(var2, "forName(\"UTF-8\")");
               byte[] var8 = "".getBytes(var2);
               Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).getBytes(charset)");
               var6 = var1.packMsg(var8, MsgType.TYPE_PING, this.messageSource, this.messageDest);
               var9 = this.socketChannel;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label37;
            }

            if (var9 != null && var9 != null) {
               try {
                  var9.writeAndFlush(var6);
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label37;
               }
            }

            try {
               this.updateReadAndWriteTime();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         NetUti.INSTANCE.nettLog(var7.toString());
      }
   }

   public final void removeRespListener(NettyConnectListener var1) {
      Intrinsics.checkNotNullParameter(var1, "callBack");
      this.mManager.removeConnectListener(var1);
   }

   public final void removeRespListener(SocketResListener var1) {
      Intrinsics.checkNotNullParameter(var1, "callback");
      this.mResp.removeListener(var1);
   }

   public final void requestHost(NettyConnectListener var1) {
      if (var1 != null) {
         this.mManager.addConnectListener(var1);
      }

      this.getApiService().setNetType();
      NetUti var2 = NetUti.INSTANCE;
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getTAG());
      var3.append(" 请求主机地址:");
      var3.append(this.cluster);
      var3.append(" messageSource:");
      var3.append(this.messageSource);
      var2.nettLog(var3.toString());
      this.getApiService().requireHost(this.cluster, (Function1)(new Function1<Pair<? extends String, ? extends String>, Unit>(this, var1) {
         final NettyConnectListener $callBack;
         final NettyClient this$0;

         {
            this.this$0 = var1;
            this.$callBack = var2;
         }

         public final void invoke(Pair<String, String> var1) {
            if (var1 != null) {
               NettyClient var3 = this.this$0;
               String var4 = (String)var1.getFirst();
               Integer var5 = StringsKt.toIntOrNull((String)var1.getSecond());
               int var2;
               if (var5 != null) {
                  var2 = var5;
               } else {
                  var2 = 8981;
               }

               var3.setHost(var4, var2);
               var3.updateReadAndWriteTime();
               var3.connect();
            } else {
               NettyConnectListener var6 = this.$callBack;
               if (var6 != null) {
                  var6.onConnect(false, -1, "获取主机地址失败");
               }
            }

         }
      }));
   }

   public final void send(byte[] var1, SocketResListener var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "byteArray");
      if (this.socketChannel != null) {
         if (!this.mManager.getMIsChannelActiveAndAuth()) {
            if (var2 != null) {
               int var4 = RespErrCode.ERR_3.getCode();
               String var10 = RespErrCode.ERR_3.getMsg();
               Charset var12 = Charset.forName("UTF-8");
               Intrinsics.checkNotNullExpressionValue(var12, "forName(\"UTF-8\")");
               var1 = var10.getBytes(var12);
               Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).getBytes(charset)");
               var2.onResponse(var4, var1);
            }

            return;
         }

         NetUti var6 = NetUti.INSTANCE;
         StringBuilder var5 = new StringBuilder();
         var5.append("发送数据长度 = ");
         var5.append(var1.length);
         var6.nettLog(var5.toString());
         TopeProto2RequestBody.RequestBody.Builder var13 = TopeProto2RequestBody.RequestBody.newBuilder();
         var13.setToken(TPSKV.INSTANCE.getStudentId());
         var13.setUrl(var3);
         var13.setData(ByteString.copyFrom(var1));
         NetUti var7 = NetUti.INSTANCE;
         byte[] var11 = var13.build().toByteArray();
         Intrinsics.checkNotNullExpressionValue(var11, "requestBody.build().toByteArray()");
         var11 = var7.packMsg(var11, MsgType.TYPE_MSG, this.messageSource, this.messageDest);
         if (var2 != null) {
            this.mResp.addListener(var2);
         }

         SocketChannel var8 = this.socketChannel;
         if (var8 != null) {
            ChannelFuture var9 = var8.writeAndFlush(var11);
            if (var9 != null) {
               var9.addListener((GenericFutureListener)(new NettyClient$$ExternalSyntheticLambda1(this, var2)));
            }
         }
      } else {
         if (var2 != null) {
            var2.onResponse(RespErrCode.ERR_1.getCode(), (byte[])null);
         }

         this.mIsConnecting = false;
      }

   }

   public final void setCommunicationTimeDuration(long var1) {
      this.communicationTimeDuration = var1;
   }

   public final void setLastCommunicationTime(long var1) {
      this.lastCommunicationTime = var1;
   }

   public final void setUserIsOnline(boolean var1) {
      this.mUserIsOnline = var1;
      if (!var1) {
         this.disconnect("用户已退出登陆");
      }

   }

   public final void updateReadAndWriteTime() {
      NetUti.INSTANCE.nettLog("-----更新socket上次读写时间-----");
      long var1 = System.currentTimeMillis();
      this.communicationTimeDuration = var1 - this.lastCommunicationTime;
      this.lastCommunicationTime = var1;
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b¨\u0006\f"},
      d2 = {"Lcom/tpln/netty/socket/NettyClient$Companion;", "", "()V", "getInstance", "Lcom/tpln/netty/socket/NettyClient;", "cluster", "", "messageSource", "", "callBack", "Lcom/tpln/netty/socket/NettyConnectListener;", "messageDest_", "netty_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      // $FF: synthetic method
      public static NettyClient getInstance$default(Companion var0, String var1, int var2, NettyConnectListener var3, int var4, int var5, Object var6) {
         if ((var5 & 4) != 0) {
            var3 = null;
         }

         if ((var5 & 8) != 0) {
            var4 = 1;
         }

         return var0.getInstance(var1, var2, var3, var4);
      }

      public final NettyClient getInstance(String var1, int var2, NettyConnectListener var3, int var4) {
         Intrinsics.checkNotNullParameter(var1, "cluster");
         if (TpNetty.INSTANCE.getTpNettyClientList().containsKey(var2) && TpNetty.INSTANCE.getTpNettyClientList().get(var2) != null) {
            Object var5 = TpNetty.INSTANCE.getTpNettyClientList().get(var2);
            Intrinsics.checkNotNull(var5);
            return (NettyClient)var5;
         } else {
            return new NettyClient(var2, var1, var3, var4);
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"},
      d2 = {"Lcom/tpln/netty/socket/NettyClient$ConnectedCallback;", "", "onConnected", "", "netty_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface ConnectedCallback {
      void onConnected();
   }
}
