package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;

@Metadata(
   d1 = {"kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__ShareKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt"},
   k = 4,
   mv = {1, 6, 0},
   xi = 48
)
public final class FlowKt {
   public static final String DEFAULT_CONCURRENCY_PROPERTY_NAME = "kotlinx.coroutines.flow.defaultConcurrency";

   public static final <T> Flow<T> asFlow(Iterable<? extends T> var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final <T> Flow<T> asFlow(Iterator<? extends T> var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final <T> Flow<T> asFlow(Function0<? extends T> var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final <T> Flow<T> asFlow(Function1<? super Continuation<? super T>, ? extends Object> var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final Flow<Integer> asFlow(IntRange var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final Flow<Long> asFlow(LongRange var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final <T> Flow<T> asFlow(Sequence<? extends T> var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   @Deprecated(
      level = DeprecationLevel.WARNING,
      message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow"
   )
   public static final <T> Flow<T> asFlow(BroadcastChannel<T> var0) {
      return FlowKt__ChannelsKt.asFlow(var0);
   }

   public static final Flow<Integer> asFlow(int[] var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final Flow<Long> asFlow(long[] var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final <T> Flow<T> asFlow(T[] var0) {
      return FlowKt__BuildersKt.asFlow(var0);
   }

   public static final <T> SharedFlow<T> asSharedFlow(MutableSharedFlow<T> var0) {
      return FlowKt__ShareKt.asSharedFlow(var0);
   }

   public static final <T> StateFlow<T> asStateFlow(MutableStateFlow<T> var0) {
      return FlowKt__ShareKt.asStateFlow(var0);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.4.0, binary compatibility with earlier versions"
   )
   public static final Flow buffer(Flow var0, int var1) {
      return FlowKt__ContextKt.buffer(var0, var1);
   }

   public static final <T> Flow<T> buffer(Flow<? extends T> var0, int var1, BufferOverflow var2) {
      return FlowKt__ContextKt.buffer(var0, var1, var2);
   }

   // $FF: synthetic method
   public static Flow buffer$default(Flow var0, int var1, int var2, Object var3) {
      return FlowKt__ContextKt.buffer$default(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static Flow buffer$default(Flow var0, int var1, BufferOverflow var2, int var3, Object var4) {
      return FlowKt__ContextKt.buffer$default(var0, var1, var2, var3, var4);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'cache()' is 'shareIn' with unlimited replay and 'started = SharingStared.Lazily' argument'",
      replaceWith = @ReplaceWith(
   expression = "this.shareIn(scope, Int.MAX_VALUE, started = SharingStared.Lazily)",
   imports = {}
)
   )
   public static final <T> Flow<T> cache(Flow<? extends T> var0) {
      return FlowKt__MigrationKt.cache(var0);
   }

   public static final <T> Flow<T> callbackFlow(Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> var0) {
      return FlowKt__BuildersKt.callbackFlow(var0);
   }

   public static final <T> Flow<T> cancellable(Flow<? extends T> var0) {
      return FlowKt__ContextKt.cancellable(var0);
   }

   public static final <T> Flow<T> catch(Flow<? extends T> var0, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__ErrorsKt.catch(var0, var1);
   }

   public static final <T> Object catchImpl(Flow<? extends T> var0, FlowCollector<? super T> var1, Continuation<? super Throwable> var2) {
      return FlowKt__ErrorsKt.catchImpl(var0, var1, var2);
   }

   public static final <T> Flow<T> channelFlow(Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> var0) {
      return FlowKt__BuildersKt.channelFlow(var0);
   }

   public static final Object collect(Flow<?> var0, Continuation<? super Unit> var1) {
      return FlowKt__CollectKt.collect(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Backwards compatibility with JS and K/N"
   )
   public static final <T> Object collect(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Continuation<? super Unit> var2) {
      return FlowKt__CollectKt.collect(var0, var1, var2);
   }

   public static final <T> Object collectIndexed(Flow<? extends T> var0, Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Continuation<? super Unit> var2) {
      return FlowKt__CollectKt.collectIndexed(var0, var1, var2);
   }

   public static final <T> Object collectLatest(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Continuation<? super Unit> var2) {
      return FlowKt__CollectKt.collectLatest(var0, var1, var2);
   }

   public static final <T> Object collectWhile(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super Unit> var2) {
      return FlowKt__LimitKt.collectWhile(var0, var1, var2);
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combine(Iterable<? extends Flow<? extends T>> var0, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> var1) {
      return FlowKt__ZipKt.combine(var0, var1);
   }

   public static final <T1, T2, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__ZipKt.combine(var0, var1, var2);
   }

   public static final <T1, T2, T3, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> var3) {
      return FlowKt__ZipKt.combine(var0, var1, var2, var3);
   }

   public static final <T1, T2, T3, T4, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> var4) {
      return FlowKt__ZipKt.combine(var0, var1, var2, var3, var4);
   }

   public static final <T1, T2, T3, T4, T5, R> Flow<R> combine(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Flow<? extends T5> var4, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> var5) {
      return FlowKt__ZipKt.combine(var0, var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combine(Flow<? extends T>[] var0, Function2<? super T[], ? super Continuation<? super R>, ? extends Object> var1) {
      return FlowKt__ZipKt.combine(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'combineLatest' is 'combine'",
      replaceWith = @ReplaceWith(
   expression = "this.combine(other, transform)",
   imports = {}
)
   )
   public static final <T1, T2, R> Flow<R> combineLatest(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__MigrationKt.combineLatest(var0, var1, var2);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'combineLatest' is 'combine'",
      replaceWith = @ReplaceWith(
   expression = "combine(this, other, other2, transform)",
   imports = {}
)
   )
   public static final <T1, T2, T3, R> Flow<R> combineLatest(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> var3) {
      return FlowKt__MigrationKt.combineLatest(var0, var1, var2, var3);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'combineLatest' is 'combine'",
      replaceWith = @ReplaceWith(
   expression = "combine(this, other, other2, other3, transform)",
   imports = {}
)
   )
   public static final <T1, T2, T3, T4, R> Flow<R> combineLatest(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> var4) {
      return FlowKt__MigrationKt.combineLatest(var0, var1, var2, var3, var4);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'combineLatest' is 'combine'",
      replaceWith = @ReplaceWith(
   expression = "combine(this, other, other2, other3, transform)",
   imports = {}
)
   )
   public static final <T1, T2, T3, T4, T5, R> Flow<R> combineLatest(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Flow<? extends T5> var4, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> var5) {
      return FlowKt__MigrationKt.combineLatest(var0, var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combineTransform(Iterable<? extends Flow<? extends T>> var0, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__ZipKt.combineTransform(var0, var1);
   }

   public static final <T1, T2, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> var2) {
      return FlowKt__ZipKt.combineTransform(var0, var1, var2);
   }

   public static final <T1, T2, T3, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Function5<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> var3) {
      return FlowKt__ZipKt.combineTransform(var0, var1, var2, var3);
   }

   public static final <T1, T2, T3, T4, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Function6<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> var4) {
      return FlowKt__ZipKt.combineTransform(var0, var1, var2, var3, var4);
   }

   public static final <T1, T2, T3, T4, T5, R> Flow<R> combineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Flow<? extends T3> var2, Flow<? extends T4> var3, Flow<? extends T5> var4, Function7<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> var5) {
      return FlowKt__ZipKt.combineTransform(var0, var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static final <T, R> Flow<R> combineTransform(Flow<? extends T>[] var0, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__ZipKt.combineTransform(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'compose' is 'let'",
      replaceWith = @ReplaceWith(
   expression = "let(transformer)",
   imports = {}
)
   )
   public static final <T, R> Flow<R> compose(Flow<? extends T> var0, Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> var1) {
      return FlowKt__MigrationKt.compose(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'concatMap' is 'flatMapConcat'",
      replaceWith = @ReplaceWith(
   expression = "flatMapConcat(mapper)",
   imports = {}
)
   )
   public static final <T, R> Flow<R> concatMap(Flow<? extends T> var0, Function1<? super T, ? extends Flow<? extends R>> var1) {
      return FlowKt__MigrationKt.concatMap(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'",
      replaceWith = @ReplaceWith(
   expression = "onCompletion { emit(value) }",
   imports = {}
)
   )
   public static final <T> Flow<T> concatWith(Flow<? extends T> var0, T var1) {
      return FlowKt__MigrationKt.concatWith(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { if (it == null) emitAll(other) }'",
      replaceWith = @ReplaceWith(
   expression = "onCompletion { if (it == null) emitAll(other) }",
   imports = {}
)
   )
   public static final <T> Flow<T> concatWith(Flow<? extends T> var0, Flow<? extends T> var1) {
      return FlowKt__MigrationKt.concatWith(var0, var1);
   }

   public static final <T> Flow<T> conflate(Flow<? extends T> var0) {
      return FlowKt__ContextKt.conflate(var0);
   }

   public static final <T> Flow<T> consumeAsFlow(ReceiveChannel<? extends T> var0) {
      return FlowKt__ChannelsKt.consumeAsFlow(var0);
   }

   public static final <T> Object count(Flow<? extends T> var0, Continuation<? super Integer> var1) {
      return FlowKt__CountKt.count(var0, var1);
   }

   public static final <T> Object count(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super Integer> var2) {
      return FlowKt__CountKt.count(var0, var1, var2);
   }

   public static final <T> Flow<T> debounce(Flow<? extends T> var0, long var1) {
      return FlowKt__DelayKt.debounce(var0, var1);
   }

   public static final <T> Flow<T> debounce(Flow<? extends T> var0, Function1<? super T, Long> var1) {
      return FlowKt__DelayKt.debounce(var0, var1);
   }

   public static final <T> Flow<T> debounce_HG0u8IE/* $FF was: debounce-HG0u8IE*/(Flow<? extends T> var0, long var1) {
      return FlowKt__DelayKt.debounce-HG0u8IE(var0, var1);
   }

   public static final <T> Flow<T> debounceDuration(Flow<? extends T> var0, Function1<? super T, Duration> var1) {
      return FlowKt__DelayKt.debounceDuration(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Use 'onEach { delay(timeMillis) }'",
      replaceWith = @ReplaceWith(
   expression = "onEach { delay(timeMillis) }",
   imports = {}
)
   )
   public static final <T> Flow<T> delayEach(Flow<? extends T> var0, long var1) {
      return FlowKt__MigrationKt.delayEach(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Use 'onStart { delay(timeMillis) }'",
      replaceWith = @ReplaceWith(
   expression = "onStart { delay(timeMillis) }",
   imports = {}
)
   )
   public static final <T> Flow<T> delayFlow(Flow<? extends T> var0, long var1) {
      return FlowKt__MigrationKt.delayFlow(var0, var1);
   }

   public static final <T> Flow<T> distinctUntilChanged(Flow<? extends T> var0) {
      return FlowKt__DistinctKt.distinctUntilChanged(var0);
   }

   public static final <T> Flow<T> distinctUntilChanged(Flow<? extends T> var0, Function2<? super T, ? super T, Boolean> var1) {
      return FlowKt__DistinctKt.distinctUntilChanged(var0, var1);
   }

   public static final <T, K> Flow<T> distinctUntilChangedBy(Flow<? extends T> var0, Function1<? super T, ? extends K> var1) {
      return FlowKt__DistinctKt.distinctUntilChangedBy(var0, var1);
   }

   public static final <T> Flow<T> drop(Flow<? extends T> var0, int var1) {
      return FlowKt__LimitKt.drop(var0, var1);
   }

   public static final <T> Flow<T> dropWhile(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt__LimitKt.dropWhile(var0, var1);
   }

   public static final <T> Object emitAll(FlowCollector<? super T> var0, ReceiveChannel<? extends T> var1, Continuation<? super Unit> var2) {
      return FlowKt__ChannelsKt.emitAll(var0, var1, var2);
   }

   public static final <T> Object emitAll(FlowCollector<? super T> var0, Flow<? extends T> var1, Continuation<? super Unit> var2) {
      return FlowKt__CollectKt.emitAll(var0, var1, var2);
   }

   public static final <T> Flow<T> emptyFlow() {
      return FlowKt__BuildersKt.emptyFlow();
   }

   public static final void ensureActive(FlowCollector<?> var0) {
      FlowKt__EmittersKt.ensureActive(var0);
   }

   public static final <T> Flow<T> filter(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt__TransformKt.filter(var0, var1);
   }

   // $FF: synthetic method
   public static final <R> Flow<R> filterIsInstance(Flow<?> var0) {
      return FlowKt__TransformKt.filterIsInstance(var0);
   }

   public static final <T> Flow<T> filterNot(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt__TransformKt.filterNot(var0, var1);
   }

   public static final <T> Flow<T> filterNotNull(Flow<? extends T> var0) {
      return FlowKt__TransformKt.filterNotNull(var0);
   }

   public static final <T> Object first(Flow<? extends T> var0, Continuation<? super T> var1) {
      return FlowKt__ReduceKt.first(var0, var1);
   }

   public static final <T> Object first(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super T> var2) {
      return FlowKt__ReduceKt.first(var0, var1, var2);
   }

   public static final <T> Object firstOrNull(Flow<? extends T> var0, Continuation<? super T> var1) {
      return FlowKt__ReduceKt.firstOrNull(var0, var1);
   }

   public static final <T> Object firstOrNull(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super T> var2) {
      return FlowKt__ReduceKt.firstOrNull(var0, var1, var2);
   }

   public static final ReceiveChannel<Unit> fixedPeriodTicker(CoroutineScope var0, long var1, long var3) {
      return FlowKt__DelayKt.fixedPeriodTicker(var0, var1, var3);
   }

   // $FF: synthetic method
   public static ReceiveChannel fixedPeriodTicker$default(CoroutineScope var0, long var1, long var3, int var5, Object var6) {
      return FlowKt__DelayKt.fixedPeriodTicker$default(var0, var1, var3, var5, var6);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue is 'flatMapConcat'",
      replaceWith = @ReplaceWith(
   expression = "flatMapConcat(mapper)",
   imports = {}
)
   )
   public static final <T, R> Flow<R> flatMap(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var1) {
      return FlowKt__MigrationKt.flatMap(var0, var1);
   }

   public static final <T, R> Flow<R> flatMapConcat(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var1) {
      return FlowKt__MergeKt.flatMapConcat(var0, var1);
   }

   public static final <T, R> Flow<R> flatMapLatest(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var1) {
      return FlowKt__MergeKt.flatMapLatest(var0, var1);
   }

   public static final <T, R> Flow<R> flatMapMerge(Flow<? extends T> var0, int var1, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var2) {
      return FlowKt__MergeKt.flatMapMerge(var0, var1, var2);
   }

   // $FF: synthetic method
   public static Flow flatMapMerge$default(Flow var0, int var1, Function2 var2, int var3, Object var4) {
      return FlowKt__MergeKt.flatMapMerge$default(var0, var1, var2, var3, var4);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'flatten' is 'flattenConcat'",
      replaceWith = @ReplaceWith(
   expression = "flattenConcat()",
   imports = {}
)
   )
   public static final <T> Flow<T> flatten(Flow<? extends Flow<? extends T>> var0) {
      return FlowKt__MigrationKt.flatten(var0);
   }

   public static final <T> Flow<T> flattenConcat(Flow<? extends Flow<? extends T>> var0) {
      return FlowKt__MergeKt.flattenConcat(var0);
   }

   public static final <T> Flow<T> flattenMerge(Flow<? extends Flow<? extends T>> var0, int var1) {
      return FlowKt__MergeKt.flattenMerge(var0, var1);
   }

   // $FF: synthetic method
   public static Flow flattenMerge$default(Flow var0, int var1, int var2, Object var3) {
      return FlowKt__MergeKt.flattenMerge$default(var0, var1, var2, var3);
   }

   public static final <T> Flow<T> flow(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var0) {
      return FlowKt__BuildersKt.flow(var0);
   }

   public static final <T1, T2, R> Flow<R> flowCombine(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__ZipKt.flowCombine(var0, var1, var2);
   }

   public static final <T1, T2, R> Flow<R> flowCombineTransform(Flow<? extends T1> var0, Flow<? extends T2> var1, Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> var2) {
      return FlowKt__ZipKt.flowCombineTransform(var0, var1, var2);
   }

   public static final <T> Flow<T> flowOf(T var0) {
      return FlowKt__BuildersKt.flowOf(var0);
   }

   public static final <T> Flow<T> flowOf(T... var0) {
      return FlowKt__BuildersKt.flowOf(var0);
   }

   public static final <T> Flow<T> flowOn(Flow<? extends T> var0, CoroutineContext var1) {
      return FlowKt__ContextKt.flowOn(var0, var1);
   }

   public static final <T, R> Object fold(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2, Continuation<? super R> var3) {
      return FlowKt__ReduceKt.fold(var0, var1, var2, var3);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'forEach' is 'collect'",
      replaceWith = @ReplaceWith(
   expression = "collect(action)",
   imports = {}
)
   )
   public static final <T> void forEach(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      FlowKt__MigrationKt.forEach(var0, var1);
   }

   public static final int getDEFAULT_CONCURRENCY() {
      return FlowKt__MergeKt.getDEFAULT_CONCURRENCY();
   }

   // $FF: synthetic method
   public static void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
      FlowKt__MergeKt.getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations();
   }

   public static final <T> Object last(Flow<? extends T> var0, Continuation<? super T> var1) {
      return FlowKt__ReduceKt.last(var0, var1);
   }

   public static final <T> Object lastOrNull(Flow<? extends T> var0, Continuation<? super T> var1) {
      return FlowKt__ReduceKt.lastOrNull(var0, var1);
   }

   public static final <T> Job launchIn(Flow<? extends T> var0, CoroutineScope var1) {
      return FlowKt__CollectKt.launchIn(var0, var1);
   }

   public static final <T, R> Flow<R> map(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var1) {
      return FlowKt__TransformKt.map(var0, var1);
   }

   public static final <T, R> Flow<R> mapLatest(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var1) {
      return FlowKt__MergeKt.mapLatest(var0, var1);
   }

   public static final <T, R> Flow<R> mapNotNull(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var1) {
      return FlowKt__TransformKt.mapNotNull(var0, var1);
   }

   public static final <T> Flow<T> merge(Iterable<? extends Flow<? extends T>> var0) {
      return FlowKt__MergeKt.merge(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'merge' is 'flattenConcat'",
      replaceWith = @ReplaceWith(
   expression = "flattenConcat()",
   imports = {}
)
   )
   public static final <T> Flow<T> merge(Flow<? extends Flow<? extends T>> var0) {
      return FlowKt__MigrationKt.merge(var0);
   }

   public static final <T> Flow<T> merge(Flow<? extends T>... var0) {
      return FlowKt__MergeKt.merge(var0);
   }

   public static final Void noImpl() {
      return FlowKt__MigrationKt.noImpl();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Collect flow in the desired context instead"
   )
   public static final <T> Flow<T> observeOn(Flow<? extends T> var0, CoroutineContext var1) {
      return FlowKt__MigrationKt.observeOn(var0, var1);
   }

   public static final <T> Flow<T> onCompletion(Flow<? extends T> var0, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__EmittersKt.onCompletion(var0, var1);
   }

   public static final <T> Flow<T> onEach(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__TransformKt.onEach(var0, var1);
   }

   public static final <T> Flow<T> onEmpty(Flow<? extends T> var0, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__EmittersKt.onEmpty(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'",
      replaceWith = @ReplaceWith(
   expression = "catch { emitAll(fallback) }",
   imports = {}
)
   )
   public static final <T> Flow<T> onErrorResume(Flow<? extends T> var0, Flow<? extends T> var1) {
      return FlowKt__MigrationKt.onErrorResume(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'",
      replaceWith = @ReplaceWith(
   expression = "catch { emitAll(fallback) }",
   imports = {}
)
   )
   public static final <T> Flow<T> onErrorResumeNext(Flow<? extends T> var0, Flow<? extends T> var1) {
      return FlowKt__MigrationKt.onErrorResumeNext(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'",
      replaceWith = @ReplaceWith(
   expression = "catch { emit(fallback) }",
   imports = {}
)
   )
   public static final <T> Flow<T> onErrorReturn(Flow<? extends T> var0, T var1) {
      return FlowKt__MigrationKt.onErrorReturn(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'",
      replaceWith = @ReplaceWith(
   expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }",
   imports = {}
)
   )
   public static final <T> Flow<T> onErrorReturn(Flow<? extends T> var0, T var1, Function1<? super Throwable, Boolean> var2) {
      return FlowKt__MigrationKt.onErrorReturn(var0, var1, var2);
   }

   // $FF: synthetic method
   public static Flow onErrorReturn$default(Flow var0, Object var1, Function1 var2, int var3, Object var4) {
      return FlowKt__MigrationKt.onErrorReturn$default(var0, var1, var2, var3, var4);
   }

   public static final <T> Flow<T> onStart(Flow<? extends T> var0, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__EmittersKt.onStart(var0, var1);
   }

   public static final <T> SharedFlow<T> onSubscription(SharedFlow<? extends T> var0, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__ShareKt.onSubscription(var0, var1);
   }

   public static final <T> ReceiveChannel<T> produceIn(Flow<? extends T> var0, CoroutineScope var1) {
      return FlowKt__ChannelsKt.produceIn(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'publish()' is 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.",
      replaceWith = @ReplaceWith(
   expression = "this.shareIn(scope, 0)",
   imports = {}
)
   )
   public static final <T> Flow<T> publish(Flow<? extends T> var0) {
      return FlowKt__MigrationKt.publish(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'publish(bufferSize)' is 'buffer' followed by 'shareIn'. \npublish().connect() is the default strategy (no extra call is needed), \npublish().autoConnect() translates to 'started = SharingStared.Lazily' argument, \npublish().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.",
      replaceWith = @ReplaceWith(
   expression = "this.buffer(bufferSize).shareIn(scope, 0)",
   imports = {}
)
   )
   public static final <T> Flow<T> publish(Flow<? extends T> var0, int var1) {
      return FlowKt__MigrationKt.publish(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Collect flow in the desired context instead"
   )
   public static final <T> Flow<T> publishOn(Flow<? extends T> var0, CoroutineContext var1) {
      return FlowKt__MigrationKt.publishOn(var0, var1);
   }

   public static final <T> Flow<T> receiveAsFlow(ReceiveChannel<? extends T> var0) {
      return FlowKt__ChannelsKt.receiveAsFlow(var0);
   }

   public static final <S, T extends S> Object reduce(Flow<? extends T> var0, Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> var1, Continuation<? super S> var2) {
      return FlowKt__ReduceKt.reduce(var0, var1, var2);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'replay()' is 'shareIn' with unlimited replay. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.",
      replaceWith = @ReplaceWith(
   expression = "this.shareIn(scope, Int.MAX_VALUE)",
   imports = {}
)
   )
   public static final <T> Flow<T> replay(Flow<? extends T> var0) {
      return FlowKt__MigrationKt.replay(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'replay(bufferSize)' is 'shareIn' with the specified replay parameter. \nreplay().connect() is the default strategy (no extra call is needed), \nreplay().autoConnect() translates to 'started = SharingStared.Lazily' argument, \nreplay().refCount() translates to 'started = SharingStared.WhileSubscribed()' argument.",
      replaceWith = @ReplaceWith(
   expression = "this.shareIn(scope, bufferSize)",
   imports = {}
)
   )
   public static final <T> Flow<T> replay(Flow<? extends T> var0, int var1) {
      return FlowKt__MigrationKt.replay(var0, var1);
   }

   public static final <T> Flow<T> retry(Flow<? extends T> var0, long var1, Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> var3) {
      return FlowKt__ErrorsKt.retry(var0, var1, var3);
   }

   // $FF: synthetic method
   public static Flow retry$default(Flow var0, long var1, Function2 var3, int var4, Object var5) {
      return FlowKt__ErrorsKt.retry$default(var0, var1, var3, var4, var5);
   }

   public static final <T> Flow<T> retryWhen(Flow<? extends T> var0, Function4<? super FlowCollector<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt__ErrorsKt.retryWhen(var0, var1);
   }

   public static final <T, R> Flow<R> runningFold(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__TransformKt.runningFold(var0, var1, var2);
   }

   public static final <T> Flow<T> runningReduce(Flow<? extends T> var0, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> var1) {
      return FlowKt__TransformKt.runningReduce(var0, var1);
   }

   public static final <T> Flow<T> sample(Flow<? extends T> var0, long var1) {
      return FlowKt__DelayKt.sample(var0, var1);
   }

   public static final <T> Flow<T> sample_HG0u8IE/* $FF was: sample-HG0u8IE*/(Flow<? extends T> var0, long var1) {
      return FlowKt__DelayKt.sample-HG0u8IE(var0, var1);
   }

   public static final <T, R> Flow<R> scan(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__TransformKt.scan(var0, var1, var2);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow has less verbose 'scan' shortcut",
      replaceWith = @ReplaceWith(
   expression = "scan(initial, operation)",
   imports = {}
)
   )
   public static final <T, R> Flow<R> scanFold(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__MigrationKt.scanFold(var0, var1, var2);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "'scanReduce' was renamed to 'runningReduce' to be consistent with Kotlin standard library",
      replaceWith = @ReplaceWith(
   expression = "runningReduce(operation)",
   imports = {}
)
   )
   public static final <T> Flow<T> scanReduce(Flow<? extends T> var0, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> var1) {
      return FlowKt__MigrationKt.scanReduce(var0, var1);
   }

   public static final <T> SharedFlow<T> shareIn(Flow<? extends T> var0, CoroutineScope var1, SharingStarted var2, int var3) {
      return FlowKt__ShareKt.shareIn(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static SharedFlow shareIn$default(Flow var0, CoroutineScope var1, SharingStarted var2, int var3, int var4, Object var5) {
      return FlowKt__ShareKt.shareIn$default(var0, var1, var2, var3, var4, var5);
   }

   public static final <T> Object single(Flow<? extends T> var0, Continuation<? super T> var1) {
      return FlowKt__ReduceKt.single(var0, var1);
   }

   public static final <T> Object singleOrNull(Flow<? extends T> var0, Continuation<? super T> var1) {
      return FlowKt__ReduceKt.singleOrNull(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'skip' is 'drop'",
      replaceWith = @ReplaceWith(
   expression = "drop(count)",
   imports = {}
)
   )
   public static final <T> Flow<T> skip(Flow<? extends T> var0, int var1) {
      return FlowKt__MigrationKt.skip(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'",
      replaceWith = @ReplaceWith(
   expression = "onStart { emit(value) }",
   imports = {}
)
   )
   public static final <T> Flow<T> startWith(Flow<? extends T> var0, T var1) {
      return FlowKt__MigrationKt.startWith(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'",
      replaceWith = @ReplaceWith(
   expression = "onStart { emitAll(other) }",
   imports = {}
)
   )
   public static final <T> Flow<T> startWith(Flow<? extends T> var0, Flow<? extends T> var1) {
      return FlowKt__MigrationKt.startWith(var0, var1);
   }

   public static final <T> Object stateIn(Flow<? extends T> var0, CoroutineScope var1, Continuation<? super StateFlow<? extends T>> var2) {
      return FlowKt__ShareKt.stateIn(var0, var1, var2);
   }

   public static final <T> StateFlow<T> stateIn(Flow<? extends T> var0, CoroutineScope var1, SharingStarted var2, T var3) {
      return FlowKt__ShareKt.stateIn(var0, var1, var2, var3);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead"
   )
   public static final <T> void subscribe(Flow<? extends T> var0) {
      FlowKt__MigrationKt.subscribe(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead"
   )
   public static final <T> void subscribe(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      FlowKt__MigrationKt.subscribe(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Use 'launchIn' with 'onEach', 'onCompletion' and 'catch' instead"
   )
   public static final <T> void subscribe(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> var2) {
      FlowKt__MigrationKt.subscribe(var0, var1, var2);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Use 'flowOn' instead"
   )
   public static final <T> Flow<T> subscribeOn(Flow<? extends T> var0, CoroutineContext var1) {
      return FlowKt__MigrationKt.subscribeOn(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'",
      replaceWith = @ReplaceWith(
   expression = "this.flatMapLatest(transform)",
   imports = {}
)
   )
   public static final <T, R> Flow<R> switchMap(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var1) {
      return FlowKt__MigrationKt.switchMap(var0, var1);
   }

   public static final <T> Flow<T> take(Flow<? extends T> var0, int var1) {
      return FlowKt__LimitKt.take(var0, var1);
   }

   public static final <T> Flow<T> takeWhile(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt__LimitKt.takeWhile(var0, var1);
   }

   public static final <T, C extends Collection<? super T>> Object toCollection(Flow<? extends T> var0, C var1, Continuation<? super C> var2) {
      return FlowKt__CollectionKt.toCollection(var0, var1, var2);
   }

   public static final <T> Object toList(Flow<? extends T> var0, List<T> var1, Continuation<? super List<? extends T>> var2) {
      return FlowKt__CollectionKt.toList(var0, var1, var2);
   }

   // $FF: synthetic method
   public static Object toList$default(Flow var0, List var1, Continuation var2, int var3, Object var4) {
      return FlowKt__CollectionKt.toList$default(var0, var1, var2, var3, var4);
   }

   public static final <T> Object toSet(Flow<? extends T> var0, Set<T> var1, Continuation<? super Set<? extends T>> var2) {
      return FlowKt__CollectionKt.toSet(var0, var1, var2);
   }

   // $FF: synthetic method
   public static Object toSet$default(Flow var0, Set var1, Continuation var2, int var3, Object var4) {
      return FlowKt__CollectionKt.toSet$default(var0, var1, var2, var3, var4);
   }

   public static final <T, R> Flow<R> transform(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__EmittersKt.transform(var0, var1);
   }

   public static final <T, R> Flow<R> transformLatest(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__MergeKt.transformLatest(var0, var1);
   }

   public static final <T, R> Flow<R> transformWhile(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt__LimitKt.transformWhile(var0, var1);
   }

   public static final <T, R> Flow<R> unsafeTransform(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt__EmittersKt.unsafeTransform(var0, var1);
   }

   public static final <T> Flow<IndexedValue<T>> withIndex(Flow<? extends T> var0) {
      return FlowKt__TransformKt.withIndex(var0);
   }

   public static final <T1, T2, R> Flow<R> zip(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt__ZipKt.zip(var0, var1, var2);
   }
}
