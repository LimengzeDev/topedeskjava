package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;

final class CharSequenceReader extends Reader {
   private int mark;
   private int pos;
   private CharSequence seq;

   public CharSequenceReader(CharSequence var1) {
      this.seq = (CharSequence)Preconditions.checkNotNull(var1);
   }

   private void checkOpen() throws IOException {
      if (this.seq == null) {
         throw new IOException("reader closed");
      }
   }

   private boolean hasRemaining() {
      boolean var1;
      if (this.remaining() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private int remaining() {
      return this.seq.length() - this.pos;
   }

   public void close() throws IOException {
      synchronized(this){}

      try {
         this.seq = null;
      } finally {
         ;
      }

   }

   public void mark(int var1) throws IOException {
      synchronized(this){}
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      try {
         Preconditions.checkArgument(var2, "readAheadLimit (%s) may not be negative", var1);
         this.checkOpen();
         this.mark = this.pos;
      } finally {
         ;
      }

   }

   public boolean markSupported() {
      return true;
   }

   public int read() throws IOException {
      synchronized(this){}
      boolean var4 = false;

      int var1;
      try {
         var4 = true;
         this.checkOpen();
         if (this.hasRemaining()) {
            CharSequence var2 = this.seq;
            var1 = this.pos++;
            var1 = var2.charAt(var1);
            var4 = false;
            return var1;
         }

         var4 = false;
      } finally {
         if (var4) {
            ;
         }
      }

      var1 = -1;
      return var1;
   }

   public int read(CharBuffer var1) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label163: {
         boolean var5;
         boolean var10001;
         try {
            Preconditions.checkNotNull(var1);
            this.checkOpen();
            var5 = this.hasRemaining();
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label163;
         }

         if (!var5) {
            return -1;
         }

         int var3;
         try {
            var3 = Math.min(var1.remaining(), this.remaining());
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label163;
         }

         int var2 = 0;

         while(true) {
            if (var2 >= var3) {
               return var3;
            }

            try {
               CharSequence var6 = this.seq;
               int var4 = this.pos++;
               var1.put(var6.charAt(var4));
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break;
            }

            ++var2;
         }
      }

      Throwable var19 = var10000;
      throw var19;
   }

   public int read(char[] var1, int var2, int var3) throws IOException {
      synchronized(this){}

      Throwable var10000;
      label163: {
         boolean var6;
         boolean var10001;
         try {
            Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);
            this.checkOpen();
            var6 = this.hasRemaining();
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label163;
         }

         if (!var6) {
            return -1;
         }

         int var4;
         try {
            var4 = Math.min(var3, this.remaining());
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label163;
         }

         var3 = 0;

         while(true) {
            if (var3 >= var4) {
               return var4;
            }

            try {
               CharSequence var7 = this.seq;
               int var5 = this.pos++;
               var1[var2 + var3] = var7.charAt(var5);
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break;
            }

            ++var3;
         }
      }

      Throwable var20 = var10000;
      throw var20;
   }

   public boolean ready() throws IOException {
      synchronized(this){}

      try {
         this.checkOpen();
      } finally {
         ;
      }

      return true;
   }

   public void reset() throws IOException {
      synchronized(this){}

      try {
         this.checkOpen();
         this.pos = this.mark;
      } finally {
         ;
      }

   }

   public long skip(long var1) throws IOException {
      synchronized(this){}
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var7 = false;

      int var3;
      try {
         var7 = true;
         Preconditions.checkArgument(var4, "n (%s) may not be negative", var1);
         this.checkOpen();
         var3 = (int)Math.min((long)this.remaining(), var1);
         this.pos += var3;
         var7 = false;
      } finally {
         if (var7) {
            ;
         }
      }

      var1 = (long)var3;
      return var1;
   }
}
