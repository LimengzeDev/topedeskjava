package io.netty.channel;

import io.netty.buffer.ByteBufUtil;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.MacAddressUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public final class DefaultChannelId implements ChannelId {
   static final boolean $assertionsDisabled = false;
   private static final byte[] MACHINE_ID;
   private static final int PROCESS_ID;
   private static final int PROCESS_ID_LEN = 4;
   private static final int RANDOM_LEN = 4;
   private static final int SEQUENCE_LEN = 4;
   private static final int TIMESTAMP_LEN = 8;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultChannelId.class);
   private static final AtomicInteger nextSequence = new AtomicInteger();
   private static final long serialVersionUID = 3884076183504074063L;
   private final byte[] data;
   private final int hashCode;
   private transient String longValue;
   private transient String shortValue;

   static {
      String var3 = SystemPropertyUtil.get("io.netty.processId");
      int var1 = -1;
      int var0 = var1;
      InternalLogger var2;
      if (var3 != null) {
         try {
            var0 = Integer.parseInt(var3);
         } catch (NumberFormatException var5) {
            var0 = -1;
         }

         if (var0 < 0) {
            logger.warn("-Dio.netty.processId: {} (malformed)", (Object)var3);
            var0 = var1;
         } else {
            var2 = logger;
            if (var2.isDebugEnabled()) {
               var2.debug("-Dio.netty.processId: {} (user-set)", (Object)var0);
            }
         }
      }

      var1 = var0;
      if (var0 < 0) {
         var0 = defaultProcessId();
         var2 = logger;
         var1 = var0;
         if (var2.isDebugEnabled()) {
            var2.debug("-Dio.netty.processId: {} (auto-detected)", (Object)var0);
            var1 = var0;
         }
      }

      PROCESS_ID = var1;
      byte[] var7 = null;
      byte[] var8 = null;
      String var4 = SystemPropertyUtil.get("io.netty.machineId");
      if (var4 != null) {
         label40: {
            try {
               var7 = MacAddressUtil.parseMAC(var4);
            } catch (Exception var6) {
               logger.warn("-Dio.netty.machineId: {} (malformed)", var4, var6);
               break label40;
            }

            var8 = var7;
         }

         var7 = var8;
         if (var8 != null) {
            logger.debug("-Dio.netty.machineId: {} (user-set)", (Object)var4);
            var7 = var8;
         }
      }

      var8 = var7;
      if (var7 == null) {
         var7 = MacAddressUtil.defaultMachineId();
         InternalLogger var9 = logger;
         var8 = var7;
         if (var9.isDebugEnabled()) {
            var9.debug("-Dio.netty.machineId: {} (auto-detected)", (Object)MacAddressUtil.formatAddress(var7));
            var8 = var7;
         }
      }

      MACHINE_ID = var8;
   }

   private DefaultChannelId() {
      byte[] var2 = MACHINE_ID;
      byte[] var1 = new byte[var2.length + 4 + 4 + 8 + 4];
      this.data = var1;
      System.arraycopy(var2, 0, var1, 0, var2.length);
      this.writeInt(this.writeLong(this.writeInt(this.writeInt(var2.length + 0, PROCESS_ID), nextSequence.getAndIncrement()), Long.reverse(System.nanoTime()) ^ System.currentTimeMillis()), PlatformDependent.threadLocalRandom().nextInt());
      this.hashCode = Arrays.hashCode(var1);
   }

   private int appendHexDumpField(StringBuilder var1, int var2, int var3) {
      var1.append(ByteBufUtil.hexDump(this.data, var2, var3));
      var1.append('-');
      return var2 + var3;
   }

   private static int defaultProcessId() {
      ClassLoader var3;
      try {
         var3 = PlatformDependent.getClassLoader(DefaultChannelId.class);
      } finally {
         ;
      }

      String var21;
      try {
         Class var4 = Class.forName("java.lang.management.ManagementFactory", true, var3);
         Class var2 = Class.forName("java.lang.management.RuntimeMXBean", true, var3);
         Object var23 = var4.getMethod("getRuntimeMXBean", EmptyArrays.EMPTY_CLASSES).invoke((Object)null, EmptyArrays.EMPTY_OBJECTS);
         var21 = (String)var2.getMethod("getName", EmptyArrays.EMPTY_CLASSES).invoke(var23, EmptyArrays.EMPTY_OBJECTS);
      } finally {
         logger.debug("Could not invoke ManagementFactory.getRuntimeMXBean().getName(); Android?", (Throwable)var21);

         label143:
         try {
            var21 = Class.forName("android.os.Process", true, var3).getMethod("myPid", EmptyArrays.EMPTY_CLASSES).invoke((Object)null, EmptyArrays.EMPTY_OBJECTS).toString();
            break label143;
         } catch (Throwable var19) {
            logger.debug("Could not invoke Process.myPid(); not Android?", var19);
            var21 = "";
            break label143;
         }
      }

      int var0 = var21.indexOf(64);
      String var22 = var21;
      if (var0 >= 0) {
         var22 = var21.substring(0, var0);
      }

      try {
         var0 = Integer.parseInt(var22);
      } catch (NumberFormatException var17) {
         var0 = -1;
      }

      int var1 = var0;
      if (var0 < 0) {
         var1 = PlatformDependent.threadLocalRandom().nextInt();
         logger.warn("Failed to find the current process ID from '{}'; using a random value: {}", var22, var1);
      }

      return var1;
   }

   public static DefaultChannelId newInstance() {
      return new DefaultChannelId();
   }

   private String newLongValue() {
      StringBuilder var1 = new StringBuilder(this.data.length * 2 + 5);
      this.appendHexDumpField(var1, this.appendHexDumpField(var1, this.appendHexDumpField(var1, this.appendHexDumpField(var1, this.appendHexDumpField(var1, 0, MACHINE_ID.length), 4), 4), 8), 4);
      return var1.substring(0, var1.length() - 1);
   }

   private int writeInt(int var1, int var2) {
      byte[] var4 = this.data;
      int var3 = var1 + 1;
      var4[var1] = (byte)(var2 >>> 24);
      var1 = var3 + 1;
      var4[var3] = (byte)(var2 >>> 16);
      var3 = var1 + 1;
      var4[var1] = (byte)(var2 >>> 8);
      var4[var3] = (byte)var2;
      return var3 + 1;
   }

   private int writeLong(int var1, long var2) {
      byte[] var6 = this.data;
      int var4 = var1 + 1;
      var6[var1] = (byte)((int)(var2 >>> 56));
      int var5 = var4 + 1;
      var6[var4] = (byte)((int)(var2 >>> 48));
      var1 = var5 + 1;
      var6[var5] = (byte)((int)(var2 >>> 40));
      var5 = var1 + 1;
      var6[var1] = (byte)((int)(var2 >>> 32));
      var4 = var5 + 1;
      var6[var5] = (byte)((int)(var2 >>> 24));
      var1 = var4 + 1;
      var6[var4] = (byte)((int)(var2 >>> 16));
      var4 = var1 + 1;
      var6[var1] = (byte)((int)(var2 >>> 8));
      var6[var4] = (byte)((int)var2);
      return var4 + 1;
   }

   public String asLongText() {
      String var2 = this.longValue;
      String var1 = var2;
      if (var2 == null) {
         var1 = this.newLongValue();
         this.longValue = var1;
      }

      return var1;
   }

   public String asShortText() {
      String var2 = this.shortValue;
      String var1 = var2;
      if (var2 == null) {
         byte[] var3 = this.data;
         var1 = ByteBufUtil.hexDump((byte[])var3, var3.length - 4, 4);
         this.shortValue = var1;
      }

      return var1;
   }

   public int compareTo(ChannelId var1) {
      int var2 = 0;
      if (this == var1) {
         return 0;
      } else if (var1 instanceof DefaultChannelId) {
         byte[] var8 = ((DefaultChannelId)var1).data;
         int var4 = this.data.length;
         int var5 = var8.length;

         for(int var3 = Math.min(var4, var5); var2 < var3; ++var2) {
            byte var6 = this.data[var2];
            byte var7 = var8[var2];
            if (var6 != var7) {
               return (var6 & 255) - (var7 & 255);
            }
         }

         return var4 - var5;
      } else {
         return this.asLongText().compareTo(var1.asLongText());
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DefaultChannelId)) {
         return false;
      } else {
         DefaultChannelId var3 = (DefaultChannelId)var1;
         if (this.hashCode != var3.hashCode || !Arrays.equals(this.data, var3.data)) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.hashCode;
   }

   public String toString() {
      return this.asShortText();
   }
}
