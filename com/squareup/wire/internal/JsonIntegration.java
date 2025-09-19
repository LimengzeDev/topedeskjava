package com.squareup.wire.internal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import okio.ByteString;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\b$%&'()*+B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00028\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H&¢\u0006\u0002\u0010\bJ\u001d\u0010\t\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\fH&¢\u0006\u0002\u0010\rJ[\u0010\u000e\u001a\u00028\u0001\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0014\b\u0003\u0010\u0011*\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00110\u00122\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00110\u0016¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00142\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002J\u0015\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u001c\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u001dJ)\u0010\u001e\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u00002\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010 \u001a\u00028\u0001H&¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002J\u0015\u0010#\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u001d¨\u0006,"},
   d2 = {"Lcom/squareup/wire/internal/JsonIntegration;", "F", "A", "", "()V", "formatterAdapter", "jsonStringAdapter", "Lcom/squareup/wire/internal/JsonFormatter;", "(Lcom/squareup/wire/internal/JsonFormatter;)Ljava/lang/Object;", "frameworkAdapter", "framework", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "jsonAdapter", "M", "Lcom/squareup/wire/Message;", "B", "Lcom/squareup/wire/Message$Builder;", "syntax", "Lcom/squareup/wire/Syntax;", "field", "Lcom/squareup/wire/internal/FieldBinding;", "(Ljava/lang/Object;Lcom/squareup/wire/Syntax;Lcom/squareup/wire/internal/FieldBinding;)Ljava/lang/Object;", "jsonFormatter", "protoAdapter", "Lcom/squareup/wire/ProtoAdapter;", "listAdapter", "elementAdapter", "(Ljava/lang/Object;)Ljava/lang/Object;", "mapAdapter", "keyFormatter", "valueAdapter", "(Ljava/lang/Object;Lcom/squareup/wire/internal/JsonFormatter;Ljava/lang/Object;)Ljava/lang/Object;", "mapKeyJsonFormatter", "structAdapter", "ByteStringJsonFormatter", "IntAsStringJsonFormatter", "LongAsStringJsonFormatter", "StringJsonFormatter", "UnsignedIntAsNumberJsonFormatter", "UnsignedIntAsStringJsonFormatter", "UnsignedLongAsNumberJsonFormatter", "UnsignedLongAsStringJsonFormatter", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class JsonIntegration<F, A> {
   private final JsonFormatter<?> jsonFormatter(Syntax var1, ProtoAdapter<?> var2) {
      if (!Intrinsics.areEqual(var2, ProtoAdapter.BYTES) && !Intrinsics.areEqual(var2, ProtoAdapter.BYTES_VALUE)) {
         if (Intrinsics.areEqual(var2, ProtoAdapter.DURATION)) {
            return (JsonFormatter)DurationJsonFormatter.INSTANCE;
         } else if (Intrinsics.areEqual(var2, ProtoAdapter.INSTANT)) {
            return (JsonFormatter)InstantJsonFormatter.INSTANCE;
         } else if (var2 instanceof EnumAdapter) {
            return (JsonFormatter)(new EnumJsonFormatter((EnumAdapter)var2));
         } else {
            Syntax var5 = Syntax.PROTO_2;
            Object var4 = null;
            Object var3 = null;
            JsonFormatter var6;
            if (var1 == var5) {
               if (!Intrinsics.areEqual(var2, ProtoAdapter.UINT64)) {
                  var6 = (JsonFormatter)var3;
                  if (!Intrinsics.areEqual(var2, ProtoAdapter.UINT64_VALUE)) {
                     return var6;
                  }
               }

               var6 = (JsonFormatter)JsonIntegration.UnsignedLongAsNumberJsonFormatter.INSTANCE;
               return var6;
            } else {
               if (!Intrinsics.areEqual(var2, ProtoAdapter.UINT32) && !Intrinsics.areEqual(var2, ProtoAdapter.FIXED32) && !Intrinsics.areEqual(var2, ProtoAdapter.UINT32_VALUE)) {
                  if (!Intrinsics.areEqual(var2, ProtoAdapter.INT64) && !Intrinsics.areEqual(var2, ProtoAdapter.SFIXED64) && !Intrinsics.areEqual(var2, ProtoAdapter.SINT64) && !Intrinsics.areEqual(var2, ProtoAdapter.INT64_VALUE)) {
                     if (!Intrinsics.areEqual(var2, ProtoAdapter.FIXED64) && !Intrinsics.areEqual(var2, ProtoAdapter.UINT64)) {
                        var6 = (JsonFormatter)var4;
                        if (!Intrinsics.areEqual(var2, ProtoAdapter.UINT64_VALUE)) {
                           return var6;
                        }
                     }

                     var6 = (JsonFormatter)JsonIntegration.UnsignedLongAsStringJsonFormatter.INSTANCE;
                  } else {
                     var6 = (JsonFormatter)JsonIntegration.LongAsStringJsonFormatter.INSTANCE;
                  }
               } else {
                  var6 = (JsonFormatter)JsonIntegration.UnsignedIntAsNumberJsonFormatter.INSTANCE;
               }

               return var6;
            }
         }
      } else {
         return (JsonFormatter)JsonIntegration.ByteStringJsonFormatter.INSTANCE;
      }
   }

   private final JsonFormatter<?> mapKeyJsonFormatter(ProtoAdapter<?> var1) {
      JsonFormatter var3;
      if (Intrinsics.areEqual(var1, ProtoAdapter.STRING)) {
         var3 = (JsonFormatter)JsonIntegration.StringJsonFormatter.INSTANCE;
      } else if (!Intrinsics.areEqual(var1, ProtoAdapter.INT32) && !Intrinsics.areEqual(var1, ProtoAdapter.SINT32) && !Intrinsics.areEqual(var1, ProtoAdapter.SFIXED32)) {
         if (!Intrinsics.areEqual(var1, ProtoAdapter.FIXED32) && !Intrinsics.areEqual(var1, ProtoAdapter.UINT32)) {
            if (!Intrinsics.areEqual(var1, ProtoAdapter.INT64) && !Intrinsics.areEqual(var1, ProtoAdapter.SFIXED64) && !Intrinsics.areEqual(var1, ProtoAdapter.SINT64)) {
               if (!Intrinsics.areEqual(var1, ProtoAdapter.FIXED64) && !Intrinsics.areEqual(var1, ProtoAdapter.UINT64)) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Unexpected map key type: ");
                  var2.append(var1.getType());
                  throw (Throwable)(new IllegalStateException(var2.toString().toString()));
               }

               var3 = (JsonFormatter)JsonIntegration.UnsignedLongAsStringJsonFormatter.INSTANCE;
            } else {
               var3 = (JsonFormatter)JsonIntegration.LongAsStringJsonFormatter.INSTANCE;
            }
         } else {
            var3 = (JsonFormatter)JsonIntegration.UnsignedIntAsStringJsonFormatter.INSTANCE;
         }
      } else {
         var3 = (JsonFormatter)JsonIntegration.IntAsStringJsonFormatter.INSTANCE;
      }

      return var3;
   }

   public abstract A formatterAdapter(JsonFormatter<?> var1);

   public abstract A frameworkAdapter(F var1, Type var2);

   public final <M extends Message<M, B>, B extends Message.Builder<M, B>> A jsonAdapter(F var1, Syntax var2, FieldBinding<M, B> var3) {
      Intrinsics.checkNotNullParameter(var2, "syntax");
      Intrinsics.checkNotNullParameter(var3, "field");
      if (var3.singleAdapter().isStruct$wire_runtime()) {
         return this.structAdapter(var1);
      } else {
         JsonFormatter var5 = this.jsonFormatter(var2, var3.singleAdapter());
         Object var6;
         if (var5 != null) {
            var6 = this.formatterAdapter(var5);
         } else {
            KClass var7 = var3.singleAdapter().getType();
            Class var8;
            if (var7 != null) {
               var8 = JvmClassMappingKt.getJavaObjectType(var7);
            } else {
               var8 = null;
            }

            Objects.requireNonNull(var8, "null cannot be cast to non-null type java.lang.reflect.Type");
            var6 = this.frameworkAdapter(var1, (Type)var8);
         }

         Object var4;
         if (var3.getLabel().isRepeated()) {
            var4 = this.listAdapter(var6);
         } else {
            var4 = var6;
            if (var3.isMap()) {
               var4 = this.mapAdapter(var1, this.mapKeyJsonFormatter(var3.keyAdapter()), var6);
            }
         }

         return var4;
      }
   }

   public abstract A listAdapter(A var1);

   public abstract A mapAdapter(F var1, JsonFormatter<?> var2, A var3);

   public abstract A structAdapter(F var1);

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\b"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$ByteStringJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "Lokio/ByteString;", "()V", "fromString", "value", "", "toStringOrNumber", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class ByteStringJsonFormatter implements JsonFormatter<ByteString> {
      public static final ByteStringJsonFormatter INSTANCE = new ByteStringJsonFormatter();

      public ByteString fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return ByteString.Companion.decodeBase64(var1);
      }

      public String toStringOrNumber(ByteString var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return var1.base64();
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\t"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$IntAsStringJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "fromString", "value", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "toStringOrNumber", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class IntAsStringJsonFormatter implements JsonFormatter<Integer> {
      public static final IntAsStringJsonFormatter INSTANCE = new IntAsStringJsonFormatter();

      public Integer fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return Integer.parseInt(var1);
      }

      public String toStringOrNumber(int var1) {
         return String.valueOf(var1);
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\t"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$LongAsStringJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "fromString", "value", "", "(Ljava/lang/String;)Ljava/lang/Long;", "toStringOrNumber", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class LongAsStringJsonFormatter implements JsonFormatter<Long> {
      public static final LongAsStringJsonFormatter INSTANCE = new LongAsStringJsonFormatter();

      public Long fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");

         long var2;
         try {
            var2 = Long.parseLong(var1);
         } catch (Exception var5) {
            var2 = (new BigDecimal(var1)).longValueExact();
         }

         return var2;
      }

      public String toStringOrNumber(long var1) {
         return String.valueOf(var1);
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0007"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$StringJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "fromString", "value", "toStringOrNumber", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class StringJsonFormatter implements JsonFormatter<String> {
      public static final StringJsonFormatter INSTANCE = new StringJsonFormatter();

      public String fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return var1;
      }

      public String toStringOrNumber(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return var1;
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$UnsignedIntAsNumberJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "maxInt", "", "power32", "fromString", "value", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "toStringOrNumber", "", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class UnsignedIntAsNumberJsonFormatter implements JsonFormatter<Integer> {
      public static final UnsignedIntAsNumberJsonFormatter INSTANCE = new UnsignedIntAsNumberJsonFormatter();
      private static final long maxInt = 2147483647L;
      private static final long power32 = 4294967296L;

      public Integer fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         long var4 = (long)Double.parseDouble(var1);
         long var2 = var4;
         if (var4 >= 2147483647L) {
            var2 = var4 - 4294967296L;
         }

         return (int)var2;
      }

      public Object toStringOrNumber(int var1) {
         Object var2;
         if (var1 < 0) {
            var2 = (long)var1 + 4294967296L;
         } else {
            var2 = var1;
         }

         return var2;
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$UnsignedIntAsStringJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "power32", "", "fromString", "value", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "toStringOrNumber", "", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class UnsignedIntAsStringJsonFormatter implements JsonFormatter<Integer> {
      public static final UnsignedIntAsStringJsonFormatter INSTANCE = new UnsignedIntAsStringJsonFormatter();
      private static final long power32 = 4294967296L;

      public Integer fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return (int)Long.parseLong(var1);
      }

      public Object toStringOrNumber(int var1) {
         String var2;
         if (var1 < 0) {
            var2 = String.valueOf((long)var1 + 4294967296L);
         } else {
            var2 = String.valueOf(var1);
         }

         return var2;
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$UnsignedLongAsNumberJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "maxLong", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "power64", "fromString", "value", "", "(Ljava/lang/String;)Ljava/lang/Long;", "toStringOrNumber", "", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class UnsignedLongAsNumberJsonFormatter implements JsonFormatter<Long> {
      public static final UnsignedLongAsNumberJsonFormatter INSTANCE = new UnsignedLongAsNumberJsonFormatter();
      private static final BigInteger maxLong = BigInteger.valueOf(Long.MAX_VALUE);
      private static final BigInteger power64 = new BigInteger("18446744073709551616");

      public Long fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");

         BigInteger var6;
         label18: {
            BigInteger var4;
            try {
               var4 = new BigInteger(var1);
            } catch (Exception var5) {
               var6 = (new BigDecimal(var1)).toBigInteger();
               break label18;
            }

            var6 = var4;
         }

         long var2;
         if (var6.compareTo(maxLong) > 0) {
            var2 = var6.subtract(power64).longValue();
         } else {
            var2 = var6.longValue();
         }

         return var2;
      }

      public Object toStringOrNumber(long var1) {
         Object var3;
         if (var1 < 0L) {
            var3 = power64.add(BigInteger.valueOf(var1));
         } else {
            var3 = var1;
         }

         Intrinsics.checkNotNullExpressionValue(var3, "when {\n        value < 0…    else -> value\n      }");
         return var3;
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\t"},
      d2 = {"Lcom/squareup/wire/internal/JsonIntegration$UnsignedLongAsStringJsonFormatter;", "Lcom/squareup/wire/internal/JsonFormatter;", "", "()V", "fromString", "value", "", "(Ljava/lang/String;)Ljava/lang/Long;", "toStringOrNumber", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   private static final class UnsignedLongAsStringJsonFormatter implements JsonFormatter<Long> {
      public static final UnsignedLongAsStringJsonFormatter INSTANCE = new UnsignedLongAsStringJsonFormatter();

      public Long fromString(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         return JsonIntegration.UnsignedLongAsNumberJsonFormatter.INSTANCE.fromString(var1);
      }

      public String toStringOrNumber(long var1) {
         return JsonIntegration.UnsignedLongAsNumberJsonFormatter.INSTANCE.toStringOrNumber(var1).toString();
      }
   }
}
