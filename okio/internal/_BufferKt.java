package okio.internal;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio._JvmPlatformKt;
import okio._UtilKt;

@Metadata(
   d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0000\u001a\r\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0080\b\u001a\r\u0010\u0016\u001a\u00020\u0014*\u00020\u0017H\u0080\b\u001a\r\u0010\u0018\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\u0015*\u00020\u0015H\u0080\b\u001a%\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0017\u0010\u001e\u001a\u00020\f*\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0080\b\u001a\u0015\u0010!\u001a\u00020\u0007*\u00020\u00172\u0006\u0010\"\u001a\u00020\nH\u0080\b\u001a\u0015\u0010#\u001a\u00020$*\u00020\u00152\u0006\u0010%\u001a\u00020\u0007H\u0080\b\u001a\r\u0010&\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a%\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010'\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010,\u001a\u00020\u0007*\u00020\u00152\u0006\u0010-\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0007H\u0080\b\u001a\r\u0010.\u001a\u00020\n*\u00020\u0017H\u0080\b\u001a-\u0010/\u001a\u00020\f*\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a%\u00100\u001a\u00020\n*\u00020\u00152\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u00100\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00102\u001a\u00020\u0007*\u00020\u00152\u0006\u00101\u001a\u000203H\u0080\b\u001a\u0014\u00104\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\r\u00106\u001a\u00020$*\u00020\u0015H\u0080\b\u001a\r\u00107\u001a\u00020\u0001*\u00020\u0015H\u0080\b\u001a\u0015\u00107\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00108\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u00108\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\u0015\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010:\u001a\u00020\u0014*\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010;\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010<\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\r\u0010=\u001a\u00020\u0007*\u00020\u0015H\u0080\b\u001a\r\u0010>\u001a\u00020?*\u00020\u0015H\u0080\b\u001a\u0014\u0010@\u001a\u00020\u0017*\u00020\u00152\u0006\u00105\u001a\u00020\u0017H\u0000\u001a\u0015\u0010A\u001a\u00020B*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010C\u001a\u00020\n*\u00020\u0015H\u0080\b\u001a\u000f\u0010D\u001a\u0004\u0018\u00010B*\u00020\u0015H\u0080\b\u001a\u0015\u0010E\u001a\u00020B*\u00020\u00152\u0006\u0010F\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010G\u001a\u00020\u0007*\u00020\u00172\u0006\u0010H\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010I\u001a\u00020\n*\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010J\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020LH\u0080\b\u001a\u0015\u0010M\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\r\u0010N\u001a\u00020+*\u00020\u0015H\u0080\b\u001a\u0015\u0010N\u001a\u00020+*\u00020\u00152\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u0015\u0010O\u001a\u00020\u000e*\u00020\u00152\u0006\u0010P\u001a\u00020\nH\u0080\b\u001a\u0015\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u0001H\u0080\b\u001a%\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0014*\u00020\u00152\u0006\u0010R\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a)\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010S\u001a\u00020+2\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0080\b\u001a\u001d\u0010Q\u001a\u00020\u0015*\u00020\u00152\u0006\u0010R\u001a\u00020T2\u0006\u0010\u001d\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010U\u001a\u00020\u0007*\u00020\u00152\u0006\u0010R\u001a\u00020TH\u0080\b\u001a\u0015\u0010V\u001a\u00020\u0015*\u00020\u00152\u0006\u0010(\u001a\u00020\nH\u0080\b\u001a\u0015\u0010W\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Y\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010Z\u001a\u00020\u0015*\u00020\u00152\u0006\u0010[\u001a\u00020\nH\u0080\b\u001a\u0015\u0010\\\u001a\u00020\u0015*\u00020\u00152\u0006\u0010X\u001a\u00020\u0007H\u0080\b\u001a\u0015\u0010]\u001a\u00020\u0015*\u00020\u00152\u0006\u0010^\u001a\u00020\nH\u0080\b\u001a%\u0010_\u001a\u00020\u0015*\u00020\u00152\u0006\u0010`\u001a\u00020B2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\nH\u0080\b\u001a\u0015\u0010c\u001a\u00020\u0015*\u00020\u00152\u0006\u0010d\u001a\u00020\nH\u0080\b\u001a\u0014\u0010e\u001a\u00020B*\u00020\u00152\u0006\u0010f\u001a\u00020\u0007H\u0000\u001a?\u0010g\u001a\u0002Hh\"\u0004\b\u0000\u0010h*\u00020\u00152\u0006\u0010)\u001a\u00020\u00072\u001a\u0010i\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002Hh0jH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010k\u001a\u001e\u0010l\u001a\u00020\n*\u00020\u00152\u0006\u0010K\u001a\u00020L2\b\b\u0002\u0010m\u001a\u00020\fH\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006n"},
   d2 = {"HEX_DIGIT_BYTES", "", "getHEX_DIGIT_BYTES$annotations", "()V", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", "", "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", "", "rangeEquals", "", "segment", "Lokio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", "", "Lokio/Buffer;", "commonClose", "Lokio/Buffer$UnsafeCursor;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", "offset", "byteCount", "commonEquals", "other", "", "commonExpandBuffer", "minByteCount", "commonGet", "", "pos", "commonHashCode", "commonIndexOf", "b", "fromIndex", "toIndex", "Lokio/ByteString;", "commonIndexOfElement", "targetBytes", "commonNext", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lokio/Sink;", "commonReadAndWriteUnsafe", "unsafeCursor", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", "", "commonReadUnsafe", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonResizeBuffer", "newSize", "commonSeek", "commonSelect", "options", "Lokio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lokio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", "string", "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", "T", "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _BufferKt {
   private static final byte[] HEX_DIGIT_BYTES = _JvmPlatformKt.asUtf8ToByteArray("0123456789abcdef");
   public static final long OVERFLOW_DIGIT_START = -7L;
   public static final long OVERFLOW_ZONE = -922337203685477580L;
   public static final int SEGMENTING_THRESHOLD = 4096;

   public static final void commonClear(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.skip(var0.size());
   }

   public static final void commonClose(Buffer.UnsafeCursor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.buffer != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var0.buffer = null;
         var0.setSegment$okio((Segment)null);
         var0.offset = -1L;
         var0.data = null;
         var0.start = -1;
         var0.end = -1;
      } else {
         throw (Throwable)(new IllegalStateException("not attached to a buffer".toString()));
      }
   }

   public static final long commonCompleteSegmentByteCount(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      long var3 = var0.size();
      if (var3 == 0L) {
         return 0L;
      } else {
         Segment var5 = var0.head;
         Intrinsics.checkNotNull(var5);
         var5 = var5.prev;
         Intrinsics.checkNotNull(var5);
         long var1 = var3;
         if (var5.limit < 8192) {
            var1 = var3;
            if (var5.owner) {
               var1 = var3 - (long)(var5.limit - var5.pos);
            }
         }

         return var1;
      }
   }

   public static final Buffer commonCopy(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Buffer var4 = new Buffer();
      if (var0.size() == 0L) {
         return var4;
      } else {
         Segment var2 = var0.head;
         Intrinsics.checkNotNull(var2);
         Segment var3 = var2.sharedCopy();
         var4.head = var3;
         var3.prev = var4.head;
         var3.next = var3.prev;

         for(Segment var1 = var2.next; var1 != var2; var1 = var1.next) {
            Segment var5 = var3.prev;
            Intrinsics.checkNotNull(var5);
            Intrinsics.checkNotNull(var1);
            var5.push(var1.sharedCopy());
         }

         var4.setSize$okio(var0.size());
         return var4;
      }
   }

   public static final Buffer commonCopyTo(Buffer var0, Buffer var1, long var2, long var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "out");
      _UtilKt.checkOffsetAndCount(var0.size(), var2, var4);
      if (var4 == 0L) {
         return var0;
      } else {
         var1.setSize$okio(var1.size() + var4);
         Segment var10 = var0.head;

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
                  if (var1.head == null) {
                     var10.prev = var10;
                     var10.next = var10.prev;
                     var1.head = var10.next;
                  } else {
                     Segment var12 = var1.head;
                     Intrinsics.checkNotNull(var12);
                     var12 = var12.prev;
                     Intrinsics.checkNotNull(var12);
                     var12.push(var10);
                  }

                  var8 -= (long)(var10.limit - var10.pos);
                  var11 = var11.next;
                  var6 = 0L;
               }

               return var0;
            }

            var2 -= (long)(var10.limit - var10.pos);
            var10 = var10.next;
         }
      }
   }

   public static final boolean commonEquals(Buffer var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 == var1) {
         return true;
      } else if (!(var1 instanceof Buffer)) {
         return false;
      } else {
         long var6 = var0.size();
         Buffer var14 = (Buffer)var1;
         if (var6 != var14.size()) {
            return false;
         } else if (var0.size() == 0L) {
            return true;
         } else {
            Segment var12 = var0.head;
            Intrinsics.checkNotNull(var12);
            Segment var15 = var14.head;
            Intrinsics.checkNotNull(var15);
            int var2 = var12.pos;
            int var3 = var15.pos;

            Segment var17;
            for(var6 = 0L; var6 < var0.size(); var12 = var17) {
               long var10 = (long)Math.min(var12.limit - var2, var15.limit - var3);
               int var5 = var2;
               int var4 = var3;
               if (0L < var10) {
                  long var8 = 0L;

                  while(true) {
                     ++var8;
                     byte[] var13 = var12.data;
                     var4 = var2 + 1;
                     byte var16 = var13[var2];
                     var13 = var15.data;
                     var2 = var3 + 1;
                     if (var16 != var13[var3]) {
                        return false;
                     }

                     if (var8 >= var10) {
                        var5 = var4;
                        var4 = var2;
                        break;
                     }

                     var3 = var2;
                     var2 = var4;
                  }
               }

               var17 = var12;
               var2 = var5;
               if (var5 == var12.limit) {
                  var17 = var12.next;
                  Intrinsics.checkNotNull(var17);
                  var2 = var17.pos;
               }

               var12 = var15;
               var3 = var4;
               if (var4 == var15.limit) {
                  var12 = var15.next;
                  Intrinsics.checkNotNull(var12);
                  var3 = var12.pos;
               }

               var6 += var10;
               var15 = var12;
            }

            return true;
         }
      }
   }

   public static final long commonExpandBuffer(Buffer.UnsafeCursor var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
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
            Buffer var8 = var0.buffer;
            if (var8 != null) {
               if (var0.readWrite) {
                  long var6 = var8.size();
                  Segment var9 = var8.writableSegment$okio(var1);
                  var1 = 8192 - var9.limit;
                  var9.limit = 8192;
                  long var4 = (long)var1;
                  var8.setSize$okio(var6 + var4);
                  var0.setSegment$okio(var9);
                  var0.offset = var6;
                  var0.data = var9.data;
                  var0.start = 8192 - var1;
                  var0.end = 8192;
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

   public static final byte commonGet(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      _UtilKt.checkOffsetAndCount(var0.size(), var1, 1L);
      Segment var7 = var0.head;
      if (var7 == null) {
         Segment var8 = (Segment)null;
         Intrinsics.checkNotNull((Object)null);
         throw new NullPointerException();
      } else {
         long var3;
         if (var0.size() - var1 < var1) {
            for(var3 = var0.size(); var3 > var1; var3 -= (long)(var7.limit - var7.pos)) {
               var7 = var7.prev;
               Intrinsics.checkNotNull(var7);
            }

            Intrinsics.checkNotNull(var7);
            return var7.data[(int)((long)var7.pos + var1 - var3)];
         } else {
            var3 = 0L;

            while(true) {
               long var5 = (long)(var7.limit - var7.pos) + var3;
               if (var5 > var1) {
                  Intrinsics.checkNotNull(var7);
                  return var7.data[(int)((long)var7.pos + var1 - var3)];
               }

               var7 = var7.next;
               Intrinsics.checkNotNull(var7);
               var3 = var5;
            }
         }
      }
   }

   public static final int commonHashCode(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Segment var5 = var0.head;
      if (var5 == null) {
         return 0;
      } else {
         int var1 = 1;

         int var2;
         Segment var6;
         do {
            int var3 = var5.pos;
            int var4 = var5.limit;

            for(var2 = var1; var3 < var4; ++var3) {
               var2 = var2 * 31 + var5.data[var3];
            }

            var6 = var5.next;
            Intrinsics.checkNotNull(var6);
            var5 = var6;
            var1 = var2;
         } while(var6 != var0.head);

         return var2;
      }
   }

   public static final long commonIndexOf(Buffer var0, byte var1, long var2, long var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var7 = false;
      long var10 = 0L;
      boolean var6 = var7;
      if (0L <= var2) {
         var6 = var7;
         if (var2 <= var4) {
            var6 = true;
         }
      }

      if (!var6) {
         StringBuilder var19 = new StringBuilder();
         var19.append("size=");
         var19.append(var0.size());
         var19.append(" fromIndex=");
         var19.append(var2);
         var19.append(" toIndex=");
         var19.append(var4);
         throw (Throwable)(new IllegalArgumentException(var19.toString().toString()));
      } else {
         long var8 = var4;
         if (var4 > var0.size()) {
            var8 = var0.size();
         }

         if (var2 == var8) {
            return -1L;
         } else {
            Segment var13 = var0.head;
            Segment var14;
            if (var13 == null) {
               var14 = (Segment)null;
               return -1L;
            } else {
               Segment var12 = var13;
               var4 = var10;
               int var16;
               int var17;
               if (var0.size() - var2 < var2) {
                  var4 = var0.size();

                  for(var14 = var13; var4 > var2; var4 -= (long)(var14.limit - var14.pos)) {
                     var14 = var14.prev;
                     Intrinsics.checkNotNull(var14);
                  }

                  var12 = var14;
                  if (var14 == null) {
                     return -1L;
                  } else {
                     while(var4 < var8) {
                        byte[] var15 = var12.data;
                        var16 = (int)Math.min((long)var12.limit, (long)var12.pos + var8 - var4);

                        for(var17 = (int)((long)var12.pos + var2 - var4); var17 < var16; ++var17) {
                           if (var15[var17] == var1) {
                              return (long)(var17 - var12.pos) + var4;
                           }
                        }

                        var4 += (long)(var12.limit - var12.pos);
                        var12 = var12.next;
                        Intrinsics.checkNotNull(var12);
                        var2 = var4;
                     }

                     return -1L;
                  }
               } else {
                  while(true) {
                     var10 = (long)(var12.limit - var12.pos) + var4;
                     if (var10 > var2) {
                        var14 = var12;
                        if (var12 == null) {
                           return -1L;
                        } else {
                           while(var4 < var8) {
                              byte[] var18 = var14.data;
                              var16 = (int)Math.min((long)var14.limit, (long)var14.pos + var8 - var4);

                              for(var17 = (int)((long)var14.pos + var2 - var4); var17 < var16; ++var17) {
                                 if (var18[var17] == var1) {
                                    return (long)(var17 - var14.pos) + var4;
                                 }
                              }

                              var4 += (long)(var14.limit - var14.pos);
                              var14 = var14.next;
                              Intrinsics.checkNotNull(var14);
                              var2 = var4;
                           }

                           return -1L;
                        }
                     }

                     var12 = var12.next;
                     Intrinsics.checkNotNull(var12);
                     var4 = var10;
                  }
               }
            }
         }
      }
   }

   public static final long commonIndexOf(Buffer var0, ByteString var1, long var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "bytes");
      boolean var4;
      if (var1.size() > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw (Throwable)(new IllegalArgumentException("bytes is empty".toString()));
      } else {
         long var9 = 0L;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("fromIndex < 0: ", var2).toString()));
         } else {
            Segment var16 = var0.head;
            long var11 = -1L;
            Segment var17;
            if (var16 == null) {
               var17 = (Segment)null;
               return -1L;
            } else {
               Segment var15 = var16;
               int var5;
               int var6;
               byte var7;
               int var8;
               long var13;
               byte[] var18;
               int var19;
               byte[] var20;
               if (var0.size() - var2 < var2) {
                  var9 = var0.size();

                  for(var15 = var16; var9 > var2; var9 -= (long)(var15.limit - var15.pos)) {
                     var15 = var15.prev;
                     Intrinsics.checkNotNull(var15);
                  }

                  if (var15 == null) {
                     return -1L;
                  } else {
                     var20 = var1.internalArray$okio();
                     var7 = var20[0];
                     var6 = var1.size();
                     var13 = var0.size() - (long)var6 + 1L;
                     var11 = var9;
                     var17 = var15;
                     var9 = var2;

                     for(var2 = var11; var2 < var13; var9 = var2) {
                        var18 = var17.data;
                        var19 = var17.limit;
                        var11 = (long)var17.pos;
                        var8 = (int)Math.min((long)var19, var11 + var13 - var2);
                        var19 = (int)((long)var17.pos + var9 - var2);
                        if (var19 < var8) {
                           while(true) {
                              var5 = var19 + 1;
                              if (var18[var19] == var7 && rangeEquals(var17, var5, var20, 1, var6)) {
                                 return (long)(var19 - var17.pos) + var2;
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

                     return -1L;
                  }
               } else {
                  while(true) {
                     var13 = (long)(var15.limit - var15.pos) + var9;
                     if (var13 > var2) {
                        if (var15 == null) {
                           return var11;
                        } else {
                           var20 = var1.internalArray$okio();
                           var7 = var20[0];
                           var6 = var1.size();
                           var13 = var0.size() - (long)var6 + 1L;
                           var17 = var15;
                           var11 = var2;
                           var2 = var9;

                           for(var9 = var13; var2 < var9; var11 = var2) {
                              var18 = var17.data;
                              var19 = var17.limit;
                              var13 = (long)var17.pos;
                              var8 = (int)Math.min((long)var19, var13 + var9 - var2);
                              var19 = (int)((long)var17.pos + var11 - var2);
                              if (var19 < var8) {
                                 while(true) {
                                    var5 = var19 + 1;
                                    if (var18[var19] == var7 && rangeEquals(var17, var5, var20, 1, var6)) {
                                       return (long)(var19 - var17.pos) + var2;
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

                           return -1L;
                        }
                     }

                     var15 = var15.next;
                     Intrinsics.checkNotNull(var15);
                     var9 = var13;
                  }
               }
            }
         }
      }
   }

   public static final long commonIndexOfElement(Buffer var0, ByteString var1, long var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "targetBytes");
      long var10 = 0L;
      boolean var4;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         Segment var15 = var0.head;
         if (var15 == null) {
            Segment var16 = (Segment)null;
            return -1L;
         } else {
            int var5;
            Segment var14;
            int var19;
            label197: {
               var14 = var15;
               int var6;
               int var7;
               int var8;
               byte var9;
               Segment var17;
               byte[] var18;
               byte[] var23;
               if (var0.size() - var2 < var2) {
                  var10 = var0.size();

                  for(var14 = var15; var10 > var2; var10 -= (long)(var14.limit - var14.pos)) {
                     var14 = var14.prev;
                     Intrinsics.checkNotNull(var14);
                  }

                  if (var14 == null) {
                     return -1L;
                  }

                  if (var1.size() != 2) {
                     for(var18 = var1.internalArray$okio(); var10 < var0.size(); var2 = var10) {
                        var23 = var14.data;
                        var19 = (int)((long)var14.pos + var2 - var10);

                        for(var6 = var14.limit; var19 < var6; ++var19) {
                           byte var22 = var23[var19];
                           var7 = var18.length;
                           var5 = 0;

                           while(var5 < var7) {
                              var9 = var18[var5];
                              ++var5;
                              if (var22 == var9) {
                                 break label197;
                              }
                           }
                        }

                        var10 += (long)(var14.limit - var14.pos);
                        var14 = var14.next;
                        Intrinsics.checkNotNull(var14);
                     }

                     return -1L;
                  }

                  byte var20 = var1.getByte(0);
                  byte var21 = var1.getByte(1);

                  label105:
                  while(true) {
                     if (var10 >= var0.size()) {
                        return -1L;
                     }

                     var23 = var14.data;
                     var5 = (int)((long)var14.pos + var2 - var10);

                     for(var8 = var14.limit; var5 < var8; ++var5) {
                        var9 = var23[var5];
                        var2 = var10;
                        var17 = var14;
                        var19 = var5;
                        if (var9 == var20) {
                           break label105;
                        }

                        if (var9 == var21) {
                           var2 = var10;
                           var17 = var14;
                           var19 = var5;
                           break label105;
                        }
                     }

                     var10 += (long)(var14.limit - var14.pos);
                     var14 = var14.next;
                     Intrinsics.checkNotNull(var14);
                     var2 = var10;
                  }
               } else {
                  label157:
                  while(true) {
                     long var12 = (long)(var14.limit - var14.pos) + var10;
                     if (var12 > var2) {
                        if (var14 == null) {
                           return -1L;
                        }

                        if (var1.size() != 2) {
                           for(var18 = var1.internalArray$okio(); var10 < var0.size(); var2 = var10) {
                              var23 = var14.data;
                              var19 = (int)((long)var14.pos + var2 - var10);

                              for(var6 = var14.limit; var19 < var6; ++var19) {
                                 var8 = var23[var19];
                                 var7 = var18.length;
                                 var5 = 0;

                                 while(var5 < var7) {
                                    var9 = var18[var5];
                                    ++var5;
                                    if (var8 == var9) {
                                       break label197;
                                    }
                                 }
                              }

                              var10 += (long)(var14.limit - var14.pos);
                              var14 = var14.next;
                              Intrinsics.checkNotNull(var14);
                           }

                           return -1L;
                        }

                        var7 = var1.getByte(0);

                        for(var8 = var1.getByte(1); var10 < var0.size(); var2 = var10) {
                           var23 = var14.data;
                           var5 = (int)((long)var14.pos + var2 - var10);

                           for(var6 = var14.limit; var5 < var6; ++var5) {
                              var9 = var23[var5];
                              var2 = var10;
                              var17 = var14;
                              var19 = var5;
                              if (var9 == var7) {
                                 break label157;
                              }

                              if (var9 == var8) {
                                 var2 = var10;
                                 var17 = var14;
                                 var19 = var5;
                                 break label157;
                              }
                           }

                           var10 += (long)(var14.limit - var14.pos);
                           var14 = var14.next;
                           Intrinsics.checkNotNull(var14);
                        }

                        return -1L;
                     }

                     var14 = var14.next;
                     Intrinsics.checkNotNull(var14);
                     var10 = var12;
                  }
               }

               var5 = var17.pos;
               return (long)(var19 - var5) + var2;
            }

            var5 = var14.pos;
            var2 = var10;
            return (long)(var19 - var5) + var2;
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("fromIndex < 0: ", var2).toString()));
      }
   }

   public static final int commonNext(Buffer.UnsafeCursor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      long var2 = var0.offset;
      Buffer var4 = var0.buffer;
      Intrinsics.checkNotNull(var4);
      boolean var1;
      if (var2 != var4.size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         if (var0.offset == -1L) {
            var2 = 0L;
         } else {
            var2 = var0.offset + (long)(var0.end - var0.start);
         }

         return var0.seek(var2);
      } else {
         throw (Throwable)(new IllegalStateException("no more bytes".toString()));
      }
   }

   public static final boolean commonRangeEquals(Buffer var0, long var1, ByteString var3, int var4, int var5) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "bytes");
      if (var1 >= 0L && var4 >= 0 && var5 >= 0 && var0.size() - var1 >= (long)var5 && var3.size() - var4 >= var5) {
         if (var5 > 0) {
            int var6 = 0;

            while(true) {
               int var7 = var6 + 1;
               if (var0.getByte((long)var6 + var1) != var3.getByte(var6 + var4)) {
                  return false;
               }

               if (var7 >= var5) {
                  break;
               }

               var6 = var7;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static final int commonRead(Buffer var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "sink");
      return var0.read(var1, 0, var1.length);
   }

   public static final int commonRead(Buffer var0, byte[] var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "sink");
      _UtilKt.checkOffsetAndCount((long)var1.length, (long)var2, (long)var3);
      Segment var4 = var0.head;
      if (var4 == null) {
         return -1;
      } else {
         var3 = Math.min(var3, var4.limit - var4.pos);
         ArraysKt.copyInto(var4.data, var1, var2, var4.pos, var4.pos + var3);
         var4.pos += var3;
         var0.setSize$okio(var0.size() - (long)var3);
         if (var4.pos == var4.limit) {
            var0.head = var4.pop();
            SegmentPool.recycle(var4);
         }

         return var3;
      }
   }

   public static final long commonRead(Buffer var0, Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "sink");
      boolean var4;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (var0.size() == 0L) {
            return -1L;
         } else {
            long var5 = var2;
            if (var2 > var0.size()) {
               var5 = var0.size();
            }

            var1.write(var0, var5);
            return var5;
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var2).toString()));
      }
   }

   public static final long commonReadAll(Buffer var0, Sink var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var2 = var0.size();
      if (var2 > 0L) {
         var1.write(var0, var2);
      }

      return var2;
   }

   public static final Buffer.UnsafeCursor commonReadAndWriteUnsafe(Buffer var0, Buffer.UnsafeCursor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "unsafeCursor");
      var1 = _UtilKt.resolveDefaultParameter(var1);
      boolean var2;
      if (var1.buffer == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1.buffer = var0;
         var1.readWrite = true;
         return var1;
      } else {
         throw (Throwable)(new IllegalStateException("already attached to a buffer".toString()));
      }
   }

   public static final byte commonReadByte(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() != 0L) {
         Segment var5 = var0.head;
         Intrinsics.checkNotNull(var5);
         int var4 = var5.pos;
         int var2 = var5.limit;
         byte[] var6 = var5.data;
         int var3 = var4 + 1;
         byte var1 = var6[var4];
         var0.setSize$okio(var0.size() - 1L);
         if (var3 == var2) {
            var0.head = var5.pop();
            SegmentPool.recycle(var5);
         } else {
            var5.pos = var3;
         }

         return var1;
      } else {
         throw new EOFException();
      }
   }

   public static final byte[] commonReadByteArray(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.readByteArray(var0.size());
   }

   public static final byte[] commonReadByteArray(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var3;
      if (var1 >= 0L && var1 <= 2147483647L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var0.size() >= var1) {
            byte[] var4 = new byte[(int)var1];
            var0.readFully(var4);
            return var4;
         } else {
            throw new EOFException();
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount: ", var1).toString()));
      }
   }

   public static final ByteString commonReadByteString(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.readByteString(var0.size());
   }

   public static final ByteString commonReadByteString(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var3;
      if (var1 >= 0L && var1 <= 2147483647L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var0.size() >= var1) {
            if (var1 >= 4096L) {
               ByteString var4 = var0.snapshot((int)var1);
               var0.skip(var1);
               return var4;
            } else {
               return new ByteString(var0.readByteArray(var1));
            }
         } else {
            throw new EOFException();
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount: ", var1).toString()));
      }
   }

   public static final long commonReadDecimalLong(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() == 0L) {
         throw new EOFException();
      } else {
         long var11 = -7L;
         int var2 = 0;
         long var9 = 0L;
         boolean var3 = false;
         boolean var1 = false;

         while(true) {
            Segment var13 = var0.head;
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
                  var7 -= var16;
                  long var19;
                  int var8 = (var19 = var9 - -922337203685477580L) == 0L ? 0 : (var19 < 0L ? -1 : 1);
                  if (var8 < 0 || var8 == 0 && (long)var7 < var11) {
                     var0 = (new Buffer()).writeDecimalLong(var9).writeByte(var16);
                     if (!var3) {
                        var0.readByte();
                     }

                     throw new NumberFormatException(Intrinsics.stringPlus("Number too large: ", var0.readUtf8()));
                  }

                  var9 = var9 * 10L + (long)var7;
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
               var0.head = var13.pop();
               SegmentPool.recycle(var13);
            } else {
               var13.pos = var4;
            }

            if (var5 || var0.head == null) {
               var0.setSize$okio(var0.size() - (long)var2);
               byte var15;
               if (var3) {
                  var15 = 2;
               } else {
                  var15 = 1;
               }

               if (var2 < var15) {
                  if (var0.size() != 0L) {
                     String var17;
                     if (var3) {
                        var17 = "Expected a digit";
                     } else {
                        var17 = "Expected a digit or '-'";
                     }

                     StringBuilder var18 = new StringBuilder();
                     var18.append(var17);
                     var18.append(" but was 0x");
                     var18.append(_UtilKt.toHexString(var0.getByte(0L)));
                     throw new NumberFormatException(var18.toString());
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

   public static final void commonReadFully(Buffer var0, Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "sink");
      if (var0.size() >= var2) {
         var1.write(var0, var2);
      } else {
         var1.write(var0, var0.size());
         throw new EOFException();
      }
   }

   public static final void commonReadFully(Buffer var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "sink");

      int var3;
      for(int var2 = 0; var2 < var1.length; var2 += var3) {
         var3 = var0.read(var1, var2, var1.length - var2);
         if (var3 == -1) {
            throw new EOFException();
         }
      }

   }

   public static final long commonReadHexadecimalUnsignedLong(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() == 0L) {
         throw new EOFException();
      } else {
         int var5 = 0;
         long var10 = 0L;
         boolean var2 = false;

         int var3;
         long var8;
         do {
            Segment var12 = var0.head;
            Intrinsics.checkNotNull(var12);
            byte[] var13 = var12.data;
            int var4 = var12.pos;
            int var7 = var12.limit;
            var8 = var10;
            var3 = var5;

            boolean var6;
            while(true) {
               var6 = var2;
               if (var4 >= var7) {
                  break;
               }

               byte var1 = var13[var4];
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
               var0.head = var12.pop();
               SegmentPool.recycle(var12);
            } else {
               var12.pos = var4;
            }

            if (var6) {
               break;
            }

            var5 = var3;
            var2 = var6;
            var10 = var8;
         } while(var0.head != null);

         var0.setSize$okio(var0.size() - (long)var3);
         return var8;
      }
   }

   public static final int commonReadInt(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() >= 4L) {
         Segment var8 = var0.head;
         Intrinsics.checkNotNull(var8);
         int var2 = var8.pos;
         int var1 = var8.limit;
         byte var10;
         byte var11;
         if ((long)(var1 - var2) < 4L) {
            var10 = var0.readByte();
            var11 = var0.readByte();
            byte var9 = var0.readByte();
            return var0.readByte() & 255 | (var10 & 255) << 24 | (var11 & 255) << 16 | (var9 & 255) << 8;
         } else {
            byte[] var7 = var8.data;
            int var3 = var2 + 1;
            var10 = var7[var2];
            int var4 = var3 + 1;
            var11 = var7[var3];
            int var6 = var4 + 1;
            byte var5 = var7[var4];
            var4 = var6 + 1;
            byte var12 = var7[var6];
            var0.setSize$okio(var0.size() - 4L);
            if (var4 == var1) {
               var0.head = var8.pop();
               SegmentPool.recycle(var8);
            } else {
               var8.pos = var4;
            }

            return (var10 & 255) << 24 | (var11 & 255) << 16 | (var5 & 255) << 8 | var12 & 255;
         }
      } else {
         throw new EOFException();
      }
   }

   public static final long commonReadLong(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() >= 8L) {
         Segment var22 = var0.head;
         Intrinsics.checkNotNull(var22);
         int var3 = var22.pos;
         int var1 = var22.limit;
         if ((long)(var1 - var3) < 8L) {
            return ((long)var0.readInt() & 4294967295L) << 32 | 4294967295L & (long)var0.readInt();
         } else {
            byte[] var21 = var22.data;
            int var2 = var3 + 1;
            long var7 = (long)var21[var3];
            var3 = var2 + 1;
            long var11 = (long)var21[var2];
            var2 = var3 + 1;
            long var9 = (long)var21[var3];
            int var4 = var2 + 1;
            long var13 = (long)var21[var2];
            var3 = var4 + 1;
            long var15 = (long)var21[var4];
            var2 = var3 + 1;
            long var17 = (long)var21[var3];
            var3 = var2 + 1;
            long var5 = (long)var21[var2];
            var2 = var3 + 1;
            long var19 = (long)var21[var3];
            var0.setSize$okio(var0.size() - 8L);
            if (var2 == var1) {
               var0.head = var22.pop();
               SegmentPool.recycle(var22);
            } else {
               var22.pos = var2;
            }

            return (var13 & 255L) << 32 | (var7 & 255L) << 56 | (var11 & 255L) << 48 | (var9 & 255L) << 40 | (var15 & 255L) << 24 | (var17 & 255L) << 16 | (var5 & 255L) << 8 | var19 & 255L;
         }
      } else {
         throw new EOFException();
      }
   }

   public static final short commonReadShort(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() >= 2L) {
         Segment var5 = var0.head;
         Intrinsics.checkNotNull(var5);
         int var2 = var5.pos;
         int var1 = var5.limit;
         if (var1 - var2 < 2) {
            byte var7 = var0.readByte();
            return (short)(var0.readByte() & 255 | (var7 & 255) << 8);
         } else {
            byte[] var6 = var5.data;
            int var3 = var2 + 1;
            byte var8 = var6[var2];
            int var4 = var3 + 1;
            byte var9 = var6[var3];
            var0.setSize$okio(var0.size() - 2L);
            if (var4 == var1) {
               var0.head = var5.pop();
               SegmentPool.recycle(var5);
            } else {
               var5.pos = var4;
            }

            return (short)((var8 & 255) << 8 | var9 & 255);
         }
      } else {
         throw new EOFException();
      }
   }

   public static final Buffer.UnsafeCursor commonReadUnsafe(Buffer var0, Buffer.UnsafeCursor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "unsafeCursor");
      var1 = _UtilKt.resolveDefaultParameter(var1);
      boolean var2;
      if (var1.buffer == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1.buffer = var0;
         var1.readWrite = false;
         return var1;
      } else {
         throw (Throwable)(new IllegalStateException("already attached to a buffer".toString()));
      }
   }

   public static final String commonReadUtf8(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      long var10;
      int var4 = (var10 = var1 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      boolean var3;
      if (var4 >= 0 && var1 <= 2147483647L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var0.size() >= var1) {
            if (var4 == 0) {
               return "";
            } else {
               Segment var6 = var0.head;
               Intrinsics.checkNotNull(var6);
               if ((long)var6.pos + var1 > (long)var6.limit) {
                  return _Utf8Kt.commonToUtf8String$default(var0.readByteArray(var1), 0, 0, 3, (Object)null);
               } else {
                  byte[] var7 = var6.data;
                  var4 = var6.pos;
                  int var8 = var6.pos;
                  int var5 = (int)var1;
                  String var9 = _Utf8Kt.commonToUtf8String(var7, var4, var8 + var5);
                  var6.pos += var5;
                  var0.setSize$okio(var0.size() - var1);
                  if (var6.pos == var6.limit) {
                     var0.head = var6.pop();
                     SegmentPool.recycle(var6);
                  }

                  return var9;
               }
            }
         } else {
            throw new EOFException();
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount: ", var1).toString()));
      }
   }

   public static final int commonReadUtf8CodePoint(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.size() != 0L) {
         byte var1 = var0.getByte(0L);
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
               var0.skip(1L);
               return 65533;
            }

            var2 = var1 & 7;
            var3 = 4;
            var4 = 65536;
         }

         long var11 = var0.size();
         long var9 = (long)var3;
         if (var11 < var9) {
            StringBuilder var13 = new StringBuilder();
            var13.append("size < ");
            var13.append(var3);
            var13.append(": ");
            var13.append(var0.size());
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
                  byte var15 = var0.getByte(var11);
                  if ((var15 & 192) != 128) {
                     var0.skip(var11);
                     return 65533;
                  }

                  var2 = var2 << 6 | var15 & 63;
                  if (var8 >= var3) {
                     var5 = var2;
                     break;
                  }

                  var5 = var8;
               }
            }

            var0.skip(var9);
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
      } else {
         throw new EOFException();
      }
   }

   public static final String commonReadUtf8Line(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      long var1 = var0.indexOf((byte)10);
      String var3;
      if (var1 != -1L) {
         var3 = readUtf8Line(var0, var1);
      } else if (var0.size() != 0L) {
         var3 = var0.readUtf8(var0.size());
      } else {
         var3 = null;
      }

      return var3;
   }

   public static final String commonReadUtf8LineStrict(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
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
         long var7 = var0.indexOf(var3, 0L, var5);
         if (var7 != -1L) {
            return readUtf8Line(var0, var7);
         } else if (var5 < var0.size() && var0.getByte(var5 - 1L) == (byte)13 && var0.getByte(var5) == var3) {
            return readUtf8Line(var0, var5);
         } else {
            Buffer var9 = new Buffer();
            var5 = var0.size();
            var0.copyTo(var9, 0L, Math.min((long)32, var5));
            StringBuilder var10 = new StringBuilder();
            var10.append("\\n not found: limit=");
            var10.append(Math.min(var0.size(), var1));
            var10.append(" content=");
            var10.append(var9.readByteString().hex());
            var10.append('…');
            throw new EOFException(var10.toString());
         }
      } else {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("limit < 0: ", var1).toString()));
      }
   }

   public static final long commonResizeBuffer(Buffer.UnsafeCursor var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Buffer var11 = var0.buffer;
      if (var11 != null) {
         if (!var0.readWrite) {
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

               var0.setSegment$okio((Segment)null);
               var0.offset = var1;
               var0.data = null;
               var0.start = -1;
               var0.end = -1;
            } else if (var3 > 0) {
               var5 = var1 - var7;
               var13 = true;

               while(var5 > 0L) {
                  var12 = var11.writableSegment$okio(1);
                  int var4 = (int)Math.min(var5, (long)(8192 - var12.limit));
                  var12.limit += var4;
                  var5 -= (long)var4;
                  if (var13) {
                     var0.setSegment$okio(var12);
                     var0.offset = var7;
                     var0.data = var12.data;
                     var0.start = var12.limit - var4;
                     var0.end = var12.limit;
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

   public static final int commonSeek(Buffer.UnsafeCursor var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Buffer var16 = var0.buffer;
      if (var16 == null) {
         throw (Throwable)(new IllegalStateException("not attached to a buffer".toString()));
      } else {
         long var18;
         int var3 = (var18 = var1 - -1L) == 0L ? 0 : (var18 < 0L ? -1 : 1);
         if (var3 >= 0 && var1 <= var16.size()) {
            if (var3 != 0 && var1 != var16.size()) {
               long var8 = 0L;
               long var10 = var16.size();
               Segment var14 = var16.head;
               Segment var15 = var16.head;
               long var4 = var8;
               long var6 = var10;
               Segment var12 = var14;
               Segment var13 = var15;
               if (var0.getSegment$okio() != null) {
                  var4 = var0.offset;
                  var3 = var0.start;
                  var12 = var0.getSegment$okio();
                  Intrinsics.checkNotNull(var12);
                  var4 -= (long)(var3 - var12.pos);
                  if (var4 > var1) {
                     var13 = var0.getSegment$okio();
                     var6 = var4;
                     var4 = var8;
                     var12 = var14;
                  } else {
                     var12 = var0.getSegment$okio();
                     var13 = var15;
                     var6 = var10;
                  }
               }

               var8 = var6;
               if (var6 - var1 > var1 - var4) {
                  var13 = var12;

                  while(true) {
                     Intrinsics.checkNotNull(var13);
                     var6 = var4;
                     var12 = var13;
                     if (var1 < (long)(var13.limit - var13.pos) + var4) {
                        break;
                     }

                     var4 += (long)(var13.limit - var13.pos);
                     var13 = var13.next;
                  }
               } else {
                  while(var8 > var1) {
                     Intrinsics.checkNotNull(var13);
                     var13 = var13.prev;
                     Intrinsics.checkNotNull(var13);
                     var8 -= (long)(var13.limit - var13.pos);
                  }

                  var6 = var8;
                  var12 = var13;
               }

               var13 = var12;
               if (var0.readWrite) {
                  Intrinsics.checkNotNull(var12);
                  var13 = var12;
                  if (var12.shared) {
                     var13 = var12.unsharedCopy();
                     if (var16.head == var12) {
                        var16.head = var13;
                     }

                     var13 = var12.push(var13);
                     var12 = var13.prev;
                     Intrinsics.checkNotNull(var12);
                     var12.pop();
                  }
               }

               var0.setSegment$okio(var13);
               var0.offset = var1;
               Intrinsics.checkNotNull(var13);
               var0.data = var13.data;
               var0.start = var13.pos + (int)(var1 - var6);
               var0.end = var13.limit;
               return var0.end - var0.start;
            } else {
               var0.setSegment$okio((Segment)null);
               var0.offset = var1;
               var0.data = null;
               var0.start = -1;
               var0.end = -1;
               return -1;
            }
         } else {
            StringBuilder var17 = new StringBuilder();
            var17.append("offset=");
            var17.append(var1);
            var17.append(" > size=");
            var17.append(var16.size());
            throw new ArrayIndexOutOfBoundsException(var17.toString());
         }
      }
   }

   public static final int commonSelect(Buffer var0, Options var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "options");
      int var2 = selectPrefix$default(var0, var1, false, 2, (Object)null);
      if (var2 == -1) {
         return -1;
      } else {
         var0.skip((long)var1.getByteStrings$okio()[var2].size());
         return var2;
      }
   }

   public static final void commonSkip(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      while(var1 > 0L) {
         Segment var8 = var0.head;
         if (var8 == null) {
            throw new EOFException();
         }

         int var3 = (int)Math.min(var1, (long)(var8.limit - var8.pos));
         long var4 = var0.size();
         long var6 = (long)var3;
         var0.setSize$okio(var4 - var6);
         var4 = var1 - var6;
         var8.pos += var3;
         var1 = var4;
         if (var8.pos == var8.limit) {
            var0.head = var8.pop();
            SegmentPool.recycle(var8);
            var1 = var4;
         }
      }

   }

   public static final ByteString commonSnapshot(Buffer var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.size() <= 2147483647L) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return var0.snapshot((int)var0.size());
      } else {
         throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("size > Int.MAX_VALUE: ", var0.size()).toString()));
      }
   }

   public static final ByteString commonSnapshot(Buffer var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 == 0) {
         return ByteString.EMPTY;
      } else {
         _UtilKt.checkOffsetAndCount(var0.size(), 0L, (long)var1);
         Segment var5 = var0.head;
         byte var4 = 0;
         int var3 = 0;

         int var2;
         for(var2 = 0; var3 < var1; var5 = var5.next) {
            Intrinsics.checkNotNull(var5);
            if (var5.limit == var5.pos) {
               throw new AssertionError("s.limit == s.pos");
            }

            var3 += var5.limit - var5.pos;
            ++var2;
         }

         byte[][] var8 = new byte[var2][];
         int[] var6 = new int[var2 * 2];
         Segment var7 = var0.head;
         var2 = 0;

         for(var3 = var4; var3 < var1; var7 = var7.next) {
            Intrinsics.checkNotNull(var7);
            var8[var2] = var7.data;
            var3 += var7.limit - var7.pos;
            var6[var2] = Math.min(var3, var1);
            var6[((Object[])var8).length + var2] = var7.pos;
            var7.shared = true;
            ++var2;
         }

         return (ByteString)(new SegmentedByteString(var8, var6));
      }
   }

   public static final Segment commonWritableSegment(Buffer var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2 = true;
      if (var1 < 1 || var1 > 8192) {
         var2 = false;
      }

      if (var2) {
         Segment var3;
         if (var0.head == null) {
            var3 = SegmentPool.take();
            var0.head = var3;
            var3.prev = var3;
            var3.next = var3;
            return var3;
         } else {
            Segment var4 = var0.head;
            Intrinsics.checkNotNull(var4);
            var3 = var4.prev;
            Intrinsics.checkNotNull(var3);
            if (var3.limit + var1 <= 8192) {
               var4 = var3;
               if (var3.owner) {
                  return var4;
               }
            }

            var4 = var3.push(SegmentPool.take());
            return var4;
         }
      } else {
         throw (Throwable)(new IllegalArgumentException("unexpected capacity".toString()));
      }
   }

   public static final Buffer commonWrite(Buffer var0, ByteString var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "byteString");
      var1.write$okio(var0, var2, var3);
      return var0;
   }

   public static final Buffer commonWrite(Buffer var0, Source var1, long var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");

      while(var2 > 0L) {
         long var4 = var1.read(var0, var2);
         if (var4 == -1L) {
            throw new EOFException();
         }

         var2 -= var4;
      }

      return var0;
   }

   public static final Buffer commonWrite(Buffer var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");
      return var0.write((byte[])var1, 0, var1.length);
   }

   public static final Buffer commonWrite(Buffer var0, byte[] var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");
      long var9 = (long)var1.length;
      long var11 = (long)var2;
      long var7 = (long)var3;
      _UtilKt.checkOffsetAndCount(var9, var11, var7);

      for(int var4 = var3 + var2; var2 < var4; var2 = var3) {
         Segment var14 = var0.writableSegment$okio(1);
         int var5 = Math.min(var4 - var2, 8192 - var14.limit);
         byte[] var13 = var14.data;
         int var6 = var14.limit;
         var3 = var2 + var5;
         ArraysKt.copyInto(var1, var13, var6, var2, var3);
         var14.limit += var5;
      }

      var0.setSize$okio(var0.size() + var7);
      return var0;
   }

   public static final void commonWrite(Buffer var0, Buffer var1, long var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");
      boolean var4;
      if (var1 != var0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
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
               if (var0.head != null) {
                  var7 = var0.head;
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
                     var0.setSize$okio(var0.size() + var2);
                     return;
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
            if (var0.head == null) {
               var0.head = var7;
               var7.prev = var7;
               var7.next = var7.prev;
            } else {
               var8 = var0.head;
               Intrinsics.checkNotNull(var8);
               var8 = var8.prev;
               Intrinsics.checkNotNull(var8);
               var8.push(var7).compact();
            }

            var1.setSize$okio(var1.size() - var5);
            var0.setSize$okio(var0.size() + var5);
            var2 -= var5;
         }

      } else {
         throw (Throwable)(new IllegalArgumentException("source == this".toString()));
      }
   }

   // $FF: synthetic method
   public static Buffer commonWrite$default(Buffer var0, ByteString var1, int var2, int var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0;
      }

      if ((var4 & 4) != 0) {
         var3 = var1.size();
      }

      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "byteString");
      var1.write$okio(var0, var2, var3);
      return var0;
   }

   public static final long commonWriteAll(Buffer var0, Source var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");
      long var2 = 0L;

      while(true) {
         long var4 = var1.read(var0, 8192L);
         if (var4 == -1L) {
            return var2;
         }

         var2 += var4;
      }
   }

   public static final Buffer commonWriteByte(Buffer var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Segment var3 = var0.writableSegment$okio(1);
      byte[] var4 = var3.data;
      int var2 = var3.limit++;
      var4[var2] = (byte)var1;
      var0.setSize$okio(var0.size() + 1L);
      return var0;
   }

   public static final Buffer commonWriteDecimalLong(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      long var11;
      int var5 = (var11 = var1 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      if (var5 == 0) {
         return var0.writeByte(48);
      } else {
         boolean var4 = false;
         int var3 = 1;
         long var7 = var1;
         if (var5 < 0) {
            var7 = -var1;
            if (var7 < 0L) {
               return var0.writeUtf8("-9223372036854775808");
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

         Segment var10 = var0.writableSegment$okio(var5);
         byte[] var9 = var10.data;

         for(var3 = var10.limit + var5; var7 != 0L; var7 /= var1) {
            var1 = (long)10;
            int var6 = (int)(var7 % var1);
            --var3;
            var9[var3] = getHEX_DIGIT_BYTES()[var6];
         }

         if (var4) {
            var9[var3 - 1] = (byte)45;
         }

         var10.limit += var5;
         var0.setSize$okio(var0.size() + (long)var5);
         return var0;
      }
   }

   public static final Buffer commonWriteHexadecimalUnsignedLong(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 == 0L) {
         return var0.writeByte(48);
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
         int var4 = (int)(((var6 & 63L) + (var6 >>> 32 & 63L) + (long)3) / (long)4);
         Segment var8 = var0.writableSegment$okio(var4);
         byte[] var9 = var8.data;
         int var3 = var8.limit + var4 - 1;

         for(int var5 = var8.limit; var3 >= var5; --var3) {
            var9[var3] = getHEX_DIGIT_BYTES()[(int)(15L & var1)];
            var1 >>>= 4;
         }

         var8.limit += var4;
         var0.setSize$okio(var0.size() + (long)var4);
         return var0;
      }
   }

   public static final Buffer commonWriteInt(Buffer var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Segment var4 = var0.writableSegment$okio(4);
      byte[] var5 = var4.data;
      int var2 = var4.limit;
      int var3 = var2 + 1;
      var5[var2] = (byte)(var1 >>> 24 & 255);
      var2 = var3 + 1;
      var5[var3] = (byte)(var1 >>> 16 & 255);
      var3 = var2 + 1;
      var5[var2] = (byte)(var1 >>> 8 & 255);
      var5[var3] = (byte)(var1 & 255);
      var4.limit = var3 + 1;
      var0.setSize$okio(var0.size() + 4L);
      return var0;
   }

   public static final Buffer commonWriteLong(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Segment var6 = var0.writableSegment$okio(8);
      byte[] var5 = var6.data;
      int var4 = var6.limit;
      int var3 = var4 + 1;
      var5[var4] = (byte)((int)(var1 >>> 56 & 255L));
      var4 = var3 + 1;
      var5[var3] = (byte)((int)(var1 >>> 48 & 255L));
      var3 = var4 + 1;
      var5[var4] = (byte)((int)(var1 >>> 40 & 255L));
      var4 = var3 + 1;
      var5[var3] = (byte)((int)(var1 >>> 32 & 255L));
      var3 = var4 + 1;
      var5[var4] = (byte)((int)(var1 >>> 24 & 255L));
      var4 = var3 + 1;
      var5[var3] = (byte)((int)(var1 >>> 16 & 255L));
      var3 = var4 + 1;
      var5[var4] = (byte)((int)(var1 >>> 8 & 255L));
      var5[var3] = (byte)((int)(var1 & 255L));
      var6.limit = var3 + 1;
      var0.setSize$okio(var0.size() + 8L);
      return var0;
   }

   public static final Buffer commonWriteShort(Buffer var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Segment var4 = var0.writableSegment$okio(2);
      byte[] var5 = var4.data;
      int var3 = var4.limit;
      int var2 = var3 + 1;
      var5[var3] = (byte)(var1 >>> 8 & 255);
      var5[var2] = (byte)(var1 & 255);
      var4.limit = var2 + 1;
      var0.setSize$okio(var0.size() + 2L);
      return var0;
   }

   public static final Buffer commonWriteUtf8(Buffer var0, String var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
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

         StringBuilder var10;
         if (!var4) {
            var10 = new StringBuilder();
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
               var10 = new StringBuilder();
               var10.append("endIndex > string.length: ");
               var10.append(var3);
               var10.append(" > ");
               var10.append(var1.length());
               throw (Throwable)(new IllegalArgumentException(var10.toString().toString()));
            } else {
               while(true) {
                  while(var2 < var3) {
                     char var7 = var1.charAt(var2);
                     int var6;
                     Segment var8;
                     int var12;
                     if (var7 < 128) {
                        var8 = var0.writableSegment$okio(1);
                        byte[] var9 = var8.data;
                        int var11 = var8.limit - var2;
                        var6 = Math.min(var3, 8192 - var11);
                        var12 = var2 + 1;
                        var9[var2 + var11] = (byte)var7;

                        for(var2 = var12; var2 < var6; var2 = var12) {
                           var7 = var1.charAt(var2);
                           if (var7 >= 128) {
                              break;
                           }

                           var12 = var2 + 1;
                           var9[var2 + var11] = (byte)var7;
                        }

                        var12 = var11 + var2 - var8.limit;
                        var8.limit += var12;
                        var0.setSize$okio(var0.size() + (long)var12);
                     } else {
                        if (var7 < 2048) {
                           var8 = var0.writableSegment$okio(2);
                           var8.data[var8.limit] = (byte)(var7 >> 6 | 192);
                           var8.data[var8.limit + 1] = (byte)(var7 & 63 | 128);
                           var8.limit += 2;
                           var0.setSize$okio(var0.size() + 2L);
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
                                    var8 = var0.writableSegment$okio(4);
                                    var8.data[var8.limit] = (byte)(var12 >> 18 | 240);
                                    var8.data[var8.limit + 1] = (byte)(var12 >> 12 & 63 | 128);
                                    var8.data[var8.limit + 2] = (byte)(var12 >> 6 & 63 | 128);
                                    var8.data[var8.limit + 3] = (byte)(var12 & 63 | 128);
                                    var8.limit += 4;
                                    var0.setSize$okio(var0.size() + 4L);
                                    var2 += 2;
                                    continue;
                                 }
                              }

                              var0.writeByte(63);
                              var2 = var6;
                              continue;
                           }

                           var8 = var0.writableSegment$okio(3);
                           var8.data[var8.limit] = (byte)(var7 >> 12 | 224);
                           var8.data[var8.limit + 1] = (byte)(63 & var7 >> 6 | 128);
                           var8.data[var8.limit + 2] = (byte)(var7 & 63 | 128);
                           var8.limit += 3;
                           var0.setSize$okio(var0.size() + 3L);
                        }

                        ++var2;
                     }
                  }

                  return var0;
               }
            }
         }
      }
   }

   public static final Buffer commonWriteUtf8CodePoint(Buffer var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 < 128) {
         var0.writeByte(var1);
      } else {
         Segment var4;
         if (var1 < 2048) {
            var4 = var0.writableSegment$okio(2);
            var4.data[var4.limit] = (byte)(var1 >> 6 | 192);
            var4.data[var4.limit + 1] = (byte)(var1 & 63 | 128);
            var4.limit += 2;
            var0.setSize$okio(var0.size() + 2L);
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
               var0.writeByte(63);
            } else if (var1 < 65536) {
               var4 = var0.writableSegment$okio(3);
               var4.data[var4.limit] = (byte)(var1 >> 12 | 224);
               var4.data[var4.limit + 1] = (byte)(var1 >> 6 & 63 | 128);
               var4.data[var4.limit + 2] = (byte)(var1 & 63 | 128);
               var4.limit += 3;
               var0.setSize$okio(var0.size() + 3L);
            } else {
               if (var1 > 1114111) {
                  throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected code point: 0x", _UtilKt.toHexString(var1)));
               }

               var4 = var0.writableSegment$okio(4);
               var4.data[var4.limit] = (byte)(var1 >> 18 | 240);
               var4.data[var4.limit + 1] = (byte)(var1 >> 12 & 63 | 128);
               var4.data[var4.limit + 2] = (byte)(var1 >> 6 & 63 | 128);
               var4.data[var4.limit + 3] = (byte)(var1 & 63 | 128);
               var4.limit += 4;
               var0.setSize$okio(var0.size() + 4L);
            }
         }
      }

      return var0;
   }

   public static final byte[] getHEX_DIGIT_BYTES() {
      return HEX_DIGIT_BYTES;
   }

   // $FF: synthetic method
   public static void getHEX_DIGIT_BYTES$annotations() {
   }

   public static final boolean rangeEquals(Segment var0, int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "segment");
      Intrinsics.checkNotNullParameter(var2, "bytes");
      int var5 = var0.limit;

      Segment var8;
      for(byte[] var9 = var0.data; var3 < var4; var0 = var8) {
         int var6 = var5;
         var8 = var0;
         int var7 = var1;
         if (var1 == var5) {
            var8 = var0.next;
            Intrinsics.checkNotNull(var8);
            var9 = var8.data;
            var7 = var8.pos;
            var6 = var8.limit;
         }

         if (var9[var7] != var2[var3]) {
            return false;
         }

         var1 = var7 + 1;
         ++var3;
         var5 = var6;
      }

      return true;
   }

   public static final String readUtf8Line(Buffer var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var5;
      String var6;
      if (var1 > 0L) {
         long var3 = var1 - 1L;
         if (var0.getByte(var3) == (byte)13) {
            var5 = var0.readUtf8(var3);
            var0.skip(2L);
            var6 = var5;
            return var6;
         }
      }

      var5 = var0.readUtf8(var1);
      var0.skip(1L);
      var6 = var5;
      return var6;
   }

   public static final <T> T seek(Buffer var0, long var1, Function2<? super Segment, ? super Long, ? extends T> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var3, "lambda");
      Segment var8 = var0.head;
      if (var8 == null) {
         return var3.invoke((Object)null, -1L);
      } else {
         long var4;
         if (var0.size() - var1 < var1) {
            for(var4 = var0.size(); var4 > var1; var4 -= (long)(var8.limit - var8.pos)) {
               var8 = var8.prev;
               Intrinsics.checkNotNull(var8);
            }

            return var3.invoke(var8, var4);
         } else {
            var4 = 0L;

            while(true) {
               long var6 = (long)(var8.limit - var8.pos) + var4;
               if (var6 > var1) {
                  return var3.invoke(var8, var4);
               }

               var8 = var8.next;
               Intrinsics.checkNotNull(var8);
               var4 = var6;
            }
         }
      }
   }

   public static final int selectPrefix(Buffer var0, Options var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "options");
      Segment var12 = var0.head;
      int var3 = -2;
      if (var12 == null) {
         if (!var2) {
            var3 = -1;
         }

         return var3;
      } else {
         byte[] var15 = var12.data;
         var3 = var12.pos;
         int var4 = var12.limit;
         int[] var14 = var1.getTrie$okio();
         Segment var11 = var12;
         int var5 = 0;
         int var6 = -1;
         byte[] var17 = var15;

         while(true) {
            int var8 = var5 + 1;
            int var10 = var14[var5];
            int var7 = var8 + 1;
            var5 = var14[var8];
            if (var5 != -1) {
               var6 = var5;
            }

            Segment var16;
            label100: {
               if (var11 != null) {
                  int var9;
                  if (var10 >= 0) {
                     var8 = var3 + 1;
                     byte var20 = var17[var3];

                     for(var3 = var7; var3 != var7 + var10; ++var3) {
                        if ((var20 & 255) == var14[var3]) {
                           var9 = var14[var3 + var10];
                           var7 = var9;
                           var5 = var4;
                           var16 = var11;
                           var3 = var8;
                           if (var8 == var4) {
                              Segment var13 = var11.next;
                              Intrinsics.checkNotNull(var13);
                              var4 = var13.pos;
                              byte[] var21 = var13.data;
                              var8 = var13.limit;
                              var17 = var21;
                              var7 = var9;
                              var5 = var8;
                              var16 = var13;
                              var3 = var4;
                              if (var13 == var12) {
                                 var16 = null;
                                 var3 = var4;
                                 var5 = var8;
                                 var7 = var9;
                                 var17 = var21;
                              }
                           }
                           break label100;
                        }
                     }

                     return var6;
                  }

                  var5 = var7;

                  while(true) {
                     var9 = var3 + 1;
                     byte var18 = var17[var3];
                     var8 = var5 + 1;
                     if ((var18 & 255) != var14[var5]) {
                        return var6;
                     }

                     boolean var19;
                     if (var8 == var7 + var10 * -1) {
                        var19 = true;
                     } else {
                        var19 = false;
                     }

                     if (var9 == var4) {
                        Intrinsics.checkNotNull(var11);
                        var16 = var11.next;
                        Intrinsics.checkNotNull(var16);
                        var4 = var16.pos;
                        var17 = var16.data;
                        var3 = var16.limit;
                        if (var16 == var12) {
                           if (!var19) {
                              break;
                           }

                           var16 = null;
                        }
                     } else {
                        var3 = var4;
                        var4 = var9;
                        var16 = var11;
                     }

                     if (var19) {
                        var7 = var14[var8];
                        var5 = var3;
                        var3 = var4;
                        break label100;
                     }

                     var5 = var4;
                     var4 = var3;
                     var3 = var5;
                     var11 = var16;
                     var5 = var8;
                  }
               }

               if (var2) {
                  return -2;
               }

               return var6;
            }

            if (var7 >= 0) {
               return var7;
            }

            var7 = -var7;
            var4 = var5;
            var5 = var7;
            var11 = var16;
         }
      }
   }

   // $FF: synthetic method
   public static int selectPrefix$default(Buffer var0, Options var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return selectPrefix(var0, var1, var2);
   }
}
