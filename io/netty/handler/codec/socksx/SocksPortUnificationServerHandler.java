package io.netty.handler.codec.socksx;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.socksx.v4.Socks4ServerDecoder;
import io.netty.handler.codec.socksx.v4.Socks4ServerEncoder;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequestDecoder;
import io.netty.handler.codec.socksx.v5.Socks5ServerEncoder;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.List;
import java.util.Objects;

public class SocksPortUnificationServerHandler extends ByteToMessageDecoder {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(SocksPortUnificationServerHandler.class);
   private final Socks5ServerEncoder socks5encoder;

   public SocksPortUnificationServerHandler() {
      this(Socks5ServerEncoder.DEFAULT);
   }

   public SocksPortUnificationServerHandler(Socks5ServerEncoder var1) {
      Objects.requireNonNull(var1, "socks5encoder");
      this.socks5encoder = var1;
   }

   private static void logKnownVersion(ChannelHandlerContext var0, SocksVersion var1) {
      logger.debug("{} Protocol version: {}({})", var0.channel(), var1);
   }

   private static void logUnknownVersion(ChannelHandlerContext var0, byte var1) {
      InternalLogger var2 = logger;
      if (var2.isDebugEnabled()) {
         var2.debug("{} Unknown protocol version: {}", var0.channel(), var1 & 255);
      }

   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var5 = var2.readerIndex();
      if (var2.writerIndex() != var5) {
         ChannelPipeline var7 = var1.pipeline();
         byte var4 = var2.getByte(var5);
         SocksVersion var6 = SocksVersion.valueOf(var4);
         var5 = null.$SwitchMap$io$netty$handler$codec$socksx$SocksVersion[var6.ordinal()];
         if (var5 != 1) {
            if (var5 != 2) {
               logUnknownVersion(var1, var4);
               var2.skipBytes(var2.readableBytes());
               var1.close();
               return;
            }

            logKnownVersion(var1, var6);
            var7.addAfter(var1.name(), (String)null, this.socks5encoder);
            var7.addAfter(var1.name(), (String)null, new Socks5InitialRequestDecoder());
         } else {
            logKnownVersion(var1, var6);
            var7.addAfter(var1.name(), (String)null, Socks4ServerEncoder.INSTANCE);
            var7.addAfter(var1.name(), (String)null, new Socks4ServerDecoder());
         }

         var7.remove((ChannelHandler)this);
      }
   }
}
