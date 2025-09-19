package androidx.room;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext.Element.DefaultImpls;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Landroidx/room/TransactionElement;", "Lkotlin/coroutines/CoroutineContext$Element;", "transactionThreadControlJob", "Lkotlinx/coroutines/Job;", "transactionDispatcher", "Lkotlin/coroutines/ContinuationInterceptor;", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/ContinuationInterceptor;)V", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "referenceCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "getTransactionDispatcher$room_ktx_release", "()Lkotlin/coroutines/ContinuationInterceptor;", "acquire", "", "release", "Key", "room-ktx_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TransactionElement implements CoroutineContext.Element {
   public static final Key Key = new Key((DefaultConstructorMarker)null);
   private final AtomicInteger referenceCount;
   private final ContinuationInterceptor transactionDispatcher;
   private final Job transactionThreadControlJob;

   public TransactionElement(Job var1, ContinuationInterceptor var2) {
      Intrinsics.checkNotNullParameter(var1, "transactionThreadControlJob");
      Intrinsics.checkNotNullParameter(var2, "transactionDispatcher");
      super();
      this.transactionThreadControlJob = var1;
      this.transactionDispatcher = var2;
      this.referenceCount = new AtomicInteger(0);
   }

   public final void acquire() {
      this.referenceCount.incrementAndGet();
   }

   public <R> R fold(R var1, Function2<? super R, ? super CoroutineContext.Element, ? extends R> var2) {
      return DefaultImpls.fold((CoroutineContext.Element)this, var1, var2);
   }

   public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> var1) {
      return DefaultImpls.get((CoroutineContext.Element)this, var1);
   }

   public CoroutineContext.Key<TransactionElement> getKey() {
      return (CoroutineContext.Key)Key;
   }

   public final ContinuationInterceptor getTransactionDispatcher$room_ktx_release() {
      return this.transactionDispatcher;
   }

   public CoroutineContext minusKey(CoroutineContext.Key<?> var1) {
      return DefaultImpls.minusKey((CoroutineContext.Element)this, var1);
   }

   public CoroutineContext plus(CoroutineContext var1) {
      return DefaultImpls.plus((CoroutineContext.Element)this, var1);
   }

   public final void release() {
      int var1 = this.referenceCount.decrementAndGet();
      if (var1 >= 0) {
         if (var1 == 0) {
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(this.transactionThreadControlJob, (CancellationException)null, 1, (Object)null);
         }

      } else {
         throw new IllegalStateException("Transaction was never started or was already released.");
      }
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"},
      d2 = {"Landroidx/room/TransactionElement$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/room/TransactionElement;", "()V", "room-ktx_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Key implements CoroutineContext.Key<TransactionElement> {
      private Key() {
      }

      // $FF: synthetic method
      public Key(DefaultConstructorMarker var1) {
         this();
      }
   }
}
