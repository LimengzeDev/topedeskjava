package com.squareup.wire;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Utf8;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000\u001a\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0000\u001a\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0000\u001a\u0012\u0010\u000b\u001a\f\u0012\b\u0012\u00060\fj\u0002`\r0\u0005H\u0000\u001a\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0000\u001a\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0000\u001a\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005H\u0000\u001a\u0012\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0016j\u0002`\u00170\u0005H\u0000\u001a\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0000\u001aC\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u001c\u0012\u0004\u0012\u0002H\u001d0\u001b0\u0005\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u00052\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u0005H\u0080\b\u001a\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0000\u001a\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0000\u001a\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0005H\u0000\u001a\u0014\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010'0\u0005H\u0000\u001a\u001a\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0002\b\u0003\u0018\u00010\u001b0\u0005H\u0000\u001a\u0010\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u0005H\u0000\u001a\u0010\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u0005H\u0000\u001a\u001c\u0010-\u001a\u00020%\"\u0004\b\u0000\u0010.2\u0006\u0010/\u001a\u0002H.H\u0080\b¢\u0006\u0002\u00100\u001a\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005H\u0000\u001a0\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H40\u0005\"\b\b\u0000\u00104*\u00020,2\f\u00105\u001a\b\u0012\u0004\u0012\u0002H40\u00052\u0006\u00106\u001a\u00020%H\u0000\u001a%\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H.0'0\u0005\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u0005H\u0080\b\u001a%\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H.0'0\u0005\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u0005H\u0080\b\u001a&\u00109\u001a\u0002H.\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010:\u001a\u00020;H\u0080\b¢\u0006\u0002\u0010<\u001a&\u00109\u001a\u0002H.\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010=\u001a\u00020>H\u0080\b¢\u0006\u0002\u0010?\u001a&\u00109\u001a\u0002H.\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010:\u001a\u00020\bH\u0080\b¢\u0006\u0002\u0010@\u001a&\u0010A\u001a\u00020;\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010/\u001a\u0002H.H\u0080\b¢\u0006\u0002\u0010B\u001a.\u0010A\u001a\u00020\u000f\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010C\u001a\u00020D2\u0006\u0010/\u001a\u0002H.H\u0080\b¢\u0006\u0002\u0010E\u001a&\u0010F\u001a\u00020\b\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010/\u001a\u0002H.H\u0080\b¢\u0006\u0002\u0010G\u001a8\u0010H\u001a\u00020\u000f\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00012\b\u0010/\u001a\u0004\u0018\u0001H.H\u0080\b¢\u0006\u0002\u0010L\u001a0\u0010M\u001a\u00020\u0001\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010K\u001a\u00020\u00012\b\u0010/\u001a\u0004\u0018\u0001H.H\u0080\b¢\u0006\u0002\u0010N\u001a%\u0010O\u001a\u0006\u0012\u0002\b\u00030\u0005\"\u0004\b\u0000\u0010.*\b\u0012\u0004\u0012\u0002H.0\u00052\u0006\u0010P\u001a\u00020QH\u0080\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006R"},
   d2 = {"FIXED_32_SIZE", "", "FIXED_64_SIZE", "FIXED_BOOL_SIZE", "commonBool", "Lcom/squareup/wire/ProtoAdapter;", "", "commonBytes", "Lokio/ByteString;", "commonDouble", "", "commonDuration", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "commonEmpty", "", "commonFixed32", "commonFixed64", "", "commonFloat", "", "commonInstant", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "commonInt32", "commonInt64", "commonNewMapAdapter", "", "K", "V", "keyAdapter", "valueAdapter", "commonSfixed32", "commonSfixed64", "commonSint32", "commonSint64", "commonString", "", "commonStructList", "", "commonStructMap", "commonStructNull", "", "commonStructValue", "", "commonToString", "E", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "commonUint32", "commonUint64", "commonWrapper", "T", "delegate", "typeUrl", "commonCreatePacked", "commonCreateRepeated", "commonDecode", "bytes", "", "(Lcom/squareup/wire/ProtoAdapter;[B)Ljava/lang/Object;", "source", "Lokio/BufferedSource;", "(Lcom/squareup/wire/ProtoAdapter;Lokio/BufferedSource;)Ljava/lang/Object;", "(Lcom/squareup/wire/ProtoAdapter;Lokio/ByteString;)Ljava/lang/Object;", "commonEncode", "(Lcom/squareup/wire/ProtoAdapter;Ljava/lang/Object;)[B", "sink", "Lokio/BufferedSink;", "(Lcom/squareup/wire/ProtoAdapter;Lokio/BufferedSink;Ljava/lang/Object;)V", "commonEncodeByteString", "(Lcom/squareup/wire/ProtoAdapter;Ljava/lang/Object;)Lokio/ByteString;", "commonEncodeWithTag", "writer", "Lcom/squareup/wire/ProtoWriter;", "tag", "(Lcom/squareup/wire/ProtoAdapter;Lcom/squareup/wire/ProtoWriter;ILjava/lang/Object;)V", "commonEncodedSizeWithTag", "(Lcom/squareup/wire/ProtoAdapter;ILjava/lang/Object;)I", "commonWithLabel", "label", "Lcom/squareup/wire/WireField$Label;", "wire-runtime"},
   k = 2,
   mv = {1, 4, 0}
)
public final class ProtoAdapterKt {
   private static final int FIXED_32_SIZE = 4;
   private static final int FIXED_64_SIZE = 8;
   private static final int FIXED_BOOL_SIZE = 1;

   public static final ProtoAdapter<Boolean> commonBool() {
      return (ProtoAdapter)(new ProtoAdapter<Boolean>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Boolean.TYPE), (String)null, Syntax.PROTO_2, false) {
         public Boolean decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            int var2 = var1.readVarint32();
            boolean var3 = true;
            if (var2 != 0) {
               if (var2 != 1) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Invalid boolean value 0x");
                  String var4 = Integer.toString(var2, CharsKt.checkRadix(16));
                  Intrinsics.checkNotNullExpressionValue(var4, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                  var5.append(StringsKt.padStart(var4, 2, '0'));
                  throw (Throwable)(new IOException(var5.toString()));
               }
            } else {
               var3 = false;
            }

            return var3;
         }

         public void encode(ProtoWriter var1, boolean var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint32(var2);
         }

         public int encodedSize(boolean var1) {
            return 1;
         }

         public Boolean redact(boolean var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<ByteString> commonBytes() {
      return (ProtoAdapter)(new ProtoAdapter<ByteString>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(ByteString.class), (String)null, Syntax.PROTO_2, ByteString.EMPTY) {
         public ByteString decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readBytes();
         }

         public void encode(ProtoWriter var1, ByteString var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
            var1.writeBytes(var2);
         }

         public int encodedSize(ByteString var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return var1.size();
         }

         public ByteString redact(ByteString var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final <E> ProtoAdapter<List<E>> commonCreatePacked(ProtoAdapter<E> var0) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonCreatePacked");
      boolean var1;
      if (var0.getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return (ProtoAdapter)(new PackedProtoAdapter(var0));
      } else {
         throw (Throwable)(new IllegalArgumentException("Unable to pack a length-delimited type.".toString()));
      }
   }

   public static final <E> ProtoAdapter<List<E>> commonCreateRepeated(ProtoAdapter<E> var0) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonCreateRepeated");
      return (ProtoAdapter)(new RepeatedProtoAdapter(var0));
   }

   public static final <E> E commonDecode(ProtoAdapter<E> var0, BufferedSource var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonDecode");
      Intrinsics.checkNotNullParameter(var1, "source");
      return var0.decode(new ProtoReader(var1));
   }

   public static final <E> E commonDecode(ProtoAdapter<E> var0, ByteString var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonDecode");
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return var0.decode((BufferedSource)(new Buffer()).write(var1));
   }

   public static final <E> E commonDecode(ProtoAdapter<E> var0, byte[] var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonDecode");
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return var0.decode((BufferedSource)(new Buffer()).write(var1));
   }

   public static final ProtoAdapter<Double> commonDouble() {
      return (ProtoAdapter)(new ProtoAdapter<Double>(FieldEncoding.FIXED64, Reflection.getOrCreateKotlinClass(Double.TYPE), (String)null, Syntax.PROTO_2, 0.0) {
         public Double decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            DoubleCompanionObject var2 = DoubleCompanionObject.INSTANCE;
            return Double.longBitsToDouble(var1.readFixed64());
         }

         public void encode(ProtoWriter var1, double var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeFixed64(Double.doubleToLongBits(var2));
         }

         public int encodedSize(double var1) {
            return 8;
         }

         public Double redact(double var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Duration> commonDuration() {
      return (ProtoAdapter)(new ProtoAdapter<Duration>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Duration.class), "type.googleapis.com/google.protobuf.Duration", Syntax.PROTO_3) {
         private final int getSameSignNanos(Duration var1) {
            int var2;
            if (var1.getSeconds() < 0L && var1.getNano() != 0) {
               var2 = var1.getNano() - 1000000000;
            } else {
               var2 = var1.getNano();
            }

            return var2;
         }

         private final long getSameSignSeconds(Duration var1) {
            long var2;
            if (var1.getSeconds() < 0L && var1.getNano() != 0) {
               var2 = var1.getSeconds() + 1L;
            } else {
               var2 = var1.getSeconds();
            }

            return var2;
         }

         public Duration decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            long var6 = var1.beginMessage();
            long var4 = 0L;
            int var2 = 0;

            while(true) {
               int var3 = var1.nextTag();
               if (var3 == -1) {
                  var1.endMessageAndGetUnknownFields(var6);
                  Duration var8 = Duration.ofSeconds(var4, (long)var2);
                  Intrinsics.checkNotNullExpressionValue(var8, "Duration.ofSeconds(seconds, nano)");
                  return var8;
               }

               if (var3 != 1) {
                  if (var3 != 2) {
                     var1.readUnknownField(var3);
                  } else {
                     var2 = ((Number)ProtoAdapter.INT32.decode(var1)).intValue();
                  }
               } else {
                  var4 = ((Number)ProtoAdapter.INT64.decode(var1)).longValue();
               }
            }
         }

         public void encode(ProtoWriter var1, Duration var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
            long var4 = this.getSameSignSeconds(var2);
            if (var4 != 0L) {
               ProtoAdapter.INT64.encodeWithTag(var1, 1, var4);
            }

            int var3 = this.getSameSignNanos(var2);
            if (var3 != 0) {
               ProtoAdapter.INT32.encodeWithTag(var1, 2, var3);
            }

         }

         public int encodedSize(Duration var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            long var5 = this.getSameSignSeconds(var1);
            int var2 = 0;
            if (var5 != 0L) {
               var2 = 0 + ProtoAdapter.INT64.encodedSizeWithTag(1, var5);
            }

            int var4 = this.getSameSignNanos(var1);
            int var3 = var2;
            if (var4 != 0) {
               var3 = var2 + ProtoAdapter.INT32.encodedSizeWithTag(2, var4);
            }

            return var3;
         }

         public Duration redact(Duration var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return var1;
         }
      });
   }

   public static final ProtoAdapter<Unit> commonEmpty() {
      return (ProtoAdapter)(new ProtoAdapter<Unit>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Unit.class), "type.googleapis.com/google.protobuf.Empty", Syntax.PROTO_3) {
         public void decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            long var3 = var1.beginMessage();

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessageAndGetUnknownFields(var3);
                  return;
               }

               var1.readUnknownField(var2);
            }
         }

         public void encode(ProtoWriter var1, Unit var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
         }

         public int encodedSize(Unit var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return 0;
         }

         public void redact(Unit var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
         }
      });
   }

   public static final <E> void commonEncode(ProtoAdapter<E> var0, BufferedSink var1, E var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonEncode");
      Intrinsics.checkNotNullParameter(var1, "sink");
      var0.encode(new ProtoWriter(var1), var2);
   }

   public static final <E> byte[] commonEncode(ProtoAdapter<E> var0, E var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonEncode");
      Buffer var2 = new Buffer();
      var0.encode((BufferedSink)var2, var1);
      return var2.readByteArray();
   }

   public static final <E> ByteString commonEncodeByteString(ProtoAdapter<E> var0, E var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonEncodeByteString");
      Buffer var2 = new Buffer();
      var0.encode((BufferedSink)var2, var1);
      return var2.readByteString();
   }

   public static final <E> void commonEncodeWithTag(ProtoAdapter<E> var0, ProtoWriter var1, int var2, E var3) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonEncodeWithTag");
      Intrinsics.checkNotNullParameter(var1, "writer");
      if (var3 != null) {
         var1.writeTag(var2, var0.getFieldEncoding$wire_runtime());
         if (var0.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) {
            var1.writeVarint32(var0.encodedSize(var3));
         }

         var0.encode(var1, var3);
      }
   }

   public static final <E> int commonEncodedSizeWithTag(ProtoAdapter<E> var0, int var1, E var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonEncodedSizeWithTag");
      if (var2 == null) {
         return 0;
      } else {
         int var4 = var0.encodedSize(var2);
         int var3 = var4;
         if (var0.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) {
            var3 = var4 + ProtoWriter.Companion.varint32Size$wire_runtime(var4);
         }

         return var3 + ProtoWriter.Companion.tagSize$wire_runtime(var1);
      }
   }

   public static final ProtoAdapter<Integer> commonFixed32() {
      return (ProtoAdapter)(new ProtoAdapter<Integer>(FieldEncoding.FIXED32, Reflection.getOrCreateKotlinClass(Integer.TYPE), (String)null, Syntax.PROTO_2, 0) {
         public Integer decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readFixed32();
         }

         public void encode(ProtoWriter var1, int var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeFixed32(var2);
         }

         public int encodedSize(int var1) {
            return 4;
         }

         public Integer redact(int var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Long> commonFixed64() {
      return (ProtoAdapter)(new ProtoAdapter<Long>(FieldEncoding.FIXED64, Reflection.getOrCreateKotlinClass(Long.TYPE), (String)null, Syntax.PROTO_2, 0L) {
         public Long decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readFixed64();
         }

         public void encode(ProtoWriter var1, long var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeFixed64(var2);
         }

         public int encodedSize(long var1) {
            return 8;
         }

         public Long redact(long var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Float> commonFloat() {
      return (ProtoAdapter)(new ProtoAdapter<Float>(FieldEncoding.FIXED32, Reflection.getOrCreateKotlinClass(Float.TYPE), (String)null, Syntax.PROTO_2, 0.0F) {
         public Float decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            FloatCompanionObject var2 = FloatCompanionObject.INSTANCE;
            return Float.intBitsToFloat(var1.readFixed32());
         }

         public void encode(ProtoWriter var1, float var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeFixed32(Float.floatToIntBits(var2));
         }

         public int encodedSize(float var1) {
            return 4;
         }

         public Float redact(float var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Instant> commonInstant() {
      return (ProtoAdapter)(new ProtoAdapter<Instant>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Instant.class), "type.googleapis.com/google.protobuf.Timestamp", Syntax.PROTO_3) {
         public Instant decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            long var6 = var1.beginMessage();
            long var4 = 0L;
            int var2 = 0;

            while(true) {
               int var3 = var1.nextTag();
               if (var3 == -1) {
                  var1.endMessageAndGetUnknownFields(var6);
                  Instant var8 = Instant.ofEpochSecond(var4, (long)var2);
                  Intrinsics.checkNotNullExpressionValue(var8, "Instant.ofEpochSecond(epochSecond, nano)");
                  return var8;
               }

               if (var3 != 1) {
                  if (var3 != 2) {
                     var1.readUnknownField(var3);
                  } else {
                     var2 = ((Number)ProtoAdapter.INT32.decode(var1)).intValue();
                  }
               } else {
                  var4 = ((Number)ProtoAdapter.INT64.decode(var1)).longValue();
               }
            }
         }

         public void encode(ProtoWriter var1, Instant var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
            long var4 = var2.getEpochSecond();
            if (var4 != 0L) {
               ProtoAdapter.INT64.encodeWithTag(var1, 1, var4);
            }

            int var3 = var2.getNano();
            if (var3 != 0) {
               ProtoAdapter.INT32.encodeWithTag(var1, 2, var3);
            }

         }

         public int encodedSize(Instant var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            long var5 = var1.getEpochSecond();
            int var2 = 0;
            if (var5 != 0L) {
               var2 = 0 + ProtoAdapter.INT64.encodedSizeWithTag(1, var5);
            }

            int var4 = var1.getNano();
            int var3 = var2;
            if (var4 != 0) {
               var3 = var2 + ProtoAdapter.INT32.encodedSizeWithTag(2, var4);
            }

            return var3;
         }

         public Instant redact(Instant var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return var1;
         }
      });
   }

   public static final ProtoAdapter<Integer> commonInt32() {
      return (ProtoAdapter)(new ProtoAdapter<Integer>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Integer.TYPE), (String)null, Syntax.PROTO_2, 0) {
         public Integer decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readVarint32();
         }

         public void encode(ProtoWriter var1, int var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeSignedVarint32$wire_runtime(var2);
         }

         public int encodedSize(int var1) {
            return ProtoWriter.Companion.int32Size$wire_runtime(var1);
         }

         public Integer redact(int var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Long> commonInt64() {
      return (ProtoAdapter)(new ProtoAdapter<Long>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Long.TYPE), (String)null, Syntax.PROTO_2, 0L) {
         public Long decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readVarint64();
         }

         public void encode(ProtoWriter var1, long var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint64(var2);
         }

         public int encodedSize(long var1) {
            return ProtoWriter.Companion.varint64Size$wire_runtime(var1);
         }

         public Long redact(long var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final <K, V> ProtoAdapter<Map<K, V>> commonNewMapAdapter(ProtoAdapter<K> var0, ProtoAdapter<V> var1) {
      Intrinsics.checkNotNullParameter(var0, "keyAdapter");
      Intrinsics.checkNotNullParameter(var1, "valueAdapter");
      return (ProtoAdapter)(new MapProtoAdapter(var0, var1));
   }

   public static final ProtoAdapter<Integer> commonSfixed32() {
      return commonFixed32();
   }

   public static final ProtoAdapter<Long> commonSfixed64() {
      return commonFixed64();
   }

   public static final ProtoAdapter<Integer> commonSint32() {
      return (ProtoAdapter)(new ProtoAdapter<Integer>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Integer.TYPE), (String)null, Syntax.PROTO_2, 0) {
         public Integer decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return ProtoWriter.Companion.decodeZigZag32$wire_runtime(var1.readVarint32());
         }

         public void encode(ProtoWriter var1, int var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint32(ProtoWriter.Companion.encodeZigZag32$wire_runtime(var2));
         }

         public int encodedSize(int var1) {
            return ProtoWriter.Companion.varint32Size$wire_runtime(ProtoWriter.Companion.encodeZigZag32$wire_runtime(var1));
         }

         public Integer redact(int var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Long> commonSint64() {
      return (ProtoAdapter)(new ProtoAdapter<Long>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Long.TYPE), (String)null, Syntax.PROTO_2, 0L) {
         public Long decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return ProtoWriter.Companion.decodeZigZag64$wire_runtime(var1.readVarint64());
         }

         public void encode(ProtoWriter var1, long var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint64(ProtoWriter.Companion.encodeZigZag64$wire_runtime(var2));
         }

         public int encodedSize(long var1) {
            return ProtoWriter.Companion.varint64Size$wire_runtime(ProtoWriter.Companion.encodeZigZag64$wire_runtime(var1));
         }

         public Long redact(long var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<String> commonString() {
      return (ProtoAdapter)(new ProtoAdapter<String>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(String.class), (String)null, Syntax.PROTO_2, "") {
         public String decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readString();
         }

         public void encode(ProtoWriter var1, String var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
            var1.writeString(var2);
         }

         public int encodedSize(String var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            return (int)Utf8.size$default(var1, 0, 0, 3, (Object)null);
         }

         public String redact(String var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<List<?>> commonStructList() {
      return (ProtoAdapter)(new ProtoAdapter<List<?>>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Map.class), "type.googleapis.com/google.protobuf.ListValue", Syntax.PROTO_3) {
         public List<?> decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            List var5 = (List)(new ArrayList());
            long var3 = var1.beginMessage();

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessageAndGetUnknownFields(var3);
                  return var5;
               }

               if (var2 != 1) {
                  var1.skip();
               } else {
                  var5.add(ProtoAdapter.STRUCT_VALUE.decode(var1));
               }
            }
         }

         public void encode(ProtoWriter var1, List<?> var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            if (var2 != null) {
               Iterator var4 = var2.iterator();

               while(var4.hasNext()) {
                  Object var3 = var4.next();
                  ProtoAdapter.STRUCT_VALUE.encodeWithTag(var1, 1, var3);
               }

            }
         }

         public int encodedSize(List<?> var1) {
            int var2 = 0;
            if (var1 == null) {
               return 0;
            } else {
               Object var4;
               for(Iterator var3 = var1.iterator(); var3.hasNext(); var2 += ProtoAdapter.STRUCT_VALUE.encodedSizeWithTag(1, var4)) {
                  var4 = var3.next();
               }

               return var2;
            }
         }

         public List<Object> redact(List<?> var1) {
            if (var1 != null) {
               Iterable var2 = (Iterable)var1;
               Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
               Iterator var3 = var2.iterator();

               while(var3.hasNext()) {
                  Object var5 = var3.next();
                  var4.add(ProtoAdapter.STRUCT_VALUE.redact(var5));
               }

               var1 = (List)var4;
            } else {
               var1 = null;
            }

            return var1;
         }
      });
   }

   public static final ProtoAdapter<Map<String, ?>> commonStructMap() {
      return (ProtoAdapter)(new ProtoAdapter<Map<String, ?>>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Map.class), "type.googleapis.com/google.protobuf.Struct", Syntax.PROTO_3) {
         public Map<String, ?> decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            Map var9 = (Map)(new LinkedHashMap());
            long var3 = var1.beginMessage();

            while(true) {
               while(true) {
                  int var2 = var1.nextTag();
                  if (var2 == -1) {
                     var1.endMessageAndGetUnknownFields(var3);
                     return var9;
                  }

                  if (var2 != 1) {
                     var1.skip();
                  } else {
                     String var8 = null;
                     String var7 = (String)null;
                     long var5 = var1.beginMessage();
                     Object var10 = null;

                     while(true) {
                        var2 = var1.nextTag();
                        if (var2 == -1) {
                           var1.endMessageAndGetUnknownFields(var5);
                           if (var8 != null) {
                              Intrinsics.checkNotNull(var8);
                              var9.put(var8, var10);
                           }
                           break;
                        }

                        if (var2 != 1) {
                           if (var2 != 2) {
                              var1.readUnknownField(var2);
                           } else {
                              var10 = ProtoAdapter.STRUCT_VALUE.decode(var1);
                           }
                        } else {
                           var8 = (String)ProtoAdapter.STRING.decode(var1);
                        }
                     }
                  }
               }
            }
         }

         public void encode(ProtoWriter var1, Map<String, ?> var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            if (var2 != null) {
               Iterator var7 = var2.entrySet().iterator();

               while(var7.hasNext()) {
                  Map.Entry var6 = (Map.Entry)var7.next();
                  String var5 = (String)var6.getKey();
                  Object var8 = var6.getValue();
                  int var4 = ProtoAdapter.STRING.encodedSizeWithTag(1, var5);
                  int var3 = ProtoAdapter.STRUCT_VALUE.encodedSizeWithTag(2, var8);
                  var1.writeTag(1, FieldEncoding.LENGTH_DELIMITED);
                  var1.writeVarint32(var4 + var3);
                  ProtoAdapter.STRING.encodeWithTag(var1, 1, var5);
                  ProtoAdapter.STRUCT_VALUE.encodeWithTag(var1, 2, var8);
               }

            }
         }

         public int encodedSize(Map<String, ?> var1) {
            int var2 = 0;
            if (var1 == null) {
               return 0;
            } else {
               int var3;
               for(Iterator var6 = var1.entrySet().iterator(); var6.hasNext(); var2 += ProtoWriter.Companion.tagSize$wire_runtime(1) + ProtoWriter.Companion.varint32Size$wire_runtime(var3) + var3) {
                  Map.Entry var5 = (Map.Entry)var6.next();
                  String var4 = (String)var5.getKey();
                  Object var7 = var5.getValue();
                  var3 = ProtoAdapter.STRING.encodedSizeWithTag(1, var4) + ProtoAdapter.STRUCT_VALUE.encodedSizeWithTag(2, var7);
               }

               return var2;
            }
         }

         public Map<String, Object> redact(Map<String, ?> var1) {
            if (var1 != null) {
               Map var2 = (Map)(new LinkedHashMap(MapsKt.mapCapacity(var1.size())));
               Iterator var3 = ((Iterable)var1.entrySet()).iterator();

               while(true) {
                  var1 = var2;
                  if (!var3.hasNext()) {
                     break;
                  }

                  Map.Entry var4 = (Map.Entry)var3.next();
                  var2.put(var4.getKey(), ProtoAdapter.STRUCT_VALUE.redact(var4));
               }
            } else {
               var1 = null;
            }

            return var1;
         }
      });
   }

   public static final ProtoAdapter commonStructNull() {
      return (ProtoAdapter)(new ProtoAdapter(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Void.class), "type.googleapis.com/google.protobuf.NullValue", Syntax.PROTO_3) {
         public Void decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            int var2 = var1.readVarint32();
            if (var2 == 0) {
               return null;
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("expected 0 but was ");
               var3.append(var2);
               throw (Throwable)(new IOException(var3.toString()));
            }
         }

         public void encode(ProtoWriter var1, Void var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint32(0);
         }

         public void encodeWithTag(ProtoWriter var1, int var2, Void var3) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeTag(var2, this.getFieldEncoding$wire_runtime());
            this.encode(var1, var3);
         }

         public int encodedSize(Void var1) {
            return ProtoWriter.Companion.varint32Size$wire_runtime(0);
         }

         public int encodedSizeWithTag(int var1, Void var2) {
            int var3 = this.encodedSize(var2);
            return ProtoWriter.Companion.tagSize$wire_runtime(var1) + ProtoWriter.Companion.varint32Size$wire_runtime(var3);
         }

         public Void redact(Void var1) {
            return null;
         }
      });
   }

   public static final ProtoAdapter<Object> commonStructValue() {
      return (ProtoAdapter)(new ProtoAdapter<Object>(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Object.class), "type.googleapis.com/google.protobuf.Value", Syntax.PROTO_3) {
         public Object decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            long var3 = var1.beginMessage();
            Object var5 = null;

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessageAndGetUnknownFields(var3);
                  return var5;
               }

               switch (var2) {
                  case 1:
                     var5 = ProtoAdapter.STRUCT_NULL.decode(var1);
                     break;
                  case 2:
                     var5 = ProtoAdapter.DOUBLE.decode(var1);
                     break;
                  case 3:
                     var5 = ProtoAdapter.STRING.decode(var1);
                     break;
                  case 4:
                     var5 = ProtoAdapter.BOOL.decode(var1);
                     break;
                  case 5:
                     var5 = ProtoAdapter.STRUCT_MAP.decode(var1);
                     break;
                  case 6:
                     var5 = ProtoAdapter.STRUCT_LIST.decode(var1);
                     break;
                  default:
                     var1.skip();
               }
            }
         }

         public void encode(ProtoWriter var1, Object var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            if (var2 == null) {
               ProtoAdapter.STRUCT_NULL.encodeWithTag(var1, 1, var2);
            } else if (var2 instanceof Number) {
               ProtoAdapter.DOUBLE.encodeWithTag(var1, 2, ((Number)var2).doubleValue());
            } else if (var2 instanceof String) {
               ProtoAdapter.STRING.encodeWithTag(var1, 3, var2);
            } else if (var2 instanceof Boolean) {
               ProtoAdapter.BOOL.encodeWithTag(var1, 4, var2);
            } else if (var2 instanceof Map) {
               ProtoAdapter var3 = ProtoAdapter.STRUCT_MAP;
               Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
               var3.encodeWithTag(var1, 5, (Map)var2);
            } else {
               if (!(var2 instanceof List)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("unexpected struct value: ");
                  var4.append(var2);
                  throw (Throwable)(new IllegalArgumentException(var4.toString()));
               }

               ProtoAdapter.STRUCT_LIST.encodeWithTag(var1, 6, var2);
            }

         }

         public void encodeWithTag(ProtoWriter var1, int var2, Object var3) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            if (var3 == null) {
               var1.writeTag(var2, this.getFieldEncoding$wire_runtime());
               var1.writeVarint32(this.encodedSize(var3));
               this.encode(var1, var3);
            } else {
               super.encodeWithTag(var1, var2, var3);
            }

         }

         public int encodedSize(Object var1) {
            int var2;
            if (var1 == null) {
               var2 = ProtoAdapter.STRUCT_NULL.encodedSizeWithTag(1, var1);
            } else if (var1 instanceof Number) {
               var2 = ProtoAdapter.DOUBLE.encodedSizeWithTag(2, ((Number)var1).doubleValue());
            } else if (var1 instanceof String) {
               var2 = ProtoAdapter.STRING.encodedSizeWithTag(3, var1);
            } else if (var1 instanceof Boolean) {
               var2 = ProtoAdapter.BOOL.encodedSizeWithTag(4, var1);
            } else if (var1 instanceof Map) {
               ProtoAdapter var3 = ProtoAdapter.STRUCT_MAP;
               Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
               var2 = var3.encodedSizeWithTag(5, (Map)var1);
            } else {
               if (!(var1 instanceof List)) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("unexpected struct value: ");
                  var4.append(var1);
                  throw (Throwable)(new IllegalArgumentException(var4.toString()));
               }

               var2 = ProtoAdapter.STRUCT_LIST.encodedSizeWithTag(6, var1);
            }

            return var2;
         }

         public int encodedSizeWithTag(int var1, Object var2) {
            if (var2 == null) {
               int var3 = this.encodedSize(var2);
               return ProtoWriter.Companion.tagSize$wire_runtime(var1) + ProtoWriter.Companion.varint32Size$wire_runtime(var3) + var3;
            } else {
               return super.encodedSizeWithTag(var1, var2);
            }
         }

         public Object redact(Object var1) {
            if (var1 == null) {
               var1 = ProtoAdapter.STRUCT_NULL.redact(var1);
            } else if (!(var1 instanceof Number)) {
               if (var1 instanceof String) {
                  var1 = null;
               } else if (!(var1 instanceof Boolean)) {
                  if (var1 instanceof Map) {
                     ProtoAdapter var2 = ProtoAdapter.STRUCT_MAP;
                     Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                     var1 = var2.redact((Map)var1);
                  } else {
                     if (!(var1 instanceof List)) {
                        StringBuilder var3 = new StringBuilder();
                        var3.append("unexpected struct value: ");
                        var3.append(var1);
                        throw (Throwable)(new IllegalArgumentException(var3.toString()));
                     }

                     var1 = ProtoAdapter.STRUCT_LIST.redact(var1);
                  }
               }
            }

            return var1;
         }
      });
   }

   public static final <E> String commonToString(E var0) {
      return String.valueOf(var0);
   }

   public static final ProtoAdapter<Integer> commonUint32() {
      return (ProtoAdapter)(new ProtoAdapter<Integer>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Integer.TYPE), (String)null, Syntax.PROTO_2, 0) {
         public Integer decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readVarint32();
         }

         public void encode(ProtoWriter var1, int var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint32(var2);
         }

         public int encodedSize(int var1) {
            return ProtoWriter.Companion.varint32Size$wire_runtime(var1);
         }

         public Integer redact(int var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final ProtoAdapter<Long> commonUint64() {
      return (ProtoAdapter)(new ProtoAdapter<Long>(FieldEncoding.VARINT, Reflection.getOrCreateKotlinClass(Long.TYPE), (String)null, Syntax.PROTO_2, 0L) {
         public Long decode(ProtoReader var1) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "reader");
            return var1.readVarint64();
         }

         public void encode(ProtoWriter var1, long var2) throws IOException {
            Intrinsics.checkNotNullParameter(var1, "writer");
            var1.writeVarint64(var2);
         }

         public int encodedSize(long var1) {
            return ProtoWriter.Companion.varint64Size$wire_runtime(var1);
         }

         public Long redact(long var1) {
            throw (Throwable)(new UnsupportedOperationException());
         }
      });
   }

   public static final <E> ProtoAdapter<?> commonWithLabel(ProtoAdapter<E> var0, WireField.Label var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonWithLabel");
      Intrinsics.checkNotNullParameter(var1, "label");
      ProtoAdapter var2 = var0;
      if (var1.isRepeated()) {
         if (var1.isPacked()) {
            var2 = var0.asPacked();
         } else {
            var2 = var0.asRepeated();
         }
      }

      return var2;
   }

   public static final <T> ProtoAdapter<T> commonWrapper(ProtoAdapter<T> var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "delegate");
      Intrinsics.checkNotNullParameter(var1, "typeUrl");
      return (ProtoAdapter)(new ProtoAdapter<T>(var0, var1, FieldEncoding.LENGTH_DELIMITED, var0.getType(), var1, Syntax.PROTO_3, (Object)null) {
         final ProtoAdapter $delegate;
         final String $typeUrl;

         {
            this.$delegate = var1;
            this.$typeUrl = var2;
         }

         public T decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            long var3 = var1.beginMessage();
            Object var5 = null;

            while(true) {
               int var2 = var1.nextTag();
               if (var2 == -1) {
                  var1.endMessageAndGetUnknownFields(var3);
                  return var5;
               }

               if (var2 != 1) {
                  var1.readUnknownField(var2);
               } else {
                  var5 = this.$delegate.decode(var1);
               }
            }
         }

         public void encode(ProtoWriter var1, T var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            if (var2 != null) {
               this.$delegate.encodeWithTag(var1, 1, var2);
            }

         }

         public int encodedSize(T var1) {
            return var1 == null ? 0 : this.$delegate.encodedSizeWithTag(1, var1);
         }

         public T redact(T var1) {
            return var1 == null ? null : this.$delegate.redact(var1);
         }
      });
   }
}
