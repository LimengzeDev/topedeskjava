package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class CodedOutputStream extends ByteOutput {
   public static final int DEFAULT_BUFFER_SIZE = 4096;
   private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = UnsafeUtil.hasUnsafeArrayOperations();
   @Deprecated
   public static final int LITTLE_ENDIAN_32_SIZE = 4;
   private static final Logger logger = Logger.getLogger(CodedOutputStream.class.getName());
   private boolean serializationDeterministic;
   CodedOutputStreamWriter wrapper;

   private CodedOutputStream() {
   }

   // $FF: synthetic method
   CodedOutputStream(Object var1) {
      this();
   }

   public static int computeBoolSize(int var0, boolean var1) {
      return computeTagSize(var0) + computeBoolSizeNoTag(var1);
   }

   public static int computeBoolSizeNoTag(boolean var0) {
      return 1;
   }

   public static int computeByteArraySize(int var0, byte[] var1) {
      return computeTagSize(var0) + computeByteArraySizeNoTag(var1);
   }

   public static int computeByteArraySizeNoTag(byte[] var0) {
      return computeLengthDelimitedFieldSize(var0.length);
   }

   public static int computeByteBufferSize(int var0, ByteBuffer var1) {
      return computeTagSize(var0) + computeByteBufferSizeNoTag(var1);
   }

   public static int computeByteBufferSizeNoTag(ByteBuffer var0) {
      return computeLengthDelimitedFieldSize(var0.capacity());
   }

   public static int computeBytesSize(int var0, ByteString var1) {
      return computeTagSize(var0) + computeBytesSizeNoTag(var1);
   }

   public static int computeBytesSizeNoTag(ByteString var0) {
      return computeLengthDelimitedFieldSize(var0.size());
   }

   public static int computeDoubleSize(int var0, double var1) {
      return computeTagSize(var0) + computeDoubleSizeNoTag(var1);
   }

   public static int computeDoubleSizeNoTag(double var0) {
      return 8;
   }

   public static int computeEnumSize(int var0, int var1) {
      return computeTagSize(var0) + computeEnumSizeNoTag(var1);
   }

   public static int computeEnumSizeNoTag(int var0) {
      return computeInt32SizeNoTag(var0);
   }

   public static int computeFixed32Size(int var0, int var1) {
      return computeTagSize(var0) + computeFixed32SizeNoTag(var1);
   }

   public static int computeFixed32SizeNoTag(int var0) {
      return 4;
   }

   public static int computeFixed64Size(int var0, long var1) {
      return computeTagSize(var0) + computeFixed64SizeNoTag(var1);
   }

   public static int computeFixed64SizeNoTag(long var0) {
      return 8;
   }

   public static int computeFloatSize(int var0, float var1) {
      return computeTagSize(var0) + computeFloatSizeNoTag(var1);
   }

   public static int computeFloatSizeNoTag(float var0) {
      return 4;
   }

   @Deprecated
   public static int computeGroupSize(int var0, MessageLite var1) {
      return computeTagSize(var0) * 2 + computeGroupSizeNoTag(var1);
   }

   @Deprecated
   static int computeGroupSize(int var0, MessageLite var1, Schema var2) {
      return computeTagSize(var0) * 2 + computeGroupSizeNoTag(var1, var2);
   }

   @Deprecated
   public static int computeGroupSizeNoTag(MessageLite var0) {
      return var0.getSerializedSize();
   }

   @Deprecated
   static int computeGroupSizeNoTag(MessageLite var0, Schema var1) {
      return ((AbstractMessageLite)var0).getSerializedSize(var1);
   }

   public static int computeInt32Size(int var0, int var1) {
      return computeTagSize(var0) + computeInt32SizeNoTag(var1);
   }

   public static int computeInt32SizeNoTag(int var0) {
      return var0 >= 0 ? computeUInt32SizeNoTag(var0) : 10;
   }

   public static int computeInt64Size(int var0, long var1) {
      return computeTagSize(var0) + computeInt64SizeNoTag(var1);
   }

   public static int computeInt64SizeNoTag(long var0) {
      return computeUInt64SizeNoTag(var0);
   }

   public static int computeLazyFieldMessageSetExtensionSize(int var0, LazyFieldLite var1) {
      return computeTagSize(1) * 2 + computeUInt32Size(2, var0) + computeLazyFieldSize(3, var1);
   }

   public static int computeLazyFieldSize(int var0, LazyFieldLite var1) {
      return computeTagSize(var0) + computeLazyFieldSizeNoTag(var1);
   }

   public static int computeLazyFieldSizeNoTag(LazyFieldLite var0) {
      return computeLengthDelimitedFieldSize(var0.getSerializedSize());
   }

   static int computeLengthDelimitedFieldSize(int var0) {
      return computeUInt32SizeNoTag(var0) + var0;
   }

   public static int computeMessageSetExtensionSize(int var0, MessageLite var1) {
      return computeTagSize(1) * 2 + computeUInt32Size(2, var0) + computeMessageSize(3, var1);
   }

   public static int computeMessageSize(int var0, MessageLite var1) {
      return computeTagSize(var0) + computeMessageSizeNoTag(var1);
   }

   static int computeMessageSize(int var0, MessageLite var1, Schema var2) {
      return computeTagSize(var0) + computeMessageSizeNoTag(var1, var2);
   }

   public static int computeMessageSizeNoTag(MessageLite var0) {
      return computeLengthDelimitedFieldSize(var0.getSerializedSize());
   }

   static int computeMessageSizeNoTag(MessageLite var0, Schema var1) {
      return computeLengthDelimitedFieldSize(((AbstractMessageLite)var0).getSerializedSize(var1));
   }

   static int computePreferredBufferSize(int var0) {
      return var0 > 4096 ? 4096 : var0;
   }

   public static int computeRawMessageSetExtensionSize(int var0, ByteString var1) {
      return computeTagSize(1) * 2 + computeUInt32Size(2, var0) + computeBytesSize(3, var1);
   }

   @Deprecated
   public static int computeRawVarint32Size(int var0) {
      return computeUInt32SizeNoTag(var0);
   }

   @Deprecated
   public static int computeRawVarint64Size(long var0) {
      return computeUInt64SizeNoTag(var0);
   }

   public static int computeSFixed32Size(int var0, int var1) {
      return computeTagSize(var0) + computeSFixed32SizeNoTag(var1);
   }

   public static int computeSFixed32SizeNoTag(int var0) {
      return 4;
   }

   public static int computeSFixed64Size(int var0, long var1) {
      return computeTagSize(var0) + computeSFixed64SizeNoTag(var1);
   }

   public static int computeSFixed64SizeNoTag(long var0) {
      return 8;
   }

   public static int computeSInt32Size(int var0, int var1) {
      return computeTagSize(var0) + computeSInt32SizeNoTag(var1);
   }

   public static int computeSInt32SizeNoTag(int var0) {
      return computeUInt32SizeNoTag(encodeZigZag32(var0));
   }

   public static int computeSInt64Size(int var0, long var1) {
      return computeTagSize(var0) + computeSInt64SizeNoTag(var1);
   }

   public static int computeSInt64SizeNoTag(long var0) {
      return computeUInt64SizeNoTag(encodeZigZag64(var0));
   }

   public static int computeStringSize(int var0, String var1) {
      return computeTagSize(var0) + computeStringSizeNoTag(var1);
   }

   public static int computeStringSizeNoTag(String var0) {
      int var1;
      try {
         var1 = Utf8.encodedLength(var0);
      } catch (Utf8.UnpairedSurrogateException var3) {
         var1 = var0.getBytes(Internal.UTF_8).length;
      }

      return computeLengthDelimitedFieldSize(var1);
   }

   public static int computeTagSize(int var0) {
      return computeUInt32SizeNoTag(WireFormat.makeTag(var0, 0));
   }

   public static int computeUInt32Size(int var0, int var1) {
      return computeTagSize(var0) + computeUInt32SizeNoTag(var1);
   }

   public static int computeUInt32SizeNoTag(int var0) {
      if ((var0 & -128) == 0) {
         return 1;
      } else if ((var0 & -16384) == 0) {
         return 2;
      } else if ((-2097152 & var0) == 0) {
         return 3;
      } else {
         return (var0 & -268435456) == 0 ? 4 : 5;
      }
   }

   public static int computeUInt64Size(int var0, long var1) {
      return computeTagSize(var0) + computeUInt64SizeNoTag(var1);
   }

   public static int computeUInt64SizeNoTag(long var0) {
      if ((-128L & var0) == 0L) {
         return 1;
      } else if (var0 < 0L) {
         return 10;
      } else {
         int var3;
         if ((-34359738368L & var0) != 0L) {
            var3 = 6;
            var0 >>>= 28;
         } else {
            var3 = 2;
         }

         int var2 = var3;
         long var4 = var0;
         if ((-2097152L & var0) != 0L) {
            var2 = var3 + 2;
            var4 = var0 >>> 14;
         }

         var3 = var2;
         if ((var4 & -16384L) != 0L) {
            var3 = var2 + 1;
         }

         return var3;
      }
   }

   public static int encodeZigZag32(int var0) {
      return var0 >> 31 ^ var0 << 1;
   }

   public static long encodeZigZag64(long var0) {
      return var0 >> 63 ^ var0 << 1;
   }

   static CodedOutputStream newInstance(ByteOutput var0, int var1) {
      if (var1 >= 0) {
         return new ByteOutputEncoder(var0, var1);
      } else {
         throw new IllegalArgumentException("bufferSize must be positive");
      }
   }

   public static CodedOutputStream newInstance(OutputStream var0) {
      return newInstance((OutputStream)var0, 4096);
   }

   public static CodedOutputStream newInstance(OutputStream var0, int var1) {
      return new OutputStreamEncoder(var0, var1);
   }

   public static CodedOutputStream newInstance(ByteBuffer var0) {
      if (var0.hasArray()) {
         return new HeapNioEncoder(var0);
      } else if (var0.isDirect() && !var0.isReadOnly()) {
         CodedOutputStream var1;
         if (CodedOutputStream.UnsafeDirectNioEncoder.isSupported()) {
            var1 = newUnsafeInstance(var0);
         } else {
            var1 = newSafeInstance(var0);
         }

         return var1;
      } else {
         throw new IllegalArgumentException("ByteBuffer is read-only");
      }
   }

   @Deprecated
   public static CodedOutputStream newInstance(ByteBuffer var0, int var1) {
      return newInstance(var0);
   }

   public static CodedOutputStream newInstance(byte[] var0) {
      return newInstance(var0, 0, var0.length);
   }

   public static CodedOutputStream newInstance(byte[] var0, int var1, int var2) {
      return new ArrayEncoder(var0, var1, var2);
   }

   static CodedOutputStream newSafeInstance(ByteBuffer var0) {
      return new SafeDirectNioEncoder(var0);
   }

   static CodedOutputStream newUnsafeInstance(ByteBuffer var0) {
      return new UnsafeDirectNioEncoder(var0);
   }

   public final void checkNoSpaceLeft() {
      if (this.spaceLeft() != 0) {
         throw new IllegalStateException("Did not write as much data as expected.");
      }
   }

   public abstract void flush() throws IOException;

   public abstract int getTotalBytesWritten();

   final void inefficientWriteStringNoTag(String var1, Utf8.UnpairedSurrogateException var2) throws IOException {
      logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", var2);
      byte[] var5 = var1.getBytes(Internal.UTF_8);

      try {
         this.writeUInt32NoTag(var5.length);
         this.writeLazy(var5, 0, var5.length);
      } catch (IndexOutOfBoundsException var3) {
         throw new OutOfSpaceException(var3);
      } catch (OutOfSpaceException var4) {
         throw var4;
      }
   }

   boolean isSerializationDeterministic() {
      return this.serializationDeterministic;
   }

   public abstract int spaceLeft();

   public void useDeterministicSerialization() {
      this.serializationDeterministic = true;
   }

   public abstract void write(byte var1) throws IOException;

   public abstract void write(ByteBuffer var1) throws IOException;

   public abstract void write(byte[] var1, int var2, int var3) throws IOException;

   public abstract void writeBool(int var1, boolean var2) throws IOException;

   public final void writeBoolNoTag(boolean var1) throws IOException {
      this.write((byte)var1);
   }

   public abstract void writeByteArray(int var1, byte[] var2) throws IOException;

   public abstract void writeByteArray(int var1, byte[] var2, int var3, int var4) throws IOException;

   public final void writeByteArrayNoTag(byte[] var1) throws IOException {
      this.writeByteArrayNoTag(var1, 0, var1.length);
   }

   abstract void writeByteArrayNoTag(byte[] var1, int var2, int var3) throws IOException;

   public abstract void writeByteBuffer(int var1, ByteBuffer var2) throws IOException;

   public abstract void writeBytes(int var1, ByteString var2) throws IOException;

   public abstract void writeBytesNoTag(ByteString var1) throws IOException;

   public final void writeDouble(int var1, double var2) throws IOException {
      this.writeFixed64(var1, Double.doubleToRawLongBits(var2));
   }

   public final void writeDoubleNoTag(double var1) throws IOException {
      this.writeFixed64NoTag(Double.doubleToRawLongBits(var1));
   }

   public final void writeEnum(int var1, int var2) throws IOException {
      this.writeInt32(var1, var2);
   }

   public final void writeEnumNoTag(int var1) throws IOException {
      this.writeInt32NoTag(var1);
   }

   public abstract void writeFixed32(int var1, int var2) throws IOException;

   public abstract void writeFixed32NoTag(int var1) throws IOException;

   public abstract void writeFixed64(int var1, long var2) throws IOException;

   public abstract void writeFixed64NoTag(long var1) throws IOException;

   public final void writeFloat(int var1, float var2) throws IOException {
      this.writeFixed32(var1, Float.floatToRawIntBits(var2));
   }

   public final void writeFloatNoTag(float var1) throws IOException {
      this.writeFixed32NoTag(Float.floatToRawIntBits(var1));
   }

   @Deprecated
   public final void writeGroup(int var1, MessageLite var2) throws IOException {
      this.writeTag(var1, 3);
      this.writeGroupNoTag(var2);
      this.writeTag(var1, 4);
   }

   @Deprecated
   final void writeGroup(int var1, MessageLite var2, Schema var3) throws IOException {
      this.writeTag(var1, 3);
      this.writeGroupNoTag(var2, var3);
      this.writeTag(var1, 4);
   }

   @Deprecated
   public final void writeGroupNoTag(MessageLite var1) throws IOException {
      var1.writeTo(this);
   }

   @Deprecated
   final void writeGroupNoTag(MessageLite var1, Schema var2) throws IOException {
      var2.writeTo(var1, this.wrapper);
   }

   public abstract void writeInt32(int var1, int var2) throws IOException;

   public abstract void writeInt32NoTag(int var1) throws IOException;

   public final void writeInt64(int var1, long var2) throws IOException {
      this.writeUInt64(var1, var2);
   }

   public final void writeInt64NoTag(long var1) throws IOException {
      this.writeUInt64NoTag(var1);
   }

   public abstract void writeLazy(ByteBuffer var1) throws IOException;

   public abstract void writeLazy(byte[] var1, int var2, int var3) throws IOException;

   public abstract void writeMessage(int var1, MessageLite var2) throws IOException;

   abstract void writeMessage(int var1, MessageLite var2, Schema var3) throws IOException;

   public abstract void writeMessageNoTag(MessageLite var1) throws IOException;

   abstract void writeMessageNoTag(MessageLite var1, Schema var2) throws IOException;

   public abstract void writeMessageSetExtension(int var1, MessageLite var2) throws IOException;

   public final void writeRawByte(byte var1) throws IOException {
      this.write(var1);
   }

   public final void writeRawByte(int var1) throws IOException {
      this.write((byte)var1);
   }

   public final void writeRawBytes(ByteString var1) throws IOException {
      var1.writeTo((ByteOutput)this);
   }

   public abstract void writeRawBytes(ByteBuffer var1) throws IOException;

   public final void writeRawBytes(byte[] var1) throws IOException {
      this.write(var1, 0, var1.length);
   }

   public final void writeRawBytes(byte[] var1, int var2, int var3) throws IOException {
      this.write(var1, var2, var3);
   }

   @Deprecated
   public final void writeRawLittleEndian32(int var1) throws IOException {
      this.writeFixed32NoTag(var1);
   }

   @Deprecated
   public final void writeRawLittleEndian64(long var1) throws IOException {
      this.writeFixed64NoTag(var1);
   }

   public abstract void writeRawMessageSetExtension(int var1, ByteString var2) throws IOException;

   @Deprecated
   public final void writeRawVarint32(int var1) throws IOException {
      this.writeUInt32NoTag(var1);
   }

   @Deprecated
   public final void writeRawVarint64(long var1) throws IOException {
      this.writeUInt64NoTag(var1);
   }

   public final void writeSFixed32(int var1, int var2) throws IOException {
      this.writeFixed32(var1, var2);
   }

   public final void writeSFixed32NoTag(int var1) throws IOException {
      this.writeFixed32NoTag(var1);
   }

   public final void writeSFixed64(int var1, long var2) throws IOException {
      this.writeFixed64(var1, var2);
   }

   public final void writeSFixed64NoTag(long var1) throws IOException {
      this.writeFixed64NoTag(var1);
   }

   public final void writeSInt32(int var1, int var2) throws IOException {
      this.writeUInt32(var1, encodeZigZag32(var2));
   }

   public final void writeSInt32NoTag(int var1) throws IOException {
      this.writeUInt32NoTag(encodeZigZag32(var1));
   }

   public final void writeSInt64(int var1, long var2) throws IOException {
      this.writeUInt64(var1, encodeZigZag64(var2));
   }

   public final void writeSInt64NoTag(long var1) throws IOException {
      this.writeUInt64NoTag(encodeZigZag64(var1));
   }

   public abstract void writeString(int var1, String var2) throws IOException;

   public abstract void writeStringNoTag(String var1) throws IOException;

   public abstract void writeTag(int var1, int var2) throws IOException;

   public abstract void writeUInt32(int var1, int var2) throws IOException;

   public abstract void writeUInt32NoTag(int var1) throws IOException;

   public abstract void writeUInt64(int var1, long var2) throws IOException;

   public abstract void writeUInt64NoTag(long var1) throws IOException;

   private abstract static class AbstractBufferedEncoder extends CodedOutputStream {
      final byte[] buffer;
      final int limit;
      int position;
      int totalBytesWritten;

      AbstractBufferedEncoder(int var1) {
         super(null);
         if (var1 >= 0) {
            byte[] var2 = new byte[Math.max(var1, 20)];
            this.buffer = var2;
            this.limit = var2.length;
         } else {
            throw new IllegalArgumentException("bufferSize must be >= 0");
         }
      }

      final void buffer(byte var1) {
         byte[] var3 = this.buffer;
         int var2 = this.position++;
         var3[var2] = var1;
         ++this.totalBytesWritten;
      }

      final void bufferFixed32NoTag(int var1) {
         byte[] var4 = this.buffer;
         int var2 = this.position;
         int var3 = var2 + 1;
         this.position = var3;
         var4[var2] = (byte)(var1 & 255);
         var2 = var3 + 1;
         this.position = var2;
         var4[var3] = (byte)(var1 >> 8 & 255);
         var3 = var2 + 1;
         this.position = var3;
         var4[var2] = (byte)(var1 >> 16 & 255);
         this.position = var3 + 1;
         var4[var3] = (byte)(var1 >> 24 & 255);
         this.totalBytesWritten += 4;
      }

      final void bufferFixed64NoTag(long var1) {
         byte[] var5 = this.buffer;
         int var4 = this.position;
         int var3 = var4 + 1;
         this.position = var3;
         var5[var4] = (byte)((int)(var1 & 255L));
         var4 = var3 + 1;
         this.position = var4;
         var5[var3] = (byte)((int)(var1 >> 8 & 255L));
         var3 = var4 + 1;
         this.position = var3;
         var5[var4] = (byte)((int)(var1 >> 16 & 255L));
         var4 = var3 + 1;
         this.position = var4;
         var5[var3] = (byte)((int)(255L & var1 >> 24));
         var3 = var4 + 1;
         this.position = var3;
         var5[var4] = (byte)((int)(var1 >> 32) & 255);
         var4 = var3 + 1;
         this.position = var4;
         var5[var3] = (byte)((int)(var1 >> 40) & 255);
         var3 = var4 + 1;
         this.position = var3;
         var5[var4] = (byte)((int)(var1 >> 48) & 255);
         this.position = var3 + 1;
         var5[var3] = (byte)((int)(var1 >> 56) & 255);
         this.totalBytesWritten += 8;
      }

      final void bufferInt32NoTag(int var1) {
         if (var1 >= 0) {
            this.bufferUInt32NoTag(var1);
         } else {
            this.bufferUInt64NoTag((long)var1);
         }

      }

      final void bufferTag(int var1, int var2) {
         this.bufferUInt32NoTag(WireFormat.makeTag(var1, var2));
      }

      final void bufferUInt32NoTag(int var1) {
         int var2 = var1;
         byte[] var5;
         if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
            long var3;
            for(var3 = (long)this.position; (var1 & -128) != 0; var1 >>>= 7) {
               var5 = this.buffer;
               var2 = this.position++;
               UnsafeUtil.putByte(var5, (long)var2, (byte)(var1 & 127 | 128));
            }

            var5 = this.buffer;
            var2 = this.position++;
            UnsafeUtil.putByte(var5, (long)var2, (byte)var1);
            var1 = (int)((long)this.position - var3);
            this.totalBytesWritten += var1;
         } else {
            while((var2 & -128) != 0) {
               var5 = this.buffer;
               var1 = this.position++;
               var5[var1] = (byte)(var2 & 127 | 128);
               ++this.totalBytesWritten;
               var2 >>>= 7;
            }

            var5 = this.buffer;
            var1 = this.position++;
            var5[var1] = (byte)var2;
            ++this.totalBytesWritten;
         }
      }

      final void bufferUInt64NoTag(long var1) {
         long var4 = var1;
         int var3;
         byte[] var6;
         if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
            for(var4 = (long)this.position; (var1 & -128L) != 0L; var1 >>>= 7) {
               var6 = this.buffer;
               var3 = this.position++;
               UnsafeUtil.putByte(var6, (long)var3, (byte)((int)var1 & 127 | 128));
            }

            var6 = this.buffer;
            var3 = this.position++;
            UnsafeUtil.putByte(var6, (long)var3, (byte)((int)var1));
            var3 = (int)((long)this.position - var4);
            this.totalBytesWritten += var3;
         } else {
            while((var4 & -128L) != 0L) {
               var6 = this.buffer;
               var3 = this.position++;
               var6[var3] = (byte)((int)var4 & 127 | 128);
               ++this.totalBytesWritten;
               var4 >>>= 7;
            }

            var6 = this.buffer;
            var3 = this.position++;
            var6[var3] = (byte)((int)var4);
            ++this.totalBytesWritten;
         }
      }

      public final int getTotalBytesWritten() {
         return this.totalBytesWritten;
      }

      public final int spaceLeft() {
         throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
      }
   }

   private static class ArrayEncoder extends CodedOutputStream {
      private final byte[] buffer;
      private final int limit;
      private final int offset;
      private int position;

      ArrayEncoder(byte[] var1, int var2, int var3) {
         super(null);
         Objects.requireNonNull(var1, "buffer");
         int var5 = var1.length;
         int var4 = var2 + var3;
         if ((var2 | var3 | var5 - var4) >= 0) {
            this.buffer = var1;
            this.offset = var2;
            this.position = var2;
            this.limit = var4;
         } else {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", var1.length, var2, var3));
         }
      }

      public void flush() {
      }

      public final int getTotalBytesWritten() {
         return this.position - this.offset;
      }

      public final int spaceLeft() {
         return this.limit - this.position;
      }

      public final void write(byte var1) throws IOException {
         int var2;
         byte[] var3;
         try {
            var3 = this.buffer;
            var2 = this.position++;
         } catch (IndexOutOfBoundsException var4) {
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1), var4);
         }

         var3[var2] = var1;
      }

      public final void write(ByteBuffer var1) throws IOException {
         int var2 = var1.remaining();

         try {
            var1.get(this.buffer, this.position, var2);
            this.position += var2;
         } catch (IndexOutOfBoundsException var3) {
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, var2), var3);
         }
      }

      public final void write(byte[] var1, int var2, int var3) throws IOException {
         try {
            System.arraycopy(var1, var2, this.buffer, this.position, var3);
            this.position += var3;
         } catch (IndexOutOfBoundsException var4) {
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, var3), var4);
         }
      }

      public final void writeBool(int var1, boolean var2) throws IOException {
         this.writeTag(var1, 0);
         this.write((byte)var2);
      }

      public final void writeByteArray(int var1, byte[] var2) throws IOException {
         this.writeByteArray(var1, var2, 0, var2.length);
      }

      public final void writeByteArray(int var1, byte[] var2, int var3, int var4) throws IOException {
         this.writeTag(var1, 2);
         this.writeByteArrayNoTag(var2, var3, var4);
      }

      public final void writeByteArrayNoTag(byte[] var1, int var2, int var3) throws IOException {
         this.writeUInt32NoTag(var3);
         this.write(var1, var2, var3);
      }

      public final void writeByteBuffer(int var1, ByteBuffer var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeUInt32NoTag(var2.capacity());
         this.writeRawBytes(var2);
      }

      public final void writeBytes(int var1, ByteString var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeBytesNoTag(var2);
      }

      public final void writeBytesNoTag(ByteString var1) throws IOException {
         this.writeUInt32NoTag(var1.size());
         var1.writeTo((ByteOutput)this);
      }

      public final void writeFixed32(int var1, int var2) throws IOException {
         this.writeTag(var1, 5);
         this.writeFixed32NoTag(var2);
      }

      public final void writeFixed32NoTag(int var1) throws IOException {
         int var2;
         byte[] var4;
         label45: {
            IndexOutOfBoundsException var10000;
            label47: {
               int var3;
               boolean var10001;
               try {
                  var4 = this.buffer;
                  var3 = this.position;
               } catch (IndexOutOfBoundsException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label47;
               }

               var2 = var3 + 1;

               try {
                  this.position = var2;
               } catch (IndexOutOfBoundsException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label47;
               }

               var4[var3] = (byte)(var1 & 255);
               var3 = var2 + 1;

               try {
                  this.position = var3;
               } catch (IndexOutOfBoundsException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label47;
               }

               var4[var2] = (byte)(var1 >> 8 & 255);
               var2 = var3 + 1;

               try {
                  this.position = var2;
               } catch (IndexOutOfBoundsException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label47;
               }

               var4[var3] = (byte)(var1 >> 16 & 255);

               try {
                  this.position = var2 + 1;
                  break label45;
               } catch (IndexOutOfBoundsException var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            IndexOutOfBoundsException var10 = var10000;
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1), var10);
         }

         var4[var2] = (byte)(var1 >> 24 & 255);
      }

      public final void writeFixed64(int var1, long var2) throws IOException {
         this.writeTag(var1, 1);
         this.writeFixed64NoTag(var2);
      }

      public final void writeFixed64NoTag(long var1) throws IOException {
         int var3;
         byte[] var6;
         label77: {
            IndexOutOfBoundsException var10000;
            label79: {
               boolean var10001;
               try {
                  var6 = this.buffer;
                  var3 = this.position;
               } catch (IndexOutOfBoundsException var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label79;
               }

               int var4 = var3 + 1;

               try {
                  this.position = var4;
               } catch (IndexOutOfBoundsException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label79;
               }

               var6[var3] = (byte)((int)var1 & 255);
               var3 = var4 + 1;

               try {
                  this.position = var3;
               } catch (IndexOutOfBoundsException var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label79;
               }

               var6[var4] = (byte)((int)(var1 >> 8) & 255);
               var4 = var3 + 1;

               try {
                  this.position = var4;
               } catch (IndexOutOfBoundsException var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label79;
               }

               var6[var3] = (byte)((int)(var1 >> 16) & 255);
               int var5 = var4 + 1;

               try {
                  this.position = var5;
               } catch (IndexOutOfBoundsException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label79;
               }

               var6[var4] = (byte)((int)(var1 >> 24) & 255);
               var3 = var5 + 1;

               try {
                  this.position = var3;
               } catch (IndexOutOfBoundsException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label79;
               }

               var6[var5] = (byte)((int)(var1 >> 32) & 255);
               var4 = var3 + 1;

               try {
                  this.position = var4;
               } catch (IndexOutOfBoundsException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label79;
               }

               var6[var3] = (byte)((int)(var1 >> 40) & 255);
               var3 = var4 + 1;

               try {
                  this.position = var3;
               } catch (IndexOutOfBoundsException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label79;
               }

               var6[var4] = (byte)((int)(var1 >> 48) & 255);

               try {
                  this.position = var3 + 1;
                  break label77;
               } catch (IndexOutOfBoundsException var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            IndexOutOfBoundsException var16 = var10000;
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1), var16);
         }

         var6[var3] = (byte)((int)(var1 >> 56) & 255);
      }

      public final void writeInt32(int var1, int var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeInt32NoTag(var2);
      }

      public final void writeInt32NoTag(int var1) throws IOException {
         if (var1 >= 0) {
            this.writeUInt32NoTag(var1);
         } else {
            this.writeUInt64NoTag((long)var1);
         }

      }

      public final void writeLazy(ByteBuffer var1) throws IOException {
         this.write(var1);
      }

      public final void writeLazy(byte[] var1, int var2, int var3) throws IOException {
         this.write(var1, var2, var3);
      }

      public final void writeMessage(int var1, MessageLite var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2);
      }

      final void writeMessage(int var1, MessageLite var2, Schema var3) throws IOException {
         this.writeTag(var1, 2);
         this.writeUInt32NoTag(((AbstractMessageLite)var2).getSerializedSize(var3));
         var3.writeTo(var2, this.wrapper);
      }

      public final void writeMessageNoTag(MessageLite var1) throws IOException {
         this.writeUInt32NoTag(var1.getSerializedSize());
         var1.writeTo((CodedOutputStream)this);
      }

      final void writeMessageNoTag(MessageLite var1, Schema var2) throws IOException {
         this.writeUInt32NoTag(((AbstractMessageLite)var1).getSerializedSize(var2));
         var2.writeTo(var1, this.wrapper);
      }

      public final void writeMessageSetExtension(int var1, MessageLite var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeMessage(3, var2);
         this.writeTag(1, 4);
      }

      public final void writeRawBytes(ByteBuffer var1) throws IOException {
         if (var1.hasArray()) {
            this.write(var1.array(), var1.arrayOffset(), var1.capacity());
         } else {
            var1 = var1.duplicate();
            var1.clear();
            this.write(var1);
         }

      }

      public final void writeRawMessageSetExtension(int var1, ByteString var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeBytes(3, var2);
         this.writeTag(1, 4);
      }

      public final void writeString(int var1, String var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeStringNoTag(var2);
      }

      public final void writeStringNoTag(String var1) throws IOException {
         int var3 = this.position;

         Utf8.UnpairedSurrogateException var13;
         label39: {
            IndexOutOfBoundsException var10000;
            label38: {
               int var2;
               int var4;
               boolean var10001;
               try {
                  var4 = computeUInt32SizeNoTag(var1.length() * 3);
                  var2 = computeUInt32SizeNoTag(var1.length());
               } catch (Utf8.UnpairedSurrogateException var10) {
                  var13 = var10;
                  var10001 = false;
                  break label39;
               } catch (IndexOutOfBoundsException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label38;
               }

               if (var2 == var4) {
                  var4 = var3 + var2;

                  try {
                     this.position = var4;
                     var4 = Utf8.encode(var1, this.buffer, var4, this.spaceLeft());
                     this.position = var3;
                     this.writeUInt32NoTag(var4 - var3 - var2);
                     this.position = var4;
                     return;
                  } catch (Utf8.UnpairedSurrogateException var6) {
                     var13 = var6;
                     var10001 = false;
                     break label39;
                  } catch (IndexOutOfBoundsException var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               } else {
                  try {
                     this.writeUInt32NoTag(Utf8.encodedLength(var1));
                     this.position = Utf8.encode(var1, this.buffer, this.position, this.spaceLeft());
                     return;
                  } catch (Utf8.UnpairedSurrogateException var8) {
                     var13 = var8;
                     var10001 = false;
                     break label39;
                  } catch (IndexOutOfBoundsException var9) {
                     var10000 = var9;
                     var10001 = false;
                  }
               }
            }

            IndexOutOfBoundsException var12 = var10000;
            throw new OutOfSpaceException(var12);
         }

         Utf8.UnpairedSurrogateException var5 = var13;
         this.position = var3;
         this.inefficientWriteStringNoTag(var1, var5);
      }

      public final void writeTag(int var1, int var2) throws IOException {
         this.writeUInt32NoTag(WireFormat.makeTag(var1, var2));
      }

      public final void writeUInt32(int var1, int var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeUInt32NoTag(var2);
      }

      public final void writeUInt32NoTag(int var1) throws IOException {
         int var2 = var1;
         byte[] var3;
         if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
            var2 = var1;
            if (!Android.isOnAndroidDevice()) {
               var2 = var1;
               if (this.spaceLeft() >= 5) {
                  if ((var1 & -128) == 0) {
                     var3 = this.buffer;
                     var2 = this.position++;
                     UnsafeUtil.putByte(var3, (long)var2, (byte)var1);
                     return;
                  }

                  var3 = this.buffer;
                  var2 = this.position++;
                  UnsafeUtil.putByte(var3, (long)var2, (byte)(var1 | 128));
                  var1 >>>= 7;
                  if ((var1 & -128) == 0) {
                     var3 = this.buffer;
                     var2 = this.position++;
                     UnsafeUtil.putByte(var3, (long)var2, (byte)var1);
                     return;
                  }

                  var3 = this.buffer;
                  var2 = this.position++;
                  UnsafeUtil.putByte(var3, (long)var2, (byte)(var1 | 128));
                  var1 >>>= 7;
                  if ((var1 & -128) == 0) {
                     var3 = this.buffer;
                     var2 = this.position++;
                     UnsafeUtil.putByte(var3, (long)var2, (byte)var1);
                     return;
                  }

                  var3 = this.buffer;
                  var2 = this.position++;
                  UnsafeUtil.putByte(var3, (long)var2, (byte)(var1 | 128));
                  var1 >>>= 7;
                  if ((var1 & -128) == 0) {
                     var3 = this.buffer;
                     var2 = this.position++;
                     UnsafeUtil.putByte(var3, (long)var2, (byte)var1);
                     return;
                  }

                  var3 = this.buffer;
                  var2 = this.position++;
                  UnsafeUtil.putByte(var3, (long)var2, (byte)(var1 | 128));
                  var3 = this.buffer;
                  var2 = this.position++;
                  UnsafeUtil.putByte(var3, (long)var2, (byte)(var1 >>> 7));
                  return;
               }
            }
         }

         while(true) {
            IndexOutOfBoundsException var10000;
            boolean var10001;
            if ((var2 & -128) == 0) {
               try {
                  var3 = this.buffer;
                  var1 = this.position++;
                  break;
               } catch (IndexOutOfBoundsException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            } else {
               label43: {
                  try {
                     var3 = this.buffer;
                     var1 = this.position++;
                  } catch (IndexOutOfBoundsException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label43;
                  }

                  var3[var1] = (byte)(var2 & 127 | 128);
                  var2 >>>= 7;
                  continue;
               }
            }

            IndexOutOfBoundsException var6 = var10000;
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1), var6);
         }

         var3[var1] = (byte)var2;
      }

      public final void writeUInt64(int var1, long var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeUInt64NoTag(var2);
      }

      public final void writeUInt64NoTag(long var1) throws IOException {
         long var4 = var1;
         int var3;
         byte[] var6;
         if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
            var4 = var1;
            if (this.spaceLeft() >= 10) {
               while((var1 & -128L) != 0L) {
                  var6 = this.buffer;
                  var3 = this.position++;
                  UnsafeUtil.putByte(var6, (long)var3, (byte)((int)var1 & 127 | 128));
                  var1 >>>= 7;
               }

               var6 = this.buffer;
               var3 = this.position++;
               UnsafeUtil.putByte(var6, (long)var3, (byte)((int)var1));
               return;
            }
         }

         while(true) {
            IndexOutOfBoundsException var10000;
            boolean var10001;
            if ((var4 & -128L) == 0L) {
               try {
                  var6 = this.buffer;
                  var3 = this.position++;
                  break;
               } catch (IndexOutOfBoundsException var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            } else {
               label32: {
                  try {
                     var6 = this.buffer;
                     var3 = this.position++;
                  } catch (IndexOutOfBoundsException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label32;
                  }

                  var6[var3] = (byte)((int)var4 & 127 | 128);
                  var4 >>>= 7;
                  continue;
               }
            }

            IndexOutOfBoundsException var9 = var10000;
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1), var9);
         }

         var6[var3] = (byte)((int)var4);
      }
   }

   private static final class ByteOutputEncoder extends AbstractBufferedEncoder {
      private final ByteOutput out;

      ByteOutputEncoder(ByteOutput var1, int var2) {
         super(var2);
         Objects.requireNonNull(var1, "out");
         this.out = var1;
      }

      private void doFlush() throws IOException {
         this.out.write(this.buffer, 0, this.position);
         this.position = 0;
      }

      private void flushIfNotAvailable(int var1) throws IOException {
         if (this.limit - this.position < var1) {
            this.doFlush();
         }

      }

      public void flush() throws IOException {
         if (this.position > 0) {
            this.doFlush();
         }

      }

      public void write(byte var1) throws IOException {
         if (this.position == this.limit) {
            this.doFlush();
         }

         this.buffer(var1);
      }

      public void write(ByteBuffer var1) throws IOException {
         this.flush();
         int var2 = var1.remaining();
         this.out.write(var1);
         this.totalBytesWritten += var2;
      }

      public void write(byte[] var1, int var2, int var3) throws IOException {
         this.flush();
         this.out.write(var1, var2, var3);
         this.totalBytesWritten += var3;
      }

      public void writeBool(int var1, boolean var2) throws IOException {
         this.flushIfNotAvailable(11);
         this.bufferTag(var1, 0);
         this.buffer((byte)var2);
      }

      public void writeByteArray(int var1, byte[] var2) throws IOException {
         this.writeByteArray(var1, var2, 0, var2.length);
      }

      public void writeByteArray(int var1, byte[] var2, int var3, int var4) throws IOException {
         this.writeTag(var1, 2);
         this.writeByteArrayNoTag(var2, var3, var4);
      }

      public void writeByteArrayNoTag(byte[] var1, int var2, int var3) throws IOException {
         this.writeUInt32NoTag(var3);
         this.write(var1, var2, var3);
      }

      public void writeByteBuffer(int var1, ByteBuffer var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeUInt32NoTag(var2.capacity());
         this.writeRawBytes(var2);
      }

      public void writeBytes(int var1, ByteString var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeBytesNoTag(var2);
      }

      public void writeBytesNoTag(ByteString var1) throws IOException {
         this.writeUInt32NoTag(var1.size());
         var1.writeTo((ByteOutput)this);
      }

      public void writeFixed32(int var1, int var2) throws IOException {
         this.flushIfNotAvailable(14);
         this.bufferTag(var1, 5);
         this.bufferFixed32NoTag(var2);
      }

      public void writeFixed32NoTag(int var1) throws IOException {
         this.flushIfNotAvailable(4);
         this.bufferFixed32NoTag(var1);
      }

      public void writeFixed64(int var1, long var2) throws IOException {
         this.flushIfNotAvailable(18);
         this.bufferTag(var1, 1);
         this.bufferFixed64NoTag(var2);
      }

      public void writeFixed64NoTag(long var1) throws IOException {
         this.flushIfNotAvailable(8);
         this.bufferFixed64NoTag(var1);
      }

      public void writeInt32(int var1, int var2) throws IOException {
         this.flushIfNotAvailable(20);
         this.bufferTag(var1, 0);
         this.bufferInt32NoTag(var2);
      }

      public void writeInt32NoTag(int var1) throws IOException {
         if (var1 >= 0) {
            this.writeUInt32NoTag(var1);
         } else {
            this.writeUInt64NoTag((long)var1);
         }

      }

      public void writeLazy(ByteBuffer var1) throws IOException {
         this.flush();
         int var2 = var1.remaining();
         this.out.writeLazy(var1);
         this.totalBytesWritten += var2;
      }

      public void writeLazy(byte[] var1, int var2, int var3) throws IOException {
         this.flush();
         this.out.writeLazy(var1, var2, var3);
         this.totalBytesWritten += var3;
      }

      public void writeMessage(int var1, MessageLite var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2);
      }

      void writeMessage(int var1, MessageLite var2, Schema var3) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2, var3);
      }

      public void writeMessageNoTag(MessageLite var1) throws IOException {
         this.writeUInt32NoTag(var1.getSerializedSize());
         var1.writeTo((CodedOutputStream)this);
      }

      void writeMessageNoTag(MessageLite var1, Schema var2) throws IOException {
         this.writeUInt32NoTag(((AbstractMessageLite)var1).getSerializedSize(var2));
         var2.writeTo(var1, this.wrapper);
      }

      public void writeMessageSetExtension(int var1, MessageLite var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeMessage(3, var2);
         this.writeTag(1, 4);
      }

      public void writeRawBytes(ByteBuffer var1) throws IOException {
         if (var1.hasArray()) {
            this.write(var1.array(), var1.arrayOffset(), var1.capacity());
         } else {
            var1 = var1.duplicate();
            var1.clear();
            this.write(var1);
         }

      }

      public void writeRawMessageSetExtension(int var1, ByteString var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeBytes(3, var2);
         this.writeTag(1, 4);
      }

      public void writeString(int var1, String var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeStringNoTag(var2);
      }

      public void writeStringNoTag(String var1) throws IOException {
         int var4 = var1.length() * 3;
         int var3 = computeUInt32SizeNoTag(var4);
         int var2 = var3 + var4;
         if (var2 > this.limit) {
            byte[] var15 = new byte[var4];
            var2 = Utf8.encode(var1, var15, 0, var4);
            this.writeUInt32NoTag(var2);
            this.writeLazy(var15, 0, var2);
         } else {
            if (var2 > this.limit - this.position) {
               this.doFlush();
            }

            var2 = this.position;

            Utf8.UnpairedSurrogateException var16;
            label52: {
               IndexOutOfBoundsException var10000;
               label51: {
                  boolean var10001;
                  try {
                     var4 = computeUInt32SizeNoTag(var1.length());
                  } catch (Utf8.UnpairedSurrogateException var12) {
                     var16 = var12;
                     var10001 = false;
                     break label52;
                  } catch (IndexOutOfBoundsException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label51;
                  }

                  if (var4 == var3) {
                     label60: {
                        try {
                           this.position = var2 + var4;
                           var3 = Utf8.encode(var1, this.buffer, this.position, this.limit - this.position);
                           this.position = var2;
                        } catch (Utf8.UnpairedSurrogateException var8) {
                           var16 = var8;
                           var10001 = false;
                           break label52;
                        } catch (IndexOutOfBoundsException var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label60;
                        }

                        var4 = var3 - var2 - var4;

                        try {
                           this.bufferUInt32NoTag(var4);
                           this.position = var3;
                           this.totalBytesWritten += var4;
                           return;
                        } catch (Utf8.UnpairedSurrogateException var6) {
                           var16 = var6;
                           var10001 = false;
                           break label52;
                        } catch (IndexOutOfBoundsException var7) {
                           var10000 = var7;
                           var10001 = false;
                        }
                     }
                  } else {
                     try {
                        var3 = Utf8.encodedLength(var1);
                        this.bufferUInt32NoTag(var3);
                        this.position = Utf8.encode(var1, this.buffer, this.position, var3);
                        this.totalBytesWritten += var3;
                        return;
                     } catch (Utf8.UnpairedSurrogateException var10) {
                        var16 = var10;
                        var10001 = false;
                        break label52;
                     } catch (IndexOutOfBoundsException var11) {
                        var10000 = var11;
                        var10001 = false;
                     }
                  }
               }

               IndexOutOfBoundsException var14 = var10000;
               throw new OutOfSpaceException(var14);
            }

            Utf8.UnpairedSurrogateException var5 = var16;
            this.totalBytesWritten -= this.position - var2;
            this.position = var2;
            this.inefficientWriteStringNoTag(var1, var5);
         }
      }

      public void writeTag(int var1, int var2) throws IOException {
         this.writeUInt32NoTag(WireFormat.makeTag(var1, var2));
      }

      public void writeUInt32(int var1, int var2) throws IOException {
         this.flushIfNotAvailable(20);
         this.bufferTag(var1, 0);
         this.bufferUInt32NoTag(var2);
      }

      public void writeUInt32NoTag(int var1) throws IOException {
         this.flushIfNotAvailable(5);
         this.bufferUInt32NoTag(var1);
      }

      public void writeUInt64(int var1, long var2) throws IOException {
         this.flushIfNotAvailable(20);
         this.bufferTag(var1, 0);
         this.bufferUInt64NoTag(var2);
      }

      public void writeUInt64NoTag(long var1) throws IOException {
         this.flushIfNotAvailable(10);
         this.bufferUInt64NoTag(var1);
      }
   }

   private static final class HeapNioEncoder extends ArrayEncoder {
      private final ByteBuffer byteBuffer;
      private int initialPosition;

      HeapNioEncoder(ByteBuffer var1) {
         super(var1.array(), var1.arrayOffset() + var1.position(), var1.remaining());
         this.byteBuffer = var1;
         this.initialPosition = var1.position();
      }

      public void flush() {
         this.byteBuffer.position(this.initialPosition + this.getTotalBytesWritten());
      }
   }

   public static class OutOfSpaceException extends IOException {
      private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
      private static final long serialVersionUID = -6947486886997889499L;

      OutOfSpaceException() {
         super("CodedOutputStream was writing to a flat byte array and ran out of space.");
      }

      OutOfSpaceException(String var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("CodedOutputStream was writing to a flat byte array and ran out of space.: ");
         var2.append(var1);
         super(var2.toString());
      }

      OutOfSpaceException(String var1, Throwable var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("CodedOutputStream was writing to a flat byte array and ran out of space.: ");
         var3.append(var1);
         super(var3.toString(), var2);
      }

      OutOfSpaceException(Throwable var1) {
         super("CodedOutputStream was writing to a flat byte array and ran out of space.", var1);
      }
   }

   private static final class OutputStreamEncoder extends AbstractBufferedEncoder {
      private final OutputStream out;

      OutputStreamEncoder(OutputStream var1, int var2) {
         super(var2);
         Objects.requireNonNull(var1, "out");
         this.out = var1;
      }

      private void doFlush() throws IOException {
         this.out.write(this.buffer, 0, this.position);
         this.position = 0;
      }

      private void flushIfNotAvailable(int var1) throws IOException {
         if (this.limit - this.position < var1) {
            this.doFlush();
         }

      }

      public void flush() throws IOException {
         if (this.position > 0) {
            this.doFlush();
         }

      }

      public void write(byte var1) throws IOException {
         if (this.position == this.limit) {
            this.doFlush();
         }

         this.buffer(var1);
      }

      public void write(ByteBuffer var1) throws IOException {
         int var2 = var1.remaining();
         if (this.limit - this.position >= var2) {
            var1.get(this.buffer, this.position, var2);
            this.position += var2;
            this.totalBytesWritten += var2;
         } else {
            int var3 = this.limit - this.position;
            var1.get(this.buffer, this.position, var3);
            var2 -= var3;
            this.position = this.limit;
            this.totalBytesWritten += var3;
            this.doFlush();

            while(var2 > this.limit) {
               var1.get(this.buffer, 0, this.limit);
               this.out.write(this.buffer, 0, this.limit);
               var2 -= this.limit;
               this.totalBytesWritten += this.limit;
            }

            var1.get(this.buffer, 0, var2);
            this.position = var2;
            this.totalBytesWritten += var2;
         }

      }

      public void write(byte[] var1, int var2, int var3) throws IOException {
         if (this.limit - this.position >= var3) {
            System.arraycopy(var1, var2, this.buffer, this.position, var3);
            this.position += var3;
            this.totalBytesWritten += var3;
         } else {
            int var4 = this.limit - this.position;
            System.arraycopy(var1, var2, this.buffer, this.position, var4);
            var2 += var4;
            var3 -= var4;
            this.position = this.limit;
            this.totalBytesWritten += var4;
            this.doFlush();
            if (var3 <= this.limit) {
               System.arraycopy(var1, var2, this.buffer, 0, var3);
               this.position = var3;
            } else {
               this.out.write(var1, var2, var3);
            }

            this.totalBytesWritten += var3;
         }

      }

      public void writeBool(int var1, boolean var2) throws IOException {
         this.flushIfNotAvailable(11);
         this.bufferTag(var1, 0);
         this.buffer((byte)var2);
      }

      public void writeByteArray(int var1, byte[] var2) throws IOException {
         this.writeByteArray(var1, var2, 0, var2.length);
      }

      public void writeByteArray(int var1, byte[] var2, int var3, int var4) throws IOException {
         this.writeTag(var1, 2);
         this.writeByteArrayNoTag(var2, var3, var4);
      }

      public void writeByteArrayNoTag(byte[] var1, int var2, int var3) throws IOException {
         this.writeUInt32NoTag(var3);
         this.write(var1, var2, var3);
      }

      public void writeByteBuffer(int var1, ByteBuffer var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeUInt32NoTag(var2.capacity());
         this.writeRawBytes(var2);
      }

      public void writeBytes(int var1, ByteString var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeBytesNoTag(var2);
      }

      public void writeBytesNoTag(ByteString var1) throws IOException {
         this.writeUInt32NoTag(var1.size());
         var1.writeTo((ByteOutput)this);
      }

      public void writeFixed32(int var1, int var2) throws IOException {
         this.flushIfNotAvailable(14);
         this.bufferTag(var1, 5);
         this.bufferFixed32NoTag(var2);
      }

      public void writeFixed32NoTag(int var1) throws IOException {
         this.flushIfNotAvailable(4);
         this.bufferFixed32NoTag(var1);
      }

      public void writeFixed64(int var1, long var2) throws IOException {
         this.flushIfNotAvailable(18);
         this.bufferTag(var1, 1);
         this.bufferFixed64NoTag(var2);
      }

      public void writeFixed64NoTag(long var1) throws IOException {
         this.flushIfNotAvailable(8);
         this.bufferFixed64NoTag(var1);
      }

      public void writeInt32(int var1, int var2) throws IOException {
         this.flushIfNotAvailable(20);
         this.bufferTag(var1, 0);
         this.bufferInt32NoTag(var2);
      }

      public void writeInt32NoTag(int var1) throws IOException {
         if (var1 >= 0) {
            this.writeUInt32NoTag(var1);
         } else {
            this.writeUInt64NoTag((long)var1);
         }

      }

      public void writeLazy(ByteBuffer var1) throws IOException {
         this.write(var1);
      }

      public void writeLazy(byte[] var1, int var2, int var3) throws IOException {
         this.write(var1, var2, var3);
      }

      public void writeMessage(int var1, MessageLite var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2);
      }

      void writeMessage(int var1, MessageLite var2, Schema var3) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2, var3);
      }

      public void writeMessageNoTag(MessageLite var1) throws IOException {
         this.writeUInt32NoTag(var1.getSerializedSize());
         var1.writeTo((CodedOutputStream)this);
      }

      void writeMessageNoTag(MessageLite var1, Schema var2) throws IOException {
         this.writeUInt32NoTag(((AbstractMessageLite)var1).getSerializedSize(var2));
         var2.writeTo(var1, this.wrapper);
      }

      public void writeMessageSetExtension(int var1, MessageLite var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeMessage(3, var2);
         this.writeTag(1, 4);
      }

      public void writeRawBytes(ByteBuffer var1) throws IOException {
         if (var1.hasArray()) {
            this.write(var1.array(), var1.arrayOffset(), var1.capacity());
         } else {
            var1 = var1.duplicate();
            var1.clear();
            this.write(var1);
         }

      }

      public void writeRawMessageSetExtension(int var1, ByteString var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeBytes(3, var2);
         this.writeTag(1, 4);
      }

      public void writeString(int var1, String var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeStringNoTag(var2);
      }

      public void writeStringNoTag(String var1) throws IOException {
         Utf8.UnpairedSurrogateException var10000;
         Utf8.UnpairedSurrogateException var22;
         label96: {
            int var2;
            int var3;
            boolean var10001;
            try {
               var3 = var1.length() * 3;
               var2 = computeUInt32SizeNoTag(var3);
            } catch (Utf8.UnpairedSurrogateException var21) {
               var10000 = var21;
               var10001 = false;
               break label96;
            }

            int var4 = var2 + var3;

            try {
               if (var4 > this.limit) {
                  byte[] var23 = new byte[var3];
                  var2 = Utf8.encode(var1, var23, 0, var3);
                  this.writeUInt32NoTag(var2);
                  this.writeLazy(var23, 0, var2);
                  return;
               }
            } catch (Utf8.UnpairedSurrogateException var20) {
               var10000 = var20;
               var10001 = false;
               break label96;
            }

            try {
               if (var4 > this.limit - this.position) {
                  this.doFlush();
               }
            } catch (Utf8.UnpairedSurrogateException var19) {
               var10000 = var19;
               var10001 = false;
               break label96;
            }

            int var5;
            try {
               var5 = computeUInt32SizeNoTag(var1.length());
               var3 = this.position;
            } catch (Utf8.UnpairedSurrogateException var18) {
               var10000 = var18;
               var10001 = false;
               break label96;
            }

            ArrayIndexOutOfBoundsException var24;
            label97: {
               label75: {
                  if (var5 == var2) {
                     try {
                        this.position = var3 + var5;
                        var4 = Utf8.encode(var1, this.buffer, this.position, this.limit - this.position);
                        this.position = var3;
                     } catch (Utf8.UnpairedSurrogateException var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label75;
                     } catch (ArrayIndexOutOfBoundsException var17) {
                        var24 = var17;
                        var10001 = false;
                        break label97;
                     }

                     var2 = var4 - var3 - var5;

                     try {
                        this.bufferUInt32NoTag(var2);
                        this.position = var4;
                     } catch (Utf8.UnpairedSurrogateException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label75;
                     } catch (ArrayIndexOutOfBoundsException var15) {
                        var24 = var15;
                        var10001 = false;
                        break label97;
                     }
                  } else {
                     try {
                        var2 = Utf8.encodedLength(var1);
                        this.bufferUInt32NoTag(var2);
                        this.position = Utf8.encode(var1, this.buffer, this.position, var2);
                     } catch (Utf8.UnpairedSurrogateException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label75;
                     } catch (ArrayIndexOutOfBoundsException var13) {
                        var24 = var13;
                        var10001 = false;
                        break label97;
                     }
                  }

                  try {
                     this.totalBytesWritten += var2;
                     return;
                  } catch (Utf8.UnpairedSurrogateException var10) {
                     var10000 = var10;
                     var10001 = false;
                  } catch (ArrayIndexOutOfBoundsException var11) {
                     var24 = var11;
                     var10001 = false;
                     break label97;
                  }
               }

               var22 = var10000;

               try {
                  this.totalBytesWritten -= this.position - var3;
                  this.position = var3;
                  throw var22;
               } catch (Utf8.UnpairedSurrogateException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label96;
               }
            }

            ArrayIndexOutOfBoundsException var6 = var24;

            try {
               OutOfSpaceException var7 = new OutOfSpaceException(var6);
               throw var7;
            } catch (Utf8.UnpairedSurrogateException var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         var22 = var10000;
         this.inefficientWriteStringNoTag(var1, var22);
      }

      public void writeTag(int var1, int var2) throws IOException {
         this.writeUInt32NoTag(WireFormat.makeTag(var1, var2));
      }

      public void writeUInt32(int var1, int var2) throws IOException {
         this.flushIfNotAvailable(20);
         this.bufferTag(var1, 0);
         this.bufferUInt32NoTag(var2);
      }

      public void writeUInt32NoTag(int var1) throws IOException {
         this.flushIfNotAvailable(5);
         this.bufferUInt32NoTag(var1);
      }

      public void writeUInt64(int var1, long var2) throws IOException {
         this.flushIfNotAvailable(20);
         this.bufferTag(var1, 0);
         this.bufferUInt64NoTag(var2);
      }

      public void writeUInt64NoTag(long var1) throws IOException {
         this.flushIfNotAvailable(10);
         this.bufferUInt64NoTag(var1);
      }
   }

   private static final class SafeDirectNioEncoder extends CodedOutputStream {
      private final ByteBuffer buffer;
      private final int initialPosition;
      private final ByteBuffer originalBuffer;

      SafeDirectNioEncoder(ByteBuffer var1) {
         super(null);
         this.originalBuffer = var1;
         this.buffer = var1.duplicate().order(ByteOrder.LITTLE_ENDIAN);
         this.initialPosition = var1.position();
      }

      private void encode(String var1) throws IOException {
         try {
            Utf8.encodeUtf8(var1, this.buffer);
         } catch (IndexOutOfBoundsException var2) {
            throw new OutOfSpaceException(var2);
         }
      }

      public void flush() {
         this.originalBuffer.position(this.buffer.position());
      }

      public int getTotalBytesWritten() {
         return this.buffer.position() - this.initialPosition;
      }

      public int spaceLeft() {
         return this.buffer.remaining();
      }

      public void write(byte var1) throws IOException {
         try {
            this.buffer.put(var1);
         } catch (BufferOverflowException var3) {
            throw new OutOfSpaceException(var3);
         }
      }

      public void write(ByteBuffer var1) throws IOException {
         try {
            this.buffer.put(var1);
         } catch (BufferOverflowException var2) {
            throw new OutOfSpaceException(var2);
         }
      }

      public void write(byte[] var1, int var2, int var3) throws IOException {
         try {
            this.buffer.put(var1, var2, var3);
         } catch (IndexOutOfBoundsException var4) {
            throw new OutOfSpaceException(var4);
         } catch (BufferOverflowException var5) {
            throw new OutOfSpaceException(var5);
         }
      }

      public void writeBool(int var1, boolean var2) throws IOException {
         this.writeTag(var1, 0);
         this.write((byte)var2);
      }

      public void writeByteArray(int var1, byte[] var2) throws IOException {
         this.writeByteArray(var1, var2, 0, var2.length);
      }

      public void writeByteArray(int var1, byte[] var2, int var3, int var4) throws IOException {
         this.writeTag(var1, 2);
         this.writeByteArrayNoTag(var2, var3, var4);
      }

      public void writeByteArrayNoTag(byte[] var1, int var2, int var3) throws IOException {
         this.writeUInt32NoTag(var3);
         this.write(var1, var2, var3);
      }

      public void writeByteBuffer(int var1, ByteBuffer var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeUInt32NoTag(var2.capacity());
         this.writeRawBytes(var2);
      }

      public void writeBytes(int var1, ByteString var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeBytesNoTag(var2);
      }

      public void writeBytesNoTag(ByteString var1) throws IOException {
         this.writeUInt32NoTag(var1.size());
         var1.writeTo((ByteOutput)this);
      }

      public void writeFixed32(int var1, int var2) throws IOException {
         this.writeTag(var1, 5);
         this.writeFixed32NoTag(var2);
      }

      public void writeFixed32NoTag(int var1) throws IOException {
         try {
            this.buffer.putInt(var1);
         } catch (BufferOverflowException var3) {
            throw new OutOfSpaceException(var3);
         }
      }

      public void writeFixed64(int var1, long var2) throws IOException {
         this.writeTag(var1, 1);
         this.writeFixed64NoTag(var2);
      }

      public void writeFixed64NoTag(long var1) throws IOException {
         try {
            this.buffer.putLong(var1);
         } catch (BufferOverflowException var4) {
            throw new OutOfSpaceException(var4);
         }
      }

      public void writeInt32(int var1, int var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeInt32NoTag(var2);
      }

      public void writeInt32NoTag(int var1) throws IOException {
         if (var1 >= 0) {
            this.writeUInt32NoTag(var1);
         } else {
            this.writeUInt64NoTag((long)var1);
         }

      }

      public void writeLazy(ByteBuffer var1) throws IOException {
         this.write(var1);
      }

      public void writeLazy(byte[] var1, int var2, int var3) throws IOException {
         this.write(var1, var2, var3);
      }

      public void writeMessage(int var1, MessageLite var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2);
      }

      void writeMessage(int var1, MessageLite var2, Schema var3) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2, var3);
      }

      public void writeMessageNoTag(MessageLite var1) throws IOException {
         this.writeUInt32NoTag(var1.getSerializedSize());
         var1.writeTo((CodedOutputStream)this);
      }

      void writeMessageNoTag(MessageLite var1, Schema var2) throws IOException {
         this.writeUInt32NoTag(((AbstractMessageLite)var1).getSerializedSize(var2));
         var2.writeTo(var1, this.wrapper);
      }

      public void writeMessageSetExtension(int var1, MessageLite var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeMessage(3, var2);
         this.writeTag(1, 4);
      }

      public void writeRawBytes(ByteBuffer var1) throws IOException {
         if (var1.hasArray()) {
            this.write(var1.array(), var1.arrayOffset(), var1.capacity());
         } else {
            var1 = var1.duplicate();
            var1.clear();
            this.write(var1);
         }

      }

      public void writeRawMessageSetExtension(int var1, ByteString var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeBytes(3, var2);
         this.writeTag(1, 4);
      }

      public void writeString(int var1, String var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeStringNoTag(var2);
      }

      public void writeStringNoTag(String var1) throws IOException {
         int var2 = this.buffer.position();

         Utf8.UnpairedSurrogateException var13;
         label37: {
            IllegalArgumentException var10000;
            label36: {
               int var3;
               int var4;
               boolean var10001;
               try {
                  var3 = computeUInt32SizeNoTag(var1.length() * 3);
                  var4 = computeUInt32SizeNoTag(var1.length());
               } catch (Utf8.UnpairedSurrogateException var10) {
                  var13 = var10;
                  var10001 = false;
                  break label37;
               } catch (IllegalArgumentException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label36;
               }

               if (var4 == var3) {
                  try {
                     var4 += this.buffer.position();
                     this.buffer.position(var4);
                     this.encode(var1);
                     var3 = this.buffer.position();
                     this.buffer.position(var2);
                     this.writeUInt32NoTag(var3 - var4);
                     this.buffer.position(var3);
                     return;
                  } catch (Utf8.UnpairedSurrogateException var6) {
                     var13 = var6;
                     var10001 = false;
                     break label37;
                  } catch (IllegalArgumentException var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               } else {
                  try {
                     this.writeUInt32NoTag(Utf8.encodedLength(var1));
                     this.encode(var1);
                     return;
                  } catch (Utf8.UnpairedSurrogateException var8) {
                     var13 = var8;
                     var10001 = false;
                     break label37;
                  } catch (IllegalArgumentException var9) {
                     var10000 = var9;
                     var10001 = false;
                  }
               }
            }

            IllegalArgumentException var12 = var10000;
            throw new OutOfSpaceException(var12);
         }

         Utf8.UnpairedSurrogateException var5 = var13;
         this.buffer.position(var2);
         this.inefficientWriteStringNoTag(var1, var5);
      }

      public void writeTag(int var1, int var2) throws IOException {
         this.writeUInt32NoTag(WireFormat.makeTag(var1, var2));
      }

      public void writeUInt32(int var1, int var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeUInt32NoTag(var2);
      }

      public void writeUInt32NoTag(int var1) throws IOException {
         while(true) {
            BufferOverflowException var10000;
            boolean var10001;
            if ((var1 & -128) == 0) {
               try {
                  this.buffer.put((byte)var1);
                  return;
               } catch (BufferOverflowException var3) {
                  var10000 = var3;
                  var10001 = false;
               }
            } else {
               label19: {
                  try {
                     this.buffer.put((byte)(var1 & 127 | 128));
                  } catch (BufferOverflowException var4) {
                     var10000 = var4;
                     var10001 = false;
                     break label19;
                  }

                  var1 >>>= 7;
                  continue;
               }
            }

            BufferOverflowException var2 = var10000;
            throw new OutOfSpaceException(var2);
         }
      }

      public void writeUInt64(int var1, long var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeUInt64NoTag(var2);
      }

      public void writeUInt64NoTag(long var1) throws IOException {
         while(true) {
            BufferOverflowException var10000;
            boolean var10001;
            if ((-128L & var1) == 0L) {
               try {
                  this.buffer.put((byte)((int)var1));
                  return;
               } catch (BufferOverflowException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            } else {
               label19: {
                  try {
                     this.buffer.put((byte)((int)var1 & 127 | 128));
                  } catch (BufferOverflowException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label19;
                  }

                  var1 >>>= 7;
                  continue;
               }
            }

            BufferOverflowException var3 = var10000;
            throw new OutOfSpaceException(var3);
         }
      }
   }

   private static final class UnsafeDirectNioEncoder extends CodedOutputStream {
      private final long address;
      private final ByteBuffer buffer;
      private final long initialPosition;
      private final long limit;
      private final long oneVarintLimit;
      private final ByteBuffer originalBuffer;
      private long position;

      UnsafeDirectNioEncoder(ByteBuffer var1) {
         super(null);
         this.originalBuffer = var1;
         this.buffer = var1.duplicate().order(ByteOrder.LITTLE_ENDIAN);
         long var4 = UnsafeUtil.addressOffset(var1);
         this.address = var4;
         long var2 = (long)var1.position() + var4;
         this.initialPosition = var2;
         var4 += (long)var1.limit();
         this.limit = var4;
         this.oneVarintLimit = var4 - 10L;
         this.position = var2;
      }

      private int bufferPos(long var1) {
         return (int)(var1 - this.address);
      }

      static boolean isSupported() {
         return UnsafeUtil.hasUnsafeByteBufferOperations();
      }

      private void repositionBuffer(long var1) {
         this.buffer.position(this.bufferPos(var1));
      }

      public void flush() {
         this.originalBuffer.position(this.bufferPos(this.position));
      }

      public int getTotalBytesWritten() {
         return (int)(this.position - this.initialPosition);
      }

      public int spaceLeft() {
         return (int)(this.limit - this.position);
      }

      public void write(byte var1) throws IOException {
         long var2 = this.position;
         if (var2 < this.limit) {
            this.position = 1L + var2;
            UnsafeUtil.putByte(var2, var1);
         } else {
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1));
         }
      }

      public void write(ByteBuffer var1) throws IOException {
         try {
            int var2 = var1.remaining();
            this.repositionBuffer(this.position);
            this.buffer.put(var1);
            this.position += (long)var2;
         } catch (BufferOverflowException var3) {
            throw new OutOfSpaceException(var3);
         }
      }

      public void write(byte[] var1, int var2, int var3) throws IOException {
         if (var1 != null && var2 >= 0 && var3 >= 0 && var1.length - var3 >= var2) {
            long var4 = this.limit;
            long var8 = (long)var3;
            long var6 = this.position;
            if (var4 - var8 >= var6) {
               UnsafeUtil.copyMemory(var1, (long)var2, var6, var8);
               this.position += var8;
               return;
            }
         }

         Objects.requireNonNull(var1, "value");
         throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, var3));
      }

      public void writeBool(int var1, boolean var2) throws IOException {
         this.writeTag(var1, 0);
         this.write((byte)var2);
      }

      public void writeByteArray(int var1, byte[] var2) throws IOException {
         this.writeByteArray(var1, var2, 0, var2.length);
      }

      public void writeByteArray(int var1, byte[] var2, int var3, int var4) throws IOException {
         this.writeTag(var1, 2);
         this.writeByteArrayNoTag(var2, var3, var4);
      }

      public void writeByteArrayNoTag(byte[] var1, int var2, int var3) throws IOException {
         this.writeUInt32NoTag(var3);
         this.write(var1, var2, var3);
      }

      public void writeByteBuffer(int var1, ByteBuffer var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeUInt32NoTag(var2.capacity());
         this.writeRawBytes(var2);
      }

      public void writeBytes(int var1, ByteString var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeBytesNoTag(var2);
      }

      public void writeBytesNoTag(ByteString var1) throws IOException {
         this.writeUInt32NoTag(var1.size());
         var1.writeTo((ByteOutput)this);
      }

      public void writeFixed32(int var1, int var2) throws IOException {
         this.writeTag(var1, 5);
         this.writeFixed32NoTag(var2);
      }

      public void writeFixed32NoTag(int var1) throws IOException {
         this.buffer.putInt(this.bufferPos(this.position), var1);
         this.position += 4L;
      }

      public void writeFixed64(int var1, long var2) throws IOException {
         this.writeTag(var1, 1);
         this.writeFixed64NoTag(var2);
      }

      public void writeFixed64NoTag(long var1) throws IOException {
         this.buffer.putLong(this.bufferPos(this.position), var1);
         this.position += 8L;
      }

      public void writeInt32(int var1, int var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeInt32NoTag(var2);
      }

      public void writeInt32NoTag(int var1) throws IOException {
         if (var1 >= 0) {
            this.writeUInt32NoTag(var1);
         } else {
            this.writeUInt64NoTag((long)var1);
         }

      }

      public void writeLazy(ByteBuffer var1) throws IOException {
         this.write(var1);
      }

      public void writeLazy(byte[] var1, int var2, int var3) throws IOException {
         this.write(var1, var2, var3);
      }

      public void writeMessage(int var1, MessageLite var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2);
      }

      void writeMessage(int var1, MessageLite var2, Schema var3) throws IOException {
         this.writeTag(var1, 2);
         this.writeMessageNoTag(var2, var3);
      }

      public void writeMessageNoTag(MessageLite var1) throws IOException {
         this.writeUInt32NoTag(var1.getSerializedSize());
         var1.writeTo((CodedOutputStream)this);
      }

      void writeMessageNoTag(MessageLite var1, Schema var2) throws IOException {
         this.writeUInt32NoTag(((AbstractMessageLite)var1).getSerializedSize(var2));
         var2.writeTo(var1, this.wrapper);
      }

      public void writeMessageSetExtension(int var1, MessageLite var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeMessage(3, var2);
         this.writeTag(1, 4);
      }

      public void writeRawBytes(ByteBuffer var1) throws IOException {
         if (var1.hasArray()) {
            this.write(var1.array(), var1.arrayOffset(), var1.capacity());
         } else {
            var1 = var1.duplicate();
            var1.clear();
            this.write(var1);
         }

      }

      public void writeRawMessageSetExtension(int var1, ByteString var2) throws IOException {
         this.writeTag(1, 3);
         this.writeUInt32(2, var1);
         this.writeBytes(3, var2);
         this.writeTag(1, 4);
      }

      public void writeString(int var1, String var2) throws IOException {
         this.writeTag(var1, 2);
         this.writeStringNoTag(var2);
      }

      public void writeStringNoTag(String var1) throws IOException {
         long var4 = this.position;

         Utf8.UnpairedSurrogateException var19;
         label46: {
            IllegalArgumentException var18;
            label45: {
               IndexOutOfBoundsException var10000;
               label44: {
                  int var2;
                  int var3;
                  boolean var10001;
                  try {
                     var3 = computeUInt32SizeNoTag(var1.length() * 3);
                     var2 = computeUInt32SizeNoTag(var1.length());
                  } catch (Utf8.UnpairedSurrogateException var13) {
                     var19 = var13;
                     var10001 = false;
                     break label46;
                  } catch (IllegalArgumentException var14) {
                     var18 = var14;
                     var10001 = false;
                     break label45;
                  } catch (IndexOutOfBoundsException var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label44;
                  }

                  if (var2 == var3) {
                     try {
                        var2 += this.bufferPos(this.position);
                        this.buffer.position(var2);
                        Utf8.encodeUtf8(var1, this.buffer);
                        var2 = this.buffer.position() - var2;
                        this.writeUInt32NoTag(var2);
                        this.position += (long)var2;
                        return;
                     } catch (Utf8.UnpairedSurrogateException var7) {
                        var19 = var7;
                        var10001 = false;
                        break label46;
                     } catch (IllegalArgumentException var8) {
                        var18 = var8;
                        var10001 = false;
                        break label45;
                     } catch (IndexOutOfBoundsException var9) {
                        var10000 = var9;
                        var10001 = false;
                     }
                  } else {
                     try {
                        var2 = Utf8.encodedLength(var1);
                        this.writeUInt32NoTag(var2);
                        this.repositionBuffer(this.position);
                        Utf8.encodeUtf8(var1, this.buffer);
                        this.position += (long)var2;
                        return;
                     } catch (Utf8.UnpairedSurrogateException var10) {
                        var19 = var10;
                        var10001 = false;
                        break label46;
                     } catch (IllegalArgumentException var11) {
                        var18 = var11;
                        var10001 = false;
                        break label45;
                     } catch (IndexOutOfBoundsException var12) {
                        var10000 = var12;
                        var10001 = false;
                     }
                  }
               }

               IndexOutOfBoundsException var16 = var10000;
               throw new OutOfSpaceException(var16);
            }

            IllegalArgumentException var17 = var18;
            throw new OutOfSpaceException(var17);
         }

         Utf8.UnpairedSurrogateException var6 = var19;
         this.position = var4;
         this.repositionBuffer(var4);
         this.inefficientWriteStringNoTag(var1, var6);
      }

      public void writeTag(int var1, int var2) throws IOException {
         this.writeUInt32NoTag(WireFormat.makeTag(var1, var2));
      }

      public void writeUInt32(int var1, int var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeUInt32NoTag(var2);
      }

      public void writeUInt32NoTag(int var1) throws IOException {
         int var2 = var1;
         long var3;
         if (this.position > this.oneVarintLimit) {
            while(true) {
               var3 = this.position;
               if (var3 >= this.limit) {
                  throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1));
               }

               if ((var2 & -128) == 0) {
                  this.position = 1L + var3;
                  UnsafeUtil.putByte(var3, (byte)var2);
                  return;
               }

               this.position = var3 + 1L;
               UnsafeUtil.putByte(var3, (byte)(var2 & 127 | 128));
               var2 >>>= 7;
            }
         } else {
            while((var1 & -128) != 0) {
               var3 = (long)(this.position++);
               UnsafeUtil.putByte(var3, (byte)(var1 & 127 | 128));
               var1 >>>= 7;
            }

            var3 = (long)(this.position++);
            UnsafeUtil.putByte(var3, (byte)var1);
         }
      }

      public void writeUInt64(int var1, long var2) throws IOException {
         this.writeTag(var1, 0);
         this.writeUInt64NoTag(var2);
      }

      public void writeUInt64NoTag(long var1) throws IOException {
         long var3 = var1;
         if (this.position > this.oneVarintLimit) {
            while(true) {
               var1 = this.position;
               if (var1 >= this.limit) {
                  throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", this.position, this.limit, 1));
               }

               if ((var3 & -128L) == 0L) {
                  this.position = 1L + var1;
                  UnsafeUtil.putByte(var1, (byte)((int)var3));
                  return;
               }

               this.position = var1 + 1L;
               UnsafeUtil.putByte(var1, (byte)((int)var3 & 127 | 128));
               var3 >>>= 7;
            }
         } else {
            while((var1 & -128L) != 0L) {
               var3 = (long)(this.position++);
               UnsafeUtil.putByte(var3, (byte)((int)var1 & 127 | 128));
               var1 >>>= 7;
            }

            var3 = (long)(this.position++);
            UnsafeUtil.putByte(var3, (byte)((int)var1));
         }
      }
   }
}
