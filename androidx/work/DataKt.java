package androidx.work;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a>\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0086\b¢\u0006\u0002\u0010\u0007\u001a!\u0010\b\u001a\u00020\t\"\n\b\u0000\u0010\n\u0018\u0001*\u00020\u0006*\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\b¨\u0006\f"},
   d2 = {"workDataOf", "Landroidx/work/Data;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroidx/work/Data;", "hasKeyWithValueOfType", "", "T", "key", "work-runtime-ktx_release"},
   k = 2,
   mv = {1, 1, 16}
)
public final class DataKt {
   // $FF: synthetic method
   public static final <T> boolean hasKeyWithValueOfType(Data var0, String var1) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$hasKeyWithValueOfType");
      Intrinsics.checkParameterIsNotNull(var1, "key");
      Intrinsics.reifiedOperationMarker(4, "T");
      return var0.hasKeyWithValueOfType(var1, Object.class);
   }

   public static final Data workDataOf(Pair<String, ? extends Object>... var0) {
      Intrinsics.checkParameterIsNotNull(var0, "pairs");
      Data.Builder var3 = new Data.Builder();
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Pair var4 = var0[var1];
         var3.put((String)var4.getFirst(), var4.getSecond());
      }

      Data var5 = var3.build();
      Intrinsics.checkExpressionValueIsNotNull(var5, "dataBuilder.build()");
      return var5;
   }
}
