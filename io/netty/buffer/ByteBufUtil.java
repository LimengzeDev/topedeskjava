package io.netty.buffer;

import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.Recycler;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Locale;

public final class ByteBufUtil {
   private static final FastThreadLocal<CharBuffer> CHAR_BUFFERS;
   static final ByteBufAllocator DEFAULT_ALLOCATOR;
   private static final ByteProcessor FIND_NON_ASCII;
   private static final int MAX_BYTES_PER_CHAR_UTF8;
   private static final int MAX_CHAR_BUFFER_SIZE;
   private static final int THREAD_LOCAL_BUFFER_SIZE;
   static final int WRITE_CHUNK_SIZE = 8192;
   private static final byte WRITE_UTF_UNKNOWN = 63;
   private static final InternalLogger logger;

   static {
      InternalLogger var2 = InternalLoggerFactory.getInstance(ByteBufUtil.class);
      logger = var2;
      CHAR_BUFFERS = new FastThreadLocal<CharBuffer>() {
         protected CharBuffer initialValue() throws Exception {
            return CharBuffer.allocate(1024);
         }
      };
      MAX_BYTES_PER_CHAR_UTF8 = (int)CharsetUtil.encoder(CharsetUtil.UTF_8).maxBytesPerChar();
      String var1;
      if (PlatformDependent.isAndroid()) {
         var1 = "unpooled";
      } else {
         var1 = "pooled";
      }

      String var3 = SystemPropertyUtil.get("io.netty.allocator.type", var1).toLowerCase(Locale.US).trim();
      Object var4;
      if ("unpooled".equals(var3)) {
         var4 = UnpooledByteBufAllocator.DEFAULT;
         var2.debug("-Dio.netty.allocator.type: {}", (Object)var3);
      } else if ("pooled".equals(var3)) {
         var4 = PooledByteBufAllocator.DEFAULT;
         var2.debug("-Dio.netty.allocator.type: {}", (Object)var3);
      } else {
         var4 = PooledByteBufAllocator.DEFAULT;
         var2.debug("-Dio.netty.allocator.type: pooled (unknown: {})", (Object)var3);
      }

      DEFAULT_ALLOCATOR = (ByteBufAllocator)var4;
      int var0 = SystemPropertyUtil.getInt("io.netty.threadLocalDirectBufferSize", 0);
      THREAD_LOCAL_BUFFER_SIZE = var0;
      var2.debug("-Dio.netty.threadLocalDirectBufferSize: {}", (Object)var0);
      var0 = SystemPropertyUtil.getInt("io.netty.maxThreadLocalCharBufferSize", 16384);
      MAX_CHAR_BUFFER_SIZE = var0;
      var2.debug("-Dio.netty.maxThreadLocalCharBufferSize: {}", (Object)var0);
      FIND_NON_ASCII = new ByteProcessor() {
         public boolean process(byte var1) {
            boolean var2;
            if (var1 >= 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      };
   }

   private ByteBufUtil() {
   }

   public static void appendPrettyHexDump(StringBuilder var0, ByteBuf var1) {
      appendPrettyHexDump(var0, var1, var1.readerIndex(), var1.readableBytes());
   }

   public static void appendPrettyHexDump(StringBuilder var0, ByteBuf var1, int var2, int var3) {
      ByteBufUtil.HexUtil.appendPrettyHexDump(var0, var1, var2, var3);
   }

   public static int compare(ByteBuf var0, ByteBuf var1) {
      int var8 = var0.readableBytes();
      int var7 = var1.readableBytes();
      int var6 = Math.min(var8, var7);
      int var9 = var6 >>> 2;
      int var5 = var0.readerIndex();
      int var4 = var1.readerIndex();
      int var2 = var5;
      int var3 = var4;
      if (var9 > 0) {
         boolean var12;
         if (var0.order() == ByteOrder.BIG_ENDIAN) {
            var12 = true;
         } else {
            var12 = false;
         }

         var3 = var9 << 2;
         long var10;
         if (var0.order() == var1.order()) {
            if (var12) {
               var10 = compareUintBigEndian(var0, var1, var5, var4, var3);
            } else {
               var10 = compareUintLittleEndian(var0, var1, var5, var4, var3);
            }
         } else if (var12) {
            var10 = compareUintBigEndianA(var0, var1, var5, var4, var3);
         } else {
            var10 = compareUintBigEndianB(var0, var1, var5, var4, var3);
         }

         if (var10 != 0L) {
            return (int)Math.min(2147483647L, Math.max(-2147483648L, var10));
         }

         var2 = var5 + var3;
         var3 += var4;
      }

      var4 = var3;

      for(var3 = var2; var3 < (var6 & 3) + var2; ++var4) {
         var5 = var0.getUnsignedByte(var3) - var1.getUnsignedByte(var4);
         if (var5 != 0) {
            return var5;
         }

         ++var3;
      }

      return var8 - var7;
   }

   private static long compareUintBigEndian(ByteBuf var0, ByteBuf var1, int var2, int var3, int var4) {
      int var5 = var3;

      for(var3 = var2; var3 < var4 + var2; var5 += 4) {
         long var6 = var0.getUnsignedInt(var3) - var1.getUnsignedInt(var5);
         if (var6 != 0L) {
            return var6;
         }

         var3 += 4;
      }

      return 0L;
   }

   private static long compareUintBigEndianA(ByteBuf var0, ByteBuf var1, int var2, int var3, int var4) {
      int var5 = var3;

      for(var3 = var2; var3 < var4 + var2; var5 += 4) {
         long var6 = var0.getUnsignedInt(var3) - var1.getUnsignedIntLE(var5);
         if (var6 != 0L) {
            return var6;
         }

         var3 += 4;
      }

      return 0L;
   }

   private static long compareUintBigEndianB(ByteBuf var0, ByteBuf var1, int var2, int var3, int var4) {
      int var5 = var3;

      for(var3 = var2; var3 < var4 + var2; var5 += 4) {
         long var6 = var0.getUnsignedIntLE(var3) - var1.getUnsignedInt(var5);
         if (var6 != 0L) {
            return var6;
         }

         var3 += 4;
      }

      return 0L;
   }

   private static long compareUintLittleEndian(ByteBuf var0, ByteBuf var1, int var2, int var3, int var4) {
      int var5 = var3;

      for(var3 = var2; var3 < var4 + var2; var5 += 4) {
         long var6 = var0.getUnsignedIntLE(var3) - var1.getUnsignedIntLE(var5);
         if (var6 != 0L) {
            return var6;
         }

         var3 += 4;
      }

      return 0L;
   }

   public static void copy(AsciiString var0, int var1, ByteBuf var2, int var3) {
      if (!MathUtil.isOutOfBounds(var1, var3, var0.length())) {
         ((ByteBuf)ObjectUtil.checkNotNull(var2, "dst")).writeBytes(var0.array(), var1 + var0.arrayOffset(), var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("expected: 0 <= srcIdx(");
         var4.append(var1);
         var4.append(") <= srcIdx + length(");
         var4.append(var3);
         var4.append(") <= srcLen(");
         var4.append(var0.length());
         var4.append(')');
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public static void copy(AsciiString var0, int var1, ByteBuf var2, int var3, int var4) {
      if (!MathUtil.isOutOfBounds(var1, var4, var0.length())) {
         ((ByteBuf)ObjectUtil.checkNotNull(var2, "dst")).setBytes(var3, var0.array(), var1 + var0.arrayOffset(), var4);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("expected: 0 <= srcIdx(");
         var5.append(var1);
         var5.append(") <= srcIdx + length(");
         var5.append(var4);
         var5.append(") <= srcLen(");
         var5.append(var0.length());
         var5.append(')');
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   public static void copy(AsciiString var0, ByteBuf var1) {
      copy(var0, 0, var1, var0.length());
   }

   public static byte decodeHexByte(CharSequence var0, int var1) {
      return StringUtil.decodeHexByte(var0, var1);
   }

   public static byte[] decodeHexDump(CharSequence var0) {
      return StringUtil.decodeHexDump(var0, 0, var0.length());
   }

   public static byte[] decodeHexDump(CharSequence var0, int var1, int var2) {
      return StringUtil.decodeHexDump(var0, var1, var2);
   }

   static String decodeString(ByteBuf var0, int var1, int var2, Charset var3) {
      if (var2 == 0) {
         return "";
      } else {
         CharsetDecoder var6 = CharsetUtil.decoder(var3);
         int var4 = (int)((double)var2 * (double)var6.maxCharsPerByte());
         FastThreadLocal var7 = CHAR_BUFFERS;
         CharBuffer var10 = (CharBuffer)var7.get();
         if (var10.length() < var4) {
            CharBuffer var5 = CharBuffer.allocate(var4);
            var10 = var5;
            if (var4 <= MAX_CHAR_BUFFER_SIZE) {
               var7.set(var5);
               var10 = var5;
            }
         } else {
            var10.clear();
         }

         if (var0.nioBufferCount() == 1) {
            decodeString(var6, var0.nioBuffer(var1, var2), var10);
         } else {
            ByteBuf var11 = var0.alloc().heapBuffer(var2);

            try {
               var11.writeBytes(var0, var1, var2);
               decodeString(var6, var11.internalNioBuffer(var11.readerIndex(), var2), var10);
            } finally {
               var11.release();
            }
         }

         return var10.flip().toString();
      }
   }

   private static void decodeString(CharsetDecoder var0, ByteBuffer var1, CharBuffer var2) {
      try {
         CoderResult var5 = var0.decode(var1, var2, true);
         if (!var5.isUnderflow()) {
            var5.throwException();
         }

         CoderResult var4 = var0.flush(var2);
         if (!var4.isUnderflow()) {
            var4.throwException();
         }

      } catch (CharacterCodingException var3) {
         throw new IllegalStateException(var3);
      }
   }

   public static ByteBuf encodeString(ByteBufAllocator var0, CharBuffer var1, Charset var2) {
      return encodeString0(var0, false, var1, var2, 0);
   }

   public static ByteBuf encodeString(ByteBufAllocator var0, CharBuffer var1, Charset var2, int var3) {
      return encodeString0(var0, false, var1, var2, var3);
   }

   static ByteBuf encodeString0(ByteBufAllocator var0, boolean var1, CharBuffer var2, Charset var3, int var4) {
      CharsetEncoder var12 = CharsetUtil.encoder(var3);
      var4 += (int)((double)var2.remaining() * (double)var12.maxBytesPerChar());
      ByteBuf var10;
      if (var1) {
         var10 = var0.heapBuffer(var4);
      } else {
         var10 = var0.buffer(var4);
      }

      try {
         ByteBuffer var5 = var10.internalNioBuffer(var10.readerIndex(), var4);
         var4 = var5.position();
         CoderResult var11 = var12.encode(var2, var5, true);
         if (!var11.isUnderflow()) {
            var11.throwException();
         }

         var11 = var12.flush(var5);
         if (!var11.isUnderflow()) {
            var11.throwException();
         }

         var10.writerIndex(var10.writerIndex() + var5.position() - var4);
         return var10;
      } catch (CharacterCodingException var8) {
         IllegalStateException var13 = new IllegalStateException(var8);
         throw var13;
      } finally {
         var10.release();
      }
   }

   public static boolean ensureWritableSuccess(int var0) {
      boolean var1;
      if (var0 != 0 && var0 != 2) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean equals(ByteBuf var0, int var1, ByteBuf var2, int var3, int var4) {
      if (var1 >= 0 && var3 >= 0 && var4 >= 0) {
         if (var0.writerIndex() - var4 >= var1 && var2.writerIndex() - var4 >= var3) {
            int var6 = var4 >>> 3;
            int var8 = var4 & 7;
            int var7 = var6;
            var4 = var1;
            int var5 = var3;
            if (var0.order() == var2.order()) {
               var4 = var3;
               var5 = var1;
               var7 = var6;

               while(true) {
                  var1 = var5;
                  var3 = var4;
                  var6 = var8;
                  if (var7 <= 0) {
                     break;
                  }

                  if (var0.getLong(var5) != var2.getLong(var4)) {
                     return false;
                  }

                  var5 += 8;
                  var4 += 8;
                  --var7;
               }
            } else {
               while(true) {
                  var1 = var4;
                  var3 = var5;
                  var6 = var8;
                  if (var7 <= 0) {
                     break;
                  }

                  if (var0.getLong(var4) != swapLong(var2.getLong(var5))) {
                     return false;
                  }

                  var4 += 8;
                  var5 += 8;
                  --var7;
               }
            }

            while(var6 > 0) {
               if (var0.getByte(var1) != var2.getByte(var3)) {
                  return false;
               }

               ++var1;
               ++var3;
               --var6;
            }

            return true;
         } else {
            return false;
         }
      } else {
         throw new IllegalArgumentException("All indexes and lengths must be non-negative");
      }
   }

   public static boolean equals(ByteBuf var0, ByteBuf var1) {
      int var2 = var0.readableBytes();
      return var2 != var1.readableBytes() ? false : equals(var0, var0.readerIndex(), var1, var1.readerIndex(), var2);
   }

   private static int firstIndexOf(ByteBuf var0, int var1, int var2, byte var3) {
      var1 = Math.max(var1, 0);
      return var1 < var2 && var0.capacity() != 0 ? var0.forEachByte(var1, var2 - var1, new ByteProcessor.IndexOfProcessor(var3)) : -1;
   }

   private static void getBytes(ByteBuffer var0, byte[] var1, int var2, int var3, OutputStream var4, int var5) throws IOException {
      int var6;
      do {
         var6 = Math.min(var3, var5);
         var0.get(var1, var2, var6);
         var4.write(var1, var2, var6);
         var6 = var5 - var6;
         var5 = var6;
      } while(var6 > 0);

   }

   public static byte[] getBytes(ByteBuf var0) {
      return getBytes(var0, var0.readerIndex(), var0.readableBytes());
   }

   public static byte[] getBytes(ByteBuf var0, int var1, int var2) {
      return getBytes(var0, var1, var2, true);
   }

   public static byte[] getBytes(ByteBuf var0, int var1, int var2, boolean var3) {
      if (!MathUtil.isOutOfBounds(var1, var2, var0.capacity())) {
         if (var0.hasArray()) {
            if (!var3 && var1 == 0 && var2 == var0.capacity()) {
               return var0.array();
            } else {
               var1 += var0.arrayOffset();
               return Arrays.copyOfRange(var0.array(), var1, var2 + var1);
            }
         } else {
            byte[] var5 = new byte[var2];
            var0.getBytes(var1, var5);
            return var5;
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("expected: 0 <= start(");
         var4.append(var1);
         var4.append(") <= start + length(");
         var4.append(var2);
         var4.append(") <= buf.capacity(");
         var4.append(var0.capacity());
         var4.append(')');
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public static int hashCode(ByteBuf var0) {
      int var2 = var0.readableBytes();
      int var1 = var2 >>> 2;
      int var8 = var2 & 3;
      var2 = var0.readerIndex();
      ByteOrder var9 = var0.order();
      ByteOrder var10 = ByteOrder.BIG_ENDIAN;
      byte var7 = 1;
      int var3;
      int var4;
      int var5;
      int var6;
      if (var9 == var10) {
         var3 = 1;
         var4 = var2;
         var6 = var1;

         while(true) {
            var5 = var8;
            var2 = var4;
            var1 = var3;
            if (var6 <= 0) {
               break;
            }

            var3 = var3 * 31 + var0.getInt(var4);
            var4 += 4;
            --var6;
         }
      } else {
         var4 = 1;
         var3 = var2;
         var6 = var1;

         while(true) {
            var5 = var8;
            var2 = var3;
            var1 = var4;
            if (var6 <= 0) {
               break;
            }

            var4 = var4 * 31 + swapInt(var0.getInt(var3));
            var3 += 4;
            --var6;
         }
      }

      while(var5 > 0) {
         var1 = var1 * 31 + var0.getByte(var2);
         --var5;
         ++var2;
      }

      if (var1 == 0) {
         var1 = var7;
      }

      return var1;
   }

   public static String hexDump(ByteBuf var0) {
      return hexDump(var0, var0.readerIndex(), var0.readableBytes());
   }

   public static String hexDump(ByteBuf var0, int var1, int var2) {
      return ByteBufUtil.HexUtil.hexDump(var0, var1, var2);
   }

   public static String hexDump(byte[] var0) {
      return hexDump((byte[])var0, 0, var0.length);
   }

   public static String hexDump(byte[] var0, int var1, int var2) {
      return ByteBufUtil.HexUtil.hexDump(var0, var1, var2);
   }

   public static int indexOf(ByteBuf var0, int var1, int var2, byte var3) {
      return var1 <= var2 ? firstIndexOf(var0, var1, var2, var3) : lastIndexOf(var0, var1, var2, var3);
   }

   public static int indexOf(ByteBuf var0, ByteBuf var1) {
      int var3 = var1.readableBytes();
      int var4 = var0.readableBytes();

      for(int var2 = 0; var2 < var3 - var4 + 1; ++var2) {
         if (equals(var0, var0.readerIndex(), var1, var1.readerIndex() + var2, var0.readableBytes())) {
            return var1.readerIndex() + var2;
         }
      }

      return -1;
   }

   private static boolean isAscii(ByteBuf var0, int var1, int var2) {
      boolean var3;
      if (var0.forEachByte(var1, var2, FIND_NON_ASCII) == -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static boolean isText(ByteBuf var0, int var1, int var2, Charset var3) {
      ObjectUtil.checkNotNull(var0, "buf");
      ObjectUtil.checkNotNull(var3, "charset");
      int var4 = var0.readerIndex();
      int var5 = var0.readableBytes();
      if (var1 >= 0 && var2 >= 0 && var1 <= var4 + var5 - var2) {
         if (var3.equals(CharsetUtil.UTF_8)) {
            return isUtf8(var0, var1, var2);
         } else if (var3.equals(CharsetUtil.US_ASCII)) {
            return isAscii(var0, var1, var2);
         } else {
            CharsetDecoder var6 = CharsetUtil.decoder(var3, CodingErrorAction.REPORT, CodingErrorAction.REPORT);

            boolean var10001;
            label117: {
               try {
                  if (var0.nioBufferCount() == 1) {
                     var6.decode(var0.nioBuffer(var1, var2));
                     break label117;
                  }
               } catch (CharacterCodingException var17) {
                  var10001 = false;
                  return false;
               }

               ByteBuf var19;
               try {
                  var19 = var0.alloc().heapBuffer(var2);
               } catch (CharacterCodingException var16) {
                  var10001 = false;
                  return false;
               }

               try {
                  var19.writeBytes(var0, var1, var2);
                  var6.decode(var19.internalNioBuffer(var19.readerIndex(), var2));
               } finally {
                  try {
                     var19.release();
                  } catch (CharacterCodingException var13) {
                     var10001 = false;
                     return false;
                  }
               }
            }

            try {
               return true;
            } catch (CharacterCodingException var14) {
               var10001 = false;
               return false;
            }
         }
      } else {
         StringBuilder var18 = new StringBuilder();
         var18.append("index: ");
         var18.append(var1);
         var18.append(" length: ");
         var18.append(var2);
         throw new IndexOutOfBoundsException(var18.toString());
      }
   }

   public static boolean isText(ByteBuf var0, Charset var1) {
      return isText(var0, var0.readerIndex(), var0.readableBytes(), var1);
   }

   private static boolean isUtf8(ByteBuf var0, int var1, int var2) {
      int var3 = var2 + var1;

      while(true) {
         while(true) {
            while(var1 < var3) {
               var2 = var1 + 1;
               byte var7 = var0.getByte(var1);
               if ((var7 & 128) != 0) {
                  if ((var7 & 224) != 192) {
                     int var4;
                     byte var8;
                     byte var9;
                     if ((var7 & 240) == 224) {
                        if (var2 > var3 - 2) {
                           return false;
                        }

                        var4 = var2 + 1;
                        var8 = var0.getByte(var2);
                        var9 = var0.getByte(var4);
                        if ((var8 & 192) != 128 || (var9 & 192) != 128) {
                           return false;
                        }

                        var1 = var7 & 15;
                        if (var1 == 0 && (var8 & 255) < 160) {
                           return false;
                        }

                        if (var1 == 13 && (var8 & 255) > 159) {
                           return false;
                        }

                        var1 = var4 + 1;
                     } else {
                        if ((var7 & 248) == 240) {
                           if (var2 > var3 - 3) {
                              return false;
                           }

                           int var5 = var2 + 1;
                           var8 = var0.getByte(var2);
                           var4 = var5 + 1;
                           byte var6 = var0.getByte(var5);
                           var9 = var0.getByte(var4);
                           if ((var8 & 192) == 128 && (var6 & 192) == 128 && (var9 & 192) == 128) {
                              var1 = var7 & 255;
                              if (var1 <= 244 && (var1 != 240 || (var8 & 255) >= 144) && (var1 != 244 || (var8 & 255) <= 143)) {
                                 var1 = var4 + 1;
                                 continue;
                              }
                           }
                        }

                        return false;
                     }
                  } else {
                     if (var2 >= var3) {
                        return false;
                     }

                     if ((var0.getByte(var2) & 192) != 128) {
                        return false;
                     }

                     if ((var7 & 255) < 194) {
                        return false;
                     }

                     var1 = var2 + 1;
                  }
               } else {
                  var1 = var2;
               }
            }

            return true;
         }
      }
   }

   private static int lastIndexOf(ByteBuf var0, int var1, int var2, byte var3) {
      var1 = Math.min(var1, var0.capacity());
      return var1 >= 0 && var0.capacity() != 0 ? var0.forEachByteDesc(var2, var1 - var2, new ByteProcessor.IndexOfProcessor(var3)) : -1;
   }

   public static String prettyHexDump(ByteBuf var0) {
      return prettyHexDump(var0, var0.readerIndex(), var0.readableBytes());
   }

   public static String prettyHexDump(ByteBuf var0, int var1, int var2) {
      return ByteBufUtil.HexUtil.prettyHexDump(var0, var1, var2);
   }

   public static ByteBuf readBytes(ByteBufAllocator var0, ByteBuf var1, int var2) {
      ByteBuf var5 = var0.buffer(var2);

      try {
         var1.readBytes(var5);
         return var5;
      } finally {
         var5.release();
      }
   }

   static void readBytes(ByteBufAllocator var0, ByteBuffer var1, int var2, int var3, OutputStream var4) throws IOException {
      if (var1.hasArray()) {
         var4.write(var1.array(), var2 + var1.arrayOffset(), var3);
      } else {
         int var5 = Math.min(var3, 8192);
         var1.clear().position(var2);
         if (var0.isDirectBufferPooled()) {
            ByteBuf var8 = var0.heapBuffer(var5);

            try {
               getBytes(var1, var8.array(), var8.arrayOffset(), var5, var4, var3);
            } finally {
               var8.release();
            }
         } else {
            getBytes(var1, new byte[var5], 0, var5, var4, var3);
         }
      }

   }

   public static int reserveAndWriteUtf8(ByteBuf var0, CharSequence var1, int var2) {
      while(!(var0 instanceof AbstractByteBuf)) {
         if (!(var0 instanceof WrappedByteBuf)) {
            byte[] var4 = var1.toString().getBytes(CharsetUtil.UTF_8);
            var0.writeBytes(var4);
            return var4.length;
         }

         var0 = var0.unwrap();
      }

      AbstractByteBuf var3 = (AbstractByteBuf)var0;
      var3.ensureWritable0(var2);
      var2 = writeUtf8(var3, var3.writerIndex, var1, var1.length());
      var3.writerIndex += var2;
      return var2;
   }

   public static ByteBuf setShortBE(ByteBuf var0, int var1, int var2) {
      if (var0.order() == ByteOrder.BIG_ENDIAN) {
         var0 = var0.setShort(var1, var2);
      } else {
         var0 = var0.setShortLE(var1, var2);
      }

      return var0;
   }

   public static int swapInt(int var0) {
      return Integer.reverseBytes(var0);
   }

   public static long swapLong(long var0) {
      return Long.reverseBytes(var0);
   }

   public static int swapMedium(int var0) {
      int var1 = var0 >>> 16 & 255 | var0 << 16 & 16711680 | '\uff00' & var0;
      var0 = var1;
      if ((8388608 & var1) != 0) {
         var0 = var1 | -16777216;
      }

      return var0;
   }

   public static short swapShort(short var0) {
      return Short.reverseBytes(var0);
   }

   public static ByteBuf threadLocalDirectBuffer() {
      if (THREAD_LOCAL_BUFFER_SIZE <= 0) {
         return null;
      } else {
         return (ByteBuf)(PlatformDependent.hasUnsafe() ? ByteBufUtil.ThreadLocalUnsafeDirectByteBuf.newInstance() : ByteBufUtil.ThreadLocalDirectByteBuf.newInstance());
      }
   }

   public static int utf8Bytes(CharSequence var0) {
      if (var0 instanceof AsciiString) {
         return var0.length();
      } else {
         int var3 = var0.length();

         int var1;
         for(var1 = 0; var1 < var3 && var0.charAt(var1) < 128; ++var1) {
         }

         int var2 = var1;
         if (var1 < var3) {
            var2 = var1 + utf8Bytes(var0, var1, var3);
         }

         return var2;
      }
   }

   private static int utf8Bytes(CharSequence var0, int var1, int var2) {
      int var5 = 0;
      int var4 = var1;
      var1 = var5;

      while(true) {
         var5 = var1;
         if (var4 >= var2) {
            break;
         }

         char var3 = var0.charAt(var4);
         if (var3 < 2048) {
            var1 += (127 - var3 >>> 31) + 1;
         } else if (StringUtil.isSurrogate(var3)) {
            if (!Character.isHighSurrogate(var3)) {
               ++var1;
            } else {
               ++var4;

               try {
                  var3 = var0.charAt(var4);
               } catch (IndexOutOfBoundsException var6) {
                  var5 = var1 + 1;
                  break;
               }

               if (!Character.isLowSurrogate(var3)) {
                  var1 += 2;
               } else {
                  var1 += 4;
               }
            }
         } else {
            var1 += 3;
         }

         ++var4;
      }

      return var5;
   }

   public static int utf8MaxBytes(int var0) {
      return var0 * MAX_BYTES_PER_CHAR_UTF8;
   }

   public static int utf8MaxBytes(CharSequence var0) {
      return utf8MaxBytes(var0.length());
   }

   static int writeAscii(AbstractByteBuf var0, int var1, CharSequence var2, int var3) {
      for(int var4 = 0; var4 < var3; ++var1) {
         var0._setByte(var1, AsciiString.c2b(var2.charAt(var4)));
         ++var4;
      }

      return var3;
   }

   public static int writeAscii(ByteBuf var0, CharSequence var1) {
      int var2 = var1.length();
      ByteBuf var3 = var0;
      if (var1 instanceof AsciiString) {
         AsciiString var6 = (AsciiString)var1;
         var0.writeBytes(var6.array(), var6.arrayOffset(), var2);
         return var2;
      } else {
         while(!(var3 instanceof AbstractByteBuf)) {
            if (!(var3 instanceof WrappedByteBuf)) {
               byte[] var4 = var1.toString().getBytes(CharsetUtil.US_ASCII);
               var3.writeBytes(var4);
               return var4.length;
            }

            var3 = var3.unwrap();
         }

         AbstractByteBuf var5 = (AbstractByteBuf)var3;
         var5.ensureWritable0(var2);
         var2 = writeAscii(var5, var5.writerIndex, var1, var2);
         var5.writerIndex += var2;
         return var2;
      }
   }

   public static ByteBuf writeAscii(ByteBufAllocator var0, CharSequence var1) {
      ByteBuf var2 = var0.buffer(var1.length());
      writeAscii(var2, var1);
      return var2;
   }

   public static ByteBuf writeMediumBE(ByteBuf var0, int var1) {
      if (var0.order() == ByteOrder.BIG_ENDIAN) {
         var0 = var0.writeMedium(var1);
      } else {
         var0 = var0.writeMediumLE(var1);
      }

      return var0;
   }

   public static ByteBuf writeShortBE(ByteBuf var0, int var1) {
      if (var0.order() == ByteOrder.BIG_ENDIAN) {
         var0 = var0.writeShort(var1);
      } else {
         var0 = var0.writeShortLE(var1);
      }

      return var0;
   }

   static int writeUtf8(AbstractByteBuf var0, int var1, CharSequence var2, int var3) {
      int var7 = 0;
      int var6 = var1;

      int var8;
      while(true) {
         var8 = var6;
         if (var7 >= var3) {
            break;
         }

         char var5 = var2.charAt(var7);
         if (var5 < 128) {
            var0._setByte(var6, (byte)var5);
            ++var6;
         } else if (var5 < 2048) {
            var8 = var6 + 1;
            var0._setByte(var6, (byte)(var5 >> 6 | 192));
            var6 = var8 + 1;
            var0._setByte(var8, (byte)(var5 & 63 | 128));
         } else {
            boolean var11 = StringUtil.isSurrogate(var5);
            int var9 = 63;
            if (var11) {
               if (!Character.isHighSurrogate(var5)) {
                  var0._setByte(var6, 63);
                  ++var6;
               } else {
                  ++var7;

                  char var4;
                  try {
                     var4 = var2.charAt(var7);
                  } catch (IndexOutOfBoundsException var12) {
                     var0._setByte(var6, 63);
                     var8 = var6 + 1;
                     break;
                  }

                  if (!Character.isLowSurrogate(var4)) {
                     int var10 = var6 + 1;
                     var0._setByte(var6, 63);
                     var8 = var10 + 1;
                     char var13;
                     if (Character.isHighSurrogate(var4)) {
                        var13 = (char)var9;
                     } else {
                        var13 = var4;
                     }

                     var0._setByte(var10, var13);
                     var6 = var8;
                  } else {
                     var8 = Character.toCodePoint(var5, var4);
                     var9 = var6 + 1;
                     var0._setByte(var6, (byte)(var8 >> 18 | 240));
                     var6 = var9 + 1;
                     var0._setByte(var9, (byte)(var8 >> 12 & 63 | 128));
                     var9 = var6 + 1;
                     var0._setByte(var6, (byte)(var8 >> 6 & 63 | 128));
                     var6 = var9 + 1;
                     var0._setByte(var9, (byte)(var8 & 63 | 128));
                  }
               }
            } else {
               var8 = var6 + 1;
               var0._setByte(var6, (byte)(var5 >> 12 | 224));
               var6 = var8 + 1;
               var0._setByte(var8, (byte)(63 & var5 >> 6 | 128));
               var0._setByte(var6, (byte)(var5 & 63 | 128));
               ++var6;
            }
         }

         ++var7;
      }

      return var8 - var1;
   }

   public static int writeUtf8(ByteBuf var0, CharSequence var1) {
      return reserveAndWriteUtf8(var0, var1, utf8MaxBytes(var1));
   }

   public static ByteBuf writeUtf8(ByteBufAllocator var0, CharSequence var1) {
      ByteBuf var2 = var0.buffer(utf8MaxBytes(var1));
      writeUtf8(var2, var1);
      return var2;
   }

   private static final class HexUtil {
      private static final char[] BYTE2CHAR = new char[256];
      private static final String[] BYTE2HEX = new String[256];
      private static final String[] BYTEPADDING = new String[16];
      private static final String[] HEXDUMP_ROWPREFIXES = new String[4096];
      private static final char[] HEXDUMP_TABLE = new char[1024];
      private static final String[] HEXPADDING = new String[16];

      static {
         char[] var5 = "0123456789abcdef".toCharArray();
         byte var2 = 0;

         int var0;
         int var1;
         char[] var4;
         for(var0 = 0; var0 < 256; ++var0) {
            var4 = HEXDUMP_TABLE;
            var1 = var0 << 1;
            var4[var1] = var5[var0 >>> 4 & 15];
            var4[var1 + 1] = var5[var0 & 15];
         }

         var0 = 0;

         while(true) {
            String[] var6 = HEXPADDING;
            int var3;
            StringBuilder var7;
            if (var0 >= var6.length) {
               var0 = 0;

               while(true) {
                  var6 = HEXDUMP_ROWPREFIXES;
                  StringBuilder var8;
                  if (var0 >= var6.length) {
                     var0 = 0;

                     while(true) {
                        var6 = BYTE2HEX;
                        if (var0 >= var6.length) {
                           var0 = 0;

                           while(true) {
                              var6 = BYTEPADDING;
                              var1 = var2;
                              if (var0 >= var6.length) {
                                 while(true) {
                                    var4 = BYTE2CHAR;
                                    if (var1 >= var4.length) {
                                       return;
                                    }

                                    if (var1 > 31 && var1 < 127) {
                                       var4[var1] = (char)var1;
                                    } else {
                                       var4[var1] = '.';
                                    }

                                    ++var1;
                                 }
                              }

                              var3 = var6.length - var0;
                              var7 = new StringBuilder(var3);

                              for(var1 = 0; var1 < var3; ++var1) {
                                 var7.append(' ');
                              }

                              BYTEPADDING[var0] = var7.toString();
                              ++var0;
                           }
                        }

                        var8 = new StringBuilder();
                        var8.append(' ');
                        var8.append(StringUtil.byteToHexStringPadded(var0));
                        var6[var0] = var8.toString();
                        ++var0;
                     }
                  }

                  var8 = new StringBuilder(12);
                  var8.append(StringUtil.NEWLINE);
                  var8.append(Long.toHexString((long)(var0 << 4) & 4294967295L | 4294967296L));
                  var8.setCharAt(var8.length() - 9, '|');
                  var8.append('|');
                  var6[var0] = var8.toString();
                  ++var0;
               }
            }

            var3 = var6.length - var0;
            var7 = new StringBuilder(var3 * 3);

            for(var1 = 0; var1 < var3; ++var1) {
               var7.append("   ");
            }

            HEXPADDING[var0] = var7.toString();
            ++var0;
         }
      }

      private static void appendHexDumpRowPrefix(StringBuilder var0, int var1, int var2) {
         String[] var3 = HEXDUMP_ROWPREFIXES;
         if (var1 < var3.length) {
            var0.append(var3[var1]);
         } else {
            var0.append(StringUtil.NEWLINE);
            var0.append(Long.toHexString((long)var2 & 4294967295L | 4294967296L));
            var0.setCharAt(var0.length() - 9, '|');
            var0.append('|');
         }

      }

      private static void appendPrettyHexDump(StringBuilder var0, ByteBuf var1, int var2, int var3) {
         if (MathUtil.isOutOfBounds(var2, var3, var1.capacity())) {
            var0 = new StringBuilder();
            var0.append("expected: 0 <= offset(");
            var0.append(var2);
            var0.append(") <= offset + length(");
            var0.append(var3);
            var0.append(") <= buf.capacity(");
            var0.append(var1.capacity());
            var0.append(')');
            throw new IndexOutOfBoundsException(var0.toString());
         } else if (var3 != 0) {
            StringBuilder var9 = new StringBuilder();
            var9.append("         +-------------------------------------------------+");
            var9.append(StringUtil.NEWLINE);
            var9.append("         |  0  1  2  3  4  5  6  7  8  9  a  b  c  d  e  f |");
            var9.append(StringUtil.NEWLINE);
            var9.append("+--------+-------------------------------------------------+----------------+");
            var0.append(var9.toString());
            int var7 = var3 >>> 4;
            int var6 = var3 & 15;

            int var4;
            for(var3 = 0; var3 < var7; ++var3) {
               var4 = (var3 << 4) + var2;
               appendHexDumpRowPrefix(var0, var3, var4);
               int var8 = var4 + 16;

               for(int var5 = var4; var5 < var8; ++var5) {
                  var0.append(BYTE2HEX[var1.getUnsignedByte(var5)]);
               }

               var0.append(" |");

               while(var4 < var8) {
                  var0.append(BYTE2CHAR[var1.getUnsignedByte(var4)]);
                  ++var4;
               }

               var0.append('|');
            }

            if (var6 != 0) {
               var2 += var7 << 4;
               appendHexDumpRowPrefix(var0, var7, var2);
               var4 = var2 + var6;

               for(var3 = var2; var3 < var4; ++var3) {
                  var0.append(BYTE2HEX[var1.getUnsignedByte(var3)]);
               }

               var0.append(HEXPADDING[var6]);
               var0.append(" |");

               while(var2 < var4) {
                  var0.append(BYTE2CHAR[var1.getUnsignedByte(var2)]);
                  ++var2;
               }

               var0.append(BYTEPADDING[var6]);
               var0.append('|');
            }

            StringBuilder var10 = new StringBuilder();
            var10.append(StringUtil.NEWLINE);
            var10.append("+--------+-------------------------------------------------+----------------+");
            var0.append(var10.toString());
         }
      }

      private static String hexDump(ByteBuf var0, int var1, int var2) {
         if (var2 < 0) {
            StringBuilder var6 = new StringBuilder();
            var6.append("length: ");
            var6.append(var2);
            throw new IllegalArgumentException(var6.toString());
         } else if (var2 == 0) {
            return "";
         } else {
            char[] var5 = new char[var2 << 1];
            int var4 = 0;

            for(int var3 = var1; var3 < var1 + var2; var4 += 2) {
               System.arraycopy(HEXDUMP_TABLE, var0.getUnsignedByte(var3) << 1, var5, var4, 2);
               ++var3;
            }

            return new String(var5);
         }
      }

      private static String hexDump(byte[] var0, int var1, int var2) {
         if (var2 < 0) {
            StringBuilder var6 = new StringBuilder();
            var6.append("length: ");
            var6.append(var2);
            throw new IllegalArgumentException(var6.toString());
         } else if (var2 == 0) {
            return "";
         } else {
            char[] var5 = new char[var2 << 1];
            int var4 = 0;

            for(int var3 = var1; var3 < var1 + var2; var4 += 2) {
               System.arraycopy(HEXDUMP_TABLE, (var0[var3] & 255) << 1, var5, var4, 2);
               ++var3;
            }

            return new String(var5);
         }
      }

      private static String prettyHexDump(ByteBuf var0, int var1, int var2) {
         if (var2 == 0) {
            return "";
         } else {
            int var4 = var2 / 16;
            byte var3;
            if (var2 % 15 == 0) {
               var3 = 0;
            } else {
               var3 = 1;
            }

            StringBuilder var5 = new StringBuilder((var4 + var3 + 4) * 80);
            appendPrettyHexDump(var5, var0, var1, var2);
            return var5.toString();
         }
      }
   }

   static final class ThreadLocalDirectByteBuf extends UnpooledDirectByteBuf {
      private static final Recycler<ThreadLocalDirectByteBuf> RECYCLER = new Recycler<ThreadLocalDirectByteBuf>() {
         protected ThreadLocalDirectByteBuf newObject(Recycler.Handle<ThreadLocalDirectByteBuf> var1) {
            return new ThreadLocalDirectByteBuf(var1);
         }
      };
      private final Recycler.Handle<ThreadLocalDirectByteBuf> handle;

      private ThreadLocalDirectByteBuf(Recycler.Handle<ThreadLocalDirectByteBuf> var1) {
         super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
         this.handle = var1;
      }

      // $FF: synthetic method
      ThreadLocalDirectByteBuf(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      static ThreadLocalDirectByteBuf newInstance() {
         ThreadLocalDirectByteBuf var0 = (ThreadLocalDirectByteBuf)RECYCLER.get();
         var0.setRefCnt(1);
         return var0;
      }

      protected void deallocate() {
         if (this.capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
            super.deallocate();
         } else {
            this.clear();
            this.handle.recycle(this);
         }

      }
   }

   static final class ThreadLocalUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
      private static final Recycler<ThreadLocalUnsafeDirectByteBuf> RECYCLER = new Recycler<ThreadLocalUnsafeDirectByteBuf>() {
         protected ThreadLocalUnsafeDirectByteBuf newObject(Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> var1) {
            return new ThreadLocalUnsafeDirectByteBuf(var1);
         }
      };
      private final Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> handle;

      private ThreadLocalUnsafeDirectByteBuf(Recycler.Handle<ThreadLocalUnsafeDirectByteBuf> var1) {
         super(UnpooledByteBufAllocator.DEFAULT, 256, Integer.MAX_VALUE);
         this.handle = var1;
      }

      // $FF: synthetic method
      ThreadLocalUnsafeDirectByteBuf(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      static ThreadLocalUnsafeDirectByteBuf newInstance() {
         ThreadLocalUnsafeDirectByteBuf var0 = (ThreadLocalUnsafeDirectByteBuf)RECYCLER.get();
         var0.setRefCnt(1);
         return var0;
      }

      protected void deallocate() {
         if (this.capacity() > ByteBufUtil.THREAD_LOCAL_BUFFER_SIZE) {
            super.deallocate();
         } else {
            this.clear();
            this.handle.recycle(this);
         }

      }
   }
}
