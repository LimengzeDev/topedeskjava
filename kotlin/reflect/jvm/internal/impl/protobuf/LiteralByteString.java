package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;

class LiteralByteString extends ByteString {
   protected final byte[] bytes;
   private int hash = 0;

   LiteralByteString(byte[] var1) {
      this.bytes = var1;
   }

   static int hashCode(int var0, byte[] var1, int var2, int var3) {
      for(int var4 = var2; var4 < var2 + var3; ++var4) {
         var0 = var0 * 31 + var1[var4];
      }

      return var0;
   }

   public byte byteAt(int var1) {
      return this.bytes[var1];
   }

   protected void copyToInternal(byte[] var1, int var2, int var3, int var4) {
      System.arraycopy(this.bytes, var2, var1, var3, var4);
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ByteString)) {
         return false;
      } else if (this.size() != ((ByteString)var1).size()) {
         return false;
      } else if (this.size() == 0) {
         return true;
      } else if (var1 instanceof LiteralByteString) {
         return this.equalsRange((LiteralByteString)var1, 0, this.size());
      } else if (var1 instanceof RopeByteString) {
         return var1.equals(this);
      } else {
         String var3 = String.valueOf(String.valueOf(var1.getClass()));
         StringBuilder var2 = new StringBuilder(var3.length() + 49);
         var2.append("Has a new type of ByteString been created? Found ");
         var2.append(var3);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   boolean equalsRange(LiteralByteString var1, int var2, int var3) {
      StringBuilder var8;
      if (var3 <= var1.size()) {
         int var4;
         if (var2 + var3 <= var1.size()) {
            byte[] var6 = this.bytes;
            byte[] var7 = var1.bytes;
            int var5 = this.getOffsetIntoBytes();
            var4 = this.getOffsetIntoBytes();

            for(var2 += var1.getOffsetIntoBytes(); var4 < var5 + var3; ++var2) {
               if (var6[var4] != var7[var2]) {
                  return false;
               }

               ++var4;
            }

            return true;
         } else {
            var4 = var1.size();
            var8 = new StringBuilder(59);
            var8.append("Ran off end of other: ");
            var8.append(var2);
            var8.append(", ");
            var8.append(var3);
            var8.append(", ");
            var8.append(var4);
            throw new IllegalArgumentException(var8.toString());
         }
      } else {
         var2 = this.size();
         var8 = new StringBuilder(40);
         var8.append("Length too large: ");
         var8.append(var3);
         var8.append(var2);
         throw new IllegalArgumentException(var8.toString());
      }
   }

   protected int getOffsetIntoBytes() {
      return 0;
   }

   protected int getTreeDepth() {
      return 0;
   }

   public int hashCode() {
      int var2 = this.hash;
      int var1 = var2;
      if (var2 == 0) {
         var1 = this.size();
         var2 = this.partialHash(var1, 0, var1);
         var1 = var2;
         if (var2 == 0) {
            var1 = 1;
         }

         this.hash = var1;
      }

      return var1;
   }

   protected boolean isBalanced() {
      return true;
   }

   public boolean isValidUtf8() {
      int var1 = this.getOffsetIntoBytes();
      return Utf8.isValidUtf8(this.bytes, var1, this.size() + var1);
   }

   public ByteString.ByteIterator iterator() {
      return new LiteralByteIterator(this);
   }

   public CodedInputStream newCodedInput() {
      return CodedInputStream.newInstance(this);
   }

   protected int partialHash(int var1, int var2, int var3) {
      return hashCode(var1, this.bytes, this.getOffsetIntoBytes() + var2, var3);
   }

   protected int partialIsValidUtf8(int var1, int var2, int var3) {
      var2 += this.getOffsetIntoBytes();
      return Utf8.partialIsValidUtf8(var1, this.bytes, var2, var3 + var2);
   }

   protected int peekCachedHashCode() {
      return this.hash;
   }

   public int size() {
      return this.bytes.length;
   }

   public String toString(String var1) throws UnsupportedEncodingException {
      return new String(this.bytes, this.getOffsetIntoBytes(), this.size(), var1);
   }

   void writeToInternal(OutputStream var1, int var2, int var3) throws IOException {
      var1.write(this.bytes, this.getOffsetIntoBytes() + var2, var3);
   }

   private class LiteralByteIterator implements ByteString.ByteIterator {
      private final int limit;
      private int position;
      final LiteralByteString this$0;

      private LiteralByteIterator(LiteralByteString var1) {
         this.this$0 = var1;
         this.position = 0;
         this.limit = var1.size();
      }

      // $FF: synthetic method
      LiteralByteIterator(LiteralByteString var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         boolean var1;
         if (this.position < this.limit) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Byte next() {
         return this.nextByte();
      }

      public byte nextByte() {
         int var2;
         byte[] var3;
         try {
            var3 = this.this$0.bytes;
            var2 = this.position++;
         } catch (ArrayIndexOutOfBoundsException var4) {
            throw new NoSuchElementException(var4.getMessage());
         }

         byte var1 = var3[var2];
         return var1;
      }

      public void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
