package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;

public enum RedisMessageType {
   private static final RedisMessageType[] $VALUES;
   ARRAY_HEADER,
   BULK_STRING,
   ERROR,
   INLINE_COMMAND,
   INTEGER,
   SIMPLE_STRING;

   private final boolean inline;
   private final Byte value;

   static {
      RedisMessageType var2 = new RedisMessageType("INLINE_COMMAND", 0, (Byte)null, true);
      INLINE_COMMAND = var2;
      RedisMessageType var0 = new RedisMessageType("SIMPLE_STRING", 1, (byte)43, true);
      SIMPLE_STRING = var0;
      RedisMessageType var3 = new RedisMessageType("ERROR", 2, (byte)45, true);
      ERROR = var3;
      RedisMessageType var4 = new RedisMessageType("INTEGER", 3, (byte)58, true);
      INTEGER = var4;
      RedisMessageType var5 = new RedisMessageType("BULK_STRING", 4, (byte)36, false);
      BULK_STRING = var5;
      RedisMessageType var1 = new RedisMessageType("ARRAY_HEADER", 5, (byte)42, false);
      ARRAY_HEADER = var1;
      $VALUES = new RedisMessageType[]{var2, var0, var3, var4, var5, var1};
   }

   private RedisMessageType(Byte var3, boolean var4) {
      this.value = var3;
      this.inline = var4;
   }

   public static RedisMessageType readFrom(ByteBuf var0, boolean var1) {
      int var2 = var0.readerIndex();
      RedisMessageType var3 = valueOf(var0.readByte());
      if (var3 == INLINE_COMMAND) {
         if (!var1) {
            throw new RedisCodecException("Decoding of inline commands is disabled");
         }

         var0.readerIndex(var2);
      }

      return var3;
   }

   private static RedisMessageType valueOf(byte var0) {
      if (var0 != 36) {
         if (var0 != 45) {
            if (var0 != 58) {
               if (var0 != 42) {
                  return var0 != 43 ? INLINE_COMMAND : SIMPLE_STRING;
               } else {
                  return ARRAY_HEADER;
               }
            } else {
               return INTEGER;
            }
         } else {
            return ERROR;
         }
      } else {
         return BULK_STRING;
      }
   }

   public boolean isInline() {
      return this.inline;
   }

   public int length() {
      byte var1;
      if (this.value != null) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void writeTo(ByteBuf var1) {
      Byte var2 = this.value;
      if (var2 != null) {
         var1.writeByte(var2);
      }
   }
}
