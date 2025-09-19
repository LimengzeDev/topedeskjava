package androidx.lifecycle;

import androidx.arch.core.util.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0086\b\u001a;\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0014\b\u0004\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006H\u0086\b\u001aA\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u001a\b\u0004\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00010\u0006H\u0086\b¨\u0006\b"},
   d2 = {"distinctUntilChanged", "Landroidx/lifecycle/LiveData;", "X", "map", "Y", "transform", "Lkotlin/Function1;", "switchMap", "lifecycle-livedata-ktx_release"},
   k = 2,
   mv = {1, 1, 15}
)
public final class TransformationsKt {
   public static final <X> LiveData<X> distinctUntilChanged(LiveData<X> var0) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$distinctUntilChanged");
      var0 = Transformations.distinctUntilChanged(var0);
      Intrinsics.checkExpressionValueIsNotNull(var0, "Transformations.distinctUntilChanged(this)");
      return var0;
   }

   public static final <X, Y> LiveData<Y> map(LiveData<X> var0, Function1<? super X, ? extends Y> var1) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$map");
      Intrinsics.checkParameterIsNotNull(var1, "transform");
      var0 = Transformations.map(var0, (Function)(new Function<X, Y>(var1) {
         final Function1 $transform;

         public {
            this.$transform = var1;
         }

         public final Y apply(X var1) {
            return this.$transform.invoke(var1);
         }
      }));
      Intrinsics.checkExpressionValueIsNotNull(var0, "Transformations.map(this) { transform(it) }");
      return var0;
   }

   public static final <X, Y> LiveData<Y> switchMap(LiveData<X> var0, Function1<? super X, ? extends LiveData<Y>> var1) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$switchMap");
      Intrinsics.checkParameterIsNotNull(var1, "transform");
      var0 = Transformations.switchMap(var0, (Function)(new Function<X, LiveData<Y>>(var1) {
         final Function1 $transform;

         public {
            this.$transform = var1;
         }

         public final LiveData<Y> apply(X var1) {
            return (LiveData)this.$transform.invoke(var1);
         }
      }));
      Intrinsics.checkExpressionValueIsNotNull(var0, "Transformations.switchMap(this) { transform(it) }");
      return var0;
   }
}
