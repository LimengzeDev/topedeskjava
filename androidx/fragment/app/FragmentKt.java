package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b\u001aJ\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000426\u0010\n\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\u000b¨\u0006\u000f"},
   d2 = {"clearFragmentResult", "", "Landroidx/fragment/app/Fragment;", "requestKey", "", "clearFragmentResultListener", "setFragmentResult", "result", "Landroid/os/Bundle;", "setFragmentResultListener", "listener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "bundle", "fragment-ktx_release"},
   k = 2,
   mv = {1, 4, 1}
)
public final class FragmentKt {
   public static final void clearFragmentResult(Fragment var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$clearFragmentResult");
      Intrinsics.checkNotNullParameter(var1, "requestKey");
      var0.getParentFragmentManager().clearFragmentResult(var1);
   }

   public static final void clearFragmentResultListener(Fragment var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$clearFragmentResultListener");
      Intrinsics.checkNotNullParameter(var1, "requestKey");
      var0.getParentFragmentManager().clearFragmentResultListener(var1);
   }

   public static final void setFragmentResult(Fragment var0, String var1, Bundle var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$setFragmentResult");
      Intrinsics.checkNotNullParameter(var1, "requestKey");
      Intrinsics.checkNotNullParameter(var2, "result");
      var0.getParentFragmentManager().setFragmentResult(var1, var2);
   }

   public static final void setFragmentResultListener(Fragment var0, String var1, Function2<? super String, ? super Bundle, Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$setFragmentResultListener");
      Intrinsics.checkNotNullParameter(var1, "requestKey");
      Intrinsics.checkNotNullParameter(var2, "listener");
      var0.getParentFragmentManager().setFragmentResultListener(var1, (LifecycleOwner)var0, (FragmentResultListener)(new FragmentKt$sam$androidx_fragment_app_FragmentResultListener$0(var2)));
   }
}
