package com.mp4parser.iso23001.part7;

import com.coremedia.iso.Hex;
import java.math.BigInteger;
import java.util.Arrays;

public class CencSampleAuxiliaryDataFormat {
   public byte[] iv = new byte[0];
   public Pair[] pairs = null;

   public Pair createPair(int var1, long var2) {
      if (var1 <= 127) {
         if (var2 <= 127L) {
            return new ByteBytePair(this, var1, var2);
         } else if (var2 <= 32767L) {
            return new ByteShortPair(this, var1, var2);
         } else {
            return (Pair)(var2 <= 2147483647L ? new ByteIntPair(this, var1, var2) : new ByteLongPair(this, var1, var2));
         }
      } else if (var1 <= 32767) {
         if (var2 <= 127L) {
            return new ShortBytePair(this, var1, var2);
         } else if (var2 <= 32767L) {
            return new ShortShortPair(this, var1, var2);
         } else {
            return (Pair)(var2 <= 2147483647L ? new ShortIntPair(this, var1, var2) : new ShortLongPair(this, var1, var2));
         }
      } else if (var2 <= 127L) {
         return new IntBytePair(this, var1, var2);
      } else if (var2 <= 32767L) {
         return new IntShortPair(this, var1, var2);
      } else {
         return (Pair)(var2 <= 2147483647L ? new IntIntPair(this, var1, var2) : new IntLongPair(this, var1, var2));
      }
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         CencSampleAuxiliaryDataFormat var2 = (CencSampleAuxiliaryDataFormat)var1;
         if (!(new BigInteger(this.iv)).equals(new BigInteger(var2.iv))) {
            return false;
         } else {
            Pair[] var3 = this.pairs;
            Pair[] var4 = var2.pairs;
            if (var3 != null) {
               if (!Arrays.equals(var3, var4)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public int getSize() {
      int var2 = this.iv.length;
      Pair[] var3 = this.pairs;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.length > 0) {
            var1 = var2 + 2 + var3.length * 6;
         }
      }

      return var1;
   }

   public int hashCode() {
      byte[] var3 = this.iv;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = Arrays.hashCode(var3);
      } else {
         var1 = 0;
      }

      Pair[] var4 = this.pairs;
      if (var4 != null) {
         var2 = Arrays.hashCode(var4);
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("Entry{iv=");
      var1.append(Hex.encodeHex(this.iv));
      var1.append(", pairs=");
      var1.append(Arrays.toString(this.pairs));
      var1.append('}');
      return var1.toString();
   }

   private abstract class AbstractPair implements Pair {
      final CencSampleAuxiliaryDataFormat this$0;

      private AbstractPair(CencSampleAuxiliaryDataFormat var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      AbstractPair(CencSampleAuxiliaryDataFormat var1, AbstractPair var2) {
         this(var1);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Pair var2 = (Pair)var1;
            if (this.clear() != var2.clear()) {
               return false;
            } else {
               return this.encrypted() == var2.encrypted();
            }
         } else {
            return false;
         }
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("P(");
         var1.append(this.clear());
         var1.append("|");
         var1.append(this.encrypted());
         var1.append(")");
         return var1.toString();
      }
   }

   private class ByteBytePair extends AbstractPair {
      private byte clear;
      private byte encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ByteBytePair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (byte)var2;
         this.encrypted = (byte)((int)var3);
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class ByteIntPair extends AbstractPair {
      private byte clear;
      private int encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ByteIntPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (byte)var2;
         this.encrypted = (int)var3;
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class ByteLongPair extends AbstractPair {
      private byte clear;
      private long encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ByteLongPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (byte)var2;
         this.encrypted = var3;
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return this.encrypted;
      }
   }

   private class ByteShortPair extends AbstractPair {
      private byte clear;
      private short encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ByteShortPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (byte)var2;
         this.encrypted = (short)((int)var3);
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class IntBytePair extends AbstractPair {
      private int clear;
      private byte encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public IntBytePair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = var2;
         this.encrypted = (byte)((int)var3);
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class IntIntPair extends AbstractPair {
      private int clear;
      private int encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public IntIntPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = var2;
         this.encrypted = (int)var3;
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class IntLongPair extends AbstractPair {
      private int clear;
      private long encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public IntLongPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = var2;
         this.encrypted = var3;
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return this.encrypted;
      }
   }

   private class IntShortPair extends AbstractPair {
      private int clear;
      private short encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public IntShortPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = var2;
         this.encrypted = (short)((int)var3);
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   public interface Pair {
      int clear();

      long encrypted();
   }

   private class ShortBytePair extends AbstractPair {
      private short clear;
      private byte encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ShortBytePair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (short)var2;
         this.encrypted = (byte)((int)var3);
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class ShortIntPair extends AbstractPair {
      private short clear;
      private int encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ShortIntPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (short)var2;
         this.encrypted = (int)var3;
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }

   private class ShortLongPair extends AbstractPair {
      private short clear;
      private long encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ShortLongPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (short)var2;
         this.encrypted = var3;
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return this.encrypted;
      }
   }

   private class ShortShortPair extends AbstractPair {
      private short clear;
      private short encrypted;
      final CencSampleAuxiliaryDataFormat this$0;

      public ShortShortPair(CencSampleAuxiliaryDataFormat var1, int var2, long var3) {
         super(var1, (AbstractPair)null);
         this.this$0 = var1;
         this.clear = (short)var2;
         this.encrypted = (short)((int)var3);
      }

      public int clear() {
         return this.clear;
      }

      public long encrypted() {
         return (long)this.encrypted;
      }
   }
}
