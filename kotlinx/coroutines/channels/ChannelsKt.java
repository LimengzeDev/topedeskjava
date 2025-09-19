package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.selects.SelectClause1;

@Metadata(
   d1 = {"kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt", "kotlinx/coroutines/channels/ChannelsKt__DeprecatedKt"},
   k = 4,
   mv = {1, 6, 0},
   xi = 48
)
public final class ChannelsKt {
   public static final String DEFAULT_CLOSE_MESSAGE = "Channel was closed";

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object any(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.any(var0, var1);
   }

   public static final void cancelConsumed(ReceiveChannel<?> var0, Throwable var1) {
      ChannelsKt__Channels_commonKt.cancelConsumed(var0, var1);
   }

   public static final <E, R> R consume(BroadcastChannel<E> var0, Function1<? super ReceiveChannel<? extends E>, ? extends R> var1) {
      return ChannelsKt__Channels_commonKt.consume(var0, var1);
   }

   public static final <E, R> R consume(ReceiveChannel<? extends E> var0, Function1<? super ReceiveChannel<? extends E>, ? extends R> var1) {
      return ChannelsKt__Channels_commonKt.consume(var0, var1);
   }

   public static final <E> Object consumeEach(BroadcastChannel<E> var0, Function1<? super E, Unit> var1, Continuation<? super Unit> var2) {
      return ChannelsKt__Channels_commonKt.consumeEach(var0, var1, var2);
   }

   public static final <E> Object consumeEach(ReceiveChannel<? extends E> var0, Function1<? super E, Unit> var1, Continuation<? super Unit> var2) {
      return ChannelsKt__Channels_commonKt.consumeEach(var0, var1, var2);
   }

   public static final Function1<Throwable, Unit> consumes(ReceiveChannel<?> var0) {
      return ChannelsKt__DeprecatedKt.consumes(var0);
   }

   public static final Function1<Throwable, Unit> consumesAll(ReceiveChannel<?>... var0) {
      return ChannelsKt__DeprecatedKt.consumesAll(var0);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object count(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.count(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel distinct(ReceiveChannel var0) {
      return ChannelsKt__DeprecatedKt.distinct(var0);
   }

   public static final <E, K> ReceiveChannel<E> distinctBy(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function2<? super E, ? super Continuation<? super K>, ? extends Object> var2) {
      return ChannelsKt__DeprecatedKt.distinctBy(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel distinctBy$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.distinctBy$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel drop(ReceiveChannel var0, int var1, CoroutineContext var2) {
      return ChannelsKt__DeprecatedKt.drop(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel drop$default(ReceiveChannel var0, int var1, CoroutineContext var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.drop$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel dropWhile(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt__DeprecatedKt.dropWhile(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel dropWhile$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.dropWhile$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object elementAt(ReceiveChannel var0, int var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.elementAt(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object elementAtOrNull(ReceiveChannel var0, int var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.elementAtOrNull(var0, var1, var2);
   }

   public static final <E> ReceiveChannel<E> filter(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> var2) {
      return ChannelsKt__DeprecatedKt.filter(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel filter$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.filter$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel filterIndexed(ReceiveChannel var0, CoroutineContext var1, Function3 var2) {
      return ChannelsKt__DeprecatedKt.filterIndexed(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel filterIndexed$default(ReceiveChannel var0, CoroutineContext var1, Function3 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.filterIndexed$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel filterNot(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt__DeprecatedKt.filterNot(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel filterNot$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.filterNot$default(var0, var1, var2, var3, var4);
   }

   public static final <E> ReceiveChannel<E> filterNotNull(ReceiveChannel<? extends E> var0) {
      return ChannelsKt__DeprecatedKt.filterNotNull(var0);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object filterNotNullTo(ReceiveChannel var0, Collection var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.filterNotNullTo(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object filterNotNullTo(ReceiveChannel var0, SendChannel var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.filterNotNullTo(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object first(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.first(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object firstOrNull(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.firstOrNull(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel flatMap(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt__DeprecatedKt.flatMap(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel flatMap$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.flatMap$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object indexOf(ReceiveChannel var0, Object var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.indexOf(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object last(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.last(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object lastIndexOf(ReceiveChannel var0, Object var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.lastIndexOf(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object lastOrNull(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.lastOrNull(var0, var1);
   }

   public static final <E, R> ReceiveChannel<R> map(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function2<? super E, ? super Continuation<? super R>, ? extends Object> var2) {
      return ChannelsKt__DeprecatedKt.map(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel map$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.map$default(var0, var1, var2, var3, var4);
   }

   public static final <E, R> ReceiveChannel<R> mapIndexed(ReceiveChannel<? extends E> var0, CoroutineContext var1, Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> var2) {
      return ChannelsKt__DeprecatedKt.mapIndexed(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel mapIndexed$default(ReceiveChannel var0, CoroutineContext var1, Function3 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.mapIndexed$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel mapIndexedNotNull(ReceiveChannel var0, CoroutineContext var1, Function3 var2) {
      return ChannelsKt__DeprecatedKt.mapIndexedNotNull(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel mapIndexedNotNull$default(ReceiveChannel var0, CoroutineContext var1, Function3 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.mapIndexedNotNull$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel mapNotNull(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt__DeprecatedKt.mapNotNull(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel mapNotNull$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.mapNotNull$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object maxWith(ReceiveChannel var0, Comparator var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.maxWith(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object minWith(ReceiveChannel var0, Comparator var1, Continuation var2) {
      return ChannelsKt__DeprecatedKt.minWith(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object none(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.none(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'onReceiveCatching'"
   )
   public static final <E> SelectClause1<E> onReceiveOrNull(ReceiveChannel<? extends E> var0) {
      return ChannelsKt__Channels_commonKt.onReceiveOrNull(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'receiveCatching'",
      replaceWith = @ReplaceWith(
   expression = "receiveCatching().getOrNull()",
   imports = {}
)
   )
   public static final <E> Object receiveOrNull(ReceiveChannel<? extends E> var0, Continuation<? super E> var1) {
      return ChannelsKt__Channels_commonKt.receiveOrNull(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Left for binary compatibility"
   )
   public static final ReceiveChannel requireNoNulls(ReceiveChannel var0) {
      return ChannelsKt__DeprecatedKt.requireNoNulls(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'trySendBlocking'. Consider handling the result of 'trySendBlocking' explicitly and rethrow exception if necessary",
      replaceWith = @ReplaceWith(
   expression = "trySendBlocking(element)",
   imports = {}
)
   )
   public static final <E> void sendBlocking(SendChannel<? super E> var0, E var1) {
      ChannelsKt__ChannelsKt.sendBlocking(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object single(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.single(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object singleOrNull(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.singleOrNull(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel take(ReceiveChannel var0, int var1, CoroutineContext var2) {
      return ChannelsKt__DeprecatedKt.take(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel take$default(ReceiveChannel var0, int var1, CoroutineContext var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.take$default(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel takeWhile(ReceiveChannel var0, CoroutineContext var1, Function2 var2) {
      return ChannelsKt__DeprecatedKt.takeWhile(var0, var1, var2);
   }

   // $FF: synthetic method
   public static ReceiveChannel takeWhile$default(ReceiveChannel var0, CoroutineContext var1, Function2 var2, int var3, Object var4) {
      return ChannelsKt__DeprecatedKt.takeWhile$default(var0, var1, var2, var3, var4);
   }

   public static final <E, C extends SendChannel<? super E>> Object toChannel(ReceiveChannel<? extends E> var0, C var1, Continuation<? super C> var2) {
      return ChannelsKt__DeprecatedKt.toChannel(var0, var1, var2);
   }

   public static final <E, C extends Collection<? super E>> Object toCollection(ReceiveChannel<? extends E> var0, C var1, Continuation<? super C> var2) {
      return ChannelsKt__DeprecatedKt.toCollection(var0, var1, var2);
   }

   public static final <E> Object toList(ReceiveChannel<? extends E> var0, Continuation<? super List<? extends E>> var1) {
      return ChannelsKt__Channels_commonKt.toList(var0, var1);
   }

   public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(ReceiveChannel<? extends Pair<? extends K, ? extends V>> var0, M var1, Continuation<? super M> var2) {
      return ChannelsKt__DeprecatedKt.toMap(var0, var1, var2);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object toMap(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.toMap(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object toMutableList(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.toMutableList(var0, var1);
   }

   public static final <E> Object toMutableSet(ReceiveChannel<? extends E> var0, Continuation<? super Set<E>> var1) {
      return ChannelsKt__DeprecatedKt.toMutableSet(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final Object toSet(ReceiveChannel var0, Continuation var1) {
      return ChannelsKt__DeprecatedKt.toSet(var0, var1);
   }

   public static final <E> Object trySendBlocking(SendChannel<? super E> var0, E var1) {
      return ChannelsKt__ChannelsKt.trySendBlocking(var0, var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel withIndex(ReceiveChannel var0, CoroutineContext var1) {
      return ChannelsKt__DeprecatedKt.withIndex(var0, var1);
   }

   // $FF: synthetic method
   public static ReceiveChannel withIndex$default(ReceiveChannel var0, CoroutineContext var1, int var2, Object var3) {
      return ChannelsKt__DeprecatedKt.withIndex$default(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Binary compatibility"
   )
   public static final ReceiveChannel zip(ReceiveChannel var0, ReceiveChannel var1) {
      return ChannelsKt__DeprecatedKt.zip(var0, var1);
   }

   public static final <E, R, V> ReceiveChannel<V> zip(ReceiveChannel<? extends E> var0, ReceiveChannel<? extends R> var1, CoroutineContext var2, Function2<? super E, ? super R, ? extends V> var3) {
      return ChannelsKt__DeprecatedKt.zip(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static ReceiveChannel zip$default(ReceiveChannel var0, ReceiveChannel var1, CoroutineContext var2, Function2 var3, int var4, Object var5) {
      return ChannelsKt__DeprecatedKt.zip$default(var0, var1, var2, var3, var4, var5);
   }
}
