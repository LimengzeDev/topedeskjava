package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.internal.EmptyArrays;
import java.util.List;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

public class FastLzFrameDecoder extends ByteToMessageDecoder {
   private final Checksum checksum;
   private int chunkLength;
   private int currentChecksum;
   private State currentState;
   private boolean hasChecksum;
   private boolean isCompressed;
   private int originalLength;

   public FastLzFrameDecoder() {
      this(false);
   }

   public FastLzFrameDecoder(Checksum var1) {
      this.currentState = FastLzFrameDecoder.State.INIT_BLOCK;
      this.checksum = var1;
   }

   public FastLzFrameDecoder(boolean var1) {
      Adler32 var2;
      if (var1) {
         var2 = new Adler32();
      } else {
         var2 = null;
      }

      this(var2);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Exception var10000;
      label2553: {
         int var4;
         boolean var10001;
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[this.currentState.ordinal()];
         } catch (Exception var341) {
            var10000 = var341;
            var10001 = false;
            break label2553;
         }

         int var5;
         int var6;
         label2546: {
            label2554: {
               var5 = 4;
               boolean var9;
               byte var348;
               if (var4 != 1) {
                  if (var4 != 2) {
                     if (var4 != 3) {
                        if (var4 == 4) {
                           try {
                              var2.skipBytes(var2.readableBytes());
                              return;
                           } catch (Exception var326) {
                              var10000 = var326;
                              var10001 = false;
                              break label2553;
                           }
                        } else {
                           try {
                              IllegalStateException var342 = new IllegalStateException();
                              throw var342;
                           } catch (Exception var314) {
                              var10000 = var314;
                              var10001 = false;
                              break label2553;
                           }
                        }
                     }
                     break label2546;
                  }
               } else {
                  try {
                     if (var2.readableBytes() < 4) {
                        return;
                     }
                  } catch (Exception var337) {
                     var10000 = var337;
                     var10001 = false;
                     break label2553;
                  }

                  try {
                     if (var2.readUnsignedMedium() != 4607066) {
                        break label2554;
                     }

                     var348 = var2.readByte();
                  } catch (Exception var340) {
                     var10000 = var340;
                     var10001 = false;
                     break label2553;
                  }

                  if ((var348 & 1) == 1) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  try {
                     this.isCompressed = var9;
                  } catch (Exception var336) {
                     var10000 = var336;
                     var10001 = false;
                     break label2553;
                  }

                  if ((var348 & 16) == 16) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  try {
                     this.hasChecksum = var9;
                     this.currentState = FastLzFrameDecoder.State.INIT_BLOCK_PARAMS;
                  } catch (Exception var335) {
                     var10000 = var335;
                     var10001 = false;
                     break label2553;
                  }
               }

               label2534: {
                  label2533: {
                     try {
                        var6 = var2.readableBytes();
                        if (this.isCompressed) {
                           break label2533;
                        }
                     } catch (Exception var339) {
                        var10000 = var339;
                        var10001 = false;
                        break label2553;
                     }

                     var348 = 0;
                     break label2534;
                  }

                  var348 = 2;
               }

               try {
                  var9 = this.hasChecksum;
               } catch (Exception var334) {
                  var10000 = var334;
                  var10001 = false;
                  break label2553;
               }

               if (!var9) {
                  var5 = 0;
               }

               if (var6 < var348 + 2 + var5) {
                  return;
               }

               if (var9) {
                  try {
                     var4 = var2.readInt();
                  } catch (Exception var333) {
                     var10000 = var333;
                     var10001 = false;
                     break label2553;
                  }
               } else {
                  var4 = 0;
               }

               try {
                  this.currentChecksum = var4;
                  var4 = var2.readUnsignedShort();
                  this.chunkLength = var4;
               } catch (Exception var332) {
                  var10000 = var332;
                  var10001 = false;
                  break label2553;
               }

               try {
                  if (this.isCompressed) {
                     var4 = var2.readUnsignedShort();
                  }
               } catch (Exception var338) {
                  var10000 = var338;
                  var10001 = false;
                  break label2553;
               }

               try {
                  this.originalLength = var4;
                  this.currentState = FastLzFrameDecoder.State.DECOMPRESS_DATA;
                  break label2546;
               } catch (Exception var331) {
                  var10000 = var331;
                  var10001 = false;
                  break label2553;
               }
            }

            try {
               DecompressionException var347 = new DecompressionException("unexpected block identifier");
               throw var347;
            } catch (Exception var317) {
               var10000 = var317;
               var10001 = false;
               break label2553;
            }
         }

         try {
            var6 = this.chunkLength;
            if (var2.readableBytes() < var6) {
               return;
            }
         } catch (Exception var330) {
            var10000 = var330;
            var10001 = false;
            break label2553;
         }

         int var7;
         try {
            var5 = var2.readerIndex();
            var7 = this.originalLength;
         } catch (Exception var329) {
            var10000 = var329;
            var10001 = false;
            break label2553;
         }

         byte[] var10;
         ByteBuf var343;
         if (var7 != 0) {
            int var8;
            try {
               var343 = var1.alloc().heapBuffer(var7, var7);
               var10 = var343.array();
               var8 = var343.arrayOffset();
               var4 = var343.writerIndex();
            } catch (Exception var328) {
               var10000 = var328;
               var10001 = false;
               break label2553;
            }

            var4 += var8;
         } else {
            try {
               var10 = EmptyArrays.EMPTY_BYTES;
            } catch (Exception var327) {
               var10000 = var327;
               var10001 = false;
               break label2553;
            }

            var343 = null;
            var4 = 0;
         }

         Throwable var350;
         label2556: {
            DecompressionException var344;
            label2487: {
               label2561: {
                  byte[] var11;
                  label2558: {
                     try {
                        if (!this.isCompressed) {
                           break label2561;
                        }

                        if (var2.hasArray()) {
                           var11 = var2.array();
                           var5 += var2.arrayOffset();
                           break label2558;
                        }
                     } catch (Throwable var325) {
                        var350 = var325;
                        var10001 = false;
                        break label2556;
                     }

                     try {
                        var11 = new byte[var6];
                        var2.getBytes(var5, var11);
                     } catch (Throwable var322) {
                        var350 = var322;
                        var10001 = false;
                        break label2556;
                     }

                     var5 = 0;
                  }

                  try {
                     var5 = FastLz.decompress(var11, var5, var6, var10, var4, var7);
                  } catch (Throwable var321) {
                     var350 = var321;
                     var10001 = false;
                     break label2556;
                  }

                  if (var7 != var5) {
                     try {
                        var344 = new DecompressionException(String.format("stream corrupted: originalLength(%d) and actual length(%d) mismatch", var7, var5));
                        throw var344;
                     } catch (Throwable var315) {
                        var350 = var315;
                        var10001 = false;
                        break label2556;
                     }
                  }
                  break label2487;
               }

               try {
                  var2.getBytes(var5, var10, var4, var6);
               } catch (Throwable var320) {
                  var350 = var320;
                  var10001 = false;
                  break label2556;
               }
            }

            label2560: {
               Checksum var349;
               try {
                  var349 = this.checksum;
                  if (!this.hasChecksum) {
                     break label2560;
                  }
               } catch (Throwable var324) {
                  var350 = var324;
                  var10001 = false;
                  break label2556;
               }

               if (var349 != null) {
                  label2562: {
                     try {
                        var349.reset();
                        var349.update(var10, var4, var7);
                        var4 = (int)var349.getValue();
                        if (var4 == this.currentChecksum) {
                           break label2562;
                        }
                     } catch (Throwable var323) {
                        var350 = var323;
                        var10001 = false;
                        break label2556;
                     }

                     try {
                        var344 = new DecompressionException(String.format("stream corrupted: mismatching checksum: %d (expected: %d)", var4, this.currentChecksum));
                        throw var344;
                     } catch (Throwable var316) {
                        var350 = var316;
                        var10001 = false;
                        break label2556;
                     }
                  }
               }
            }

            if (var343 != null) {
               try {
                  var343.writerIndex(var343.writerIndex() + var7);
                  var3.add(var343);
               } catch (Throwable var319) {
                  var350 = var319;
                  var10001 = false;
                  break label2556;
               }
            }

            label2452:
            try {
               var2.skipBytes(var6);
               this.currentState = FastLzFrameDecoder.State.INIT_BLOCK;
               return;
            } catch (Throwable var318) {
               var350 = var318;
               var10001 = false;
               break label2452;
            }
         }

         Throwable var346 = var350;
         if (var343 != null) {
            try {
               var343.release();
            } catch (Exception var313) {
               var10000 = var313;
               var10001 = false;
               break label2553;
            }
         }

         try {
            throw var346;
         } catch (Exception var312) {
            var10000 = var312;
            var10001 = false;
         }
      }

      Exception var345 = var10000;
      this.currentState = FastLzFrameDecoder.State.CORRUPTED;
      throw var345;
   }

   private static enum State {
      private static final State[] $VALUES;
      CORRUPTED,
      DECOMPRESS_DATA,
      INIT_BLOCK,
      INIT_BLOCK_PARAMS;

      static {
         State var0 = new State("INIT_BLOCK", 0);
         INIT_BLOCK = var0;
         State var1 = new State("INIT_BLOCK_PARAMS", 1);
         INIT_BLOCK_PARAMS = var1;
         State var2 = new State("DECOMPRESS_DATA", 2);
         DECOMPRESS_DATA = var2;
         State var3 = new State("CORRUPTED", 3);
         CORRUPTED = var3;
         $VALUES = new State[]{var0, var1, var2, var3};
      }
   }
}
