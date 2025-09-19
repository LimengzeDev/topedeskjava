package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

public class Bzip2Decoder extends ByteToMessageDecoder {
   private int blockCRC;
   private Bzip2BlockDecompressor blockDecompressor;
   private int blockSize;
   private State currentState;
   private Bzip2HuffmanStageDecoder huffmanStageDecoder;
   private final Bzip2BitReader reader;
   private int streamCRC;

   public Bzip2Decoder() {
      this.currentState = Bzip2Decoder.State.INIT;
      this.reader = new Bzip2BitReader();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (var2.isReadable()) {
         Bzip2BitReader var13 = this.reader;
         var13.setByteBuf(var2);

         while(true) {
            int var4;
            int var5;
            Bzip2BlockDecompressor var15;
            label1106: {
               int var6;
               int var7;
               int var8;
               boolean var9;
               int var10;
               boolean var11;
               label1107: {
                  byte[] var14;
                  label1093:
                  while(true) {
                     var4 = null.$SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[this.currentState.ordinal()];
                     var9 = false;
                     switch (var4) {
                        case 1:
                           if (var2.readableBytes() < 4) {
                              return;
                           }

                           if (var2.readUnsignedMedium() != 4348520) {
                              throw new DecompressionException("Unexpected stream identifier contents. Mismatched bzip2 protocol version?");
                           }

                           var4 = var2.readByte() - 48;
                           if (var4 < 1 || var4 > 9) {
                              throw new DecompressionException("block size is invalid");
                           }

                           this.blockSize = var4 * 100000;
                           this.streamCRC = 0;
                           this.currentState = Bzip2Decoder.State.INIT_BLOCK;
                        case 2:
                           if (!var13.hasReadableBytes(10)) {
                              return;
                           }

                           var5 = var13.readBits(24);
                           var4 = var13.readBits(24);
                           if (var5 == 1536581 && var4 == 3690640) {
                              if (var13.readInt() != this.streamCRC) {
                                 throw new DecompressionException("stream CRC error");
                              }

                              this.currentState = Bzip2Decoder.State.EOF;
                              break;
                           } else {
                              if (var5 != 3227993 || var4 != 2511705) {
                                 throw new DecompressionException("bad block header");
                              }

                              this.blockCRC = var13.readInt();
                              this.currentState = Bzip2Decoder.State.INIT_BLOCK_PARAMS;
                           }
                        case 3:
                           if (!var13.hasReadableBits(25)) {
                              return;
                           }

                           var11 = var13.readBoolean();
                           var4 = var13.readBits(24);
                           this.blockDecompressor = new Bzip2BlockDecompressor(this.blockSize, this.blockCRC, var11, var4, var13);
                           this.currentState = Bzip2Decoder.State.RECEIVE_HUFFMAN_USED_MAP;
                        case 4:
                           if (!var13.hasReadableBits(16)) {
                              return;
                           }

                           this.blockDecompressor.huffmanInUse16 = var13.readBits(16);
                           this.currentState = Bzip2Decoder.State.RECEIVE_HUFFMAN_USED_BITMAPS;
                        case 5:
                           var15 = this.blockDecompressor;
                           var10 = var15.huffmanInUse16;
                           var4 = Integer.bitCount(var10);
                           var14 = var15.huffmanSymbolMap;
                           if (!var13.hasReadableBits(var4 * 16 + 3)) {
                              return;
                           }

                           if (var4 <= 0) {
                              var6 = 0;
                           } else {
                              var5 = 0;
                              var4 = 0;

                              while(true) {
                                 var6 = var4;
                                 if (var5 >= 16) {
                                    break;
                                 }

                                 var8 = var4;
                                 if (('耀' >>> var5 & var10) != 0) {
                                    var7 = var5 << 4;
                                    var6 = 0;

                                    while(true) {
                                       var8 = var4;
                                       if (var6 >= 16) {
                                          break;
                                       }

                                       var8 = var4;
                                       if (var13.readBoolean()) {
                                          var14[var4] = (byte)var7;
                                          var8 = var4 + 1;
                                       }

                                       ++var6;
                                       ++var7;
                                       var4 = var8;
                                    }
                                 }

                                 ++var5;
                                 var4 = var8;
                              }
                           }

                           var15.huffmanEndOfBlockSymbol = var6 + 1;
                           var4 = var13.readBits(3);
                           if (var4 < 2 || var4 > 6) {
                              throw new DecompressionException("incorrect huffman groups number");
                           }

                           var5 = var6 + 2;
                           if (var5 > 258) {
                              throw new DecompressionException("incorrect alphabet size");
                           }

                           this.huffmanStageDecoder = new Bzip2HuffmanStageDecoder(var13, var4, var5);
                           this.currentState = Bzip2Decoder.State.RECEIVE_SELECTORS_NUMBER;
                        case 6:
                           if (!var13.hasReadableBits(15)) {
                              return;
                           }

                           var4 = var13.readBits(15);
                           if (var4 < 1 || var4 > 18002) {
                              throw new DecompressionException("incorrect selectors number");
                           }

                           this.huffmanStageDecoder.selectors = new byte[var4];
                           this.currentState = Bzip2Decoder.State.RECEIVE_SELECTORS;
                        case 7:
                           break label1093;
                        case 8:
                           break label1107;
                        case 9:
                           break label1106;
                        case 10:
                           var2.skipBytes(var2.readableBytes());
                           return;
                        default:
                           throw new IllegalStateException();
                     }
                  }

                  Bzip2HuffmanStageDecoder var35 = this.huffmanStageDecoder;
                  var14 = var35.selectors;
                  var6 = var14.length;
                  Bzip2MoveToFrontTable var16 = var35.tableMTF;
                  var4 = var35.currentSelector;

                  while(true) {
                     if (var4 >= var6) {
                        this.currentState = Bzip2Decoder.State.RECEIVE_HUFFMAN_LENGTH;
                        break;
                     }

                     if (!var13.hasReadableBits(6)) {
                        var35.currentSelector = var4;
                        return;
                     }

                     for(var5 = 0; var13.readBoolean(); ++var5) {
                     }

                     var14[var4] = var16.indexToFront(var5);
                     ++var4;
                  }
               }

               Bzip2HuffmanStageDecoder var33 = this.huffmanStageDecoder;
               var10 = var33.totalTables;
               byte[][] var36 = var33.tableCodeLengths;
               var8 = var33.alphabetSize;
               var4 = var33.currentLength;
               var11 = var33.modifyLength;
               var7 = var33.currentGroup;

               boolean var31;
               label1022:
               while(true) {
                  boolean var30 = var9;
                  if (var7 < var10) {
                     if (var13.hasReadableBits(5)) {
                        var6 = var4;
                        if (var4 < 0) {
                           var6 = var13.readBits(5);
                        }

                        var5 = var33.currentAlpha;

                        label1015:
                        while(true) {
                           if (var5 >= var8) {
                              var33.currentAlpha = 0;
                              ++var7;
                              var4 = -1;
                              var11 = false;
                              continue label1022;
                           }

                           var4 = var6;
                           boolean var12 = var11;
                           if (!var13.isReadable()) {
                              var4 = var6;
                              break;
                           }

                           while(var12 || var13.readBoolean()) {
                              if (!var13.isReadable()) {
                                 var11 = true;
                                 break label1015;
                              }

                              byte var32;
                              if (var13.readBoolean()) {
                                 var32 = -1;
                              } else {
                                 var32 = 1;
                              }

                              var4 += var32;
                              if (!var13.isReadable()) {
                                 var11 = false;
                                 break label1015;
                              }

                              var12 = false;
                           }

                           var36[var7][var5] = (byte)var4;
                           ++var5;
                           var6 = var4;
                           var11 = var12;
                        }

                        var31 = true;
                        var8 = var5;
                        break;
                     }

                     var30 = true;
                  }

                  var8 = 0;
                  var31 = var30;
                  break;
               }

               if (var31) {
                  var33.currentGroup = var7;
                  var33.currentLength = var4;
                  var33.currentAlpha = var8;
                  var33.modifyLength = var11;
                  return;
               }

               var33.createHuffmanDecodingTables();
               this.currentState = Bzip2Decoder.State.DECODE_HUFFMAN_DATA;
            }

            var15 = this.blockDecompressor;
            var4 = var2.readerIndex();
            if (!var15.decodeHuffmanData(this.huffmanStageDecoder)) {
               return;
            }

            if (var2.readerIndex() == var4 && var2.isReadable()) {
               var13.refill();
            }

            var4 = var15.blockLength();
            ByteBuf var34 = var1.alloc().buffer(var4);

            label996: {
               Throwable var10000;
               while(true) {
                  boolean var10001;
                  try {
                     var4 = var15.read();
                  } catch (Throwable var28) {
                     var10000 = var28;
                     var10001 = false;
                     break;
                  }

                  if (var4 >= 0) {
                     try {
                        var34.writeByte(var4);
                     } catch (Throwable var26) {
                        var10000 = var26;
                        var10001 = false;
                        break;
                     }
                  } else {
                     try {
                        var5 = var15.checkCRC();
                        var4 = this.streamCRC;
                        this.streamCRC = var5 ^ (var4 >>> 31 | var4 << 1);
                        var3.add(var34);
                        break label996;
                     } catch (Throwable var27) {
                        var10000 = var27;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var29 = var10000;
               var34.release();
               throw var29;
            }

            this.currentState = Bzip2Decoder.State.INIT_BLOCK;
         }
      }
   }

   public boolean isClosed() {
      boolean var1;
      if (this.currentState == Bzip2Decoder.State.EOF) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static enum State {
      private static final State[] $VALUES;
      DECODE_HUFFMAN_DATA,
      EOF,
      INIT,
      INIT_BLOCK,
      INIT_BLOCK_PARAMS,
      RECEIVE_HUFFMAN_LENGTH,
      RECEIVE_HUFFMAN_USED_BITMAPS,
      RECEIVE_HUFFMAN_USED_MAP,
      RECEIVE_SELECTORS,
      RECEIVE_SELECTORS_NUMBER;

      static {
         State var1 = new State("INIT", 0);
         INIT = var1;
         State var8 = new State("INIT_BLOCK", 1);
         INIT_BLOCK = var8;
         State var4 = new State("INIT_BLOCK_PARAMS", 2);
         INIT_BLOCK_PARAMS = var4;
         State var2 = new State("RECEIVE_HUFFMAN_USED_MAP", 3);
         RECEIVE_HUFFMAN_USED_MAP = var2;
         State var6 = new State("RECEIVE_HUFFMAN_USED_BITMAPS", 4);
         RECEIVE_HUFFMAN_USED_BITMAPS = var6;
         State var0 = new State("RECEIVE_SELECTORS_NUMBER", 5);
         RECEIVE_SELECTORS_NUMBER = var0;
         State var5 = new State("RECEIVE_SELECTORS", 6);
         RECEIVE_SELECTORS = var5;
         State var7 = new State("RECEIVE_HUFFMAN_LENGTH", 7);
         RECEIVE_HUFFMAN_LENGTH = var7;
         State var3 = new State("DECODE_HUFFMAN_DATA", 8);
         DECODE_HUFFMAN_DATA = var3;
         State var9 = new State("EOF", 9);
         EOF = var9;
         $VALUES = new State[]{var1, var8, var4, var2, var6, var0, var5, var7, var3, var9};
      }
   }
}
