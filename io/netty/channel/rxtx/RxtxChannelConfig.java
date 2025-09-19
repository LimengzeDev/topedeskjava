package io.netty.channel.rxtx;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.WriteBufferWaterMark;

@Deprecated
public interface RxtxChannelConfig extends ChannelConfig {
   int getBaudrate();

   Databits getDatabits();

   Paritybit getParitybit();

   int getReadTimeout();

   Stopbits getStopbits();

   int getWaitTimeMillis();

   boolean isDtr();

   boolean isRts();

   RxtxChannelConfig setAllocator(ByteBufAllocator var1);

   RxtxChannelConfig setAutoClose(boolean var1);

   RxtxChannelConfig setAutoRead(boolean var1);

   RxtxChannelConfig setBaudrate(int var1);

   RxtxChannelConfig setConnectTimeoutMillis(int var1);

   RxtxChannelConfig setDatabits(Databits var1);

   RxtxChannelConfig setDtr(boolean var1);

   @Deprecated
   RxtxChannelConfig setMaxMessagesPerRead(int var1);

   RxtxChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1);

   RxtxChannelConfig setParitybit(Paritybit var1);

   RxtxChannelConfig setReadTimeout(int var1);

   RxtxChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1);

   RxtxChannelConfig setRts(boolean var1);

   RxtxChannelConfig setStopbits(Stopbits var1);

   RxtxChannelConfig setWaitTimeMillis(int var1);

   RxtxChannelConfig setWriteBufferHighWaterMark(int var1);

   RxtxChannelConfig setWriteBufferLowWaterMark(int var1);

   RxtxChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1);

   RxtxChannelConfig setWriteSpinCount(int var1);

   public static enum Databits {
      private static final Databits[] $VALUES;
      DATABITS_5,
      DATABITS_6,
      DATABITS_7,
      DATABITS_8;

      private final int value;

      static {
         Databits var0 = new Databits("DATABITS_5", 0, 5);
         DATABITS_5 = var0;
         Databits var3 = new Databits("DATABITS_6", 1, 6);
         DATABITS_6 = var3;
         Databits var2 = new Databits("DATABITS_7", 2, 7);
         DATABITS_7 = var2;
         Databits var1 = new Databits("DATABITS_8", 3, 8);
         DATABITS_8 = var1;
         $VALUES = new Databits[]{var0, var3, var2, var1};
      }

      private Databits(int var3) {
         this.value = var3;
      }

      public static Databits valueOf(int var0) {
         Databits[] var3 = values();
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Databits var4 = var3[var1];
            if (var4.value == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("unknown ");
         var5.append(Databits.class.getSimpleName());
         var5.append(" value: ");
         var5.append(var0);
         throw new IllegalArgumentException(var5.toString());
      }

      public int value() {
         return this.value;
      }
   }

   public static enum Paritybit {
      private static final Paritybit[] $VALUES;
      EVEN,
      MARK,
      NONE,
      ODD,
      SPACE;

      private final int value;

      static {
         Paritybit var0 = new Paritybit("NONE", 0, 0);
         NONE = var0;
         Paritybit var2 = new Paritybit("ODD", 1, 1);
         ODD = var2;
         Paritybit var3 = new Paritybit("EVEN", 2, 2);
         EVEN = var3;
         Paritybit var4 = new Paritybit("MARK", 3, 3);
         MARK = var4;
         Paritybit var1 = new Paritybit("SPACE", 4, 4);
         SPACE = var1;
         $VALUES = new Paritybit[]{var0, var2, var3, var4, var1};
      }

      private Paritybit(int var3) {
         this.value = var3;
      }

      public static Paritybit valueOf(int var0) {
         Paritybit[] var4 = values();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Paritybit var3 = var4[var1];
            if (var3.value == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("unknown ");
         var5.append(Paritybit.class.getSimpleName());
         var5.append(" value: ");
         var5.append(var0);
         throw new IllegalArgumentException(var5.toString());
      }

      public int value() {
         return this.value;
      }
   }

   public static enum Stopbits {
      private static final Stopbits[] $VALUES;
      STOPBITS_1,
      STOPBITS_1_5,
      STOPBITS_2;

      private final int value;

      static {
         Stopbits var2 = new Stopbits("STOPBITS_1", 0, 1);
         STOPBITS_1 = var2;
         Stopbits var0 = new Stopbits("STOPBITS_2", 1, 2);
         STOPBITS_2 = var0;
         Stopbits var1 = new Stopbits("STOPBITS_1_5", 2, 3);
         STOPBITS_1_5 = var1;
         $VALUES = new Stopbits[]{var2, var0, var1};
      }

      private Stopbits(int var3) {
         this.value = var3;
      }

      public static Stopbits valueOf(int var0) {
         Stopbits[] var3 = values();
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Stopbits var4 = var3[var1];
            if (var4.value == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("unknown ");
         var5.append(Stopbits.class.getSimpleName());
         var5.append(" value: ");
         var5.append(var0);
         throw new IllegalArgumentException(var5.toString());
      }

      public int value() {
         return this.value;
      }
   }
}
