package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

final class HpackHuffmanEncoder {
   private final int[] codes;
   private final EncodeProcessor encodeProcessor;
   private final EncodedLengthProcessor encodedLengthProcessor;
   private final byte[] lengths;

   HpackHuffmanEncoder() {
      this(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
   }

   private HpackHuffmanEncoder(int[] var1, byte[] var2) {
      this.encodedLengthProcessor = new EncodedLengthProcessor(this);
      this.encodeProcessor = new EncodeProcessor(this);
      this.codes = var1;
      this.lengths = var2;
   }

   private void encodeSlowPath(ByteBuf var1, CharSequence var2) {
      int var4 = 0;
      long var7 = 0L;

      int var3;
      for(var3 = 0; var4 < var2.length(); ++var4) {
         int var6 = var2.charAt(var4) & 255;
         int var5 = this.codes[var6];
         byte var9 = this.lengths[var6];
         var7 = var7 << var9 | (long)var5;
         var3 += var9;

         while(var3 >= 8) {
            var3 -= 8;
            var1.writeByte((int)(var7 >> var3));
         }
      }

      if (var3 > 0) {
         var1.writeByte((int)((long)(255 >>> var3) | var7 << 8 - var3));
      }

   }

   private int getEncodedLengthSlowPath(CharSequence var1) {
      long var3 = 0L;

      for(int var2 = 0; var2 < var1.length(); ++var2) {
         var3 += (long)this.lengths[var1.charAt(var2) & 255];
      }

      return (int)(var3 + 7L >> 3);
   }

   public void encode(ByteBuf var1, CharSequence var2) {
      ObjectUtil.checkNotNull(var1, "out");
      if (var2 instanceof AsciiString) {
         AsciiString var7 = (AsciiString)var2;

         try {
            this.encodeProcessor.out = var1;
            var7.forEachByte(this.encodeProcessor);
         } catch (Exception var5) {
            PlatformDependent.throwException(var5);
         } finally {
            this.encodeProcessor.end();
         }
      } else {
         this.encodeSlowPath(var1, var2);
      }

   }

   int getEncodedLength(CharSequence var1) {
      if (var1 instanceof AsciiString) {
         AsciiString var4 = (AsciiString)var1;

         try {
            this.encodedLengthProcessor.reset();
            var4.forEachByte(this.encodedLengthProcessor);
            int var2 = this.encodedLengthProcessor.length();
            return var2;
         } catch (Exception var3) {
            PlatformDependent.throwException(var3);
            return -1;
         }
      } else {
         return this.getEncodedLengthSlowPath(var1);
      }
   }

   private final class EncodeProcessor implements ByteProcessor {
      private long current;
      private int n;
      ByteBuf out;
      final HpackHuffmanEncoder this$0;

      private EncodeProcessor(HpackHuffmanEncoder var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EncodeProcessor(HpackHuffmanEncoder var1, Object var2) {
         this(var1);
      }

      void end() {
         label114: {
            Throwable var10000;
            label116: {
               int var1;
               boolean var10001;
               try {
                  var1 = this.n;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label116;
               }

               if (var1 <= 0) {
                  break label114;
               }

               long var2;
               try {
                  var2 = this.current << 8 - var1;
                  this.current = var2;
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label116;
               }

               var2 |= (long)(255 >>> var1);

               label105:
               try {
                  this.current = var2;
                  this.out.writeByte((int)var2);
                  break label114;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label105;
               }
            }

            Throwable var4 = var10000;
            this.out = null;
            this.current = 0L;
            this.n = 0;
            throw var4;
         }

         this.out = null;
         this.current = 0L;
         this.n = 0;
      }

      public boolean process(byte var1) {
         var1 &= 255;
         byte var2 = this.this$0.lengths[var1];
         long var3 = this.current << var2;
         this.current = var3;
         this.current = var3 | (long)this.this$0.codes[var1];
         this.n += var2;

         while(true) {
            var1 = this.n;
            if (var1 < 8) {
               return true;
            }

            var1 -= 8;
            this.n = var1;
            this.out.writeByte((int)(this.current >> var1));
         }
      }
   }

   private final class EncodedLengthProcessor implements ByteProcessor {
      private long len;
      final HpackHuffmanEncoder this$0;

      private EncodedLengthProcessor(HpackHuffmanEncoder var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EncodedLengthProcessor(HpackHuffmanEncoder var1, Object var2) {
         this(var1);
      }

      int length() {
         return (int)(this.len + 7L >> 3);
      }

      public boolean process(byte var1) {
         this.len += (long)this.this$0.lengths[var1 & 255];
         return true;
      }

      void reset() {
         this.len = 0L;
      }
   }
}
