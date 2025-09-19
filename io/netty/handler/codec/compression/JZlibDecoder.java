package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Inflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import java.util.Objects;

public class JZlibDecoder extends ZlibDecoder {
   private byte[] dictionary;
   private volatile boolean finished;
   private final Inflater z;

   public JZlibDecoder() {
      this(ZlibWrapper.ZLIB);
   }

   public JZlibDecoder(ZlibWrapper var1) {
      Inflater var3 = new Inflater();
      this.z = var3;
      Objects.requireNonNull(var1, "wrapper");
      int var2 = var3.init(ZlibUtil.convertWrapperType(var1));
      if (var2 != 0) {
         ZlibUtil.fail(var3, "initialization failure", var2);
      }

   }

   public JZlibDecoder(byte[] var1) {
      Inflater var3 = new Inflater();
      this.z = var3;
      Objects.requireNonNull(var1, "dictionary");
      this.dictionary = var1;
      int var2 = var3.inflateInit(JZlib.W_ZLIB);
      if (var2 != 0) {
         ZlibUtil.fail(var3, "initialization failure", var2);
      }

   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.finished) {
         var2.skipBytes(var2.readableBytes());
      } else {
         int var5 = var2.readableBytes();
         if (var5 != 0) {
            label2633: {
               Throwable var10000;
               label2639: {
                  byte[] var7;
                  boolean var10001;
                  label2647: {
                     try {
                        this.z.avail_in = var5;
                        if (var2.hasArray()) {
                           this.z.next_in = var2.array();
                           this.z.next_in_index = var2.arrayOffset() + var2.readerIndex();
                           break label2647;
                        }
                     } catch (Throwable var313) {
                        var10000 = var313;
                        var10001 = false;
                        break label2639;
                     }

                     try {
                        var7 = new byte[var5];
                        var2.getBytes(var2.readerIndex(), var7);
                        this.z.next_in = var7;
                        this.z.next_in_index = 0;
                     } catch (Throwable var302) {
                        var10000 = var302;
                        var10001 = false;
                        break label2639;
                     }
                  }

                  int var4;
                  ByteBuf var314;
                  try {
                     var4 = this.z.next_in_index;
                     var314 = var1.alloc().heapBuffer(var5 << 1);
                  } catch (Throwable var301) {
                     var10000 = var301;
                     var10001 = false;
                     break label2639;
                  }

                  label2640: {
                     while(true) {
                        int var6;
                        try {
                           var314.ensureWritable(this.z.avail_in << 1);
                           this.z.avail_out = var314.writableBytes();
                           this.z.next_out = var314.array();
                           this.z.next_out_index = var314.arrayOffset() + var314.writerIndex();
                           var6 = this.z.next_out_index;
                           var5 = this.z.inflate(2);
                           var6 = this.z.next_out_index - var6;
                        } catch (Throwable var312) {
                           var10000 = var312;
                           var10001 = false;
                           break;
                        }

                        if (var6 > 0) {
                           try {
                              var314.writerIndex(var314.writerIndex() + var6);
                           } catch (Throwable var311) {
                              var10000 = var311;
                              var10001 = false;
                              break;
                           }
                        }

                        if (var5 != -5) {
                           if (var5 != 0) {
                              if (var5 != 1) {
                                 if (var5 != 2) {
                                    try {
                                       ZlibUtil.fail(this.z, "decompression failure", var5);
                                    } catch (Throwable var304) {
                                       var10000 = var304;
                                       var10001 = false;
                                       break;
                                    }
                                 } else {
                                    try {
                                       var7 = this.dictionary;
                                    } catch (Throwable var308) {
                                       var10000 = var308;
                                       var10001 = false;
                                       break;
                                    }

                                    if (var7 == null) {
                                       try {
                                          ZlibUtil.fail(this.z, "decompression failure", var5);
                                       } catch (Throwable var305) {
                                          var10000 = var305;
                                          var10001 = false;
                                          break;
                                       }
                                    } else {
                                       try {
                                          var5 = this.z.inflateSetDictionary(var7, var7.length);
                                       } catch (Throwable var307) {
                                          var10000 = var307;
                                          var10001 = false;
                                          break;
                                       }

                                       if (var5 == 0) {
                                          continue;
                                       }

                                       try {
                                          ZlibUtil.fail(this.z, "failed to set the dictionary", var5);
                                       } catch (Throwable var306) {
                                          var10000 = var306;
                                          var10001 = false;
                                          break;
                                       }
                                    }
                                 }
                              } else {
                                 try {
                                    this.finished = true;
                                    this.z.inflateEnd();
                                    break label2640;
                                 } catch (Throwable var309) {
                                    var10000 = var309;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           }
                        } else {
                           try {
                              var5 = this.z.avail_in;
                           } catch (Throwable var310) {
                              var10000 = var310;
                              var10001 = false;
                              break;
                           }

                           if (var5 <= 0) {
                              break label2640;
                           }
                        }
                     }

                     Throwable var316 = var10000;

                     label2648: {
                        try {
                           var2.skipBytes(this.z.next_in_index - var4);
                           if (var314.isReadable()) {
                              var3.add(var314);
                              break label2648;
                           }
                        } catch (Throwable var299) {
                           var10000 = var299;
                           var10001 = false;
                           break label2639;
                        }

                        try {
                           var314.release();
                        } catch (Throwable var298) {
                           var10000 = var298;
                           var10001 = false;
                           break label2639;
                        }
                     }

                     try {
                        throw var316;
                     } catch (Throwable var297) {
                        var10000 = var297;
                        var10001 = false;
                        break label2639;
                     }
                  }

                  try {
                     var2.skipBytes(this.z.next_in_index - var4);
                     if (var314.isReadable()) {
                        var3.add(var314);
                        break label2633;
                     }
                  } catch (Throwable var303) {
                     var10000 = var303;
                     var10001 = false;
                     break label2639;
                  }

                  label2574:
                  try {
                     var314.release();
                     break label2633;
                  } catch (Throwable var300) {
                     var10000 = var300;
                     var10001 = false;
                     break label2574;
                  }
               }

               Throwable var315 = var10000;
               this.z.next_in = null;
               this.z.next_out = null;
               throw var315;
            }

            this.z.next_in = null;
            this.z.next_out = null;
         }
      }
   }

   public boolean isClosed() {
      return this.finished;
   }
}
