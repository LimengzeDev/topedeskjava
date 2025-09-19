package io.netty.handler.codec.base64;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;
import java.util.Objects;

public final class Base64 {
   private static final byte EQUALS_SIGN = 61;
   private static final byte EQUALS_SIGN_ENC = -1;
   private static final int MAX_LINE_LENGTH = 76;
   private static final byte NEW_LINE = 10;
   private static final byte WHITE_SPACE_ENC = -5;

   private Base64() {
   }

   private static byte[] alphabet(Base64Dialect var0) {
      Objects.requireNonNull(var0, "dialect");
      return var0.alphabet;
   }

   private static boolean breakLines(Base64Dialect var0) {
      Objects.requireNonNull(var0, "dialect");
      return var0.breakLinesByDefault;
   }

   private static byte[] decodabet(Base64Dialect var0) {
      Objects.requireNonNull(var0, "dialect");
      return var0.decodabet;
   }

   public static ByteBuf decode(ByteBuf var0) {
      return decode(var0, Base64Dialect.STANDARD);
   }

   public static ByteBuf decode(ByteBuf var0, int var1, int var2) {
      return decode(var0, var1, var2, Base64Dialect.STANDARD);
   }

   public static ByteBuf decode(ByteBuf var0, int var1, int var2, Base64Dialect var3) {
      return decode(var0, var1, var2, var3, var0.alloc());
   }

   public static ByteBuf decode(ByteBuf var0, int var1, int var2, Base64Dialect var3, ByteBufAllocator var4) {
      Objects.requireNonNull(var0, "src");
      Objects.requireNonNull(var3, "dialect");
      return (new Decoder()).decode(var0, var1, var2, var4, var3);
   }

   public static ByteBuf decode(ByteBuf var0, Base64Dialect var1) {
      Objects.requireNonNull(var0, "src");
      ByteBuf var2 = decode(var0, var0.readerIndex(), var0.readableBytes(), var1);
      var0.readerIndex(var0.writerIndex());
      return var2;
   }

   static int decodedBufferSize(int var0) {
      return var0 - (var0 >>> 2);
   }

   public static ByteBuf encode(ByteBuf var0) {
      return encode(var0, Base64Dialect.STANDARD);
   }

   public static ByteBuf encode(ByteBuf var0, int var1, int var2) {
      return encode(var0, var1, var2, Base64Dialect.STANDARD);
   }

   public static ByteBuf encode(ByteBuf var0, int var1, int var2, Base64Dialect var3) {
      return encode(var0, var1, var2, breakLines(var3), var3);
   }

   public static ByteBuf encode(ByteBuf var0, int var1, int var2, boolean var3) {
      return encode(var0, var1, var2, var3, Base64Dialect.STANDARD);
   }

   public static ByteBuf encode(ByteBuf var0, int var1, int var2, boolean var3, Base64Dialect var4) {
      return encode(var0, var1, var2, var3, var4, var0.alloc());
   }

   public static ByteBuf encode(ByteBuf var0, int var1, int var2, boolean var3, Base64Dialect var4, ByteBufAllocator var5) {
      Objects.requireNonNull(var0, "src");
      Objects.requireNonNull(var4, "dialect");
      ByteBuf var12 = var5.buffer(encodedBufferSize(var2, var3)).order(var0.order());
      byte[] var11 = alphabet(var4);
      int var8 = 0;
      int var6 = 0;

      int var7;
      int var9;
      for(var7 = 0; var8 < var2 - 2; var6 = var9 + 4) {
         encode3to4(var0, var8 + var1, 3, var12, var6, var11);
         int var10 = var7 + 4;
         var9 = var6;
         var7 = var10;
         if (var3) {
            var9 = var6;
            var7 = var10;
            if (var10 == 76) {
               var12.setByte(var6 + 4, 10);
               var9 = var6 + 1;
               var7 = 0;
            }
         }

         var8 += 3;
      }

      var7 = var6;
      if (var8 < var2) {
         encode3to4(var0, var8 + var1, var2 - var8, var12, var6, var11);
         var7 = var6 + 4;
      }

      var1 = var7;
      if (var7 > 1) {
         var1 = var7;
         if (var12.getByte(var7 - 1) == 10) {
            var1 = var7 - 1;
         }
      }

      return var12.slice(0, var1);
   }

   public static ByteBuf encode(ByteBuf var0, Base64Dialect var1) {
      return encode(var0, breakLines(var1), var1);
   }

   public static ByteBuf encode(ByteBuf var0, boolean var1) {
      return encode(var0, var1, Base64Dialect.STANDARD);
   }

   public static ByteBuf encode(ByteBuf var0, boolean var1, Base64Dialect var2) {
      Objects.requireNonNull(var0, "src");
      ByteBuf var3 = encode(var0, var0.readerIndex(), var0.readableBytes(), var1, var2);
      var0.readerIndex(var0.writerIndex());
      return var3;
   }

   private static void encode3to4(ByteBuf var0, int var1, int var2, ByteBuf var3, int var4, byte[] var5) {
      ByteOrder var8 = var0.order();
      ByteOrder var9 = ByteOrder.BIG_ENDIAN;
      byte var6 = 0;
      byte var7 = 0;
      if (var8 == var9) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 <= 0) {
                  var1 = var7;
               } else {
                  var1 = toIntBE(var0.getMedium(var1));
               }
            } else {
               var1 = toIntBE(var0.getShort(var1));
            }
         } else {
            var1 = toInt(var0.getByte(var1));
         }

         encode3to4BigEndian(var1, var2, var3, var4, var5);
      } else {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 <= 0) {
                  var1 = var6;
               } else {
                  var1 = toIntLE(var0.getMedium(var1));
               }
            } else {
               var1 = toIntLE(var0.getShort(var1));
            }
         } else {
            var1 = toInt(var0.getByte(var1));
         }

         encode3to4LittleEndian(var1, var2, var3, var4, var5);
      }

   }

   private static void encode3to4BigEndian(int var0, int var1, ByteBuf var2, int var3, byte[] var4) {
      byte var7;
      if (var1 != 1) {
         byte var5;
         if (var1 != 2) {
            if (var1 == 3) {
               var7 = var4[var0 >>> 18];
               byte var6 = var4[var0 >>> 12 & 63];
               var5 = var4[var0 >>> 6 & 63];
               var2.setInt(var3, var4[var0 & 63] | var7 << 24 | var6 << 16 | var5 << 8);
            }
         } else {
            var7 = var4[var0 >>> 18];
            var5 = var4[var0 >>> 12 & 63];
            var2.setInt(var3, var4[var0 >>> 6 & 63] << 8 | var7 << 24 | var5 << 16 | 61);
         }
      } else {
         var7 = var4[var0 >>> 18];
         var2.setInt(var3, var4[var0 >>> 12 & 63] << 16 | var7 << 24 | 15616 | 61);
      }

   }

   private static void encode3to4LittleEndian(int var0, int var1, ByteBuf var2, int var3, byte[] var4) {
      byte var7;
      if (var1 != 1) {
         byte var5;
         if (var1 != 2) {
            if (var1 == 3) {
               var7 = var4[var0 >>> 18];
               var5 = var4[var0 >>> 12 & 63];
               byte var6 = var4[var0 >>> 6 & 63];
               var2.setInt(var3, var4[var0 & 63] << 24 | var7 | var5 << 8 | var6 << 16);
            }
         } else {
            var7 = var4[var0 >>> 18];
            var5 = var4[var0 >>> 12 & 63];
            var2.setInt(var3, var4[var0 >>> 6 & 63] << 16 | var7 | var5 << 8 | 1023410176);
         }
      } else {
         var7 = var4[var0 >>> 18];
         var2.setInt(var3, var4[var0 >>> 12 & 63] << 8 | var7 | 3997696 | 1023410176);
      }

   }

   static int encodedBufferSize(int var0, boolean var1) {
      long var6 = ((long)var0 << 2) / 3L;
      long var4 = 3L + var6 & -4L;
      long var2 = var4;
      if (var1) {
         var2 = var4 + var6 / 76L;
      }

      if (var2 < 2147483647L) {
         var0 = (int)var2;
      } else {
         var0 = Integer.MAX_VALUE;
      }

      return var0;
   }

   private static int toInt(byte var0) {
      return (var0 & 255) << 16;
   }

   private static int toIntBE(int var0) {
      return var0 & 255 | 16711680 & var0 | '\uff00' & var0;
   }

   private static int toIntBE(short var0) {
      return (var0 & 255) << 8 | ('\uff00' & var0) << 8;
   }

   private static int toIntLE(int var0) {
      return (var0 & 16711680) >>> 16 | (var0 & 255) << 16 | '\uff00' & var0;
   }

   private static int toIntLE(short var0) {
      return var0 & '\uff00' | (var0 & 255) << 16;
   }

   private static final class Decoder implements ByteProcessor {
      private final byte[] b4;
      private int b4Posn;
      private byte[] decodabet;
      private ByteBuf dest;
      private int outBuffPosn;
      private byte sbiCrop;
      private byte sbiDecode;

      private Decoder() {
         this.b4 = new byte[4];
      }

      // $FF: synthetic method
      Decoder(Object var1) {
         this();
      }

      private static int decode4to3(byte[] var0, ByteBuf var1, int var2, byte[] var3) {
         int var5 = var0[0];
         byte var7 = var0[1];
         byte var6 = var0[2];
         byte var10;
         byte var11;
         if (var6 == 61) {
            var10 = var3[var5];
            var11 = var3[var7];
            var1.setByte(var2, (var10 & 255) << 2 | (var11 & 255) >>> 4);
            return 1;
         } else {
            int var4 = var0[3];
            if (var4 == 61) {
               var10 = var3[var7];

               label27: {
                  label26: {
                     try {
                        if (var1.order() == ByteOrder.BIG_ENDIAN) {
                           break label26;
                        }
                     } catch (IndexOutOfBoundsException var8) {
                        throw new IllegalArgumentException("not encoded in Base64");
                     }

                     var11 = var3[var5];
                     var6 = var3[var6];
                     var4 = ((var10 & 15) << 4 | (var6 & 252) >>> 2) << 8 | (var11 & 63) << 2 | (var10 & 240) >> 4;
                     break label27;
                  }

                  var4 = (var10 & 15) << 4 | ((var3[var5] & 63) << 2 | (var10 & 240) >> 4) << 8 | (var3[var6] & 252) >>> 2;
               }

               var1.setShort(var2, var4);
               return 2;
            } else {
               label37: {
                  label36: {
                     try {
                        if (var1.order() == ByteOrder.BIG_ENDIAN) {
                           break label36;
                        }
                     } catch (IndexOutOfBoundsException var9) {
                        throw new IllegalArgumentException("not encoded in Base64");
                     }

                     var7 = var3[var7];
                     var6 = var3[var6];
                     var5 = (var3[var5] & 63) << 2 | (var7 & 15) << 12 | (var7 & 240) >>> 4 | (var6 & 3) << 22 | (var6 & 252) << 6;
                     var4 = var3[var4];
                     var4 = (var4 & 255) << 16;
                     break label37;
                  }

                  var5 = (var3[var5] & 63) << 18 | (var3[var7] & 255) << 12 | (var3[var6] & 255) << 6;
                  var4 = var3[var4] & 255;
               }

               var1.setMedium(var2, var4 | var5);
               return 3;
            }
         }
      }

      ByteBuf decode(ByteBuf var1, int var2, int var3, ByteBufAllocator var4, Base64Dialect var5) {
         this.dest = var4.buffer(Base64.decodedBufferSize(var3)).order(var1.order());
         this.decodabet = Base64.decodabet(var5);

         try {
            var1.forEachByte(var2, var3, this);
            var1 = this.dest.slice(0, this.outBuffPosn);
            return var1;
         } catch (Throwable var7) {
            this.dest.release();
            PlatformDependent.throwException(var7);
            return null;
         }
      }

      public boolean process(byte var1) throws Exception {
         byte var3 = (byte)(var1 & 127);
         this.sbiCrop = var3;
         byte[] var5 = this.decodabet;
         byte var2 = var5[var3];
         this.sbiDecode = var2;
         if (var2 >= -5) {
            if (var2 >= -1) {
               byte[] var6 = this.b4;
               int var4 = this.b4Posn;
               var1 = var4 + 1;
               this.b4Posn = var1;
               var6[var4] = var3;
               if (var1 > 3) {
                  var1 = this.outBuffPosn;
                  this.outBuffPosn = var1 + decode4to3(var6, this.dest, var1, var5);
                  this.b4Posn = 0;
                  if (this.sbiCrop == 61) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("invalid bad Base64 input character: ");
            var7.append((short)(var1 & 255));
            var7.append(" (decimal)");
            throw new IllegalArgumentException(var7.toString());
         }
      }
   }
}
