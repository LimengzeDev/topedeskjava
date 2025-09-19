package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

enum BloomFilterStrategies implements BloomFilter.Strategy {
   private static final BloomFilterStrategies[] $VALUES;
   MURMUR128_MITZ_32,
   MURMUR128_MITZ_64;

   static {
      BloomFilterStrategies var1 = new BloomFilterStrategies("MURMUR128_MITZ_32", 0) {
         public <T> boolean mightContain(T var1, Funnel<? super T> var2, int var3, LockFreeBitArray var4) {
            long var10 = var4.bitSize();
            long var12 = Hashing.murmur3_128().hashObject(var1, var2).asLong();
            int var9 = (int)var12;
            int var8 = (int)(var12 >>> 32);

            for(int var5 = 1; var5 <= var3; ++var5) {
               int var7 = var5 * var8 + var9;
               int var6 = var7;
               if (var7 < 0) {
                  var6 = ~var7;
               }

               if (!var4.get((long)var6 % var10)) {
                  return false;
               }
            }

            return true;
         }

         public <T> boolean put(T var1, Funnel<? super T> var2, int var3, LockFreeBitArray var4) {
            long var10 = var4.bitSize();
            long var12 = Hashing.murmur3_128().hashObject(var1, var2).asLong();
            int var9 = (int)var12;
            int var8 = (int)(var12 >>> 32);
            int var5 = 1;

            boolean var14;
            for(var14 = false; var5 <= var3; ++var5) {
               int var7 = var5 * var8 + var9;
               int var6 = var7;
               if (var7 < 0) {
                  var6 = ~var7;
               }

               var14 |= var4.set((long)var6 % var10);
            }

            return var14;
         }
      };
      MURMUR128_MITZ_32 = var1;
      BloomFilterStrategies var0 = new BloomFilterStrategies("MURMUR128_MITZ_64", 1) {
         private long lowerEight(byte[] var1) {
            return Longs.fromBytes(var1[7], var1[6], var1[5], var1[4], var1[3], var1[2], var1[1], var1[0]);
         }

         private long upperEight(byte[] var1) {
            return Longs.fromBytes(var1[15], var1[14], var1[13], var1[12], var1[11], var1[10], var1[9], var1[8]);
         }

         public <T> boolean mightContain(T var1, Funnel<? super T> var2, int var3, LockFreeBitArray var4) {
            long var8 = var4.bitSize();
            byte[] var12 = Hashing.murmur3_128().hashObject(var1, var2).getBytesInternal();
            long var6 = this.lowerEight(var12);
            long var10 = this.upperEight(var12);

            for(int var5 = 0; var5 < var3; ++var5) {
               if (!var4.get((Long.MAX_VALUE & var6) % var8)) {
                  return false;
               }

               var6 += var10;
            }

            return true;
         }

         public <T> boolean put(T var1, Funnel<? super T> var2, int var3, LockFreeBitArray var4) {
            long var8 = var4.bitSize();
            byte[] var13 = Hashing.murmur3_128().hashObject(var1, var2).getBytesInternal();
            long var6 = this.lowerEight(var13);
            long var10 = this.upperEight(var13);
            int var5 = 0;

            boolean var12;
            for(var12 = false; var5 < var3; ++var5) {
               var12 |= var4.set((Long.MAX_VALUE & var6) % var8);
               var6 += var10;
            }

            return var12;
         }
      };
      MURMUR128_MITZ_64 = var0;
      $VALUES = new BloomFilterStrategies[]{var1, var0};
   }

   private BloomFilterStrategies() {
   }

   // $FF: synthetic method
   BloomFilterStrategies(Object var3) {
      this();
   }

   static final class LockFreeBitArray {
      private static final int LONG_ADDRESSABLE_BITS = 6;
      private final LongAddable bitCount;
      final AtomicLongArray data;

      LockFreeBitArray(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "data length is zero!");
         this.data = new AtomicLongArray(Ints.checkedCast(LongMath.divide(var1, 64L, RoundingMode.CEILING)));
         this.bitCount = LongAddables.create();
      }

      LockFreeBitArray(long[] var1) {
         int var3 = var1.length;
         int var2 = 0;
         boolean var6;
         if (var3 > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         Preconditions.checkArgument(var6, "data length is zero!");
         this.data = new AtomicLongArray(var1);
         this.bitCount = LongAddables.create();
         long var4 = 0L;

         for(var3 = var1.length; var2 < var3; ++var2) {
            var4 += (long)Long.bitCount(var1[var2]);
         }

         this.bitCount.add(var4);
      }

      public static long[] toPlainArray(AtomicLongArray var0) {
         int var2 = var0.length();
         long[] var3 = new long[var2];

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1] = var0.get(var1);
         }

         return var3;
      }

      long bitCount() {
         return this.bitCount.sum();
      }

      long bitSize() {
         return (long)this.data.length() * 64L;
      }

      LockFreeBitArray copy() {
         return new LockFreeBitArray(toPlainArray(this.data));
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof LockFreeBitArray) {
            LockFreeBitArray var2 = (LockFreeBitArray)var1;
            return Arrays.equals(toPlainArray(this.data), toPlainArray(var2.data));
         } else {
            return false;
         }
      }

      boolean get(long var1) {
         long var3 = this.data.get((int)(var1 >>> 6));
         boolean var5;
         if ((1L << (int)var1 & var3) != 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }

      public int hashCode() {
         return Arrays.hashCode(toPlainArray(this.data));
      }

      void putAll(LockFreeBitArray var1) {
         boolean var5;
         if (this.data.length() == var1.data.length()) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "BitArrays must be of equal length (%s != %s)", this.data.length(), var1.data.length());

         for(int var2 = 0; var2 < this.data.length(); ++var2) {
            long var6 = var1.data.get(var2);

            boolean var3;
            long var8;
            long var10;
            while(true) {
               var10 = this.data.get(var2);
               var8 = var10 | var6;
               if (var10 == var8) {
                  var3 = false;
                  break;
               }

               if (this.data.compareAndSet(var2, var10, var8)) {
                  var3 = true;
                  break;
               }
            }

            if (var3) {
               int var12 = Long.bitCount(var8);
               int var4 = Long.bitCount(var10);
               this.bitCount.add((long)(var12 - var4));
            }
         }

      }

      boolean set(long var1) {
         if (this.get(var1)) {
            return false;
         } else {
            int var4 = (int)(var1 >>> 6);
            int var3 = (int)var1;

            long var5;
            do {
               var5 = this.data.get(var4);
               var1 = var5 | 1L << var3;
               if (var5 == var1) {
                  return false;
               }
            } while(!this.data.compareAndSet(var4, var5, var1));

            this.bitCount.increment();
            return true;
         }
      }
   }
}
