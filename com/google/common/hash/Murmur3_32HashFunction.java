package com.google.common.hash;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedBytes;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

@Immutable
final class Murmur3_32HashFunction extends AbstractHashFunction implements Serializable {
   private static final int C1 = -862048943;
   private static final int C2 = 461845907;
   private static final int CHUNK_SIZE = 4;
   static final HashFunction GOOD_FAST_HASH_32;
   static final HashFunction MURMUR3_32 = new Murmur3_32HashFunction(0);
   private static final long serialVersionUID = 0L;
   private final int seed;

   static {
      GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(Hashing.GOOD_FAST_HASH_SEED);
   }

   Murmur3_32HashFunction(int var1) {
      this.seed = var1;
   }

   private static long charToThreeUtf8Bytes(char var0) {
      return (long)((var0 & 63 | 128) << 16 | (var0 >>> 12 | 480) & 255 | (var0 >>> 6 & 63 | 128) << 8);
   }

   private static long charToTwoUtf8Bytes(char var0) {
      return (long)((var0 & 63 | 128) << 8 | (var0 >>> 6 | 960) & 255);
   }

   private static long codePointToFourUtf8Bytes(int var0) {
      return ((long)(var0 >>> 18) | 240L) & 255L | ((long)(var0 >>> 12 & 63) | 128L) << 8 | ((long)(var0 >>> 6 & 63) | 128L) << 16 | ((long)(var0 & 63) | 128L) << 24;
   }

   private static HashCode fmix(int var0, int var1) {
      var0 ^= var1;
      var0 = (var0 ^ var0 >>> 16) * -2048144789;
      var0 = (var0 ^ var0 >>> 13) * -1028477387;
      return HashCode.fromInt(var0 ^ var0 >>> 16);
   }

   private static int getIntLittleEndian(byte[] var0, int var1) {
      return Ints.fromBytes(var0[var1 + 3], var0[var1 + 2], var0[var1 + 1], var0[var1]);
   }

   private static int mixH1(int var0, int var1) {
      return Integer.rotateLeft(var0 ^ var1, 13) * 5 - 430675100;
   }

   private static int mixK1(int var0) {
      return Integer.rotateLeft(var0 * -862048943, 15) * 461845907;
   }

   public int bits() {
      return 32;
   }

   public boolean equals(@NullableDecl Object var1) {
      boolean var4 = var1 instanceof Murmur3_32HashFunction;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         Murmur3_32HashFunction var5 = (Murmur3_32HashFunction)var1;
         var2 = var3;
         if (this.seed == var5.seed) {
            var2 = true;
         }
      }

      return var2;
   }

   public HashCode hashBytes(byte[] var1, int var2, int var3) {
      Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);
      int var5 = this.seed;
      int var7 = 0;
      int var4 = 0;

      while(true) {
         int var6 = var4 + 4;
         if (var6 > var3) {
            for(var6 = 0; var4 < var3; var6 += 8) {
               var7 ^= UnsignedBytes.toInt(var1[var2 + var4]) << var6;
               ++var4;
            }

            return fmix(mixK1(var7) ^ var5, var3);
         }

         var5 = mixH1(var5, mixK1(getIntLittleEndian(var1, var4 + var2)));
         var4 = var6;
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() ^ this.seed;
   }

   public HashCode hashInt(int var1) {
      var1 = mixK1(var1);
      return fmix(mixH1(this.seed, var1), 4);
   }

   public HashCode hashLong(long var1) {
      int var4 = (int)var1;
      int var3 = (int)(var1 >>> 32);
      var4 = mixK1(var4);
      return fmix(mixH1(mixH1(this.seed, var4), mixK1(var3)), 8);
   }

   public HashCode hashString(CharSequence var1, Charset var2) {
      if (!Charsets.UTF_8.equals(var2)) {
         return this.hashBytes(var1.toString().getBytes(var2));
      } else {
         int var10 = var1.length();
         int var4 = this.seed;
         int var7 = 0;
         int var6 = 0;
         int var5 = 0;

         int var8;
         int var9;
         while(true) {
            var8 = var6 + 4;
            if (var8 > var10) {
               break;
            }

            char var13 = var1.charAt(var6);
            char var11 = var1.charAt(var6 + 1);
            var9 = var1.charAt(var6 + 2);
            char var12 = var1.charAt(var6 + 3);
            if (var13 >= 128 || var11 >= 128 || var9 >= 128 || var12 >= 128) {
               break;
            }

            var4 = mixH1(var4, mixK1(var11 << 8 | var13 | var9 << 16 | var12 << 24));
            var5 += 4;
            var6 = var8;
         }

         long var16 = 0L;

         for(var8 = var4; var6 < var10; var8 = var9) {
            char var3 = var1.charAt(var6);
            long var14;
            if (var3 < 128) {
               var14 = var16 | (long)var3 << var7;
               var4 = var7 + 8;
               ++var5;
            } else if (var3 < 2048) {
               var14 = var16 | charToTwoUtf8Bytes(var3) << var7;
               var4 = var7 + 16;
               var5 += 2;
            } else if (var3 >= '\ud800' && var3 <= '\udfff') {
               var4 = Character.codePointAt(var1, var6);
               if (var4 == var3) {
                  return this.hashBytes(var1.toString().getBytes(var2));
               }

               ++var6;
               var14 = var16 | codePointToFourUtf8Bytes(var4) << var7;
               var5 += 4;
               var4 = var7;
            } else {
               var14 = var16 | charToThreeUtf8Bytes(var3) << var7;
               var4 = var7 + 24;
               var5 += 3;
            }

            var9 = var8;
            var7 = var4;
            var16 = var14;
            if (var4 >= 32) {
               var9 = mixH1(var8, mixK1((int)var14));
               var16 = var14 >>> 32;
               var7 = var4 - 32;
            }

            ++var6;
         }

         return fmix(mixK1((int)var16) ^ var8, var5);
      }
   }

   public HashCode hashUnencodedChars(CharSequence var1) {
      int var2 = this.seed;

      int var3;
      for(var3 = 1; var3 < var1.length(); var3 += 2) {
         var2 = mixH1(var2, mixK1(var1.charAt(var3 - 1) | var1.charAt(var3) << 16));
      }

      var3 = var2;
      if ((var1.length() & 1) == 1) {
         var3 = var2 ^ mixK1(var1.charAt(var1.length() - 1));
      }

      return fmix(var3, var1.length() * 2);
   }

   public Hasher newHasher() {
      return new Murmur3_32Hasher(this.seed);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Hashing.murmur3_32(");
      var1.append(this.seed);
      var1.append(")");
      return var1.toString();
   }

   private static final class Murmur3_32Hasher extends AbstractHasher {
      private long buffer;
      private int h1;
      private boolean isDone;
      private int length;
      private int shift;

      Murmur3_32Hasher(int var1) {
         this.h1 = var1;
         this.length = 0;
         this.isDone = false;
      }

      private void update(int var1, long var2) {
         long var5 = this.buffer;
         int var4 = this.shift;
         var2 = (var2 & 4294967295L) << var4 | var5;
         this.buffer = var2;
         var4 += var1 * 8;
         this.shift = var4;
         this.length += var1;
         if (var4 >= 32) {
            this.h1 = Murmur3_32HashFunction.mixH1(this.h1, Murmur3_32HashFunction.mixK1((int)var2));
            this.buffer >>>= 32;
            this.shift -= 32;
         }

      }

      public HashCode hash() {
         Preconditions.checkState(this.isDone ^ true);
         this.isDone = true;
         int var1 = this.h1 ^ Murmur3_32HashFunction.mixK1((int)this.buffer);
         this.h1 = var1;
         return Murmur3_32HashFunction.fmix(var1, this.length);
      }

      public Hasher putByte(byte var1) {
         this.update(1, (long)(var1 & 255));
         return this;
      }

      public Hasher putBytes(ByteBuffer var1) {
         ByteOrder var2 = var1.order();
         var1.order(ByteOrder.LITTLE_ENDIAN);

         while(var1.remaining() >= 4) {
            this.putInt(var1.getInt());
         }

         while(var1.hasRemaining()) {
            this.putByte(var1.get());
         }

         var1.order(var2);
         return this;
      }

      public Hasher putBytes(byte[] var1, int var2, int var3) {
         Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);
         int var4 = 0;

         while(true) {
            int var6 = var4 + 4;
            int var5 = var4;
            if (var6 > var3) {
               while(var5 < var3) {
                  this.putByte(var1[var2 + var5]);
                  ++var5;
               }

               return this;
            }

            this.update(4, (long)Murmur3_32HashFunction.getIntLittleEndian(var1, var4 + var2));
            var4 = var6;
         }
      }

      public Hasher putChar(char var1) {
         this.update(2, (long)var1);
         return this;
      }

      public Hasher putInt(int var1) {
         this.update(4, (long)var1);
         return this;
      }

      public Hasher putLong(long var1) {
         this.update(4, (long)((int)var1));
         this.update(4, var1 >>> 32);
         return this;
      }

      public Hasher putString(CharSequence var1, Charset var2) {
         if (!Charsets.UTF_8.equals(var2)) {
            return super.putString(var1, var2);
         } else {
            int var7 = var1.length();
            int var5 = 0;

            int var4;
            while(true) {
               int var6 = var5 + 4;
               var4 = var5;
               if (var6 > var7) {
                  break;
               }

               char var10 = var1.charAt(var5);
               char var9 = var1.charAt(var5 + 1);
               char var8 = var1.charAt(var5 + 2);
               char var11 = var1.charAt(var5 + 3);
               var4 = var5;
               if (var10 >= 128) {
                  break;
               }

               var4 = var5;
               if (var9 >= 128) {
                  break;
               }

               var4 = var5;
               if (var8 >= 128) {
                  break;
               }

               var4 = var5;
               if (var11 >= 128) {
                  break;
               }

               this.update(4, (long)(var9 << 8 | var10 | var8 << 16 | var11 << 24));
               var5 = var6;
            }

            for(; var4 < var7; ++var4) {
               char var3 = var1.charAt(var4);
               if (var3 < 128) {
                  this.update(1, (long)var3);
               } else if (var3 < 2048) {
                  this.update(2, Murmur3_32HashFunction.charToTwoUtf8Bytes(var3));
               } else if (var3 >= '\ud800' && var3 <= '\udfff') {
                  var5 = Character.codePointAt(var1, var4);
                  if (var5 == var3) {
                     this.putBytes((byte[])var1.subSequence(var4, var7).toString().getBytes(var2));
                     return this;
                  }

                  ++var4;
                  this.update(4, Murmur3_32HashFunction.codePointToFourUtf8Bytes(var5));
               } else {
                  this.update(3, Murmur3_32HashFunction.charToThreeUtf8Bytes(var3));
               }
            }

            return this;
         }
      }
   }
}
