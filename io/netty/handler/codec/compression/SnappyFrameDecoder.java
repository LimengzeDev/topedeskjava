package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

public class SnappyFrameDecoder extends ByteToMessageDecoder {
   private static final int MAX_UNCOMPRESSED_DATA_SIZE = 65540;
   private static final int SNAPPY_IDENTIFIER_LEN = 6;
   private boolean corrupted;
   private final Snappy snappy;
   private boolean started;
   private final boolean validateChecksums;

   public SnappyFrameDecoder() {
      this(false);
   }

   public SnappyFrameDecoder(boolean var1) {
      this.snappy = new Snappy();
      this.validateChecksums = var1;
   }

   private static void checkByte(byte var0, byte var1) {
      if (var0 != var1) {
         throw new DecompressionException("Unexpected stream identifier contents. Mismatched snappy protocol version?");
      }
   }

   private static ChunkType mapChunkType(byte var0) {
      if (var0 == 0) {
         return SnappyFrameDecoder.ChunkType.COMPRESSED_DATA;
      } else if (var0 == 1) {
         return SnappyFrameDecoder.ChunkType.UNCOMPRESSED_DATA;
      } else if (var0 == -1) {
         return SnappyFrameDecoder.ChunkType.STREAM_IDENTIFIER;
      } else {
         return (var0 & 128) == 128 ? SnappyFrameDecoder.ChunkType.RESERVED_SKIPPABLE : SnappyFrameDecoder.ChunkType.RESERVED_UNSKIPPABLE;
      }
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.corrupted) {
         var2.skipBytes(var2.readableBytes());
      } else {
         Exception var10000;
         label1548: {
            int var4;
            int var5;
            boolean var10001;
            try {
               var4 = var2.readerIndex();
               var5 = var2.readableBytes();
            } catch (Exception var208) {
               var10000 = var208;
               var10001 = false;
               break label1548;
            }

            if (var5 < 4) {
               return;
            }

            int var6;
            int var7;
            try {
               var6 = var2.getUnsignedByte(var4);
               ChunkType var8 = mapChunkType((byte)var6);
               var4 = var2.getUnsignedMediumLE(var4 + 1);
               var7 = null.$SwitchMap$io$netty$handler$codec$compression$SnappyFrameDecoder$ChunkType[var8.ordinal()];
            } catch (Exception var207) {
               var10000 = var207;
               var10001 = false;
               break label1548;
            }

            DecompressionException var217;
            label1538: {
               label1537: {
                  label1562: {
                     ByteBuf var218;
                     Throwable var224;
                     label1560: {
                        if (var7 == 1) {
                           if (var4 != 6) {
                              try {
                                 StringBuilder var223 = new StringBuilder();
                                 var223.append("Unexpected length of stream identifier: ");
                                 var223.append(var4);
                                 DecompressionException var221 = new DecompressionException(var223.toString());
                                 throw var221;
                              } catch (Exception var196) {
                                 var10000 = var196;
                                 var10001 = false;
                                 break label1548;
                              }
                           }

                           if (var5 >= 10) {
                              try {
                                 var2.skipBytes(4);
                                 var5 = var2.readerIndex();
                                 var2.skipBytes(6);
                              } catch (Exception var201) {
                                 var10000 = var201;
                                 var10001 = false;
                                 break label1548;
                              }

                              var4 = var5 + 1;

                              try {
                                 checkByte(var2.getByte(var5), (byte)115);
                              } catch (Exception var200) {
                                 var10000 = var200;
                                 var10001 = false;
                                 break label1548;
                              }

                              var5 = var4 + 1;

                              try {
                                 checkByte(var2.getByte(var4), (byte)78);
                              } catch (Exception var199) {
                                 var10000 = var199;
                                 var10001 = false;
                                 break label1548;
                              }

                              var4 = var5 + 1;

                              try {
                                 checkByte(var2.getByte(var5), (byte)97);
                              } catch (Exception var198) {
                                 var10000 = var198;
                                 var10001 = false;
                                 break label1548;
                              }

                              var5 = var4 + 1;

                              try {
                                 checkByte(var2.getByte(var4), (byte)80);
                                 checkByte(var2.getByte(var5), (byte)112);
                                 checkByte(var2.getByte(var5 + 1), (byte)89);
                                 this.started = true;
                              } catch (Exception var197) {
                                 var10000 = var197;
                                 var10001 = false;
                                 break label1548;
                              }
                           }
                        } else if (var7 != 2) {
                           if (var7 == 3) {
                              try {
                                 StringBuilder var220 = new StringBuilder();
                                 var220.append("Found reserved unskippable chunk type: 0x");
                                 var220.append(Integer.toHexString(var6));
                                 var217 = new DecompressionException(var220.toString());
                                 throw var217;
                              } catch (Exception var194) {
                                 var10000 = var194;
                                 var10001 = false;
                                 break label1548;
                              }
                           }

                           if (var7 != 4) {
                              if (var7 == 5) {
                                 try {
                                    if (!this.started) {
                                       break label1538;
                                    }
                                 } catch (Exception var210) {
                                    var10000 = var210;
                                    var10001 = false;
                                    break label1548;
                                 }

                                 if (var5 < var4 + 4) {
                                    return;
                                 }

                                 try {
                                    var2.skipBytes(4);
                                    var6 = var2.readIntLE();
                                    var218 = var1.alloc().buffer();
                                 } catch (Exception var206) {
                                    var10000 = var206;
                                    var10001 = false;
                                    break label1548;
                                 }

                                 label1554: {
                                    label1524: {
                                       try {
                                          if (this.validateChecksums) {
                                             var5 = var2.writerIndex();
                                             break label1524;
                                          }
                                       } catch (Throwable var216) {
                                          var224 = var216;
                                          var10001 = false;
                                          break label1560;
                                       }

                                       try {
                                          this.snappy.decode(var2.readSlice(var4 - 4), var218);
                                          break label1554;
                                       } catch (Throwable var215) {
                                          var224 = var215;
                                          var10001 = false;
                                          break label1560;
                                       }
                                    }

                                    try {
                                       var2.writerIndex(var2.readerIndex() + var4 - 4);
                                       this.snappy.decode(var2, var218);
                                    } finally {
                                       try {
                                          var2.writerIndex(var5);
                                       } catch (Throwable var190) {
                                          var224 = var190;
                                          var10001 = false;
                                          break label1560;
                                       }
                                    }

                                    Snappy.validateChecksum(var6, var218, 0, var218.writerIndex());
                                 }

                                 try {
                                    var3.add(var218);
                                 } catch (Throwable var213) {
                                    var224 = var213;
                                    var10001 = false;
                                    break label1560;
                                 }

                                 try {
                                    this.snappy.reset();
                                 } catch (Exception var205) {
                                    var10000 = var205;
                                    var10001 = false;
                                    break label1548;
                                 }
                              }
                           } else {
                              try {
                                 if (!this.started) {
                                    break label1537;
                                 }
                              } catch (Exception var211) {
                                 var10000 = var211;
                                 var10001 = false;
                                 break label1548;
                              }

                              if (var4 > 65540) {
                                 try {
                                    var217 = new DecompressionException("Received UNCOMPRESSED_DATA larger than 65540 bytes");
                                    throw var217;
                                 } catch (Exception var192) {
                                    var10000 = var192;
                                    var10001 = false;
                                    break label1548;
                                 }
                              }

                              if (var5 < var4 + 4) {
                                 return;
                              }

                              label1487: {
                                 try {
                                    var2.skipBytes(4);
                                    if (this.validateChecksums) {
                                       Snappy.validateChecksum(var2.readIntLE(), var2, var2.readerIndex(), var4 - 4);
                                       break label1487;
                                    }
                                 } catch (Exception var209) {
                                    var10000 = var209;
                                    var10001 = false;
                                    break label1548;
                                 }

                                 try {
                                    var2.skipBytes(4);
                                 } catch (Exception var204) {
                                    var10000 = var204;
                                    var10001 = false;
                                    break label1548;
                                 }
                              }

                              try {
                                 var3.add(var2.readRetainedSlice(var4 - 4));
                              } catch (Exception var203) {
                                 var10000 = var203;
                                 var10001 = false;
                                 break label1548;
                              }
                           }
                        } else {
                           try {
                              if (!this.started) {
                                 break label1562;
                              }
                           } catch (Exception var212) {
                              var10000 = var212;
                              var10001 = false;
                              break label1548;
                           }

                           var4 += 4;
                           if (var5 < var4) {
                              return;
                           }

                           try {
                              var2.skipBytes(var4);
                           } catch (Exception var202) {
                              var10000 = var202;
                              var10001 = false;
                              break label1548;
                           }
                        }

                        return;
                     }

                     Throwable var219 = var224;
                     if (var218 != null) {
                        try {
                           var218.release();
                        } catch (Exception var189) {
                           var10000 = var189;
                           var10001 = false;
                           break label1548;
                        }
                     }

                     try {
                        throw var219;
                     } catch (Exception var188) {
                        var10000 = var188;
                        var10001 = false;
                        break label1548;
                     }
                  }

                  try {
                     var217 = new DecompressionException("Received RESERVED_SKIPPABLE tag before STREAM_IDENTIFIER");
                     throw var217;
                  } catch (Exception var195) {
                     var10000 = var195;
                     var10001 = false;
                     break label1548;
                  }
               }

               try {
                  var217 = new DecompressionException("Received UNCOMPRESSED_DATA tag before STREAM_IDENTIFIER");
                  throw var217;
               } catch (Exception var193) {
                  var10000 = var193;
                  var10001 = false;
                  break label1548;
               }
            }

            try {
               var217 = new DecompressionException("Received COMPRESSED_DATA tag before STREAM_IDENTIFIER");
               throw var217;
            } catch (Exception var191) {
               var10000 = var191;
               var10001 = false;
            }
         }

         Exception var222 = var10000;
         this.corrupted = true;
         throw var222;
      }
   }

   private static enum ChunkType {
      private static final ChunkType[] $VALUES;
      COMPRESSED_DATA,
      RESERVED_SKIPPABLE,
      RESERVED_UNSKIPPABLE,
      STREAM_IDENTIFIER,
      UNCOMPRESSED_DATA;

      static {
         ChunkType var2 = new ChunkType("STREAM_IDENTIFIER", 0);
         STREAM_IDENTIFIER = var2;
         ChunkType var3 = new ChunkType("COMPRESSED_DATA", 1);
         COMPRESSED_DATA = var3;
         ChunkType var4 = new ChunkType("UNCOMPRESSED_DATA", 2);
         UNCOMPRESSED_DATA = var4;
         ChunkType var0 = new ChunkType("RESERVED_UNSKIPPABLE", 3);
         RESERVED_UNSKIPPABLE = var0;
         ChunkType var1 = new ChunkType("RESERVED_SKIPPABLE", 4);
         RESERVED_SKIPPABLE = var1;
         $VALUES = new ChunkType[]{var2, var3, var4, var0, var1};
      }
   }
}
