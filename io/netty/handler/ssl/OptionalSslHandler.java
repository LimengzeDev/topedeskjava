package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

public class OptionalSslHandler extends ByteToMessageDecoder {
   private final SslContext sslContext;

   public OptionalSslHandler(SslContext var1) {
      this.sslContext = (SslContext)ObjectUtil.checkNotNull(var1, "sslContext");
   }

   private void handleNonSsl(ChannelHandlerContext var1) {
      ChannelHandler var2 = this.newNonSslHandler(var1);
      if (var2 != null) {
         var1.pipeline().replace((ChannelHandler)this, this.newNonSslHandlerName(), var2);
      } else {
         var1.pipeline().remove((ChannelHandler)this);
      }

   }

   private void handleSsl(ChannelHandlerContext var1) {
      SslHandler var2 = null;

      Throwable var10000;
      label79: {
         boolean var10001;
         SslHandler var3;
         try {
            var3 = this.newSslHandler(var1, this.sslContext);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label79;
         }

         var2 = var3;

         label71:
         try {
            var1.pipeline().replace((ChannelHandler)this, this.newSslHandlerName(), var3);
            return;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label71;
         }
      }

      Throwable var10 = var10000;
      if (var2 != null) {
         ReferenceCountUtil.safeRelease(var2.engine());
      }

      throw var10;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (var2.readableBytes() >= 5) {
         if (SslHandler.isEncrypted(var2)) {
            this.handleSsl(var1);
         } else {
            this.handleNonSsl(var1);
         }

      }
   }

   protected ChannelHandler newNonSslHandler(ChannelHandlerContext var1) {
      return null;
   }

   protected String newNonSslHandlerName() {
      return null;
   }

   protected SslHandler newSslHandler(ChannelHandlerContext var1, SslContext var2) {
      return var2.newHandler(var1.alloc());
   }

   protected String newSslHandlerName() {
      return null;
   }
}
