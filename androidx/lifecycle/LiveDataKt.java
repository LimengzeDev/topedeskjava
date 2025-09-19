package androidx.lifecycle;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a@\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0004\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"},
   d2 = {"observe", "Landroidx/lifecycle/Observer;", "T", "Landroidx/lifecycle/LiveData;", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onChanged", "Lkotlin/Function1;", "", "lifecycle-livedata-core-ktx_release"},
   k = 2,
   mv = {1, 4, 1}
)
public final class LiveDataKt {
   @Deprecated(
      message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\""
   )
   public static final <T> Observer<T> observe(LiveData<T> var0, LifecycleOwner var1, Function1<? super T, Unit> var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$observe");
      Intrinsics.checkNotNullParameter(var1, "owner");
      Intrinsics.checkNotNullParameter(var2, "onChanged");
      Observer var3 = (Observer)(new Observer<T>(var2) {
         final Function1 $onChanged;

         public {
            this.$onChanged = var1;
         }

         public final void onChanged(T var1) {
            this.$onChanged.invoke(var1);
         }
      });
      var0.observe(var1, var3);
      return var3;
   }
}
