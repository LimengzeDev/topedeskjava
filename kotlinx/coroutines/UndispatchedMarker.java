package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext.Element.DefaultImpls;
import kotlin.jvm.functions.Function2;

@Metadata(
   d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
   d2 = {"Lkotlinx/coroutines/UndispatchedMarker;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext$Key;", "()V", "key", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class UndispatchedMarker implements CoroutineContext.Element, CoroutineContext.Key<UndispatchedMarker> {
   public static final UndispatchedMarker INSTANCE = new UndispatchedMarker();

   private UndispatchedMarker() {
   }

   public <R> R fold(R var1, Function2<? super R, ? super CoroutineContext.Element, ? extends R> var2) {
      return DefaultImpls.fold((CoroutineContext.Element)this, var1, var2);
   }

   public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> var1) {
      return DefaultImpls.get((CoroutineContext.Element)this, var1);
   }

   public CoroutineContext.Key<?> getKey() {
      return (CoroutineContext.Key)this;
   }

   public CoroutineContext minusKey(CoroutineContext.Key<?> var1) {
      return DefaultImpls.minusKey((CoroutineContext.Element)this, var1);
   }

   public CoroutineContext plus(CoroutineContext var1) {
      return DefaultImpls.plus((CoroutineContext.Element)this, var1);
   }
}
