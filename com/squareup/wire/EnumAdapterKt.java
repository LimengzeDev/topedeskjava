package com.squareup.wire;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u0080\b¢\u0006\u0002\u0010\u0007\u001a \u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0006\u001a\u0002H\u0002H\u0080\b¢\u0006\u0002\u0010\n\u001a \u0010\u000b\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0006\u001a\u0002H\u0002H\u0080\b¢\u0006\u0002\u0010\f\u001aC\u0010\r\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0012H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"},
   d2 = {"commonEncode", "", "E", "Lcom/squareup/wire/WireEnum;", "writer", "Lcom/squareup/wire/ProtoWriter;", "value", "(Lcom/squareup/wire/ProtoWriter;Lcom/squareup/wire/WireEnum;)V", "commonEncodedSize", "", "(Lcom/squareup/wire/WireEnum;)I", "commonRedact", "(Lcom/squareup/wire/WireEnum;)Lcom/squareup/wire/WireEnum;", "commonDecode", "Lcom/squareup/wire/EnumAdapter;", "reader", "Lcom/squareup/wire/ProtoReader;", "fromValue", "Lkotlin/Function1;", "(Lcom/squareup/wire/EnumAdapter;Lcom/squareup/wire/ProtoReader;Lkotlin/jvm/functions/Function1;)Lcom/squareup/wire/WireEnum;", "wire-runtime"},
   k = 2,
   mv = {1, 4, 0}
)
public final class EnumAdapterKt {
   public static final <E extends WireEnum> E commonDecode(EnumAdapter<E> var0, ProtoReader var1, Function1<? super Integer, ? extends E> var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$commonDecode");
      Intrinsics.checkNotNullParameter(var1, "reader");
      Intrinsics.checkNotNullParameter(var2, "fromValue");
      int var3 = var1.readVarint32();
      WireEnum var4 = (WireEnum)var2.invoke(var3);
      if (var4 != null) {
         return var4;
      } else {
         throw (Throwable)(new ProtoAdapter.EnumConstantNotFoundException(var3, var0.getType()));
      }
   }

   public static final <E extends WireEnum> void commonEncode(ProtoWriter var0, E var1) {
      Intrinsics.checkNotNullParameter(var0, "writer");
      Intrinsics.checkNotNullParameter(var1, "value");
      var0.writeVarint32(var1.getValue());
   }

   public static final <E extends WireEnum> int commonEncodedSize(E var0) {
      Intrinsics.checkNotNullParameter(var0, "value");
      return ProtoWriter.Companion.varint32Size$wire_runtime(var0.getValue());
   }

   public static final <E extends WireEnum> E commonRedact(E var0) {
      Intrinsics.checkNotNullParameter(var0, "value");
      throw (Throwable)(new UnsupportedOperationException());
   }
}
