package androidx.core.os;

import android.os.PersistableBundle;
import android.os.Build.VERSION;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\"\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b"},
   d2 = {"persistableBundleOf", "Landroid/os/PersistableBundle;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Landroid/os/PersistableBundle;", "core-ktx_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class PersistableBundleKt {
   public static final PersistableBundle persistableBundleOf(Pair<String, ? extends Object>... var0) {
      Intrinsics.checkNotNullParameter(var0, "pairs");
      PersistableBundle var4 = new PersistableBundle(var0.length);
      int var2 = var0.length;
      int var1 = 0;

      while(var1 < var2) {
         Pair var5 = var0[var1];
         ++var1;
         String var3 = (String)var5.component1();
         Object var6 = var5.component2();
         if (var6 == null) {
            var4.putString(var3, (String)null);
         } else {
            StringBuilder var7;
            if (var6 instanceof Boolean) {
               if (VERSION.SDK_INT < 22) {
                  var7 = new StringBuilder();
                  var7.append("Illegal value type boolean for key \"");
                  var7.append(var3);
                  var7.append('"');
                  throw new IllegalArgumentException(var7.toString());
               }

               var4.putBoolean(var3, (Boolean)var6);
            } else if (var6 instanceof Double) {
               var4.putDouble(var3, ((Number)var6).doubleValue());
            } else if (var6 instanceof Integer) {
               var4.putInt(var3, ((Number)var6).intValue());
            } else if (var6 instanceof Long) {
               var4.putLong(var3, ((Number)var6).longValue());
            } else if (var6 instanceof String) {
               var4.putString(var3, (String)var6);
            } else if (var6 instanceof boolean[]) {
               if (VERSION.SDK_INT < 22) {
                  var7 = new StringBuilder();
                  var7.append("Illegal value type boolean[] for key \"");
                  var7.append(var3);
                  var7.append('"');
                  throw new IllegalArgumentException(var7.toString());
               }

               var4.putBooleanArray(var3, (boolean[])var6);
            } else if (var6 instanceof double[]) {
               var4.putDoubleArray(var3, (double[])var6);
            } else if (var6 instanceof int[]) {
               var4.putIntArray(var3, (int[])var6);
            } else if (var6 instanceof long[]) {
               var4.putLongArray(var3, (long[])var6);
            } else {
               String var8;
               if (!(var6 instanceof Object[])) {
                  var8 = var6.getClass().getCanonicalName();
                  var7 = new StringBuilder();
                  var7.append("Illegal value type ");
                  var7.append(var8);
                  var7.append(" for key \"");
                  var7.append(var3);
                  var7.append('"');
                  throw new IllegalArgumentException(var7.toString());
               }

               Class var9 = var6.getClass().getComponentType();
               Intrinsics.checkNotNull(var9);
               if (!String.class.isAssignableFrom(var9)) {
                  var8 = var9.getCanonicalName();
                  var7 = new StringBuilder();
                  var7.append("Illegal value array type ");
                  var7.append(var8);
                  var7.append(" for key \"");
                  var7.append(var3);
                  var7.append('"');
                  throw new IllegalArgumentException(var7.toString());
               }

               Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
               var4.putStringArray(var3, (String[])var6);
            }
         }
      }

      return var4;
   }
}
