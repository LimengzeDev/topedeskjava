package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import okio.internal._BufferKt;

@Metadata(
   d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u0001H\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J(\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020'H\u0016J \u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020'2\u0006\u0010 \u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0018\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010%\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u0014H\u0016J\b\u0010+\u001a\u00020'H\u0016J\u0010\u0010+\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010,\u001a\u00020\u0018H\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010-\u001a\u00020\u0012H\u0016J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020'H\u0016J\u0018\u0010.\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010/\u001a\u00020\u0012H\u0016J\b\u00100\u001a\u00020\"H\u0016J\b\u00101\u001a\u00020\"H\u0016J\b\u00102\u001a\u00020\u0012H\u0016J\b\u00103\u001a\u00020\u0012H\u0016J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0016J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\u0018\u00107\u001a\u0002082\u0006\u0010#\u001a\u00020\u00122\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000208H\u0016J\u0010\u0010;\u001a\u0002082\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010<\u001a\u00020\"H\u0016J\n\u0010=\u001a\u0004\u0018\u000108H\u0016J\b\u0010>\u001a\u000208H\u0016J\u0010\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020\u0012H\u0016J\u0010\u0010@\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010A\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0012H\u0016J\b\u0010F\u001a\u00020GH\u0016J\b\u0010H\u001a\u000208H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006I"},
   d2 = {"Lokio/RealBufferedSource;", "Lokio/BufferedSource;", "source", "Lokio/Source;", "(Lokio/Source;)V", "buffer", "Lokio/Buffer;", "getBuffer$annotations", "()V", "getBuffer", "()Lokio/Buffer;", "bufferField", "closed", "", "close", "", "exhausted", "indexOf", "", "b", "", "fromIndex", "toIndex", "bytes", "Lokio/ByteString;", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "peek", "rangeEquals", "offset", "bytesOffset", "", "byteCount", "read", "sink", "Ljava/nio/ByteBuffer;", "", "readAll", "Lokio/Sink;", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", "", "readShortLe", "readString", "", "charset", "Ljava/nio/charset/Charset;", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lokio/Options;", "skip", "timeout", "Lokio/Timeout;", "toString", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class RealBufferedSource implements BufferedSource {
   public final Buffer bufferField;
   public boolean closed;
   public final Source source;

   public RealBufferedSource(Source var1) {
      Intrinsics.checkNotNullParameter(var1, "source");
      super();
      this.source = var1;
      this.bufferField = new Buffer();
   }

   // $FF: synthetic method
   public static void getBuffer$annotations() {
   }

   public Buffer buffer() {
      return this.bufferField;
   }

   public void close() {
      if (!this.closed) {
         this.closed = true;
         this.source.close();
         this.bufferField.clear();
      }

   }

   public boolean exhausted() {
      boolean var2 = this.closed;
      boolean var1 = true;
      if (!(var2 ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         if (!this.bufferField.exhausted() || this.source.read(this.bufferField, 8192L) != -1L) {
            var1 = false;
         }

         return var1;
      }
   }

   public Buffer getBuffer() {
      return this.bufferField;
   }

   public long indexOf(byte var1) {
      return this.indexOf(var1, 0L, Long.MAX_VALUE);
   }

   public long indexOf(byte var1, long var2) {
      return this.indexOf(var1, var2, Long.MAX_VALUE);
   }

   public long indexOf(byte var1, long var2, long var4) {
      boolean var7 = this.closed;
      boolean var6 = true;
      if (!(var7 ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         if (0L > var2 || var2 > var4) {
            var6 = false;
         }

         if (!var6) {
            StringBuilder var14 = new StringBuilder();
            var14.append("fromIndex=");
            var14.append(var2);
            var14.append(" toIndex=");
            var14.append(var4);
            throw (Throwable)(new IllegalArgumentException(var14.toString().toString()));
         } else {
            long var8;
            while(true) {
               long var10 = -1L;
               var8 = var10;
               if (var2 >= var4) {
                  break;
               }

               var8 = this.bufferField.indexOf(var1, var2, var4);
               if (var8 != -1L) {
                  break;
               }

               long var12 = this.bufferField.size();
               var8 = var10;
               if (var12 >= var4) {
                  break;
               }

               if (this.source.read(this.bufferField, 8192L) == -1L) {
                  var8 = var10;
                  break;
               }

               var2 = Math.max(var2, var12);
            }

            return var8;
         }
      }
   }

   public long indexOf(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return this.indexOf(var1, 0L);
   }

   public long indexOf(ByteString var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      if (!(this.closed ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         while(true) {
            long var4 = this.bufferField.indexOf(var1, var2);
            if (var4 != -1L) {
               var2 = var4;
               break;
            }

            var4 = this.bufferField.size();
            if (this.source.read(this.bufferField, 8192L) == -1L) {
               var2 = -1L;
               break;
            }

            var2 = Math.max(var2, var4 - (long)var1.size() + 1L);
         }

         return var2;
      }
   }

   public long indexOfElement(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "targetBytes");
      return this.indexOfElement(var1, 0L);
   }

   public long indexOfElement(ByteString var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "targetBytes");
      if (!(this.closed ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         while(true) {
            long var4 = this.bufferField.indexOfElement(var1, var2);
            if (var4 != -1L) {
               var2 = var4;
               break;
            }

            var4 = this.bufferField.size();
            if (this.source.read(this.bufferField, 8192L) == -1L) {
               var2 = -1L;
               break;
            }

            var2 = Math.max(var2, var4);
         }

         return var2;
      }
   }

   public InputStream inputStream() {
      return (InputStream)(new InputStream(this) {
         final RealBufferedSource this$0;

         {
            this.this$0 = var1;
         }

         public int available() {
            if (!this.this$0.closed) {
               return (int)Math.min(this.this$0.bufferField.size(), (long)Integer.MAX_VALUE);
            } else {
               throw new IOException("closed");
            }
         }

         public void close() {
            this.this$0.close();
         }

         public int read() {
            if (!this.this$0.closed) {
               return this.this$0.bufferField.size() == 0L && this.this$0.source.read(this.this$0.bufferField, 8192L) == -1L ? -1 : this.this$0.bufferField.readByte() & 255;
            } else {
               throw new IOException("closed");
            }
         }

         public int read(byte[] var1, int var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "data");
            if (!this.this$0.closed) {
               _UtilKt.checkOffsetAndCount((long)var1.length, (long)var2, (long)var3);
               return this.this$0.bufferField.size() == 0L && this.this$0.source.read(this.this$0.bufferField, 8192L) == -1L ? -1 : this.this$0.bufferField.read(var1, var2, var3);
            } else {
               throw new IOException("closed");
            }
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.this$0);
            var1.append(".inputStream()");
            return var1.toString();
         }
      });
   }

   public boolean isOpen() {
      return this.closed ^ true;
   }

   public BufferedSource peek() {
      return Okio.buffer((Source)(new PeekSource((BufferedSource)this)));
   }

   public boolean rangeEquals(long var1, ByteString var3) {
      Intrinsics.checkNotNullParameter(var3, "bytes");
      return this.rangeEquals(var1, var3, 0, var3.size());
   }

   public boolean rangeEquals(long var1, ByteString var3, int var4, int var5) {
      Intrinsics.checkNotNullParameter(var3, "bytes");
      boolean var8 = this.closed;
      boolean var9 = true;
      if (!(var8 ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         if (var1 >= 0L && var4 >= 0 && var5 >= 0 && var3.size() - var4 >= var5) {
            var8 = var9;
            if (var5 <= 0) {
               return var8;
            }

            int var6 = 0;

            while(true) {
               int var7 = var6 + 1;
               long var10 = (long)var6 + var1;
               if (!this.request(1L + var10) || this.bufferField.getByte(var10) != var3.getByte(var6 + var4)) {
                  break;
               }

               if (var7 >= var5) {
                  var8 = var9;
                  return var8;
               }

               var6 = var7;
            }
         }

         var8 = false;
         return var8;
      }
   }

   public int read(ByteBuffer var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      return this.bufferField.size() == 0L && this.source.read(this.bufferField, 8192L) == -1L ? -1 : this.bufferField.read(var1);
   }

   public int read(byte[] var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      return this.read(var1, 0, var1.length);
   }

   public int read(byte[] var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var4 = (long)var1.length;
      long var8 = (long)var2;
      long var6 = (long)var3;
      _UtilKt.checkOffsetAndCount(var4, var8, var6);
      if (this.bufferField.size() == 0L && this.source.read(this.bufferField, 8192L) == -1L) {
         var2 = -1;
      } else {
         var3 = (int)Math.min(var6, this.bufferField.size());
         var2 = this.bufferField.read(var1, var2, var3);
      }

      return var2;
   }

   public long read(Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      boolean var4;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (!(true ^ this.closed)) {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         } else {
            long var7 = this.bufferField.size();
            long var5 = -1L;
            if (var7 == 0L && this.source.read(this.bufferField, 8192L) == -1L) {
               var2 = var5;
            } else {
               var2 = Math.min(var2, this.bufferField.size());
               var2 = this.bufferField.read(var1, var2);
            }

            return var2;
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString()));
      }
   }

   public long readAll(Sink var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var2 = 0L;

      long var4;
      while(this.source.read(this.bufferField, 8192L) != -1L) {
         var4 = this.bufferField.completeSegmentByteCount();
         if (var4 > 0L) {
            var2 += var4;
            var1.write(this.bufferField, var4);
         }
      }

      var4 = var2;
      if (this.bufferField.size() > 0L) {
         var4 = var2 + this.bufferField.size();
         Buffer var6 = this.bufferField;
         var1.write(var6, var6.size());
      }

      return var4;
   }

   public byte readByte() {
      this.require(1L);
      return this.bufferField.readByte();
   }

   public byte[] readByteArray() {
      this.bufferField.writeAll(this.source);
      return this.bufferField.readByteArray();
   }

   public byte[] readByteArray(long var1) {
      this.require(var1);
      return this.bufferField.readByteArray(var1);
   }

   public ByteString readByteString() {
      this.bufferField.writeAll(this.source);
      return this.bufferField.readByteString();
   }

   public ByteString readByteString(long var1) {
      this.require(var1);
      return this.bufferField.readByteString(var1);
   }

   public long readDecimalLong() {
      this.require(1L);
      long var3 = 0L;

      while(true) {
         long var5 = var3 + 1L;
         if (!this.request(var5)) {
            break;
         }

         byte var1 = this.bufferField.getByte(var3);
         if (var1 < (byte)48 || var1 > (byte)57) {
            long var8;
            int var2 = (var8 = var3 - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
            if (var2 != 0 || var1 != (byte)45) {
               if (var2 == 0) {
                  String var7 = Integer.toString(var1, CharsKt.checkRadix(CharsKt.checkRadix(16)));
                  Intrinsics.checkNotNullExpressionValue(var7, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                  throw new NumberFormatException(Intrinsics.stringPlus("Expected a digit or '-' but was 0x", var7));
               }
               break;
            }
         }

         var3 = var5;
      }

      return this.bufferField.readDecimalLong();
   }

   public void readFully(Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");

      try {
         this.require(var2);
      } catch (EOFException var5) {
         var1.writeAll((Source)this.bufferField);
         throw var5;
      }

      this.bufferField.readFully(var1, var2);
   }

   public void readFully(byte[] var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");

      try {
         this.require((long)var1.length);
      } catch (EOFException var6) {
         int var3;
         for(int var2 = 0; this.bufferField.size() > 0L; var2 += var3) {
            Buffer var5 = this.bufferField;
            var3 = var5.read(var1, var2, (int)var5.size());
            if (var3 == -1) {
               throw new AssertionError();
            }
         }

         throw var6;
      }

      this.bufferField.readFully(var1);
   }

   public long readHexadecimalUnsignedLong() {
      this.require(1L);
      int var1 = 0;

      while(true) {
         int var2 = var1 + 1;
         if (!this.request((long)var2)) {
            break;
         }

         byte var3 = this.bufferField.getByte((long)var1);
         if ((var3 < (byte)48 || var3 > (byte)57) && (var3 < (byte)97 || var3 > (byte)102) && (var3 < (byte)65 || var3 > (byte)70)) {
            if (var1 == 0) {
               String var4 = Integer.toString(var3, CharsKt.checkRadix(CharsKt.checkRadix(16)));
               Intrinsics.checkNotNullExpressionValue(var4, "java.lang.Integer.toStri…(this, checkRadix(radix))");
               throw new NumberFormatException(Intrinsics.stringPlus("Expected leading [0-9a-fA-F] character but was 0x", var4));
            }
            break;
         }

         var1 = var2;
      }

      return this.bufferField.readHexadecimalUnsignedLong();
   }

   public int readInt() {
      this.require(4L);
      return this.bufferField.readInt();
   }

   public int readIntLe() {
      this.require(4L);
      return this.bufferField.readIntLe();
   }

   public long readLong() {
      this.require(8L);
      return this.bufferField.readLong();
   }

   public long readLongLe() {
      this.require(8L);
      return this.bufferField.readLongLe();
   }

   public short readShort() {
      this.require(2L);
      return this.bufferField.readShort();
   }

   public short readShortLe() {
      this.require(2L);
      return this.bufferField.readShortLe();
   }

   public String readString(long var1, Charset var3) {
      Intrinsics.checkNotNullParameter(var3, "charset");
      this.require(var1);
      return this.bufferField.readString(var1, var3);
   }

   public String readString(Charset var1) {
      Intrinsics.checkNotNullParameter(var1, "charset");
      this.bufferField.writeAll(this.source);
      return this.bufferField.readString(var1);
   }

   public String readUtf8() {
      this.bufferField.writeAll(this.source);
      return this.bufferField.readUtf8();
   }

   public String readUtf8(long var1) {
      this.require(var1);
      return this.bufferField.readUtf8(var1);
   }

   public int readUtf8CodePoint() {
      this.require(1L);
      byte var1 = this.bufferField.getByte(0L);
      if ((var1 & 224) == 192) {
         this.require(2L);
      } else if ((var1 & 240) == 224) {
         this.require(3L);
      } else if ((var1 & 248) == 240) {
         this.require(4L);
      }

      return this.bufferField.readUtf8CodePoint();
   }

   public String readUtf8Line() {
      long var1 = this.indexOf((byte)10);
      String var3;
      if (var1 == -1L) {
         if (this.bufferField.size() != 0L) {
            var3 = this.readUtf8(this.bufferField.size());
         } else {
            var3 = null;
            String var4 = (String)null;
         }
      } else {
         var3 = _BufferKt.readUtf8Line(this.bufferField, var1);
      }

      return var3;
   }

   public String readUtf8LineStrict() {
      return this.readUtf8LineStrict(Long.MAX_VALUE);
   }

   public String readUtf8LineStrict(long var1) {
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         long var5;
         if (var1 == Long.MAX_VALUE) {
            var5 = Long.MAX_VALUE;
         } else {
            var5 = var1 + 1L;
         }

         byte var3 = (byte)10;
         long var7 = this.indexOf(var3, 0L, var5);
         String var9;
         if (var7 != -1L) {
            var9 = _BufferKt.readUtf8Line(this.bufferField, var7);
         } else {
            if (var5 >= Long.MAX_VALUE || !this.request(var5) || this.bufferField.getByte(var5 - 1L) != (byte)13 || !this.request(1L + var5) || this.bufferField.getByte(var5) != var3) {
               Buffer var12 = new Buffer();
               Buffer var10 = this.bufferField;
               var5 = var10.size();
               var10.copyTo(var12, 0L, Math.min((long)32, var5));
               StringBuilder var11 = new StringBuilder();
               var11.append("\\n not found: limit=");
               var11.append(Math.min(this.bufferField.size(), var1));
               var11.append(" content=");
               var11.append(var12.readByteString().hex());
               var11.append('…');
               throw new EOFException(var11.toString());
            }

            var9 = _BufferKt.readUtf8Line(this.bufferField, var5);
         }

         return var9;
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("limit < 0: ", var1).toString()));
      }
   }

   public boolean request(long var1) {
      boolean var4 = false;
      boolean var3;
      if (var1 >= 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var1).toString()));
      } else if (!(this.closed ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         do {
            if (this.bufferField.size() >= var1) {
               var4 = true;
               break;
            }
         } while(this.source.read(this.bufferField, 8192L) != -1L);

         return var4;
      }
   }

   public void require(long var1) {
      if (!this.request(var1)) {
         throw new EOFException();
      }
   }

   public int select(Options var1) {
      Intrinsics.checkNotNullParameter(var1, "options");
      if (!(this.closed ^ true)) {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      } else {
         int var2;
         while(true) {
            var2 = _BufferKt.selectPrefix(this.bufferField, var1, true);
            if (var2 != -2) {
               if (var2 != -1) {
                  int var3 = var1.getByteStrings$okio()[var2].size();
                  this.bufferField.skip((long)var3);
                  break;
               }
            } else if (this.source.read(this.bufferField, 8192L) != -1L) {
               continue;
            }

            var2 = -1;
            break;
         }

         return var2;
      }
   }

   public void skip(long var1) {
      if (this.closed ^ true) {
         while(var1 > 0L) {
            if (this.bufferField.size() == 0L && this.source.read(this.bufferField, 8192L) == -1L) {
               throw new EOFException();
            }

            long var3 = Math.min(var1, this.bufferField.size());
            this.bufferField.skip(var3);
            var1 -= var3;
         }

      } else {
         throw (Throwable)(new IllegalStateException("closed".toString()));
      }
   }

   public Timeout timeout() {
      return this.source.timeout();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("buffer(");
      var1.append(this.source);
      var1.append(')');
      return var1.toString();
   }
}
