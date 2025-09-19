package kotlinx.coroutines.flow;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0017J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lkotlinx/coroutines/flow/StartedWhileSubscribed;", "Lkotlinx/coroutines/flow/SharingStarted;", "stopTimeout", "", "replayExpiration", "(JJ)V", "command", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "", "equals", "", "other", "", "hashCode", "toString", "", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class StartedWhileSubscribed implements SharingStarted {
   private final long replayExpiration;
   private final long stopTimeout;

   public StartedWhileSubscribed(long var1, long var3) {
      this.stopTimeout = var1;
      this.replayExpiration = var3;
      boolean var6 = true;
      boolean var5;
      if (var1 >= 0L) {
         var5 = true;
      } else {
         var5 = false;
      }

      StringBuilder var7;
      if (var5) {
         if (var3 >= 0L) {
            var5 = var6;
         } else {
            var5 = false;
         }

         if (!var5) {
            var7 = new StringBuilder();
            var7.append("replayExpiration(");
            var7.append(var3);
            var7.append(" ms) cannot be negative");
            throw new IllegalArgumentException(var7.toString().toString());
         }
      } else {
         var7 = new StringBuilder();
         var7.append("stopTimeout(");
         var7.append(var1);
         var7.append(" ms) cannot be negative");
         throw new IllegalArgumentException(var7.toString().toString());
      }
   }

   public Flow<SharingCommand> command(StateFlow<Integer> var1) {
      return FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.transformLatest((Flow)var1, (Function3)(new Function3<FlowCollector<? super SharingCommand>, Integer, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int I$0;
         private Object L$0;
         int label;
         final StartedWhileSubscribed this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke(FlowCollector<? super SharingCommand> var1, int var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.this$0, var3);
            var4.L$0 = var1;
            var4.I$0 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            label66: {
               FlowCollector var5;
               Object var6;
               Continuation var10;
               SharingCommand var12;
               label53: {
                  long var3;
                  label57: {
                     var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     FlowCollector var9;
                     if (var2 != 0) {
                        if (var2 == 1) {
                           break label66;
                        }

                        if (var2 != 2) {
                           if (var2 != 3) {
                              if (var2 != 4) {
                                 if (var2 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }
                                 break label66;
                              }

                              var5 = (FlowCollector)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              break label53;
                           }

                           var5 = (FlowCollector)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           break label57;
                        }

                        var5 = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var9 = var5;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var9 = (FlowCollector)this.L$0;
                        Continuation var11;
                        if (this.I$0 > 0) {
                           var12 = SharingCommand.START;
                           var11 = (Continuation)this;
                           this.label = 1;
                           if (var9.emit(var12, var11) == var6) {
                              return var6;
                           }

                           return Unit.INSTANCE;
                        }

                        var3 = this.this$0.stopTimeout;
                        var11 = (Continuation)this;
                        this.L$0 = var9;
                        this.label = 2;
                        if (DelayKt.delay(var3, var11) == var6) {
                           return var6;
                        }
                     }

                     var5 = var9;
                     if (this.this$0.replayExpiration <= 0L) {
                        break label53;
                     }

                     SharingCommand var8 = SharingCommand.STOP;
                     Continuation var7 = (Continuation)this;
                     this.L$0 = var9;
                     this.label = 3;
                     var5 = var9;
                     if (var9.emit(var8, var7) == var6) {
                        return var6;
                     }
                  }

                  var3 = this.this$0.replayExpiration;
                  var10 = (Continuation)this;
                  this.L$0 = var5;
                  this.label = 4;
                  if (DelayKt.delay(var3, var10) == var6) {
                     return var6;
                  }
               }

               var12 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
               var10 = (Continuation)this;
               this.L$0 = null;
               this.label = 5;
               if (var5.emit(var12, var10) == var6) {
                  return var6;
               }

               return Unit.INSTANCE;
            }

            ResultKt.throwOnFailure(var1);
            return Unit.INSTANCE;
         }
      })), (Function2)(new Function2<SharingCommand, Continuation<? super Boolean>, Object>((Continuation)null) {
         Object L$0;
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SharingCommand var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               boolean var2;
               if ((SharingCommand)this.L$0 != SharingCommand.START) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return Boxing.boxBoolean(var2);
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      })));
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof StartedWhileSubscribed) {
         long var3 = this.stopTimeout;
         StartedWhileSubscribed var5 = (StartedWhileSubscribed)var1;
         if (var3 == var5.stopTimeout && this.replayExpiration == var5.replayExpiration) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   public int hashCode() {
      return ExternalSyntheticBackport0.m(this.stopTimeout) * 31 + ExternalSyntheticBackport0.m(this.replayExpiration);
   }

   public String toString() {
      List var1 = CollectionsKt.createListBuilder(2);
      StringBuilder var2;
      if (this.stopTimeout > 0L) {
         var2 = new StringBuilder();
         var2.append("stopTimeout=");
         var2.append(this.stopTimeout);
         var2.append("ms");
         var1.add(var2.toString());
      }

      if (this.replayExpiration < Long.MAX_VALUE) {
         var2 = new StringBuilder();
         var2.append("replayExpiration=");
         var2.append(this.replayExpiration);
         var2.append("ms");
         var1.add(var2.toString());
      }

      var1 = CollectionsKt.build(var1);
      var2 = new StringBuilder();
      var2.append("SharingStarted.WhileSubscribed(");
      var2.append(CollectionsKt.joinToString$default((Iterable)var1, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
      var2.append(')');
      return var2.toString();
   }
}
