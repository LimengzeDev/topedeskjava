package com.squareup.kotlinpoet;

import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a0\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007\u001a)\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"},
   d2 = {"buildCodeBlock", "Lcom/squareup/kotlinpoet/CodeBlock;", "builderAction", "Lkotlin/Function1;", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "", "Lkotlin/ExtensionFunctionType;", "joinToCode", "", "separator", "", "prefix", "suffix", "withIndent", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class CodeBlocks {
   public static final CodeBlock buildCodeBlock(Function1<? super CodeBlock.Builder, Unit> var0) {
      Intrinsics.checkNotNullParameter(var0, "builderAction");
      CodeBlock.Builder var1 = CodeBlock.Companion.builder();
      var0.invoke(var1);
      return var1.build();
   }

   public static final CodeBlock joinToCode(Collection<CodeBlock> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return joinToCode$default(var0, (CharSequence)null, (CharSequence)null, (CharSequence)null, 7, (Object)null);
   }

   public static final CodeBlock joinToCode(Collection<CodeBlock> var0, CharSequence var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "separator");
      return joinToCode$default(var0, var1, (CharSequence)null, (CharSequence)null, 6, (Object)null);
   }

   public static final CodeBlock joinToCode(Collection<CodeBlock> var0, CharSequence var1, CharSequence var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "separator");
      Intrinsics.checkNotNullParameter(var2, "prefix");
      return joinToCode$default(var0, var1, var2, (CharSequence)null, 4, (Object)null);
   }

   public static final CodeBlock joinToCode(Collection<CodeBlock> var0, CharSequence var1, CharSequence var2, CharSequence var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "separator");
      Intrinsics.checkNotNullParameter(var2, "prefix");
      Intrinsics.checkNotNullParameter(var3, "suffix");
      int var4 = 0;
      Object[] var7 = var0.toArray(new CodeBlock[0]);
      Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      CodeBlock[] var8 = (CodeBlock[])var7;
      int var5 = var8.length;

      String[] var6;
      for(var6 = new String[var5]; var4 < var5; ++var4) {
         var6[var4] = "%L";
      }

      return CodeBlock.Companion.of(ArraysKt.joinToString$default(var6, var1, var2, var3, 0, (CharSequence)null, (Function1)null, 56, (Object)null), Arrays.copyOf(var8, var8.length));
   }

   // $FF: synthetic method
   public static CodeBlock joinToCode$default(Collection var0, CharSequence var1, CharSequence var2, CharSequence var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = (CharSequence)", ";
      }

      if ((var4 & 2) != 0) {
         var2 = (CharSequence)"";
      }

      if ((var4 & 4) != 0) {
         var3 = (CharSequence)"";
      }

      return joinToCode(var0, var1, var2, var3);
   }

   public static final CodeBlock.Builder withIndent(CodeBlock.Builder var0, Function1<? super CodeBlock.Builder, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "builderAction");
      var0 = var0.indent();
      var1.invoke(var0);
      return var0.unindent();
   }
}
