package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;

final class HpackDecoder {
   static final boolean $assertionsDisabled = false;
   private static final Http2Exception DECODE_ILLEGAL_INDEX_VALUE;
   private static final Http2Exception DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
   private static final Http2Exception DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
   private static final Http2Exception DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
   private static final Http2Exception INDEX_HEADER_ILLEGAL_INDEX_VALUE;
   private static final Http2Exception INVALID_MAX_DYNAMIC_TABLE_SIZE;
   private static final Http2Exception MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
   private static final byte READ_HEADER_REPRESENTATION = 0;
   private static final byte READ_INDEXED_HEADER = 2;
   private static final byte READ_INDEXED_HEADER_NAME = 3;
   private static final byte READ_LITERAL_HEADER_NAME = 6;
   private static final byte READ_LITERAL_HEADER_NAME_LENGTH = 5;
   private static final byte READ_LITERAL_HEADER_NAME_LENGTH_PREFIX = 4;
   private static final byte READ_LITERAL_HEADER_VALUE = 9;
   private static final byte READ_LITERAL_HEADER_VALUE_LENGTH = 8;
   private static final byte READ_LITERAL_HEADER_VALUE_LENGTH_PREFIX = 7;
   private static final byte READ_MAX_DYNAMIC_TABLE_SIZE = 1;
   private static final Http2Exception READ_NAME_ILLEGAL_INDEX_VALUE;
   private long encoderMaxDynamicTableSize;
   private final HpackDynamicTable hpackDynamicTable;
   private final HpackHuffmanDecoder hpackHuffmanDecoder;
   private long maxDynamicTableSize;
   private boolean maxDynamicTableSizeChangeRequired;
   private long maxHeaderListSize;
   private long maxHeaderListSizeGoAway;

   static {
      Class var0 = HpackDecoder.class;
      DECODE_ULE_128_DECOMPRESSION_EXCEPTION = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - decompression failure"), var0, "decodeULE128(..)");
      DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - long overflow"), var0, "decodeULE128(..)");
      DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - int overflow"), var0, "decodeULE128ToInt(..)");
      DECODE_ILLEGAL_INDEX_VALUE = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - illegal index value"), var0, "decode(..)");
      INDEX_HEADER_ILLEGAL_INDEX_VALUE = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - illegal index value"), var0, "indexHeader(..)");
      READ_NAME_ILLEGAL_INDEX_VALUE = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - illegal index value"), var0, "readName(..)");
      INVALID_MAX_DYNAMIC_TABLE_SIZE = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - invalid max dynamic table size"), var0, "setDynamicTableSize(..)");
      MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - max dynamic table size change required"), var0, "decode(..)");
   }

   HpackDecoder(long var1, int var3) {
      this(var1, var3, 4096);
   }

   HpackDecoder(long var1, int var3, int var4) {
      this.maxHeaderListSize = ObjectUtil.checkPositive(var1, "maxHeaderListSize");
      this.maxHeaderListSizeGoAway = Http2CodecUtil.calculateMaxHeaderListSizeGoAway(var1);
      var1 = (long)var4;
      this.encoderMaxDynamicTableSize = var1;
      this.maxDynamicTableSize = var1;
      this.maxDynamicTableSizeChangeRequired = false;
      this.hpackDynamicTable = new HpackDynamicTable(var1);
      this.hpackHuffmanDecoder = new HpackHuffmanDecoder(var3);
   }

   private long addHeader(Http2Headers var1, CharSequence var2, CharSequence var3, long var4) throws Http2Exception {
      var4 += HpackHeaderField.sizeOf(var2, var3);
      long var6 = this.maxHeaderListSizeGoAway;
      if (var4 > var6) {
         Http2CodecUtil.headerListSizeExceeded(var6);
      }

      var1.add(var2, var3);
      return var4;
   }

   static int decodeULE128(ByteBuf var0, int var1) throws Http2Exception {
      int var2 = var0.readerIndex();
      long var3 = decodeULE128(var0, (long)var1);
      if (var3 <= 2147483647L) {
         return (int)var3;
      } else {
         var0.readerIndex(var2);
         throw DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
      }
   }

   static long decodeULE128(ByteBuf var0, long var1) throws Http2Exception {
      int var4 = 0;
      boolean var3;
      if (var1 == 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      int var6 = var0.writerIndex();

      for(int var5 = var0.readerIndex(); var5 < var6; var4 += 7) {
         byte var7 = var0.getByte(var5);
         if (var4 == 56 && ((var7 & 128) != 0 || var7 == 127 && !var3)) {
            throw DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
         }

         if ((var7 & 128) == 0) {
            var0.readerIndex(var5 + 1);
            return var1 + (((long)var7 & 127L) << var4);
         }

         var1 += ((long)var7 & 127L) << var4;
         ++var5;
      }

      throw DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
   }

   private HpackHeaderField getIndexedHeader(int var1) throws Http2Exception {
      if (var1 <= HpackStaticTable.length) {
         return HpackStaticTable.getEntry(var1);
      } else if (var1 - HpackStaticTable.length <= this.hpackDynamicTable.length()) {
         return this.hpackDynamicTable.getEntry(var1 - HpackStaticTable.length);
      } else {
         throw INDEX_HEADER_ILLEGAL_INDEX_VALUE;
      }
   }

   private long insertHeader(Http2Headers var1, CharSequence var2, CharSequence var3, HpackUtil.IndexType var4, long var5) throws Http2Exception {
      var5 = this.addHeader(var1, var2, var3, var5);
      int var7 = null.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[var4.ordinal()];
      if (var7 != 1 && var7 != 2) {
         if (var7 != 3) {
            throw new Error("should not reach here");
         }

         this.hpackDynamicTable.add(new HpackHeaderField(var2, var3));
      }

      return var5;
   }

   private static IllegalArgumentException notEnoughDataException(ByteBuf var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("decode only works with an entire header block! ");
      var1.append(var0);
      return new IllegalArgumentException(var1.toString());
   }

   private CharSequence readName(int var1) throws Http2Exception {
      if (var1 <= HpackStaticTable.length) {
         return HpackStaticTable.getEntry(var1).name;
      } else if (var1 - HpackStaticTable.length <= this.hpackDynamicTable.length()) {
         return this.hpackDynamicTable.getEntry(var1 - HpackStaticTable.length).name;
      } else {
         throw READ_NAME_ILLEGAL_INDEX_VALUE;
      }
   }

   private CharSequence readStringLiteral(ByteBuf var1, int var2, boolean var3) throws Http2Exception {
      if (var3) {
         return this.hpackHuffmanDecoder.decode(var1, var2);
      } else {
         byte[] var4 = new byte[var2];
         var1.readBytes(var4);
         return new AsciiString(var4, false);
      }
   }

   private void setDynamicTableSize(long var1) throws Http2Exception {
      if (var1 <= this.maxDynamicTableSize) {
         this.encoderMaxDynamicTableSize = var1;
         this.maxDynamicTableSizeChangeRequired = false;
         this.hpackDynamicTable.setCapacity(var1);
      } else {
         throw INVALID_MAX_DYNAMIC_TABLE_SIZE;
      }
   }

   private HeaderType validate(CharSequence var1, HeaderType var2, boolean var3) throws Http2Exception {
      if (!var3) {
         return null;
      } else if (Http2Headers.PseudoHeaderName.hasPseudoHeaderFormat(var1)) {
         if (var2 != HpackDecoder.HeaderType.REGULAR_HEADER) {
            Http2Headers.PseudoHeaderName var4 = Http2Headers.PseudoHeaderName.getPseudoHeader(var1);
            if (var4 != null) {
               HeaderType var5;
               if (var4.isRequestOnly()) {
                  var5 = HpackDecoder.HeaderType.REQUEST_PSEUDO_HEADER;
               } else {
                  var5 = HpackDecoder.HeaderType.RESPONSE_PSEUDO_HEADER;
               }

               if (var2 != null && var5 != var2) {
                  throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Mix of request and response pseudo-headers.");
               } else {
                  return var5;
               }
            } else {
               throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 pseudo-header '%s' encountered.", var1);
            }
         } else {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Pseudo-header field '%s' found after regular header.", var1);
         }
      } else {
         return HpackDecoder.HeaderType.REGULAR_HEADER;
      }
   }

   public void decode(int var1, ByteBuf var2, Http2Headers var3, boolean var4) throws Http2Exception {
      HpackUtil.IndexType var20 = HpackUtil.IndexType.NONE;
      HeaderType var19 = null;
      CharSequence var18 = null;
      long var10 = 0L;
      int var7 = 0;
      int var6 = 0;
      int var5 = 0;
      int var8 = 0;
      boolean var9 = false;

      long var12;
      while(var2.isReadable()) {
         label139: {
            label138: {
               HpackUtil.IndexType var25;
               label137: {
                  label136: {
                     label154: {
                        long var14;
                        long var16;
                        byte var23;
                        HpackHeaderField var24;
                        switch (var8) {
                           case 0:
                              var23 = var2.readByte();
                              if (this.maxDynamicTableSizeChangeRequired && (var23 & 224) != 32) {
                                 throw MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
                              }

                              if (var23 < 0) {
                                 var5 = var23 & 127;
                                 if (var5 == 0) {
                                    throw DECODE_ILLEGAL_INDEX_VALUE;
                                 }

                                 if (var5 != 127) {
                                    var24 = this.getIndexedHeader(var5);
                                    var19 = this.validate(var24.name, var19, var4);
                                    var10 = this.addHeader(var3, var24.name, var24.value, var10);
                                 } else {
                                    var8 = 2;
                                 }
                                 continue;
                              }

                              if ((var23 & 64) == 64) {
                                 var20 = HpackUtil.IndexType.INCREMENTAL;
                                 var8 = var23 & 63;
                                 var5 = var8;
                                 var25 = var20;
                                 if (var8 != 0) {
                                    var5 = var8;
                                    var25 = var20;
                                    if (var8 != 63) {
                                       var18 = this.readName(var8);
                                       var19 = this.validate(var18, var19, var4);
                                       var6 = var18.length();
                                       var5 = var8;
                                       break label139;
                                    }
                                    break label137;
                                 }
                              } else if ((var23 & 32) != 32) {
                                 if ((var23 & 16) == 16) {
                                    var20 = HpackUtil.IndexType.NEVER;
                                 } else {
                                    var20 = HpackUtil.IndexType.NONE;
                                 }

                                 var8 = var23 & 15;
                                 var5 = var8;
                                 var25 = var20;
                                 if (var8 != 0) {
                                    var5 = var8;
                                    var25 = var20;
                                    if (var8 != 15) {
                                       var18 = this.readName(var8);
                                       var19 = this.validate(var18, var19, var4);
                                       var6 = var18.length();
                                       var5 = var8;
                                       break label139;
                                    }
                                    break label137;
                                 }
                              } else {
                                 var5 = var23 & 31;
                                 if (var5 == 31) {
                                    var8 = 1;
                                    continue;
                                 }

                                 this.setDynamicTableSize((long)var5);
                                 break label138;
                              }
                              break;
                           case 1:
                              this.setDynamicTableSize(decodeULE128(var2, (long)var5));
                              break label138;
                           case 2:
                              var24 = this.getIndexedHeader(decodeULE128(var2, var5));
                              var19 = this.validate(var24.name, var19, var4);
                              var10 = this.addHeader(var3, var24.name, var24.value, var10);
                              break label138;
                           case 3:
                              var18 = this.readName(decodeULE128(var2, var5));
                              var19 = this.validate(var18, var19, var4);
                              var6 = var18.length();
                              break label139;
                           case 4:
                              var23 = var2.readByte();
                              if ((var23 & 128) == 128) {
                                 var9 = true;
                              } else {
                                 var9 = false;
                              }

                              var5 = var23 & 127;
                              if (var5 == 127) {
                                 var8 = 5;
                                 continue;
                              }

                              var12 = (long)var5;
                              var14 = this.maxHeaderListSizeGoAway;
                              if (var12 > var14 - var10) {
                                 Http2CodecUtil.headerListSizeExceeded(var14);
                              }

                              var6 = var5;
                              var5 = var5;
                              break label154;
                           case 5:
                              var6 = decodeULE128(var2, var5);
                              var14 = (long)var6;
                              var12 = this.maxHeaderListSizeGoAway;
                              if (var14 > var12 - var10) {
                                 Http2CodecUtil.headerListSizeExceeded(var12);
                              }
                              break label154;
                           case 6:
                              if (var2.readableBytes() < var6) {
                                 throw notEnoughDataException(var2);
                              }

                              var18 = this.readStringLiteral(var2, var6, var9);
                              var19 = this.validate(var18, var19, var4);
                              break label139;
                           case 7:
                              var23 = var2.readByte();
                              if ((var23 & 128) == 128) {
                                 var9 = true;
                              } else {
                                 var9 = false;
                              }

                              var5 = var23 & 127;
                              if (var5 != 0) {
                                 if (var5 == 127) {
                                    var8 = 8;
                                    continue;
                                 }

                                 var12 = (long)var5;
                                 var16 = (long)var6;
                                 var14 = this.maxHeaderListSizeGoAway;
                                 if (var12 + var16 > var14 - var10) {
                                    Http2CodecUtil.headerListSizeExceeded(var14);
                                 }

                                 var7 = var5;
                                 var5 = var5;
                                 break label136;
                              }

                              var19 = this.validate(var18, var19, var4);
                              var10 = this.insertHeader(var3, var18, AsciiString.EMPTY_STRING, var20, var10);
                              break label138;
                           case 8:
                              var7 = decodeULE128(var2, var5);
                              var16 = (long)var7;
                              var14 = (long)var6;
                              var12 = this.maxHeaderListSizeGoAway;
                              if (var16 + var14 > var12 - var10) {
                                 Http2CodecUtil.headerListSizeExceeded(var12);
                              }
                              break label136;
                           case 9:
                              if (var2.readableBytes() < var7) {
                                 throw notEnoughDataException(var2);
                              }

                              CharSequence var21 = this.readStringLiteral(var2, var7, var9);
                              var19 = this.validate(var18, var19, var4);
                              var10 = this.insertHeader(var3, var18, var21, var20, var10);
                              break label138;
                           default:
                              StringBuilder var22 = new StringBuilder();
                              var22.append("should not reach here state: ");
                              var22.append(var8);
                              throw new Error(var22.toString());
                        }

                        var8 = 4;
                        var20 = var25;
                        continue;
                     }

                     var8 = 6;
                     continue;
                  }

                  var8 = 9;
                  continue;
               }

               var8 = 3;
               var20 = var25;
               continue;
            }

            var8 = 0;
            continue;
         }

         var8 = 7;
      }

      var12 = this.maxHeaderListSize;
      if (var10 > var12) {
         Http2CodecUtil.headerListSizeExceeded(var1, var12, true);
      }

      if (var8 != 0) {
         throw Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "Incomplete header block fragment.");
      }
   }

   HpackHeaderField getHeaderField(int var1) {
      return this.hpackDynamicTable.getEntry(var1 + 1);
   }

   public long getMaxHeaderListSize() {
      return this.maxHeaderListSize;
   }

   public long getMaxHeaderListSizeGoAway() {
      return this.maxHeaderListSizeGoAway;
   }

   public long getMaxHeaderTableSize() {
      return this.hpackDynamicTable.capacity();
   }

   int length() {
      return this.hpackDynamicTable.length();
   }

   public void setMaxHeaderListSize(long var1, long var3) throws Http2Exception {
      if (var3 >= var1 && var3 >= 0L) {
         if (var1 >= 0L && var1 <= 4294967295L) {
            this.maxHeaderListSize = var1;
            this.maxHeaderListSizeGoAway = var3;
         } else {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, var1);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Header List Size GO_AWAY %d must be positive and >= %d", var3, var1);
      }
   }

   public void setMaxHeaderTableSize(long var1) throws Http2Exception {
      if (var1 >= 0L && var1 <= 4294967295L) {
         this.maxDynamicTableSize = var1;
         if (var1 < this.encoderMaxDynamicTableSize) {
            this.maxDynamicTableSizeChangeRequired = true;
            this.hpackDynamicTable.setCapacity(var1);
         }

      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, var1);
      }
   }

   long size() {
      return this.hpackDynamicTable.size();
   }

   private static enum HeaderType {
      private static final HeaderType[] $VALUES;
      REGULAR_HEADER,
      REQUEST_PSEUDO_HEADER,
      RESPONSE_PSEUDO_HEADER;

      static {
         HeaderType var0 = new HeaderType("REGULAR_HEADER", 0);
         REGULAR_HEADER = var0;
         HeaderType var2 = new HeaderType("REQUEST_PSEUDO_HEADER", 1);
         REQUEST_PSEUDO_HEADER = var2;
         HeaderType var1 = new HeaderType("RESPONSE_PSEUDO_HEADER", 2);
         RESPONSE_PSEUDO_HEADER = var1;
         $VALUES = new HeaderType[]{var0, var2, var1};
      }
   }
}
