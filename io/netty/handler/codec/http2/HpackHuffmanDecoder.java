package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;

final class HpackHuffmanDecoder {
   private static final Http2Exception EOS_DECODED;
   private static final Http2Exception INVALID_PADDING;
   private static final Node ROOT;
   private final DecoderProcessor processor;

   static {
      Class var0 = HpackHuffmanDecoder.class;
      EOS_DECODED = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - EOS Decoded"), var0, "decode(..)");
      INVALID_PADDING = (Http2Exception)ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "HPACK - Invalid Padding"), var0, "decode(..)");
      ROOT = buildTree(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
   }

   HpackHuffmanDecoder(int var1) {
      this.processor = new DecoderProcessor(var1);
   }

   private static Node buildTree(int[] var0, byte[] var1) {
      Node var3 = new Node();

      for(int var2 = 0; var2 < var0.length; ++var2) {
         insert(var3, var2, var0[var2], var1[var2]);
      }

      return var3;
   }

   private static void insert(Node var0, int var1, int var2, byte var3) {
      while(true) {
         if (var3 > 8) {
            if (!var0.isTerminal()) {
               var3 = (byte)(var3 - 8);
               int var4 = var2 >>> var3 & 255;
               if (var0.children[var4] == null) {
                  var0.children[var4] = new Node();
               }

               var0 = var0.children[var4];
               continue;
            }

            throw new IllegalStateException("invalid Huffman code: prefix not unique");
         }

         Node var5 = new Node(var1, var3);
         var3 = 8 - var3;
         var2 = var2 << var3 & 255;

         for(var1 = var2; var1 < var2 + (1 << var3); ++var1) {
            var0.children[var1] = var5;
         }

         return;
      }
   }

   public AsciiString decode(ByteBuf var1, int var2) throws Http2Exception {
      this.processor.reset();
      var1.forEachByte(var1.readerIndex(), var2, this.processor);
      var1.skipBytes(var2);
      return this.processor.end();
   }

   private static final class DecoderProcessor implements ByteProcessor {
      private byte[] bytes;
      private int current;
      private int currentBits;
      private int index;
      private final int initialCapacity;
      private Node node;
      private int symbolBits;

      DecoderProcessor(int var1) {
         this.initialCapacity = ObjectUtil.checkPositive(var1, "initialCapacity");
      }

      private void append(int var1) {
         byte[] var3 = this.bytes;
         int var2;
         if (var3.length == this.index) {
            if (var3.length >= 1024) {
               var2 = var3.length + this.initialCapacity;
            } else {
               var2 = var3.length << 1;
            }

            byte[] var4 = new byte[var2];
            System.arraycopy(var3, 0, var4, 0, var3.length);
            this.bytes = var4;
         }

         var3 = this.bytes;
         var2 = this.index++;
         var3[var2] = (byte)var1;
      }

      AsciiString end() throws Http2Exception {
         while(true) {
            if (this.currentBits > 0) {
               Node var3 = this.node.children[this.current << 8 - this.currentBits & 255];
               this.node = var3;
               if (var3.isTerminal() && this.node.bits <= this.currentBits) {
                  if (this.node.symbol != 256) {
                     this.currentBits -= this.node.bits;
                     this.append(this.node.symbol);
                     this.node = HpackHuffmanDecoder.ROOT;
                     this.symbolBits = this.currentBits;
                     continue;
                  }

                  throw HpackHuffmanDecoder.EOS_DECODED;
               }
            }

            int var1 = this.symbolBits;
            int var2 = (1 << var1) - 1;
            if (var1 <= 7 && (this.current & var2) == var2) {
               return new AsciiString(this.bytes, 0, this.index, false);
            }

            throw HpackHuffmanDecoder.INVALID_PADDING;
         }
      }

      public boolean process(byte var1) throws Http2Exception {
         this.current = var1 & 255 | this.current << 8;
         this.currentBits += 8;
         this.symbolBits += 8;

         do {
            Node[] var3 = this.node.children;
            int var2 = this.current;
            var1 = this.currentBits;
            Node var4 = var3[var2 >>> var1 - 8 & 255];
            this.node = var4;
            this.currentBits = var1 - var4.bits;
            if (this.node.isTerminal()) {
               if (this.node.symbol == 256) {
                  throw HpackHuffmanDecoder.EOS_DECODED;
               }

               this.append(this.node.symbol);
               this.node = HpackHuffmanDecoder.ROOT;
               this.symbolBits = this.currentBits;
            }
         } while(this.currentBits >= 8);

         return true;
      }

      void reset() {
         this.node = HpackHuffmanDecoder.ROOT;
         this.current = 0;
         this.currentBits = 0;
         this.symbolBits = 0;
         this.bytes = new byte[this.initialCapacity];
         this.index = 0;
      }
   }

   private static final class Node {
      static final boolean $assertionsDisabled = false;
      private final int bits;
      private final Node[] children;
      private final int symbol;

      Node() {
         this.symbol = 0;
         this.bits = 8;
         this.children = new Node[256];
      }

      Node(int var1, int var2) {
         this.symbol = var1;
         this.bits = var2;
         this.children = null;
      }

      private boolean isTerminal() {
         boolean var1;
         if (this.children == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
