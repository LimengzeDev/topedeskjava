package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\fH\u0000\u001a%\u0010\u0006\u001a\u00020\u00012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\fH\u0080\bø\u0001\u0000\u001a\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000f"},
   d2 = {"NO_PACKAGE", "", "NULLABLE_ANY", "Lcom/squareup/kotlinpoet/TypeName;", "getNULLABLE_ANY", "()Lcom/squareup/kotlinpoet/TypeName;", "buildCodeString", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "builderAction", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "extractMemberName", "part", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class CodeWriterKt {
   private static final String NO_PACKAGE = new String();
   private static final TypeName NULLABLE_ANY;

   static {
      NULLABLE_ANY = TypeName.copy$default((TypeName)TypeNames.ANY, true, (List)null, 2, (Object)null);
   }

   // $FF: synthetic method
   public static final String access$extractMemberName(String var0) {
      return extractMemberName(var0);
   }

   // $FF: synthetic method
   public static final String access$getNO_PACKAGE$p() {
      return NO_PACKAGE;
   }

   public static final String buildCodeString(CodeWriter var0, Function1<? super CodeWriter, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "codeWriter");
      Intrinsics.checkNotNullParameter(var1, "builderAction");
      StringBuilder var3 = new StringBuilder();
      Closeable var2 = (Closeable)(new LineWrapper((Appendable)var3, "  ", Integer.MAX_VALUE));

      try {
         LineWrapper var4 = (LineWrapper)var2;
         LineWrapper var5 = CodeWriter.access$getOut$p(var0);
         CodeWriter.access$setOut$p(var0, var4);
         var1.invoke(var0);
         CodeWriter.access$setOut$p(var0, var5);
         Unit var12 = Unit.INSTANCE;
      } catch (Throwable var11) {
         Throwable var14 = var11;

         try {
            throw var14;
         } finally {
            CloseableKt.closeFinally(var2, var11);
         }
      }

      CloseableKt.closeFinally(var2, (Throwable)null);
      String var13 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var13, "stringBuilder.toString()");
      return var13;
   }

   public static final String buildCodeString(Function1<? super CodeWriter, Unit> var0) {
      Intrinsics.checkNotNullParameter(var0, "builderAction");
      StringBuilder var2 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         var0.invoke((CodeWriter)var1);
         Unit var10 = Unit.INSTANCE;
      } catch (Throwable var8) {
         Throwable var9 = var8;

         try {
            throw var9;
         } finally {
            InlineMarker.finallyStart(1);
            CloseableKt.closeFinally(var1, var8);
            InlineMarker.finallyEnd(1);
         }
      }

      InlineMarker.finallyStart(1);
      CloseableKt.closeFinally(var1, (Throwable)null);
      InlineMarker.finallyEnd(1);
      String var11 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var11, "stringBuilder.toString()");
      return var11;
   }

   private static final String extractMemberName(String var0) {
      if (!Character.isJavaIdentifierStart(var0.charAt(0))) {
         StringBuilder var4 = new StringBuilder();
         var4.append("not an identifier: ");
         var4.append(var0);
         throw new IllegalArgumentException(var4.toString().toString());
      } else {
         int var2 = var0.length();
         if (1 <= var2) {
            int var1 = 1;

            while(true) {
               String var3 = var0.substring(0, var1);
               Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String…ing(startIndex, endIndex)");
               if (!UtilKt.isIdentifier(var3)) {
                  var0 = var0.substring(0, var1 - 1);
                  Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String…ing(startIndex, endIndex)");
                  return var0;
               }

               if (var1 == var2) {
                  break;
               }

               ++var1;
            }
         }

         return var0;
      }
   }

   public static final TypeName getNULLABLE_ANY() {
      return NULLABLE_ANY;
   }
}
