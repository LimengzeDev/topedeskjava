package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

public final class ObservableInternalHelper {
   private ObservableInternalHelper() {
      throw new IllegalStateException("No instances!");
   }

   public static <T, U> Function<T, ObservableSource<U>> flatMapIntoIterable(Function<? super T, ? extends Iterable<? extends U>> var0) {
      return new FlatMapIntoIterable(var0);
   }

   public static <T, U, R> Function<T, ObservableSource<R>> flatMapWithCombiner(Function<? super T, ? extends ObservableSource<? extends U>> var0, BiFunction<? super T, ? super U, ? extends R> var1) {
      return new FlatMapWithCombinerOuter(var1, var0);
   }

   public static <T, U> Function<T, ObservableSource<T>> itemDelay(Function<? super T, ? extends ObservableSource<U>> var0) {
      return new ItemDelayFunction(var0);
   }

   public static <T> Action observerOnComplete(Observer<T> var0) {
      return new ObserverOnComplete(var0);
   }

   public static <T> Consumer<Throwable> observerOnError(Observer<T> var0) {
      return new ObserverOnError(var0);
   }

   public static <T> Consumer<T> observerOnNext(Observer<T> var0) {
      return new ObserverOnNext(var0);
   }

   public static <T> Callable<ConnectableObservable<T>> replayCallable(Observable<T> var0) {
      return new ReplayCallable(var0);
   }

   public static <T> Callable<ConnectableObservable<T>> replayCallable(Observable<T> var0, int var1) {
      return new BufferedReplayCallable(var0, var1);
   }

   public static <T> Callable<ConnectableObservable<T>> replayCallable(Observable<T> var0, int var1, long var2, TimeUnit var4, Scheduler var5) {
      return new BufferedTimedReplayCallable(var0, var1, var2, var4, var5);
   }

   public static <T> Callable<ConnectableObservable<T>> replayCallable(Observable<T> var0, long var1, TimeUnit var3, Scheduler var4) {
      return new TimedReplayCallable(var0, var1, var3, var4);
   }

   public static <T, R> Function<Observable<T>, ObservableSource<R>> replayFunction(Function<? super Observable<T>, ? extends ObservableSource<R>> var0, Scheduler var1) {
      return new ReplayFunction(var0, var1);
   }

   public static <T, S> BiFunction<S, Emitter<T>, S> simpleBiGenerator(BiConsumer<S, Emitter<T>> var0) {
      return new SimpleBiGenerator(var0);
   }

   public static <T, S> BiFunction<S, Emitter<T>, S> simpleGenerator(Consumer<Emitter<T>> var0) {
      return new SimpleGenerator(var0);
   }

   public static <T, R> Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>> zipIterable(Function<? super Object[], ? extends R> var0) {
      return new ZipIterableFunction(var0);
   }

   static final class BufferedReplayCallable<T> implements Callable<ConnectableObservable<T>> {
      private final int bufferSize;
      private final Observable<T> parent;

      BufferedReplayCallable(Observable<T> var1, int var2) {
         this.parent = var1;
         this.bufferSize = var2;
      }

      public ConnectableObservable<T> call() {
         return this.parent.replay(this.bufferSize);
      }
   }

   static final class BufferedTimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {
      private final int bufferSize;
      private final Observable<T> parent;
      private final Scheduler scheduler;
      private final long time;
      private final TimeUnit unit;

      BufferedTimedReplayCallable(Observable<T> var1, int var2, long var3, TimeUnit var5, Scheduler var6) {
         this.parent = var1;
         this.bufferSize = var2;
         this.time = var3;
         this.unit = var5;
         this.scheduler = var6;
      }

      public ConnectableObservable<T> call() {
         return this.parent.replay(this.bufferSize, this.time, this.unit, this.scheduler);
      }
   }

   static final class FlatMapIntoIterable<T, U> implements Function<T, ObservableSource<U>> {
      private final Function<? super T, ? extends Iterable<? extends U>> mapper;

      FlatMapIntoIterable(Function<? super T, ? extends Iterable<? extends U>> var1) {
         this.mapper = var1;
      }

      public ObservableSource<U> apply(T var1) throws Exception {
         return new ObservableFromIterable((Iterable)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null Iterable"));
      }
   }

   static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {
      private final BiFunction<? super T, ? super U, ? extends R> combiner;
      private final T t;

      FlatMapWithCombinerInner(BiFunction<? super T, ? super U, ? extends R> var1, T var2) {
         this.combiner = var1;
         this.t = var2;
      }

      public R apply(U var1) throws Exception {
         return this.combiner.apply(this.t, var1);
      }
   }

   static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, ObservableSource<R>> {
      private final BiFunction<? super T, ? super U, ? extends R> combiner;
      private final Function<? super T, ? extends ObservableSource<? extends U>> mapper;

      FlatMapWithCombinerOuter(BiFunction<? super T, ? super U, ? extends R> var1, Function<? super T, ? extends ObservableSource<? extends U>> var2) {
         this.combiner = var1;
         this.mapper = var2;
      }

      public ObservableSource<R> apply(T var1) throws Exception {
         return new ObservableMap((ObservableSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null ObservableSource"), new FlatMapWithCombinerInner(this.combiner, var1));
      }
   }

   static final class ItemDelayFunction<T, U> implements Function<T, ObservableSource<T>> {
      final Function<? super T, ? extends ObservableSource<U>> itemDelay;

      ItemDelayFunction(Function<? super T, ? extends ObservableSource<U>> var1) {
         this.itemDelay = var1;
      }

      public ObservableSource<T> apply(T var1) throws Exception {
         return (new ObservableTake((ObservableSource)ObjectHelper.requireNonNull(this.itemDelay.apply(var1), "The itemDelay returned a null ObservableSource"), 1L)).map(Functions.justFunction(var1)).defaultIfEmpty(var1);
      }
   }

   static enum MapToInt implements Function<Object, Object> {
      private static final MapToInt[] $VALUES;
      INSTANCE;

      static {
         MapToInt var0 = new MapToInt("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new MapToInt[]{var0};
      }

      public Object apply(Object var1) throws Exception {
         return 0;
      }
   }

   static final class ObserverOnComplete<T> implements Action {
      final Observer<T> observer;

      ObserverOnComplete(Observer<T> var1) {
         this.observer = var1;
      }

      public void run() throws Exception {
         this.observer.onComplete();
      }
   }

   static final class ObserverOnError<T> implements Consumer<Throwable> {
      final Observer<T> observer;

      ObserverOnError(Observer<T> var1) {
         this.observer = var1;
      }

      public void accept(Throwable var1) throws Exception {
         this.observer.onError(var1);
      }
   }

   static final class ObserverOnNext<T> implements Consumer<T> {
      final Observer<T> observer;

      ObserverOnNext(Observer<T> var1) {
         this.observer = var1;
      }

      public void accept(T var1) throws Exception {
         this.observer.onNext(var1);
      }
   }

   static final class ReplayCallable<T> implements Callable<ConnectableObservable<T>> {
      private final Observable<T> parent;

      ReplayCallable(Observable<T> var1) {
         this.parent = var1;
      }

      public ConnectableObservable<T> call() {
         return this.parent.replay();
      }
   }

   static final class ReplayFunction<T, R> implements Function<Observable<T>, ObservableSource<R>> {
      private final Scheduler scheduler;
      private final Function<? super Observable<T>, ? extends ObservableSource<R>> selector;

      ReplayFunction(Function<? super Observable<T>, ? extends ObservableSource<R>> var1, Scheduler var2) {
         this.selector = var1;
         this.scheduler = var2;
      }

      public ObservableSource<R> apply(Observable<T> var1) throws Exception {
         return Observable.wrap((ObservableSource)ObjectHelper.requireNonNull(this.selector.apply(var1), "The selector returned a null ObservableSource")).observeOn(this.scheduler);
      }
   }

   static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {
      final BiConsumer<S, Emitter<T>> consumer;

      SimpleBiGenerator(BiConsumer<S, Emitter<T>> var1) {
         this.consumer = var1;
      }

      public S apply(S var1, Emitter<T> var2) throws Exception {
         this.consumer.accept(var1, var2);
         return var1;
      }
   }

   static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {
      final Consumer<Emitter<T>> consumer;

      SimpleGenerator(Consumer<Emitter<T>> var1) {
         this.consumer = var1;
      }

      public S apply(S var1, Emitter<T> var2) throws Exception {
         this.consumer.accept(var2);
         return var1;
      }
   }

   static final class TimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {
      private final Observable<T> parent;
      private final Scheduler scheduler;
      private final long time;
      private final TimeUnit unit;

      TimedReplayCallable(Observable<T> var1, long var2, TimeUnit var4, Scheduler var5) {
         this.parent = var1;
         this.time = var2;
         this.unit = var4;
         this.scheduler = var5;
      }

      public ConnectableObservable<T> call() {
         return this.parent.replay(this.time, this.unit, this.scheduler);
      }
   }

   static final class ZipIterableFunction<T, R> implements Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>> {
      private final Function<? super Object[], ? extends R> zipper;

      ZipIterableFunction(Function<? super Object[], ? extends R> var1) {
         this.zipper = var1;
      }

      public ObservableSource<? extends R> apply(List<ObservableSource<? extends T>> var1) {
         return Observable.zipIterable(var1, this.zipper, false, Observable.bufferSize());
      }
   }
}
