package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u001e\u0010\u0003\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004\"\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0004\"\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u0007\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\n0\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"},
   d2 = {"awaitAll", "", "T", "deferreds", "", "Lkotlinx/coroutines/Deferred;", "([Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinAll", "", "jobs", "Lkotlinx/coroutines/Job;", "([Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class AwaitKt {
   public static final <T> Object awaitAll(Collection<? extends Deferred<? extends T>> var0, Continuation<? super List<? extends T>> var1) {
      if (var0.isEmpty()) {
         return CollectionsKt.emptyList();
      } else {
         Object[] var2 = var0.toArray(new Deferred[0]);
         Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (new AwaitAll((Deferred[])var2)).await(var1);
      }
   }

   public static final <T> Object awaitAll(Deferred<? extends T>[] var0, Continuation<? super List<? extends T>> var1) {
      boolean var2;
      if (var0.length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2 ? CollectionsKt.emptyList() : (new AwaitAll(var0)).await(var1);
   }

   public static final Object joinAll(Collection<? extends Job> var0, Continuation<? super Unit> var1) {
      Object var6;
      label28: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var6 = var3;
               break label28;
            }
         }

         var6 = new ContinuationImpl(var1) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return AwaitKt.joinAll((Collection)null, (Continuation)this);
            }
         };
      }

      Object var4 = ((<undefinedtype>)var6).result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var6).label;
      Iterator var5;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var5 = (Iterator)((<undefinedtype>)var6).L$0;
         ResultKt.throwOnFailure(var4);
      } else {
         ResultKt.throwOnFailure(var4);
         var5 = ((Iterable)var0).iterator();
      }

      Job var8;
      do {
         if (!var5.hasNext()) {
            return Unit.INSTANCE;
         }

         var8 = (Job)var5.next();
         ((<undefinedtype>)var6).L$0 = var5;
         ((<undefinedtype>)var6).label = 1;
      } while(var8.join((Continuation)var6) != var7);

      return var7;
   }

   public static final Object joinAll(Job[] var0, Continuation<? super Unit> var1) {
      Object var6;
      label28: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var1;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var6 = var4;
               break label28;
            }
         }

         var6 = new ContinuationImpl(var1) {
            int I$0;
            int I$1;
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return AwaitKt.joinAll((Job[])null, (Continuation)this);
            }
         };
      }

      Object var5 = ((<undefinedtype>)var6).result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var6).label;
      int var3;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var3 = ((<undefinedtype>)var6).I$1;
         var2 = ((<undefinedtype>)var6).I$0;
         var0 = (Job[])((<undefinedtype>)var6).L$0;
         ResultKt.throwOnFailure(var5);
      } else {
         ResultKt.throwOnFailure(var5);
         var3 = var0.length;
         var2 = 0;
      }

      Job var8;
      do {
         if (var2 >= var3) {
            return Unit.INSTANCE;
         }

         var8 = var0[var2];
         ++var2;
         ((<undefinedtype>)var6).L$0 = var0;
         ((<undefinedtype>)var6).I$0 = var2;
         ((<undefinedtype>)var6).I$1 = var3;
         ((<undefinedtype>)var6).label = 1;
      } while(var8.join((Continuation)var6) != var7);

      return var7;
   }
}
