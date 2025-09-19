package okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.MessageDigest;
import java.util.Objects;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.internal._BufferKt;

@Metadata(
   d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0090\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0000H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0000H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\u0000J$\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\fJ \u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0000H\u0016J\b\u0010!\u001a\u00020\u0000H\u0016J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020#H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\fH\u0087\u0002¢\u0006\u0002\b+J\u0015\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\fH\u0007¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001dH\u0002J\u000e\u00102\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00103\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u000e\u00104\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001dJ\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)H\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\fH\u0016J \u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fH\u0016J\u0010\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J\u0018\u00105\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001dH\u0016J\u0018\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\fH\u0016J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020#H\u0016J\u0006\u0010?\u001a\u00020\u001dJ\b\u0010@\u001a\u00020\u0019H\u0016J\b\u0010A\u001a\u00020\u0001H\u0016J\u0018\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001dH\u0016J(\u0010B\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020FH\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020GH\u0016J \u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010H\u001a\u00020\f2\u0006\u0010E\u001a\u00020IH\u0016J\u0012\u0010J\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010M\u001a\u00020)H\u0016J\b\u0010N\u001a\u00020GH\u0016J\u0010\u0010N\u001a\u00020G2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010O\u001a\u00020\u001dH\u0016J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010P\u001a\u00020\fH\u0016J\u000e\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=J\u0016\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\fJ \u0010Q\u001a\u00020\u00122\u0006\u0010R\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010S\u001a\u00020#H\u0002J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020GH\u0016J\u0018\u0010T\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010U\u001a\u00020\fH\u0016J\b\u0010V\u001a\u00020/H\u0016J\b\u0010W\u001a\u00020/H\u0016J\b\u0010X\u001a\u00020\fH\u0016J\b\u0010Y\u001a\u00020\fH\u0016J\b\u0010Z\u001a\u00020[H\u0016J\b\u0010\\\u001a\u00020[H\u0016J\u0010\u0010]\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J\u0018\u0010]\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010^\u001a\u00020_H\u0016J\u0012\u0010`\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020KH\u0007J\b\u0010a\u001a\u00020\u001fH\u0016J\u0010\u0010a\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\b\u0010b\u001a\u00020/H\u0016J\n\u0010c\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010d\u001a\u00020\u001fH\u0016J\u0010\u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020\fH\u0016J\u0010\u0010f\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010g\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010h\u001a\u00020/2\u0006\u0010i\u001a\u00020jH\u0016J\u0006\u0010k\u001a\u00020\u001dJ\u0006\u0010l\u001a\u00020\u001dJ\u0006\u0010m\u001a\u00020\u001dJ\r\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0002\bnJ\u0010\u0010o\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0006\u0010p\u001a\u00020\u001dJ\u000e\u0010p\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020/J\b\u0010q\u001a\u00020rH\u0016J\b\u0010s\u001a\u00020\u001fH\u0016J\u0015\u0010t\u001a\u00020\n2\u0006\u0010u\u001a\u00020/H\u0000¢\u0006\u0002\bvJ\u0010\u0010w\u001a\u00020/2\u0006\u0010x\u001a\u00020FH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020GH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020G2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001dH\u0016J \u0010w\u001a\u00020\u00002\u0006\u0010y\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020/H\u0016J\u0018\u0010w\u001a\u00020\u00002\u0006\u0010x\u001a\u00020z2\u0006\u0010\u001b\u001a\u00020\fH\u0016J\u0010\u0010{\u001a\u00020\f2\u0006\u0010x\u001a\u00020zH\u0016J\u0010\u0010|\u001a\u00020\u00002\u0006\u00106\u001a\u00020/H\u0016J\u0010\u0010}\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0010\u0010\u007f\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0080\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0082\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020/H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0011\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\fH\u0016J\u0012\u0010\u0085\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020/H\u0016J\u0012\u0010\u0087\u0001\u001a\u00020\u00002\u0007\u0010\u0086\u0001\u001a\u00020/H\u0016J\u001a\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020_H\u0016J,\u0010\u0088\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u008b\u0001\u001a\u00020/2\u0006\u0010^\u001a\u00020_H\u0016J\u001b\u0010\u008c\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007J\u0012\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001fH\u0016J$\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u008b\u0001\u001a\u00020/H\u0016J\u0012\u0010\u008e\u0001\u001a\u00020\u00002\u0007\u0010\u008f\u0001\u001a\u00020/H\u0016R\u0014\u0010\u0006\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0091\u0001"},
   d2 = {"Lokio/Buffer;", "Lokio/BufferedSource;", "Lokio/BufferedSink;", "", "Ljava/nio/channels/ByteChannel;", "()V", "buffer", "getBuffer", "()Lokio/Buffer;", "head", "Lokio/Segment;", "<set-?>", "", "size", "()J", "setSize$okio", "(J)V", "clear", "", "clone", "close", "completeSegmentByteCount", "copy", "copyTo", "out", "Ljava/io/OutputStream;", "offset", "byteCount", "digest", "Lokio/ByteString;", "algorithm", "", "emit", "emitCompleteSegments", "equals", "", "other", "", "exhausted", "flush", "get", "", "pos", "getByte", "index", "-deprecated_getByte", "hashCode", "", "hmac", "key", "hmacSha1", "hmacSha256", "hmacSha512", "indexOf", "b", "fromIndex", "toIndex", "bytes", "indexOfElement", "targetBytes", "inputStream", "Ljava/io/InputStream;", "isOpen", "md5", "outputStream", "peek", "rangeEquals", "bytesOffset", "read", "sink", "Ljava/nio/ByteBuffer;", "", "readAll", "Lokio/Sink;", "readAndWriteUnsafe", "Lokio/Buffer$UnsafeCursor;", "unsafeCursor", "readByte", "readByteArray", "readByteString", "readDecimalLong", "readFrom", "input", "forever", "readFully", "readHexadecimalUnsignedLong", "readInt", "readIntLe", "readLong", "readLongLe", "readShort", "", "readShortLe", "readString", "charset", "Ljava/nio/charset/Charset;", "readUnsafe", "readUtf8", "readUtf8CodePoint", "readUtf8Line", "readUtf8LineStrict", "limit", "request", "require", "select", "options", "Lokio/Options;", "sha1", "sha256", "sha512", "-deprecated_size", "skip", "snapshot", "timeout", "Lokio/Timeout;", "toString", "writableSegment", "minimumCapacity", "writableSegment$okio", "write", "source", "byteString", "Lokio/Source;", "writeAll", "writeByte", "writeDecimalLong", "v", "writeHexadecimalUnsignedLong", "writeInt", "i", "writeIntLe", "writeLong", "writeLongLe", "writeShort", "s", "writeShortLe", "writeString", "string", "beginIndex", "endIndex", "writeTo", "writeUtf8", "writeUtf8CodePoint", "codePoint", "UnsafeCursor", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
   public Segment head;
   private long size;

   // $FF: synthetic method
   public static Buffer copyTo$default(Buffer var0, OutputStream var1, long var2, long var4, int var6, Object var7) throws IOException {
      if ((var6 & 2) != 0) {
         var2 = 0L;
      }

      if ((var6 & 4) != 0) {
         var4 = var0.size - var2;
      }

      return var0.copyTo(var1, var2, var4);
   }

   // $FF: synthetic method
   public static Buffer copyTo$default(Buffer var0, Buffer var1, long var2, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0L;
      }

      return var0.copyTo(var1, var2);
   }

   // $FF: synthetic method
   public static Buffer copyTo$default(Buffer var0, Buffer var1, long var2, long var4, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = 0L;
      }

      return var0.copyTo(var1, var2, var4);
   }

   private final ByteString digest(String var1) {
      MessageDigest var2 = MessageDigest.getInstance(var1);
      Segment var3 = this.head;
      if (var3 != null) {
         var2.update(var3.data, var3.pos, var3.limit - var3.pos);
         Segment var4 = var3.next;
         Intrinsics.checkNotNull(var4);

         while(var4 != var3) {
            var2.update(var4.data, var4.pos, var4.limit - var4.pos);
            var4 = var4.next;
            Intrinsics.checkNotNull(var4);
         }
      }

      byte[] var5 = var2.digest();
      Intrinsics.checkNotNullExpressionValue(var5, "messageDigest.digest()");
      return new ByteString(var5);
   }

   private final ByteString hmac(String var1, ByteString var2) {
      InvalidKeyException var10000;
      label39: {
         Mac var3;
         Segment var11;
         boolean var10001;
         try {
            var3 = Mac.getInstance(var1);
            SecretKeySpec var4 = new SecretKeySpec(var2.internalArray$okio(), var1);
            var3.init((Key)var4);
            var11 = this.head;
         } catch (InvalidKeyException var8) {
            var10000 = var8;
            var10001 = false;
            break label39;
         }

         if (var11 != null) {
            Segment var9;
            try {
               var3.update(var11.data, var11.pos, var11.limit - var11.pos);
               var9 = var11.next;
               Intrinsics.checkNotNull(var9);
            } catch (InvalidKeyException var7) {
               var10000 = var7;
               var10001 = false;
               break label39;
            }

            while(var9 != var11) {
               try {
                  var3.update(var9.data, var9.pos, var9.limit - var9.pos);
                  var9 = var9.next;
                  Intrinsics.checkNotNull(var9);
               } catch (InvalidKeyException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label39;
               }
            }
         }

         try {
            byte[] var12 = var3.doFinal();
            Intrinsics.checkNotNullExpressionValue(var12, "mac.doFinal()");
            ByteString var13 = new ByteString(var12);
            return var13;
         } catch (InvalidKeyException var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      InvalidKeyException var10 = var10000;
      throw new IllegalArgumentException((Throwable)var10);
   }

   // $FF: synthetic method
   public static UnsafeCursor readAndWriteUnsafe$default(Buffer var0, UnsafeCursor var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = _UtilKt.getDEFAULT__new_UnsafeCursor();
      }

      return var0.readAndWriteUnsafe(var1);
   }

   private final void readFrom(InputStream var1, long var2, boolean var4) throws IOException {
      while(var2 > 0L || var4) {
         Segment var10 = this.writableSegment$okio(1);
         int var5 = (int)Math.min(var2, (long)(8192 - var10.limit));
         var5 = var1.read(var10.data, var10.limit, var5);
         if (var5 == -1) {
            if (var10.pos == var10.limit) {
               this.head = var10.pop();
               SegmentPool.recycle(var10);
            }

            if (var4) {
               return;
            }

            throw new EOFException();
         }

         var10.limit += var5;
         long var8 = this.size;
         long var6 = (long)var5;
         this.size = var8 + var6;
         var2 -= var6;
      }

   }

   // $FF: synthetic method
   public static UnsafeCursor readUnsafe$default(Buffer var0, UnsafeCursor var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = _UtilKt.getDEFAULT__new_UnsafeCursor();
      }

      return var0.readUnsafe(var1);
   }

   // $FF: synthetic method
   public static Buffer writeTo$default(Buffer var0, OutputStream var1, long var2, int var4, Object var5) throws IOException {
      if ((var4 & 2) != 0) {
         var2 = var0.size;
      }

      return var0.writeTo(var1, var2);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to operator function",
      replaceWith = @ReplaceWith(
   expression = "this[index]",
   imports = {}
)
   )
   public final byte _deprecated_getByte/* $FF was: -deprecated_getByte*/(long var1) {
      return this.getByte(var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "size",
   imports = {}
)
   )
   public final long _deprecated_size/* $FF was: -deprecated_size*/() {
      return this.size;
   }

   public Buffer buffer() {
      return this;
   }

   public final void clear() {
      this.skip(this.size());
   }

   public Buffer clone() {
      return this.copy();
   }

   public void close() {
   }

   public final long completeSegmentByteCount() {
      long var3 = this.size();
      long var1 = 0L;
      if (var3 != 0L) {
         Segment var5 = this.head;
         Intrinsics.checkNotNull(var5);
         var5 = var5.prev;
         Intrinsics.checkNotNull(var5);
         var1 = var3;
         if (var5.limit < 8192) {
            var1 = var3;
            if (var5.owner) {
               var1 = var3 - (long)(var5.limit - var5.pos);
            }
         }
      }

      return var1;
   }

   public final Buffer copy() {
      Buffer var4 = new Buffer();
      if (this.size() != 0L) {
         Segment var3 = this.head;
         Intrinsics.checkNotNull(var3);
         Segment var2 = var3.sharedCopy();
         var4.head = var2;
         var2.prev = var2;
         var2.next = var2.prev;

         for(Segment var1 = var3.next; var1 != var3; var1 = var1.next) {
            Segment var5 = var2.prev;
            Intrinsics.checkNotNull(var5);
            Intrinsics.checkNotNull(var1);
            var5.push(var1.sharedCopy());
         }

         var4.setSize$okio(this.size());
      }

      return var4;
   }

   public final Buffer copyTo(OutputStream var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      return copyTo$default(this, (OutputStream)var1, 0L, 0L, 6, (Object)null);
   }

   public final Buffer copyTo(OutputStream var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      return copyTo$default(this, (OutputStream)var1, var2, 0L, 4, (Object)null);
   }

   public final Buffer copyTo(OutputStream var1, long var2, long var4) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      _UtilKt.checkOffsetAndCount(this.size, var2, var4);
      if (var4 == 0L) {
         return this;
      } else {
         Segment var12 = this.head;

         while(true) {
            Intrinsics.checkNotNull(var12);
            Segment var13 = var12;
            long var8 = var2;
            long var10 = var4;
            if (var2 < (long)(var12.limit - var12.pos)) {
               while(var10 > 0L) {
                  Intrinsics.checkNotNull(var13);
                  int var6 = (int)((long)var13.pos + var8);
                  int var7 = (int)Math.min((long)(var13.limit - var6), var10);
                  var1.write(var13.data, var6, var7);
                  var10 -= (long)var7;
                  var13 = var13.next;
                  var8 = 0L;
               }

               return this;
            }

            var2 -= (long)(var12.limit - var12.pos);
            var12 = var12.next;
         }
      }
   }

   public final Buffer copyTo(Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "out");
      return this.copyTo(var1, var2, this.size - var2);
   }

   public final Buffer copyTo(Buffer var1, long var2, long var4) {
      Intrinsics.checkNotNullParameter(var1, "out");
      _UtilKt.checkOffsetAndCount(this.size(), var2, var4);
      if (var4 != 0L) {
         var1.setSize$okio(var1.size() + var4);
         Segment var10 = this.head;

         while(true) {
            Intrinsics.checkNotNull(var10);
            Segment var11 = var10;
            long var6 = var2;
            long var8 = var4;
            if (var2 < (long)(var10.limit - var10.pos)) {
               while(var8 > 0L) {
                  Intrinsics.checkNotNull(var11);
                  var10 = var11.sharedCopy();
                  var10.pos += (int)var6;
                  var10.limit = Math.min(var10.pos + (int)var8, var10.limit);
                  Segment var12 = var1.head;
                  if (var12 == null) {
                     var10.prev = var10;
                     var10.next = var10.prev;
                     var1.head = var10.next;
                  } else {
                     Intrinsics.checkNotNull(var12);
                     var12 = var12.prev;
                     Intrinsics.checkNotNull(var12);
                     var12.push(var10);
                  }

                  var8 -= (long)(var10.limit - var10.pos);
                  var11 = var11.next;
                  var6 = 0L;
               }
               break;
            }

            var2 -= (long)(var10.limit - var10.pos);
            var10 = var10.next;
         }
      }

      return this;
   }

   public Buffer emit() {
      return this;
   }

   public Buffer emitCompleteSegments() {
      return this;
   }

   public boolean equals(Object var1) {
      boolean var6 = false;
      if (this != var1) {
         if (!(var1 instanceof Buffer)) {
            return var6;
         }

         long var7 = this.size();
         Buffer var15 = (Buffer)var1;
         if (var7 != var15.size()) {
            return var6;
         }

         if (this.size() != 0L) {
            Segment var13 = this.head;
            Intrinsics.checkNotNull(var13);
            Segment var16 = var15.head;
            Intrinsics.checkNotNull(var16);
            int var2 = var13.pos;
            int var3 = var16.pos;

            Segment var18;
            for(var7 = 0L; var7 < this.size(); var13 = var18) {
               long var11 = (long)Math.min(var13.limit - var2, var16.limit - var3);
               int var5 = var2;
               int var4 = var3;
               if (0L < var11) {
                  long var9 = 0L;

                  while(true) {
                     ++var9;
                     byte[] var14 = var13.data;
                     var4 = var2 + 1;
                     byte var17 = var14[var2];
                     var14 = var16.data;
                     var2 = var3 + 1;
                     if (var17 != var14[var3]) {
                        return var6;
                     }

                     if (var9 >= var11) {
                        var5 = var4;
                        var4 = var2;
                        break;
                     }

                     var3 = var2;
                     var2 = var4;
                  }
               }

               var18 = var13;
               var2 = var5;
               if (var5 == var13.limit) {
                  var18 = var13.next;
                  Intrinsics.checkNotNull(var18);
                  var2 = var18.pos;
               }

               var13 = var16;
               var3 = var4;
               if (var4 == var16.limit) {
                  var13 = var16.next;
                  Intrinsics.checkNotNull(var13);
                  var3 = var13.pos;
               }

               var7 += var11;
               var16 = var13;
            }
         }
      }

      var6 = true;
      return var6;
   }

   public boolean exhausted() {
      boolean var1;
      if (this.size == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void flush() {
   }

   public Buffer getBuffer() {
      return this;
   }

   public final byte getByte(long var1) {
      _UtilKt.checkOffsetAndCount(this.size(), var1, 1L);
      Segment var8 = this.head;
      if (var8 == null) {
         var8 = (Segment)null;
         Intrinsics.checkNotNull((Object)null);
         throw new NullPointerException();
      } else {
         byte var3;
         long var4;
         if (this.size() - var1 < var1) {
            for(var4 = this.size(); var4 > var1; var4 -= (long)(var8.limit - var8.pos)) {
               var8 = var8.prev;
               Intrinsics.checkNotNull(var8);
            }

            Intrinsics.checkNotNull(var8);
            var3 = var8.data[(int)((long)var8.pos + var1 - var4)];
         } else {
            var4 = 0L;

            while(true) {
               long var6 = (long)(var8.limit - var8.pos) + var4;
               if (var6 > var1) {
                  Intrinsics.checkNotNull(var8);
                  var3 = var8.data[(int)((long)var8.pos + var1 - var4)];
                  break;
               }

               var8 = var8.next;
               Intrinsics.checkNotNull(var8);
               var4 = var6;
            }
         }

         return var3;
      }
   }

   public int hashCode() {
      Segment var5 = this.head;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         int var3 = 1;

         Segment var6;
         do {
            int var2 = var5.pos;
            int var4 = var5.limit;

            for(var1 = var3; var2 < var4; ++var2) {
               var1 = var1 * 31 + var5.data[var2];
            }

            var6 = var5.next;
            Intrinsics.checkNotNull(var6);
            var5 = var6;
            var3 = var1;
         } while(var6 != this.head);
      }

      return var1;
   }

   public final ByteString hmacSha1(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return this.hmac("HmacSHA1", var1);
   }

   public final ByteString hmacSha256(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return this.hmac("HmacSHA256", var1);
   }

   public final ByteString hmacSha512(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return this.hmac("HmacSHA512", var1);
   }

   public long indexOf(byte var1) {
      return this.indexOf(var1, 0L, Long.MAX_VALUE);
   }

   public long indexOf(byte var1, long var2) {
      return this.indexOf(var1, var2, Long.MAX_VALUE);
   }

   public long indexOf(byte var1, long var2, long var4) {
      boolean var7 = false;
      long var10 = 0L;
      boolean var6 = var7;
      if (0L <= var2) {
         var6 = var7;
         if (var2 <= var4) {
            var6 = true;
         }
      }

      if (var6) {
         long var8 = var4;
         if (var4 > this.size()) {
            var8 = this.size();
         }

         long var14 = -1L;
         long var12;
         if (var2 == var8) {
            var12 = var14;
         } else {
            Segment var17 = this.head;
            Segment var20;
            if (var17 == null) {
               var20 = (Segment)null;
               var12 = var14;
            } else {
               var20 = var17;
               var4 = var10;
               int var18;
               int var19;
               if (this.size() - var2 < var2) {
                  for(var4 = this.size(); var4 > var2; var4 -= (long)(var17.limit - var17.pos)) {
                     var17 = var17.prev;
                     Intrinsics.checkNotNull(var17);
                  }

                  var10 = var2;
                  var20 = var17;
                  var2 = var4;
                  if (var17 == null) {
                     var12 = var14;
                     return var12;
                  }

                  label71:
                  while(true) {
                     var12 = var14;
                     if (var2 >= var8) {
                        return var12;
                     }

                     byte[] var22 = var20.data;
                     var18 = (int)Math.min((long)var20.limit, (long)var20.pos + var8 - var2);

                     for(var19 = (int)((long)var20.pos + var10 - var2); var19 < var18; ++var19) {
                        if (var22[var19] == var1) {
                           break label71;
                        }
                     }

                     var2 += (long)(var20.limit - var20.pos);
                     var20 = var20.next;
                     Intrinsics.checkNotNull(var20);
                     var10 = var2;
                  }
               } else {
                  label84:
                  while(true) {
                     var10 = (long)(var20.limit - var20.pos) + var4;
                     if (var10 > var2) {
                        var17 = var20;
                        if (var20 == null) {
                           var12 = var14;
                           return var12;
                        }

                        while(true) {
                           var12 = var14;
                           if (var4 >= var8) {
                              return var12;
                           }

                           byte[] var21 = var17.data;
                           var18 = (int)Math.min((long)var17.limit, (long)var17.pos + var8 - var4);

                           for(var19 = (int)((long)var17.pos + var2 - var4); var19 < var18; ++var19) {
                              if (var21[var19] == var1) {
                                 var20 = var17;
                                 var2 = var4;
                                 break label84;
                              }
                           }

                           var4 += (long)(var17.limit - var17.pos);
                           var17 = var17.next;
                           Intrinsics.checkNotNull(var17);
                           var2 = var4;
                        }
                     }

                     var20 = var20.next;
                     Intrinsics.checkNotNull(var20);
                     var4 = var10;
                  }
               }

               var12 = (long)(var19 - var20.pos) + var2;
            }
         }

         return var12;
      } else {
         StringBuilder var16 = new StringBuilder();
         var16.append("size=");
         var16.append(this.size());
         var16.append(" fromIndex=");
         var16.append(var2);
         var16.append(" toIndex=");
         var16.append(var4);
         throw (Throwable)(new IllegalArgumentException(var16.toString().toString()));
      }
   }

   public long indexOf(ByteString var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return this.indexOf(var1, 0L);
   }

   public long indexOf(ByteString var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      boolean var4;
      if (var1.size() > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         long var9 = 0L;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("fromIndex < 0: ", var2).toString()));
         } else {
            Segment var16 = this.head;
            Segment var17;
            if (var16 == null) {
               var17 = (Segment)null;
            } else {
               Segment var15 = var16;
               int var5;
               int var6;
               int var8;
               long var11;
               long var13;
               int var19;
               byte[] var21;
               if (this.size() - var2 < var2) {
                  var9 = this.size();

                  for(var15 = var16; var9 > var2; var9 -= (long)(var15.limit - var15.pos)) {
                     var15 = var15.prev;
                     Intrinsics.checkNotNull(var15);
                  }

                  if (var15 != null) {
                     var21 = var1.internalArray$okio();
                     byte var20 = var21[0];
                     var6 = var1.size();
                     var13 = this.size() - (long)var6 + 1L;
                     var17 = var15;
                     var11 = var2;
                     var2 = var9;

                     for(var9 = var11; var2 < var13; var9 = var2) {
                        byte[] var22 = var17.data;
                        var19 = var17.limit;
                        var11 = (long)var17.pos;
                        var8 = (int)Math.min((long)var19, var11 + var13 - var2);
                        var19 = (int)((long)var17.pos + var9 - var2);
                        if (var19 < var8) {
                           while(true) {
                              var5 = var19 + 1;
                              if (var22[var19] == var20 && _BufferKt.rangeEquals(var17, var5, var21, 1, var6)) {
                                 var2 += (long)(var19 - var17.pos);
                                 return var2;
                              }

                              if (var5 >= var8) {
                                 break;
                              }

                              var19 = var5;
                           }
                        }

                        var2 += (long)(var17.limit - var17.pos);
                        var17 = var17.next;
                        Intrinsics.checkNotNull(var17);
                     }
                  }
               } else {
                  while(true) {
                     var11 = (long)(var15.limit - var15.pos) + var9;
                     if (var11 > var2) {
                        if (var15 != null) {
                           var21 = var1.internalArray$okio();
                           var6 = var21[0];
                           int var7 = var1.size();
                           var13 = this.size() - (long)var7 + 1L;
                           var11 = var9;
                           var9 = var2;

                           for(var2 = var13; var11 < var2; var9 = var11) {
                              byte[] var18 = var15.data;
                              var19 = var15.limit;
                              var13 = (long)var15.pos;
                              var8 = (int)Math.min((long)var19, var13 + var2 - var11);
                              var19 = (int)((long)var15.pos + var9 - var11);
                              if (var19 < var8) {
                                 while(true) {
                                    var5 = var19 + 1;
                                    if (var18[var19] == var6 && _BufferKt.rangeEquals(var15, var5, var21, 1, var7)) {
                                       var2 = (long)(var19 - var15.pos) + var11;
                                       return var2;
                                    }

                                    if (var5 >= var8) {
                                       break;
                                    }

                                    var19 = var5;
                                 }
                              }

                              var11 += (long)(var15.limit - var15.pos);
                              var15 = var15.next;
                              Intrinsics.checkNotNull(var15);
                           }
                        }
                        break;
                     }

                     var15 = var15.next;
                     Intrinsics.checkNotNull(var15);
                     var9 = var11;
                  }
               }
            }

            var2 = -1L;
            return var2;
         }
      } else {
         throw (Throwable)(new IllegalArgumentException("bytes is empty".toString()));
      }
   }

   public long indexOfElement(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "targetBytes");
      return this.indexOfElement(var1, 0L);
   }

   public long indexOfElement(ByteString var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "targetBytes");
      long var10 = 0L;
      boolean var4;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("fromIndex < 0: ", var2).toString()));
      } else {
         Segment var17 = this.head;
         long var14 = -1L;
         Segment var18;
         if (var17 == null) {
            var18 = (Segment)null;
            var2 = var14;
         } else {
            int var5;
            int var20;
            label158: {
               Segment var16;
               label175: {
                  var16 = var17;
                  int var6;
                  int var8;
                  byte var9;
                  long var12;
                  byte[] var19;
                  byte[] var23;
                  if (this.size() - var2 < var2) {
                     var10 = this.size();

                     for(var16 = var17; var10 > var2; var10 -= (long)(var16.limit - var16.pos)) {
                        var16 = var16.prev;
                        Intrinsics.checkNotNull(var16);
                     }

                     if (var16 == null) {
                        var2 = var14;
                        return var2;
                     }

                     byte var22;
                     if (var1.size() != 2) {
                        var19 = var1.internalArray$okio();
                        var12 = var2;

                        while(true) {
                           var2 = var14;
                           if (var10 >= this.size()) {
                              return var2;
                           }

                           var23 = var16.data;
                           var20 = (int)((long)var16.pos + var12 - var10);

                           for(var6 = var16.limit; var20 < var6; ++var20) {
                              var22 = var23[var20];
                              var8 = var19.length;
                              var5 = 0;

                              while(var5 < var8) {
                                 var9 = var19[var5];
                                 ++var5;
                                 if (var22 == var9) {
                                    break label175;
                                 }
                              }
                           }

                           var10 += (long)(var16.limit - var16.pos);
                           var16 = var16.next;
                           Intrinsics.checkNotNull(var16);
                           var12 = var10;
                        }
                     }

                     var22 = var1.getByte(0);
                     byte var21 = var1.getByte(1);
                     var12 = var2;

                     label103:
                     while(true) {
                        var2 = var14;
                        if (var10 >= this.size()) {
                           return var2;
                        }

                        var23 = var16.data;
                        var5 = (int)((long)var16.pos + var12 - var10);

                        for(var8 = var16.limit; var5 < var8; ++var5) {
                           var9 = var23[var5];
                           var2 = var10;
                           var18 = var16;
                           var20 = var5;
                           if (var9 == var22) {
                              break label103;
                           }

                           if (var9 == var21) {
                              var2 = var10;
                              var18 = var16;
                              var20 = var5;
                              break label103;
                           }
                        }

                        var10 += (long)(var16.limit - var16.pos);
                        var16 = var16.next;
                        Intrinsics.checkNotNull(var16);
                        var12 = var10;
                     }
                  } else {
                     label155:
                     while(true) {
                        var12 = (long)(var16.limit - var16.pos) + var10;
                        if (var12 > var2) {
                           if (var16 == null) {
                              var2 = var14;
                              return var2;
                           }

                           int var7;
                           if (var1.size() != 2) {
                              var19 = var1.internalArray$okio();
                              var12 = var2;

                              while(true) {
                                 var2 = var14;
                                 if (var10 >= this.size()) {
                                    return var2;
                                 }

                                 var23 = var16.data;
                                 var20 = (int)((long)var16.pos + var12 - var10);

                                 for(var6 = var16.limit; var20 < var6; ++var20) {
                                    var8 = var23[var20];
                                    var7 = var19.length;
                                    var5 = 0;

                                    while(var5 < var7) {
                                       var9 = var19[var5];
                                       ++var5;
                                       if (var8 == var9) {
                                          break label175;
                                       }
                                    }
                                 }

                                 var10 += (long)(var16.limit - var16.pos);
                                 var16 = var16.next;
                                 Intrinsics.checkNotNull(var16);
                                 var12 = var10;
                              }
                           }

                           var8 = var1.getByte(0);
                           var7 = var1.getByte(1);
                           var12 = var2;

                           while(true) {
                              var2 = var14;
                              if (var10 >= this.size()) {
                                 return var2;
                              }

                              var23 = var16.data;
                              var5 = (int)((long)var16.pos + var12 - var10);

                              for(var6 = var16.limit; var5 < var6; ++var5) {
                                 var9 = var23[var5];
                                 var2 = var10;
                                 var18 = var16;
                                 var20 = var5;
                                 if (var9 == var8) {
                                    break label155;
                                 }

                                 if (var9 == var7) {
                                    var2 = var10;
                                    var18 = var16;
                                    var20 = var5;
                                    break label155;
                                 }
                              }

                              var10 += (long)(var16.limit - var16.pos);
                              var16 = var16.next;
                              Intrinsics.checkNotNull(var16);
                              var12 = var10;
                           }
                        }

                        var16 = var16.next;
                        Intrinsics.checkNotNull(var16);
                        var10 = var12;
                     }
                  }

                  var5 = var18.pos;
                  break label158;
               }

               var5 = var16.pos;
               var2 = var10;
            }

            var2 += (long)(var20 - var5);
         }

         return var2;
      }
   }

   public InputStream inputStream() {
      return (InputStream)(new InputStream(this) {
         final Buffer this$0;

         {
            this.this$0 = var1;
         }

         public int available() {
            return (int)Math.min(this.this$0.size(), (long)Integer.MAX_VALUE);
         }

         public void close() {
         }

         public int read() {
            int var1;
            if (this.this$0.size() > 0L) {
               var1 = this.this$0.readByte() & 255;
            } else {
               var1 = -1;
            }

            return var1;
         }

         public int read(byte[] var1, int var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "sink");
            return this.this$0.read(var1, var2, var3);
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
      return true;
   }

   public final ByteString md5() {
      return this.digest("MD5");
   }

   public OutputStream outputStream() {
      return (OutputStream)(new OutputStream(this) {
         final Buffer this$0;

         {
            this.this$0 = var1;
         }

         public void close() {
         }

         public void flush() {
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.this$0);
            var1.append(".outputStream()");
            return var1.toString();
         }

         public void write(int var1) {
            this.this$0.writeByte(var1);
         }

         public void write(byte[] var1, int var2, int var3) {
            Intrinsics.checkNotNullParameter(var1, "data");
            this.this$0.write(var1, var2, var3);
         }
      });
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
      boolean var9 = false;
      boolean var8 = var9;
      if (var1 >= 0L) {
         var8 = var9;
         if (var4 >= 0) {
            var8 = var9;
            if (var5 >= 0) {
               var8 = var9;
               if (this.size() - var1 >= (long)var5) {
                  if (var3.size() - var4 < var5) {
                     var8 = var9;
                  } else {
                     if (var5 > 0) {
                        int var6 = 0;

                        while(true) {
                           int var7 = var6 + 1;
                           if (this.getByte((long)var6 + var1) != var3.getByte(var6 + var4)) {
                              var8 = var9;
                              return var8;
                           }

                           if (var7 >= var5) {
                              break;
                           }

                           var6 = var7;
                        }
                     }

                     var8 = true;
                  }
               }
            }
         }
      }

      return var8;
   }

   public int read(ByteBuffer var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Segment var3 = this.head;
      if (var3 == null) {
         return -1;
      } else {
         int var2 = Math.min(var1.remaining(), var3.limit - var3.pos);
         var1.put(var3.data, var3.pos, var2);
         var3.pos += var2;
         this.size -= (long)var2;
         if (var3.pos == var3.limit) {
            this.head = var3.pop();
            SegmentPool.recycle(var3);
         }

         return var2;
      }
   }

   public int read(byte[] var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      return this.read(var1, 0, var1.length);
   }

   public int read(byte[] var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      _UtilKt.checkOffsetAndCount((long)var1.length, (long)var2, (long)var3);
      Segment var4 = this.head;
      if (var4 == null) {
         var2 = -1;
      } else {
         var3 = Math.min(var3, var4.limit - var4.pos);
         ArraysKt.copyInto(var4.data, var1, var2, var4.pos, var4.pos + var3);
         var4.pos += var3;
         this.setSize$okio(this.size() - (long)var3);
         if (var4.pos == var4.limit) {
            this.head = var4.pop();
            SegmentPool.recycle(var4);
         }

         var2 = var3;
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
         long var5;
         if (this.size() == 0L) {
            var5 = -1L;
         } else {
            var5 = var2;
            if (var2 > this.size()) {
               var5 = this.size();
            }

            var1.write(this, var5);
         }

         return var5;
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString()));
      }
   }

   public long readAll(Sink var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var2 = this.size();
      if (var2 > 0L) {
         var1.write(this, var2);
      }

      return var2;
   }

   public final UnsafeCursor readAndWriteUnsafe() {
      return readAndWriteUnsafe$default(this, (UnsafeCursor)null, 1, (Object)null);
   }

   public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor var1) {
      Intrinsics.checkNotNullParameter(var1, "unsafeCursor");
      return _BufferKt.commonReadAndWriteUnsafe(this, var1);
   }

   public byte readByte() throws EOFException {
      if (this.size() != 0L) {
         Segment var6 = this.head;
         Intrinsics.checkNotNull(var6);
         int var4 = var6.pos;
         int var3 = var6.limit;
         byte[] var5 = var6.data;
         int var2 = var4 + 1;
         byte var1 = var5[var4];
         this.setSize$okio(this.size() - 1L);
         if (var2 == var3) {
            this.head = var6.pop();
            SegmentPool.recycle(var6);
         } else {
            var6.pos = var2;
         }

         return var1;
      } else {
         throw new EOFException();
      }
   }

   public byte[] readByteArray() {
      return this.readByteArray(this.size());
   }

   public byte[] readByteArray(long var1) throws EOFException {
      boolean var3;
      if (var1 >= 0L && var1 <= 2147483647L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (this.size() >= var1) {
            byte[] var4 = new byte[(int)var1];
            this.readFully(var4);
            return var4;
         } else {
            throw new EOFException();
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount: ", var1).toString()));
      }
   }

   public ByteString readByteString() {
      return this.readByteString(this.size());
   }

   public ByteString readByteString(long var1) throws EOFException {
      boolean var3;
      if (var1 >= 0L && var1 <= 2147483647L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (this.size() >= var1) {
            ByteString var4;
            if (var1 >= 4096L) {
               var4 = this.snapshot((int)var1);
               this.skip(var1);
            } else {
               var4 = new ByteString(this.readByteArray(var1));
            }

            return var4;
         } else {
            throw new EOFException();
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount: ", var1).toString()));
      }
   }

   public long readDecimalLong() throws EOFException {
      if (this.size() == 0L) {
         throw new EOFException();
      } else {
         long var11 = -7L;
         int var2 = 0;
         long var9 = 0L;
         boolean var3 = false;
         boolean var1 = false;

         while(true) {
            Segment var13 = this.head;
            Intrinsics.checkNotNull(var13);
            byte[] var14 = var13.data;
            int var4 = var13.pos;
            int var6 = var13.limit;

            boolean var5;
            while(true) {
               var5 = var1;
               if (var4 >= var6) {
                  break;
               }

               byte var16 = var14[var4];
               int var7 = (byte)48;
               if (var16 >= var7 && var16 <= (byte)57) {
                  int var8 = var7 - var16;
                  long var20;
                  var7 = (var20 = var9 - -922337203685477580L) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                  if (var7 < 0 || var7 == 0 && (long)var8 < var11) {
                     Buffer var17 = (new Buffer()).writeDecimalLong(var9).writeByte(var16);
                     if (!var3) {
                        var17.readByte();
                     }

                     throw new NumberFormatException(Intrinsics.stringPlus("Number too large: ", var17.readUtf8()));
                  }

                  var9 = var9 * 10L + (long)var8;
               } else {
                  if (var16 != (byte)45 || var2 != 0) {
                     var5 = true;
                     break;
                  }

                  --var11;
                  var3 = true;
               }

               ++var4;
               ++var2;
            }

            if (var4 == var6) {
               this.head = var13.pop();
               SegmentPool.recycle(var13);
            } else {
               var13.pos = var4;
            }

            if (var5 || this.head == null) {
               this.setSize$okio(this.size() - (long)var2);
               byte var15;
               if (var3) {
                  var15 = 2;
               } else {
                  var15 = 1;
               }

               if (var2 < var15) {
                  if (this.size() != 0L) {
                     String var18;
                     if (var3) {
                        var18 = "Expected a digit";
                     } else {
                        var18 = "Expected a digit or '-'";
                     }

                     StringBuilder var19 = new StringBuilder();
                     var19.append(var18);
                     var19.append(" but was 0x");
                     var19.append(_UtilKt.toHexString(this.getByte(0L)));
                     throw new NumberFormatException(var19.toString());
                  }

                  throw new EOFException();
               }

               if (!var3) {
                  var9 = -var9;
               }

               return var9;
            }

            var1 = var5;
         }
      }
   }

   public final Buffer readFrom(InputStream var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "input");
      this.readFrom(var1, Long.MAX_VALUE, true);
      return this;
   }

   public final Buffer readFrom(InputStream var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "input");
      boolean var4;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.readFrom(var1, var2, false);
         return this;
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString()));
      }
   }

   public void readFully(Buffer var1, long var2) throws EOFException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      if (this.size() >= var2) {
         var1.write(this, var2);
      } else {
         var1.write(this, this.size());
         throw new EOFException();
      }
   }

   public void readFully(byte[] var1) throws EOFException {
      Intrinsics.checkNotNullParameter(var1, "sink");

      int var3;
      for(int var2 = 0; var2 < var1.length; var2 += var3) {
         var3 = this.read(var1, var2, var1.length - var2);
         if (var3 == -1) {
            throw new EOFException();
         }
      }

   }

   public long readHexadecimalUnsignedLong() throws EOFException {
      if (this.size() == 0L) {
         throw new EOFException();
      } else {
         int var5 = 0;
         long var10 = 0L;
         boolean var2 = false;

         int var3;
         long var8;
         do {
            Segment var13 = this.head;
            Intrinsics.checkNotNull(var13);
            byte[] var12 = var13.data;
            int var4 = var13.pos;
            int var7 = var13.limit;
            var8 = var10;
            var3 = var5;

            boolean var6;
            while(true) {
               var6 = var2;
               if (var4 >= var7) {
                  break;
               }

               byte var1 = var12[var4];
               byte var14 = (byte)48;
               if (var1 >= var14 && var1 <= (byte)57) {
                  var5 = var1 - var14;
               } else {
                  var14 = (byte)97;
                  if (var1 < var14 || var1 > (byte)102) {
                     var14 = (byte)65;
                     if (var1 < var14 || var1 > (byte)70) {
                        if (var3 == 0) {
                           throw new NumberFormatException(Intrinsics.stringPlus("Expected leading [0-9a-fA-F] character but was 0x", _UtilKt.toHexString(var1)));
                        }

                        var6 = true;
                        break;
                     }
                  }

                  var5 = var1 - var14 + 10;
               }

               if ((-1152921504606846976L & var8) != 0L) {
                  throw new NumberFormatException(Intrinsics.stringPlus("Number too large: ", (new Buffer()).writeHexadecimalUnsignedLong(var8).writeByte(var1).readUtf8()));
               }

               var8 = var8 << 4 | (long)var5;
               ++var4;
               ++var3;
            }

            if (var4 == var7) {
               this.head = var13.pop();
               SegmentPool.recycle(var13);
            } else {
               var13.pos = var4;
            }

            if (var6) {
               break;
            }

            var5 = var3;
            var2 = var6;
            var10 = var8;
         } while(this.head != null);

         this.setSize$okio(this.size() - (long)var3);
         return var8;
      }
   }

   public int readInt() throws EOFException {
      if (this.size() >= 4L) {
         Segment var7 = this.head;
         Intrinsics.checkNotNull(var7);
         int var2 = var7.pos;
         int var1 = var7.limit;
         if ((long)(var1 - var2) < 4L) {
            var1 = (this.readByte() & 255) << 24 | (this.readByte() & 255) << 16 | (this.readByte() & 255) << 8 | this.readByte() & 255;
         } else {
            byte[] var8 = var7.data;
            int var3 = var2 + 1;
            byte var9 = var8[var2];
            int var4 = var3 + 1;
            byte var10 = var8[var3];
            int var6 = var4 + 1;
            byte var11 = var8[var4];
            int var5 = var6 + 1;
            byte var12 = var8[var6];
            this.setSize$okio(this.size() - 4L);
            if (var5 == var1) {
               this.head = var7.pop();
               SegmentPool.recycle(var7);
            } else {
               var7.pos = var5;
            }

            var1 = (var9 & 255) << 24 | (var10 & 255) << 16 | (var11 & 255) << 8 | var12 & 255;
         }

         return var1;
      } else {
         throw new EOFException();
      }
   }

   public int readIntLe() throws EOFException {
      return _UtilKt.reverseBytes(this.readInt());
   }

   public long readLong() throws EOFException {
      if (this.size() >= 8L) {
         Segment var22 = this.head;
         Intrinsics.checkNotNull(var22);
         int var3 = var22.pos;
         int var1 = var22.limit;
         long var5;
         if ((long)(var1 - var3) < 8L) {
            var5 = ((long)this.readInt() & 4294967295L) << 32 | 4294967295L & (long)this.readInt();
         } else {
            byte[] var21 = var22.data;
            int var2 = var3 + 1;
            long var17 = (long)var21[var3];
            var3 = var2 + 1;
            long var13 = (long)var21[var2];
            var2 = var3 + 1;
            var5 = (long)var21[var3];
            var3 = var2 + 1;
            long var15 = (long)var21[var2];
            int var4 = var3 + 1;
            long var7 = (long)var21[var3];
            var2 = var4 + 1;
            long var9 = (long)var21[var4];
            var3 = var2 + 1;
            long var19 = (long)var21[var2];
            var2 = var3 + 1;
            long var11 = (long)var21[var3];
            this.setSize$okio(this.size() - 8L);
            if (var2 == var1) {
               this.head = var22.pop();
               SegmentPool.recycle(var22);
            } else {
               var22.pos = var2;
            }

            var5 = (var15 & 255L) << 32 | (var17 & 255L) << 56 | (var13 & 255L) << 48 | (var5 & 255L) << 40 | (var7 & 255L) << 24 | (var9 & 255L) << 16 | (var19 & 255L) << 8 | var11 & 255L;
         }

         return var5;
      } else {
         throw new EOFException();
      }
   }

   public long readLongLe() throws EOFException {
      return _UtilKt.reverseBytes(this.readLong());
   }

   public short readShort() throws EOFException {
      if (this.size() >= 2L) {
         Segment var7 = this.head;
         Intrinsics.checkNotNull(var7);
         int var3 = var7.pos;
         int var2 = var7.limit;
         short var1;
         if (var2 - var3 < 2) {
            var1 = (short)((this.readByte() & 255) << 8 | this.readByte() & 255);
         } else {
            byte[] var6 = var7.data;
            int var5 = var3 + 1;
            byte var4 = var6[var3];
            var3 = var5 + 1;
            byte var8 = var6[var5];
            this.setSize$okio(this.size() - 2L);
            if (var3 == var2) {
               this.head = var7.pop();
               SegmentPool.recycle(var7);
            } else {
               var7.pos = var3;
            }

            var1 = (short)((var4 & 255) << 8 | var8 & 255);
         }

         return var1;
      } else {
         throw new EOFException();
      }
   }

   public short readShortLe() throws EOFException {
      return _UtilKt.reverseBytes(this.readShort());
   }

   public String readString(long var1, Charset var3) throws EOFException {
      Intrinsics.checkNotNullParameter(var3, "charset");
      long var10;
      int var5 = (var10 = var1 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      boolean var4;
      if (var5 >= 0 && var1 <= 2147483647L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (this.size >= var1) {
            if (var5 == 0) {
               return "";
            } else {
               Segment var6 = this.head;
               Intrinsics.checkNotNull(var6);
               if ((long)var6.pos + var1 > (long)var6.limit) {
                  return new String(this.readByteArray(var1), var3);
               } else {
                  byte[] var7 = var6.data;
                  int var9 = var6.pos;
                  var5 = (int)var1;
                  String var8 = new String(var7, var9, var5, var3);
                  var6.pos += var5;
                  this.size -= var1;
                  if (var6.pos == var6.limit) {
                     this.head = var6.pop();
                     SegmentPool.recycle(var6);
                  }

                  return var8;
               }
            }
         } else {
            throw new EOFException();
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount: ", var1).toString()));
      }
   }

   public String readString(Charset var1) {
      Intrinsics.checkNotNullParameter(var1, "charset");
      return this.readString(this.size, var1);
   }

   public final UnsafeCursor readUnsafe() {
      return readUnsafe$default(this, (UnsafeCursor)null, 1, (Object)null);
   }

   public final UnsafeCursor readUnsafe(UnsafeCursor var1) {
      Intrinsics.checkNotNullParameter(var1, "unsafeCursor");
      return _BufferKt.commonReadUnsafe(this, var1);
   }

   public String readUtf8() {
      return this.readString(this.size, Charsets.UTF_8);
   }

   public String readUtf8(long var1) throws EOFException {
      return this.readString(var1, Charsets.UTF_8);
   }

   public int readUtf8CodePoint() throws EOFException {
      if (this.size() == 0L) {
         throw new EOFException();
      } else {
         byte var1 = this.getByte(0L);
         boolean var7 = false;
         char var6 = '�';
         int var2;
         byte var3;
         int var4;
         if ((var1 & 128) == 0) {
            var2 = var1 & 127;
            var3 = 1;
            var4 = 0;
         } else if ((var1 & 224) == 192) {
            var2 = var1 & 31;
            var3 = 2;
            var4 = 128;
         } else if ((var1 & 240) == 224) {
            var2 = var1 & 15;
            var3 = 3;
            var4 = 2048;
         } else {
            if ((var1 & 248) != 240) {
               this.skip(1L);
               var2 = var6;
               return var2;
            }

            var2 = var1 & 7;
            var3 = 4;
            var4 = 65536;
         }

         long var11 = this.size();
         long var9 = (long)var3;
         if (var11 < var9) {
            StringBuilder var13 = new StringBuilder();
            var13.append("size < ");
            var13.append(var3);
            var13.append(": ");
            var13.append(this.size());
            var13.append(" (to read code point prefixed 0x");
            var13.append(_UtilKt.toHexString(var1));
            var13.append(')');
            throw new EOFException(var13.toString());
         } else {
            int var5 = var2;
            if (1 < var3) {
               var5 = 1;

               while(true) {
                  int var8 = var5 + 1;
                  var11 = (long)var5;
                  byte var15 = this.getByte(var11);
                  if ((var15 & 192) != 128) {
                     this.skip(var11);
                     var2 = var6;
                     return var2;
                  }

                  var2 = var2 << 6 | var15 & 63;
                  if (var8 >= var3) {
                     var5 = var2;
                     break;
                  }

                  var5 = var8;
               }
            }

            this.skip(var9);
            if (var5 > 1114111) {
               var2 = var6;
            } else {
               boolean var14 = var7;
               if (55296 <= var5) {
                  var14 = var7;
                  if (var5 <= 57343) {
                     var14 = true;
                  }
               }

               if (var14) {
                  var2 = var6;
               } else if (var5 < var4) {
                  var2 = var6;
               } else {
                  var2 = var5;
               }
            }

            return var2;
         }
      }
   }

   public String readUtf8Line() throws EOFException {
      long var1 = this.indexOf((byte)10);
      String var3;
      if (var1 != -1L) {
         var3 = _BufferKt.readUtf8Line(this, var1);
      } else if (this.size() != 0L) {
         var3 = this.readUtf8(this.size());
      } else {
         var3 = null;
      }

      return var3;
   }

   public String readUtf8LineStrict() throws EOFException {
      return this.readUtf8LineStrict(Long.MAX_VALUE);
   }

   public String readUtf8LineStrict(long var1) throws EOFException {
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         long var5 = Long.MAX_VALUE;
         if (var1 != Long.MAX_VALUE) {
            var5 = var1 + 1L;
         }

         byte var3 = (byte)10;
         long var7 = this.indexOf(var3, 0L, var5);
         String var9;
         if (var7 != -1L) {
            var9 = _BufferKt.readUtf8Line(this, var7);
         } else {
            if (var5 >= this.size() || this.getByte(var5 - 1L) != (byte)13 || this.getByte(var5) != var3) {
               Buffer var10 = new Buffer();
               var5 = this.size();
               this.copyTo(var10, 0L, Math.min((long)32, var5));
               StringBuilder var11 = new StringBuilder();
               var11.append("\\n not found: limit=");
               var11.append(Math.min(this.size(), var1));
               var11.append(" content=");
               var11.append(var10.readByteString().hex());
               var11.append('…');
               throw new EOFException(var11.toString());
            }

            var9 = _BufferKt.readUtf8Line(this, var5);
         }

         return var9;
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("limit < 0: ", var1).toString()));
      }
   }

   public boolean request(long var1) {
      boolean var3;
      if (this.size >= var1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void require(long var1) throws EOFException {
      if (this.size < var1) {
         throw new EOFException();
      }
   }

   public int select(Options var1) {
      Intrinsics.checkNotNullParameter(var1, "options");
      int var2 = _BufferKt.selectPrefix$default(this, var1, false, 2, (Object)null);
      if (var2 == -1) {
         var2 = -1;
      } else {
         this.skip((long)var1.getByteStrings$okio()[var2].size());
      }

      return var2;
   }

   public final void setSize$okio(long var1) {
      this.size = var1;
   }

   public final ByteString sha1() {
      return this.digest("SHA-1");
   }

   public final ByteString sha256() {
      return this.digest("SHA-256");
   }

   public final ByteString sha512() {
      return this.digest("SHA-512");
   }

   public final long size() {
      return this.size;
   }

   public void skip(long var1) throws EOFException {
      while(true) {
         if (var1 > 0L) {
            Segment var8 = this.head;
            if (var8 != null) {
               int var3 = (int)Math.min(var1, (long)(var8.limit - var8.pos));
               long var4 = this.size();
               long var6 = (long)var3;
               this.setSize$okio(var4 - var6);
               var4 = var1 - var6;
               var8.pos += var3;
               var1 = var4;
               if (var8.pos == var8.limit) {
                  this.head = var8.pop();
                  SegmentPool.recycle(var8);
                  var1 = var4;
               }
               continue;
            }

            throw new EOFException();
         }

         return;
      }
   }

   public final ByteString snapshot() {
      boolean var1;
      if (this.size() <= 2147483647L) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return this.snapshot((int)this.size());
      } else {
         throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("size > Int.MAX_VALUE: ", this.size()).toString()));
      }
   }

   public final ByteString snapshot(int var1) {
      ByteString var5;
      if (var1 == 0) {
         var5 = ByteString.EMPTY;
      } else {
         _UtilKt.checkOffsetAndCount(this.size(), 0L, (long)var1);
         Segment var8 = this.head;
         byte var4 = 0;
         int var3 = 0;

         int var2;
         for(var2 = 0; var3 < var1; var8 = var8.next) {
            Intrinsics.checkNotNull(var8);
            if (var8.limit == var8.pos) {
               throw new AssertionError("s.limit == s.pos");
            }

            var3 += var8.limit - var8.pos;
            ++var2;
         }

         byte[][] var6 = new byte[var2][];
         int[] var7 = new int[var2 * 2];
         var8 = this.head;
         var2 = 0;

         for(var3 = var4; var3 < var1; var8 = var8.next) {
            Intrinsics.checkNotNull(var8);
            var6[var2] = var8.data;
            var3 += var8.limit - var8.pos;
            var7[var2] = Math.min(var3, var1);
            var7[((Object[])var6).length + var2] = var8.pos;
            var8.shared = true;
            ++var2;
         }

         var5 = (ByteString)(new SegmentedByteString(var6, var7));
      }

      return var5;
   }

   public Timeout timeout() {
      return Timeout.NONE;
   }

   public String toString() {
      return this.snapshot().toString();
   }

   public final Segment writableSegment$okio(int var1) {
      boolean var2 = true;
      if (var1 < 1 || var1 > 8192) {
         var2 = false;
      }

      if (!var2) {
         throw (Throwable)(new IllegalArgumentException("unexpected capacity".toString()));
      } else {
         Segment var3 = this.head;
         if (var3 == null) {
            var3 = SegmentPool.take();
            this.head = var3;
            var3.prev = var3;
            var3.next = var3;
         } else {
            Intrinsics.checkNotNull(var3);
            var3 = var3.prev;
            Intrinsics.checkNotNull(var3);
            if (var3.limit + var1 > 8192 || !var3.owner) {
               var3 = var3.push(SegmentPool.take());
            }
         }

         return var3;
      }
   }

   public int write(ByteBuffer var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      int var3 = var1.remaining();

      int var4;
      Segment var5;
      for(int var2 = var3; var2 > 0; var5.limit += var4) {
         var5 = this.writableSegment$okio(1);
         var4 = Math.min(var2, 8192 - var5.limit);
         var1.get(var5.data, var5.limit, var4);
         var2 -= var4;
      }

      this.size += (long)var3;
      return var3;
   }

   public Buffer write(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "byteString");
      var1.write$okio(this, 0, var1.size());
      return this;
   }

   public Buffer write(ByteString var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "byteString");
      var1.write$okio(this, var2, var3);
      return this;
   }

   public Buffer write(Source var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");

      while(var2 > 0L) {
         long var4 = var1.read(this, var2);
         if (var4 == -1L) {
            throw new EOFException();
         }

         var2 -= var4;
      }

      return this;
   }

   public Buffer write(byte[] var1) {
      Intrinsics.checkNotNullParameter(var1, "source");
      return this.write((byte[])var1, 0, var1.length);
   }

   public Buffer write(byte[] var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "source");
      long var11 = (long)var1.length;
      long var7 = (long)var2;
      long var9 = (long)var3;
      _UtilKt.checkOffsetAndCount(var11, var7, var9);

      for(int var4 = var3 + var2; var2 < var4; var2 = var3) {
         Segment var13 = this.writableSegment$okio(1);
         int var6 = Math.min(var4 - var2, 8192 - var13.limit);
         byte[] var14 = var13.data;
         int var5 = var13.limit;
         var3 = var2 + var6;
         ArraysKt.copyInto(var1, var14, var5, var2, var3);
         var13.limit += var6;
      }

      this.setSize$okio(this.size() + var9);
      return this;
   }

   public void write(Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      boolean var4;
      if (var1 != this) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw (Throwable)(new IllegalArgumentException("source == this".toString()));
      } else {
         _UtilKt.checkOffsetAndCount(var1.size(), 0L, var2);

         while(var2 > 0L) {
            Segment var7 = var1.head;
            Intrinsics.checkNotNull(var7);
            int var9 = var7.limit;
            var7 = var1.head;
            Intrinsics.checkNotNull(var7);
            long var5;
            Segment var8;
            if (var2 < (long)(var9 - var7.pos)) {
               var7 = this.head;
               if (var7 != null) {
                  Intrinsics.checkNotNull(var7);
                  var7 = var7.prev;
               } else {
                  var7 = null;
               }

               if (var7 != null && var7.owner) {
                  var5 = (long)var7.limit;
                  if (var7.shared) {
                     var9 = 0;
                  } else {
                     var9 = var7.pos;
                  }

                  if (var5 + var2 - (long)var9 <= 8192L) {
                     var8 = var1.head;
                     Intrinsics.checkNotNull(var8);
                     var8.writeTo(var7, (int)var2);
                     var1.setSize$okio(var1.size() - var2);
                     this.setSize$okio(this.size() + var2);
                     break;
                  }
               }

               var7 = var1.head;
               Intrinsics.checkNotNull(var7);
               var1.head = var7.split((int)var2);
            }

            var7 = var1.head;
            Intrinsics.checkNotNull(var7);
            var5 = (long)(var7.limit - var7.pos);
            var1.head = var7.pop();
            var8 = this.head;
            if (var8 == null) {
               this.head = var7;
               var7.prev = var7;
               var7.next = var7.prev;
            } else {
               Intrinsics.checkNotNull(var8);
               var8 = var8.prev;
               Intrinsics.checkNotNull(var8);
               var8.push(var7).compact();
            }

            var1.setSize$okio(var1.size() - var5);
            this.setSize$okio(this.size() + var5);
            var2 -= var5;
         }

      }
   }

   public long writeAll(Source var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      long var2 = 0L;

      while(true) {
         long var4 = var1.read(this, 8192L);
         if (var4 == -1L) {
            return var2;
         }

         var2 += var4;
      }
   }

   public Buffer writeByte(int var1) {
      Segment var4 = this.writableSegment$okio(1);
      byte[] var3 = var4.data;
      int var2 = var4.limit++;
      var3[var2] = (byte)var1;
      this.setSize$okio(this.size() + 1L);
      return this;
   }

   public Buffer writeDecimalLong(long var1) {
      long var12;
      int var5 = (var12 = var1 - 0L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
      Buffer var9;
      if (var5 == 0) {
         var9 = this.writeByte(48);
      } else {
         boolean var4 = false;
         int var3 = 1;
         long var7 = var1;
         if (var5 < 0) {
            var7 = -var1;
            if (var7 < 0L) {
               var9 = this.writeUtf8("-9223372036854775808");
               return var9;
            }

            var4 = true;
         }

         if (var7 < 100000000L) {
            if (var7 < 10000L) {
               if (var7 < 100L) {
                  if (var7 >= 10L) {
                     var3 = 2;
                  }
               } else if (var7 < 1000L) {
                  var3 = 3;
               } else {
                  var3 = 4;
               }
            } else if (var7 < 1000000L) {
               if (var7 < 100000L) {
                  var3 = 5;
               } else {
                  var3 = 6;
               }
            } else if (var7 < 10000000L) {
               var3 = 7;
            } else {
               var3 = 8;
            }
         } else if (var7 < 1000000000000L) {
            if (var7 < 10000000000L) {
               if (var7 < 1000000000L) {
                  var3 = 9;
               } else {
                  var3 = 10;
               }
            } else if (var7 < 100000000000L) {
               var3 = 11;
            } else {
               var3 = 12;
            }
         } else if (var7 < 1000000000000000L) {
            if (var7 < 10000000000000L) {
               var3 = 13;
            } else if (var7 < 100000000000000L) {
               var3 = 14;
            } else {
               var3 = 15;
            }
         } else if (var7 < 100000000000000000L) {
            if (var7 < 10000000000000000L) {
               var3 = 16;
            } else {
               var3 = 17;
            }
         } else if (var7 < 1000000000000000000L) {
            var3 = 18;
         } else {
            var3 = 19;
         }

         var5 = var3;
         if (var4) {
            var5 = var3 + 1;
         }

         Segment var10 = this.writableSegment$okio(var5);
         byte[] var11 = var10.data;

         for(var3 = var10.limit + var5; var7 != 0L; var7 /= var1) {
            var1 = (long)10;
            int var6 = (int)(var7 % var1);
            --var3;
            var11[var3] = _BufferKt.getHEX_DIGIT_BYTES()[var6];
         }

         if (var4) {
            var11[var3 - 1] = (byte)45;
         }

         var10.limit += var5;
         this.setSize$okio(this.size() + (long)var5);
         var9 = this;
      }

      return var9;
   }

   public Buffer writeHexadecimalUnsignedLong(long var1) {
      Buffer var8;
      if (var1 == 0L) {
         var8 = this.writeByte(48);
      } else {
         long var6 = var1 >>> 1 | var1;
         var6 |= var6 >>> 2;
         var6 |= var6 >>> 4;
         var6 |= var6 >>> 8;
         var6 |= var6 >>> 16;
         var6 |= var6 >>> 32;
         var6 -= var6 >>> 1 & 6148914691236517205L;
         var6 = (var6 >>> 2 & 3689348814741910323L) + (var6 & 3689348814741910323L);
         var6 = (var6 >>> 4) + var6 & 1085102592571150095L;
         var6 += var6 >>> 8;
         var6 += var6 >>> 16;
         int var5 = (int)(((var6 & 63L) + (var6 >>> 32 & 63L) + (long)3) / (long)4);
         Segment var10 = this.writableSegment$okio(var5);
         byte[] var9 = var10.data;
         int var3 = var10.limit + var5 - 1;

         for(int var4 = var10.limit; var3 >= var4; --var3) {
            var9[var3] = _BufferKt.getHEX_DIGIT_BYTES()[(int)(15L & var1)];
            var1 >>>= 4;
         }

         var10.limit += var5;
         this.setSize$okio(this.size() + (long)var5);
         var8 = this;
      }

      return var8;
   }

   public Buffer writeInt(int var1) {
      Segment var5 = this.writableSegment$okio(4);
      byte[] var4 = var5.data;
      int var3 = var5.limit;
      int var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 24 & 255);
      var3 = var2 + 1;
      var4[var2] = (byte)(var1 >>> 16 & 255);
      var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 8 & 255);
      var4[var2] = (byte)(var1 & 255);
      var5.limit = var2 + 1;
      this.setSize$okio(this.size() + 4L);
      return this;
   }

   public Buffer writeIntLe(int var1) {
      return this.writeInt(_UtilKt.reverseBytes(var1));
   }

   public Buffer writeLong(long var1) {
      Segment var7 = this.writableSegment$okio(8);
      byte[] var6 = var7.data;
      int var4 = var7.limit;
      int var3 = var4 + 1;
      var6[var4] = (byte)((int)(var1 >>> 56 & 255L));
      int var5 = var3 + 1;
      var6[var3] = (byte)((int)(var1 >>> 48 & 255L));
      var4 = var5 + 1;
      var6[var5] = (byte)((int)(var1 >>> 40 & 255L));
      var3 = var4 + 1;
      var6[var4] = (byte)((int)(var1 >>> 32 & 255L));
      var4 = var3 + 1;
      var6[var3] = (byte)((int)(var1 >>> 24 & 255L));
      var3 = var4 + 1;
      var6[var4] = (byte)((int)(var1 >>> 16 & 255L));
      var4 = var3 + 1;
      var6[var3] = (byte)((int)(var1 >>> 8 & 255L));
      var6[var4] = (byte)((int)(var1 & 255L));
      var7.limit = var4 + 1;
      this.setSize$okio(this.size() + 8L);
      return this;
   }

   public Buffer writeLongLe(long var1) {
      return this.writeLong(_UtilKt.reverseBytes(var1));
   }

   public Buffer writeShort(int var1) {
      Segment var4 = this.writableSegment$okio(2);
      byte[] var5 = var4.data;
      int var3 = var4.limit;
      int var2 = var3 + 1;
      var5[var3] = (byte)(var1 >>> 8 & 255);
      var5[var2] = (byte)(var1 & 255);
      var4.limit = var2 + 1;
      this.setSize$okio(this.size() + 2L);
      return this;
   }

   public Buffer writeShortLe(int var1) {
      return this.writeShort(_UtilKt.reverseBytes((short)var1));
   }

   public Buffer writeString(String var1, int var2, int var3, Charset var4) {
      Intrinsics.checkNotNullParameter(var1, "string");
      Intrinsics.checkNotNullParameter(var4, "charset");
      boolean var6 = true;
      boolean var5;
      if (var2 >= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         if (var3 >= var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            if (var3 <= var1.length()) {
               var5 = var6;
            } else {
               var5 = false;
            }

            if (var5) {
               if (Intrinsics.areEqual(var4, Charsets.UTF_8)) {
                  return this.writeUtf8(var1, var2, var3);
               } else {
                  var1 = var1.substring(var2, var3);
                  Intrinsics.checkNotNullExpressionValue(var1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                  Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
                  byte[] var8 = var1.getBytes(var4);
                  Intrinsics.checkNotNullExpressionValue(var8, "(this as java.lang.String).getBytes(charset)");
                  return this.write((byte[])var8, 0, var8.length);
               }
            } else {
               StringBuilder var9 = new StringBuilder();
               var9.append("endIndex > string.length: ");
               var9.append(var3);
               var9.append(" > ");
               var9.append(var1.length());
               throw (Throwable)(new IllegalArgumentException(var9.toString().toString()));
            }
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("endIndex < beginIndex: ");
            var7.append(var3);
            var7.append(" < ");
            var7.append(var2);
            throw (Throwable)(new IllegalArgumentException(var7.toString().toString()));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("beginIndex < 0: ", var2).toString()));
      }
   }

   public Buffer writeString(String var1, Charset var2) {
      Intrinsics.checkNotNullParameter(var1, "string");
      Intrinsics.checkNotNullParameter(var2, "charset");
      return this.writeString(var1, 0, var1.length(), var2);
   }

   public final Buffer writeTo(OutputStream var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      return writeTo$default(this, var1, 0L, 2, (Object)null);
   }

   public final Buffer writeTo(OutputStream var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      _UtilKt.checkOffsetAndCount(this.size, 0L, var2);
      Segment var9 = this.head;

      while(var2 > 0L) {
         Intrinsics.checkNotNull(var9);
         int var4 = (int)Math.min(var2, (long)(var9.limit - var9.pos));
         var1.write(var9.data, var9.pos, var4);
         var9.pos += var4;
         long var5 = this.size;
         long var7 = (long)var4;
         this.size = var5 - var7;
         var5 = var2 - var7;
         var2 = var5;
         if (var9.pos == var9.limit) {
            Segment var10 = var9.pop();
            this.head = var10;
            SegmentPool.recycle(var9);
            var9 = var10;
            var2 = var5;
         }
      }

      return this;
   }

   public Buffer writeUtf8(String var1) {
      Intrinsics.checkNotNullParameter(var1, "string");
      return this.writeUtf8(var1, 0, var1.length());
   }

   public Buffer writeUtf8(String var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "string");
      boolean var4;
      if (var2 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("beginIndex < 0: ", var2).toString()));
      } else {
         if (var3 >= var2) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            StringBuilder var10 = new StringBuilder();
            var10.append("endIndex < beginIndex: ");
            var10.append(var3);
            var10.append(" < ");
            var10.append(var2);
            throw (Throwable)(new IllegalArgumentException(var10.toString().toString()));
         } else {
            if (var3 <= var1.length()) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               StringBuilder var13 = new StringBuilder();
               var13.append("endIndex > string.length: ");
               var13.append(var3);
               var13.append(" > ");
               var13.append(var1.length());
               throw (Throwable)(new IllegalArgumentException(var13.toString().toString()));
            } else {
               while(true) {
                  while(var2 < var3) {
                     char var7 = var1.charAt(var2);
                     int var6;
                     Segment var8;
                     int var12;
                     if (var7 < 128) {
                        var8 = this.writableSegment$okio(1);
                        byte[] var9 = var8.data;
                        var6 = var8.limit - var2;
                        int var11 = Math.min(var3, 8192 - var6);
                        var12 = var2 + 1;
                        var9[var2 + var6] = (byte)var7;

                        for(var2 = var12; var2 < var11; var2 = var12) {
                           var7 = var1.charAt(var2);
                           if (var7 >= 128) {
                              break;
                           }

                           var12 = var2 + 1;
                           var9[var2 + var6] = (byte)var7;
                        }

                        var12 = var6 + var2 - var8.limit;
                        var8.limit += var12;
                        this.setSize$okio(this.size() + (long)var12);
                     } else {
                        if (var7 < 2048) {
                           var8 = this.writableSegment$okio(2);
                           var8.data[var8.limit] = (byte)(var7 >> 6 | 192);
                           var8.data[var8.limit + 1] = (byte)(var7 & 63 | 128);
                           var8.limit += 2;
                           this.setSize$okio(this.size() + 2L);
                        } else {
                           if (var7 >= '\ud800' && var7 <= '\udfff') {
                              var6 = var2 + 1;
                              if (var6 < var3) {
                                 var12 = var1.charAt(var6);
                              } else {
                                 var12 = 0;
                              }

                              if (var7 <= '\udbff') {
                                 boolean var5;
                                 if (56320 <= var12 && var12 <= 57343) {
                                    var5 = true;
                                 } else {
                                    var5 = false;
                                 }

                                 if (var5) {
                                    var12 = ((var7 & 1023) << 10 | var12 & 1023) + 65536;
                                    var8 = this.writableSegment$okio(4);
                                    var8.data[var8.limit] = (byte)(var12 >> 18 | 240);
                                    var8.data[var8.limit + 1] = (byte)(var12 >> 12 & 63 | 128);
                                    var8.data[var8.limit + 2] = (byte)(var12 >> 6 & 63 | 128);
                                    var8.data[var8.limit + 3] = (byte)(var12 & 63 | 128);
                                    var8.limit += 4;
                                    this.setSize$okio(this.size() + 4L);
                                    var2 += 2;
                                    continue;
                                 }
                              }

                              this.writeByte(63);
                              var2 = var6;
                              continue;
                           }

                           var8 = this.writableSegment$okio(3);
                           var8.data[var8.limit] = (byte)(var7 >> 12 | 224);
                           var8.data[var8.limit + 1] = (byte)(63 & var7 >> 6 | 128);
                           var8.data[var8.limit + 2] = (byte)(var7 & 63 | 128);
                           var8.limit += 3;
                           this.setSize$okio(this.size() + 3L);
                        }

                        ++var2;
                     }
                  }

                  return this;
               }
            }
         }
      }
   }

   public Buffer writeUtf8CodePoint(int var1) {
      if (var1 < 128) {
         this.writeByte(var1);
      } else {
         Segment var4;
         if (var1 < 2048) {
            var4 = this.writableSegment$okio(2);
            var4.data[var4.limit] = (byte)(var1 >> 6 | 192);
            var4.data[var4.limit + 1] = (byte)(var1 & 63 | 128);
            var4.limit += 2;
            this.setSize$okio(this.size() + 2L);
         } else {
            boolean var3 = false;
            boolean var2 = var3;
            if (55296 <= var1) {
               var2 = var3;
               if (var1 <= 57343) {
                  var2 = true;
               }
            }

            if (var2) {
               this.writeByte(63);
            } else if (var1 < 65536) {
               var4 = this.writableSegment$okio(3);
               var4.data[var4.limit] = (byte)(var1 >> 12 | 224);
               var4.data[var4.limit + 1] = (byte)(var1 >> 6 & 63 | 128);
               var4.data[var4.limit + 2] = (byte)(var1 & 63 | 128);
               var4.limit += 3;
               this.setSize$okio(this.size() + 3L);
            } else {
               if (var1 > 1114111) {
                  throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected code point: 0x", _UtilKt.toHexString(var1)));
               }

               var4 = this.writableSegment$okio(4);
               var4.data[var4.limit] = (byte)(var1 >> 18 | 240);
               var4.data[var4.limit + 1] = (byte)(var1 >> 12 & 63 | 128);
               var4.data[var4.limit + 2] = (byte)(var1 >> 6 & 63 | 128);
               var4.data[var4.limit + 3] = (byte)(var1 & 63 | 128);
               var4.limit += 4;
               this.setSize$okio(this.size() + 4L);
            }
         }
      }

      return this;
   }

   @Metadata(
      d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\bJ\u0006\u0010\u0018\u001a\u00020\bJ\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"},
      d2 = {"Lokio/Buffer$UnsafeCursor;", "Ljava/io/Closeable;", "()V", "buffer", "Lokio/Buffer;", "data", "", "end", "", "offset", "", "readWrite", "", "segment", "Lokio/Segment;", "getSegment$okio", "()Lokio/Segment;", "setSegment$okio", "(Lokio/Segment;)V", "start", "close", "", "expandBuffer", "minByteCount", "next", "resizeBuffer", "newSize", "seek", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public static final class UnsafeCursor implements Closeable {
      public Buffer buffer;
      public byte[] data;
      public int end = -1;
      public long offset = -1L;
      public boolean readWrite;
      private Segment segment;
      public int start = -1;

      public void close() {
         boolean var1;
         if (this.buffer != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.buffer = null;
            this.setSegment$okio((Segment)null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
         } else {
            throw (Throwable)(new IllegalStateException("not attached to a buffer".toString()));
         }
      }

      public final long expandBuffer(int var1) {
         boolean var3 = true;
         boolean var2;
         if (var1 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1 <= 8192) {
               var2 = var3;
            } else {
               var2 = false;
            }

            if (var2) {
               Buffer var8 = this.buffer;
               if (var8 != null) {
                  if (this.readWrite) {
                     long var6 = var8.size();
                     Segment var9 = var8.writableSegment$okio(var1);
                     var1 = 8192 - var9.limit;
                     var9.limit = 8192;
                     long var4 = (long)var1;
                     var8.setSize$okio(var6 + var4);
                     this.setSegment$okio(var9);
                     this.offset = var6;
                     this.data = var9.data;
                     this.start = 8192 - var1;
                     this.end = 8192;
                     return var4;
                  } else {
                     throw (Throwable)(new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString()));
                  }
               } else {
                  throw (Throwable)(new IllegalStateException("not attached to a buffer".toString()));
               }
            } else {
               throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("minByteCount > Segment.SIZE: ", var1).toString()));
            }
         } else {
            throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("minByteCount <= 0: ", var1).toString()));
         }
      }

      public final Segment getSegment$okio() {
         return this.segment;
      }

      public final int next() {
         long var2 = this.offset;
         Buffer var4 = this.buffer;
         Intrinsics.checkNotNull(var4);
         boolean var1;
         if (var2 != var4.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var2 = this.offset;
            if (var2 == -1L) {
               var2 = 0L;
            } else {
               var2 += (long)(this.end - this.start);
            }

            return this.seek(var2);
         } else {
            throw (Throwable)(new IllegalStateException("no more bytes".toString()));
         }
      }

      public final long resizeBuffer(long var1) {
         Buffer var11 = this.buffer;
         if (var11 != null) {
            if (!this.readWrite) {
               throw (Throwable)(new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString()));
            } else {
               long var7 = var11.size();
               long var14;
               int var3 = (var14 = var1 - var7) == 0L ? 0 : (var14 < 0L ? -1 : 1);
               long var5;
               Segment var12;
               boolean var13;
               if (var3 <= 0) {
                  if (var1 >= 0L) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  if (!var13) {
                     throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("newSize < 0: ", var1).toString()));
                  }

                  long var9;
                  for(var5 = var7 - var1; var5 > 0L; var5 -= var9) {
                     var12 = var11.head;
                     Intrinsics.checkNotNull(var12);
                     var12 = var12.prev;
                     Intrinsics.checkNotNull(var12);
                     var9 = (long)(var12.limit - var12.pos);
                     if (var9 > var5) {
                        var12.limit -= (int)var5;
                        break;
                     }

                     var11.head = var12.pop();
                     SegmentPool.recycle(var12);
                  }

                  this.setSegment$okio((Segment)null);
                  this.offset = var1;
                  this.data = null;
                  this.start = -1;
                  this.end = -1;
               } else if (var3 > 0) {
                  var5 = var1 - var7;
                  var13 = true;

                  while(var5 > 0L) {
                     var12 = var11.writableSegment$okio(1);
                     int var4 = (int)Math.min(var5, (long)(8192 - var12.limit));
                     var12.limit += var4;
                     var5 -= (long)var4;
                     if (var13) {
                        this.setSegment$okio(var12);
                        this.offset = var7;
                        this.data = var12.data;
                        this.start = var12.limit - var4;
                        this.end = var12.limit;
                        var13 = false;
                     }
                  }
               }

               var11.setSize$okio(var1);
               return var7;
            }
         } else {
            throw (Throwable)(new IllegalStateException("not attached to a buffer".toString()));
         }
      }

      public final int seek(long var1) {
         Buffer var17 = this.buffer;
         if (var17 == null) {
            throw (Throwable)(new IllegalStateException("not attached to a buffer".toString()));
         } else {
            long var19;
            int var4 = (var19 = var1 - -1L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
            if (var4 >= 0 && var1 <= var17.size()) {
               int var3 = -1;
               if (var4 != 0 && var1 != var17.size()) {
                  long var11 = 0L;
                  long var9 = var17.size();
                  Segment var16 = var17.head;
                  Segment var15 = var17.head;
                  long var5 = var11;
                  long var7 = var9;
                  Segment var18 = var16;
                  Segment var14 = var15;
                  if (this.getSegment$okio() != null) {
                     var5 = this.offset;
                     var3 = this.start;
                     var18 = this.getSegment$okio();
                     Intrinsics.checkNotNull(var18);
                     var7 = var5 - (long)(var3 - var18.pos);
                     if (var7 > var1) {
                        var14 = this.getSegment$okio();
                        var5 = var11;
                        var18 = var16;
                     } else {
                        var18 = this.getSegment$okio();
                        var5 = var7;
                        var14 = var15;
                        var7 = var9;
                     }
                  }

                  var9 = var7;
                  if (var7 - var1 > var1 - var5) {
                     var14 = var18;

                     while(true) {
                        Intrinsics.checkNotNull(var14);
                        var7 = var5;
                        var18 = var14;
                        if (var1 < (long)(var14.limit - var14.pos) + var5) {
                           break;
                        }

                        var5 += (long)(var14.limit - var14.pos);
                        var14 = var14.next;
                     }
                  } else {
                     while(var9 > var1) {
                        Intrinsics.checkNotNull(var14);
                        var14 = var14.prev;
                        Intrinsics.checkNotNull(var14);
                        var9 -= (long)(var14.limit - var14.pos);
                     }

                     var7 = var9;
                     var18 = var14;
                  }

                  var14 = var18;
                  if (this.readWrite) {
                     Intrinsics.checkNotNull(var18);
                     var14 = var18;
                     if (var18.shared) {
                        var14 = var18.unsharedCopy();
                        if (var17.head == var18) {
                           var17.head = var14;
                        }

                        var14 = var18.push(var14);
                        var18 = var14.prev;
                        Intrinsics.checkNotNull(var18);
                        var18.pop();
                     }
                  }

                  this.setSegment$okio(var14);
                  this.offset = var1;
                  Intrinsics.checkNotNull(var14);
                  this.data = var14.data;
                  this.start = var14.pos + (int)(var1 - var7);
                  var3 = var14.limit;
                  this.end = var3;
                  var3 -= this.start;
               } else {
                  this.setSegment$okio((Segment)null);
                  this.offset = var1;
                  this.data = null;
                  this.start = -1;
                  this.end = -1;
               }

               return var3;
            } else {
               StringBuilder var13 = new StringBuilder();
               var13.append("offset=");
               var13.append(var1);
               var13.append(" > size=");
               var13.append(var17.size());
               throw new ArrayIndexOutOfBoundsException(var13.toString());
            }
         }
      }

      public final void setSegment$okio(Segment var1) {
         this.segment = var1;
      }
   }
}
