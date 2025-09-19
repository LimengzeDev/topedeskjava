package com.squareup.wire;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.ByteString;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/squareup/wire/ProtoWriter;", "", "sink", "Lokio/BufferedSink;", "(Lokio/BufferedSink;)V", "writeBytes", "", "value", "Lokio/ByteString;", "writeFixed32", "", "writeFixed64", "", "writeSignedVarint32", "writeSignedVarint32$wire_runtime", "writeString", "", "writeTag", "fieldNumber", "fieldEncoding", "Lcom/squareup/wire/FieldEncoding;", "writeVarint32", "writeVarint64", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class ProtoWriter {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final BufferedSink sink;

   public ProtoWriter(BufferedSink var1) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      super();
      this.sink = var1;
   }

   public final void writeBytes(ByteString var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "value");
      this.sink.write(var1);
   }

   public final void writeFixed32(int var1) throws IOException {
      this.sink.writeIntLe(var1);
   }

   public final void writeFixed64(long var1) throws IOException {
      this.sink.writeLongLe(var1);
   }

   public final void writeSignedVarint32$wire_runtime(int var1) throws IOException {
      if (var1 >= 0) {
         this.writeVarint32(var1);
      } else {
         this.writeVarint64((long)var1);
      }

   }

   public final void writeString(String var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "value");
      this.sink.writeUtf8(var1);
   }

   public final void writeTag(int var1, FieldEncoding var2) throws IOException {
      Intrinsics.checkNotNullParameter(var2, "fieldEncoding");
      this.writeVarint32(Companion.makeTag(var1, var2));
   }

   public final void writeVarint32(int var1) throws IOException {
      while((var1 & -128) != 0) {
         this.sink.writeByte(var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.sink.writeByte(var1);
   }

   public final void writeVarint64(long var1) throws IOException {
      while((-128L & var1) != 0L) {
         this.sink.writeByte((int)var1 & 127 | 128);
         var1 >>>= 7;
      }

      this.sink.writeByte((int)var1);
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0000¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0000¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0010J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0002\b\u001b¨\u0006\u001c"},
      d2 = {"Lcom/squareup/wire/ProtoWriter$Companion;", "", "()V", "decodeZigZag32", "", "n", "decodeZigZag32$wire_runtime", "decodeZigZag64", "", "decodeZigZag64$wire_runtime", "encodeZigZag32", "encodeZigZag32$wire_runtime", "encodeZigZag64", "encodeZigZag64$wire_runtime", "int32Size", "value", "int32Size$wire_runtime", "makeTag", "fieldNumber", "fieldEncoding", "Lcom/squareup/wire/FieldEncoding;", "tagSize", "tag", "tagSize$wire_runtime", "varint32Size", "varint32Size$wire_runtime", "varint64Size", "varint64Size$wire_runtime", "wire-runtime"},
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

      private final int makeTag(int var1, FieldEncoding var2) {
         return var1 << 3 | var2.getValue$wire_runtime();
      }

      public final int decodeZigZag32$wire_runtime(int var1) {
         return -(var1 & 1) ^ var1 >>> 1;
      }

      public final long decodeZigZag64$wire_runtime(long var1) {
         return -(var1 & 1L) ^ var1 >>> 1;
      }

      public final int encodeZigZag32$wire_runtime(int var1) {
         return var1 >> 31 ^ var1 << 1;
      }

      public final long encodeZigZag64$wire_runtime(long var1) {
         return var1 >> 63 ^ var1 << 1;
      }

      public final int int32Size$wire_runtime(int var1) {
         if (var1 >= 0) {
            Companion var2 = (Companion)this;
            var1 = this.varint32Size$wire_runtime(var1);
         } else {
            var1 = 10;
         }

         return var1;
      }

      public final int tagSize$wire_runtime(int var1) {
         Companion var2 = (Companion)this;
         return this.varint32Size$wire_runtime(this.makeTag(var1, FieldEncoding.VARINT));
      }

      public final int varint32Size$wire_runtime(int var1) {
         if ((var1 & -128) == 0) {
            return 1;
         } else if ((var1 & -16384) == 0) {
            return 2;
         } else if ((-2097152 & var1) == 0) {
            return 3;
         } else {
            byte var2;
            if ((var1 & -268435456) == 0) {
               var2 = 4;
            } else {
               var2 = 5;
            }

            return var2;
         }
      }

      public final int varint64Size$wire_runtime(long var1) {
         if ((-128L & var1) == 0L) {
            return 1;
         } else if ((-16384L & var1) == 0L) {
            return 2;
         } else if ((-2097152L & var1) == 0L) {
            return 3;
         } else if ((-268435456L & var1) == 0L) {
            return 4;
         } else if ((-34359738368L & var1) == 0L) {
            return 5;
         } else if ((-4398046511104L & var1) == 0L) {
            return 6;
         } else if ((-562949953421312L & var1) == 0L) {
            return 7;
         } else if ((-72057594037927936L & var1) == 0L) {
            return 8;
         } else {
            byte var3;
            if ((var1 & Long.MIN_VALUE) == 0L) {
               var3 = 9;
            } else {
               var3 = 10;
            }

            return var3;
         }
      }
   }
}
