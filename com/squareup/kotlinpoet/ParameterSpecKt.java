package com.squareup.kotlinpoet;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a:\u0010\u0003\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000bH\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"ALLOWED_PARAMETER_MODIFIERS", "", "Lcom/squareup/kotlinpoet/KModifier;", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "", "Lcom/squareup/kotlinpoet/ParameterSpec;", "codeWriter", "forceNewLines", "", "emitBlock", "Lkotlin/Function1;", "", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ParameterSpecKt {
   private static final Set<KModifier> ALLOWED_PARAMETER_MODIFIERS;

   static {
      ALLOWED_PARAMETER_MODIFIERS = SetsKt.setOf(new KModifier[]{KModifier.VARARG, KModifier.NOINLINE, KModifier.CROSSINLINE});
   }

   // $FF: synthetic method
   public static final Set access$getALLOWED_PARAMETER_MODIFIERS$p() {
      return ALLOWED_PARAMETER_MODIFIERS;
   }

   public static final CodeWriter emit(List<ParameterSpec> var0, CodeWriter var1, boolean var2, Function1<? super ParameterSpec, Unit> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      Intrinsics.checkNotNullParameter(var3, "emitBlock");
      CodeWriter.emit$default(var1, "(", false, 2, (Object)null);
      if (((Collection)var0).isEmpty() ^ true) {
         boolean var4;
         if (var0.size() <= 2 && !var2) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (var4) {
            CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
            var1.indent(1);
         }

         Iterator var6 = ((Iterable)var0).iterator();

         for(int var5 = 0; var6.hasNext(); ++var5) {
            Object var8 = var6.next();
            if (var5 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            ParameterSpec var7 = (ParameterSpec)var8;
            if (var5 > 0) {
               String var9;
               if (var4) {
                  var9 = "\n";
               } else {
                  var9 = ", ";
               }

               CodeWriter.emit$default(var1, var9, false, 2, (Object)null);
            }

            var3.invoke(var7);
            if (var4) {
               CodeWriter.emit$default(var1, ",", false, 2, (Object)null);
            }
         }

         if (var4) {
            var1.unindent(1);
            CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
         }
      }

      return CodeWriter.emit$default(var1, ")", false, 2, (Object)null);
   }

   // $FF: synthetic method
   public static CodeWriter emit$default(List var0, CodeWriter var1, boolean var2, Function1 var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = false;
      }

      if ((var4 & 4) != 0) {
         var3 = (Function1)(new Function1<ParameterSpec, Unit>(var1) {
            final CodeWriter $codeWriter;

            {
               this.$codeWriter = var1;
            }

            public final void invoke(ParameterSpec var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               ParameterSpec.emit$kotlinpoet$default(var1, this.$codeWriter, false, false, false, 14, (Object)null);
            }
         });
      }

      return emit(var0, var1, var2, var3);
   }
}
