package com.squareup.kotlinpoet;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¨\u0006\u0003"},
   d2 = {"toJavaIdentifier", "", "suggestion", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class NameAllocatorKt {
   // $FF: synthetic method
   public static final String access$toJavaIdentifier(String var0) {
      return toJavaIdentifier(var0);
   }

   private static final String toJavaIdentifier(String var0) {
      StringBuilder var4 = new StringBuilder();

      int var3;
      for(int var1 = 0; var1 < var0.length(); var1 += Character.charCount(var3)) {
         var3 = var0.codePointAt(var1);
         if (var1 == 0 && !Character.isJavaIdentifierStart(var3) && Character.isJavaIdentifierPart(var3)) {
            var4.append("_");
         }

         int var2;
         if (Character.isJavaIdentifierPart(var3)) {
            var2 = var3;
         } else {
            var2 = 95;
         }

         var4.appendCodePoint(var2);
      }

      var0 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var0, "StringBuilder().apply(builderAction).toString()");
      return var0;
   }
}
