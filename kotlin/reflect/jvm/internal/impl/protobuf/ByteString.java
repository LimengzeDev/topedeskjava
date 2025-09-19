package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public abstract class ByteString implements Iterable<Byte> {
   static final boolean $assertionsDisabled = false;
   public static final ByteString EMPTY = new LiteralByteString(new byte[0]);

   ByteString() {
   }

   private static ByteString balancedConcat(Iterator<ByteString> var0, int var1) {
      ByteString var3;
      if (var1 == 1) {
         var3 = (ByteString)var0.next();
      } else {
         int var2 = var1 >>> 1;
         var3 = balancedConcat(var0, var2).concat(balancedConcat(var0, var1 - var2));
      }

      return var3;
   }

   public static ByteString copyFrom(Iterable<ByteString> var0) {
      Object var3;
      if (!(var0 instanceof Collection)) {
         ArrayList var1 = new ArrayList();
         Iterator var2 = var0.iterator();

         while(true) {
            var3 = var1;
            if (!var2.hasNext()) {
               break;
            }

            var1.add((ByteString)var2.next());
         }
      } else {
         var3 = (Collection)var0;
      }

      ByteString var4;
      if (((Collection)var3).isEmpty()) {
         var4 = EMPTY;
      } else {
         var4 = balancedConcat(((Collection)var3).iterator(), ((Collection)var3).size());
      }

      return var4;
   }

   public static ByteString copyFrom(byte[] var0) {
      return copyFrom(var0, 0, var0.length);
   }

   public static ByteString copyFrom(byte[] var0, int var1, int var2) {
      byte[] var3 = new byte[var2];
      System.arraycopy(var0, var1, var3, 0, var2);
      return new LiteralByteString(var3);
   }

   public static ByteString copyFromUtf8(String var0) {
      try {
         LiteralByteString var2 = new LiteralByteString(var0.getBytes("UTF-8"));
         return var2;
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException("UTF-8 not supported?", var1);
      }
   }

   public static Output newOutput() {
      return new Output(128);
   }

   public ByteString concat(ByteString var1) {
      int var2 = this.size();
      int var3 = var1.size();
      if ((long)var2 + (long)var3 < 2147483647L) {
         return RopeByteString.concatenate(this, var1);
      } else {
         StringBuilder var4 = new StringBuilder(53);
         var4.append("ByteString would be too long: ");
         var4.append(var2);
         var4.append("+");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void copyTo(byte[] var1, int var2, int var3, int var4) {
      StringBuilder var6;
      if (var2 >= 0) {
         if (var3 >= 0) {
            if (var4 >= 0) {
               int var5 = var2 + var4;
               if (var5 <= this.size()) {
                  var5 = var3 + var4;
                  if (var5 <= var1.length) {
                     if (var4 > 0) {
                        this.copyToInternal(var1, var2, var3, var4);
                     }

                  } else {
                     var6 = new StringBuilder(34);
                     var6.append("Target end offset < 0: ");
                     var6.append(var5);
                     throw new IndexOutOfBoundsException(var6.toString());
                  }
               } else {
                  var6 = new StringBuilder(34);
                  var6.append("Source end offset < 0: ");
                  var6.append(var5);
                  throw new IndexOutOfBoundsException(var6.toString());
               }
            } else {
               var6 = new StringBuilder(23);
               var6.append("Length < 0: ");
               var6.append(var4);
               throw new IndexOutOfBoundsException(var6.toString());
            }
         } else {
            var6 = new StringBuilder(30);
            var6.append("Target offset < 0: ");
            var6.append(var3);
            throw new IndexOutOfBoundsException(var6.toString());
         }
      } else {
         var6 = new StringBuilder(30);
         var6.append("Source offset < 0: ");
         var6.append(var2);
         throw new IndexOutOfBoundsException(var6.toString());
      }
   }

   protected abstract void copyToInternal(byte[] var1, int var2, int var3, int var4);

   protected abstract int getTreeDepth();

   protected abstract boolean isBalanced();

   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public abstract boolean isValidUtf8();

   public abstract ByteIterator iterator();

   public abstract CodedInputStream newCodedInput();

   protected abstract int partialHash(int var1, int var2, int var3);

   protected abstract int partialIsValidUtf8(int var1, int var2, int var3);

   protected abstract int peekCachedHashCode();

   public abstract int size();

   public byte[] toByteArray() {
      int var1 = this.size();
      if (var1 == 0) {
         return Internal.EMPTY_BYTE_ARRAY;
      } else {
         byte[] var2 = new byte[var1];
         this.copyToInternal(var2, 0, 0, var1);
         return var2;
      }
   }

   public String toString() {
      return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
   }

   public abstract String toString(String var1) throws UnsupportedEncodingException;

   public String toStringUtf8() {
      try {
         String var1 = this.toString("UTF-8");
         return var1;
      } catch (UnsupportedEncodingException var2) {
         throw new RuntimeException("UTF-8 not supported?", var2);
      }
   }

   void writeTo(OutputStream var1, int var2, int var3) throws IOException {
      StringBuilder var5;
      if (var2 >= 0) {
         if (var3 >= 0) {
            int var4 = var2 + var3;
            if (var4 <= this.size()) {
               if (var3 > 0) {
                  this.writeToInternal(var1, var2, var3);
               }

            } else {
               var5 = new StringBuilder(39);
               var5.append("Source end offset exceeded: ");
               var5.append(var4);
               throw new IndexOutOfBoundsException(var5.toString());
            }
         } else {
            var5 = new StringBuilder(23);
            var5.append("Length < 0: ");
            var5.append(var3);
            throw new IndexOutOfBoundsException(var5.toString());
         }
      } else {
         var5 = new StringBuilder(30);
         var5.append("Source offset < 0: ");
         var5.append(var2);
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   abstract void writeToInternal(OutputStream var1, int var2, int var3) throws IOException;

   public interface ByteIterator extends Iterator<Byte> {
      byte nextByte();
   }

   public static final class Output extends OutputStream {
      private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
      private byte[] buffer;
      private int bufferPos;
      private final ArrayList<ByteString> flushedBuffers;
      private int flushedBuffersTotalBytes;
      private final int initialCapacity;

      Output(int var1) {
         if (var1 >= 0) {
            this.initialCapacity = var1;
            this.flushedBuffers = new ArrayList();
            this.buffer = new byte[var1];
         } else {
            throw new IllegalArgumentException("Buffer size < 0");
         }
      }

      private byte[] copyArray(byte[] var1, int var2) {
         byte[] var3 = new byte[var2];
         System.arraycopy(var1, 0, var3, 0, Math.min(var1.length, var2));
         return var3;
      }

      private void flushFullBuffer(int var1) {
         this.flushedBuffers.add(new LiteralByteString(this.buffer));
         int var2 = this.flushedBuffersTotalBytes + this.buffer.length;
         this.flushedBuffersTotalBytes = var2;
         this.buffer = new byte[Math.max(this.initialCapacity, Math.max(var1, var2 >>> 1))];
         this.bufferPos = 0;
      }

      private void flushLastBuffer() {
         int var1 = this.bufferPos;
         byte[] var2 = this.buffer;
         if (var1 < var2.length) {
            if (var1 > 0) {
               var2 = this.copyArray(var2, var1);
               this.flushedBuffers.add(new LiteralByteString(var2));
            }
         } else {
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            this.buffer = EMPTY_BYTE_ARRAY;
         }

         this.flushedBuffersTotalBytes += this.bufferPos;
         this.bufferPos = 0;
      }

      public int size() {
         synchronized(this){}

         int var1;
         int var2;
         try {
            var2 = this.flushedBuffersTotalBytes;
            var1 = this.bufferPos;
         } finally {
            ;
         }

         return var2 + var1;
      }

      public ByteString toByteString() {
         synchronized(this){}

         ByteString var1;
         try {
            this.flushLastBuffer();
            var1 = ByteString.copyFrom((Iterable)this.flushedBuffers);
         } finally {
            ;
         }

         return var1;
      }

      public String toString() {
         return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
      }

      public void write(int var1) {
         synchronized(this){}
         boolean var5 = false;

         int var2;
         byte[] var3;
         try {
            var5 = true;
            if (this.bufferPos == this.buffer.length) {
               this.flushFullBuffer(1);
            }

            var3 = this.buffer;
            var2 = this.bufferPos++;
            var5 = false;
         } finally {
            if (var5) {
               ;
            }
         }

         var3[var2] = (byte)var1;
      }

      public void write(byte[] var1, int var2, int var3) {
         synchronized(this){}

         Throwable var10000;
         label180: {
            int var4;
            int var5;
            byte[] var6;
            boolean var10001;
            try {
               var6 = this.buffer;
               var4 = var6.length;
               var5 = this.bufferPos;
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label180;
            }

            if (var3 <= var4 - var5) {
               try {
                  System.arraycopy(var1, var2, var6, var5, var3);
                  this.bufferPos += var3;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label180;
               }
            } else {
               try {
                  var4 = var6.length - var5;
                  System.arraycopy(var1, var2, var6, var5, var4);
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label180;
               }

               var3 -= var4;

               try {
                  this.flushFullBuffer(var3);
                  System.arraycopy(var1, var2 + var4, this.buffer, 0, var3);
                  this.bufferPos = var3;
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label180;
               }
            }

            return;
         }

         Throwable var27 = var10000;
         throw var27;
      }
   }
}
