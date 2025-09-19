package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkDecoder;
import com.ning.compress.lzf.util.ChunkDecoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

public class LzfDecoder extends ByteToMessageDecoder {
   private static final short MAGIC_NUMBER = 23126;
   private int chunkLength;
   private State currentState;
   private ChunkDecoder decoder;
   private boolean isCompressed;
   private int originalLength;
   private BufferRecycler recycler;

   public LzfDecoder() {
      this(false);
   }

   public LzfDecoder(boolean var1) {
      this.currentState = LzfDecoder.State.INIT_BLOCK;
      ChunkDecoder var2;
      if (var1) {
         var2 = ChunkDecoderFactory.safeInstance();
      } else {
         var2 = ChunkDecoderFactory.optimalInstance();
      }

      this.decoder = var2;
      this.recycler = BufferRecycler.instance();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label318: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[this.currentState.ordinal()];
         } catch (Exception var48) {
            var10000 = var48;
            var10001 = false;
            break label318;
         }

         DecompressionException var55;
         label336: {
            label320: {
               if (var4 != 1) {
                  if (var4 != 2) {
                     if (var4 != 3) {
                        if (var4 != 4) {
                           try {
                              IllegalStateException var54 = new IllegalStateException();
                              throw var54;
                           } catch (Exception var34) {
                              var10000 = var34;
                              var10001 = false;
                              break label318;
                           }
                        }

                        try {
                           var2.skipBytes(var2.readableBytes());
                           return;
                        } catch (Exception var47) {
                           var10000 = var47;
                           var10001 = false;
                           break label318;
                        }
                     }
                     break label320;
                  }
               } else {
                  try {
                     if (var2.readableBytes() < 5) {
                        return;
                     }
                  } catch (Exception var53) {
                     var10000 = var53;
                     var10001 = false;
                     break label318;
                  }

                  byte var58;
                  try {
                     if (var2.readUnsignedShort() != 23126) {
                        break label336;
                     }

                     var58 = var2.readByte();
                  } catch (Exception var51) {
                     var10000 = var51;
                     var10001 = false;
                     break label318;
                  }

                  if (var58 != 0) {
                     if (var58 != 1) {
                        try {
                           var55 = new DecompressionException(String.format("unknown type of chunk: %d (expected: %d or %d)", Integer.valueOf(var58), 0, 1));
                           throw var55;
                        } catch (Exception var35) {
                           var10000 = var35;
                           var10001 = false;
                           break label318;
                        }
                     }

                     try {
                        this.isCompressed = true;
                        this.currentState = LzfDecoder.State.INIT_ORIGINAL_LENGTH;
                     } catch (Exception var46) {
                        var10000 = var46;
                        var10001 = false;
                        break label318;
                     }
                  } else {
                     try {
                        this.isCompressed = false;
                        this.currentState = LzfDecoder.State.DECOMPRESS_DATA;
                     } catch (Exception var45) {
                        var10000 = var45;
                        var10001 = false;
                        break label318;
                     }
                  }

                  try {
                     this.chunkLength = var2.readUnsignedShort();
                  } catch (Exception var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label318;
                  }

                  if (var58 != 1) {
                     return;
                  }
               }

               try {
                  if (var2.readableBytes() < 2) {
                     return;
                  }
               } catch (Exception var52) {
                  var10000 = var52;
                  var10001 = false;
                  break label318;
               }

               try {
                  this.originalLength = var2.readUnsignedShort();
                  this.currentState = LzfDecoder.State.DECOMPRESS_DATA;
               } catch (Exception var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label318;
               }
            }

            int var5;
            try {
               var5 = this.chunkLength;
               if (var2.readableBytes() < var5) {
                  return;
               }
            } catch (Exception var50) {
               var10000 = var50;
               var10001 = false;
               break label318;
            }

            label322: {
               int var6;
               byte[] var9;
               label287: {
                  label323: {
                     try {
                        var6 = this.originalLength;
                        if (!this.isCompressed) {
                           break label323;
                        }

                        var4 = var2.readerIndex();
                        if (var2.hasArray()) {
                           var9 = var2.array();
                           var4 += var2.arrayOffset();
                           break label287;
                        }
                     } catch (Exception var49) {
                        var10000 = var49;
                        var10001 = false;
                        break label318;
                     }

                     try {
                        var9 = this.recycler.allocInputBuffer(var5);
                        var2.getBytes(var4, (byte[])var9, 0, var5);
                     } catch (Exception var41) {
                        var10000 = var41;
                        var10001 = false;
                        break label318;
                     }

                     var4 = 0;
                     break label287;
                  }

                  if (var5 > 0) {
                     try {
                        var3.add(var2.readRetainedSlice(var5));
                     } catch (Exception var42) {
                        var10000 = var42;
                        var10001 = false;
                        break label318;
                     }
                  }
                  break label322;
               }

               int var7;
               int var8;
               byte[] var10;
               ByteBuf var56;
               try {
                  var56 = var1.alloc().heapBuffer(var6, var6);
                  var10 = var56.array();
                  var7 = var56.arrayOffset();
                  var8 = var56.writerIndex();
               } catch (Exception var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label318;
               }

               var7 += var8;
               boolean var32 = false;

               try {
                  var32 = true;
                  this.decoder.decodeChunk(var9, var4, var10, var7, var7 + var6);
                  var56.writerIndex(var56.writerIndex() + var6);
                  var3.add(var56);
                  var2.skipBytes(var5);
                  var32 = false;
               } finally {
                  if (var32) {
                     try {
                        var56.release();
                     } catch (Exception var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label318;
                     }
                  }
               }

               try {
                  if (!var2.hasArray()) {
                     this.recycler.releaseInputBuffer(var9);
                  }
               } catch (Exception var38) {
                  var10000 = var38;
                  var10001 = false;
                  break label318;
               }
            }

            try {
               this.currentState = LzfDecoder.State.INIT_BLOCK;
            } catch (Exception var37) {
               var10000 = var37;
               var10001 = false;
               break label318;
            }

            return;
         }

         try {
            var55 = new DecompressionException("unexpected block identifier");
            throw var55;
         } catch (Exception var36) {
            var10000 = var36;
            var10001 = false;
         }
      }

      Exception var57 = var10000;
      this.currentState = LzfDecoder.State.CORRUPTED;
      this.decoder = null;
      this.recycler = null;
      throw var57;
   }

   private static enum State {
      private static final State[] $VALUES;
      CORRUPTED,
      DECOMPRESS_DATA,
      INIT_BLOCK,
      INIT_ORIGINAL_LENGTH;

      static {
         State var2 = new State("INIT_BLOCK", 0);
         INIT_BLOCK = var2;
         State var0 = new State("INIT_ORIGINAL_LENGTH", 1);
         INIT_ORIGINAL_LENGTH = var0;
         State var1 = new State("DECOMPRESS_DATA", 2);
         DECOMPRESS_DATA = var1;
         State var3 = new State("CORRUPTED", 3);
         CORRUPTED = var3;
         $VALUES = new State[]{var2, var0, var1, var3};
      }
   }
}
