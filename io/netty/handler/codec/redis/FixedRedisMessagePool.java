package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import io.netty.util.collection.LongObjectHashMap;
import io.netty.util.collection.LongObjectMap;
import java.util.HashMap;
import java.util.Map;

public final class FixedRedisMessagePool implements RedisMessagePool {
   private static final String[] DEFAULT_ERRORS = new String[]{"ERR", "ERR index out of range", "ERR no such key", "ERR source and destination objects are the same", "ERR syntax error", "BUSY Redis is busy running a script. You can only call SCRIPT KILL or SHUTDOWN NOSAVE.", "BUSYKEY Target key name already exists.", "EXECABORT Transaction discarded because of previous errors.", "LOADING Redis is loading the dataset in memory", "MASTERDOWN Link with MASTER is down and slave-serve-stale-data is set to 'no'.", "MISCONF Redis is configured to save RDB snapshots, but is currently not able to persist on disk. Commands that may modify the data set are disabled. Please check Redis logs for details about the error.", "NOAUTH Authentication required.", "NOREPLICAS Not enough good slaves to write.", "NOSCRIPT No matching script. Please use EVAL.", "OOM command not allowed when used memory > 'maxmemory'.", "READONLY You can't write against a read only slave.", "WRONGTYPE Operation against a key holding the wrong kind of value"};
   private static final String[] DEFAULT_SIMPLE_STRINGS = new String[]{"OK", "PONG", "QUEUED"};
   public static final FixedRedisMessagePool INSTANCE = new FixedRedisMessagePool();
   private static final long MAX_CACHED_INTEGER_NUMBER = 128L;
   private static final long MIN_CACHED_INTEGER_NUMBER = -1L;
   private static final int SIZE_CACHED_INTEGER_NUMBER = 129;
   private final Map<ByteBuf, ErrorRedisMessage> byteBufToErrors;
   private final Map<ByteBuf, IntegerRedisMessage> byteBufToIntegers;
   private final Map<ByteBuf, SimpleStringRedisMessage> byteBufToSimpleStrings;
   private final LongObjectMap<byte[]> longToByteBufs;
   private final LongObjectMap<IntegerRedisMessage> longToIntegers;
   private final Map<String, ErrorRedisMessage> stringToErrors;
   private final Map<String, SimpleStringRedisMessage> stringToSimpleStrings;

   private FixedRedisMessagePool() {
      String[] var9 = DEFAULT_SIMPLE_STRINGS;
      this.byteBufToSimpleStrings = new HashMap(var9.length, 1.0F);
      this.stringToSimpleStrings = new HashMap(var9.length, 1.0F);
      int var3 = var9.length;
      byte var2 = 0;

      int var1;
      ByteBuf var6;
      String var8;
      for(var1 = 0; var1 < var3; ++var1) {
         var8 = var9[var1];
         var6 = Unpooled.unmodifiableBuffer(Unpooled.unreleasableBuffer(Unpooled.wrappedBuffer(var8.getBytes(CharsetUtil.UTF_8))));
         SimpleStringRedisMessage var7 = new SimpleStringRedisMessage(var8);
         this.byteBufToSimpleStrings.put(var6, var7);
         this.stringToSimpleStrings.put(var8, var7);
      }

      String[] var11 = DEFAULT_ERRORS;
      this.byteBufToErrors = new HashMap(var11.length, 1.0F);
      this.stringToErrors = new HashMap(var11.length, 1.0F);
      var3 = var11.length;

      for(var1 = var2; var1 < var3; ++var1) {
         var8 = var11[var1];
         var6 = Unpooled.unmodifiableBuffer(Unpooled.unreleasableBuffer(Unpooled.wrappedBuffer(var8.getBytes(CharsetUtil.UTF_8))));
         ErrorRedisMessage var14 = new ErrorRedisMessage(var8);
         this.byteBufToErrors.put(var6, var14);
         this.stringToErrors.put(var8, var14);
      }

      this.byteBufToIntegers = new HashMap(129, 1.0F);
      this.longToIntegers = new LongObjectHashMap(129, 1.0F);
      this.longToByteBufs = new LongObjectHashMap(129, 1.0F);

      for(long var4 = -1L; var4 < 128L; ++var4) {
         byte[] var13 = RedisCodecUtil.longToAsciiBytes(var4);
         ByteBuf var12 = Unpooled.unmodifiableBuffer(Unpooled.unreleasableBuffer(Unpooled.wrappedBuffer(var13)));
         IntegerRedisMessage var10 = new IntegerRedisMessage(var4);
         this.byteBufToIntegers.put(var12, var10);
         this.longToIntegers.put(var4, var10);
         this.longToByteBufs.put(var4, var13);
      }

   }

   public byte[] getByteBufOfInteger(long var1) {
      return (byte[])this.longToByteBufs.get(var1);
   }

   public ErrorRedisMessage getError(ByteBuf var1) {
      return (ErrorRedisMessage)this.byteBufToErrors.get(var1);
   }

   public ErrorRedisMessage getError(String var1) {
      return (ErrorRedisMessage)this.stringToErrors.get(var1);
   }

   public IntegerRedisMessage getInteger(long var1) {
      return (IntegerRedisMessage)this.longToIntegers.get(var1);
   }

   public IntegerRedisMessage getInteger(ByteBuf var1) {
      return (IntegerRedisMessage)this.byteBufToIntegers.get(var1);
   }

   public SimpleStringRedisMessage getSimpleString(ByteBuf var1) {
      return (SimpleStringRedisMessage)this.byteBufToSimpleStrings.get(var1);
   }

   public SimpleStringRedisMessage getSimpleString(String var1) {
      return (SimpleStringRedisMessage)this.stringToSimpleStrings.get(var1);
   }
}
