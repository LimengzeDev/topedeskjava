package io.netty.handler.codec.http;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.AsciiString;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class HttpServerUpgradeHandler extends HttpObjectAggregator {
   static final boolean $assertionsDisabled = false;
   private boolean handlingUpgrade;
   private final SourceCodec sourceCodec;
   private final UpgradeCodecFactory upgradeCodecFactory;

   public HttpServerUpgradeHandler(SourceCodec var1, UpgradeCodecFactory var2) {
      this(var1, var2, 0);
   }

   public HttpServerUpgradeHandler(SourceCodec var1, UpgradeCodecFactory var2, int var3) {
      super(var3);
      this.sourceCodec = (SourceCodec)ObjectUtil.checkNotNull(var1, "sourceCodec");
      this.upgradeCodecFactory = (UpgradeCodecFactory)ObjectUtil.checkNotNull(var2, "upgradeCodecFactory");
   }

   private static FullHttpResponse createUpgradeResponse(CharSequence var0) {
      DefaultFullHttpResponse var1 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.SWITCHING_PROTOCOLS, Unpooled.EMPTY_BUFFER, false);
      var1.headers().add((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.UPGRADE);
      var1.headers().add((CharSequence)HttpHeaderNames.UPGRADE, (Object)var0);
      return var1;
   }

   private static boolean isUpgradeRequest(HttpObject var0) {
      boolean var1;
      if (var0 instanceof HttpRequest && ((HttpRequest)var0).headers().get((CharSequence)HttpHeaderNames.UPGRADE) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static List<CharSequence> splitHeader(CharSequence var0) {
      StringBuilder var3 = new StringBuilder(var0.length());
      ArrayList var4 = new ArrayList(4);

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         char var1 = var0.charAt(var2);
         if (!Character.isWhitespace(var1)) {
            if (var1 == ',') {
               var4.add(var3.toString());
               var3.setLength(0);
            } else {
               var3.append(var1);
            }
         }
      }

      if (var3.length() > 0) {
         var4.add(var3.toString());
      }

      return var4;
   }

   private boolean upgrade(ChannelHandlerContext var1, FullHttpRequest var2) {
      List var7 = splitHeader(var2.headers().get((CharSequence)HttpHeaderNames.UPGRADE));
      int var4 = var7.size();
      int var3 = 0;

      UpgradeCodec var5;
      CharSequence var6;
      while(true) {
         var5 = null;
         if (var3 >= var4) {
            var6 = null;
            break;
         }

         var6 = (CharSequence)var7.get(var3);
         var5 = this.upgradeCodecFactory.newUpgradeCodec(var6);
         if (var5 != null) {
            break;
         }

         ++var3;
      }

      if (var5 == null) {
         return false;
      } else {
         String var8 = var2.headers().get((CharSequence)HttpHeaderNames.CONNECTION);
         if (var8 == null) {
            return false;
         } else {
            Collection var12 = var5.requiredUpgradeHeaders();
            List var15 = splitHeader(var8);
            if (AsciiString.containsContentEqualsIgnoreCase(var15, HttpHeaderNames.UPGRADE) && AsciiString.containsAllContentEqualsIgnoreCase(var15, var12)) {
               Iterator var13 = var12.iterator();

               CharSequence var17;
               do {
                  if (!var13.hasNext()) {
                     FullHttpResponse var14 = createUpgradeResponse(var6);
                     if (!var5.prepareUpgradeResponse(var1, var2, var14.headers())) {
                        return false;
                     }

                     UpgradeEvent var11 = new UpgradeEvent(var6, var2);

                     try {
                        ChannelFuture var16 = var1.writeAndFlush(var14);
                        this.sourceCodec.upgradeFrom(var1);
                        var5.upgradeTo(var1, var2);
                        var1.pipeline().remove((ChannelHandler)this);
                        var1.fireUserEventTriggered(var11.retain());
                        var16.addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
                     } finally {
                        var11.release();
                     }

                     return true;
                  }

                  var17 = (CharSequence)var13.next();
               } while(var2.headers().contains(var17));

               return false;
            } else {
               return false;
            }
         }
      }
   }

   protected void decode(ChannelHandlerContext var1, HttpObject var2, List<Object> var3) throws Exception {
      boolean var4 = this.handlingUpgrade | isUpgradeRequest(var2);
      this.handlingUpgrade = var4;
      if (!var4) {
         ReferenceCountUtil.retain(var2);
         var3.add(var2);
      } else {
         FullHttpRequest var6;
         if (var2 instanceof FullHttpRequest) {
            FullHttpRequest var5 = (FullHttpRequest)var2;
            ReferenceCountUtil.retain(var2);
            var3.add(var2);
            var6 = var5;
         } else {
            super.decode(var1, var2, var3);
            if (var3.isEmpty()) {
               return;
            }

            this.handlingUpgrade = false;
            var6 = (FullHttpRequest)var3.get(0);
         }

         if (this.upgrade(var1, var6)) {
            var3.clear();
         }

      }
   }

   public interface SourceCodec {
      void upgradeFrom(ChannelHandlerContext var1);
   }

   public interface UpgradeCodec {
      boolean prepareUpgradeResponse(ChannelHandlerContext var1, FullHttpRequest var2, HttpHeaders var3);

      Collection<CharSequence> requiredUpgradeHeaders();

      void upgradeTo(ChannelHandlerContext var1, FullHttpRequest var2);
   }

   public interface UpgradeCodecFactory {
      UpgradeCodec newUpgradeCodec(CharSequence var1);
   }

   public static final class UpgradeEvent implements ReferenceCounted {
      private final CharSequence protocol;
      private final FullHttpRequest upgradeRequest;

      UpgradeEvent(CharSequence var1, FullHttpRequest var2) {
         this.protocol = var1;
         this.upgradeRequest = var2;
      }

      public CharSequence protocol() {
         return this.protocol;
      }

      public int refCnt() {
         return this.upgradeRequest.refCnt();
      }

      public boolean release() {
         return this.upgradeRequest.release();
      }

      public boolean release(int var1) {
         return this.upgradeRequest.release(var1);
      }

      public UpgradeEvent retain() {
         this.upgradeRequest.retain();
         return this;
      }

      public UpgradeEvent retain(int var1) {
         this.upgradeRequest.retain(var1);
         return this;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("UpgradeEvent [protocol=");
         var1.append(this.protocol);
         var1.append(", upgradeRequest=");
         var1.append(this.upgradeRequest);
         var1.append(']');
         return var1.toString();
      }

      public UpgradeEvent touch() {
         this.upgradeRequest.touch();
         return this;
      }

      public UpgradeEvent touch(Object var1) {
         this.upgradeRequest.touch(var1);
         return this;
      }

      public FullHttpRequest upgradeRequest() {
         return this.upgradeRequest;
      }
   }
}
