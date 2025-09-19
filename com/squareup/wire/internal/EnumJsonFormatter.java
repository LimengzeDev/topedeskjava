package com.squareup.wire.internal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireEnumConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/squareup/wire/internal/EnumJsonFormatter;", "E", "Lcom/squareup/wire/WireEnum;", "Lcom/squareup/wire/internal/JsonFormatter;", "adapter", "Lcom/squareup/wire/EnumAdapter;", "(Lcom/squareup/wire/EnumAdapter;)V", "stringToValue", "", "", "valueToString", "fromString", "value", "(Ljava/lang/String;)Lcom/squareup/wire/WireEnum;", "toStringOrNumber", "(Lcom/squareup/wire/WireEnum;)Ljava/lang/String;", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class EnumJsonFormatter<E extends WireEnum> implements JsonFormatter<E> {
   private final Map<String, E> stringToValue;
   private final Map<E, String> valueToString;

   public EnumJsonFormatter(EnumAdapter<E> var1) {
      Intrinsics.checkNotNullParameter(var1, "adapter");
      super();
      Map var5 = (Map)(new LinkedHashMap());
      Map var6 = (Map)(new LinkedHashMap());
      KClass var10 = var1.getType();
      Intrinsics.checkNotNull(var10);
      Class var11 = JvmClassMappingKt.getJavaClass(var10);
      Objects.requireNonNull(var11, "null cannot be cast to non-null type java.lang.Class<E>");
      WireEnum[] var7 = (WireEnum[])var11.getEnumConstants();
      int var4 = var7.length;

      for(int var2 = 0; var2 < var4; ++var2) {
         WireEnum var8 = var7[var2];
         Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Enum<*>");
         String var9 = ((Enum)var8).name();
         var5.put(var9, var8);
         var5.put(String.valueOf(var8.getValue()), var8);
         var6.put(var8, var9);
         WireEnumConstant var12 = (WireEnumConstant)var11.getDeclaredField(var9).getAnnotation(WireEnumConstant.class);
         if (var12 != null) {
            boolean var3;
            if (((CharSequence)var12.declaredName()).length() > 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               var5.put(var12.declaredName(), var8);
               var6.put(var8, var12.declaredName());
            }
         }
      }

      this.stringToValue = var5;
      this.valueToString = var6;
   }

   public E fromString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      return (WireEnum)this.stringToValue.get(var1);
   }

   public String toStringOrNumber(E var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      Object var2 = this.valueToString.get(var1);
      Intrinsics.checkNotNull(var2);
      return (String)var2;
   }
}
