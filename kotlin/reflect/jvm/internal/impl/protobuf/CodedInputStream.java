package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

public final class CodedInputStream {
   private final byte[] buffer;
   private final boolean bufferIsImmutable;
   private int bufferPos;
   private int bufferSize;
   private int bufferSizeAfterLimit;
   private int currentLimit = Integer.MAX_VALUE;
   private boolean enableAliasing = false;
   private final InputStream input;
   private int lastTag;
   private int recursionDepth;
   private int recursionLimit = 64;
   private RefillCallback refillCallback = null;
   private int sizeLimit = 67108864;
   private int totalBytesRetired;

   private CodedInputStream(InputStream var1) {
      this.buffer = new byte[4096];
      this.bufferSize = 0;
      this.bufferPos = 0;
      this.totalBytesRetired = 0;
      this.input = var1;
      this.bufferIsImmutable = false;
   }

   private CodedInputStream(LiteralByteString var1) {
      this.buffer = var1.bytes;
      int var2 = var1.getOffsetIntoBytes();
      this.bufferPos = var2;
      this.bufferSize = var2 + var1.size();
      this.totalBytesRetired = -this.bufferPos;
      this.input = null;
      this.bufferIsImmutable = true;
   }

   public static int decodeZigZag32(int var0) {
      return -(var0 & 1) ^ var0 >>> 1;
   }

   public static long decodeZigZag64(long var0) {
      return -(var0 & 1L) ^ var0 >>> 1;
   }

   private void ensureAvailable(int var1) throws IOException {
      if (this.bufferSize - this.bufferPos < var1) {
         this.refillBuffer(var1);
      }

   }

   public static CodedInputStream newInstance(InputStream var0) {
      return new CodedInputStream(var0);
   }

   static CodedInputStream newInstance(LiteralByteString var0) {
      CodedInputStream var1 = new CodedInputStream(var0);

      try {
         var1.pushLimit(var0.size());
         return var1;
      } catch (InvalidProtocolBufferException var2) {
         throw new IllegalArgumentException(var2);
      }
   }

   private byte[] readRawBytesSlowPath(int var1) throws IOException {
      if (var1 <= 0) {
         if (var1 == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
         } else {
            throw InvalidProtocolBufferException.negativeSize();
         }
      } else {
         int var2 = this.totalBytesRetired;
         int var6 = this.bufferPos;
         int var3 = this.currentLimit;
         if (var2 + var6 + var1 > var3) {
            this.skipRawBytes(var3 - var2 - var6);
            throw InvalidProtocolBufferException.truncatedMessage();
         } else {
            byte[] var11;
            if (var1 < 4096) {
               var11 = new byte[var1];
               var2 = this.bufferSize - var6;
               System.arraycopy(this.buffer, var6, var11, 0, var2);
               this.bufferPos = this.bufferSize;
               var1 -= var2;
               this.ensureAvailable(var1);
               System.arraycopy(this.buffer, 0, var11, var2, var1);
               this.bufferPos = var1;
               return var11;
            } else {
               var3 = this.bufferSize;
               this.totalBytesRetired = var2 + var3;
               this.bufferPos = 0;
               this.bufferSize = 0;
               int var5 = var3 - var6;
               var2 = var1 - var5;
               ArrayList var8 = new ArrayList();

               while(var2 > 0) {
                  int var7 = Math.min(var2, 4096);
                  byte[] var10 = new byte[var7];

                  int var4;
                  for(var3 = 0; var3 < var7; var3 += var4) {
                     InputStream var9 = this.input;
                     if (var9 == null) {
                        var4 = -1;
                     } else {
                        var4 = var9.read(var10, var3, var7 - var3);
                     }

                     if (var4 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                     }

                     this.totalBytesRetired += var4;
                  }

                  var2 -= var7;
                  var8.add(var10);
               }

               byte[] var12 = new byte[var1];
               System.arraycopy(this.buffer, var6, var12, 0, var5);
               Iterator var13 = var8.iterator();

               for(var1 = var5; var13.hasNext(); var1 += var11.length) {
                  var11 = (byte[])var13.next();
                  System.arraycopy(var11, 0, var12, var1, var11.length);
               }

               return var12;
            }
         }
      }
   }

   public static int readRawVarint32(int var0, InputStream var1) throws IOException {
      if ((var0 & 128) == 0) {
         return var0;
      } else {
         int var2 = var0 & 127;
         var0 = 7;

         while(true) {
            int var3 = var0;
            if (var0 >= 32) {
               while(var3 < 64) {
                  var0 = var1.read();
                  if (var0 == -1) {
                     throw InvalidProtocolBufferException.truncatedMessage();
                  }

                  if ((var0 & 128) == 0) {
                     return var2;
                  }

                  var3 += 7;
               }

               throw InvalidProtocolBufferException.malformedVarint();
            }

            var3 = var1.read();
            if (var3 == -1) {
               throw InvalidProtocolBufferException.truncatedMessage();
            }

            var2 |= (var3 & 127) << var0;
            if ((var3 & 128) == 0) {
               return var2;
            }

            var0 += 7;
         }
      }
   }

   private void recomputeBufferSizeAfterLimit() {
      int var1 = this.bufferSize + this.bufferSizeAfterLimit;
      this.bufferSize = var1;
      int var2 = this.totalBytesRetired + var1;
      int var3 = this.currentLimit;
      if (var2 > var3) {
         var2 -= var3;
         this.bufferSizeAfterLimit = var2;
         this.bufferSize = var1 - var2;
      } else {
         this.bufferSizeAfterLimit = 0;
      }

   }

   private void refillBuffer(int var1) throws IOException {
      if (!this.tryRefillBuffer(var1)) {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   private void skipRawBytesSlowPath(int var1) throws IOException {
      if (var1 < 0) {
         throw InvalidProtocolBufferException.negativeSize();
      } else {
         int var4 = this.totalBytesRetired;
         int var2 = this.bufferPos;
         int var3 = this.currentLimit;
         if (var4 + var2 + var1 > var3) {
            this.skipRawBytes(var3 - var4 - var2);
            throw InvalidProtocolBufferException.truncatedMessage();
         } else {
            var3 = this.bufferSize;
            var2 = var3 - var2;
            this.bufferPos = var3;
            this.refillBuffer(1);

            while(true) {
               var4 = var1 - var2;
               var3 = this.bufferSize;
               if (var4 <= var3) {
                  this.bufferPos = var4;
                  return;
               }

               var2 += var3;
               this.bufferPos = var3;
               this.refillBuffer(1);
            }
         }
      }
   }

   private boolean tryRefillBuffer(int var1) throws IOException {
      int var2 = this.bufferPos;
      StringBuilder var9;
      if (var2 + var1 <= this.bufferSize) {
         var9 = new StringBuilder(77);
         var9.append("refillBuffer() called when ");
         var9.append(var1);
         var9.append(" bytes were already available in buffer");
         throw new IllegalStateException(var9.toString());
      } else if (this.totalBytesRetired + var2 + var1 > this.currentLimit) {
         return false;
      } else {
         RefillCallback var5 = this.refillCallback;
         if (var5 != null) {
            var5.onRefill();
         }

         if (this.input != null) {
            var2 = this.bufferPos;
            if (var2 > 0) {
               int var3 = this.bufferSize;
               if (var3 > var2) {
                  byte[] var7 = this.buffer;
                  System.arraycopy(var7, var2, var7, 0, var3 - var2);
               }

               this.totalBytesRetired += var2;
               this.bufferSize -= var2;
               this.bufferPos = 0;
            }

            InputStream var8 = this.input;
            byte[] var6 = this.buffer;
            var2 = this.bufferSize;
            var2 = var8.read(var6, var2, var6.length - var2);
            if (var2 == 0 || var2 < -1 || var2 > this.buffer.length) {
               var9 = new StringBuilder(102);
               var9.append("InputStream#read(byte[]) returned invalid result: ");
               var9.append(var2);
               var9.append("\nThe InputStream implementation is buggy.");
               throw new IllegalStateException(var9.toString());
            }

            if (var2 > 0) {
               this.bufferSize += var2;
               if (this.totalBytesRetired + var1 - this.sizeLimit <= 0) {
                  this.recomputeBufferSizeAfterLimit();
                  boolean var4;
                  if (this.bufferSize >= var1) {
                     var4 = true;
                  } else {
                     var4 = this.tryRefillBuffer(var1);
                  }

                  return var4;
               }

               throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
         }

         return false;
      }
   }

   public void checkLastTagWas(int var1) throws InvalidProtocolBufferException {
      if (this.lastTag != var1) {
         throw InvalidProtocolBufferException.invalidEndTag();
      }
   }

   public int getBytesUntilLimit() {
      int var1 = this.currentLimit;
      return var1 == Integer.MAX_VALUE ? -1 : var1 - (this.totalBytesRetired + this.bufferPos);
   }

   public boolean isAtEnd() throws IOException {
      int var2 = this.bufferPos;
      int var1 = this.bufferSize;
      boolean var3 = true;
      if (var2 != var1 || this.tryRefillBuffer(1)) {
         var3 = false;
      }

      return var3;
   }

   public void popLimit(int var1) {
      this.currentLimit = var1;
      this.recomputeBufferSizeAfterLimit();
   }

   public int pushLimit(int var1) throws InvalidProtocolBufferException {
      if (var1 >= 0) {
         int var2 = var1 + this.totalBytesRetired + this.bufferPos;
         var1 = this.currentLimit;
         if (var2 <= var1) {
            this.currentLimit = var2;
            this.recomputeBufferSizeAfterLimit();
            return var1;
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      } else {
         throw InvalidProtocolBufferException.negativeSize();
      }
   }

   public boolean readBool() throws IOException {
      boolean var1;
      if (this.readRawVarint64() != 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public ByteString readBytes() throws IOException {
      int var3 = this.readRawVarint32();
      int var1 = this.bufferSize;
      int var2 = this.bufferPos;
      if (var3 <= var1 - var2 && var3 > 0) {
         Object var4;
         if (this.bufferIsImmutable && this.enableAliasing) {
            var4 = new BoundedByteString(this.buffer, this.bufferPos, var3);
         } else {
            var4 = ByteString.copyFrom(this.buffer, var2, var3);
         }

         this.bufferPos += var3;
         return (ByteString)var4;
      } else {
         return (ByteString)(var3 == 0 ? ByteString.EMPTY : new LiteralByteString(this.readRawBytesSlowPath(var3)));
      }
   }

   public double readDouble() throws IOException {
      return Double.longBitsToDouble(this.readRawLittleEndian64());
   }

   public int readEnum() throws IOException {
      return this.readRawVarint32();
   }

   public int readFixed32() throws IOException {
      return this.readRawLittleEndian32();
   }

   public long readFixed64() throws IOException {
      return this.readRawLittleEndian64();
   }

   public float readFloat() throws IOException {
      return Float.intBitsToFloat(this.readRawLittleEndian32());
   }

   public void readGroup(int var1, MessageLite.Builder var2, ExtensionRegistryLite var3) throws IOException {
      int var4 = this.recursionDepth;
      if (var4 < this.recursionLimit) {
         this.recursionDepth = var4 + 1;
         var2.mergeFrom(this, var3);
         this.checkLastTagWas(WireFormat.makeTag(var1, 4));
         --this.recursionDepth;
      } else {
         throw InvalidProtocolBufferException.recursionLimitExceeded();
      }
   }

   public int readInt32() throws IOException {
      return this.readRawVarint32();
   }

   public long readInt64() throws IOException {
      return this.readRawVarint64();
   }

   public <T extends MessageLite> T readMessage(Parser<T> var1, ExtensionRegistryLite var2) throws IOException {
      int var3 = this.readRawVarint32();
      if (this.recursionDepth < this.recursionLimit) {
         var3 = this.pushLimit(var3);
         ++this.recursionDepth;
         MessageLite var4 = (MessageLite)var1.parsePartialFrom(this, var2);
         this.checkLastTagWas(0);
         --this.recursionDepth;
         this.popLimit(var3);
         return var4;
      } else {
         throw InvalidProtocolBufferException.recursionLimitExceeded();
      }
   }

   public void readMessage(MessageLite.Builder var1, ExtensionRegistryLite var2) throws IOException {
      int var3 = this.readRawVarint32();
      if (this.recursionDepth < this.recursionLimit) {
         var3 = this.pushLimit(var3);
         ++this.recursionDepth;
         var1.mergeFrom(this, var2);
         this.checkLastTagWas(0);
         --this.recursionDepth;
         this.popLimit(var3);
      } else {
         throw InvalidProtocolBufferException.recursionLimitExceeded();
      }
   }

   public byte readRawByte() throws IOException {
      if (this.bufferPos == this.bufferSize) {
         this.refillBuffer(1);
      }

      byte[] var2 = this.buffer;
      int var1 = this.bufferPos++;
      return var2[var1];
   }

   public int readRawLittleEndian32() throws IOException {
      int var2 = this.bufferPos;
      int var1 = var2;
      if (this.bufferSize - var2 < 4) {
         this.refillBuffer(4);
         var1 = this.bufferPos;
      }

      byte[] var5 = this.buffer;
      this.bufferPos = var1 + 4;
      byte var3 = var5[var1];
      byte var6 = var5[var1 + 1];
      byte var4 = var5[var1 + 2];
      return (var5[var1 + 3] & 255) << 24 | var3 & 255 | (var6 & 255) << 8 | (var4 & 255) << 16;
   }

   public long readRawLittleEndian64() throws IOException {
      int var2 = this.bufferPos;
      int var1 = var2;
      if (this.bufferSize - var2 < 8) {
         this.refillBuffer(8);
         var1 = this.bufferPos;
      }

      byte[] var17 = this.buffer;
      this.bufferPos = var1 + 8;
      long var3 = (long)var17[var1];
      long var11 = (long)var17[var1 + 1];
      long var7 = (long)var17[var1 + 2];
      long var5 = (long)var17[var1 + 3];
      long var9 = (long)var17[var1 + 4];
      long var13 = (long)var17[var1 + 5];
      long var15 = (long)var17[var1 + 6];
      return ((long)var17[var1 + 7] & 255L) << 56 | var3 & 255L | (var11 & 255L) << 8 | (var7 & 255L) << 16 | (var5 & 255L) << 24 | (var9 & 255L) << 32 | (var13 & 255L) << 40 | (var15 & 255L) << 48;
   }

   public int readRawVarint32() throws IOException {
      int var3 = this.bufferPos;
      int var2 = this.bufferSize;
      if (var2 != var3) {
         byte[] var10 = this.buffer;
         int var1 = var3 + 1;
         byte var11 = var10[var3];
         if (var11 >= 0) {
            this.bufferPos = var1;
            return var11;
         }

         if (var2 - var1 >= 9) {
            label44: {
               var2 = var1 + 1;
               var3 = var11 ^ var10[var1] << 7;
               long var6 = (long)var3;
               long var8;
               if (var6 < 0L) {
                  var8 = -128L;
                  var1 = var2;
               } else {
                  var1 = var2 + 1;
                  var3 ^= var10[var2] << 14;
                  var6 = (long)var3;
                  if (var6 >= 0L) {
                     var2 = (int)(16256L ^ var6);
                     break label44;
                  }

                  var2 = var1 + 1;
                  var1 = var3 ^ var10[var1] << 21;
                  var6 = (long)var1;
                  if (var6 >= 0L) {
                     int var4 = var2 + 1;
                     int var5 = var10[var2];
                     var3 = (int)((long)(var1 ^ var5 << 28) ^ 266354560L);
                     var2 = var3;
                     var1 = var4;
                     if (var5 < 0) {
                        var5 = var4 + 1;
                        var2 = var3;
                        var1 = var5;
                        if (var10[var4] < 0) {
                           var4 = var5 + 1;
                           var2 = var3;
                           var1 = var4;
                           if (var10[var5] < 0) {
                              var5 = var4 + 1;
                              var2 = var3;
                              var1 = var5;
                              if (var10[var4] < 0) {
                                 var4 = var5 + 1;
                                 var2 = var3;
                                 var1 = var4;
                                 if (var10[var5] < 0) {
                                    var1 = var4 + 1;
                                    var2 = var3;
                                    if (var10[var4] < 0) {
                                       return (int)this.readRawVarint64SlowPath();
                                    }
                                 }
                              }
                           }
                        }
                     }
                     break label44;
                  }

                  var8 = -2080896L;
                  var1 = var2;
               }

               var2 = (int)(var6 ^ var8);
            }

            this.bufferPos = var1;
            return var2;
         }
      }

      return (int)this.readRawVarint64SlowPath();
   }

   public long readRawVarint64() throws IOException {
      int var3 = this.bufferPos;
      int var1 = this.bufferSize;
      if (var1 != var3) {
         byte[] var8 = this.buffer;
         int var2 = var3 + 1;
         byte var9 = var8[var3];
         if (var9 >= 0) {
            this.bufferPos = var2;
            return (long)var9;
         }

         if (var1 - var2 >= 9) {
            long var4;
            label65: {
               var1 = var2 + 1;
               var4 = (long)(var9 ^ var8[var2] << 7);
               long var6;
               if (var4 < 0L) {
                  var6 = -128L;
               } else {
                  label63: {
                     var2 = var1 + 1;
                     var6 = var4 ^ (long)(var8[var1] << 14);
                     if (var6 >= 0L) {
                        var4 = 16256L;
                        var1 = var2;
                     } else {
                        var1 = var2 + 1;
                        var4 = var6 ^ (long)(var8[var2] << 21);
                        if (var4 < 0L) {
                           var6 = -2080896L;
                           break label63;
                        }

                        var3 = var1 + 1;
                        var6 = var4 ^ (long)var8[var1] << 28;
                        if (var6 >= 0L) {
                           var4 = 266354560L;
                           var1 = var3;
                        } else {
                           var2 = var3 + 1;
                           var4 = var6 ^ (long)var8[var3] << 35;
                           if (var4 < 0L) {
                              var6 = -34093383808L;
                              var1 = var2;
                              break label63;
                           }

                           var1 = var2 + 1;
                           var6 = var4 ^ (long)var8[var2] << 42;
                           if (var6 < 0L) {
                              var3 = var1 + 1;
                              var4 = var6 ^ (long)var8[var1] << 49;
                              if (var4 >= 0L) {
                                 var2 = var3 + 1;
                                 var4 = var4 ^ (long)var8[var3] << 56 ^ 71499008037633920L;
                                 if (var4 < 0L) {
                                    var1 = var2 + 1;
                                    if ((long)var8[var2] < 0L) {
                                       return this.readRawVarint64SlowPath();
                                    }
                                 } else {
                                    var1 = var2;
                                 }
                                 break label65;
                              }

                              var6 = -558586000294016L;
                              var1 = var3;
                              break label63;
                           }

                           var4 = 4363953127296L;
                        }
                     }

                     var4 ^= var6;
                     break label65;
                  }
               }

               var4 ^= var6;
            }

            this.bufferPos = var1;
            return var4;
         }
      }

      return this.readRawVarint64SlowPath();
   }

   long readRawVarint64SlowPath() throws IOException {
      long var3 = 0L;

      for(int var1 = 0; var1 < 64; var1 += 7) {
         byte var2 = this.readRawByte();
         var3 |= (long)(var2 & 127) << var1;
         if ((var2 & 128) == 0) {
            return var3;
         }
      }

      throw InvalidProtocolBufferException.malformedVarint();
   }

   public int readSFixed32() throws IOException {
      return this.readRawLittleEndian32();
   }

   public long readSFixed64() throws IOException {
      return this.readRawLittleEndian64();
   }

   public int readSInt32() throws IOException {
      return decodeZigZag32(this.readRawVarint32());
   }

   public long readSInt64() throws IOException {
      return decodeZigZag64(this.readRawVarint64());
   }

   public String readString() throws IOException {
      int var2 = this.readRawVarint32();
      int var1 = this.bufferSize;
      int var3 = this.bufferPos;
      if (var2 <= var1 - var3 && var2 > 0) {
         String var4 = new String(this.buffer, var3, var2, "UTF-8");
         this.bufferPos += var2;
         return var4;
      } else {
         return var2 == 0 ? "" : new String(this.readRawBytesSlowPath(var2), "UTF-8");
      }
   }

   public String readStringRequireUtf8() throws IOException {
      int var2 = this.readRawVarint32();
      int var1 = this.bufferPos;
      byte[] var3;
      if (var2 <= this.bufferSize - var1 && var2 > 0) {
         var3 = this.buffer;
         this.bufferPos = var1 + var2;
      } else {
         if (var2 == 0) {
            return "";
         }

         var3 = this.readRawBytesSlowPath(var2);
         var1 = 0;
      }

      if (Utf8.isValidUtf8(var3, var1, var1 + var2)) {
         return new String(var3, var1, var2, "UTF-8");
      } else {
         throw InvalidProtocolBufferException.invalidUtf8();
      }
   }

   public int readTag() throws IOException {
      if (this.isAtEnd()) {
         this.lastTag = 0;
         return 0;
      } else {
         int var1 = this.readRawVarint32();
         this.lastTag = var1;
         if (WireFormat.getTagFieldNumber(var1) != 0) {
            return this.lastTag;
         } else {
            throw InvalidProtocolBufferException.invalidTag();
         }
      }
   }

   public int readUInt32() throws IOException {
      return this.readRawVarint32();
   }

   public long readUInt64() throws IOException {
      return this.readRawVarint64();
   }

   public boolean skipField(int var1, CodedOutputStream var2) throws IOException {
      int var3 = WireFormat.getTagWireType(var1);
      long var4;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     if (var3 == 5) {
                        var3 = this.readRawLittleEndian32();
                        var2.writeRawVarint32(var1);
                        var2.writeFixed32NoTag(var3);
                        return true;
                     } else {
                        throw InvalidProtocolBufferException.invalidWireType();
                     }
                  } else {
                     return false;
                  }
               } else {
                  var2.writeRawVarint32(var1);
                  this.skipMessage(var2);
                  var1 = WireFormat.makeTag(WireFormat.getTagFieldNumber(var1), 4);
                  this.checkLastTagWas(var1);
                  var2.writeRawVarint32(var1);
                  return true;
               }
            } else {
               ByteString var6 = this.readBytes();
               var2.writeRawVarint32(var1);
               var2.writeBytesNoTag(var6);
               return true;
            }
         } else {
            var4 = this.readRawLittleEndian64();
            var2.writeRawVarint32(var1);
            var2.writeFixed64NoTag(var4);
            return true;
         }
      } else {
         var4 = this.readInt64();
         var2.writeRawVarint32(var1);
         var2.writeUInt64NoTag(var4);
         return true;
      }
   }

   public void skipMessage(CodedOutputStream var1) throws IOException {
      int var2;
      do {
         var2 = this.readTag();
      } while(var2 != 0 && this.skipField(var2, var1));

   }

   public void skipRawBytes(int var1) throws IOException {
      int var2 = this.bufferSize;
      int var3 = this.bufferPos;
      if (var1 <= var2 - var3 && var1 >= 0) {
         this.bufferPos = var3 + var1;
      } else {
         this.skipRawBytesSlowPath(var1);
      }

   }

   private interface RefillCallback {
      void onRefill();
   }
}
