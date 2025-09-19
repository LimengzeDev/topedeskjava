package androidx.room;

import android.os.CancellationSignal;
import android.os.Build.VERSION;
import androidx.sqlite.db.SupportSQLiteCompat;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Landroidx/room/CoroutinesRoom;", "", "()V", "Companion", "room-ktx_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CoroutinesRoom {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   private CoroutinesRoom() {
   }

   @JvmStatic
   public static final <R> Flow<R> createFlow(RoomDatabase var0, boolean var1, String[] var2, Callable<R> var3) {
      return Companion.createFlow(var0, var1, var2, var3);
   }

   @JvmStatic
   public static final <R> Object execute(RoomDatabase var0, boolean var1, CancellationSignal var2, Callable<R> var3, Continuation<? super R> var4) {
      return Companion.execute(var0, var1, var2, var3, var4);
   }

   @JvmStatic
   public static final <R> Object execute(RoomDatabase var0, boolean var1, Callable<R> var2, Continuation<? super R> var3) {
      return Companion.execute(var0, var1, var2, var3);
   }

   @Metadata(
      d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\r\u0012\t\u0012\u0007H\u0005¢\u0006\u0002\b\u00060\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0007¢\u0006\u0002\u0010\u0010J=\u0010\u0011\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J5\u0010\u0011\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"},
      d2 = {"Landroidx/room/CoroutinesRoom$Companion;", "", "()V", "createFlow", "Lkotlinx/coroutines/flow/Flow;", "R", "Lkotlin/jvm/JvmSuppressWildcards;", "db", "Landroidx/room/RoomDatabase;", "inTransaction", "", "tableNames", "", "", "callable", "Ljava/util/concurrent/Callable;", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/Flow;", "execute", "cancellationSignal", "Landroid/os/CancellationSignal;", "(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-ktx_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final <R> Flow<R> createFlow(RoomDatabase var1, boolean var2, String[] var3, Callable<R> var4) {
         Intrinsics.checkNotNullParameter(var1, "db");
         Intrinsics.checkNotNullParameter(var3, "tableNames");
         Intrinsics.checkNotNullParameter(var4, "callable");
         return FlowKt.flow((Function2)(new Function2<FlowCollector<R>, Continuation<? super Unit>, Object>(var2, var1, var3, var4, (Continuation)null) {
            final Callable<R> $callable;
            final RoomDatabase $db;
            final boolean $inTransaction;
            final String[] $tableNames;
            private Object L$0;
            int label;

            {
               this.$inTransaction = var1;
               this.$db = var2;
               this.$tableNames = var3;
               this.$callable = var4;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Function2 var3 = new <anonymous constructor>(this.$inTransaction, this.$db, this.$tableNames, this.$callable, var2);
               var3.L$0 = var1;
               return (Continuation)var3;
            }

            public final Object invoke(FlowCollector<R> var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  FlowCollector var5 = (FlowCollector)this.L$0;
                  Function2 var6 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$inTransaction, this.$db, var5, this.$tableNames, this.$callable, (Continuation)null) {
                     final FlowCollector<R> $$this$flow;
                     final Callable<R> $callable;
                     final RoomDatabase $db;
                     final boolean $inTransaction;
                     final String[] $tableNames;
                     private Object L$0;
                     int label;

                     {
                        this.$inTransaction = var1;
                        this.$db = var2;
                        this.$$this$flow = var3;
                        this.$tableNames = var4;
                        this.$callable = var5;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        Function2 var3 = new <anonymous constructor>(this.$inTransaction, this.$db, this.$$this$flow, this.$tableNames, this.$callable, var2);
                        var3.L$0 = var1;
                        return (Continuation)var3;
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                        } else {
                           ResultKt.throwOnFailure(var1);
                           CoroutineScope var7 = (CoroutineScope)this.L$0;
                           Channel var6 = ChannelKt.Channel$default(-1, (BufferOverflow)null, (Function1)null, 6, (Object)null);
                           InvalidationTracker.Observer var5 = new InvalidationTracker.Observer(this.$tableNames, var6) {
                              final Channel<Unit> $observerChannel;
                              final String[] $tableNames;

                              {
                                 this.$tableNames = var1;
                                 this.$observerChannel = var2;
                              }

                              public void onInvalidated(Set<String> var1) {
                                 Intrinsics.checkNotNullParameter(var1, "tables");
                                 this.$observerChannel.trySend-JP2dKIU(Unit.INSTANCE);
                              }
                           };
                           var6.trySend-JP2dKIU(Unit.INSTANCE);
                           TransactionElement var8 = (TransactionElement)var7.getCoroutineContext().get((CoroutineContext.Key)TransactionElement.Key);
                           ContinuationInterceptor var9;
                           if (var8 == null) {
                              var9 = null;
                           } else {
                              var9 = var8.getTransactionDispatcher$room_ktx_release();
                           }

                           ContinuationInterceptor var3 = var9;
                           if (var9 == null) {
                              CoroutineDispatcher var10;
                              if (this.$inTransaction) {
                                 var10 = CoroutinesRoomKt.getTransactionDispatcher(this.$db);
                              } else {
                                 var10 = CoroutinesRoomKt.getQueryDispatcher(this.$db);
                              }

                              var3 = (ContinuationInterceptor)var10;
                           }

                           Channel var11 = ChannelKt.Channel$default(0, (BufferOverflow)null, (Function1)null, 7, (Object)null);
                           BuildersKt.launch$default(var7, (CoroutineContext)var3, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$db, var5, var6, this.$callable, var11, (Continuation)null) {
                              final Callable<R> $callable;
                              final RoomDatabase $db;
                              final <undefinedtype> $observer;
                              final Channel<Unit> $observerChannel;
                              final Channel<R> $resultChannel;
                              Object L$0;
                              int label;

                              {
                                 this.$db = var1;
                                 this.$observer = var2;
                                 this.$observerChannel = var3;
                                 this.$callable = var4;
                                 this.$resultChannel = var5;
                              }

                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 return (Continuation)(new <anonymous constructor>(this.$db, this.$observer, this.$observerChannel, this.$callable, this.$resultChannel, var2));
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                              }

                              public final Object invokeSuspend(Object var1) {
                                 <undefinedtype> var3;
                                 label3404: {
                                    <undefinedtype> var377;
                                    Throwable var378;
                                    label3403: {
                                       Throwable var10000;
                                       label3402: {
                                          label3401: {
                                             Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             int var2 = this.label;
                                             ChannelIterator var4;
                                             Object var5;
                                             Object var7;
                                             Continuation var8;
                                             boolean var10001;
                                             Channel var379;
                                             if (var2 != 0) {
                                                if (var2 != 1) {
                                                   if (var2 != 2) {
                                                      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                   }

                                                   var4 = (ChannelIterator)this.L$0;

                                                   try {
                                                      ResultKt.throwOnFailure(var1);
                                                   } catch (Throwable var355) {
                                                      var10000 = var355;
                                                      var10001 = false;
                                                      break label3402;
                                                   }

                                                   var3 = this;
                                                } else {
                                                   var4 = (ChannelIterator)this.L$0;

                                                   try {
                                                      ResultKt.throwOnFailure(var1);
                                                   } catch (Throwable var356) {
                                                      var10000 = var356;
                                                      var10001 = false;
                                                      break label3402;
                                                   }

                                                   var3 = this;
                                                   var5 = var1;
                                                   var377 = this;

                                                   try {
                                                      if (!(Boolean)var5) {
                                                         break label3404;
                                                      }
                                                   } catch (Throwable var369) {
                                                      var10000 = var369;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var4.next();
                                                   } catch (Throwable var370) {
                                                      var10000 = var370;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var7 = var3.$callable.call();
                                                   } catch (Throwable var371) {
                                                      var10000 = var371;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var379 = var3.$resultChannel;
                                                   } catch (Throwable var372) {
                                                      var10000 = var372;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var8 = (Continuation)var3;
                                                   } catch (Throwable var373) {
                                                      var10000 = var373;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var3.L$0 = var4;
                                                   } catch (Throwable var374) {
                                                      var10000 = var374;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var3.label = 2;
                                                   } catch (Throwable var375) {
                                                      var10000 = var375;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   var377 = this;

                                                   try {
                                                      var5 = var379.send(var7, var8);
                                                   } catch (Throwable var376) {
                                                      var10000 = var376;
                                                      var10001 = false;
                                                      break label3401;
                                                   }

                                                   if (var5 == var6) {
                                                      return var6;
                                                   }
                                                }
                                             } else {
                                                ResultKt.throwOnFailure(var1);
                                                this.$db.getInvalidationTracker().addObserver((InvalidationTracker.Observer)this.$observer);

                                                try {
                                                   var4 = this.$observerChannel.iterator();
                                                } catch (Throwable var354) {
                                                   var10000 = var354;
                                                   var10001 = false;
                                                   break label3402;
                                                }

                                                var3 = this;
                                             }

                                             while(true) {
                                                var377 = var3;

                                                Continuation var380;
                                                try {
                                                   var380 = (Continuation)var3;
                                                } catch (Throwable var368) {
                                                   var10000 = var368;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var3.L$0 = var4;
                                                } catch (Throwable var367) {
                                                   var10000 = var367;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var3.label = 1;
                                                } catch (Throwable var366) {
                                                   var10000 = var366;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var5 = var4.hasNext(var380);
                                                } catch (Throwable var365) {
                                                   var10000 = var365;
                                                   var10001 = false;
                                                   break;
                                                }

                                                if (var5 == var6) {
                                                   return var6;
                                                }

                                                var377 = var3;

                                                try {
                                                   if (!(Boolean)var5) {
                                                      break label3404;
                                                   }
                                                } catch (Throwable var364) {
                                                   var10000 = var364;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var4.next();
                                                } catch (Throwable var363) {
                                                   var10000 = var363;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var7 = var3.$callable.call();
                                                } catch (Throwable var362) {
                                                   var10000 = var362;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var379 = var3.$resultChannel;
                                                } catch (Throwable var361) {
                                                   var10000 = var361;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var8 = (Continuation)var3;
                                                } catch (Throwable var360) {
                                                   var10000 = var360;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var3.L$0 = var4;
                                                } catch (Throwable var359) {
                                                   var10000 = var359;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var3.label = 2;
                                                } catch (Throwable var358) {
                                                   var10000 = var358;
                                                   var10001 = false;
                                                   break;
                                                }

                                                var377 = var3;

                                                try {
                                                   var5 = var379.send(var7, var8);
                                                } catch (Throwable var357) {
                                                   var10000 = var357;
                                                   var10001 = false;
                                                   break;
                                                }

                                                if (var5 == var6) {
                                                   return var6;
                                                }
                                             }
                                          }

                                          var378 = var10000;
                                          break label3403;
                                       }

                                       var378 = var10000;
                                       var377 = this;
                                    }

                                    var377.$db.getInvalidationTracker().removeObserver((InvalidationTracker.Observer)var377.$observer);
                                    throw var378;
                                 }

                                 var3.$db.getInvalidationTracker().removeObserver((InvalidationTracker.Observer)var3.$observer);
                                 return Unit.INSTANCE;
                              }
                           }), 2, (Object)null);
                           FlowCollector var12 = this.$$this$flow;
                           ReceiveChannel var13 = (ReceiveChannel)var11;
                           Continuation var14 = (Continuation)this;
                           this.label = 1;
                           if (FlowKt.emitAll(var12, var13, var14) == var4) {
                              return var4;
                           }
                        }

                        return Unit.INSTANCE;
                     }
                  });
                  Continuation var4 = (Continuation)this;
                  this.label = 1;
                  if (CoroutineScopeKt.coroutineScope(var6, var4) == var3) {
                     return var3;
                  }
               }

               return Unit.INSTANCE;
            }
         }));
      }

      @JvmStatic
      public final <R> Object execute(RoomDatabase var1, boolean var2, CancellationSignal var3, Callable<R> var4, Continuation<? super R> var5) {
         if (var1.isOpen() && var1.inTransaction()) {
            return var4.call();
         } else {
            TransactionElement var6 = (TransactionElement)var5.getContext().get((CoroutineContext.Key)TransactionElement.Key);
            ContinuationInterceptor var11;
            if (var6 == null) {
               var11 = null;
            } else {
               var11 = var6.getTransactionDispatcher$room_ktx_release();
            }

            ContinuationInterceptor var7 = var11;
            if (var11 == null) {
               CoroutineDispatcher var8;
               if (var2) {
                  var8 = CoroutinesRoomKt.getTransactionDispatcher(var1);
               } else {
                  var8 = CoroutinesRoomKt.getQueryDispatcher(var1);
               }

               var7 = (ContinuationInterceptor)var8;
            }

            CancellableContinuationImpl var9 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var5), 1);
            var9.initCancellability();
            CancellableContinuation var12 = (CancellableContinuation)var9;
            var12.invokeOnCancellation((Function1)(new Function1<Throwable, Unit>(var3, BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)var7, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, var12, (Continuation)null) {
               final Callable<R> $callable;
               final CancellableContinuation<R> $continuation;
               int label;

               {
                  this.$callable = var1;
                  this.$continuation = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$callable, this.$continuation, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);

                     try {
                        Object var8 = this.$callable.call();
                        Continuation var2 = (Continuation)this.$continuation;
                        Result.Companion var7 = Result.Companion;
                        var2.resumeWith(Result.constructor-impl(var8));
                     } catch (Throwable var5) {
                        Continuation var6 = (Continuation)this.$continuation;
                        Result.Companion var3 = Result.Companion;
                        var6.resumeWith(Result.constructor-impl(ResultKt.createFailure(var5)));
                        return Unit.INSTANCE;
                     }

                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }), 2, (Object)null)) {
               final CancellationSignal $cancellationSignal;
               final Job $job;

               {
                  this.$cancellationSignal = var1;
                  this.$job = var2;
               }

               public final void invoke(Throwable var1) {
                  if (VERSION.SDK_INT >= 16) {
                     SupportSQLiteCompat.Api16Impl.cancel(this.$cancellationSignal);
                  }

                  DefaultImpls.cancel$default(this.$job, (CancellationException)null, 1, (Object)null);
               }
            }));
            Object var10 = var9.getResult();
            if (var10 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
               DebugProbesKt.probeCoroutineSuspended(var5);
            }

            return var10;
         }
      }

      @JvmStatic
      public final <R> Object execute(RoomDatabase var1, boolean var2, Callable<R> var3, Continuation<? super R> var4) {
         if (var1.isOpen() && var1.inTransaction()) {
            return var3.call();
         } else {
            TransactionElement var5 = (TransactionElement)var4.getContext().get((CoroutineContext.Key)TransactionElement.Key);
            ContinuationInterceptor var7;
            if (var5 == null) {
               var7 = null;
            } else {
               var7 = var5.getTransactionDispatcher$room_ktx_release();
            }

            ContinuationInterceptor var6 = var7;
            if (var7 == null) {
               CoroutineDispatcher var8;
               if (var2) {
                  var8 = CoroutinesRoomKt.getTransactionDispatcher(var1);
               } else {
                  var8 = CoroutinesRoomKt.getQueryDispatcher(var1);
               }

               var6 = (ContinuationInterceptor)var8;
            }

            return BuildersKt.withContext((CoroutineContext)var6, (Function2)(new Function2<CoroutineScope, Continuation<? super R>, Object>(var3, (Continuation)null) {
               final Callable<R> $callable;
               int label;

               {
                  this.$callable = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$callable, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super R> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     return this.$callable.call();
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }), var4);
         }
      }
   }
}
