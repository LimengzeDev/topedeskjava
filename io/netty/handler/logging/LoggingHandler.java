package io.netty.handler.logging;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogLevel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.Objects;

@ChannelHandler.Sharable
public class LoggingHandler extends ChannelDuplexHandler {
   private static final LogLevel DEFAULT_LEVEL;
   protected final InternalLogLevel internalLevel;
   private final LogLevel level;
   protected final InternalLogger logger;

   static {
      DEFAULT_LEVEL = LogLevel.DEBUG;
   }

   public LoggingHandler() {
      this(DEFAULT_LEVEL);
   }

   public LoggingHandler(LogLevel var1) {
      Objects.requireNonNull(var1, "level");
      this.logger = InternalLoggerFactory.getInstance(this.getClass());
      this.level = var1;
      this.internalLevel = var1.toInternalLevel();
   }

   public LoggingHandler(Class<?> var1) {
      this(var1, DEFAULT_LEVEL);
   }

   public LoggingHandler(Class<?> var1, LogLevel var2) {
      Objects.requireNonNull(var1, "clazz");
      Objects.requireNonNull(var2, "level");
      this.logger = InternalLoggerFactory.getInstance(var1);
      this.level = var2;
      this.internalLevel = var2.toInternalLevel();
   }

   public LoggingHandler(String var1) {
      this(var1, DEFAULT_LEVEL);
   }

   public LoggingHandler(String var1, LogLevel var2) {
      Objects.requireNonNull(var1, "name");
      Objects.requireNonNull(var2, "level");
      this.logger = InternalLoggerFactory.getInstance(var1);
      this.level = var2;
      this.internalLevel = var2.toInternalLevel();
   }

   private static String formatByteBuf(ChannelHandlerContext var0, String var1, ByteBuf var2) {
      String var7 = var0.channel().toString();
      int var4 = var2.readableBytes();
      if (var4 == 0) {
         StringBuilder var8 = new StringBuilder(var7.length() + 1 + var1.length() + 4);
         var8.append(var7);
         var8.append(' ');
         var8.append(var1);
         var8.append(": 0B");
         return var8.toString();
      } else {
         int var5 = var4 / 16;
         byte var3;
         if (var4 % 15 == 0) {
            var3 = 0;
         } else {
            var3 = 1;
         }

         StringBuilder var6 = new StringBuilder(var7.length() + 1 + var1.length() + 2 + 10 + 1 + 2 + (var5 + var3 + 4) * 80);
         var6.append(var7);
         var6.append(' ');
         var6.append(var1);
         var6.append(": ");
         var6.append(var4);
         var6.append('B');
         var6.append(StringUtil.NEWLINE);
         ByteBufUtil.appendPrettyHexDump(var6, var2);
         return var6.toString();
      }
   }

   private static String formatByteBufHolder(ChannelHandlerContext var0, String var1, ByteBufHolder var2) {
      String var6 = var0.channel().toString();
      String var8 = var2.toString();
      ByteBuf var7 = var2.content();
      int var5 = var7.readableBytes();
      StringBuilder var9;
      if (var5 == 0) {
         var9 = new StringBuilder(var6.length() + 1 + var1.length() + 2 + var8.length() + 4);
         var9.append(var6);
         var9.append(' ');
         var9.append(var1);
         var9.append(", ");
         var9.append(var8);
         var9.append(", 0B");
         return var9.toString();
      } else {
         int var4 = var5 / 16;
         byte var3;
         if (var5 % 15 == 0) {
            var3 = 0;
         } else {
            var3 = 1;
         }

         var9 = new StringBuilder(var6.length() + 1 + var1.length() + 2 + var8.length() + 2 + 10 + 1 + 2 + (var4 + var3 + 4) * 80);
         var9.append(var6);
         var9.append(' ');
         var9.append(var1);
         var9.append(": ");
         var9.append(var8);
         var9.append(", ");
         var9.append(var5);
         var9.append('B');
         var9.append(StringUtil.NEWLINE);
         ByteBufUtil.appendPrettyHexDump(var9, var7);
         return var9.toString();
      }
   }

   private static String formatSimple(ChannelHandlerContext var0, String var1, Object var2) {
      String var4 = var0.channel().toString();
      String var3 = String.valueOf(var2);
      StringBuilder var5 = new StringBuilder(var4.length() + 1 + var1.length() + 2 + var3.length());
      var5.append(var4);
      var5.append(' ');
      var5.append(var1);
      var5.append(": ");
      var5.append(var3);
      return var5.toString();
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "BIND", var2));
      }

      var1.bind(var2, var3);
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "ACTIVE"));
      }

      var1.fireChannelActive();
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "INACTIVE"));
      }

      var1.fireChannelInactive();
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "READ", var2));
      }

      var1.fireChannelRead(var2);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "READ COMPLETE"));
      }

      var1.fireChannelReadComplete();
   }

   public void channelRegistered(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "REGISTERED"));
      }

      var1.fireChannelRegistered();
   }

   public void channelUnregistered(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "UNREGISTERED"));
      }

      var1.fireChannelUnregistered();
   }

   public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "WRITABILITY CHANGED"));
      }

      var1.fireChannelWritabilityChanged();
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "CLOSE"));
      }

      var1.close(var2);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "CONNECT", var2, var3));
      }

      var1.connect(var2, var3, var4);
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "DEREGISTER"));
      }

      var1.deregister(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "DISCONNECT"));
      }

      var1.disconnect(var2);
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "EXCEPTION", var2), var2);
      }

      var1.fireExceptionCaught(var2);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "FLUSH"));
      }

      var1.flush();
   }

   protected String format(ChannelHandlerContext var1, String var2) {
      String var4 = var1.channel().toString();
      StringBuilder var3 = new StringBuilder(var4.length() + 1 + var2.length());
      var3.append(var4);
      var3.append(' ');
      var3.append(var2);
      return var3.toString();
   }

   protected String format(ChannelHandlerContext var1, String var2, Object var3) {
      if (var3 instanceof ByteBuf) {
         return formatByteBuf(var1, var2, (ByteBuf)var3);
      } else {
         return var3 instanceof ByteBufHolder ? formatByteBufHolder(var1, var2, (ByteBufHolder)var3) : formatSimple(var1, var2, var3);
      }
   }

   protected String format(ChannelHandlerContext var1, String var2, Object var3, Object var4) {
      if (var4 == null) {
         return formatSimple(var1, var2, var3);
      } else {
         String var6 = var1.channel().toString();
         String var7 = String.valueOf(var3);
         String var8 = var4.toString();
         StringBuilder var5 = new StringBuilder(var6.length() + 1 + var2.length() + 2 + var7.length() + 2 + var8.length());
         var5.append(var6);
         var5.append(' ');
         var5.append(var2);
         var5.append(": ");
         var5.append(var7);
         var5.append(", ");
         var5.append(var8);
         return var5.toString();
      }
   }

   public LogLevel level() {
      return this.level;
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "USER_EVENT", var2));
      }

      var1.fireUserEventTriggered(var2);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (this.logger.isEnabled(this.internalLevel)) {
         this.logger.log(this.internalLevel, this.format(var1, "WRITE", var2));
      }

      var1.write(var2, var3);
   }
}
