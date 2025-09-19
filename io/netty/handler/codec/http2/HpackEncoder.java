package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.MathUtil;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

final class HpackEncoder {
   static final boolean $assertionsDisabled = false;
   private final byte hashMask;
   private final HeaderEntry head;
   private final HeaderEntry[] headerFields;
   private final HpackHuffmanEncoder hpackHuffmanEncoder;
   private final boolean ignoreMaxHeaderListSize;
   private long maxHeaderListSize;
   private long maxHeaderTableSize;
   private long size;

   HpackEncoder() {
      this(false);
   }

   public HpackEncoder(boolean var1) {
      this(var1, 16);
   }

   public HpackEncoder(boolean var1, int var2) {
      HeaderEntry var3 = new HeaderEntry(-1, AsciiString.EMPTY_STRING, AsciiString.EMPTY_STRING, Integer.MAX_VALUE, (HeaderEntry)null);
      this.head = var3;
      this.hpackHuffmanEncoder = new HpackHuffmanEncoder();
      this.ignoreMaxHeaderListSize = var1;
      this.maxHeaderTableSize = 4096L;
      this.maxHeaderListSize = 8192L;
      HeaderEntry[] var4 = new HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(var2, 128)))];
      this.headerFields = var4;
      this.hashMask = (byte)(var4.length - 1);
      var3.after = var3;
      var3.before = var3;
   }

   private void add(CharSequence var1, CharSequence var2, long var3) {
      if (var3 > this.maxHeaderTableSize) {
         this.clear();
      } else {
         while(this.maxHeaderTableSize - this.size < var3) {
            this.remove();
         }

         int var6 = AsciiString.hashCode(var1);
         int var5 = this.index(var6);
         HeaderEntry var7 = this.headerFields[var5];
         HeaderEntry var8 = new HeaderEntry(var6, var1, var2, this.head.before.index - 1, var7);
         this.headerFields[var5] = var8;
         var8.addBefore(this.head);
         this.size += var3;
      }
   }

   private void clear() {
      Arrays.fill(this.headerFields, (Object)null);
      HeaderEntry var1 = this.head;
      var1.after = var1;
      var1.before = var1;
      this.size = 0L;
   }

   private void encodeHeader(ByteBuf var1, CharSequence var2, CharSequence var3, boolean var4, long var5) {
      int var7;
      if (var4) {
         var7 = this.getNameIndex(var2);
         this.encodeLiteral(var1, var2, var3, HpackUtil.IndexType.NEVER, var7);
      } else {
         long var8 = this.maxHeaderTableSize;
         if (var8 == 0L) {
            var7 = HpackStaticTable.getIndex(var2, var3);
            if (var7 == -1) {
               var7 = HpackStaticTable.getIndex(var2);
               this.encodeLiteral(var1, var2, var3, HpackUtil.IndexType.NONE, var7);
            } else {
               encodeInteger(var1, 128, 7, var7);
            }

         } else if (var5 > var8) {
            var7 = this.getNameIndex(var2);
            this.encodeLiteral(var1, var2, var3, HpackUtil.IndexType.NONE, var7);
         } else {
            HeaderEntry var10 = this.getEntry(var2, var3);
            if (var10 != null) {
               encodeInteger(var1, 128, 7, this.getIndex(var10.index) + HpackStaticTable.length);
            } else {
               var7 = HpackStaticTable.getIndex(var2, var3);
               if (var7 != -1) {
                  encodeInteger(var1, 128, 7, var7);
               } else {
                  this.ensureCapacity(var5);
                  this.encodeLiteral(var1, var2, var3, HpackUtil.IndexType.INCREMENTAL, this.getNameIndex(var2));
                  this.add(var2, var3, var5);
               }
            }

         }
      }
   }

   private void encodeHeadersEnforceMaxHeaderListSize(int var1, ByteBuf var2, Http2Headers var3, Http2HeadersEncoder.SensitivityDetector var4) throws Http2Exception {
      Iterator var12 = var3.iterator();
      long var5 = 0L;

      while(var12.hasNext()) {
         Map.Entry var11 = (Map.Entry)var12.next();
         long var7 = var5 + HpackHeaderField.sizeOf((CharSequence)var11.getKey(), (CharSequence)var11.getValue());
         long var9 = this.maxHeaderListSize;
         var5 = var7;
         if (var7 > var9) {
            Http2CodecUtil.headerListSizeExceeded(var1, var9, false);
            var5 = var7;
         }
      }

      this.encodeHeadersIgnoreMaxHeaderListSize(var2, var3, var4);
   }

   private void encodeHeadersIgnoreMaxHeaderListSize(ByteBuf var1, Http2Headers var2, Http2HeadersEncoder.SensitivityDetector var3) throws Http2Exception {
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Map.Entry var5 = (Map.Entry)var4.next();
         CharSequence var7 = (CharSequence)var5.getKey();
         CharSequence var6 = (CharSequence)var5.getValue();
         this.encodeHeader(var1, var7, var6, var3.isSensitive(var7, var6), HpackHeaderField.sizeOf(var7, var6));
      }

   }

   private static void encodeInteger(ByteBuf var0, int var1, int var2, int var3) {
      encodeInteger(var0, var1, var2, (long)var3);
   }

   private static void encodeInteger(ByteBuf var0, int var1, int var2, long var3) {
      var2 = 255 >>> 8 - var2;
      long var5 = (long)var2;
      if (var3 < var5) {
         var0.writeByte((int)((long)var1 | var3));
      } else {
         var0.writeByte(var1 | var2);

         for(var3 -= var5; (-128L & var3) != 0L; var3 >>>= 7) {
            var0.writeByte((int)(127L & var3 | 128L));
         }

         var0.writeByte((int)var3);
      }

   }

   private void encodeLiteral(ByteBuf var1, CharSequence var2, CharSequence var3, HpackUtil.IndexType var4, int var5) {
      boolean var6;
      if (var5 != -1) {
         var6 = true;
      } else {
         var6 = false;
      }

      int var7 = null.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[var4.ordinal()];
      if (var7 != 1) {
         if (var7 != 2) {
            if (var7 != 3) {
               throw new Error("should not reach here");
            }

            if (!var6) {
               var5 = 0;
            }

            encodeInteger(var1, 16, 4, var5);
         } else {
            if (!var6) {
               var5 = 0;
            }

            encodeInteger(var1, 0, 4, var5);
         }
      } else {
         if (!var6) {
            var5 = 0;
         }

         encodeInteger(var1, 64, 6, var5);
      }

      if (!var6) {
         this.encodeStringLiteral(var1, var2);
      }

      this.encodeStringLiteral(var1, var3);
   }

   private void encodeStringLiteral(ByteBuf var1, CharSequence var2) {
      int var3 = this.hpackHuffmanEncoder.getEncodedLength(var2);
      if (var3 < var2.length()) {
         encodeInteger(var1, 128, 7, var3);
         this.hpackHuffmanEncoder.encode(var1, var2);
      } else {
         encodeInteger(var1, 0, 7, var2.length());
         if (var2 instanceof AsciiString) {
            AsciiString var4 = (AsciiString)var2;
            var1.writeBytes(var4.array(), var4.arrayOffset(), var4.length());
         } else {
            var1.writeCharSequence(var2, CharsetUtil.ISO_8859_1);
         }
      }

   }

   private void ensureCapacity(long var1) {
      while(this.maxHeaderTableSize - this.size < var1 && this.length() != 0) {
         this.remove();
      }

   }

   private HeaderEntry getEntry(CharSequence var1, CharSequence var2) {
      if (this.length() != 0 && var1 != null && var2 != null) {
         int var4 = AsciiString.hashCode(var1);
         int var3 = this.index(var4);

         for(HeaderEntry var5 = this.headerFields[var3]; var5 != null; var5 = var5.next) {
            if (var5.hash == var4 && (HpackUtil.equalsConstantTime(var1, var5.name) & HpackUtil.equalsConstantTime(var2, var5.value)) != 0) {
               return var5;
            }
         }
      }

      return null;
   }

   private int getIndex(int var1) {
      byte var2 = -1;
      if (var1 == -1) {
         var1 = var2;
      } else {
         var1 = var1 - this.head.before.index + 1;
      }

      return var1;
   }

   private int getIndex(CharSequence var1) {
      if (this.length() != 0 && var1 != null) {
         int var3 = AsciiString.hashCode(var1);
         int var2 = this.index(var3);

         for(HeaderEntry var4 = this.headerFields[var2]; var4 != null; var4 = var4.next) {
            if (var4.hash == var3 && HpackUtil.equalsConstantTime(var1, var4.name) != 0) {
               return this.getIndex(var4.index);
            }
         }
      }

      return -1;
   }

   private int getNameIndex(CharSequence var1) {
      int var3 = HpackStaticTable.getIndex(var1);
      int var2 = var3;
      if (var3 == -1) {
         var3 = this.getIndex(var1);
         var2 = var3;
         if (var3 >= 0) {
            var2 = var3 + HpackStaticTable.length;
         }
      }

      return var2;
   }

   private int index(int var1) {
      return var1 & this.hashMask;
   }

   private HpackHeaderField remove() {
      if (this.size == 0L) {
         return null;
      } else {
         HeaderEntry var5 = this.head.after;
         int var1 = this.index(var5.hash);
         HeaderEntry var2 = this.headerFields[var1];

         HeaderEntry var4;
         for(HeaderEntry var3 = var2; var2 != null; var2 = var4) {
            var4 = var2.next;
            if (var2 == var5) {
               if (var3 == var5) {
                  this.headerFields[var1] = var4;
               } else {
                  var3.next = var4;
               }

               var5.remove();
               this.size -= (long)var5.size();
               return var5;
            }

            var3 = var2;
         }

         return null;
      }
   }

   public void encodeHeaders(int var1, ByteBuf var2, Http2Headers var3, Http2HeadersEncoder.SensitivityDetector var4) throws Http2Exception {
      if (this.ignoreMaxHeaderListSize) {
         this.encodeHeadersIgnoreMaxHeaderListSize(var2, var3, var4);
      } else {
         this.encodeHeadersEnforceMaxHeaderListSize(var1, var2, var3, var4);
      }

   }

   HpackHeaderField getHeaderField(int var1) {
      HeaderEntry var2;
      for(var2 = this.head; var1 >= 0; --var1) {
         var2 = var2.before;
      }

      return var2;
   }

   public long getMaxHeaderListSize() {
      return this.maxHeaderListSize;
   }

   public long getMaxHeaderTableSize() {
      return this.maxHeaderTableSize;
   }

   int length() {
      int var1;
      if (this.size == 0L) {
         var1 = 0;
      } else {
         var1 = this.head.after.index - this.head.before.index + 1;
      }

      return var1;
   }

   public void setMaxHeaderListSize(long var1) throws Http2Exception {
      if (var1 >= 0L && var1 <= 4294967295L) {
         this.maxHeaderListSize = var1;
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, var1);
      }
   }

   public void setMaxHeaderTableSize(ByteBuf var1, long var2) throws Http2Exception {
      if (var2 >= 0L && var2 <= 4294967295L) {
         if (this.maxHeaderTableSize != var2) {
            this.maxHeaderTableSize = var2;
            this.ensureCapacity(0L);
            encodeInteger(var1, 32, 5, var2);
         }
      } else {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, var2);
      }
   }

   long size() {
      return this.size;
   }

   private static final class HeaderEntry extends HpackHeaderField {
      HeaderEntry after;
      HeaderEntry before;
      int hash;
      int index;
      HeaderEntry next;

      HeaderEntry(int var1, CharSequence var2, CharSequence var3, int var4, HeaderEntry var5) {
         super(var2, var3);
         this.index = var4;
         this.hash = var1;
         this.next = var5;
      }

      private void addBefore(HeaderEntry var1) {
         this.after = var1;
         var1 = var1.before;
         this.before = var1;
         var1.after = this;
         this.after.before = this;
      }

      private void remove() {
         HeaderEntry var1 = this.before;
         var1.after = this.after;
         this.after.before = var1;
         this.before = null;
         this.after = null;
         this.next = null;
      }
   }
}
