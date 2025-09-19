package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public final class ThreadLocalRandom extends Random {
   private static final long addend = 11L;
   private static volatile long initialSeedUniquifier = SystemPropertyUtil.getLong("io.netty.initialSeedUniquifier", 0L);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ThreadLocalRandom.class);
   private static final long mask = 281474976710655L;
   private static final long multiplier = 25214903917L;
   private static volatile long seedGeneratorEndTime;
   private static final long seedGeneratorStartTime;
   private static final Thread seedGeneratorThread;
   private static final BlockingQueue<Long> seedQueue;
   private static final AtomicLong seedUniquifier = new AtomicLong();
   private static final long serialVersionUID = -5851777807851030925L;
   boolean initialized = true;
   private long pad0;
   private long pad1;
   private long pad2;
   private long pad3;
   private long pad4;
   private long pad5;
   private long pad6;
   private long pad7;
   private long rnd;

   static {
      if (initialSeedUniquifier == 0L) {
         if (SystemPropertyUtil.getBoolean("java.util.secureRandomSeed", false)) {
            seedQueue = new LinkedBlockingQueue();
            seedGeneratorStartTime = System.nanoTime();
            Thread var0 = new Thread("initialSeedUniquifierGenerator") {
               public void run() {
                  byte[] var17 = (new SecureRandom()).generateSeed(8);
                  ThreadLocalRandom.seedGeneratorEndTime = System.nanoTime();
                  long var5 = (long)var17[0];
                  long var7 = (long)var17[1];
                  long var1 = (long)var17[2];
                  long var13 = (long)var17[3];
                  long var9 = (long)var17[4];
                  long var3 = (long)var17[5];
                  long var15 = (long)var17[6];
                  long var11 = (long)var17[7];
                  ThreadLocalRandom.seedQueue.add((var5 & 255L) << 56 | (var7 & 255L) << 48 | (var1 & 255L) << 40 | (var13 & 255L) << 32 | (var9 & 255L) << 24 | (var3 & 255L) << 16 | (var15 & 255L) << 8 | var11 & 255L);
               }
            };
            seedGeneratorThread = var0;
            var0.setDaemon(true);
            var0.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
               public void uncaughtException(Thread var1, Throwable var2) {
                  ThreadLocalRandom.logger.debug("An exception has been raised by {}", var1.getName(), var2);
               }
            });
            var0.start();
         } else {
            initialSeedUniquifier = mix64(System.currentTimeMillis()) ^ mix64(System.nanoTime());
            seedGeneratorThread = null;
            seedQueue = null;
            seedGeneratorStartTime = 0L;
         }
      } else {
         seedGeneratorThread = null;
         seedQueue = null;
         seedGeneratorStartTime = 0L;
      }

   }

   ThreadLocalRandom() {
      super(newSeed());
   }

   public static ThreadLocalRandom current() {
      return InternalThreadLocalMap.get().random();
   }

   public static long getInitialSeedUniquifier() {
      // $FF: Couldn't be decompiled
   }

   private static long mix64(long var0) {
      var0 = (var0 ^ var0 >>> 33) * -49064778989728563L;
      var0 = (var0 ^ var0 >>> 33) * -4265267296055464877L;
      return var0 ^ var0 >>> 33;
   }

   private static long newSeed() {
      int var0;
      long var1;
      long var3;
      long var5;
      AtomicLong var7;
      do {
         var7 = seedUniquifier;
         var3 = var7.get();
         long var9;
         var0 = (var9 = var3 - 0L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
         if (var0 != 0) {
            var1 = var3;
         } else {
            var1 = getInitialSeedUniquifier();
         }

         var5 = 181783497276652981L * var1;
      } while(!var7.compareAndSet(var3, var5));

      if (var0 == 0) {
         InternalLogger var8 = logger;
         if (var8.isDebugEnabled()) {
            if (seedGeneratorEndTime != 0L) {
               var8.debug(String.format("-Dio.netty.initialSeedUniquifier: 0x%016x (took %d ms)", var1, TimeUnit.NANOSECONDS.toMillis(seedGeneratorEndTime - seedGeneratorStartTime)));
            } else {
               var8.debug(String.format("-Dio.netty.initialSeedUniquifier: 0x%016x", var1));
            }
         }
      }

      return System.nanoTime() ^ var5;
   }

   public static void setInitialSeedUniquifier(long var0) {
      initialSeedUniquifier = var0;
   }

   protected int next(int var1) {
      long var2 = this.rnd * 25214903917L + 11L & 281474976710655L;
      this.rnd = var2;
      return (int)(var2 >>> 48 - var1);
   }

   public double nextDouble(double var1) {
      if (!(var1 <= 0.0)) {
         return this.nextDouble() * var1;
      } else {
         throw new IllegalArgumentException("n must be positive");
      }
   }

   public double nextDouble(double var1, double var3) {
      if (!(var1 >= var3)) {
         return this.nextDouble() * (var3 - var1) + var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int nextInt(int var1, int var2) {
      if (var1 < var2) {
         return this.nextInt(var2 - var1) + var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public long nextLong(long var1) {
      long var6 = 0L;
      if (var1 > 0L) {
         long var4;
         for(var4 = var1; var4 >= 2147483647L; var4 = var1) {
            int var3 = this.next(2);
            var1 = var4 >>> 1;
            if ((var3 & 2) != 0) {
               var1 = var4 - var1;
            }

            long var8 = var6;
            if ((var3 & 1) == 0) {
               var8 = var6 + (var4 - var1);
            }

            var6 = var8;
         }

         return var6 + (long)this.nextInt((int)var4);
      } else {
         throw new IllegalArgumentException("n must be positive");
      }
   }

   public long nextLong(long var1, long var3) {
      if (var1 < var3) {
         return this.nextLong(var3 - var1) + var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setSeed(long var1) {
      if (!this.initialized) {
         this.rnd = (var1 ^ 25214903917L) & 281474976710655L;
      } else {
         throw new UnsupportedOperationException();
      }
   }
}
