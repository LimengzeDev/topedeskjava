package androidx.fragment.app;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\b\u001a-\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\b\u001a;\u0010\n\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\b¨\u0006\u000b"},
   d2 = {"add", "Landroidx/fragment/app/FragmentTransaction;", "F", "Landroidx/fragment/app/Fragment;", "containerViewId", "", "tag", "", "args", "Landroid/os/Bundle;", "replace", "fragment-ktx_release"},
   k = 2,
   mv = {1, 4, 1}
)
public final class FragmentTransactionKt {
   // $FF: synthetic method
   public static final <F extends Fragment> FragmentTransaction add(FragmentTransaction var0, int var1, String var2, Bundle var3) {
      Intrinsics.checkNotNullParameter(var0, "$this$add");
      Intrinsics.reifiedOperationMarker(4, "F");
      var0 = var0.add(var1, Fragment.class, var3, var2);
      Intrinsics.checkNotNullExpressionValue(var0, "add(containerViewId, F::class.java, args, tag)");
      return var0;
   }

   // $FF: synthetic method
   public static final <F extends Fragment> FragmentTransaction add(FragmentTransaction var0, String var1, Bundle var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$add");
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.reifiedOperationMarker(4, "F");
      var0 = var0.add(Fragment.class, var2, var1);
      Intrinsics.checkNotNullExpressionValue(var0, "add(F::class.java, args, tag)");
      return var0;
   }

   // $FF: synthetic method
   public static FragmentTransaction add$default(FragmentTransaction var0, int var1, String var2, Bundle var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = (String)null;
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = (Bundle)null;
         var3 = null;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$add");
      Intrinsics.reifiedOperationMarker(4, "F");
      var0 = var0.add(var1, Fragment.class, var3, var2);
      Intrinsics.checkNotNullExpressionValue(var0, "add(containerViewId, F::class.java, args, tag)");
      return var0;
   }

   // $FF: synthetic method
   public static FragmentTransaction add$default(FragmentTransaction var0, String var1, Bundle var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
         Bundle var5 = (Bundle)null;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$add");
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.reifiedOperationMarker(4, "F");
      var0 = var0.add(Fragment.class, var2, var1);
      Intrinsics.checkNotNullExpressionValue(var0, "add(F::class.java, args, tag)");
      return var0;
   }

   // $FF: synthetic method
   public static final <F extends Fragment> FragmentTransaction replace(FragmentTransaction var0, int var1, String var2, Bundle var3) {
      Intrinsics.checkNotNullParameter(var0, "$this$replace");
      Intrinsics.reifiedOperationMarker(4, "F");
      var0 = var0.replace(var1, Fragment.class, var3, var2);
      Intrinsics.checkNotNullExpressionValue(var0, "replace(containerViewId, F::class.java, args, tag)");
      return var0;
   }

   // $FF: synthetic method
   public static FragmentTransaction replace$default(FragmentTransaction var0, int var1, String var2, Bundle var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = (String)null;
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = (Bundle)null;
         var3 = null;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$replace");
      Intrinsics.reifiedOperationMarker(4, "F");
      var0 = var0.replace(var1, Fragment.class, var3, var2);
      Intrinsics.checkNotNullExpressionValue(var0, "replace(containerViewId, F::class.java, args, tag)");
      return var0;
   }
}
