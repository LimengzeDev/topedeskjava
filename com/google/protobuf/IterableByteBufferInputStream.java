package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

class IterableByteBufferInputStream extends InputStream {
   private long currentAddress;
   private byte[] currentArray;
   private int currentArrayOffset;
   private ByteBuffer currentByteBuffer;
   private int currentByteBufferPos;
   private int currentIndex;
   private int dataSize;
   private boolean hasArray;
   private Iterator<ByteBuffer> iterator;

   IterableByteBufferInputStream(Iterable<ByteBuffer> var1) {
      this.iterator = var1.iterator();
      this.dataSize = 0;

      for(Iterator var3 = var1.iterator(); var3.hasNext(); ++this.dataSize) {
         ByteBuffer var2 = (ByteBuffer)var3.next();
      }

      this.currentIndex = -1;
      if (!this.getNextByteBuffer()) {
         this.currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
         this.currentIndex = 0;
         this.currentByteBufferPos = 0;
         this.currentAddress = 0L;
      }

   }

   private boolean getNextByteBuffer() {
      ++this.currentIndex;
      if (!this.iterator.hasNext()) {
         return false;
      } else {
         ByteBuffer var1 = (ByteBuffer)this.iterator.next();
         this.currentByteBuffer = var1;
         this.currentByteBufferPos = var1.position();
         if (this.currentByteBuffer.hasArray()) {
            this.hasArray = true;
            this.currentArray = this.currentByteBuffer.array();
            this.currentArrayOffset = this.currentByteBuffer.arrayOffset();
         } else {
            this.hasArray = false;
            this.currentAddress = UnsafeUtil.addressOffset(this.currentByteBuffer);
            this.currentArray = null;
         }

         return true;
      }
   }

   private void updateCurrentByteBufferPos(int var1) {
      var1 += this.currentByteBufferPos;
      this.currentByteBufferPos = var1;
      if (var1 == this.currentByteBuffer.limit()) {
         this.getNextByteBuffer();
      }

   }

   public int read() throws IOException {
      if (this.currentIndex == this.dataSize) {
         return -1;
      } else {
         byte var1;
         if (this.hasArray) {
            var1 = this.currentArray[this.currentByteBufferPos + this.currentArrayOffset];
            this.updateCurrentByteBufferPos(1);
            return var1 & 255;
         } else {
            var1 = UnsafeUtil.getByte((long)this.currentByteBufferPos + this.currentAddress);
            this.updateCurrentByteBufferPos(1);
            return var1 & 255;
         }
      }
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      if (this.currentIndex == this.dataSize) {
         return -1;
      } else {
         int var4 = this.currentByteBuffer.limit();
         int var6 = this.currentByteBufferPos;
         int var5 = var4 - var6;
         var4 = var3;
         if (var3 > var5) {
            var4 = var5;
         }

         if (this.hasArray) {
            System.arraycopy(this.currentArray, var6 + this.currentArrayOffset, var1, var2, var4);
            this.updateCurrentByteBufferPos(var4);
         } else {
            var3 = this.currentByteBuffer.position();
            this.currentByteBuffer.position(this.currentByteBufferPos);
            this.currentByteBuffer.get(var1, var2, var4);
            this.currentByteBuffer.position(var3);
            this.updateCurrentByteBufferPos(var4);
         }

         return var4;
      }
   }
}
