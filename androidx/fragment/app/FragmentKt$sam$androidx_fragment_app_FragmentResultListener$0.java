package androidx.fragment.app;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   k = 3,
   mv = {1, 4, 1}
)
final class FragmentKt$sam$androidx_fragment_app_FragmentResultListener$0 implements FragmentResultListener {
   private final Function2 function;

   FragmentKt$sam$androidx_fragment_app_FragmentResultListener$0(Function2 var1) {
      this.function = var1;
   }

   // $FF: synthetic method
   public final void onFragmentResult(String var1, Bundle var2) {
      Intrinsics.checkNotNullParameter(var1, "p0");
      Intrinsics.checkNotNullParameter(var2, "p1");
      Intrinsics.checkNotNullExpressionValue(this.function.invoke(var1, var2), "invoke(...)");
   }
}
