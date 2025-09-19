package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

public final class CodedOutputStream {
   private final byte[] buffer;
   private final int limit;
   private final OutputStream output;
   private int position;
   private int totalBytesWritten = 0;

   private CodedOutputStream(OutputStream var1, byte[] var2) {
      this.output = var1;
      this.buffer = var2;
      this.position = 0;
      this.limit = var2.length;
   }

   public static int computeBoolSize(int var0, boolean var1) {
      return computeTagSize(var0) + computeBoolSizeNoTag(var1);
   }

   public static int computeBoolSizeNoTag(boolean var0) {
      return 1;
   }

   public static int computeByteArraySizeNoTag(byte[] var0) {
      return computeRawVarint32Size(var0.length) + var0.length;
   }

   public static int computeBytesSize(int var0, ByteString var1) {
      return computeTagSize(var0) + computeBytesSizeNoTag(var1);
   }

   public static int computeBytesSizeNoTag(ByteString var0) {
      return computeRawVarint32Size(var0.size()) + var0.size();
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

   public static int computeFixed32SizeNoTag(int var0) {
      return 4;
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

   public static int computeGroupSizeNoTag(MessageLite var0) {
      return var0.getSerializedSize();
   }

   public static int computeInt32Size(int var0, int var1) {
      return computeTagSize(var0) + computeInt32SizeNoTag(var1);
   }

   public static int computeInt32SizeNoTag(int var0) {
      return var0 >= 0 ? computeRawVarint32Size(var0) : 10;
   }

   public static int computeInt64SizeNoTag(long var0) {
      return computeRawVarint64Size(var0);
   }

   public static int computeLazyFieldSizeNoTag(LazyFieldLite var0) {
      int var1 = var0.getSerializedSize();
      return computeRawVarint32Size(var1) + var1;
   }

   public static int computeMessageSize(int var0, MessageLite var1) {
      return computeTagSize(var0) + computeMessageSizeNoTag(var1);
   }

   public static int computeMessageSizeNoTag(MessageLite var0) {
      int var1 = var0.getSerializedSize();
      return computeRawVarint32Size(var1) + var1;
   }

   static int computePreferredBufferSize(int var0) {
      return var0 > 4096 ? 4096 : var0;
   }

   public static int computeRawVarint32Size(int var0) {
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

   public static int computeRawVarint64Size(long var0) {
      if ((-128L & var0) == 0L) {
         return 1;
      } else if ((-16384L & var0) == 0L) {
         return 2;
      } else if ((-2097152L & var0) == 0L) {
         return 3;
      } else if ((-268435456L & var0) == 0L) {
         return 4;
      } else if ((-34359738368L & var0) == 0L) {
         return 5;
      } else if ((-4398046511104L & var0) == 0L) {
         return 6;
      } else if ((-562949953421312L & var0) == 0L) {
         return 7;
      } else if ((-72057594037927936L & var0) == 0L) {
         return 8;
      } else {
         return (var0 & Long.MIN_VALUE) == 0L ? 9 : 10;
      }
   }

   public static int computeSFixed32SizeNoTag(int var0) {
      return 4;
   }

   public static int computeSFixed64SizeNoTag(long var0) {
      return 8;
   }

   public static int computeSInt32SizeNoTag(int var0) {
      return computeRawVarint32Size(encodeZigZag32(var0));
   }

   public static int computeSInt64Size(int var0, long var1) {
      return computeTagSize(var0) + computeSInt64SizeNoTag(var1);
   }

   public static int computeSInt64SizeNoTag(long var0) {
      return computeRawVarint64Size(encodeZigZag64(var0));
   }

   public static int computeStringSizeNoTag(String var0) {
      int var1;
      int var2;
      try {
         byte[] var4 = var0.getBytes("UTF-8");
         var1 = computeRawVarint32Size(var4.length);
         var2 = var4.length;
      } catch (UnsupportedEncodingException var3) {
         throw new RuntimeException("UTF-8 not supported.", var3);
      }

      return var1 + var2;
   }

   public static int computeTagSize(int var0) {
      return computeRawVarint32Size(WireFormat.makeTag(var0, 0));
   }

   public static int computeUInt32SizeNoTag(int var0) {
      return computeRawVarint32Size(var0);
   }

   public static int computeUInt64SizeNoTag(long var0) {
      return computeRawVarint64Size(var0);
   }

   public static int encodeZigZag32(int var0) {
      return var0 >> 31 ^ var0 << 1;
   }

   public static long encodeZigZag64(long var0) {
      return var0 >> 63 ^ var0 << 1;
   }

   public static CodedOutputStream newInstance(OutputStream var0, int var1) {
      return new CodedOutputStream(var0, new byte[var1]);
   }

   private void refreshBuffer() throws IOException {
      OutputStream var1 = this.output;
      if (var1 != null) {
         var1.write(this.buffer, 0, this.position);
         this.position = 0;
      } else {
         throw new OutOfSpaceException();
      }
   }

   public void flush() throws IOException {
      if (this.output != null) {
         this.refreshBuffer();
      }

   }

   public void writeBool(int var1, boolean var2) throws IOException {
      this.writeTag(var1, 0);
      this.writeBoolNoTag(var2);
   }

   public void writeBoolNoTag(boolean var1) throws IOException {
      this.writeRawByte((int)var1);
   }

   public void writeByteArrayNoTag(byte[] var1) throws IOException {
      this.writeRawVarint32(var1.length);
      this.writeRawBytes(var1);
   }

   public void writeBytes(int var1, ByteString var2) throws IOException {
      this.writeTag(var1, 2);
      this.writeBytesNoTag(var2);
   }

   public void writeBytesNoTag(ByteString var1) throws IOException {
      this.writeRawVarint32(var1.size());
      this.writeRawBytes(var1);
   }

   public void writeDouble(int var1, double var2) throws IOException {
      this.writeTag(var1, 1);
      this.writeDoubleNoTag(var2);
   }

   public void writeDoubleNoTag(double var1) throws IOException {
      this.writeRawLittleEndian64(Double.doubleToRawLongBits(var1));
   }

   public void writeEnum(int var1, int var2) throws IOException {
      this.writeTag(var1, 0);
      this.writeEnumNoTag(var2);
   }

   public void writeEnumNoTag(int var1) throws IOException {
      this.writeInt32NoTag(var1);
   }

   public void writeFixed32NoTag(int var1) throws IOException {
      this.writeRawLittleEndian32(var1);
   }

   public void writeFixed64NoTag(long var1) throws IOException {
      this.writeRawLittleEndian64(var1);
   }

   public void writeFloat(int var1, float var2) throws IOException {
      this.writeTag(var1, 5);
      this.writeFloatNoTag(var2);
   }

   public void writeFloatNoTag(float var1) throws IOException {
      this.writeRawLittleEndian32(Float.floatToRawIntBits(var1));
   }

   public void writeGroup(int var1, MessageLite var2) throws IOException {
      this.writeTag(var1, 3);
      this.writeGroupNoTag(var2);
      this.writeTag(var1, 4);
   }

   public void writeGroupNoTag(MessageLite var1) throws IOException {
      var1.writeTo(this);
   }

   public void writeInt32(int var1, int var2) throws IOException {
      this.writeTag(var1, 0);
      this.writeInt32NoTag(var2);
   }

   public void writeInt32NoTag(int var1) throws IOException {
      if (var1 >= 0) {
         this.writeRawVarint32(var1);
      } else {
         this.writeRawVarint64((long)var1);
      }

   }

   public void writeInt64NoTag(long var1) throws IOException {
      this.writeRawVarint64(var1);
   }

   public void writeMessage(int var1, MessageLite var2) throws IOException {
      this.writeTag(var1, 2);
      this.writeMessageNoTag(var2);
   }

   public void writeMessageNoTag(MessageLite var1) throws IOException {
      this.writeRawVarint32(var1.getSerializedSize());
      var1.writeTo(this);
   }

   public void writeMessageSetExtension(int var1, MessageLite var2) throws IOException {
      this.writeTag(1, 3);
      this.writeUInt32(2, var1);
      this.writeMessage(3, var2);
      this.writeTag(1, 4);
   }

   public void writeRawByte(byte var1) throws IOException {
      if (this.position == this.limit) {
         this.refreshBuffer();
      }

      byte[] var3 = this.buffer;
      int var2 = this.position++;
      var3[var2] = var1;
      ++this.totalBytesWritten;
   }

   public void writeRawByte(int var1) throws IOException {
      this.writeRawByte((byte)var1);
   }

   public void writeRawBytes(ByteString var1) throws IOException {
      this.writeRawBytes((ByteString)var1, 0, var1.size());
   }

   public void writeRawBytes(ByteString var1, int var2, int var3) throws IOException {
      int var4 = this.limit;
      int var5 = this.position;
      if (var4 - var5 >= var3) {
         var1.copyTo(this.buffer, var2, var5, var3);
         this.position += var3;
         this.totalBytesWritten += var3;
      } else {
         var4 -= var5;
         var1.copyTo(this.buffer, var2, var5, var4);
         var2 += var4;
         var3 -= var4;
         this.position = this.limit;
         this.totalBytesWritten += var4;
         this.refreshBuffer();
         if (var3 <= this.limit) {
            var1.copyTo(this.buffer, var2, 0, var3);
            this.position = var3;
         } else {
            var1.writeTo(this.output, var2, var3);
         }

         this.totalBytesWritten += var3;
      }

   }

   public void writeRawBytes(byte[] var1) throws IOException {
      this.writeRawBytes((byte[])var1, 0, var1.length);
   }

   public void writeRawBytes(byte[] var1, int var2, int var3) throws IOException {
      int var4 = this.limit;
      int var5 = this.position;
      if (var4 - var5 >= var3) {
         System.arraycopy(var1, var2, this.buffer, var5, var3);
         this.position += var3;
         this.totalBytesWritten += var3;
      } else {
         var4 -= var5;
         System.arraycopy(var1, var2, this.buffer, var5, var4);
         var2 += var4;
         var3 -= var4;
         this.position = this.limit;
         this.totalBytesWritten += var4;
         this.refreshBuffer();
         if (var3 <= this.limit) {
            System.arraycopy(var1, var2, this.buffer, 0, var3);
            this.position = var3;
         } else {
            this.output.write(var1, var2, var3);
         }

         this.totalBytesWritten += var3;
      }

   }

   public void writeRawLittleEndian32(int var1) throws IOException {
      this.writeRawByte(var1 & 255);
      this.writeRawByte(var1 >> 8 & 255);
      this.writeRawByte(var1 >> 16 & 255);
      this.writeRawByte(var1 >> 24 & 255);
   }

   public void writeRawLittleEndian64(long var1) throws IOException {
      this.writeRawByte((int)var1 & 255);
      this.writeRawByte((int)(var1 >> 8) & 255);
      this.writeRawByte((int)(var1 >> 16) & 255);
      this.writeRawByte((int)(var1 >> 24) & 255);
      this.writeRawByte((int)(var1 >> 32) & 255);
      this.writeRawByte((int)(var1 >> 40) & 255);
      this.writeRawByte((int)(var1 >> 48) & 255);
      this.writeRawByte((int)(var1 >> 56) & 255);
   }

   public void writeRawVarint32(int var1) throws IOException {
      while((var1 & -128) != 0) {
         this.writeRawByte(var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.writeRawByte(var1);
   }

   public void writeRawVarint64(long var1) throws IOException {
      while((-128L & var1) != 0L) {
         this.writeRawByte((int)var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.writeRawByte((int)var1);
   }

   public void writeSFixed32NoTag(int var1) throws IOException {
      this.writeRawLittleEndian32(var1);
   }

   public void writeSFixed64NoTag(long var1) throws IOException {
      this.writeRawLittleEndian64(var1);
   }

   public void writeSInt32NoTag(int var1) throws IOException {
      this.writeRawVarint32(encodeZigZag32(var1));
   }

   public void writeSInt64(int var1, long var2) throws IOException {
      this.writeTag(var1, 0);
      this.writeSInt64NoTag(var2);
   }

   public void writeSInt64NoTag(long var1) throws IOException {
      this.writeRawVarint64(encodeZigZag64(var1));
   }

   public void writeStringNoTag(String var1) throws IOException {
      byte[] var2 = var1.getBytes("UTF-8");
      this.writeRawVarint32(var2.length);
      this.writeRawBytes(var2);
   }

   public void writeTag(int var1, int var2) throws IOException {
      this.writeRawVarint32(WireFormat.makeTag(var1, var2));
   }

   public void writeUInt32(int var1, int var2) throws IOException {
      this.writeTag(var1, 0);
      this.writeUInt32NoTag(var2);
   }

   public void writeUInt32NoTag(int var1) throws IOException {
      this.writeRawVarint32(var1);
   }

   public void writeUInt64NoTag(long var1) throws IOException {
      this.writeRawVarint64(var1);
   }

   public static class OutOfSpaceException extends IOException {
      OutOfSpaceException() {
         super("CodedOutputStream was writing to a flat byte array and ran out of space.");
      }
   }
}
