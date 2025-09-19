package com.google.protobuf;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;

public abstract class ByteString implements Iterable<Byte>, Serializable {
   static final int CONCATENATE_BY_COPY_SIZE = 128;
   public static final ByteString EMPTY;
   static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
   static final int MIN_READ_FROM_CHUNK_SIZE = 256;
   private static final int UNSIGNED_BYTE_MASK = 255;
   private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
   private static final ByteArrayCopier byteArrayCopier;
   private int hash = 0;

   static {
      EMPTY = new LiteralByteString(Internal.EMPTY_BYTE_ARRAY);
      Object var0;
      if (Android.isOnAndroidDevice()) {
         var0 = new SystemByteArrayCopier();
      } else {
         var0 = new ArraysByteArrayCopier();
      }

      byteArrayCopier = (ByteArrayCopier)var0;
      UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new Comparator<ByteString>() {
         public int compare(ByteString var1, ByteString var2) {
            ByteIterator var4 = var1.iterator();
            ByteIterator var5 = var2.iterator();

            while(var4.hasNext() && var5.hasNext()) {
               int var3 = Integer.compare(ByteString.toInt(var4.nextByte()), ByteString.toInt(var5.nextByte()));
               if (var3 != 0) {
                  return var3;
               }
            }

            return Integer.compare(var1.size(), var2.size());
         }
      };
   }

   ByteString() {
   }

   private static ByteString balancedConcat(Iterator<ByteString> var0, int var1) {
      if (var1 >= 1) {
         ByteString var3;
         if (var1 == 1) {
            var3 = (ByteString)var0.next();
         } else {
            int var2 = var1 >>> 1;
            var3 = balancedConcat(var0, var2).concat(balancedConcat(var0, var1 - var2));
         }

         return var3;
      } else {
         throw new IllegalArgumentException(String.format("length (%s) must be >= 1", var1));
      }
   }

   static void checkIndex(int var0, int var1) {
      if ((var1 - (var0 + 1) | var0) < 0) {
         StringBuilder var2;
         if (var0 < 0) {
            var2 = new StringBuilder();
            var2.append("Index < 0: ");
            var2.append(var0);
            throw new ArrayIndexOutOfBoundsException(var2.toString());
         } else {
            var2 = new StringBuilder();
            var2.append("Index > length: ");
            var2.append(var0);
            var2.append(", ");
            var2.append(var1);
            throw new ArrayIndexOutOfBoundsException(var2.toString());
         }
      }
   }

   static int checkRange(int var0, int var1, int var2) {
      int var3 = var1 - var0;
      if ((var0 | var1 | var3 | var2 - var1) < 0) {
         StringBuilder var4;
         if (var0 >= 0) {
            if (var1 < var0) {
               var4 = new StringBuilder();
               var4.append("Beginning index larger than ending index: ");
               var4.append(var0);
               var4.append(", ");
               var4.append(var1);
               throw new IndexOutOfBoundsException(var4.toString());
            } else {
               var4 = new StringBuilder();
               var4.append("End index: ");
               var4.append(var1);
               var4.append(" >= ");
               var4.append(var2);
               throw new IndexOutOfBoundsException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("Beginning index: ");
            var4.append(var0);
            var4.append(" < 0");
            throw new IndexOutOfBoundsException(var4.toString());
         }
      } else {
         return var3;
      }
   }

   public static ByteString copyFrom(Iterable<ByteString> var0) {
      int var2;
      if (!(var0 instanceof Collection)) {
         int var1 = 0;
         Iterator var3 = var0.iterator();

         while(true) {
            var2 = var1;
            if (!var3.hasNext()) {
               break;
            }

            var3.next();
            ++var1;
         }
      } else {
         var2 = ((Collection)var0).size();
      }

      return var2 == 0 ? EMPTY : balancedConcat(var0.iterator(), var2);
   }

   public static ByteString copyFrom(String var0, String var1) throws UnsupportedEncodingException {
      return new LiteralByteString(var0.getBytes(var1));
   }

   public static ByteString copyFrom(String var0, Charset var1) {
      return new LiteralByteString(var0.getBytes(var1));
   }

   public static ByteString copyFrom(ByteBuffer var0) {
      return copyFrom(var0, var0.remaining());
   }

   public static ByteString copyFrom(ByteBuffer var0, int var1) {
      checkRange(0, var1, var0.remaining());
      byte[] var2 = new byte[var1];
      var0.get(var2);
      return new LiteralByteString(var2);
   }

   public static ByteString copyFrom(byte[] var0) {
      return copyFrom(var0, 0, var0.length);
   }

   public static ByteString copyFrom(byte[] var0, int var1, int var2) {
      checkRange(var1, var1 + var2, var0.length);
      return new LiteralByteString(byteArrayCopier.copyFrom(var0, var1, var2));
   }

   public static ByteString copyFromUtf8(String var0) {
      return new LiteralByteString(var0.getBytes(Internal.UTF_8));
   }

   static CodedBuilder newCodedBuilder(int var0) {
      return new CodedBuilder(var0);
   }

   public static Output newOutput() {
      return new Output(128);
   }

   public static Output newOutput(int var0) {
      return new Output(var0);
   }

   private static ByteString readChunk(InputStream var0, int var1) throws IOException {
      byte[] var4 = new byte[var1];

      int var2;
      int var3;
      for(var2 = 0; var2 < var1; var2 += var3) {
         var3 = var0.read(var4, var2, var1 - var2);
         if (var3 == -1) {
            break;
         }
      }

      return var2 == 0 ? null : copyFrom(var4, 0, var2);
   }

   public static ByteString readFrom(InputStream var0) throws IOException {
      return readFrom(var0, 256, 8192);
   }

   public static ByteString readFrom(InputStream var0, int var1) throws IOException {
      return readFrom(var0, var1, var1);
   }

   public static ByteString readFrom(InputStream var0, int var1, int var2) throws IOException {
      ArrayList var4 = new ArrayList();

      while(true) {
         ByteString var3 = readChunk(var0, var1);
         if (var3 == null) {
            return copyFrom((Iterable)var4);
         }

         var4.add(var3);
         var1 = Math.min(var1 * 2, var2);
      }
   }

   private static int toInt(byte var0) {
      return var0 & 255;
   }

   private String truncateAndEscapeForDisplay() {
      String var1;
      if (this.size() <= 50) {
         var1 = TextFormatEscaper.escapeBytes(this);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(TextFormatEscaper.escapeBytes(this.substring(0, 47)));
         var2.append("...");
         var1 = var2.toString();
      }

      return var1;
   }

   public static Comparator<ByteString> unsignedLexicographicalComparator() {
      return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
   }

   static ByteString wrap(ByteBuffer var0) {
      if (var0.hasArray()) {
         int var1 = var0.arrayOffset();
         return wrap(var0.array(), var1 + var0.position(), var0.remaining());
      } else {
         return new NioByteString(var0);
      }
   }

   static ByteString wrap(byte[] var0) {
      return new LiteralByteString(var0);
   }

   static ByteString wrap(byte[] var0, int var1, int var2) {
      return new BoundedByteString(var0, var1, var2);
   }

   public abstract ByteBuffer asReadOnlyByteBuffer();

   public abstract List<ByteBuffer> asReadOnlyByteBufferList();

   public abstract byte byteAt(int var1);

   public final ByteString concat(ByteString var1) {
      if (Integer.MAX_VALUE - this.size() >= var1.size()) {
         return RopeByteString.concatenate(this, var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("ByteString would be too long: ");
         var2.append(this.size());
         var2.append("+");
         var2.append(var1.size());
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public abstract void copyTo(ByteBuffer var1);

   public void copyTo(byte[] var1, int var2) {
      this.copyTo(var1, 0, var2, this.size());
   }

   @Deprecated
   public final void copyTo(byte[] var1, int var2, int var3, int var4) {
      checkRange(var2, var2 + var4, this.size());
      checkRange(var3, var3 + var4, var1.length);
      if (var4 > 0) {
         this.copyToInternal(var1, var2, var3, var4);
      }

   }

   protected abstract void copyToInternal(byte[] var1, int var2, int var3, int var4);

   public final boolean endsWith(ByteString var1) {
      boolean var2;
      if (this.size() >= var1.size() && this.substring(this.size() - var1.size()).equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public abstract boolean equals(Object var1);

   protected abstract int getTreeDepth();

   public final int hashCode() {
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

   abstract byte internalByteAt(int var1);

   protected abstract boolean isBalanced();

   public final boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public abstract boolean isValidUtf8();

   public ByteIterator iterator() {
      return new AbstractByteIterator(this) {
         private final int limit;
         private int position;
         final ByteString this$0;

         {
            this.this$0 = var1;
            this.position = 0;
            this.limit = var1.size();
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

         public byte nextByte() {
            int var1 = this.position;
            if (var1 < this.limit) {
               this.position = var1 + 1;
               return this.this$0.internalByteAt(var1);
            } else {
               throw new NoSuchElementException();
            }
         }
      };
   }

   public abstract CodedInputStream newCodedInput();

   public abstract InputStream newInput();

   protected abstract int partialHash(int var1, int var2, int var3);

   protected abstract int partialIsValidUtf8(int var1, int var2, int var3);

   protected final int peekCachedHashCode() {
      return this.hash;
   }

   public abstract int size();

   public final boolean startsWith(ByteString var1) {
      int var2 = this.size();
      int var3 = var1.size();
      boolean var5 = false;
      boolean var4 = var5;
      if (var2 >= var3) {
         var4 = var5;
         if (this.substring(0, var1.size()).equals(var1)) {
            var4 = true;
         }
      }

      return var4;
   }

   public final ByteString substring(int var1) {
      return this.substring(var1, this.size());
   }

   public abstract ByteString substring(int var1, int var2);

   public final byte[] toByteArray() {
      int var1 = this.size();
      if (var1 == 0) {
         return Internal.EMPTY_BYTE_ARRAY;
      } else {
         byte[] var2 = new byte[var1];
         this.copyToInternal(var2, 0, 0, var1);
         return var2;
      }
   }

   public final String toString() {
      return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), this.size(), this.truncateAndEscapeForDisplay());
   }

   public final String toString(String var1) throws UnsupportedEncodingException {
      try {
         String var2 = this.toString(Charset.forName(var1));
         return var2;
      } catch (UnsupportedCharsetException var3) {
         UnsupportedEncodingException var4 = new UnsupportedEncodingException(var1);
         var4.initCause(var3);
         throw var4;
      }
   }

   public final String toString(Charset var1) {
      String var2;
      if (this.size() == 0) {
         var2 = "";
      } else {
         var2 = this.toStringInternal(var1);
      }

      return var2;
   }

   protected abstract String toStringInternal(Charset var1);

   public final String toStringUtf8() {
      return this.toString(Internal.UTF_8);
   }

   abstract void writeTo(ByteOutput var1) throws IOException;

   public abstract void writeTo(OutputStream var1) throws IOException;

   final void writeTo(OutputStream var1, int var2, int var3) throws IOException {
      checkRange(var2, var2 + var3, this.size());
      if (var3 > 0) {
         this.writeToInternal(var1, var2, var3);
      }

   }

   abstract void writeToInternal(OutputStream var1, int var2, int var3) throws IOException;

   abstract void writeToReverse(ByteOutput var1) throws IOException;

   abstract static class AbstractByteIterator implements ByteIterator {
      public final Byte next() {
         return this.nextByte();
      }

      public final void remove() {
         throw new UnsupportedOperationException();
      }
   }

   private static final class ArraysByteArrayCopier implements ByteArrayCopier {
      private ArraysByteArrayCopier() {
      }

      // $FF: synthetic method
      ArraysByteArrayCopier(Object var1) {
         this();
      }

      public byte[] copyFrom(byte[] var1, int var2, int var3) {
         return Arrays.copyOfRange(var1, var2, var3 + var2);
      }
   }

   private static final class BoundedByteString extends LiteralByteString {
      private static final long serialVersionUID = 1L;
      private final int bytesLength;
      private final int bytesOffset;

      BoundedByteString(byte[] var1, int var2, int var3) {
         super(var1);
         checkRange(var2, var2 + var3, var1.length);
         this.bytesOffset = var2;
         this.bytesLength = var3;
      }

      private void readObject(ObjectInputStream var1) throws IOException {
         throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
      }

      public byte byteAt(int var1) {
         checkIndex(var1, this.size());
         return this.bytes[this.bytesOffset + var1];
      }

      protected void copyToInternal(byte[] var1, int var2, int var3, int var4) {
         System.arraycopy(this.bytes, this.getOffsetIntoBytes() + var2, var1, var3, var4);
      }

      protected int getOffsetIntoBytes() {
         return this.bytesOffset;
      }

      byte internalByteAt(int var1) {
         return this.bytes[this.bytesOffset + var1];
      }

      public int size() {
         return this.bytesLength;
      }

      Object writeReplace() {
         return ByteString.wrap(this.toByteArray());
      }
   }

   private interface ByteArrayCopier {
      byte[] copyFrom(byte[] var1, int var2, int var3);
   }

   public interface ByteIterator extends Iterator<Byte> {
      byte nextByte();
   }

   static final class CodedBuilder {
      private final byte[] buffer;
      private final CodedOutputStream output;

      private CodedBuilder(int var1) {
         byte[] var2 = new byte[var1];
         this.buffer = var2;
         this.output = CodedOutputStream.newInstance(var2);
      }

      // $FF: synthetic method
      CodedBuilder(int var1, Object var2) {
         this(var1);
      }

      public ByteString build() {
         this.output.checkNoSpaceLeft();
         return new LiteralByteString(this.buffer);
      }

      public CodedOutputStream getCodedOutput() {
         return this.output;
      }
   }

   abstract static class LeafByteString extends ByteString {
      abstract boolean equalsRange(ByteString var1, int var2, int var3);

      protected final int getTreeDepth() {
         return 0;
      }

      protected final boolean isBalanced() {
         return true;
      }

      void writeToReverse(ByteOutput var1) throws IOException {
         this.writeTo(var1);
      }
   }

   private static class LiteralByteString extends LeafByteString {
      private static final long serialVersionUID = 1L;
      protected final byte[] bytes;

      LiteralByteString(byte[] var1) {
         Objects.requireNonNull(var1);
         this.bytes = var1;
      }

      public final ByteBuffer asReadOnlyByteBuffer() {
         return ByteBuffer.wrap(this.bytes, this.getOffsetIntoBytes(), this.size()).asReadOnlyBuffer();
      }

      public final List<ByteBuffer> asReadOnlyByteBufferList() {
         return Collections.singletonList(this.asReadOnlyByteBuffer());
      }

      public byte byteAt(int var1) {
         return this.bytes[var1];
      }

      public final void copyTo(ByteBuffer var1) {
         var1.put(this.bytes, this.getOffsetIntoBytes(), this.size());
      }

      protected void copyToInternal(byte[] var1, int var2, int var3, int var4) {
         System.arraycopy(this.bytes, var2, var1, var3, var4);
      }

      public final boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof ByteString)) {
            return false;
         } else if (this.size() != ((ByteString)var1).size()) {
            return false;
         } else if (this.size() == 0) {
            return true;
         } else if (var1 instanceof LiteralByteString) {
            LiteralByteString var4 = (LiteralByteString)var1;
            int var2 = this.peekCachedHashCode();
            int var3 = var4.peekCachedHashCode();
            return var2 != 0 && var3 != 0 && var2 != var3 ? false : this.equalsRange(var4, 0, this.size());
         } else {
            return var1.equals(this);
         }
      }

      final boolean equalsRange(ByteString var1, int var2, int var3) {
         if (var3 <= var1.size()) {
            int var4 = var2 + var3;
            if (var4 <= var1.size()) {
               if (var1 instanceof LiteralByteString) {
                  LiteralByteString var9 = (LiteralByteString)var1;
                  byte[] var10 = this.bytes;
                  byte[] var7 = var9.bytes;
                  int var5 = this.getOffsetIntoBytes();
                  var4 = this.getOffsetIntoBytes();

                  for(var2 += var9.getOffsetIntoBytes(); var4 < var5 + var3; ++var2) {
                     if (var10[var4] != var7[var2]) {
                        return false;
                     }

                     ++var4;
                  }

                  return true;
               } else {
                  return var1.substring(var2, var4).equals(this.substring(0, var3));
               }
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("Ran off end of other: ");
               var6.append(var2);
               var6.append(", ");
               var6.append(var3);
               var6.append(", ");
               var6.append(var1.size());
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("Length too large: ");
            var8.append(var3);
            var8.append(this.size());
            throw new IllegalArgumentException(var8.toString());
         }
      }

      protected int getOffsetIntoBytes() {
         return 0;
      }

      byte internalByteAt(int var1) {
         return this.bytes[var1];
      }

      public final boolean isValidUtf8() {
         int var1 = this.getOffsetIntoBytes();
         return Utf8.isValidUtf8(this.bytes, var1, this.size() + var1);
      }

      public final CodedInputStream newCodedInput() {
         return CodedInputStream.newInstance(this.bytes, this.getOffsetIntoBytes(), this.size(), true);
      }

      public final InputStream newInput() {
         return new ByteArrayInputStream(this.bytes, this.getOffsetIntoBytes(), this.size());
      }

      protected final int partialHash(int var1, int var2, int var3) {
         return Internal.partialHash(var1, this.bytes, this.getOffsetIntoBytes() + var2, var3);
      }

      protected final int partialIsValidUtf8(int var1, int var2, int var3) {
         var2 += this.getOffsetIntoBytes();
         return Utf8.partialIsValidUtf8(var1, this.bytes, var2, var3 + var2);
      }

      public int size() {
         return this.bytes.length;
      }

      public final ByteString substring(int var1, int var2) {
         var2 = checkRange(var1, var2, this.size());
         return (ByteString)(var2 == 0 ? ByteString.EMPTY : new BoundedByteString(this.bytes, this.getOffsetIntoBytes() + var1, var2));
      }

      protected final String toStringInternal(Charset var1) {
         return new String(this.bytes, this.getOffsetIntoBytes(), this.size(), var1);
      }

      final void writeTo(ByteOutput var1) throws IOException {
         var1.writeLazy(this.bytes, this.getOffsetIntoBytes(), this.size());
      }

      public final void writeTo(OutputStream var1) throws IOException {
         var1.write(this.toByteArray());
      }

      final void writeToInternal(OutputStream var1, int var2, int var3) throws IOException {
         var1.write(this.bytes, this.getOffsetIntoBytes() + var2, var3);
      }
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

      public void reset() {
         synchronized(this){}

         try {
            this.flushedBuffers.clear();
            this.flushedBuffersTotalBytes = 0;
            this.bufferPos = 0;
         } finally {
            ;
         }

      }

      public int size() {
         synchronized(this){}

         int var1;
         int var2;
         try {
            var1 = this.flushedBuffersTotalBytes;
            var2 = this.bufferPos;
         } finally {
            ;
         }

         return var1 + var2;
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

      public void writeTo(OutputStream param1) throws IOException {
         // $FF: Couldn't be decompiled
      }
   }

   private static final class SystemByteArrayCopier implements ByteArrayCopier {
      private SystemByteArrayCopier() {
      }

      // $FF: synthetic method
      SystemByteArrayCopier(Object var1) {
         this();
      }

      public byte[] copyFrom(byte[] var1, int var2, int var3) {
         byte[] var4 = new byte[var3];
         System.arraycopy(var1, var2, var4, 0, var3);
         return var4;
      }
   }
}
