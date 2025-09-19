package io.netty.handler.codec.xml;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.TooLongFrameException;
import java.util.List;

public class XmlFrameDecoder extends ByteToMessageDecoder {
   private final int maxFrameLength;

   public XmlFrameDecoder(int var1) {
      if (var1 >= 1) {
         this.maxFrameLength = var1;
      } else {
         throw new IllegalArgumentException("maxFrameLength must be a positive int");
      }
   }

   private static ByteBuf extractFrame(ByteBuf var0, int var1, int var2) {
      return var0.copy(var1, var2);
   }

   private void fail(long var1) {
      StringBuilder var3;
      if (var1 > 0L) {
         var3 = new StringBuilder();
         var3.append("frame length exceeds ");
         var3.append(this.maxFrameLength);
         var3.append(": ");
         var3.append(var1);
         var3.append(" - discarded");
         throw new TooLongFrameException(var3.toString());
      } else {
         var3 = new StringBuilder();
         var3.append("frame length exceeds ");
         var3.append(this.maxFrameLength);
         var3.append(" - discarding");
         throw new TooLongFrameException(var3.toString());
      }
   }

   private static void fail(ChannelHandlerContext var0) {
      var0.fireExceptionCaught(new CorruptedFrameException("frame contains content before the xml starts"));
   }

   private static boolean isCDATABlockStart(ByteBuf var0, int var1) {
      boolean var2;
      if (var1 < var0.writerIndex() - 8 && var0.getByte(var1 + 2) == 91 && var0.getByte(var1 + 3) == 67 && var0.getByte(var1 + 4) == 68 && var0.getByte(var1 + 5) == 65 && var0.getByte(var1 + 6) == 84 && var0.getByte(var1 + 7) == 65 && var0.getByte(var1 + 8) == 91) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isCommentBlockStart(ByteBuf var0, int var1) {
      boolean var2;
      if (var1 < var0.writerIndex() - 3 && var0.getByte(var1 + 2) == 45 && var0.getByte(var1 + 3) == 45) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isValidStartCharForXmlElement(byte var0) {
      boolean var1;
      if ((var0 < 97 || var0 > 122) && (var0 < 65 || var0 > 90) && var0 != 58 && var0 != 95) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var17 = var2.writerIndex();
      if (var17 > this.maxFrameLength) {
         var2.skipBytes(var2.readableBytes());
         this.fail((long)var17);
      } else {
         int var11 = var2.readerIndex();
         boolean var9 = false;
         int var10 = 0;
         boolean var5 = false;
         long var20 = 0L;
         int var7 = 0;
         boolean var6 = false;

         int var13;
         long var18;
         while(true) {
            var18 = var20;
            var13 = var7;
            if (var11 >= var17) {
               break;
            }

            byte var30 = var2.getByte(var11);
            boolean var8;
            boolean var12;
            int var14;
            int var15;
            boolean var16;
            long var22;
            if (!var9 && Character.isWhitespace(var30)) {
               var14 = var10 + 1;
               var12 = var9;
               var8 = var5;
               var22 = var20;
               var15 = var7;
               var16 = var6;
            } else {
               if (!var9 && var30 != 60) {
                  fail(var1);
                  var2.skipBytes(var2.readableBytes());
                  return;
               }

               if (!var5 && var30 == 60) {
                  var13 = var17 - 1;
                  var8 = var5;
                  var18 = var20;
                  var9 = var6;
                  if (var11 < var13) {
                     byte var4 = var2.getByte(var11 + 1);
                     if (var4 == 47) {
                        int var31 = var11 + 2;

                        while(true) {
                           var8 = var5;
                           var18 = var20;
                           var9 = var6;
                           if (var31 > var13) {
                              break;
                           }

                           if (var2.getByte(var31) == 62) {
                              var18 = var20 - 1L;
                              var8 = var5;
                              var9 = var6;
                              break;
                           }

                           ++var31;
                        }
                     } else if (isValidStartCharForXmlElement(var4)) {
                        var18 = var20 + 1L;
                        var9 = true;
                        var8 = var5;
                     } else {
                        label140: {
                           if (var4 == 33) {
                              if (!isCommentBlockStart(var2, var11)) {
                                 var8 = var5;
                                 var18 = var20;
                                 var9 = var6;
                                 if (isCDATABlockStart(var2, var11)) {
                                    var18 = var20 + 1L;
                                    var8 = true;
                                    var9 = var6;
                                 }
                                 break label140;
                              }
                           } else {
                              var8 = var5;
                              var18 = var20;
                              var9 = var6;
                              if (var4 != 63) {
                                 break label140;
                              }
                           }

                           var18 = var20 + 1L;
                           var9 = var6;
                           var8 = var5;
                        }
                     }
                  }

                  var12 = true;
                  var14 = var10;
                  var22 = var18;
                  var15 = var7;
                  var16 = var9;
               } else if (!var5 && var30 == 47) {
                  var12 = var9;
                  var14 = var10;
                  var8 = var5;
                  var22 = var20;
                  var15 = var7;
                  var16 = var6;
                  if (var11 < var17 - 1) {
                     var12 = var9;
                     var14 = var10;
                     var8 = var5;
                     var22 = var20;
                     var15 = var7;
                     var16 = var6;
                     if (var2.getByte(var11 + 1) == 62) {
                        var22 = var20 - 1L;
                        var12 = var9;
                        var14 = var10;
                        var8 = var5;
                        var15 = var7;
                        var16 = var6;
                     }
                  }
               } else {
                  var12 = var9;
                  var14 = var10;
                  var8 = var5;
                  var22 = var20;
                  var15 = var7;
                  var16 = var6;
                  if (var30 == 62) {
                     var13 = var11 + 1;
                     int var28 = var11 - 1;
                     boolean var27 = var5;
                     var18 = var20;
                     if (var28 > -1) {
                        byte var29 = var2.getByte(var28);
                        if (!var5) {
                           label87: {
                              if (var29 != 63) {
                                 var27 = var5;
                                 var18 = var20;
                                 if (var29 != 45) {
                                    break label87;
                                 }

                                 var28 = var11 - 2;
                                 var27 = var5;
                                 var18 = var20;
                                 if (var28 <= -1) {
                                    break label87;
                                 }

                                 var27 = var5;
                                 var18 = var20;
                                 if (var2.getByte(var28) != 45) {
                                    break label87;
                                 }
                              }

                              var18 = var20 - 1L;
                              var27 = var5;
                           }
                        } else {
                           var27 = var5;
                           var18 = var20;
                           if (var29 == 93) {
                              var28 = var11 - 2;
                              var27 = var5;
                              var18 = var20;
                              if (var28 > -1) {
                                 var27 = var5;
                                 var18 = var20;
                                 if (var2.getByte(var28) == 93) {
                                    var18 = var20 - 1L;
                                    var27 = false;
                                 }
                              }
                           }
                        }
                     }

                     var12 = var9;
                     var14 = var10;
                     var8 = var27;
                     var22 = var18;
                     var15 = var13;
                     var16 = var6;
                     if (var6) {
                        var12 = var9;
                        var14 = var10;
                        var8 = var27;
                        var22 = var18;
                        var15 = var13;
                        var16 = var6;
                        if (var18 == 0L) {
                           break;
                        }
                     }
                  }
               }
            }

            ++var11;
            var9 = var12;
            var10 = var14;
            var5 = var8;
            var20 = var22;
            var7 = var15;
            var6 = var16;
         }

         var7 = var2.readerIndex();
         int var26 = var13 - var7;
         if (var18 == 0L && var26 > 0) {
            int var25 = var26;
            if (var7 + var26 >= var17) {
               var25 = var2.readableBytes();
            }

            ByteBuf var24 = extractFrame(var2, var7 + var10, var25 - var10);
            var2.skipBytes(var25);
            var3.add(var24);
         }

      }
   }
}
