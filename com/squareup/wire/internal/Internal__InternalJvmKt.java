package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

// $FF: synthetic class
@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f\u001a,\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\b2\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\b0\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f\"'\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000f"},
   d2 = {"identityOrNull", "E", "Lcom/squareup/wire/WireEnum;", "Ljava/lang/Class;", "getIdentityOrNull", "(Ljava/lang/Class;)Lcom/squareup/wire/WireEnum;", "redactElements", "", "T", "list", "Ljava/util/List;", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "map", "Ljava/util/Map;", "wire-runtime"},
   k = 5,
   mv = {1, 4, 0},
   xs = "com/squareup/wire/internal/Internal"
)
final class Internal__InternalJvmKt {
   public static final <E extends WireEnum> E getIdentityOrNull(Class<E> var0) {
      Intrinsics.checkNotNullParameter(var0, "$this$identityOrNull");
      Object[] var5 = var0.getEnumConstants();
      Intrinsics.checkNotNullExpressionValue(var5, "enumConstants");
      int var3 = var5.length;
      int var1 = 0;

      Object var6;
      while(true) {
         if (var1 >= var3) {
            var6 = null;
            break;
         }

         var6 = var5[var1];
         WireEnum var4 = (WireEnum)var6;
         Objects.requireNonNull(var4, "null cannot be cast to non-null type com.squareup.wire.WireEnum");
         boolean var2;
         if (var4.getValue() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            break;
         }

         ++var1;
      }

      return (WireEnum)var6;
   }

   public static final <T> void redactElements(List<T> var0, ProtoAdapter<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "list");
      Intrinsics.checkNotNullParameter(var1, "adapter");
      int var3 = var0.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         var0.set(var2, var1.redact(var0.get(var2)));
      }

   }

   public static final <T> void redactElements(Map<?, T> var0, ProtoAdapter<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "map");
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Iterator var2 = var0.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         var3.setValue(var1.redact(var3.getValue()));
      }

   }
}
