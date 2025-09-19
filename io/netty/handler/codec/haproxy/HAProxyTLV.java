package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.util.internal.ObjectUtil;

public class HAProxyTLV extends DefaultByteBufHolder {
   private final Type type;
   private final byte typeByteValue;

   HAProxyTLV(Type var1, byte var2, ByteBuf var3) {
      super(var3);
      ObjectUtil.checkNotNull(var1, "type");
      this.type = var1;
      this.typeByteValue = var2;
   }

   public HAProxyTLV copy() {
      return this.replace(this.content().copy());
   }

   public HAProxyTLV duplicate() {
      return this.replace(this.content().duplicate());
   }

   public HAProxyTLV replace(ByteBuf var1) {
      return new HAProxyTLV(this.type, this.typeByteValue, var1);
   }

   public HAProxyTLV retain() {
      super.retain();
      return this;
   }

   public HAProxyTLV retain(int var1) {
      super.retain(var1);
      return this;
   }

   public HAProxyTLV retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public HAProxyTLV touch() {
      super.touch();
      return this;
   }

   public HAProxyTLV touch(Object var1) {
      super.touch(var1);
      return this;
   }

   public Type type() {
      return this.type;
   }

   public byte typeByteValue() {
      return this.typeByteValue;
   }

   public static enum Type {
      private static final Type[] $VALUES;
      OTHER,
      PP2_TYPE_ALPN,
      PP2_TYPE_AUTHORITY,
      PP2_TYPE_NETNS,
      PP2_TYPE_SSL,
      PP2_TYPE_SSL_CN,
      PP2_TYPE_SSL_VERSION;

      static {
         Type var2 = new Type("PP2_TYPE_ALPN", 0);
         PP2_TYPE_ALPN = var2;
         Type var3 = new Type("PP2_TYPE_AUTHORITY", 1);
         PP2_TYPE_AUTHORITY = var3;
         Type var1 = new Type("PP2_TYPE_SSL", 2);
         PP2_TYPE_SSL = var1;
         Type var5 = new Type("PP2_TYPE_SSL_VERSION", 3);
         PP2_TYPE_SSL_VERSION = var5;
         Type var4 = new Type("PP2_TYPE_SSL_CN", 4);
         PP2_TYPE_SSL_CN = var4;
         Type var0 = new Type("PP2_TYPE_NETNS", 5);
         PP2_TYPE_NETNS = var0;
         Type var6 = new Type("OTHER", 6);
         OTHER = var6;
         $VALUES = new Type[]{var2, var3, var1, var5, var4, var0, var6};
      }

      public static Type typeForByteValue(byte var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 48) {
                  switch (var0) {
                     case 32:
                        return PP2_TYPE_SSL;
                     case 33:
                        return PP2_TYPE_SSL_VERSION;
                     case 34:
                        return PP2_TYPE_SSL_CN;
                     default:
                        return OTHER;
                  }
               } else {
                  return PP2_TYPE_NETNS;
               }
            } else {
               return PP2_TYPE_AUTHORITY;
            }
         } else {
            return PP2_TYPE_ALPN;
         }
      }
   }
}
