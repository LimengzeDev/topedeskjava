package com.squareup.wire;

import com.squareup.wire.internal.RuntimeMessageAdapter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 Y*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002YZB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0002\u0010\u0007B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rB\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0010B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0011B7\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0013B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0014J\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0\u0000J\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0\u0000J\u0015\u0010,\u001a\u00028\u00002\u0006\u0010-\u001a\u00020.H&¢\u0006\u0002\u0010/J\u0013\u0010,\u001a\u00028\u00002\u0006\u00100\u001a\u000201¢\u0006\u0002\u00102J\u0013\u0010,\u001a\u00028\u00002\u0006\u00103\u001a\u000204¢\u0006\u0002\u00105J\u0013\u0010,\u001a\u00028\u00002\u0006\u00106\u001a\u000207¢\u0006\u0002\u00108J\u0013\u0010,\u001a\u00028\u00002\u0006\u00103\u001a\u000209¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00028\u0000¢\u0006\u0002\u0010=J\u001d\u0010;\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010<\u001a\u00028\u0000H&¢\u0006\u0002\u0010AJ\u001b\u0010;\u001a\u00020>2\u0006\u00100\u001a\u00020B2\u0006\u0010<\u001a\u00028\u0000¢\u0006\u0002\u0010CJ\u001b\u0010;\u001a\u00020>2\u0006\u0010D\u001a\u00020E2\u0006\u0010<\u001a\u00028\u0000¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u0002092\u0006\u0010<\u001a\u00028\u0000¢\u0006\u0002\u0010HJ'\u0010I\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010J\u001a\u00020K2\b\u0010<\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010LJ\u0015\u0010M\u001a\u00020K2\u0006\u0010<\u001a\u00028\u0000H&¢\u0006\u0002\u0010NJ\u001f\u0010O\u001a\u00020K2\u0006\u0010J\u001a\u00020K2\b\u0010<\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010PJ\u0015\u0010Q\u001a\u00028\u00002\u0006\u0010<\u001a\u00028\u0000H&¢\u0006\u0002\u0010RJ\u0015\u0010S\u001a\u00020\t2\u0006\u0010<\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010TJ\u0019\u0010U\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010V\u001a\u00020WH\u0000¢\u0006\u0002\bXR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0012\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0018\u00010\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\"\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0018\u00010\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006["},
   d2 = {"Lcom/squareup/wire/ProtoAdapter;", "E", "", "fieldEncoding", "Lcom/squareup/wire/FieldEncoding;", "type", "Ljava/lang/Class;", "(Lcom/squareup/wire/FieldEncoding;Ljava/lang/Class;)V", "typeUrl", "", "(Lcom/squareup/wire/FieldEncoding;Ljava/lang/Class;Ljava/lang/String;)V", "syntax", "Lcom/squareup/wire/Syntax;", "(Lcom/squareup/wire/FieldEncoding;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/Syntax;)V", "Lkotlin/reflect/KClass;", "(Lcom/squareup/wire/FieldEncoding;Lkotlin/reflect/KClass;)V", "(Lcom/squareup/wire/FieldEncoding;Lkotlin/reflect/KClass;Ljava/lang/String;)V", "(Lcom/squareup/wire/FieldEncoding;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/Syntax;)V", "identity", "(Lcom/squareup/wire/FieldEncoding;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/Syntax;Ljava/lang/Object;)V", "(Lcom/squareup/wire/FieldEncoding;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/Syntax;Ljava/lang/Object;)V", "getFieldEncoding$wire_runtime", "()Lcom/squareup/wire/FieldEncoding;", "getIdentity", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isStruct", "", "isStruct$wire_runtime", "()Z", "packedAdapter", "", "getPackedAdapter$wire_runtime", "()Lcom/squareup/wire/ProtoAdapter;", "repeatedAdapter", "getRepeatedAdapter$wire_runtime", "getSyntax", "()Lcom/squareup/wire/Syntax;", "getType", "()Lkotlin/reflect/KClass;", "getTypeUrl", "()Ljava/lang/String;", "asPacked", "asRepeated", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "(Lcom/squareup/wire/ProtoReader;)Ljava/lang/Object;", "stream", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)Ljava/lang/Object;", "bytes", "", "([B)Ljava/lang/Object;", "source", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)Ljava/lang/Object;", "Lokio/ByteString;", "(Lokio/ByteString;)Ljava/lang/Object;", "encode", "value", "(Ljava/lang/Object;)[B", "", "writer", "Lcom/squareup/wire/ProtoWriter;", "(Lcom/squareup/wire/ProtoWriter;Ljava/lang/Object;)V", "Ljava/io/OutputStream;", "(Ljava/io/OutputStream;Ljava/lang/Object;)V", "sink", "Lokio/BufferedSink;", "(Lokio/BufferedSink;Ljava/lang/Object;)V", "encodeByteString", "(Ljava/lang/Object;)Lokio/ByteString;", "encodeWithTag", "tag", "", "(Lcom/squareup/wire/ProtoWriter;ILjava/lang/Object;)V", "encodedSize", "(Ljava/lang/Object;)I", "encodedSizeWithTag", "(ILjava/lang/Object;)I", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "(Ljava/lang/Object;)Ljava/lang/String;", "withLabel", "label", "Lcom/squareup/wire/WireField$Label;", "withLabel$wire_runtime", "Companion", "EnumConstantNotFoundException", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class ProtoAdapter<E> {
   public static final ProtoAdapter<Boolean> BOOL;
   public static final ProtoAdapter<Boolean> BOOL_VALUE;
   public static final ProtoAdapter<ByteString> BYTES;
   public static final ProtoAdapter<ByteString> BYTES_VALUE;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final ProtoAdapter<Double> DOUBLE;
   public static final ProtoAdapter<Double> DOUBLE_VALUE;
   public static final ProtoAdapter<Duration> DURATION;
   public static final ProtoAdapter<Unit> EMPTY;
   public static final ProtoAdapter<Integer> FIXED32;
   public static final ProtoAdapter<Long> FIXED64;
   public static final ProtoAdapter<Float> FLOAT;
   public static final ProtoAdapter<Float> FLOAT_VALUE;
   public static final ProtoAdapter<Instant> INSTANT;
   public static final ProtoAdapter<Integer> INT32;
   public static final ProtoAdapter<Integer> INT32_VALUE;
   public static final ProtoAdapter<Long> INT64;
   public static final ProtoAdapter<Long> INT64_VALUE;
   public static final ProtoAdapter<Integer> SFIXED32;
   public static final ProtoAdapter<Long> SFIXED64;
   public static final ProtoAdapter<Integer> SINT32;
   public static final ProtoAdapter<Long> SINT64;
   public static final ProtoAdapter<String> STRING;
   public static final ProtoAdapter<String> STRING_VALUE;
   public static final ProtoAdapter<List<?>> STRUCT_LIST;
   public static final ProtoAdapter<Map<String, ?>> STRUCT_MAP;
   public static final ProtoAdapter STRUCT_NULL;
   public static final ProtoAdapter<Object> STRUCT_VALUE;
   public static final ProtoAdapter<Integer> UINT32;
   public static final ProtoAdapter<Integer> UINT32_VALUE;
   public static final ProtoAdapter<Long> UINT64;
   public static final ProtoAdapter<Long> UINT64_VALUE;
   private final FieldEncoding fieldEncoding;
   private final E identity;
   private final ProtoAdapter<List<E>> packedAdapter;
   private final ProtoAdapter<List<E>> repeatedAdapter;
   private final Syntax syntax;
   private final KClass<?> type;
   private final String typeUrl;

   static {
      ProtoAdapter var3 = ProtoAdapterKt.commonBool();
      BOOL = var3;
      ProtoAdapter var2 = ProtoAdapterKt.commonInt32();
      INT32 = var2;
      ProtoAdapter var7 = ProtoAdapterKt.commonUint32();
      UINT32 = var7;
      SINT32 = ProtoAdapterKt.commonSint32();
      FIXED32 = ProtoAdapterKt.commonFixed32();
      SFIXED32 = ProtoAdapterKt.commonSfixed32();
      ProtoAdapter var5 = ProtoAdapterKt.commonInt64();
      INT64 = var5;
      ProtoAdapter var8 = ProtoAdapterKt.commonUint64();
      UINT64 = var8;
      SINT64 = ProtoAdapterKt.commonSint64();
      FIXED64 = ProtoAdapterKt.commonFixed64();
      SFIXED64 = ProtoAdapterKt.commonSfixed64();
      ProtoAdapter var0 = ProtoAdapterKt.commonFloat();
      FLOAT = var0;
      ProtoAdapter var4 = ProtoAdapterKt.commonDouble();
      DOUBLE = var4;
      ProtoAdapter var1 = ProtoAdapterKt.commonBytes();
      BYTES = var1;
      ProtoAdapter var6 = ProtoAdapterKt.commonString();
      STRING = var6;
      EMPTY = ProtoAdapterKt.commonEmpty();
      STRUCT_MAP = ProtoAdapterKt.commonStructMap();
      STRUCT_LIST = ProtoAdapterKt.commonStructList();
      STRUCT_NULL = ProtoAdapterKt.commonStructNull();
      STRUCT_VALUE = ProtoAdapterKt.commonStructValue();
      DOUBLE_VALUE = ProtoAdapterKt.commonWrapper(var4, "type.googleapis.com/google.protobuf.DoubleValue");
      FLOAT_VALUE = ProtoAdapterKt.commonWrapper(var0, "type.googleapis.com/google.protobuf.FloatValue");
      INT64_VALUE = ProtoAdapterKt.commonWrapper(var5, "type.googleapis.com/google.protobuf.Int64Value");
      UINT64_VALUE = ProtoAdapterKt.commonWrapper(var8, "type.googleapis.com/google.protobuf.UInt64Value");
      INT32_VALUE = ProtoAdapterKt.commonWrapper(var2, "type.googleapis.com/google.protobuf.Int32Value");
      UINT32_VALUE = ProtoAdapterKt.commonWrapper(var7, "type.googleapis.com/google.protobuf.UInt32Value");
      BOOL_VALUE = ProtoAdapterKt.commonWrapper(var3, "type.googleapis.com/google.protobuf.BoolValue");
      STRING_VALUE = ProtoAdapterKt.commonWrapper(var6, "type.googleapis.com/google.protobuf.StringValue");
      BYTES_VALUE = ProtoAdapterKt.commonWrapper(var1, "type.googleapis.com/google.protobuf.BytesValue");

      try {
         var0 = ProtoAdapterKt.commonDuration();
      } catch (NoClassDefFoundError var10) {
         var0 = (ProtoAdapter)(new Companion.UnsupportedTypeProtoAdapter());
      }

      DURATION = var0;

      try {
         var0 = ProtoAdapterKt.commonInstant();
      } catch (NoClassDefFoundError var9) {
         var0 = (ProtoAdapter)(new Companion.UnsupportedTypeProtoAdapter());
      }

      INSTANT = var0;
   }

   public ProtoAdapter(FieldEncoding var1, Class<?> var2) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      Intrinsics.checkNotNullParameter(var2, "type");
      this(var1, JvmClassMappingKt.getKotlinClass(var2));
   }

   public ProtoAdapter(FieldEncoding var1, Class<?> var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      Intrinsics.checkNotNullParameter(var2, "type");
      this(var1, JvmClassMappingKt.getKotlinClass(var2), var3, Syntax.PROTO_2);
   }

   public ProtoAdapter(FieldEncoding var1, Class<?> var2, String var3, Syntax var4) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var4, "syntax");
      this(var1, JvmClassMappingKt.getKotlinClass(var2), var3, var4);
   }

   public ProtoAdapter(FieldEncoding var1, Class<?> var2, String var3, Syntax var4, E var5) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var4, "syntax");
      this(var1, JvmClassMappingKt.getKotlinClass(var2), var3, var4, var5);
   }

   public ProtoAdapter(FieldEncoding var1, KClass<?> var2) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      this(var1, (KClass)var2, (String)null, Syntax.PROTO_2);
   }

   public ProtoAdapter(FieldEncoding var1, KClass<?> var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      this(var1, var2, var3, Syntax.PROTO_2);
   }

   public ProtoAdapter(FieldEncoding var1, KClass<?> var2, String var3, Syntax var4) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      Intrinsics.checkNotNullParameter(var4, "syntax");
      this(var1, (KClass)var2, var3, var4, (Object)null);
   }

   public ProtoAdapter(FieldEncoding var1, KClass<?> var2, String var3, Syntax var4, E var5) {
      Intrinsics.checkNotNullParameter(var1, "fieldEncoding");
      Intrinsics.checkNotNullParameter(var4, "syntax");
      super();
      this.fieldEncoding = var1;
      this.type = var2;
      this.typeUrl = var3;
      this.syntax = var4;
      this.identity = var5;
      boolean var7 = this instanceof PackedProtoAdapter;
      var2 = null;
      ProtoAdapter var8;
      if (!var7 && !(this instanceof RepeatedProtoAdapter) && var1 != FieldEncoding.LENGTH_DELIMITED) {
         boolean var6;
         if (this.getFieldEncoding$wire_runtime() != FieldEncoding.LENGTH_DELIMITED) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var6) {
            throw (Throwable)(new IllegalArgumentException("Unable to pack a length-delimited type.".toString()));
         }

         var8 = (ProtoAdapter)(new PackedProtoAdapter(this));
      } else {
         var8 = null;
      }

      this.packedAdapter = var8;
      var8 = var2;
      if (!(this instanceof RepeatedProtoAdapter)) {
         if (var7) {
            var8 = var2;
         } else {
            var8 = (ProtoAdapter)(new RepeatedProtoAdapter(this));
         }
      }

      this.repeatedAdapter = var8;
   }

   // $FF: synthetic method
   public ProtoAdapter(FieldEncoding var1, KClass var2, String var3, Syntax var4, Object var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   @JvmStatic
   public static final <M extends Message<?, ?>> ProtoAdapter<M> get(M var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final <M> ProtoAdapter<M> get(Class<M> var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final ProtoAdapter<?> get(String var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final <E extends WireEnum> EnumAdapter<E> newEnumAdapter(Class<E> var0) {
      return Companion.newEnumAdapter(var0);
   }

   @JvmStatic
   public static final <K, V> ProtoAdapter<Map<K, V>> newMapAdapter(ProtoAdapter<K> var0, ProtoAdapter<V> var1) {
      return Companion.newMapAdapter(var0, var1);
   }

   @JvmStatic
   public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> var0) {
      return Companion.newMessageAdapter(var0);
   }

   @JvmStatic
   public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> var0, String var1) {
      return Companion.newMessageAdapter(var0, var1);
   }

   @JvmStatic
   public static final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> var0, String var1, Syntax var2) {
      return Companion.newMessageAdapter(var0, var1, var2);
   }

   public final ProtoAdapter<List<E>> asPacked() {
      boolean var1;
      if (this.fieldEncoding != FieldEncoding.LENGTH_DELIMITED) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         ProtoAdapter var2 = this.packedAdapter;
         if (var2 != null) {
            return var2;
         } else {
            throw (Throwable)(new UnsupportedOperationException("Can't create a packed adapter from a packed or repeated adapter."));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException("Unable to pack a length-delimited type.".toString()));
      }
   }

   public final ProtoAdapter<List<E>> asRepeated() {
      ProtoAdapter var1 = this.repeatedAdapter;
      if (var1 != null) {
         return var1;
      } else {
         throw (Throwable)(new UnsupportedOperationException("Can't create a repeated adapter from a repeated or packed adapter."));
      }
   }

   public abstract E decode(ProtoReader var1) throws IOException;

   public final E decode(InputStream var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "stream");
      return this.decode(Okio.buffer(Okio.source(var1)));
   }

   public final E decode(BufferedSource var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      return this.decode(new ProtoReader(var1));
   }

   public final E decode(ByteString var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return this.decode((BufferedSource)(new Buffer()).write(var1));
   }

   public final E decode(byte[] var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      return this.decode((BufferedSource)(new Buffer()).write(var1));
   }

   public abstract void encode(ProtoWriter var1, E var2) throws IOException;

   public final void encode(OutputStream var1, E var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "stream");
      BufferedSink var3 = Okio.buffer(Okio.sink(var1));
      this.encode(var3, var2);
      var3.emit();
   }

   public final void encode(BufferedSink var1, E var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      this.encode(new ProtoWriter(var1), var2);
   }

   public final byte[] encode(E var1) {
      Buffer var2 = new Buffer();
      this.encode((BufferedSink)var2, var1);
      return var2.readByteArray();
   }

   public final ByteString encodeByteString(E var1) {
      Buffer var2 = new Buffer();
      this.encode((BufferedSink)var2, var1);
      return var2.readByteString();
   }

   public void encodeWithTag(ProtoWriter var1, int var2, E var3) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "writer");
      if (var3 != null) {
         var1.writeTag(var2, this.getFieldEncoding$wire_runtime());
         if (this.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) {
            var1.writeVarint32(this.encodedSize(var3));
         }

         this.encode(var1, var3);
      }

   }

   public abstract int encodedSize(E var1);

   public int encodedSizeWithTag(int var1, E var2) {
      if (var2 == null) {
         var1 = 0;
      } else {
         int var4 = this.encodedSize(var2);
         int var3 = var4;
         if (this.getFieldEncoding$wire_runtime() == FieldEncoding.LENGTH_DELIMITED) {
            var3 = var4 + ProtoWriter.Companion.varint32Size$wire_runtime(var4);
         }

         var1 = ProtoWriter.Companion.tagSize$wire_runtime(var1) + var3;
      }

      return var1;
   }

   public final FieldEncoding getFieldEncoding$wire_runtime() {
      return this.fieldEncoding;
   }

   public final E getIdentity() {
      return this.identity;
   }

   public final ProtoAdapter<List<E>> getPackedAdapter$wire_runtime() {
      return this.packedAdapter;
   }

   public final ProtoAdapter<List<E>> getRepeatedAdapter$wire_runtime() {
      return this.repeatedAdapter;
   }

   public final Syntax getSyntax() {
      return this.syntax;
   }

   public final KClass<?> getType() {
      return this.type;
   }

   public final String getTypeUrl() {
      return this.typeUrl;
   }

   public final boolean isStruct$wire_runtime() {
      ProtoAdapter var2 = (ProtoAdapter)this;
      boolean var1;
      if (!Intrinsics.areEqual(this, STRUCT_MAP) && !Intrinsics.areEqual(this, STRUCT_LIST) && !Intrinsics.areEqual(this, STRUCT_VALUE) && !Intrinsics.areEqual(this, STRUCT_NULL)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public abstract E redact(E var1);

   public String toString(E var1) {
      return String.valueOf(var1);
   }

   public final ProtoAdapter<?> withLabel$wire_runtime(WireField.Label var1) {
      Intrinsics.checkNotNullParameter(var1, "label");
      ProtoAdapter var2;
      if (var1.isRepeated()) {
         if (var1.isPacked()) {
            var2 = this.asPacked();
         } else {
            var2 = this.asRepeated();
         }
      } else {
         var2 = this;
      }

      return var2;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001IB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u00102\u001a\b\u0012\u0004\u0012\u0002H30\u0004\"\u0010\b\u0001\u00103*\n\u0012\u0002\b\u0003\u0012\u0002\b\u0003042\u0006\u00105\u001a\u0002H3H\u0007¢\u0006\u0002\u00106J\"\u00102\u001a\b\u0012\u0004\u0012\u0002H30\u0004\"\u0004\b\u0001\u001032\f\u00107\u001a\b\u0012\u0004\u0012\u0002H308H\u0007J\u0014\u00102\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u00109\u001a\u00020%H\u0007J&\u0010:\u001a\b\u0012\u0004\u0012\u0002H<0;\"\b\b\u0001\u0010<*\u00020=2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H<08H\u0007JB\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H?\u0012\u0004\u0012\u0002H@0*0\u0004\"\u0004\b\u0001\u0010?\"\u0004\b\u0002\u0010@2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002H?0\u00042\f\u0010B\u001a\b\u0012\u0004\u0012\u0002H@0\u0004H\u0007JH\u0010C\u001a\b\u0012\u0004\u0012\u0002H30\u0004\"\u0014\b\u0001\u00103*\u000e\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002HD04\"\u0014\b\u0002\u0010D*\u000e\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002HD0E2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H308H\u0007JP\u0010C\u001a\b\u0012\u0004\u0012\u0002H30\u0004\"\u0014\b\u0001\u00103*\u000e\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002HD04\"\u0014\b\u0002\u0010D*\u000e\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002HD0E2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H3082\u0006\u0010F\u001a\u00020%H\u0007JX\u0010C\u001a\b\u0012\u0004\u0012\u0002H30\u0004\"\u0014\b\u0001\u00103*\u000e\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002HD04\"\u0014\b\u0002\u0010D*\u000e\u0012\u0004\u0012\u0002H3\u0012\u0004\u0012\u0002HD0E2\f\u00107\u001a\b\u0012\u0004\u0012\u0002H3082\u0006\u0010F\u001a\u00020%2\u0006\u0010G\u001a\u00020HH\u0007R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\f\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\f\u0012\b\u0012\u00060\u001aj\u0002`\u001b0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010(0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\"\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0002\b\u0003\u0018\u00010*0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006J"},
      d2 = {"Lcom/squareup/wire/ProtoAdapter$Companion;", "", "()V", "BOOL", "Lcom/squareup/wire/ProtoAdapter;", "", "BOOL_VALUE", "BYTES", "Lokio/ByteString;", "BYTES_VALUE", "DOUBLE", "", "DOUBLE_VALUE", "DURATION", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "EMPTY", "", "FIXED32", "", "FIXED64", "", "FLOAT", "", "FLOAT_VALUE", "INSTANT", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "INT32", "INT32_VALUE", "INT64", "INT64_VALUE", "SFIXED32", "SFIXED64", "SINT32", "SINT64", "STRING", "", "STRING_VALUE", "STRUCT_LIST", "", "STRUCT_MAP", "", "STRUCT_NULL", "", "STRUCT_VALUE", "UINT32", "UINT32_VALUE", "UINT64", "UINT64_VALUE", "get", "M", "Lcom/squareup/wire/Message;", "message", "(Lcom/squareup/wire/Message;)Lcom/squareup/wire/ProtoAdapter;", "type", "Ljava/lang/Class;", "adapterString", "newEnumAdapter", "Lcom/squareup/wire/EnumAdapter;", "E", "Lcom/squareup/wire/WireEnum;", "newMapAdapter", "K", "V", "keyAdapter", "valueAdapter", "newMessageAdapter", "B", "Lcom/squareup/wire/Message$Builder;", "typeUrl", "syntax", "Lcom/squareup/wire/Syntax;", "UnsupportedTypeProtoAdapter", "wire-runtime"},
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

      @JvmStatic
      public final <M extends Message<?, ?>> ProtoAdapter<M> get(M var1) {
         Intrinsics.checkNotNullParameter(var1, "message");
         Companion var2 = (Companion)this;
         return this.get(var1.getClass());
      }

      @JvmStatic
      public final <M> ProtoAdapter<M> get(Class<M> var1) {
         Intrinsics.checkNotNullParameter(var1, "type");

         IllegalAccessException var14;
         label34: {
            NoSuchFieldException var10000;
            label33: {
               Object var2;
               boolean var10001;
               try {
                  var2 = var1.getField("ADAPTER").get((Object)null);
               } catch (IllegalAccessException var8) {
                  var14 = var8;
                  var10001 = false;
                  break label34;
               } catch (NoSuchFieldException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label33;
               }

               if (var2 != null) {
                  try {
                     return (ProtoAdapter)var2;
                  } catch (IllegalAccessException var4) {
                     var14 = var4;
                     var10001 = false;
                     break label34;
                  } catch (NoSuchFieldException var5) {
                     var10000 = var5;
                     var10001 = false;
                  }
               } else {
                  try {
                     NullPointerException var12 = new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<M>");
                     throw var12;
                  } catch (IllegalAccessException var6) {
                     var14 = var6;
                     var10001 = false;
                     break label34;
                  } catch (NoSuchFieldException var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               }
            }

            NoSuchFieldException var3 = var10000;
            StringBuilder var10 = new StringBuilder();
            var10.append("failed to access ");
            var10.append(var1.getName());
            var10.append("#ADAPTER");
            throw (Throwable)(new IllegalArgumentException(var10.toString(), (Throwable)var3));
         }

         IllegalAccessException var11 = var14;
         StringBuilder var13 = new StringBuilder();
         var13.append("failed to access ");
         var13.append(var1.getName());
         var13.append("#ADAPTER");
         throw (Throwable)(new IllegalArgumentException(var13.toString(), (Throwable)var11));
      }

      @JvmStatic
      public final ProtoAdapter<?> get(String var1) {
         Intrinsics.checkNotNullParameter(var1, "adapterString");

         StringBuilder var19;
         IllegalAccessException var22;
         label43: {
            NoSuchFieldException var21;
            label42: {
               ClassNotFoundException var10000;
               label41: {
                  Object var14;
                  boolean var10001;
                  try {
                     int var2 = StringsKt.indexOf$default((CharSequence)var1, '#', 0, false, 6, (Object)null);
                     String var3 = var1.substring(0, var2);
                     Intrinsics.checkNotNullExpressionValue(var3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                     String var4 = var1.substring(var2 + 1);
                     Intrinsics.checkNotNullExpressionValue(var4, "(this as java.lang.String).substring(startIndex)");
                     var14 = Class.forName(var3).getField(var4).get((Object)null);
                  } catch (IllegalAccessException var11) {
                     var22 = var11;
                     var10001 = false;
                     break label43;
                  } catch (NoSuchFieldException var12) {
                     var21 = var12;
                     var10001 = false;
                     break label42;
                  } catch (ClassNotFoundException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label41;
                  }

                  if (var14 != null) {
                     try {
                        return (ProtoAdapter)var14;
                     } catch (IllegalAccessException var5) {
                        var22 = var5;
                        var10001 = false;
                        break label43;
                     } catch (NoSuchFieldException var6) {
                        var21 = var6;
                        var10001 = false;
                        break label42;
                     } catch (ClassNotFoundException var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  } else {
                     try {
                        NullPointerException var20 = new NullPointerException("null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                        throw var20;
                     } catch (IllegalAccessException var8) {
                        var22 = var8;
                        var10001 = false;
                        break label43;
                     } catch (NoSuchFieldException var9) {
                        var21 = var9;
                        var10001 = false;
                        break label42;
                     } catch (ClassNotFoundException var10) {
                        var10000 = var10;
                        var10001 = false;
                     }
                  }
               }

               ClassNotFoundException var18 = var10000;
               StringBuilder var15 = new StringBuilder();
               var15.append("failed to access ");
               var15.append(var1);
               throw (Throwable)(new IllegalArgumentException(var15.toString(), (Throwable)var18));
            }

            NoSuchFieldException var16 = var21;
            var19 = new StringBuilder();
            var19.append("failed to access ");
            var19.append(var1);
            throw (Throwable)(new IllegalArgumentException(var19.toString(), (Throwable)var16));
         }

         IllegalAccessException var17 = var22;
         var19 = new StringBuilder();
         var19.append("failed to access ");
         var19.append(var1);
         throw (Throwable)(new IllegalArgumentException(var19.toString(), (Throwable)var17));
      }

      @JvmStatic
      public final <E extends WireEnum> EnumAdapter<E> newEnumAdapter(Class<E> var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return (EnumAdapter)(new RuntimeEnumAdapter(var1));
      }

      @JvmStatic
      public final <K, V> ProtoAdapter<Map<K, V>> newMapAdapter(ProtoAdapter<K> var1, ProtoAdapter<V> var2) {
         Intrinsics.checkNotNullParameter(var1, "keyAdapter");
         Intrinsics.checkNotNullParameter(var2, "valueAdapter");
         return (ProtoAdapter)(new MapProtoAdapter(var1, var2));
      }

      @JvmStatic
      public final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return (ProtoAdapter)RuntimeMessageAdapter.Companion.create(var1, (String)null, Syntax.PROTO_2);
      }

      @JvmStatic
      public final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var2, "typeUrl");
         return (ProtoAdapter)RuntimeMessageAdapter.Companion.create(var1, var2, Syntax.PROTO_2);
      }

      @JvmStatic
      public final <M extends Message<M, B>, B extends Message.Builder<M, B>> ProtoAdapter<M> newMessageAdapter(Class<M> var1, String var2, Syntax var3) {
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var2, "typeUrl");
         Intrinsics.checkNotNullParameter(var3, "syntax");
         return (ProtoAdapter)RuntimeMessageAdapter.Companion.create(var1, var2, var3);
      }

      @Metadata(
         bv = {1, 0, 3},
         d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\r"},
         d2 = {"Lcom/squareup/wire/ProtoAdapter$Companion$UnsupportedTypeProtoAdapter;", "Lcom/squareup/wire/ProtoAdapter;", "", "()V", "decode", "reader", "Lcom/squareup/wire/ProtoReader;", "encode", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "encodedSize", "redact", "wire-runtime"},
         k = 1,
         mv = {1, 4, 0}
      )
      public static final class UnsupportedTypeProtoAdapter extends ProtoAdapter {
         public UnsupportedTypeProtoAdapter() {
            super(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Void.class));
         }

         public Void decode(ProtoReader var1) {
            Intrinsics.checkNotNullParameter(var1, "reader");
            throw (Throwable)(new IllegalStateException("Operation not supported."));
         }

         public Void encode(ProtoWriter var1, Void var2) {
            Intrinsics.checkNotNullParameter(var1, "writer");
            Intrinsics.checkNotNullParameter(var2, "value");
            throw (Throwable)(new IllegalStateException("Operation not supported."));
         }

         public Void encodedSize(Void var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            throw (Throwable)(new IllegalStateException("Operation not supported."));
         }

         public Void redact(Void var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            throw (Throwable)(new IllegalStateException("Operation not supported."));
         }
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0002\u0010\u0007B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/squareup/wire/ProtoAdapter$EnumConstantNotFoundException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "value", "", "type", "Ljava/lang/Class;", "(ILjava/lang/Class;)V", "Lkotlin/reflect/KClass;", "(ILkotlin/reflect/KClass;)V", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class EnumConstantNotFoundException extends IllegalArgumentException {
      public final int value;

      public EnumConstantNotFoundException(int var1, Class<?> var2) {
         Intrinsics.checkNotNullParameter(var2, "type");
         this(var1, JvmClassMappingKt.getKotlinClass(var2));
      }

      public EnumConstantNotFoundException(int var1, KClass<?> var2) {
         StringBuilder var3;
         String var5;
         label12: {
            var3 = new StringBuilder();
            var3.append("Unknown enum tag ");
            var3.append(var1);
            var3.append(" for ");
            if (var2 != null) {
               Class var4 = JvmClassMappingKt.getJavaClass(var2);
               if (var4 != null) {
                  var5 = var4.getName();
                  break label12;
               }
            }

            var5 = null;
         }

         var3.append(var5);
         super(var3.toString());
         this.value = var1;
      }
   }
}
