package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;

public final class Snappy {
   private static final int COPY_1_BYTE_OFFSET = 1;
   private static final int COPY_2_BYTE_OFFSET = 2;
   private static final int COPY_4_BYTE_OFFSET = 3;
   private static final int LITERAL = 0;
   private static final int MAX_HT_SIZE = 16384;
   private static final int MIN_COMPRESSIBLE_BYTES = 15;
   private static final int NOT_ENOUGH_INPUT = -1;
   private static final int PREAMBLE_NOT_FULL = -1;
   private State state;
   private byte tag;
   private int written;

   public Snappy() {
      this.state = Snappy.State.READY;
   }

   private static int bitsToEncode(int var0) {
      var0 = Integer.highestOneBit(var0);
      int var1 = 0;

      while(true) {
         var0 >>= 1;
         if (var0 == 0) {
            return var1;
         }

         ++var1;
      }
   }

   static int calculateChecksum(ByteBuf var0) {
      return calculateChecksum(var0, var0.readerIndex(), var0.readableBytes());
   }

   static int calculateChecksum(ByteBuf var0, int var1, int var2) {
      Crc32c var3 = new Crc32c();

      try {
         var3.update(var0, var1, var2);
         var1 = maskChecksum((int)var3.getValue());
      } finally {
         var3.reset();
      }

      return var1;
   }

   private static int decodeCopyWith1ByteOffset(byte var0, ByteBuf var1, ByteBuf var2, int var3) {
      if (!var1.isReadable()) {
         return -1;
      } else {
         int var5 = var2.writerIndex();
         int var4 = ((var0 & 28) >> 2) + 4;
         int var6 = (var0 & 224) << 8 >> 5 | var1.readUnsignedByte();
         validateOffset(var6, var3);
         var2.markReaderIndex();
         if (var6 < var4) {
            for(var0 = var4 / var6; var0 > 0; --var0) {
               var2.readerIndex(var5 - var6);
               var2.readBytes(var2, var6);
            }

            var0 = var4 % var6;
            if (var0 != 0) {
               var2.readerIndex(var5 - var6);
               var2.readBytes(var2, var0);
            }
         } else {
            var2.readerIndex(var5 - var6);
            var2.readBytes(var2, var4);
         }

         var2.resetReaderIndex();
         return var4;
      }
   }

   private static int decodeCopyWith2ByteOffset(byte var0, ByteBuf var1, ByteBuf var2, int var3) {
      if (var1.readableBytes() < 2) {
         return -1;
      } else {
         int var4 = var2.writerIndex();
         int var5 = (var0 >> 2 & 63) + 1;
         int var6 = var1.readUnsignedShortLE();
         validateOffset(var6, var3);
         var2.markReaderIndex();
         if (var6 < var5) {
            for(var0 = var5 / var6; var0 > 0; --var0) {
               var2.readerIndex(var4 - var6);
               var2.readBytes(var2, var6);
            }

            var0 = var5 % var6;
            if (var0 != 0) {
               var2.readerIndex(var4 - var6);
               var2.readBytes(var2, var0);
            }
         } else {
            var2.readerIndex(var4 - var6);
            var2.readBytes(var2, var5);
         }

         var2.resetReaderIndex();
         return var5;
      }
   }

   private static int decodeCopyWith4ByteOffset(byte var0, ByteBuf var1, ByteBuf var2, int var3) {
      if (var1.readableBytes() < 4) {
         return -1;
      } else {
         int var4 = var2.writerIndex();
         int var5 = (var0 >> 2 & 63) + 1;
         int var6 = var1.readIntLE();
         validateOffset(var6, var3);
         var2.markReaderIndex();
         if (var6 < var5) {
            for(var0 = var5 / var6; var0 > 0; --var0) {
               var2.readerIndex(var4 - var6);
               var2.readBytes(var2, var6);
            }

            var0 = var5 % var6;
            if (var0 != 0) {
               var2.readerIndex(var4 - var6);
               var2.readBytes(var2, var0);
            }
         } else {
            var2.readerIndex(var4 - var6);
            var2.readBytes(var2, var5);
         }

         var2.resetReaderIndex();
         return var5;
      }
   }

   static int decodeLiteral(byte var0, ByteBuf var1, ByteBuf var2) {
      var1.markReaderIndex();
      var0 = var0 >> 2 & 63;
      switch (var0) {
         case 60:
            if (!var1.isReadable()) {
               return -1;
            }

            var0 = var1.readUnsignedByte();
            break;
         case 61:
            if (var1.readableBytes() < 2) {
               return -1;
            }

            var0 = var1.readUnsignedShortLE();
            break;
         case 62:
            if (var1.readableBytes() < 3) {
               return -1;
            }

            var0 = var1.readUnsignedMediumLE();
            break;
         case 63:
            if (var1.readableBytes() < 4) {
               return -1;
            }

            var0 = var1.readIntLE();
      }

      ++var0;
      if (var1.readableBytes() < var0) {
         var1.resetReaderIndex();
         return -1;
      } else {
         var2.writeBytes(var1, var0);
         return var0;
      }
   }

   private static void encodeCopy(ByteBuf var0, int var1, int var2) {
      while(var2 >= 68) {
         encodeCopyWithOffset(var0, var1, 64);
         var2 -= 64;
      }

      int var3 = var2;
      if (var2 > 64) {
         encodeCopyWithOffset(var0, var1, 60);
         var3 = var2 - 60;
      }

      encodeCopyWithOffset(var0, var1, var3);
   }

   private static void encodeCopyWithOffset(ByteBuf var0, int var1, int var2) {
      if (var2 < 12 && var1 < 2048) {
         var0.writeByte(var2 - 4 << 2 | 1 | var1 >> 8 << 5);
         var0.writeByte(var1 & 255);
      } else {
         var0.writeByte(var2 - 1 << 2 | 2);
         var0.writeByte(var1 & 255);
         var0.writeByte(var1 >> 8 & 255);
      }

   }

   static void encodeLiteral(ByteBuf var0, ByteBuf var1, int var2) {
      if (var2 < 61) {
         var1.writeByte(var2 - 1 << 2);
      } else {
         int var4 = var2 - 1;
         int var5 = bitsToEncode(var4) / 8 + 1;
         var1.writeByte(var5 + 59 << 2);

         for(int var3 = 0; var3 < var5; ++var3) {
            var1.writeByte(var4 >> var3 * 8 & 255);
         }
      }

      var1.writeBytes(var0, var2);
   }

   private static int findMatchingLength(ByteBuf var0, int var1, int var2, int var3) {
      int var4 = 0;

      int var5;
      int var6;
      while(true) {
         var5 = var4;
         var6 = var2;
         if (var2 > var3 - 4) {
            break;
         }

         var5 = var4;
         var6 = var2;
         if (var0.getInt(var2) != var0.getInt(var1 + var4)) {
            break;
         }

         var2 += 4;
         var4 += 4;
      }

      while(var6 < var3 && var0.getByte(var1 + var5) == var0.getByte(var6)) {
         ++var6;
         ++var5;
      }

      return var5;
   }

   private static short[] getHashTable(int var0) {
      int var1;
      for(var1 = 256; var1 < 16384 && var1 < var0; var1 <<= 1) {
      }

      return new short[var1];
   }

   private static int hash(ByteBuf var0, int var1, int var2) {
      return var0.getInt(var1) * 506832829 >>> var2;
   }

   static int maskChecksum(int var0) {
      return (var0 << 17 | var0 >> 15) - 1568478504;
   }

   private static int readPreamble(ByteBuf var0) {
      int var2 = 0;

      int var3;
      for(int var1 = 0; var0.isReadable(); var1 = var3) {
         short var4 = var0.readUnsignedByte();
         var3 = var1 + 1;
         var2 |= (var4 & 127) << var1 * 7;
         if ((var4 & 128) == 0) {
            return var2;
         }

         if (var3 >= 4) {
            throw new DecompressionException("Preamble is greater than 4 bytes");
         }
      }

      return 0;
   }

   static void validateChecksum(int var0, ByteBuf var1) {
      validateChecksum(var0, var1, var1.readerIndex(), var1.readableBytes());
   }

   static void validateChecksum(int var0, ByteBuf var1, int var2, int var3) {
      var2 = calculateChecksum(var1, var2, var3);
      if (var2 != var0) {
         StringBuilder var4 = new StringBuilder();
         var4.append("mismatching checksum: ");
         var4.append(Integer.toHexString(var2));
         var4.append(" (expected: ");
         var4.append(Integer.toHexString(var0));
         var4.append(')');
         throw new DecompressionException(var4.toString());
      }
   }

   private static void validateOffset(int var0, int var1) {
      if (var0 != 0) {
         if (var0 >= 0) {
            if (var0 > var1) {
               throw new DecompressionException("Offset exceeds size of chunk");
            }
         } else {
            throw new DecompressionException("Offset is greater than maximum value supported by this implementation");
         }
      } else {
         throw new DecompressionException("Offset is less than minimum permissible value");
      }
   }

   public void decode(ByteBuf var1, ByteBuf var2) {
      while(var1.isReadable()) {
         byte var3;
         int var4;
         label83: {
            var4 = null.$SwitchMap$io$netty$handler$codec$compression$Snappy$State[this.state.ordinal()];
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     if (var4 != 4) {
                        if (var4 != 5) {
                           continue;
                        }

                        var3 = this.tag;
                        var4 = var3 & 3;
                        if (var4 != 1) {
                           if (var4 != 2) {
                              if (var4 != 3) {
                                 continue;
                              }

                              var4 = decodeCopyWith4ByteOffset(var3, var1, var2, this.written);
                              if (var4 != -1) {
                                 this.state = Snappy.State.READING_TAG;
                                 this.written += var4;
                                 continue;
                              }

                              return;
                           }

                           var4 = decodeCopyWith2ByteOffset(var3, var1, var2, this.written);
                           if (var4 != -1) {
                              this.state = Snappy.State.READING_TAG;
                              this.written += var4;
                              continue;
                           }

                           return;
                        }

                        var4 = decodeCopyWith1ByteOffset(var3, var1, var2, this.written);
                        if (var4 != -1) {
                           this.state = Snappy.State.READING_TAG;
                           this.written += var4;
                           continue;
                        }

                        return;
                     }

                     var4 = decodeLiteral(this.tag, var1, var2);
                     if (var4 != -1) {
                        this.state = Snappy.State.READING_TAG;
                        this.written += var4;
                        continue;
                     }

                     return;
                  }
                  break label83;
               }
            } else {
               this.state = Snappy.State.READING_PREAMBLE;
            }

            var4 = readPreamble(var1);
            if (var4 == -1) {
               return;
            }

            if (var4 == 0) {
               this.state = Snappy.State.READY;
               return;
            }

            var2.ensureWritable(var4);
            this.state = Snappy.State.READING_TAG;
         }

         if (!var1.isReadable()) {
            return;
         }

         var3 = var1.readByte();
         this.tag = var3;
         var4 = var3 & 3;
         if (var4 != 0) {
            if (var4 == 1 || var4 == 2 || var4 == 3) {
               this.state = Snappy.State.READING_COPY;
            }
         } else {
            this.state = Snappy.State.READING_LITERAL;
         }
      }

   }

   public void encode(ByteBuf var1, ByteBuf var2, int var3) {
      int var4 = 0;

      while(true) {
         int var5 = var3 >>> var4 * 7;
         if ((var5 & -128) == 0) {
            var2.writeByte(var5);
            int var7 = var1.readerIndex();
            short[] var14 = getHashTable(var3);
            int var12 = Integer.numberOfLeadingZeros(var14.length) + 1;
            var4 = var7;
            if (var3 - var7 >= 15) {
               var5 = var7 + 1;
               int var6 = hash(var1, var5, var12);
               var4 = var7;

               label42:
               while(true) {
                  int var8 = 32;

                  while(true) {
                     int var11 = (var8 >> 5) + var5;
                     int var13 = var3 - 4;
                     if (var11 > var13) {
                        break label42;
                     }

                     int var9 = hash(var1, var11, var12);
                     int var10 = var14[var6] + var7;
                     var14[var6] = (short)(var5 - var7);
                     if (var1.getInt(var5) == var1.getInt(var10)) {
                        encodeLiteral(var1, var2, var5 - var4);
                        var6 = var10;

                        while(true) {
                           var8 = findMatchingLength(var1, var6 + 4, var5 + 4, var3) + 4;
                           var4 = var5 + var8;
                           encodeCopy(var2, var5 - var6, var8);
                           var1.readerIndex(var1.readerIndex() + var8);
                           var5 = var4 - 1;
                           if (var4 >= var13) {
                              break label42;
                           }

                           var6 = hash(var1, var5, var12);
                           var8 = var4 - var7;
                           var14[var6] = (short)(var8 - 1);
                           var9 = var5 + 1;
                           var10 = hash(var1, var9, var12);
                           var6 = var7 + var14[var10];
                           var14[var10] = (short)var8;
                           if (var1.getInt(var9) != var1.getInt(var6)) {
                              var6 = hash(var1, var5 + 2, var12);
                              var5 = var4 + 1;
                              continue label42;
                           }

                           var5 = var4;
                        }
                     }

                     var5 = var11;
                     ++var8;
                     var6 = var9;
                  }
               }
            }

            if (var4 < var3) {
               encodeLiteral(var1, var2, var3 - var4);
            }

            return;
         }

         var2.writeByte(var5 & 127 | 128);
         ++var4;
      }
   }

   public void reset() {
      this.state = Snappy.State.READY;
      this.tag = 0;
      this.written = 0;
   }

   private static enum State {
      private static final State[] $VALUES;
      READING_COPY,
      READING_LITERAL,
      READING_PREAMBLE,
      READING_TAG,
      READY;

      static {
         State var0 = new State("READY", 0);
         READY = var0;
         State var1 = new State("READING_PREAMBLE", 1);
         READING_PREAMBLE = var1;
         State var4 = new State("READING_TAG", 2);
         READING_TAG = var4;
         State var2 = new State("READING_LITERAL", 3);
         READING_LITERAL = var2;
         State var3 = new State("READING_COPY", 4);
         READING_COPY = var3;
         $VALUES = new State[]{var0, var1, var4, var2, var3};
      }
   }
}
