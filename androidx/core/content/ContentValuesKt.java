package androidx.core.content;

import android.content.ContentValues;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0002\u0010\u0007¨\u0006\b"},
   d2 = {"contentValuesOf", "Landroid/content/ContentValues;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroid/content/ContentValues;", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class ContentValuesKt {
   public static final ContentValues contentValuesOf(Pair<String, ? extends Object>... var0) {
      Intrinsics.checkNotNullParameter(var0, "pairs");
      ContentValues var4 = new ContentValues(var0.length);
      int var2 = var0.length;
      int var1 = 0;

      while(var1 < var2) {
         Pair var5 = var0[var1];
         ++var1;
         String var3 = (String)var5.component1();
         Object var8 = var5.component2();
         if (var8 == null) {
            var4.putNull(var3);
         } else if (var8 instanceof String) {
            var4.put(var3, (String)var8);
         } else if (var8 instanceof Integer) {
            var4.put(var3, (Integer)var8);
         } else if (var8 instanceof Long) {
            var4.put(var3, (Long)var8);
         } else if (var8 instanceof Boolean) {
            var4.put(var3, (Boolean)var8);
         } else if (var8 instanceof Float) {
            var4.put(var3, (Float)var8);
         } else if (var8 instanceof Double) {
            var4.put(var3, (Double)var8);
         } else if (var8 instanceof byte[]) {
            var4.put(var3, (byte[])var8);
         } else if (var8 instanceof Byte) {
            var4.put(var3, (Byte)var8);
         } else {
            if (!(var8 instanceof Short)) {
               String var7 = var8.getClass().getCanonicalName();
               StringBuilder var6 = new StringBuilder();
               var6.append("Illegal value type ");
               var6.append(var7);
               var6.append(" for key \"");
               var6.append(var3);
               var6.append('"');
               throw new IllegalArgumentException(var6.toString());
            }

            var4.put(var3, (Short)var8);
         }
      }

      return var4;
   }
}
