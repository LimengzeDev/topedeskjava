package com.google.protobuf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public abstract class CodedInputStream {
   private static final int DEFAULT_BUFFER_SIZE = 4096;
   private static final int DEFAULT_RECURSION_LIMIT = 100;
   private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
   int recursionDepth;
   int recursionLimit;
   private boolean shouldDiscardUnknownFields;
   int sizeLimit;
   CodedInputStreamReader wrapper;

   private CodedInputStream() {
      this.recursionLimit = 100;
      this.sizeLimit = Integer.MAX_VALUE;
      this.shouldDiscardUnknownFields = false;
   }

   // $FF: synthetic method
   CodedInputStream(Object var1) {
      this();
   }

   public static int decodeZigZag32(int var0) {
      return -(var0 & 1) ^ var0 >>> 1;
   }

   public static long decodeZigZag64(long var0) {
      return -(var0 & 1L) ^ var0 >>> 1;
   }

   public static CodedInputStream newInstance(InputStream var0) {
      return newInstance(var0, 4096);
   }

   public static CodedInputStream newInstance(InputStream var0, int var1) {
      if (var1 > 0) {
         return (CodedInputStream)(var0 == null ? newInstance(Internal.EMPTY_BYTE_ARRAY) : new StreamDecoder(var0, var1));
      } else {
         throw new IllegalArgumentException("bufferSize must be > 0");
      }
   }

   public static CodedInputStream newInstance(Iterable<ByteBuffer> var0) {
      return !CodedInputStream.UnsafeDirectNioDecoder.isSupported() ? newInstance((InputStream)(new IterableByteBufferInputStream(var0))) : newInstance(var0, false);
   }

   static CodedInputStream newInstance(Iterable<ByteBuffer> var0, boolean var1) {
      Iterator var5 = var0.iterator();
      int var2 = 0;
      int var3 = 0;

      while(var5.hasNext()) {
         ByteBuffer var4 = (ByteBuffer)var5.next();
         var3 += var4.remaining();
         if (var4.hasArray()) {
            var2 |= 1;
         } else if (var4.isDirect()) {
            var2 |= 2;
         } else {
            var2 |= 4;
         }
      }

      if (var2 == 2) {
         return new IterableDirectByteBufferDecoder(var0, var3, var1);
      } else {
         return newInstance((InputStream)(new IterableByteBufferInputStream(var0)));
      }
   }

   public static CodedInputStream newInstance(ByteBuffer var0) {
      return newInstance(var0, false);
   }

   static CodedInputStream newInstance(ByteBuffer var0, boolean var1) {
      if (var0.hasArray()) {
         return newInstance(var0.array(), var0.arrayOffset() + var0.position(), var0.remaining(), var1);
      } else if (var0.isDirect() && CodedInputStream.UnsafeDirectNioDecoder.isSupported()) {
         return new UnsafeDirectNioDecoder(var0, var1);
      } else {
         int var2 = var0.remaining();
         byte[] var3 = new byte[var2];
         var0.duplicate().get(var3);
         return newInstance(var3, 0, var2, true);
      }
   }

   public static CodedInputStream newInstance(byte[] var0) {
      return newInstance(var0, 0, var0.length);
   }

   public static CodedInputStream newInstance(byte[] var0, int var1, int var2) {
      return newInstance(var0, var1, var2, false);
   }

   static CodedInputStream newInstance(byte[] var0, int var1, int var2, boolean var3) {
      ArrayDecoder var5 = new ArrayDecoder(var0, var1, var2, var3);

      try {
         var5.pushLimit(var2);
         return var5;
      } catch (InvalidProtocolBufferException var4) {
         throw new IllegalArgumentException(var4);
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

   static int readRawVarint32(InputStream var0) throws IOException {
      int var1 = var0.read();
      if (var1 != -1) {
         return readRawVarint32(var1, var0);
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   public abstract void checkLastTagWas(int var1) throws InvalidProtocolBufferException;

   final void discardUnknownFields() {
      this.shouldDiscardUnknownFields = true;
   }

   public abstract void enableAliasing(boolean var1);

   public abstract int getBytesUntilLimit();

   public abstract int getLastTag();

   public abstract int getTotalBytesRead();

   public abstract boolean isAtEnd() throws IOException;

   public abstract void popLimit(int var1);

   public abstract int pushLimit(int var1) throws InvalidProtocolBufferException;

   public abstract boolean readBool() throws IOException;

   public abstract byte[] readByteArray() throws IOException;

   public abstract ByteBuffer readByteBuffer() throws IOException;

   public abstract ByteString readBytes() throws IOException;

   public abstract double readDouble() throws IOException;

   public abstract int readEnum() throws IOException;

   public abstract int readFixed32() throws IOException;

   public abstract long readFixed64() throws IOException;

   public abstract float readFloat() throws IOException;

   public abstract <T extends MessageLite> T readGroup(int var1, Parser<T> var2, ExtensionRegistryLite var3) throws IOException;

   public abstract void readGroup(int var1, MessageLite.Builder var2, ExtensionRegistryLite var3) throws IOException;

   public abstract int readInt32() throws IOException;

   public abstract long readInt64() throws IOException;

   public abstract <T extends MessageLite> T readMessage(Parser<T> var1, ExtensionRegistryLite var2) throws IOException;

   public abstract void readMessage(MessageLite.Builder var1, ExtensionRegistryLite var2) throws IOException;

   public abstract byte readRawByte() throws IOException;

   public abstract byte[] readRawBytes(int var1) throws IOException;

   public abstract int readRawLittleEndian32() throws IOException;

   public abstract long readRawLittleEndian64() throws IOException;

   public abstract int readRawVarint32() throws IOException;

   public abstract long readRawVarint64() throws IOException;

   abstract long readRawVarint64SlowPath() throws IOException;

   public abstract int readSFixed32() throws IOException;

   public abstract long readSFixed64() throws IOException;

   public abstract int readSInt32() throws IOException;

   public abstract long readSInt64() throws IOException;

   public abstract String readString() throws IOException;

   public abstract String readStringRequireUtf8() throws IOException;

   public abstract int readTag() throws IOException;

   public abstract int readUInt32() throws IOException;

   public abstract long readUInt64() throws IOException;

   @Deprecated
   public abstract void readUnknownGroup(int var1, MessageLite.Builder var2) throws IOException;

   public abstract void resetSizeCounter();

   public final int setRecursionLimit(int var1) {
      if (var1 >= 0) {
         int var2 = this.recursionLimit;
         this.recursionLimit = var1;
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Recursion limit cannot be negative: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public final int setSizeLimit(int var1) {
      if (var1 >= 0) {
         int var2 = this.sizeLimit;
         this.sizeLimit = var1;
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Size limit cannot be negative: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   final boolean shouldDiscardUnknownFields() {
      return this.shouldDiscardUnknownFields;
   }

   public abstract boolean skipField(int var1) throws IOException;

   @Deprecated
   public abstract boolean skipField(int var1, CodedOutputStream var2) throws IOException;

   public abstract void skipMessage() throws IOException;

   public abstract void skipMessage(CodedOutputStream var1) throws IOException;

   public abstract void skipRawBytes(int var1) throws IOException;

   final void unsetDiscardUnknownFields() {
      this.shouldDiscardUnknownFields = false;
   }

   private static final class ArrayDecoder extends CodedInputStream {
      private final byte[] buffer;
      private int bufferSizeAfterLimit;
      private int currentLimit;
      private boolean enableAliasing;
      private final boolean immutable;
      private int lastTag;
      private int limit;
      private int pos;
      private int startPos;

      private ArrayDecoder(byte[] var1, int var2, int var3, boolean var4) {
         super(null);
         this.currentLimit = Integer.MAX_VALUE;
         this.buffer = var1;
         this.limit = var3 + var2;
         this.pos = var2;
         this.startPos = var2;
         this.immutable = var4;
      }

      // $FF: synthetic method
      ArrayDecoder(byte[] var1, int var2, int var3, boolean var4, Object var5) {
         this(var1, var2, var3, var4);
      }

      private void recomputeBufferSizeAfterLimit() {
         int var1 = this.limit + this.bufferSizeAfterLimit;
         this.limit = var1;
         int var2 = var1 - this.startPos;
         int var3 = this.currentLimit;
         if (var2 > var3) {
            var2 -= var3;
            this.bufferSizeAfterLimit = var2;
            this.limit = var1 - var2;
         } else {
            this.bufferSizeAfterLimit = 0;
         }

      }

      private void skipRawVarint() throws IOException {
         if (this.limit - this.pos >= 10) {
            this.skipRawVarintFastPath();
         } else {
            this.skipRawVarintSlowPath();
         }

      }

      private void skipRawVarintFastPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            byte[] var3 = this.buffer;
            int var2 = this.pos++;
            if (var3[var2] >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private void skipRawVarintSlowPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            if (this.readRawByte() >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      public void checkLastTagWas(int var1) throws InvalidProtocolBufferException {
         if (this.lastTag != var1) {
            throw InvalidProtocolBufferException.invalidEndTag();
         }
      }

      public void enableAliasing(boolean var1) {
         this.enableAliasing = var1;
      }

      public int getBytesUntilLimit() {
         int var1 = this.currentLimit;
         return var1 == Integer.MAX_VALUE ? -1 : var1 - this.getTotalBytesRead();
      }

      public int getLastTag() {
         return this.lastTag;
      }

      public int getTotalBytesRead() {
         return this.pos - this.startPos;
      }

      public boolean isAtEnd() throws IOException {
         boolean var1;
         if (this.pos == this.limit) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void popLimit(int var1) {
         this.currentLimit = var1;
         this.recomputeBufferSizeAfterLimit();
      }

      public int pushLimit(int var1) throws InvalidProtocolBufferException {
         if (var1 >= 0) {
            int var2 = var1 + this.getTotalBytesRead();
            if (var2 >= 0) {
               var1 = this.currentLimit;
               if (var2 <= var1) {
                  this.currentLimit = var2;
                  this.recomputeBufferSizeAfterLimit();
                  return var1;
               } else {
                  throw InvalidProtocolBufferException.truncatedMessage();
               }
            } else {
               throw InvalidProtocolBufferException.parseFailure();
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

      public byte[] readByteArray() throws IOException {
         return this.readRawBytes(this.readRawVarint32());
      }

      public ByteBuffer readByteBuffer() throws IOException {
         int var2 = this.readRawVarint32();
         if (var2 > 0) {
            int var1 = this.limit;
            int var3 = this.pos;
            if (var2 <= var1 - var3) {
               ByteBuffer var4;
               if (!this.immutable && this.enableAliasing) {
                  var4 = ByteBuffer.wrap(this.buffer, var3, var2).slice();
               } else {
                  var4 = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, var3, var3 + var2));
               }

               this.pos += var2;
               return var4;
            }
         }

         if (var2 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
         } else if (var2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public ByteString readBytes() throws IOException {
         int var1 = this.readRawVarint32();
         if (var1 > 0) {
            int var2 = this.limit;
            int var3 = this.pos;
            if (var1 <= var2 - var3) {
               ByteString var4;
               if (this.immutable && this.enableAliasing) {
                  var4 = ByteString.wrap(this.buffer, var3, var1);
               } else {
                  var4 = ByteString.copyFrom(this.buffer, var3, var1);
               }

               this.pos += var1;
               return var4;
            }
         }

         return var1 == 0 ? ByteString.EMPTY : ByteString.wrap(this.readRawBytes(var1));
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

      public <T extends MessageLite> T readGroup(int var1, Parser<T> var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            MessageLite var4 = (MessageLite)var2.parsePartialFrom((CodedInputStream)this, var3);
            this.checkLastTagWas(WireFormat.makeTag(var1, 4));
            --this.recursionDepth;
            return var4;
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public void readGroup(int var1, MessageLite.Builder var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            var2.mergeFrom((CodedInputStream)this, var3);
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
            MessageLite var4 = (MessageLite)var1.parsePartialFrom((CodedInputStream)this, var2);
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
            var1.mergeFrom((CodedInputStream)this, var2);
            this.checkLastTagWas(0);
            --this.recursionDepth;
            this.popLimit(var3);
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public byte readRawByte() throws IOException {
         int var1 = this.pos;
         if (var1 != this.limit) {
            byte[] var2 = this.buffer;
            this.pos = var1 + 1;
            return var2[var1];
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public byte[] readRawBytes(int var1) throws IOException {
         if (var1 > 0) {
            int var3 = this.limit;
            int var2 = this.pos;
            if (var1 <= var3 - var2) {
               var1 += var2;
               this.pos = var1;
               return Arrays.copyOfRange(this.buffer, var2, var1);
            }
         }

         if (var1 <= 0) {
            if (var1 == 0) {
               return Internal.EMPTY_BYTE_ARRAY;
            } else {
               throw InvalidProtocolBufferException.negativeSize();
            }
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public int readRawLittleEndian32() throws IOException {
         int var2 = this.pos;
         if (this.limit - var2 >= 4) {
            byte[] var5 = this.buffer;
            this.pos = var2 + 4;
            byte var1 = var5[var2];
            byte var4 = var5[var2 + 1];
            byte var3 = var5[var2 + 2];
            return (var5[var2 + 3] & 255) << 24 | var1 & 255 | (var4 & 255) << 8 | (var3 & 255) << 16;
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public long readRawLittleEndian64() throws IOException {
         int var1 = this.pos;
         if (this.limit - var1 >= 8) {
            byte[] var16 = this.buffer;
            this.pos = var1 + 8;
            long var4 = (long)var16[var1];
            long var12 = (long)var16[var1 + 1];
            long var6 = (long)var16[var1 + 2];
            long var10 = (long)var16[var1 + 3];
            long var2 = (long)var16[var1 + 4];
            long var14 = (long)var16[var1 + 5];
            long var8 = (long)var16[var1 + 6];
            return ((long)var16[var1 + 7] & 255L) << 56 | var4 & 255L | (var12 & 255L) << 8 | (var6 & 255L) << 16 | (var10 & 255L) << 24 | (var2 & 255L) << 32 | (var14 & 255L) << 40 | (var8 & 255L) << 48;
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public int readRawVarint32() throws IOException {
         int var3 = this.pos;
         int var1 = this.limit;
         if (var1 != var3) {
            byte[] var6 = this.buffer;
            int var2 = var3 + 1;
            byte var7 = var6[var3];
            if (var7 >= 0) {
               this.pos = var2;
               return var7;
            }

            if (var1 - var2 >= 9) {
               var1 = var2 + 1;
               var3 = var7 ^ var6[var2] << 7;
               if (var3 < 0) {
                  var2 = var3 ^ -128;
               } else {
                  var2 = var1 + 1;
                  var3 ^= var6[var1] << 14;
                  if (var3 >= 0) {
                     var3 ^= 16256;
                     var1 = var2;
                     var2 = var3;
                  } else {
                     var1 = var2 + 1;
                     var2 = var3 ^ var6[var2] << 21;
                     if (var2 < 0) {
                        var2 ^= -2080896;
                     } else {
                        int var4 = var1 + 1;
                        int var5 = var6[var1];
                        var3 = var2 ^ var5 << 28 ^ 266354560;
                        var2 = var3;
                        var1 = var4;
                        if (var5 < 0) {
                           var5 = var4 + 1;
                           var2 = var3;
                           var1 = var5;
                           if (var6[var4] < 0) {
                              var4 = var5 + 1;
                              var2 = var3;
                              var1 = var4;
                              if (var6[var5] < 0) {
                                 var5 = var4 + 1;
                                 var2 = var3;
                                 var1 = var5;
                                 if (var6[var4] < 0) {
                                    var4 = var5 + 1;
                                    var2 = var3;
                                    var1 = var4;
                                    if (var6[var5] < 0) {
                                       var1 = var4 + 1;
                                       var2 = var3;
                                       if (var6[var4] < 0) {
                                          return (int)this.readRawVarint64SlowPath();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.pos = var1;
               return var2;
            }
         }

         return (int)this.readRawVarint64SlowPath();
      }

      public long readRawVarint64() throws IOException {
         int var3 = this.pos;
         int var1 = this.limit;
         if (var1 != var3) {
            byte[] var8 = this.buffer;
            int var2 = var3 + 1;
            byte var9 = var8[var3];
            if (var9 >= 0) {
               this.pos = var2;
               return (long)var9;
            }

            if (var1 - var2 >= 9) {
               long var4;
               label57: {
                  var1 = var2 + 1;
                  var3 = var9 ^ var8[var2] << 7;
                  if (var3 < 0) {
                     var2 = var3 ^ -128;
                  } else {
                     var2 = var1 + 1;
                     var3 ^= var8[var1] << 14;
                     if (var3 >= 0) {
                        var4 = (long)(var3 ^ 16256);
                        var1 = var2;
                        break label57;
                     }

                     var1 = var2 + 1;
                     var2 = var3 ^ var8[var2] << 21;
                     if (var2 >= 0) {
                        var4 = (long)var2;
                        var2 = var1 + 1;
                        var4 ^= (long)var8[var1] << 28;
                        long var6;
                        if (var4 >= 0L) {
                           var6 = 266354560L;
                           var1 = var2;
                        } else {
                           label67: {
                              var3 = var2 + 1;
                              var4 ^= (long)var8[var2] << 35;
                              if (var4 < 0L) {
                                 var6 = -34093383808L;
                                 var1 = var3;
                              } else {
                                 var1 = var3 + 1;
                                 var4 ^= (long)var8[var3] << 42;
                                 if (var4 >= 0L) {
                                    var6 = 4363953127296L;
                                    break label67;
                                 }

                                 var3 = var1 + 1;
                                 var4 ^= (long)var8[var1] << 49;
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
                                    break label57;
                                 }

                                 var6 = -558586000294016L;
                                 var1 = var3;
                              }

                              var4 ^= var6;
                              break label57;
                           }
                        }

                        var4 ^= var6;
                        break label57;
                     }

                     var2 ^= -2080896;
                  }

                  var4 = (long)var2;
               }

               this.pos = var1;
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
         int var3 = this.readRawVarint32();
         if (var3 > 0) {
            int var1 = this.limit;
            int var2 = this.pos;
            if (var3 <= var1 - var2) {
               String var4 = new String(this.buffer, var2, var3, Internal.UTF_8);
               this.pos += var3;
               return var4;
            }
         }

         if (var3 == 0) {
            return "";
         } else if (var3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public String readStringRequireUtf8() throws IOException {
         int var2 = this.readRawVarint32();
         if (var2 > 0) {
            int var3 = this.limit;
            int var1 = this.pos;
            if (var2 <= var3 - var1) {
               String var4 = Utf8.decodeUtf8(this.buffer, var1, var2);
               this.pos += var2;
               return var4;
            }
         }

         if (var2 == 0) {
            return "";
         } else if (var2 <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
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

      @Deprecated
      public void readUnknownGroup(int var1, MessageLite.Builder var2) throws IOException {
         this.readGroup(var1, var2, ExtensionRegistryLite.getEmptyRegistry());
      }

      public void resetSizeCounter() {
         this.startPos = this.pos;
      }

      public boolean skipField(int var1) throws IOException {
         int var2 = WireFormat.getTagWireType(var1);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 == 5) {
                           this.skipRawBytes(4);
                           return true;
                        } else {
                           throw InvalidProtocolBufferException.invalidWireType();
                        }
                     } else {
                        return false;
                     }
                  } else {
                     this.skipMessage();
                     this.checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(var1), 4));
                     return true;
                  }
               } else {
                  this.skipRawBytes(this.readRawVarint32());
                  return true;
               }
            } else {
               this.skipRawBytes(8);
               return true;
            }
         } else {
            this.skipRawVarint();
            return true;
         }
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

      public void skipMessage() throws IOException {
         int var1;
         do {
            var1 = this.readTag();
         } while(var1 != 0 && this.skipField(var1));

      }

      public void skipMessage(CodedOutputStream var1) throws IOException {
         int var2;
         do {
            var2 = this.readTag();
         } while(var2 != 0 && this.skipField(var2, var1));

      }

      public void skipRawBytes(int var1) throws IOException {
         if (var1 >= 0) {
            int var2 = this.limit;
            int var3 = this.pos;
            if (var1 <= var2 - var3) {
               this.pos = var3 + var1;
               return;
            }
         }

         if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }
   }

   private static final class IterableDirectByteBufferDecoder extends CodedInputStream {
      private int bufferSizeAfterCurrentLimit;
      private long currentAddress;
      private ByteBuffer currentByteBuffer;
      private long currentByteBufferLimit;
      private long currentByteBufferPos;
      private long currentByteBufferStartPos;
      private int currentLimit;
      private boolean enableAliasing;
      private boolean immutable;
      private Iterable<ByteBuffer> input;
      private Iterator<ByteBuffer> iterator;
      private int lastTag;
      private int startOffset;
      private int totalBufferSize;
      private int totalBytesRead;

      private IterableDirectByteBufferDecoder(Iterable<ByteBuffer> var1, int var2, boolean var3) {
         super(null);
         this.currentLimit = Integer.MAX_VALUE;
         this.totalBufferSize = var2;
         this.input = var1;
         this.iterator = var1.iterator();
         this.immutable = var3;
         this.totalBytesRead = 0;
         this.startOffset = 0;
         if (var2 == 0) {
            this.currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
            this.currentByteBufferPos = 0L;
            this.currentByteBufferStartPos = 0L;
            this.currentByteBufferLimit = 0L;
            this.currentAddress = 0L;
         } else {
            this.tryGetNextByteBuffer();
         }

      }

      // $FF: synthetic method
      IterableDirectByteBufferDecoder(Iterable var1, int var2, boolean var3, Object var4) {
         this(var1, var2, var3);
      }

      private long currentRemaining() {
         return this.currentByteBufferLimit - this.currentByteBufferPos;
      }

      private void getNextByteBuffer() throws InvalidProtocolBufferException {
         if (this.iterator.hasNext()) {
            this.tryGetNextByteBuffer();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      private void readRawBytesTo(byte[] var1, int var2, int var3) throws IOException {
         if (var3 >= 0 && var3 <= this.remaining()) {
            long var6;
            for(int var4 = var3; var4 > 0; this.currentByteBufferPos += var6) {
               if (this.currentRemaining() == 0L) {
                  this.getNextByteBuffer();
               }

               int var5 = Math.min(var4, (int)this.currentRemaining());
               long var8 = this.currentByteBufferPos;
               long var10 = (long)(var3 - var4 + var2);
               var6 = (long)var5;
               UnsafeUtil.copyMemory(var8, var1, var10, var6);
               var4 -= var5;
            }

         } else if (var3 <= 0) {
            if (var3 != 0) {
               throw InvalidProtocolBufferException.negativeSize();
            }
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      private void recomputeBufferSizeAfterLimit() {
         int var1 = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
         this.totalBufferSize = var1;
         int var3 = var1 - this.startOffset;
         int var2 = this.currentLimit;
         if (var3 > var2) {
            var2 = var3 - var2;
            this.bufferSizeAfterCurrentLimit = var2;
            this.totalBufferSize = var1 - var2;
         } else {
            this.bufferSizeAfterCurrentLimit = 0;
         }

      }

      private int remaining() {
         return (int)((long)(this.totalBufferSize - this.totalBytesRead) - this.currentByteBufferPos + this.currentByteBufferStartPos);
      }

      private void skipRawVarint() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            if (this.readRawByte() >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private ByteBuffer slice(int var1, int var2) throws IOException {
         int var3 = this.currentByteBuffer.position();
         int var4 = this.currentByteBuffer.limit();

         ByteBuffer var5;
         try {
            this.currentByteBuffer.position(var1);
            this.currentByteBuffer.limit(var2);
            var5 = this.currentByteBuffer.slice();
         } catch (IllegalArgumentException var8) {
            throw InvalidProtocolBufferException.truncatedMessage();
         } finally {
            this.currentByteBuffer.position(var3);
            this.currentByteBuffer.limit(var4);
         }

         return var5;
      }

      private void tryGetNextByteBuffer() {
         ByteBuffer var3 = (ByteBuffer)this.iterator.next();
         this.currentByteBuffer = var3;
         this.totalBytesRead += (int)(this.currentByteBufferPos - this.currentByteBufferStartPos);
         long var1 = (long)var3.position();
         this.currentByteBufferPos = var1;
         this.currentByteBufferStartPos = var1;
         this.currentByteBufferLimit = (long)this.currentByteBuffer.limit();
         var1 = UnsafeUtil.addressOffset(this.currentByteBuffer);
         this.currentAddress = var1;
         this.currentByteBufferPos += var1;
         this.currentByteBufferStartPos += var1;
         this.currentByteBufferLimit += var1;
      }

      public void checkLastTagWas(int var1) throws InvalidProtocolBufferException {
         if (this.lastTag != var1) {
            throw InvalidProtocolBufferException.invalidEndTag();
         }
      }

      public void enableAliasing(boolean var1) {
         this.enableAliasing = var1;
      }

      public int getBytesUntilLimit() {
         int var1 = this.currentLimit;
         return var1 == Integer.MAX_VALUE ? -1 : var1 - this.getTotalBytesRead();
      }

      public int getLastTag() {
         return this.lastTag;
      }

      public int getTotalBytesRead() {
         return (int)((long)(this.totalBytesRead - this.startOffset) + this.currentByteBufferPos - this.currentByteBufferStartPos);
      }

      public boolean isAtEnd() throws IOException {
         boolean var1;
         if ((long)this.totalBytesRead + this.currentByteBufferPos - this.currentByteBufferStartPos == (long)this.totalBufferSize) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void popLimit(int var1) {
         this.currentLimit = var1;
         this.recomputeBufferSizeAfterLimit();
      }

      public int pushLimit(int var1) throws InvalidProtocolBufferException {
         if (var1 >= 0) {
            var1 += this.getTotalBytesRead();
            int var2 = this.currentLimit;
            if (var1 <= var2) {
               this.currentLimit = var1;
               this.recomputeBufferSizeAfterLimit();
               return var2;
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

      public byte[] readByteArray() throws IOException {
         return this.readRawBytes(this.readRawVarint32());
      }

      public ByteBuffer readByteBuffer() throws IOException {
         int var1 = this.readRawVarint32();
         byte[] var8;
         if (var1 > 0) {
            long var2 = (long)var1;
            if (var2 <= this.currentRemaining()) {
               if (!this.immutable && this.enableAliasing) {
                  long var6 = this.currentByteBufferPos + var2;
                  this.currentByteBufferPos = var6;
                  long var4 = this.currentAddress;
                  return this.slice((int)(var6 - var4 - var2), (int)(var6 - var4));
               }

               var8 = new byte[var1];
               UnsafeUtil.copyMemory(this.currentByteBufferPos, var8, 0L, var2);
               this.currentByteBufferPos += var2;
               return ByteBuffer.wrap(var8);
            }
         }

         if (var1 > 0 && var1 <= this.remaining()) {
            var8 = new byte[var1];
            this.readRawBytesTo(var8, 0, var1);
            return ByteBuffer.wrap(var8);
         } else if (var1 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public ByteString readBytes() throws IOException {
         int var1 = this.readRawVarint32();
         int var2;
         byte[] var10;
         if (var1 > 0) {
            long var6 = (long)var1;
            long var4 = this.currentByteBufferLimit;
            long var8 = this.currentByteBufferPos;
            if (var6 <= var4 - var8) {
               if (this.immutable && this.enableAliasing) {
                  var2 = (int)(var8 - this.currentAddress);
                  ByteString var12 = ByteString.wrap(this.slice(var2, var1 + var2));
                  this.currentByteBufferPos += var6;
                  return var12;
               }

               var10 = new byte[var1];
               UnsafeUtil.copyMemory(var8, var10, 0L, var6);
               this.currentByteBufferPos += var6;
               return ByteString.wrap(var10);
            }
         }

         if (var1 > 0 && var1 <= this.remaining()) {
            if (this.immutable && this.enableAliasing) {
               ArrayList var11;
               for(var11 = new ArrayList(); var1 > 0; this.currentByteBufferPos += (long)var2) {
                  if (this.currentRemaining() == 0L) {
                     this.getNextByteBuffer();
                  }

                  var2 = Math.min(var1, (int)this.currentRemaining());
                  int var3 = (int)(this.currentByteBufferPos - this.currentAddress);
                  var11.add(ByteString.wrap(this.slice(var3, var3 + var2)));
                  var1 -= var2;
               }

               return ByteString.copyFrom((Iterable)var11);
            } else {
               var10 = new byte[var1];
               this.readRawBytesTo(var10, 0, var1);
               return ByteString.wrap(var10);
            }
         } else if (var1 == 0) {
            return ByteString.EMPTY;
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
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

      public <T extends MessageLite> T readGroup(int var1, Parser<T> var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            MessageLite var4 = (MessageLite)var2.parsePartialFrom((CodedInputStream)this, var3);
            this.checkLastTagWas(WireFormat.makeTag(var1, 4));
            --this.recursionDepth;
            return var4;
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public void readGroup(int var1, MessageLite.Builder var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            var2.mergeFrom((CodedInputStream)this, var3);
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
            MessageLite var4 = (MessageLite)var1.parsePartialFrom((CodedInputStream)this, var2);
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
            var1.mergeFrom((CodedInputStream)this, var2);
            this.checkLastTagWas(0);
            --this.recursionDepth;
            this.popLimit(var3);
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public byte readRawByte() throws IOException {
         if (this.currentRemaining() == 0L) {
            this.getNextByteBuffer();
         }

         long var1 = (long)(this.currentByteBufferPos++);
         return UnsafeUtil.getByte(var1);
      }

      public byte[] readRawBytes(int var1) throws IOException {
         byte[] var4;
         if (var1 >= 0) {
            long var2 = (long)var1;
            if (var2 <= this.currentRemaining()) {
               var4 = new byte[var1];
               UnsafeUtil.copyMemory(this.currentByteBufferPos, var4, 0L, var2);
               this.currentByteBufferPos += var2;
               return var4;
            }
         }

         if (var1 >= 0 && var1 <= this.remaining()) {
            var4 = new byte[var1];
            this.readRawBytesTo(var4, 0, var1);
            return var4;
         } else if (var1 <= 0) {
            if (var1 == 0) {
               return Internal.EMPTY_BYTE_ARRAY;
            } else {
               throw InvalidProtocolBufferException.negativeSize();
            }
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public int readRawLittleEndian32() throws IOException {
         if (this.currentRemaining() >= 4L) {
            long var4 = this.currentByteBufferPos;
            this.currentByteBufferPos = 4L + var4;
            byte var3 = UnsafeUtil.getByte(var4);
            byte var1 = UnsafeUtil.getByte(1L + var4);
            byte var2 = UnsafeUtil.getByte(2L + var4);
            return (UnsafeUtil.getByte(var4 + 3L) & 255) << 24 | var3 & 255 | (var1 & 255) << 8 | (var2 & 255) << 16;
         } else {
            return this.readRawByte() & 255 | (this.readRawByte() & 255) << 8 | (this.readRawByte() & 255) << 16 | (this.readRawByte() & 255) << 24;
         }
      }

      public long readRawLittleEndian64() throws IOException {
         if (this.currentRemaining() >= 8L) {
            long var13 = this.currentByteBufferPos;
            this.currentByteBufferPos = 8L + var13;
            long var1 = (long)UnsafeUtil.getByte(var13);
            long var7 = (long)UnsafeUtil.getByte(1L + var13);
            long var9 = (long)UnsafeUtil.getByte(2L + var13);
            long var15 = (long)UnsafeUtil.getByte(3L + var13);
            long var5 = (long)UnsafeUtil.getByte(4L + var13);
            long var11 = (long)UnsafeUtil.getByte(5L + var13);
            long var3 = (long)UnsafeUtil.getByte(6L + var13);
            return ((long)UnsafeUtil.getByte(var13 + 7L) & 255L) << 56 | var1 & 255L | (var7 & 255L) << 8 | (var9 & 255L) << 16 | (var15 & 255L) << 24 | (var5 & 255L) << 32 | (var11 & 255L) << 40 | (var3 & 255L) << 48;
         } else {
            return (long)this.readRawByte() & 255L | ((long)this.readRawByte() & 255L) << 8 | ((long)this.readRawByte() & 255L) << 16 | ((long)this.readRawByte() & 255L) << 24 | ((long)this.readRawByte() & 255L) << 32 | ((long)this.readRawByte() & 255L) << 40 | ((long)this.readRawByte() & 255L) << 48 | ((long)this.readRawByte() & 255L) << 56;
         }
      }

      public int readRawVarint32() throws IOException {
         long var4 = this.currentByteBufferPos;
         if (this.currentByteBufferLimit != var4) {
            long var6 = var4 + 1L;
            int var1 = UnsafeUtil.getByte(var4);
            if (var1 >= 0) {
               ++this.currentByteBufferPos;
               return var1;
            }

            if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10L) {
               var4 = var6 + 1L;
               var1 ^= UnsafeUtil.getByte(var6) << 7;
               if (var1 < 0) {
                  var1 ^= -128;
               } else {
                  var6 = var4 + 1L;
                  var1 ^= UnsafeUtil.getByte(var4) << 14;
                  if (var1 >= 0) {
                     var1 ^= 16256;
                     var4 = var6;
                  } else {
                     var4 = var6 + 1L;
                     var1 ^= UnsafeUtil.getByte(var6) << 21;
                     if (var1 < 0) {
                        var1 ^= -2080896;
                     } else {
                        long var8 = var4 + 1L;
                        byte var3 = UnsafeUtil.getByte(var4);
                        int var2 = var1 ^ var3 << 28 ^ 266354560;
                        var1 = var2;
                        var4 = var8;
                        if (var3 < 0) {
                           var6 = var8 + 1L;
                           var1 = var2;
                           var4 = var6;
                           if (UnsafeUtil.getByte(var8) < 0) {
                              var8 = var6 + 1L;
                              var1 = var2;
                              var4 = var8;
                              if (UnsafeUtil.getByte(var6) < 0) {
                                 long var10 = var8 + 1L;
                                 var1 = var2;
                                 var4 = var10;
                                 if (UnsafeUtil.getByte(var8) < 0) {
                                    var6 = var10 + 1L;
                                    var1 = var2;
                                    var4 = var6;
                                    if (UnsafeUtil.getByte(var10) < 0) {
                                       var4 = var6 + 1L;
                                       var1 = var2;
                                       if (UnsafeUtil.getByte(var6) < 0) {
                                          return (int)this.readRawVarint64SlowPath();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.currentByteBufferPos = var4;
               return var1;
            }
         }

         return (int)this.readRawVarint64SlowPath();
      }

      public long readRawVarint64() throws IOException {
         long var2 = this.currentByteBufferPos;
         if (this.currentByteBufferLimit != var2) {
            long var4 = var2 + 1L;
            int var1 = UnsafeUtil.getByte(var2);
            if (var1 >= 0) {
               ++this.currentByteBufferPos;
               return (long)var1;
            }

            if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10L) {
               label59: {
                  var2 = var4 + 1L;
                  var1 ^= UnsafeUtil.getByte(var4) << 7;
                  if (var1 < 0) {
                     var1 ^= -128;
                     var4 = var2;
                  } else {
                     var4 = var2 + 1L;
                     var1 ^= UnsafeUtil.getByte(var2) << 14;
                     if (var1 >= 0) {
                        var2 = (long)(var1 ^ 16256);
                        break label59;
                     }

                     var2 = var4 + 1L;
                     var1 ^= UnsafeUtil.getByte(var4) << 21;
                     if (var1 >= 0) {
                        long var6 = (long)var1;
                        var4 = var2 + 1L;
                        var6 ^= (long)UnsafeUtil.getByte(var2) << 28;
                        if (var6 >= 0L) {
                           var2 = 266354560L;
                        } else {
                           label69: {
                              var2 = var4 + 1L;
                              var6 ^= (long)UnsafeUtil.getByte(var4) << 35;
                              if (var6 < 0L) {
                                 var4 = -34093383808L;
                              } else {
                                 var4 = var2 + 1L;
                                 var6 ^= (long)UnsafeUtil.getByte(var2) << 42;
                                 if (var6 >= 0L) {
                                    var2 = 4363953127296L;
                                    break label69;
                                 }

                                 var2 = var4 + 1L;
                                 var6 ^= (long)UnsafeUtil.getByte(var4) << 49;
                                 if (var6 >= 0L) {
                                    long var8 = var2 + 1L;
                                    var6 = var6 ^ (long)UnsafeUtil.getByte(var2) << 56 ^ 71499008037633920L;
                                    var2 = var6;
                                    var4 = var8;
                                    if (var6 < 0L) {
                                       if ((long)UnsafeUtil.getByte(var8) < 0L) {
                                          return this.readRawVarint64SlowPath();
                                       }

                                       var4 = 1L + var8;
                                       var2 = var6;
                                    }
                                    break label59;
                                 }

                                 var4 = -558586000294016L;
                              }

                              var6 ^= var4;
                              var4 = var2;
                              var2 = var6;
                              break label59;
                           }
                        }

                        var2 ^= var6;
                        break label59;
                     }

                     var1 ^= -2080896;
                     var4 = var2;
                  }

                  var2 = (long)var1;
               }

               this.currentByteBufferPos = var4;
               return var2;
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
         int var1 = this.readRawVarint32();
         byte[] var8;
         if (var1 > 0) {
            long var2 = (long)var1;
            long var6 = this.currentByteBufferLimit;
            long var4 = this.currentByteBufferPos;
            if (var2 <= var6 - var4) {
               var8 = new byte[var1];
               UnsafeUtil.copyMemory(var4, var8, 0L, var2);
               String var9 = new String(var8, Internal.UTF_8);
               this.currentByteBufferPos += var2;
               return var9;
            }
         }

         if (var1 > 0 && var1 <= this.remaining()) {
            var8 = new byte[var1];
            this.readRawBytesTo(var8, 0, var1);
            return new String(var8, Internal.UTF_8);
         } else if (var1 == 0) {
            return "";
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public String readStringRequireUtf8() throws IOException {
         int var1 = this.readRawVarint32();
         if (var1 > 0) {
            long var5 = (long)var1;
            long var7 = this.currentByteBufferLimit;
            long var3 = this.currentByteBufferPos;
            if (var5 <= var7 - var3) {
               int var2 = (int)(var3 - this.currentByteBufferStartPos);
               String var10 = Utf8.decodeUtf8(this.currentByteBuffer, var2, var1);
               this.currentByteBufferPos += var5;
               return var10;
            }
         }

         if (var1 >= 0 && var1 <= this.remaining()) {
            byte[] var9 = new byte[var1];
            this.readRawBytesTo(var9, 0, var1);
            return Utf8.decodeUtf8((byte[])var9, 0, var1);
         } else if (var1 == 0) {
            return "";
         } else if (var1 <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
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

      @Deprecated
      public void readUnknownGroup(int var1, MessageLite.Builder var2) throws IOException {
         this.readGroup(var1, var2, ExtensionRegistryLite.getEmptyRegistry());
      }

      public void resetSizeCounter() {
         this.startOffset = (int)((long)this.totalBytesRead + this.currentByteBufferPos - this.currentByteBufferStartPos);
      }

      public boolean skipField(int var1) throws IOException {
         int var2 = WireFormat.getTagWireType(var1);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 == 5) {
                           this.skipRawBytes(4);
                           return true;
                        } else {
                           throw InvalidProtocolBufferException.invalidWireType();
                        }
                     } else {
                        return false;
                     }
                  } else {
                     this.skipMessage();
                     this.checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(var1), 4));
                     return true;
                  }
               } else {
                  this.skipRawBytes(this.readRawVarint32());
                  return true;
               }
            } else {
               this.skipRawBytes(8);
               return true;
            }
         } else {
            this.skipRawVarint();
            return true;
         }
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

      public void skipMessage() throws IOException {
         int var1;
         do {
            var1 = this.readTag();
         } while(var1 != 0 && this.skipField(var1));

      }

      public void skipMessage(CodedOutputStream var1) throws IOException {
         int var2;
         do {
            var2 = this.readTag();
         } while(var2 != 0 && this.skipField(var2, var1));

      }

      public void skipRawBytes(int var1) throws IOException {
         if (var1 >= 0 && (long)var1 <= (long)(this.totalBufferSize - this.totalBytesRead) - this.currentByteBufferPos + this.currentByteBufferStartPos) {
            while(var1 > 0) {
               if (this.currentRemaining() == 0L) {
                  this.getNextByteBuffer();
               }

               int var2 = Math.min(var1, (int)this.currentRemaining());
               var1 -= var2;
               this.currentByteBufferPos += (long)var2;
            }

         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }
   }

   private static final class StreamDecoder extends CodedInputStream {
      private final byte[] buffer;
      private int bufferSize;
      private int bufferSizeAfterLimit;
      private int currentLimit;
      private final InputStream input;
      private int lastTag;
      private int pos;
      private RefillCallback refillCallback;
      private int totalBytesRetired;

      private StreamDecoder(InputStream var1, int var2) {
         super(null);
         this.currentLimit = Integer.MAX_VALUE;
         this.refillCallback = null;
         Internal.checkNotNull(var1, "input");
         this.input = var1;
         this.buffer = new byte[var2];
         this.bufferSize = 0;
         this.pos = 0;
         this.totalBytesRetired = 0;
      }

      // $FF: synthetic method
      StreamDecoder(InputStream var1, int var2, Object var3) {
         this(var1, var2);
      }

      private static int available(InputStream var0) throws IOException {
         try {
            int var1 = var0.available();
            return var1;
         } catch (InvalidProtocolBufferException var2) {
            var2.setThrownFromInputStream();
            throw var2;
         }
      }

      private static int read(InputStream var0, byte[] var1, int var2, int var3) throws IOException {
         try {
            var2 = var0.read(var1, var2, var3);
            return var2;
         } catch (InvalidProtocolBufferException var4) {
            var4.setThrownFromInputStream();
            throw var4;
         }
      }

      private ByteString readBytesSlowPath(int var1) throws IOException {
         byte[] var5 = this.readRawBytesSlowPathOneChunk(var1);
         if (var5 != null) {
            return ByteString.copyFrom(var5);
         } else {
            int var3 = this.pos;
            int var4 = this.bufferSize;
            int var2 = var4 - var3;
            this.totalBytesRetired += var4;
            this.pos = 0;
            this.bufferSize = 0;
            List var6 = this.readRawBytesSlowPathRemainingChunks(var1 - var2);
            var5 = new byte[var1];
            System.arraycopy(this.buffer, var3, var5, 0, var2);
            Iterator var8 = var6.iterator();

            byte[] var7;
            for(var1 = var2; var8.hasNext(); var1 += var7.length) {
               var7 = (byte[])var8.next();
               System.arraycopy(var7, 0, var5, var1, var7.length);
            }

            return ByteString.wrap(var5);
         }
      }

      private byte[] readRawBytesSlowPath(int var1, boolean var2) throws IOException {
         byte[] var7 = this.readRawBytesSlowPathOneChunk(var1);
         byte[] var6;
         if (var7 != null) {
            var6 = var7;
            if (var2) {
               var6 = (byte[])var7.clone();
            }

            return var6;
         } else {
            int var4 = this.pos;
            int var5 = this.bufferSize;
            int var3 = var5 - var4;
            this.totalBytesRetired += var5;
            this.pos = 0;
            this.bufferSize = 0;
            List var9 = this.readRawBytesSlowPathRemainingChunks(var1 - var3);
            var6 = new byte[var1];
            System.arraycopy(this.buffer, var4, var6, 0, var3);
            Iterator var8 = var9.iterator();

            for(var1 = var3; var8.hasNext(); var1 += var7.length) {
               var7 = (byte[])var8.next();
               System.arraycopy(var7, 0, var6, var1, var7.length);
            }

            return var6;
         }
      }

      private byte[] readRawBytesSlowPathOneChunk(int var1) throws IOException {
         if (var1 == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
         } else if (var1 >= 0) {
            int var3 = this.totalBytesRetired + this.pos + var1;
            if (var3 - this.sizeLimit <= 0) {
               int var2 = this.currentLimit;
               if (var3 <= var2) {
                  var2 = this.bufferSize - this.pos;
                  var3 = var1 - var2;
                  if (var3 >= 4096 && var3 > available(this.input)) {
                     return null;
                  } else {
                     byte[] var4 = new byte[var1];
                     System.arraycopy(this.buffer, this.pos, var4, 0, var2);
                     this.totalBytesRetired += this.bufferSize;
                     this.pos = 0;

                     for(this.bufferSize = 0; var2 < var1; var2 += var3) {
                        var3 = read(this.input, var4, var2, var1 - var2);
                        if (var3 == -1) {
                           throw InvalidProtocolBufferException.truncatedMessage();
                        }

                        this.totalBytesRetired += var3;
                     }

                     return var4;
                  }
               } else {
                  this.skipRawBytes(var2 - this.totalBytesRetired - this.pos);
                  throw InvalidProtocolBufferException.truncatedMessage();
               }
            } else {
               throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
         } else {
            throw InvalidProtocolBufferException.negativeSize();
         }
      }

      private List<byte[]> readRawBytesSlowPathRemainingChunks(int var1) throws IOException {
         ArrayList var5 = new ArrayList();

         while(var1 > 0) {
            int var3 = Math.min(var1, 4096);
            byte[] var6 = new byte[var3];

            int var4;
            for(int var2 = 0; var2 < var3; var2 += var4) {
               var4 = this.input.read(var6, var2, var3 - var2);
               if (var4 == -1) {
                  throw InvalidProtocolBufferException.truncatedMessage();
               }

               this.totalBytesRetired += var4;
            }

            var1 -= var3;
            var5.add(var6);
         }

         return var5;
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
            if (var1 > this.sizeLimit - this.totalBytesRetired - this.pos) {
               throw InvalidProtocolBufferException.sizeLimitExceeded();
            } else {
               throw InvalidProtocolBufferException.truncatedMessage();
            }
         }
      }

      private static long skip(InputStream var0, long var1) throws IOException {
         try {
            var1 = var0.skip(var1);
            return var1;
         } catch (InvalidProtocolBufferException var3) {
            var3.setThrownFromInputStream();
            throw var3;
         }
      }

      private void skipRawBytesSlowPath(int var1) throws IOException {
         if (var1 >= 0) {
            int var4 = this.totalBytesRetired;
            int var3 = this.pos;
            int var2 = this.currentLimit;
            if (var4 + var3 + var1 > var2) {
               this.skipRawBytes(var2 - var4 - var3);
               throw InvalidProtocolBufferException.truncatedMessage();
            } else {
               RefillCallback var9 = this.refillCallback;
               var2 = 0;
               if (var9 == null) {
                  this.totalBytesRetired = var4 + var3;
                  var2 = this.bufferSize;
                  this.bufferSize = 0;
                  this.pos = 0;
                  var2 -= var3;

                  while(var2 < var1) {
                     Throwable var10000;
                     label288: {
                        boolean var10001;
                        InputStream var23;
                        try {
                           var23 = this.input;
                        } catch (Throwable var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label288;
                        }

                        long var7 = (long)(var1 - var2);

                        long var5;
                        try {
                           var5 = skip(var23, var7);
                        } catch (Throwable var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label288;
                        }

                        long var26;
                        var3 = (var26 = var5 - 0L) == 0L ? 0 : (var26 < 0L ? -1 : 1);
                        if (var3 >= 0 && var5 <= var7) {
                           if (var3 != 0) {
                              var2 += (int)var5;
                              continue;
                           }
                           break;
                        }

                        label259:
                        try {
                           StringBuilder var10 = new StringBuilder();
                           var10.append(this.input.getClass());
                           var10.append("#skip returned invalid result: ");
                           var10.append(var5);
                           var10.append("\nThe InputStream implementation is buggy.");
                           IllegalStateException var25 = new IllegalStateException(var10.toString());
                           throw var25;
                        } catch (Throwable var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label259;
                        }
                     }

                     Throwable var24 = var10000;
                     this.totalBytesRetired += var2;
                     this.recomputeBufferSizeAfterLimit();
                     throw var24;
                  }

                  this.totalBytesRetired += var2;
                  this.recomputeBufferSizeAfterLimit();
               }

               if (var2 < var1) {
                  var3 = this.bufferSize;
                  var2 = var3 - this.pos;
                  this.pos = var3;
                  this.refillBuffer(1);

                  while(true) {
                     var4 = var1 - var2;
                     var3 = this.bufferSize;
                     if (var4 <= var3) {
                        this.pos = var4;
                        break;
                     }

                     var2 += var3;
                     this.pos = var3;
                     this.refillBuffer(1);
                  }
               }

            }
         } else {
            throw InvalidProtocolBufferException.negativeSize();
         }
      }

      private void skipRawVarint() throws IOException {
         if (this.bufferSize - this.pos >= 10) {
            this.skipRawVarintFastPath();
         } else {
            this.skipRawVarintSlowPath();
         }

      }

      private void skipRawVarintFastPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            byte[] var3 = this.buffer;
            int var2 = this.pos++;
            if (var3[var2] >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private void skipRawVarintSlowPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            if (this.readRawByte() >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private boolean tryRefillBuffer(int var1) throws IOException {
         StringBuilder var6;
         if (this.pos + var1 > this.bufferSize) {
            int var2 = this.sizeLimit;
            int var3 = this.totalBytesRetired;
            int var4 = this.pos;
            if (var1 > var2 - var3 - var4) {
               return false;
            } else if (var3 + var4 + var1 > this.currentLimit) {
               return false;
            } else {
               RefillCallback var8 = this.refillCallback;
               if (var8 != null) {
                  var8.onRefill();
               }

               var3 = this.pos;
               byte[] var9;
               if (var3 > 0) {
                  var2 = this.bufferSize;
                  if (var2 > var3) {
                     var9 = this.buffer;
                     System.arraycopy(var9, var3, var9, 0, var2 - var3);
                  }

                  this.totalBytesRetired += var3;
                  this.bufferSize -= var3;
                  this.pos = 0;
               }

               InputStream var7 = this.input;
               var9 = this.buffer;
               var2 = this.bufferSize;
               var2 = read(var7, var9, var2, Math.min(var9.length - var2, this.sizeLimit - this.totalBytesRetired - this.bufferSize));
               if (var2 != 0 && var2 >= -1 && var2 <= this.buffer.length) {
                  if (var2 > 0) {
                     this.bufferSize += var2;
                     this.recomputeBufferSizeAfterLimit();
                     boolean var5;
                     if (this.bufferSize >= var1) {
                        var5 = true;
                     } else {
                        var5 = this.tryRefillBuffer(var1);
                     }

                     return var5;
                  } else {
                     return false;
                  }
               } else {
                  var6 = new StringBuilder();
                  var6.append(this.input.getClass());
                  var6.append("#read(byte[]) returned invalid result: ");
                  var6.append(var2);
                  var6.append("\nThe InputStream implementation is buggy.");
                  throw new IllegalStateException(var6.toString());
               }
            }
         } else {
            var6 = new StringBuilder();
            var6.append("refillBuffer() called when ");
            var6.append(var1);
            var6.append(" bytes were already available in buffer");
            throw new IllegalStateException(var6.toString());
         }
      }

      public void checkLastTagWas(int var1) throws InvalidProtocolBufferException {
         if (this.lastTag != var1) {
            throw InvalidProtocolBufferException.invalidEndTag();
         }
      }

      public void enableAliasing(boolean var1) {
      }

      public int getBytesUntilLimit() {
         int var1 = this.currentLimit;
         return var1 == Integer.MAX_VALUE ? -1 : var1 - (this.totalBytesRetired + this.pos);
      }

      public int getLastTag() {
         return this.lastTag;
      }

      public int getTotalBytesRead() {
         return this.totalBytesRetired + this.pos;
      }

      public boolean isAtEnd() throws IOException {
         int var1 = this.pos;
         int var2 = this.bufferSize;
         boolean var3 = true;
         if (var1 != var2 || this.tryRefillBuffer(1)) {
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
            int var2 = var1 + this.totalBytesRetired + this.pos;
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

      public byte[] readByteArray() throws IOException {
         int var2 = this.readRawVarint32();
         int var1 = this.bufferSize;
         int var3 = this.pos;
         if (var2 <= var1 - var3 && var2 > 0) {
            byte[] var4 = Arrays.copyOfRange(this.buffer, var3, var3 + var2);
            this.pos += var2;
            return var4;
         } else {
            return this.readRawBytesSlowPath(var2, false);
         }
      }

      public ByteBuffer readByteBuffer() throws IOException {
         int var1 = this.readRawVarint32();
         int var2 = this.bufferSize;
         int var3 = this.pos;
         if (var1 <= var2 - var3 && var1 > 0) {
            ByteBuffer var4 = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, var3, var3 + var1));
            this.pos += var1;
            return var4;
         } else {
            return var1 == 0 ? Internal.EMPTY_BYTE_BUFFER : ByteBuffer.wrap(this.readRawBytesSlowPath(var1, true));
         }
      }

      public ByteString readBytes() throws IOException {
         int var3 = this.readRawVarint32();
         int var1 = this.bufferSize;
         int var2 = this.pos;
         if (var3 <= var1 - var2 && var3 > 0) {
            ByteString var4 = ByteString.copyFrom(this.buffer, var2, var3);
            this.pos += var3;
            return var4;
         } else {
            return var3 == 0 ? ByteString.EMPTY : this.readBytesSlowPath(var3);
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

      public <T extends MessageLite> T readGroup(int var1, Parser<T> var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            MessageLite var4 = (MessageLite)var2.parsePartialFrom((CodedInputStream)this, var3);
            this.checkLastTagWas(WireFormat.makeTag(var1, 4));
            --this.recursionDepth;
            return var4;
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public void readGroup(int var1, MessageLite.Builder var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            var2.mergeFrom((CodedInputStream)this, var3);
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
            MessageLite var4 = (MessageLite)var1.parsePartialFrom((CodedInputStream)this, var2);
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
            var1.mergeFrom((CodedInputStream)this, var2);
            this.checkLastTagWas(0);
            --this.recursionDepth;
            this.popLimit(var3);
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public byte readRawByte() throws IOException {
         if (this.pos == this.bufferSize) {
            this.refillBuffer(1);
         }

         byte[] var2 = this.buffer;
         int var1 = this.pos++;
         return var2[var1];
      }

      public byte[] readRawBytes(int var1) throws IOException {
         int var2 = this.pos;
         if (var1 <= this.bufferSize - var2 && var1 > 0) {
            var1 += var2;
            this.pos = var1;
            return Arrays.copyOfRange(this.buffer, var2, var1);
         } else {
            return this.readRawBytesSlowPath(var1, false);
         }
      }

      public int readRawLittleEndian32() throws IOException {
         int var2 = this.pos;
         int var1 = var2;
         if (this.bufferSize - var2 < 4) {
            this.refillBuffer(4);
            var1 = this.pos;
         }

         byte[] var5 = this.buffer;
         this.pos = var1 + 4;
         byte var6 = var5[var1];
         byte var3 = var5[var1 + 1];
         byte var4 = var5[var1 + 2];
         return (var5[var1 + 3] & 255) << 24 | var6 & 255 | (var3 & 255) << 8 | (var4 & 255) << 16;
      }

      public long readRawLittleEndian64() throws IOException {
         int var2 = this.pos;
         int var1 = var2;
         if (this.bufferSize - var2 < 8) {
            this.refillBuffer(8);
            var1 = this.pos;
         }

         byte[] var17 = this.buffer;
         this.pos = var1 + 8;
         long var9 = (long)var17[var1];
         long var15 = (long)var17[var1 + 1];
         long var11 = (long)var17[var1 + 2];
         long var5 = (long)var17[var1 + 3];
         long var3 = (long)var17[var1 + 4];
         long var13 = (long)var17[var1 + 5];
         long var7 = (long)var17[var1 + 6];
         return ((long)var17[var1 + 7] & 255L) << 56 | var9 & 255L | (var15 & 255L) << 8 | (var11 & 255L) << 16 | (var5 & 255L) << 24 | (var3 & 255L) << 32 | (var13 & 255L) << 40 | (var7 & 255L) << 48;
      }

      public int readRawVarint32() throws IOException {
         int var3 = this.pos;
         int var1 = this.bufferSize;
         if (var1 != var3) {
            byte[] var6 = this.buffer;
            int var2 = var3 + 1;
            byte var7 = var6[var3];
            if (var7 >= 0) {
               this.pos = var2;
               return var7;
            }

            if (var1 - var2 >= 9) {
               var1 = var2 + 1;
               var3 = var7 ^ var6[var2] << 7;
               if (var3 < 0) {
                  var2 = var3 ^ -128;
               } else {
                  var2 = var1 + 1;
                  var3 ^= var6[var1] << 14;
                  if (var3 >= 0) {
                     var3 ^= 16256;
                     var1 = var2;
                     var2 = var3;
                  } else {
                     var1 = var2 + 1;
                     var2 = var3 ^ var6[var2] << 21;
                     if (var2 < 0) {
                        var2 ^= -2080896;
                     } else {
                        int var4 = var1 + 1;
                        int var5 = var6[var1];
                        var3 = var2 ^ var5 << 28 ^ 266354560;
                        var2 = var3;
                        var1 = var4;
                        if (var5 < 0) {
                           var5 = var4 + 1;
                           var2 = var3;
                           var1 = var5;
                           if (var6[var4] < 0) {
                              var4 = var5 + 1;
                              var2 = var3;
                              var1 = var4;
                              if (var6[var5] < 0) {
                                 var5 = var4 + 1;
                                 var2 = var3;
                                 var1 = var5;
                                 if (var6[var4] < 0) {
                                    var4 = var5 + 1;
                                    var2 = var3;
                                    var1 = var4;
                                    if (var6[var5] < 0) {
                                       var1 = var4 + 1;
                                       var2 = var3;
                                       if (var6[var4] < 0) {
                                          return (int)this.readRawVarint64SlowPath();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.pos = var1;
               return var2;
            }
         }

         return (int)this.readRawVarint64SlowPath();
      }

      public long readRawVarint64() throws IOException {
         int var3 = this.pos;
         int var1 = this.bufferSize;
         if (var1 != var3) {
            byte[] var8 = this.buffer;
            int var2 = var3 + 1;
            byte var9 = var8[var3];
            if (var9 >= 0) {
               this.pos = var2;
               return (long)var9;
            }

            if (var1 - var2 >= 9) {
               long var4;
               label57: {
                  var1 = var2 + 1;
                  var3 = var9 ^ var8[var2] << 7;
                  if (var3 < 0) {
                     var2 = var3 ^ -128;
                  } else {
                     var2 = var1 + 1;
                     var3 ^= var8[var1] << 14;
                     if (var3 >= 0) {
                        var4 = (long)(var3 ^ 16256);
                        var1 = var2;
                        break label57;
                     }

                     var1 = var2 + 1;
                     var2 = var3 ^ var8[var2] << 21;
                     if (var2 >= 0) {
                        var4 = (long)var2;
                        var2 = var1 + 1;
                        var4 ^= (long)var8[var1] << 28;
                        long var6;
                        if (var4 >= 0L) {
                           var6 = 266354560L;
                           var1 = var2;
                        } else {
                           label67: {
                              var1 = var2 + 1;
                              var6 = var4 ^ (long)var8[var2] << 35;
                              if (var6 < 0L) {
                                 var4 = -34093383808L;
                              } else {
                                 var2 = var1 + 1;
                                 var4 = var6 ^ (long)var8[var1] << 42;
                                 if (var4 >= 0L) {
                                    var6 = 4363953127296L;
                                    var1 = var2;
                                    break label67;
                                 }

                                 var1 = var2 + 1;
                                 var6 = var4 ^ (long)var8[var2] << 49;
                                 if (var6 >= 0L) {
                                    var2 = var1 + 1;
                                    var4 = var6 ^ (long)var8[var1] << 56 ^ 71499008037633920L;
                                    if (var4 < 0L) {
                                       var1 = var2 + 1;
                                       if ((long)var8[var2] < 0L) {
                                          return this.readRawVarint64SlowPath();
                                       }
                                    } else {
                                       var1 = var2;
                                    }
                                    break label57;
                                 }

                                 var4 = -558586000294016L;
                              }

                              var4 ^= var6;
                              break label57;
                           }
                        }

                        var4 ^= var6;
                        break label57;
                     }

                     var2 ^= -2080896;
                  }

                  var4 = (long)var2;
               }

               this.pos = var1;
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
         int var3 = this.readRawVarint32();
         String var4;
         if (var3 > 0) {
            int var1 = this.bufferSize;
            int var2 = this.pos;
            if (var3 <= var1 - var2) {
               var4 = new String(this.buffer, var2, var3, Internal.UTF_8);
               this.pos += var3;
               return var4;
            }
         }

         if (var3 == 0) {
            return "";
         } else if (var3 <= this.bufferSize) {
            this.refillBuffer(var3);
            var4 = new String(this.buffer, this.pos, var3, Internal.UTF_8);
            this.pos += var3;
            return var4;
         } else {
            return new String(this.readRawBytesSlowPath(var3, false), Internal.UTF_8);
         }
      }

      public String readStringRequireUtf8() throws IOException {
         int var2 = this.readRawVarint32();
         int var1 = this.pos;
         int var3 = this.bufferSize;
         byte[] var4;
         if (var2 <= var3 - var1 && var2 > 0) {
            var4 = this.buffer;
            this.pos = var1 + var2;
         } else {
            if (var2 == 0) {
               return "";
            }

            if (var2 <= var3) {
               this.refillBuffer(var2);
               var4 = this.buffer;
               this.pos = var2 + 0;
            } else {
               var4 = this.readRawBytesSlowPath(var2, false);
            }

            var1 = 0;
         }

         return Utf8.decodeUtf8(var4, var1, var2);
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

      @Deprecated
      public void readUnknownGroup(int var1, MessageLite.Builder var2) throws IOException {
         this.readGroup(var1, var2, ExtensionRegistryLite.getEmptyRegistry());
      }

      public void resetSizeCounter() {
         this.totalBytesRetired = -this.pos;
      }

      public boolean skipField(int var1) throws IOException {
         int var2 = WireFormat.getTagWireType(var1);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 == 5) {
                           this.skipRawBytes(4);
                           return true;
                        } else {
                           throw InvalidProtocolBufferException.invalidWireType();
                        }
                     } else {
                        return false;
                     }
                  } else {
                     this.skipMessage();
                     this.checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(var1), 4));
                     return true;
                  }
               } else {
                  this.skipRawBytes(this.readRawVarint32());
                  return true;
               }
            } else {
               this.skipRawBytes(8);
               return true;
            }
         } else {
            this.skipRawVarint();
            return true;
         }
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

      public void skipMessage() throws IOException {
         int var1;
         do {
            var1 = this.readTag();
         } while(var1 != 0 && this.skipField(var1));

      }

      public void skipMessage(CodedOutputStream var1) throws IOException {
         int var2;
         do {
            var2 = this.readTag();
         } while(var2 != 0 && this.skipField(var2, var1));

      }

      public void skipRawBytes(int var1) throws IOException {
         int var3 = this.bufferSize;
         int var2 = this.pos;
         if (var1 <= var3 - var2 && var1 >= 0) {
            this.pos = var2 + var1;
         } else {
            this.skipRawBytesSlowPath(var1);
         }

      }

      private interface RefillCallback {
         void onRefill();
      }

      private class SkippedDataSink implements RefillCallback {
         private ByteArrayOutputStream byteArrayStream;
         private int lastPos;
         final StreamDecoder this$0;

         private SkippedDataSink(StreamDecoder var1) {
            this.this$0 = var1;
            this.lastPos = var1.pos;
         }

         ByteBuffer getSkippedData() {
            ByteArrayOutputStream var1 = this.byteArrayStream;
            if (var1 == null) {
               return ByteBuffer.wrap(this.this$0.buffer, this.lastPos, this.this$0.pos - this.lastPos);
            } else {
               var1.write(this.this$0.buffer, this.lastPos, this.this$0.pos);
               return ByteBuffer.wrap(this.byteArrayStream.toByteArray());
            }
         }

         public void onRefill() {
            if (this.byteArrayStream == null) {
               this.byteArrayStream = new ByteArrayOutputStream();
            }

            this.byteArrayStream.write(this.this$0.buffer, this.lastPos, this.this$0.pos - this.lastPos);
            this.lastPos = 0;
         }
      }
   }

   private static final class UnsafeDirectNioDecoder extends CodedInputStream {
      private final long address;
      private final ByteBuffer buffer;
      private int bufferSizeAfterLimit;
      private int currentLimit;
      private boolean enableAliasing;
      private final boolean immutable;
      private int lastTag;
      private long limit;
      private long pos;
      private long startPos;

      private UnsafeDirectNioDecoder(ByteBuffer var1, boolean var2) {
         super(null);
         this.currentLimit = Integer.MAX_VALUE;
         this.buffer = var1;
         long var3 = UnsafeUtil.addressOffset(var1);
         this.address = var3;
         this.limit = (long)var1.limit() + var3;
         var3 += (long)var1.position();
         this.pos = var3;
         this.startPos = var3;
         this.immutable = var2;
      }

      // $FF: synthetic method
      UnsafeDirectNioDecoder(ByteBuffer var1, boolean var2, Object var3) {
         this(var1, var2);
      }

      private int bufferPos(long var1) {
         return (int)(var1 - this.address);
      }

      static boolean isSupported() {
         return UnsafeUtil.hasUnsafeByteBufferOperations();
      }

      private void recomputeBufferSizeAfterLimit() {
         long var3 = this.limit + (long)this.bufferSizeAfterLimit;
         this.limit = var3;
         int var1 = (int)(var3 - this.startPos);
         int var2 = this.currentLimit;
         if (var1 > var2) {
            var1 -= var2;
            this.bufferSizeAfterLimit = var1;
            this.limit = var3 - (long)var1;
         } else {
            this.bufferSizeAfterLimit = 0;
         }

      }

      private int remaining() {
         return (int)(this.limit - this.pos);
      }

      private void skipRawVarint() throws IOException {
         if (this.remaining() >= 10) {
            this.skipRawVarintFastPath();
         } else {
            this.skipRawVarintSlowPath();
         }

      }

      private void skipRawVarintFastPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            long var2 = (long)(this.pos++);
            if (UnsafeUtil.getByte(var2) >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private void skipRawVarintSlowPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            if (this.readRawByte() >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private ByteBuffer slice(long var1, long var3) throws IOException {
         int var5 = this.buffer.position();
         int var6 = this.buffer.limit();

         ByteBuffer var7;
         try {
            this.buffer.position(this.bufferPos(var1));
            this.buffer.limit(this.bufferPos(var3));
            var7 = this.buffer.slice();
         } catch (IllegalArgumentException var10) {
            throw InvalidProtocolBufferException.truncatedMessage();
         } finally {
            this.buffer.position(var5);
            this.buffer.limit(var6);
         }

         return var7;
      }

      public void checkLastTagWas(int var1) throws InvalidProtocolBufferException {
         if (this.lastTag != var1) {
            throw InvalidProtocolBufferException.invalidEndTag();
         }
      }

      public void enableAliasing(boolean var1) {
         this.enableAliasing = var1;
      }

      public int getBytesUntilLimit() {
         int var1 = this.currentLimit;
         return var1 == Integer.MAX_VALUE ? -1 : var1 - this.getTotalBytesRead();
      }

      public int getLastTag() {
         return this.lastTag;
      }

      public int getTotalBytesRead() {
         return (int)(this.pos - this.startPos);
      }

      public boolean isAtEnd() throws IOException {
         boolean var1;
         if (this.pos == this.limit) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void popLimit(int var1) {
         this.currentLimit = var1;
         this.recomputeBufferSizeAfterLimit();
      }

      public int pushLimit(int var1) throws InvalidProtocolBufferException {
         if (var1 >= 0) {
            int var2 = var1 + this.getTotalBytesRead();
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

      public byte[] readByteArray() throws IOException {
         return this.readRawBytes(this.readRawVarint32());
      }

      public ByteBuffer readByteBuffer() throws IOException {
         int var1 = this.readRawVarint32();
         if (var1 > 0 && var1 <= this.remaining()) {
            long var2;
            long var4;
            if (!this.immutable && this.enableAliasing) {
               var2 = this.pos;
               var4 = (long)var1;
               ByteBuffer var7 = this.slice(var2, var2 + var4);
               this.pos += var4;
               return var7;
            } else {
               byte[] var6 = new byte[var1];
               var2 = this.pos;
               var4 = (long)var1;
               UnsafeUtil.copyMemory(var2, var6, 0L, var4);
               this.pos += var4;
               return ByteBuffer.wrap(var6);
            }
         } else if (var1 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public ByteString readBytes() throws IOException {
         int var1 = this.readRawVarint32();
         if (var1 > 0 && var1 <= this.remaining()) {
            long var2;
            long var4;
            if (this.immutable && this.enableAliasing) {
               var2 = this.pos;
               var4 = (long)var1;
               ByteBuffer var7 = this.slice(var2, var2 + var4);
               this.pos += var4;
               return ByteString.wrap(var7);
            } else {
               byte[] var6 = new byte[var1];
               var2 = this.pos;
               var4 = (long)var1;
               UnsafeUtil.copyMemory(var2, var6, 0L, var4);
               this.pos += var4;
               return ByteString.wrap(var6);
            }
         } else if (var1 == 0) {
            return ByteString.EMPTY;
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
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

      public <T extends MessageLite> T readGroup(int var1, Parser<T> var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            MessageLite var4 = (MessageLite)var2.parsePartialFrom((CodedInputStream)this, var3);
            this.checkLastTagWas(WireFormat.makeTag(var1, 4));
            --this.recursionDepth;
            return var4;
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public void readGroup(int var1, MessageLite.Builder var2, ExtensionRegistryLite var3) throws IOException {
         if (this.recursionDepth < this.recursionLimit) {
            ++this.recursionDepth;
            var2.mergeFrom((CodedInputStream)this, var3);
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
            MessageLite var4 = (MessageLite)var1.parsePartialFrom((CodedInputStream)this, var2);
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
            var1.mergeFrom((CodedInputStream)this, var2);
            this.checkLastTagWas(0);
            --this.recursionDepth;
            this.popLimit(var3);
         } else {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
         }
      }

      public byte readRawByte() throws IOException {
         long var1 = this.pos;
         if (var1 != this.limit) {
            this.pos = 1L + var1;
            return UnsafeUtil.getByte(var1);
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public byte[] readRawBytes(int var1) throws IOException {
         if (var1 >= 0 && var1 <= this.remaining()) {
            byte[] var6 = new byte[var1];
            long var4 = this.pos;
            long var2 = (long)var1;
            this.slice(var4, var4 + var2).get(var6);
            this.pos += var2;
            return var6;
         } else if (var1 <= 0) {
            if (var1 == 0) {
               return Internal.EMPTY_BYTE_ARRAY;
            } else {
               throw InvalidProtocolBufferException.negativeSize();
            }
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public int readRawLittleEndian32() throws IOException {
         long var4 = this.pos;
         if (this.limit - var4 >= 4L) {
            this.pos = 4L + var4;
            byte var2 = UnsafeUtil.getByte(var4);
            byte var1 = UnsafeUtil.getByte(1L + var4);
            byte var3 = UnsafeUtil.getByte(2L + var4);
            return (UnsafeUtil.getByte(var4 + 3L) & 255) << 24 | var2 & 255 | (var1 & 255) << 8 | (var3 & 255) << 16;
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public long readRawLittleEndian64() throws IOException {
         long var5 = this.pos;
         if (this.limit - var5 >= 8L) {
            this.pos = 8L + var5;
            long var13 = (long)UnsafeUtil.getByte(var5);
            long var7 = (long)UnsafeUtil.getByte(1L + var5);
            long var9 = (long)UnsafeUtil.getByte(2L + var5);
            long var11 = (long)UnsafeUtil.getByte(3L + var5);
            long var3 = (long)UnsafeUtil.getByte(4L + var5);
            long var15 = (long)UnsafeUtil.getByte(5L + var5);
            long var1 = (long)UnsafeUtil.getByte(6L + var5);
            return ((long)UnsafeUtil.getByte(var5 + 7L) & 255L) << 56 | var13 & 255L | (var7 & 255L) << 8 | (var9 & 255L) << 16 | (var11 & 255L) << 24 | (var3 & 255L) << 32 | (var15 & 255L) << 40 | (var1 & 255L) << 48;
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public int readRawVarint32() throws IOException {
         long var6 = this.pos;
         if (this.limit != var6) {
            long var4 = var6 + 1L;
            int var1 = UnsafeUtil.getByte(var6);
            if (var1 >= 0) {
               this.pos = var4;
               return var1;
            }

            if (this.limit - var4 >= 9L) {
               var6 = var4 + 1L;
               var1 ^= UnsafeUtil.getByte(var4) << 7;
               if (var1 < 0) {
                  var1 ^= -128;
                  var4 = var6;
               } else {
                  var4 = var6 + 1L;
                  var1 ^= UnsafeUtil.getByte(var6) << 14;
                  if (var1 >= 0) {
                     var1 ^= 16256;
                  } else {
                     long var8 = var4 + 1L;
                     var1 ^= UnsafeUtil.getByte(var4) << 21;
                     if (var1 < 0) {
                        var1 ^= -2080896;
                        var4 = var8;
                     } else {
                        var6 = var8 + 1L;
                        byte var3 = UnsafeUtil.getByte(var8);
                        int var2 = var1 ^ var3 << 28 ^ 266354560;
                        var1 = var2;
                        var4 = var6;
                        if (var3 < 0) {
                           var8 = var6 + 1L;
                           var1 = var2;
                           var4 = var8;
                           if (UnsafeUtil.getByte(var6) < 0) {
                              var6 = var8 + 1L;
                              var1 = var2;
                              var4 = var6;
                              if (UnsafeUtil.getByte(var8) < 0) {
                                 var8 = var6 + 1L;
                                 var1 = var2;
                                 var4 = var8;
                                 if (UnsafeUtil.getByte(var6) < 0) {
                                    var6 = var8 + 1L;
                                    var1 = var2;
                                    var4 = var6;
                                    if (UnsafeUtil.getByte(var8) < 0) {
                                       var4 = var6 + 1L;
                                       var1 = var2;
                                       if (UnsafeUtil.getByte(var6) < 0) {
                                          return (int)this.readRawVarint64SlowPath();
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.pos = var4;
               return var1;
            }
         }

         return (int)this.readRawVarint64SlowPath();
      }

      public long readRawVarint64() throws IOException {
         long var2 = this.pos;
         if (this.limit != var2) {
            long var4 = var2 + 1L;
            int var1 = UnsafeUtil.getByte(var2);
            if (var1 >= 0) {
               this.pos = var4;
               return (long)var1;
            }

            if (this.limit - var4 >= 9L) {
               label59: {
                  var2 = var4 + 1L;
                  var1 ^= UnsafeUtil.getByte(var4) << 7;
                  if (var1 < 0) {
                     var1 ^= -128;
                     var4 = var2;
                  } else {
                     var4 = var2 + 1L;
                     var1 ^= UnsafeUtil.getByte(var2) << 14;
                     if (var1 >= 0) {
                        var2 = (long)(var1 ^ 16256);
                        break label59;
                     }

                     var2 = var4 + 1L;
                     var1 ^= UnsafeUtil.getByte(var4) << 21;
                     if (var1 >= 0) {
                        long var6 = (long)var1;
                        var4 = var2 + 1L;
                        var6 ^= (long)UnsafeUtil.getByte(var2) << 28;
                        if (var6 >= 0L) {
                           var2 = 266354560L;
                        } else {
                           label69: {
                              var2 = var4 + 1L;
                              var6 ^= (long)UnsafeUtil.getByte(var4) << 35;
                              if (var6 < 0L) {
                                 var4 = -34093383808L;
                              } else {
                                 var4 = var2 + 1L;
                                 var6 ^= (long)UnsafeUtil.getByte(var2) << 42;
                                 if (var6 >= 0L) {
                                    var2 = 4363953127296L;
                                    break label69;
                                 }

                                 var2 = var4 + 1L;
                                 var6 ^= (long)UnsafeUtil.getByte(var4) << 49;
                                 if (var6 >= 0L) {
                                    long var8 = var2 + 1L;
                                    var6 = var6 ^ (long)UnsafeUtil.getByte(var2) << 56 ^ 71499008037633920L;
                                    var2 = var6;
                                    var4 = var8;
                                    if (var6 < 0L) {
                                       if ((long)UnsafeUtil.getByte(var8) < 0L) {
                                          return this.readRawVarint64SlowPath();
                                       }

                                       var4 = 1L + var8;
                                       var2 = var6;
                                    }
                                    break label59;
                                 }

                                 var4 = -558586000294016L;
                              }

                              var6 ^= var4;
                              var4 = var2;
                              var2 = var6;
                              break label59;
                           }
                        }

                        var2 ^= var6;
                        break label59;
                     }

                     var1 ^= -2080896;
                     var4 = var2;
                  }

                  var2 = (long)var1;
               }

               this.pos = var4;
               return var2;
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
         int var1 = this.readRawVarint32();
         if (var1 > 0 && var1 <= this.remaining()) {
            byte[] var6 = new byte[var1];
            long var2 = this.pos;
            long var4 = (long)var1;
            UnsafeUtil.copyMemory(var2, var6, 0L, var4);
            String var7 = new String(var6, Internal.UTF_8);
            this.pos += var4;
            return var7;
         } else if (var1 == 0) {
            return "";
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      public String readStringRequireUtf8() throws IOException {
         int var2 = this.readRawVarint32();
         if (var2 > 0 && var2 <= this.remaining()) {
            int var1 = this.bufferPos(this.pos);
            String var3 = Utf8.decodeUtf8(this.buffer, var1, var2);
            this.pos += (long)var2;
            return var3;
         } else if (var2 == 0) {
            return "";
         } else if (var2 <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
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

      @Deprecated
      public void readUnknownGroup(int var1, MessageLite.Builder var2) throws IOException {
         this.readGroup(var1, var2, ExtensionRegistryLite.getEmptyRegistry());
      }

      public void resetSizeCounter() {
         this.startPos = this.pos;
      }

      public boolean skipField(int var1) throws IOException {
         int var2 = WireFormat.getTagWireType(var1);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        if (var2 == 5) {
                           this.skipRawBytes(4);
                           return true;
                        } else {
                           throw InvalidProtocolBufferException.invalidWireType();
                        }
                     } else {
                        return false;
                     }
                  } else {
                     this.skipMessage();
                     this.checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(var1), 4));
                     return true;
                  }
               } else {
                  this.skipRawBytes(this.readRawVarint32());
                  return true;
               }
            } else {
               this.skipRawBytes(8);
               return true;
            }
         } else {
            this.skipRawVarint();
            return true;
         }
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

      public void skipMessage() throws IOException {
         int var1;
         do {
            var1 = this.readTag();
         } while(var1 != 0 && this.skipField(var1));

      }

      public void skipMessage(CodedOutputStream var1) throws IOException {
         int var2;
         do {
            var2 = this.readTag();
         } while(var2 != 0 && this.skipField(var2, var1));

      }

      public void skipRawBytes(int var1) throws IOException {
         if (var1 >= 0 && var1 <= this.remaining()) {
            this.pos += (long)var1;
         } else if (var1 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }
   }
}
