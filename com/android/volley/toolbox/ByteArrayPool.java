package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ByteArrayPool {
   protected static final Comparator<byte[]> BUF_COMPARATOR = new Comparator<byte[]>() {
      public int compare(byte[] var1, byte[] var2) {
         return var1.length - var2.length;
      }
   };
   private final List<byte[]> mBuffersByLastUse = new ArrayList();
   private final List<byte[]> mBuffersBySize = new ArrayList(64);
   private int mCurrentSize = 0;
   private final int mSizeLimit;

   public ByteArrayPool(int var1) {
      this.mSizeLimit = var1;
   }

   private void trim() {
      synchronized(this){}

      while(true) {
         boolean var3 = false;

         try {
            var3 = true;
            if (this.mCurrentSize <= this.mSizeLimit) {
               var3 = false;
               return;
            }

            byte[] var1 = (byte[])this.mBuffersByLastUse.remove(0);
            this.mBuffersBySize.remove(var1);
            this.mCurrentSize -= var1.length;
            var3 = false;
         } finally {
            if (var3) {
               ;
            }
         }
      }
   }

   public byte[] getBuf(int var1) {
      synchronized(this){}
      int var2 = 0;

      while(true) {
         boolean var5 = false;

         label59: {
            byte[] var3;
            try {
               var5 = true;
               if (var2 < this.mBuffersBySize.size()) {
                  var3 = (byte[])this.mBuffersBySize.get(var2);
                  if (var3.length >= var1) {
                     this.mCurrentSize -= var3.length;
                     this.mBuffersBySize.remove(var2);
                     this.mBuffersByLastUse.remove(var3);
                     var5 = false;
                     return var3;
                  }

                  var5 = false;
                  break label59;
               }

               var3 = new byte[var1];
               var5 = false;
            } finally {
               if (var5) {
                  ;
               }
            }

            return var3;
         }

         ++var2;
      }
   }

   public void returnBuf(byte[] var1) {
      synchronized(this){}
      if (var1 != null) {
         Throwable var10000;
         label152: {
            boolean var10001;
            try {
               if (var1.length > this.mSizeLimit) {
                  return;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label152;
            }

            int var3;
            try {
               this.mBuffersByLastUse.add(var1);
               var3 = Collections.binarySearch(this.mBuffersBySize, var1, BUF_COMPARATOR);
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label152;
            }

            int var2 = var3;
            if (var3 < 0) {
               var2 = -var3 - 1;
            }

            try {
               this.mBuffersBySize.add(var2, var1);
               this.mCurrentSize += var1.length;
               this.trim();
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label152;
            }

            return;
         }

         Throwable var16 = var10000;
         throw var16;
      }
   }
}
