package com.squareup.wire;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 /2\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\tH\u0002J\u0006\u0010\u0018\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\tH\u0007J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\tJ%\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u001fH\u0087\bø\u0001\u0000¢\u0006\u0002\b J\b\u0010!\u001a\u00020\u000fH\u0002J\u0006\u0010\"\u001a\u00020\u000fJ\b\u0010#\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010$\u001a\u00020\u001cJ\u0006\u0010%\u001a\u00020\u000fJ\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010*\u001a\u00020\u000fJ\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\u0013J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u000fH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00060"},
   d2 = {"Lcom/squareup/wire/ProtoReader;", "", "source", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "bufferStack", "", "Lokio/Buffer;", "limit", "", "nextFieldEncoding", "Lcom/squareup/wire/FieldEncoding;", "pos", "pushedLimit", "recursionDepth", "", "state", "tag", "addUnknownField", "", "fieldEncoding", "value", "afterPackableScalar", "beforeLengthDelimitedScalar", "beginMessage", "endMessage", "token", "endMessageAndGetUnknownFields", "Lokio/ByteString;", "forEachTag", "tagHandler", "Lkotlin/Function1;", "-forEachTag", "internalReadVarint32", "nextTag", "peekFieldEncoding", "readBytes", "readFixed32", "readFixed64", "readString", "", "readUnknownField", "readVarint32", "readVarint64", "skip", "skipGroup", "expectedEndTag", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class ProtoReader {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int FIELD_ENCODING_MASK = 7;
   private static final int RECURSION_LIMIT = 65;
   private static final int STATE_END_GROUP = 4;
   private static final int STATE_FIXED32 = 5;
   private static final int STATE_FIXED64 = 1;
   private static final int STATE_LENGTH_DELIMITED = 2;
   private static final int STATE_PACKED_TAG = 7;
   private static final int STATE_START_GROUP = 3;
   private static final int STATE_TAG = 6;
   private static final int STATE_VARINT = 0;
   public static final int TAG_FIELD_ENCODING_BITS = 3;
   private final List<Buffer> bufferStack;
   private long limit;
   private FieldEncoding nextFieldEncoding;
   private long pos;
   private long pushedLimit;
   private int recursionDepth;
   private final BufferedSource source;
   private int state;
   private int tag;

   public ProtoReader(BufferedSource var1) {
      Intrinsics.checkNotNullParameter(var1, "source");
      super();
      this.source = var1;
      this.limit = Long.MAX_VALUE;
      this.state = 2;
      this.tag = -1;
      this.pushedLimit = -1L;
      this.bufferStack = (List)(new ArrayList());
   }

   private final void afterPackableScalar(int var1) throws IOException {
      if (this.state == var1) {
         this.state = 6;
      } else {
         long var4 = this.pos;
         long var2 = this.limit;
         if (var4 > var2) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Expected to end at ");
            var6.append(this.limit);
            var6.append(" but was ");
            var6.append(this.pos);
            throw (Throwable)(new IOException(var6.toString()));
         }

         if (var4 == var2) {
            this.limit = this.pushedLimit;
            this.pushedLimit = -1L;
            this.state = 6;
         } else {
            this.state = 7;
         }
      }

   }

   private final long beforeLengthDelimitedScalar() throws IOException {
      if (this.state == 2) {
         long var1 = this.limit - this.pos;
         this.source.require(var1);
         this.state = 6;
         this.pos = this.limit;
         this.limit = this.pushedLimit;
         this.pushedLimit = -1L;
         return var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected LENGTH_DELIMITED but was ");
         var3.append(this.state);
         throw (Throwable)(new ProtocolException(var3.toString()));
      }
   }

   private final int internalReadVarint32() {
      this.source.require(1L);
      ++this.pos;
      int var1 = this.source.readByte();
      if (var1 >= 0) {
         return var1;
      } else {
         var1 &= 127;
         this.source.require(1L);
         ++this.pos;
         int var2 = this.source.readByte();
         if (var2 >= 0) {
            var2 <<= 7;
         } else {
            var1 |= (var2 & 127) << 7;
            this.source.require(1L);
            ++this.pos;
            byte var4 = this.source.readByte();
            if (var4 >= 0) {
               var2 = var4 << 14;
            } else {
               var1 |= (var4 & 127) << 14;
               this.source.require(1L);
               ++this.pos;
               var4 = this.source.readByte();
               if (var4 < 0) {
                  this.source.require(1L);
                  ++this.pos;
                  byte var3 = this.source.readByte();
                  var2 = var1 | (var4 & 127) << 21 | var3 << 28;
                  var1 = var2;
                  if (var3 < 0) {
                     for(var1 = 0; var1 <= 4; ++var1) {
                        this.source.require(1L);
                        ++this.pos;
                        if (this.source.readByte() >= 0) {
                           return var2;
                        }
                     }

                     throw (Throwable)(new ProtocolException("Malformed VARINT"));
                  }

                  return var1;
               }

               var2 = var4 << 21;
            }
         }

         var1 |= var2;
         return var1;
      }
   }

   private final void skipGroup(int var1) {
      while(true) {
         if (this.pos < this.limit && !this.source.exhausted()) {
            int var3 = this.internalReadVarint32();
            if (var3 != 0) {
               int var2 = var3 >> 3;
               var3 &= 7;
               if (var3 != 0) {
                  if (var3 != 1) {
                     if (var3 != 2) {
                        if (var3 != 3) {
                           if (var3 != 4) {
                              if (var3 == 5) {
                                 this.state = 5;
                                 this.readFixed32();
                                 continue;
                              }

                              StringBuilder var8 = new StringBuilder();
                              var8.append("Unexpected field encoding: ");
                              var8.append(var3);
                              throw (Throwable)(new ProtocolException(var8.toString()));
                           }

                           if (var2 == var1) {
                              return;
                           }

                           throw (Throwable)(new ProtocolException("Unexpected end group"));
                        }

                        this.skipGroup(var2);
                        continue;
                     }

                     var2 = this.internalReadVarint32();
                     long var6 = this.pos;
                     long var4 = (long)var2;
                     this.pos = var6 + var4;
                     this.source.skip(var4);
                     continue;
                  }

                  this.state = 1;
                  this.readFixed64();
                  continue;
               }

               this.state = 0;
               this.readVarint64();
               continue;
            }

            throw (Throwable)(new ProtocolException("Unexpected tag 0"));
         }

         throw (Throwable)(new EOFException());
      }
   }

   public final ByteString _forEachTag/* $FF was: -forEachTag*/(Function1<? super Integer, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "tagHandler");
      long var3 = this.beginMessage();

      while(true) {
         int var2 = this.nextTag();
         if (var2 == -1) {
            return this.endMessageAndGetUnknownFields(var3);
         }

         var1.invoke(var2);
      }
   }

   public final void addUnknownField(int var1, FieldEncoding var2, Object var3) {
      Intrinsics.checkNotNullParameter(var2, "fieldEncoding");
      ProtoWriter var4 = new ProtoWriter((BufferedSink)this.bufferStack.get(this.recursionDepth - 1));
      ProtoAdapter var5 = var2.rawProtoAdapter();
      Objects.requireNonNull(var5, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
      var5.encodeWithTag(var4, var1, var3);
   }

   public final long beginMessage() throws IOException {
      boolean var1;
      if (this.state == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         int var4 = this.recursionDepth + 1;
         this.recursionDepth = var4;
         if (var4 <= 65) {
            if (var4 > this.bufferStack.size()) {
               ((Collection)this.bufferStack).add(new Buffer());
            }

            long var2 = this.pushedLimit;
            this.pushedLimit = -1L;
            this.state = 6;
            return var2;
         } else {
            throw (Throwable)(new IOException("Wire recursion limit exceeded"));
         }
      } else {
         throw (Throwable)(new IllegalStateException("Unexpected call to beginMessage()".toString()));
      }
   }

   @Deprecated(
      level = DeprecationLevel.WARNING,
      message = "prefer endMessageAndGetUnknownFields()",
      replaceWith = @ReplaceWith(
   expression = "endMessageAndGetUnknownFields(token)",
   imports = {}
)
   )
   public final void endMessage(long var1) throws IOException {
      this.endMessageAndGetUnknownFields(var1);
   }

   public final ByteString endMessageAndGetUnknownFields(long var1) throws IOException {
      int var3 = this.state;
      boolean var4 = true;
      boolean var7;
      if (var3 == 6) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (!var7) {
         throw (Throwable)(new IllegalStateException("Unexpected call to endMessage()".toString()));
      } else {
         int var5 = this.recursionDepth - 1;
         this.recursionDepth = var5;
         if (var5 >= 0 && this.pushedLimit == -1L) {
            var7 = var4;
         } else {
            var7 = false;
         }

         if (var7) {
            if (this.pos != this.limit && var5 != 0) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Expected to end at ");
               var9.append(this.limit);
               var9.append(" but was ");
               var9.append(this.pos);
               throw (Throwable)(new IOException(var9.toString()));
            } else {
               this.limit = var1;
               Buffer var6 = (Buffer)this.bufferStack.get(var5);
               ByteString var8;
               if (var6.size() > 0L) {
                  var8 = var6.readByteString();
               } else {
                  var8 = ByteString.EMPTY;
               }

               return var8;
            }
         } else {
            throw (Throwable)(new IllegalStateException("No corresponding call to beginMessage()".toString()));
         }
      }
   }

   public final int nextTag() throws IOException {
      int var1 = this.state;
      if (var1 == 7) {
         this.state = 2;
         return this.tag;
      } else if (var1 != 6) {
         throw (Throwable)(new IllegalStateException("Unexpected call to nextTag()"));
      } else {
         while(this.pos < this.limit && !this.source.exhausted()) {
            int var2 = this.internalReadVarint32();
            if (var2 == 0) {
               throw (Throwable)(new ProtocolException("Unexpected tag 0"));
            }

            var1 = var2 >> 3;
            this.tag = var1;
            var2 &= 7;
            if (var2 == 0) {
               this.nextFieldEncoding = FieldEncoding.VARINT;
               this.state = 0;
               return this.tag;
            }

            if (var2 == 1) {
               this.nextFieldEncoding = FieldEncoding.FIXED64;
               this.state = 1;
               return this.tag;
            }

            StringBuilder var7;
            if (var2 == 2) {
               this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
               this.state = 2;
               var1 = this.internalReadVarint32();
               if (var1 >= 0) {
                  if (this.pushedLimit == -1L) {
                     long var3 = this.limit;
                     this.pushedLimit = var3;
                     long var5 = this.pos + (long)var1;
                     this.limit = var5;
                     if (var5 <= var3) {
                        return this.tag;
                     }

                     throw (Throwable)(new EOFException());
                  }

                  throw (Throwable)(new IllegalStateException());
               }

               var7 = new StringBuilder();
               var7.append("Negative length: ");
               var7.append(var1);
               throw (Throwable)(new ProtocolException(var7.toString()));
            }

            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 == 5) {
                     this.nextFieldEncoding = FieldEncoding.FIXED32;
                     this.state = 5;
                     return this.tag;
                  }

                  var7 = new StringBuilder();
                  var7.append("Unexpected field encoding: ");
                  var7.append(var2);
                  throw (Throwable)(new ProtocolException(var7.toString()));
               }

               throw (Throwable)(new ProtocolException("Unexpected end group"));
            }

            this.skipGroup(var1);
         }

         return -1;
      }
   }

   public final FieldEncoding peekFieldEncoding() {
      return this.nextFieldEncoding;
   }

   public final ByteString readBytes() throws IOException {
      long var1 = this.beforeLengthDelimitedScalar();
      this.source.require(var1);
      return this.source.readByteString(var1);
   }

   public final int readFixed32() throws IOException {
      int var1 = this.state;
      if (var1 != 5 && var1 != 2) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Expected FIXED32 or LENGTH_DELIMITED but was ");
         var2.append(this.state);
         throw (Throwable)(new ProtocolException(var2.toString()));
      } else {
         this.source.require(4L);
         this.pos += (long)4;
         var1 = this.source.readIntLe();
         this.afterPackableScalar(5);
         return var1;
      }
   }

   public final long readFixed64() throws IOException {
      int var1 = this.state;
      if (var1 != 1 && var1 != 2) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Expected FIXED64 or LENGTH_DELIMITED but was ");
         var4.append(this.state);
         throw (Throwable)(new ProtocolException(var4.toString()));
      } else {
         this.source.require(8L);
         this.pos += (long)8;
         long var2 = this.source.readLongLe();
         this.afterPackableScalar(1);
         return var2;
      }
   }

   public final String readString() throws IOException {
      long var1 = this.beforeLengthDelimitedScalar();
      this.source.require(var1);
      return this.source.readUtf8(var1);
   }

   public final void readUnknownField(int var1) {
      FieldEncoding var2 = this.peekFieldEncoding();
      Intrinsics.checkNotNull(var2);
      this.addUnknownField(var1, var2, var2.rawProtoAdapter().decode(this));
   }

   public final int readVarint32() throws IOException {
      int var1 = this.state;
      if (var1 != 0 && var1 != 2) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Expected VARINT or LENGTH_DELIMITED but was ");
         var2.append(this.state);
         throw (Throwable)(new ProtocolException(var2.toString()));
      } else {
         var1 = this.internalReadVarint32();
         this.afterPackableScalar(0);
         return var1;
      }
   }

   public final long readVarint64() throws IOException {
      int var1 = this.state;
      if (var1 != 0 && var1 != 2) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Expected VARINT or LENGTH_DELIMITED but was ");
         var5.append(this.state);
         throw (Throwable)(new ProtocolException(var5.toString()));
      } else {
         long var3 = 0L;

         for(var1 = 0; var1 < 64; var1 += 7) {
            this.source.require(1L);
            ++this.pos;
            byte var2 = this.source.readByte();
            var3 |= (long)(var2 & 127) << var1;
            if ((var2 & 128) == 0) {
               this.afterPackableScalar(0);
               return var3;
            }
         }

         throw (Throwable)(new ProtocolException("WireInput encountered a malformed varint"));
      }
   }

   public final void skip() throws IOException {
      int var1 = this.state;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 5) {
                  throw (Throwable)(new IllegalStateException("Unexpected call to skip()"));
               }

               this.readFixed32();
            } else {
               long var2 = this.beforeLengthDelimitedScalar();
               this.source.skip(var2);
            }
         } else {
            this.readFixed64();
         }
      } else {
         this.readVarint64();
      }

   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000f"},
      d2 = {"Lcom/squareup/wire/ProtoReader$Companion;", "", "()V", "FIELD_ENCODING_MASK", "", "RECURSION_LIMIT", "STATE_END_GROUP", "STATE_FIXED32", "STATE_FIXED64", "STATE_LENGTH_DELIMITED", "STATE_PACKED_TAG", "STATE_START_GROUP", "STATE_TAG", "STATE_VARINT", "TAG_FIELD_ENCODING_BITS", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
