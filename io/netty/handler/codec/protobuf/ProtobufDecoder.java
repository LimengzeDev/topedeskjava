package io.netty.handler.codec.protobuf;

import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.MessageLite;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import java.util.Objects;

@ChannelHandler.Sharable
public class ProtobufDecoder extends MessageToMessageDecoder<ByteBuf> {
   private static final boolean HAS_PARSER;
   private final ExtensionRegistryLite extensionRegistry;
   private final MessageLite prototype;

   static {
      boolean var0 = false;

      label27: {
         try {
            MessageLite.class.getDeclaredMethod("getParserForType");
         } finally {
            break label27;
         }

      }

      HAS_PARSER = var0;
   }

   public ProtobufDecoder(MessageLite var1) {
      this(var1, (ExtensionRegistry)null);
   }

   public ProtobufDecoder(MessageLite var1, ExtensionRegistry var2) {
      this(var1, (ExtensionRegistryLite)var2);
   }

   public ProtobufDecoder(MessageLite var1, ExtensionRegistryLite var2) {
      Objects.requireNonNull(var1, "prototype");
      this.prototype = var1.getDefaultInstanceForType();
      this.extensionRegistry = var2;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var5 = var2.readableBytes();
      boolean var6 = var2.hasArray();
      int var4 = 0;
      byte[] var7;
      if (var6) {
         var7 = var2.array();
         var4 = var2.arrayOffset() + var2.readerIndex();
      } else {
         var7 = new byte[var5];
         var2.getBytes(var2.readerIndex(), (byte[])var7, 0, var5);
      }

      if (this.extensionRegistry == null) {
         if (HAS_PARSER) {
            var3.add(this.prototype.getParserForType().parseFrom(var7, var4, var5));
         } else {
            var3.add(this.prototype.newBuilderForType().mergeFrom(var7, var4, var5).build());
         }
      } else if (HAS_PARSER) {
         var3.add(this.prototype.getParserForType().parseFrom(var7, var4, var5, this.extensionRegistry));
      } else {
         var3.add(this.prototype.newBuilderForType().mergeFrom(var7, var4, var5, this.extensionRegistry).build());
      }

   }
}
