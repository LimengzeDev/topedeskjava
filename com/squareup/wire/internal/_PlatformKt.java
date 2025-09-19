package com.squareup.wire.internal;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000B\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\bH\u0086\b\u001a1\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\f0\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\f*\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\f0\rH\u0086\b*\n\u0010\u000e\"\u00020\u000f2\u00020\u000f*\n\u0010\u0010\"\u00020\u00112\u00020\u0011*\n\u0010\u0012\"\u00020\u00132\u00020\u0013*\n\u0010\u0014\"\u00020\u00152\u00020\u0015¨\u0006\u0016"},
   d2 = {"camelCase", "", "string", "upperCamel", "", "toUnmodifiableList", "", "T", "", "toUnmodifiableMap", "", "K", "V", "", "ObjectStreamException", "Ljava/io/ObjectStreamException;", "ProtocolException", "Ljava/net/ProtocolException;", "Serializable", "Ljava/io/Serializable;", "Throws", "Lkotlin/jvm/Throws;", "wire-runtime"},
   k = 2,
   mv = {1, 4, 0}
)
public final class _PlatformKt {
   public static final String camelCase(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "string");
      StringBuilder var5 = new StringBuilder(var0.length());
      int var2 = 0;

      while(var2 < var0.length()) {
         int var4 = var0.codePointAt(var2);
         int var3 = var2 + Character.charCount(var4);
         if (var4 == 95) {
            var1 = true;
            var2 = var3;
         } else {
            var2 = var4;
            if (var1) {
               if (97 > var4) {
                  var2 = var4;
               } else {
                  var2 = var4;
                  if (122 >= var4) {
                     var2 = var4 - 32;
                  }
               }
            }

            var5.appendCodePoint(var2);
            var1 = false;
            var2 = var3;
         }
      }

      var0 = var5.toString();
      Intrinsics.checkNotNullExpressionValue(var0, "StringBuilder(capacity).…builderAction).toString()");
      return var0;
   }

   // $FF: synthetic method
   public static String camelCase$default(String var0, boolean var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = false;
      }

      return camelCase(var0, var1);
   }

   public static final <T> List<T> toUnmodifiableList(List<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "$this$toUnmodifiableList");
      var0 = Collections.unmodifiableList(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "Collections.unmodifiableList(this)");
      return var0;
   }

   public static final <K, V> Map<K, V> toUnmodifiableMap(Map<K, V> var0) {
      Intrinsics.checkNotNullParameter(var0, "$this$toUnmodifiableMap");
      var0 = Collections.unmodifiableMap(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "Collections.unmodifiableMap(this)");
      return var0;
   }
}
