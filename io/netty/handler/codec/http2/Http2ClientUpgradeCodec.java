package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpClientUpgradeHandler;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.util.internal.ObjectUtil;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Http2ClientUpgradeCodec implements HttpClientUpgradeHandler.UpgradeCodec {
   private static final List<CharSequence> UPGRADE_HEADERS;
   private final Http2ConnectionHandler connectionHandler;
   private final String handlerName;
   private final ChannelHandler upgradeToHandler;

   static {
      UPGRADE_HEADERS = Collections.singletonList(Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER);
   }

   public Http2ClientUpgradeCodec(Http2ConnectionHandler var1) {
      String var2 = (String)null;
      this((String)null, (Http2ConnectionHandler)var1);
   }

   public Http2ClientUpgradeCodec(Http2FrameCodec var1, ChannelHandler var2) {
      this((String)null, (Http2FrameCodec)var1, var2);
   }

   public Http2ClientUpgradeCodec(String var1, Http2ConnectionHandler var2) {
      this(var1, (Http2ConnectionHandler)var2, var2);
   }

   private Http2ClientUpgradeCodec(String var1, Http2ConnectionHandler var2, ChannelHandler var3) {
      this.handlerName = var1;
      this.connectionHandler = (Http2ConnectionHandler)ObjectUtil.checkNotNull(var2, "connectionHandler");
      this.upgradeToHandler = (ChannelHandler)ObjectUtil.checkNotNull(var3, "upgradeToHandler");
   }

   public Http2ClientUpgradeCodec(String var1, Http2FrameCodec var2, ChannelHandler var3) {
      this(var1, (Http2ConnectionHandler)var2, var3);
   }

   private CharSequence getSettingsHeaderValue(ChannelHandlerContext param1) {
      // $FF: Couldn't be decompiled
   }

   public CharSequence protocol() {
      return Http2CodecUtil.HTTP_UPGRADE_PROTOCOL_NAME;
   }

   public Collection<CharSequence> setUpgradeHeaders(ChannelHandlerContext var1, HttpRequest var2) {
      CharSequence var3 = this.getSettingsHeaderValue(var1);
      var2.headers().set((CharSequence)Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER, (Object)var3);
      return UPGRADE_HEADERS;
   }

   public void upgradeTo(ChannelHandlerContext var1, FullHttpResponse var2) throws Exception {
      var1.pipeline().addAfter(var1.name(), this.handlerName, this.upgradeToHandler);
      this.connectionHandler.onHttpClientUpgrade();
   }
}
