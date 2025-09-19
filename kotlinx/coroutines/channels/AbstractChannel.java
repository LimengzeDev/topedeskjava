package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BeforeResumeCancelHandler;
import kotlinx.coroutines.CancelHandlerBase;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.LockFreeLinkedList_commonKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;

@Metadata(
   d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0007STUVWXYB'\u0012 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007J\u0016\u0010\u0019\u001a\u00020\u00062\u000e\u0010\u001a\u001a\n\u0018\u00010\u001cj\u0004\u0018\u0001`\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0004J\u0016\u0010\"\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0002J\u0016\u0010%\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0014JR\u0010&\u001a\u00020\n\"\u0004\b\u0001\u0010'2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)2$\u0010*\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\n\u0012\b\u0012\u0004\u0012\u0002H'0-\u0012\u0006\u0012\u0004\u0018\u00010,0+2\u0006\u0010.\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0002\u00100J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0086\u0002J\u0010\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\nH\u0014J/\u00105\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u000208072\n\u00109\u001a\u0006\u0012\u0002\b\u00030:H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b;\u0010<J\b\u0010=\u001a\u00020\u0006H\u0014J\b\u0010>\u001a\u00020\u0006H\u0014J\n\u0010?\u001a\u0004\u0018\u00010,H\u0014J\u0016\u0010@\u001a\u0004\u0018\u00010,2\n\u0010(\u001a\u0006\u0012\u0002\b\u00030)H\u0014J\u0011\u0010#\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010AJ\"\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0086@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\bC\u0010AJ\u001f\u0010D\u001a\u0002H'\"\u0004\b\u0001\u0010'2\u0006\u0010.\u001a\u00020/H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010EJR\u0010F\u001a\u00020\u0006\"\u0004\b\u0001\u0010'2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)2\u0006\u0010.\u001a\u00020/2$\u0010*\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\n\u0012\b\u0012\u0004\u0012\u0002H'0-\u0012\u0006\u0012\u0004\u0018\u00010,0+H\u0002ø\u0001\u0000¢\u0006\u0002\u0010GJ \u0010H\u001a\u00020\u00062\n\u0010I\u001a\u0006\u0012\u0002\b\u00030J2\n\u0010#\u001a\u0006\u0012\u0002\b\u00030$H\u0002J\u0010\u0010K\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010LH\u0014J\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\bN\u0010OJX\u0010P\u001a\u00020\u0006\"\u0004\b\u0001\u0010'* \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\n\u0012\b\u0012\u0004\u0012\u0002H'0-\u0012\u0006\u0012\u0004\u0018\u00010,0+2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)2\u0006\u0010.\u001a\u00020/2\b\u0010Q\u001a\u0004\u0018\u00010,H\u0002ø\u0001\u0000¢\u0006\u0002\u0010RR\u0014\u0010\t\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0012\u0010\u000e\u001a\u00020\nX¤\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00138Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"},
   d2 = {"Lkotlinx/coroutines/channels/AbstractChannel;", "E", "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/Channel;", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlin/jvm/functions/Function1;)V", "hasReceiveOrClosed", "", "getHasReceiveOrClosed", "()Z", "isBufferAlwaysEmpty", "isBufferEmpty", "isClosedForReceive", "isEmpty", "isEmptyImpl", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveCatching", "Lkotlinx/coroutines/channels/ChannelResult;", "getOnReceiveCatching", "cancel", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelInternal", "cancelInternal$kotlinx_coroutines_core", "describeTryPoll", "Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "enqueueReceive", "receive", "Lkotlinx/coroutines/channels/Receive;", "enqueueReceiveInternal", "enqueueReceiveSelect", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)Z", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "onCancelIdempotent", "wasClosed", "onCancelIdempotentList", "list", "Lkotlinx/coroutines/internal/InlineList;", "Lkotlinx/coroutines/channels/Send;", "closed", "Lkotlinx/coroutines/channels/Closed;", "onCancelIdempotentList-w-w6eGU", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/Closed;)V", "onReceiveDequeued", "onReceiveEnqueued", "pollInternal", "pollSelectInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveCatching", "receiveCatching-JP2dKIU", "receiveSuspend", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerSelectReceiveMode", "(Lkotlinx/coroutines/selects/SelectInstance;ILkotlin/jvm/functions/Function2;)V", "removeReceiveOnCancel", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "takeFirstReceiveOrPeekClosed", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "tryReceive", "tryReceive-PtdJZtk", "()Ljava/lang/Object;", "tryStartBlockUnintercepted", "value", "(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/selects/SelectInstance;ILjava/lang/Object;)V", "Itr", "ReceiveElement", "ReceiveElementWithUndeliveredHandler", "ReceiveHasNext", "ReceiveSelect", "RemoveReceiveOnCancel", "TryPollDesc", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class AbstractChannel<E> extends AbstractSendChannel<E> implements Channel<E> {
   public AbstractChannel(Function1<? super E, Unit> var1) {
      super(var1);
   }

   // $FF: synthetic method
   public static final Object access$receiveSuspend(AbstractChannel var0, int var1, Continuation var2) {
      return var0.receiveSuspend(var1, var2);
   }

   private final boolean enqueueReceive(Receive<? super E> var1) {
      boolean var2 = this.enqueueReceiveInternal(var1);
      if (var2) {
         this.onReceiveEnqueued();
      }

      return var2;
   }

   private final <R> boolean enqueueReceiveSelect(SelectInstance<? super R> var1, Function2<Object, ? super Continuation<? super R>, ? extends Object> var2, int var3) {
      ReceiveSelect var5 = new ReceiveSelect(this, var1, var2, var3);
      boolean var4 = this.enqueueReceive((Receive)var5);
      if (var4) {
         var1.disposeOnSelect((DisposableHandle)var5);
      }

      return var4;
   }

   private final <R> Object receiveSuspend(int var1, Continuation<? super R> var2) {
      CancellableContinuationImpl var5 = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var2));
      CancellableContinuation var4 = (CancellableContinuation)var5;
      ReceiveElement var3;
      if (this.onUndeliveredElement == null) {
         var3 = new ReceiveElement(var4, var1);
      } else {
         var3 = (ReceiveElement)(new ReceiveElementWithUndeliveredHandler(var4, var1, this.onUndeliveredElement));
      }

      while(true) {
         Receive var6 = (Receive)var3;
         if (access$enqueueReceive(this, var6)) {
            access$removeReceiveOnCancel(this, var4, var6);
            break;
         }

         Object var7 = this.pollInternal();
         if (var7 instanceof Closed) {
            var3.resumeReceiveClosed((Closed)var7);
            break;
         }

         if (var7 != AbstractChannelKt.POLL_FAILED) {
            var4.resume(var3.resumeValue(var7), var3.resumeOnCancellationFun(var7));
            break;
         }
      }

      Object var8 = var5.getResult();
      if (var8 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return var8;
   }

   private final <R> void registerSelectReceiveMode(SelectInstance<? super R> var1, int var2, Function2<Object, ? super Continuation<? super R>, ? extends Object> var3) {
      while(!var1.isSelected()) {
         if (this.isEmptyImpl()) {
            if (this.enqueueReceiveSelect(var1, var3, var2)) {
               return;
            }
         } else {
            Object var4 = this.pollSelectInternal(var1);
            if (var4 == SelectKt.getALREADY_SELECTED()) {
               return;
            }

            if (var4 != AbstractChannelKt.POLL_FAILED && var4 != AtomicKt.RETRY_ATOMIC) {
               this.tryStartBlockUnintercepted(var3, var1, var2, var4);
            }
         }
      }

   }

   private final void removeReceiveOnCancel(CancellableContinuation<?> var1, Receive<?> var2) {
      var1.invokeOnCancellation((Function1)((CancelHandlerBase)(new RemoveReceiveOnCancel(this, var2))));
   }

   private final <R> void tryStartBlockUnintercepted(Function2<Object, ? super Continuation<? super R>, ? extends Object> var1, SelectInstance<? super R> var2, int var3, Object var4) {
      boolean var5 = var4 instanceof Closed;
      if (var5) {
         if (var3 == 0) {
            throw StackTraceRecoveryKt.recoverStackTrace(((Closed)var4).getReceiveException());
         }

         if (var3 == 1) {
            if (!var2.trySelect()) {
               return;
            }

            UndispatchedKt.startCoroutineUnintercepted(var1, ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(((Closed)var4).closeCause)), var2.getCompletion());
         }
      } else if (var3 == 1) {
         ChannelResult.Companion var6 = ChannelResult.Companion;
         if (var5) {
            var4 = var6.closed-JP2dKIU(((Closed)var4).closeCause);
         } else {
            var4 = var6.success-JP2dKIU(var4);
         }

         UndispatchedKt.startCoroutineUnintercepted(var1, ChannelResult.box-impl(var4), var2.getCompletion());
      } else {
         UndispatchedKt.startCoroutineUnintercepted(var1, var4, var2.getCompletion());
      }

   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
   )
   public void cancel() {
      Channel.DefaultImpls.cancel((Channel)this);
   }

   public final void cancel(CancellationException var1) {
      if (!this.isClosedForReceive()) {
         CancellationException var2 = var1;
         if (var1 == null) {
            var2 = new CancellationException(Intrinsics.stringPlus(DebugStringsKt.getClassSimpleName(this), " was cancelled"));
         }

         this.cancelInternal$kotlinx_coroutines_core((Throwable)var2);
      }
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
   )
   public final boolean cancel(Throwable var1) {
      return this.cancelInternal$kotlinx_coroutines_core(var1);
   }

   public final boolean cancelInternal$kotlinx_coroutines_core(Throwable var1) {
      boolean var2 = this.close(var1);
      this.onCancelIdempotent(var2);
      return var2;
   }

   protected final TryPollDesc<E> describeTryPoll() {
      return new TryPollDesc(this.getQueue());
   }

   protected boolean enqueueReceiveInternal(Receive<? super E> var1) {
      boolean var3 = this.isBufferAlwaysEmpty();
      boolean var4 = false;
      LockFreeLinkedListNode var5;
      if (var3) {
         var5 = (LockFreeLinkedListNode)this.getQueue();

         LockFreeLinkedListNode var6;
         do {
            var6 = var5.getPrevNode();
            if (!(var6 instanceof Send ^ true)) {
               var3 = var4;
               return var3;
            }
         } while(!var6.addNext((LockFreeLinkedListNode)var1, var5));
      } else {
         var5 = (LockFreeLinkedListNode)this.getQueue();
         LockFreeLinkedListNode var7 = (LockFreeLinkedListNode)var1;
         LockFreeLinkedListNode.CondAddOp var9 = (LockFreeLinkedListNode.CondAddOp)(new LockFreeLinkedListNode.CondAddOp(var7, this) {
            final LockFreeLinkedListNode $node;
            final AbstractChannel this$0;

            public {
               this.$node = var1;
               this.this$0 = var2;
            }

            public Object prepare(LockFreeLinkedListNode var1) {
               Object var2;
               if (this.this$0.isBufferEmpty()) {
                  var2 = null;
               } else {
                  var2 = LockFreeLinkedListKt.getCONDITION_FALSE();
               }

               return var2;
            }
         });

         while(true) {
            LockFreeLinkedListNode var8 = var5.getPrevNode();
            if (!(var8 instanceof Send ^ true)) {
               var3 = var4;
               return var3;
            }

            int var2 = var8.tryCondAddNext(var7, var5, var9);
            if (var2 == 1) {
               break;
            }

            var3 = var4;
            if (var2 == 2) {
               return var3;
            }
         }
      }

      var3 = true;
      return var3;
   }

   protected final boolean getHasReceiveOrClosed() {
      return this.getQueue().getNextNode() instanceof ReceiveOrClosed;
   }

   public final SelectClause1<E> getOnReceive() {
      return (SelectClause1)(new SelectClause1<E>(this) {
         final AbstractChannel<E> this$0;

         {
            this.this$0 = var1;
         }

         public <R> void registerSelectClause1(SelectInstance<? super R> var1, Function2<? super E, ? super Continuation<? super R>, ? extends Object> var2) {
            this.this$0.registerSelectReceiveMode(var1, 0, var2);
         }
      });
   }

   public final SelectClause1<ChannelResult<E>> getOnReceiveCatching() {
      return (SelectClause1)(new SelectClause1<ChannelResult<? extends E>>(this) {
         final AbstractChannel<E> this$0;

         {
            this.this$0 = var1;
         }

         public <R> void registerSelectClause1(SelectInstance<? super R> var1, Function2<? super ChannelResult<? extends E>, ? super Continuation<? super R>, ? extends Object> var2) {
            this.this$0.registerSelectReceiveMode(var1, 1, var2);
         }
      });
   }

   public SelectClause1<E> getOnReceiveOrNull() {
      return Channel.DefaultImpls.getOnReceiveOrNull((Channel)this);
   }

   protected abstract boolean isBufferAlwaysEmpty();

   protected abstract boolean isBufferEmpty();

   public boolean isClosedForReceive() {
      boolean var1;
      if (this.getClosedForReceive() != null && this.isBufferEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isEmpty() {
      return this.isEmptyImpl();
   }

   protected final boolean isEmptyImpl() {
      boolean var1;
      if (!(this.getQueue().getNextNode() instanceof Send) && this.isBufferEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final ChannelIterator<E> iterator() {
      return (ChannelIterator)(new Itr(this));
   }

   protected void onCancelIdempotent(boolean var1) {
      Closed var3 = this.getClosedForSend();
      if (var3 != null) {
         Object var2 = InlineList.constructor-impl$default((Object)null, 1, (DefaultConstructorMarker)null);

         while(true) {
            LockFreeLinkedListNode var4 = var3.getPrevNode();
            if (var4 instanceof LockFreeLinkedListHead) {
               this.onCancelIdempotentList-w-w6eGU(var2, var3);
               return;
            }

            if (DebugKt.getASSERTIONS_ENABLED() && !(var4 instanceof Send)) {
               throw new AssertionError();
            }

            if (!var4.remove()) {
               var4.helpRemove();
            } else {
               var2 = InlineList.plus-FjFbRPM(var2, (Send)var4);
            }
         }
      } else {
         throw new IllegalStateException("Cannot happen".toString());
      }
   }

   protected void onCancelIdempotentList_w_w6eGU/* $FF was: onCancelIdempotentList-w-w6eGU*/(Object var1, Closed<?> var2) {
      if (var1 != null) {
         if (!(var1 instanceof ArrayList)) {
            ((Send)var1).resumeSendClosed(var2);
         } else {
            Objects.requireNonNull(var1, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList var5 = (ArrayList)var1;
            int var3 = var5.size() - 1;
            if (var3 >= 0) {
               while(true) {
                  int var4 = var3 - 1;
                  ((Send)var5.get(var3)).resumeSendClosed(var2);
                  if (var4 < 0) {
                     break;
                  }

                  var3 = var4;
               }
            }
         }
      }

   }

   protected void onReceiveDequeued() {
   }

   protected void onReceiveEnqueued() {
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation",
      replaceWith = @ReplaceWith(
   expression = "tryReceive().getOrNull()",
   imports = {}
)
   )
   public E poll() {
      return Channel.DefaultImpls.poll((Channel)this);
   }

   protected Object pollInternal() {
      while(true) {
         Send var3 = this.takeFirstSendOrPeekClosed();
         if (var3 == null) {
            return AbstractChannelKt.POLL_FAILED;
         }

         Symbol var2 = var3.tryResumeSend((LockFreeLinkedListNode.PrepareOp)null);
         if (var2 != null) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               boolean var1;
               if (var2 == CancellableContinuationImplKt.RESUME_TOKEN) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw new AssertionError();
               }
            }

            var3.completeResumeSend();
            return var3.getPollResult();
         }

         var3.undeliveredElement();
      }
   }

   protected Object pollSelectInternal(SelectInstance<?> var1) {
      TryPollDesc var2 = this.describeTryPoll();
      Object var3 = var1.performAtomicTrySelect((AtomicDesc)var2);
      if (var3 != null) {
         return var3;
      } else {
         ((Send)var2.getResult()).completeResumeSend();
         return ((Send)var2.getResult()).getPollResult();
      }
   }

   public final Object receive(Continuation<? super E> var1) {
      Object var2 = this.pollInternal();
      return var2 != AbstractChannelKt.POLL_FAILED && !(var2 instanceof Closed) ? var2 : this.receiveSuspend(0, var1);
   }

   public final Object receiveCatching_JP2dKIU/* $FF was: receiveCatching-JP2dKIU*/(Continuation<? super ChannelResult<? extends E>> var1) {
      Object var5;
      label32: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var5 = var3;
               break label32;
            }
         }

         var5 = new ContinuationImpl(this, var1) {
            int label;
            Object result;
            final AbstractChannel<E> this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               var1 = this.this$0.receiveCatching-JP2dKIU((Continuation)this);
               return var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var1 : ChannelResult.box-impl(var1);
            }
         };
      }

      Object var6 = ((<undefinedtype>)var5).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var5).label;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         ResultKt.throwOnFailure(var6);
         var5 = var6;
      } else {
         ResultKt.throwOnFailure(var6);
         var6 = this.pollInternal();
         if (var6 != AbstractChannelKt.POLL_FAILED) {
            if (var6 instanceof Closed) {
               var5 = ChannelResult.Companion.closed-JP2dKIU(((Closed)var6).closeCause);
            } else {
               var5 = ChannelResult.Companion.success-JP2dKIU(var6);
            }

            return var5;
         }

         ((<undefinedtype>)var5).label = 1;
         var6 = this.receiveSuspend(1, (Continuation)var5);
         var5 = var6;
         if (var6 == var4) {
            return var4;
         }
      }

      return ((ChannelResult)var5).unbox-impl();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation",
      replaceWith = @ReplaceWith(
   expression = "receiveCatching().getOrNull()",
   imports = {}
)
   )
   public Object receiveOrNull(Continuation<? super E> var1) {
      return Channel.DefaultImpls.receiveOrNull((Channel)this, var1);
   }

   protected ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed() {
      ReceiveOrClosed var1 = super.takeFirstReceiveOrPeekClosed();
      if (var1 != null && !(var1 instanceof Closed)) {
         this.onReceiveDequeued();
      }

      return var1;
   }

   public final Object tryReceive_PtdJZtk/* $FF was: tryReceive-PtdJZtk*/() {
      Object var1 = this.pollInternal();
      if (var1 == AbstractChannelKt.POLL_FAILED) {
         return ChannelResult.Companion.failure-PtdJZtk();
      } else {
         return var1 instanceof Closed ? ChannelResult.Companion.closed-JP2dKIU(((Closed)var1).closeCause) : ChannelResult.Companion.success-JP2dKIU(var1);
      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\f\u001a\u00020\rH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0012\u0010\u000f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0011\u0010\u0010\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0011\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\tR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$Itr;", "E", "Lkotlinx/coroutines/channels/ChannelIterator;", "channel", "Lkotlinx/coroutines/channels/AbstractChannel;", "(Lkotlinx/coroutines/channels/AbstractChannel;)V", "result", "", "getResult", "()Ljava/lang/Object;", "setResult", "(Ljava/lang/Object;)V", "hasNext", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNextResult", "hasNextSuspend", "next", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class Itr<E> implements ChannelIterator<E> {
      public final AbstractChannel<E> channel;
      private Object result;

      public Itr(AbstractChannel<E> var1) {
         this.channel = var1;
         this.result = AbstractChannelKt.POLL_FAILED;
      }

      // $FF: synthetic method
      public static final Object access$hasNextSuspend(Itr var0, Continuation var1) {
         return var0.hasNextSuspend(var1);
      }

      private final boolean hasNextResult(Object var1) {
         if (var1 instanceof Closed) {
            Closed var2 = (Closed)var1;
            if (var2.closeCause == null) {
               return false;
            } else {
               throw StackTraceRecoveryKt.recoverStackTrace(var2.getReceiveException());
            }
         } else {
            return true;
         }
      }

      private final Object hasNextSuspend(Continuation<? super Boolean> var1) {
         CancellableContinuationImpl var3 = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var1));
         CancellableContinuation var4 = (CancellableContinuation)var3;
         ReceiveHasNext var5 = new ReceiveHasNext(this, var4);

         Object var7;
         while(true) {
            AbstractChannel var2 = this.channel;
            Receive var6 = (Receive)var5;
            if (var2.enqueueReceive(var6)) {
               this.channel.removeReceiveOnCancel(var4, var6);
               break;
            }

            var7 = this.channel.pollInternal();
            this.setResult(var7);
            if (var7 instanceof Closed) {
               Closed var9 = (Closed)var7;
               if (var9.closeCause == null) {
                  Continuation var11 = (Continuation)var4;
                  Result.Companion var10 = Result.Companion;
                  var11.resumeWith(Result.constructor-impl(Boxing.boxBoolean(false)));
               } else {
                  Continuation var14 = (Continuation)var4;
                  Result.Companion var12 = Result.Companion;
                  var14.resumeWith(Result.constructor-impl(ResultKt.createFailure(var9.getReceiveException())));
               }
               break;
            }

            if (var7 != AbstractChannelKt.POLL_FAILED) {
               Boolean var13 = Boxing.boxBoolean(true);
               Function1 var15 = this.channel.onUndeliveredElement;
               Function1 var8;
               if (var15 == null) {
                  var8 = null;
               } else {
                  var8 = OnUndeliveredElementKt.bindCancellationFun(var15, var7, var4.getContext());
               }

               var4.resume(var13, var8);
               break;
            }
         }

         var7 = var3.getResult();
         if (var7 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var1);
         }

         return var7;
      }

      public final Object getResult() {
         return this.result;
      }

      public Object hasNext(Continuation<? super Boolean> var1) {
         if (this.getResult() != AbstractChannelKt.POLL_FAILED) {
            return Boxing.boxBoolean(this.hasNextResult(this.getResult()));
         } else {
            this.setResult(this.channel.pollInternal());
            return this.getResult() != AbstractChannelKt.POLL_FAILED ? Boxing.boxBoolean(this.hasNextResult(this.getResult())) : this.hasNextSuspend(var1);
         }
      }

      public E next() {
         Object var1 = this.result;
         if (!(var1 instanceof Closed)) {
            if (var1 != AbstractChannelKt.POLL_FAILED) {
               this.result = AbstractChannelKt.POLL_FAILED;
               return var1;
            } else {
               throw new IllegalStateException("'hasNext' should be called prior to 'next' invocation");
            }
         } else {
            throw StackTraceRecoveryKt.recoverStackTrace(((Closed)var1).getReceiveException());
         }
      }

      // $FF: synthetic method
      @Deprecated(
         level = DeprecationLevel.HIDDEN,
         message = "Since 1.3.0, binary compatibility with versions <= 1.2.x"
      )
      public Object next(Continuation var1) {
         return ChannelIterator.DefaultImpls.next((ChannelIterator)this, var1);
      }

      public final void setResult(Object var1) {
         this.result = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J!\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0018R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", "E", "Lkotlinx/coroutines/channels/Receive;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "(Lkotlinx/coroutines/CancellableContinuation;I)V", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "resumeValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "tryResumeReceive", "Lkotlinx/coroutines/internal/Symbol;", "otherOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static class ReceiveElement<E> extends Receive<E> {
      public final CancellableContinuation<Object> cont;
      public final int receiveMode;

      public ReceiveElement(CancellableContinuation<Object> var1, int var2) {
         this.cont = var1;
         this.receiveMode = var2;
      }

      public void completeResumeReceive(E var1) {
         this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
      }

      public void resumeReceiveClosed(Closed<?> var1) {
         if (this.receiveMode == 1) {
            Continuation var2 = (Continuation)this.cont;
            Result.Companion var3 = Result.Companion;
            var2.resumeWith(Result.constructor-impl(ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(var1.closeCause))));
         } else {
            Continuation var5 = (Continuation)this.cont;
            Result.Companion var4 = Result.Companion;
            var5.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1.getReceiveException())));
         }

      }

      public final Object resumeValue(E var1) {
         Object var2 = var1;
         if (this.receiveMode == 1) {
            var2 = ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(var1));
         }

         return var2;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ReceiveElement@");
         var1.append(DebugStringsKt.getHexAddress(this));
         var1.append("[receiveMode=");
         var1.append(this.receiveMode);
         var1.append(']');
         return var1.toString();
      }

      public Symbol tryResumeReceive(E var1, LockFreeLinkedListNode.PrepareOp var2) {
         CancellableContinuation var6 = this.cont;
         Object var5 = this.resumeValue(var1);
         LockFreeLinkedListNode.AbstractAtomicDesc var4;
         if (var2 == null) {
            var4 = null;
         } else {
            var4 = var2.desc;
         }

         var1 = var6.tryResume(var5, var4, this.resumeOnCancellationFun(var1));
         if (var1 == null) {
            return null;
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               boolean var3;
               if (var1 == CancellableContinuationImplKt.RESUME_TOKEN) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw new AssertionError();
               }
            }

            if (var2 != null) {
               var2.finishPrepare();
            }

            return CancellableContinuationImplKt.RESUME_TOKEN;
         }
      }
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B;\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00028\u0001`\u000b¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010R&\u0010\b\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00028\u0001`\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveElementWithUndeliveredHandler;", "E", "Lkotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlinx/coroutines/CancellableContinuation;ILkotlin/jvm/functions/Function1;)V", "resumeOnCancellationFun", "", "value", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class ReceiveElementWithUndeliveredHandler<E> extends ReceiveElement<E> {
      public final Function1<E, Unit> onUndeliveredElement;

      public ReceiveElementWithUndeliveredHandler(CancellableContinuation<Object> var1, int var2, Function1<? super E, Unit> var3) {
         super(var1, var2);
         this.onUndeliveredElement = var3;
      }

      public Function1<Throwable, Unit> resumeOnCancellationFun(E var1) {
         return OnUndeliveredElementKt.bindCancellationFun(this.onUndeliveredElement, var1, this.cont.getContext());
      }
   }

   @Metadata(
      d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\n2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J!\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001aR\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveHasNext;", "E", "Lkotlinx/coroutines/channels/Receive;", "iterator", "Lkotlinx/coroutines/channels/AbstractChannel$Itr;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/channels/AbstractChannel$Itr;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "resumeOnCancellationFun", "Lkotlin/Function1;", "", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "Lkotlinx/coroutines/internal/Symbol;", "otherOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static class ReceiveHasNext<E> extends Receive<E> {
      public final CancellableContinuation<Boolean> cont;
      public final Itr<E> iterator;

      public ReceiveHasNext(Itr<E> var1, CancellableContinuation<? super Boolean> var2) {
         this.iterator = var1;
         this.cont = var2;
      }

      public void completeResumeReceive(E var1) {
         this.iterator.setResult(var1);
         this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
      }

      public Function1<Throwable, Unit> resumeOnCancellationFun(E var1) {
         Function1 var2 = this.iterator.channel.onUndeliveredElement;
         Function1 var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = OnUndeliveredElementKt.bindCancellationFun(var2, var1, this.cont.getContext());
         }

         return var3;
      }

      public void resumeReceiveClosed(Closed<?> var1) {
         Object var2;
         if (var1.closeCause == null) {
            var2 = CancellableContinuation.DefaultImpls.tryResume$default(this.cont, false, (Object)null, 2, (Object)null);
         } else {
            var2 = this.cont.tryResumeWithException(var1.getReceiveException());
         }

         if (var2 != null) {
            this.iterator.setResult(var1);
            this.cont.completeResume(var2);
         }

      }

      public String toString() {
         return Intrinsics.stringPlus("ReceiveHasNext@", DebugStringsKt.getHexAddress(this));
      }

      public Symbol tryResumeReceive(E var1, LockFreeLinkedListNode.PrepareOp var2) {
         CancellableContinuation var5 = this.cont;
         boolean var3 = true;
         LockFreeLinkedListNode.AbstractAtomicDesc var4;
         if (var2 == null) {
            var4 = null;
         } else {
            var4 = var2.desc;
         }

         var1 = var5.tryResume(true, var4, this.resumeOnCancellationFun(var1));
         if (var1 == null) {
            return null;
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               if (var1 != CancellableContinuationImplKt.RESUME_TOKEN) {
                  var3 = false;
               }

               if (!var3) {
                  throw new AssertionError();
               }
            }

            if (var2 != null) {
               var2.finishPrepare();
            }

            return CancellableContinuationImplKt.RESUME_TOKEN;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004BR\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012$\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0016J#\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00028\u0002H\u0016¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u00122\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J!\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0013\u001a\u00028\u00022\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010#R3\u0010\t\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveSelect;", "R", "E", "Lkotlinx/coroutines/channels/Receive;", "Lkotlinx/coroutines/DisposableHandle;", "channel", "Lkotlinx/coroutines/channels/AbstractChannel;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "receiveMode", "", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;I)V", "Lkotlin/jvm/functions/Function2;", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "dispose", "resumeOnCancellationFun", "Lkotlin/Function1;", "", "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeReceive", "Lkotlinx/coroutines/internal/Symbol;", "otherOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class ReceiveSelect<R, E> extends Receive<E> implements DisposableHandle {
      public final Function2<Object, Continuation<? super R>, Object> block;
      public final AbstractChannel<E> channel;
      public final int receiveMode;
      public final SelectInstance<R> select;

      public ReceiveSelect(AbstractChannel<E> var1, SelectInstance<? super R> var2, Function2<Object, ? super Continuation<? super R>, ? extends Object> var3, int var4) {
         this.channel = var1;
         this.select = var2;
         this.block = var3;
         this.receiveMode = var4;
      }

      public void completeResumeReceive(E var1) {
         Function2 var3 = this.block;
         Object var2;
         if (this.receiveMode == 1) {
            var2 = ChannelResult.box-impl(ChannelResult.Companion.success-JP2dKIU(var1));
         } else {
            var2 = var1;
         }

         CancellableKt.startCoroutineCancellable(var3, var2, this.select.getCompletion(), this.resumeOnCancellationFun(var1));
      }

      public void dispose() {
         if (this.remove()) {
            this.channel.onReceiveDequeued();
         }

      }

      public Function1<Throwable, Unit> resumeOnCancellationFun(E var1) {
         Function1 var2 = this.channel.onUndeliveredElement;
         Function1 var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = OnUndeliveredElementKt.bindCancellationFun(var2, var1, this.select.getCompletion().getContext());
         }

         return var3;
      }

      public void resumeReceiveClosed(Closed<?> var1) {
         if (this.select.trySelect()) {
            int var2 = this.receiveMode;
            if (var2 != 0) {
               if (var2 == 1) {
                  CancellableKt.startCoroutineCancellable$default(this.block, ChannelResult.box-impl(ChannelResult.Companion.closed-JP2dKIU(var1.closeCause)), this.select.getCompletion(), (Function1)null, 4, (Object)null);
               }
            } else {
               this.select.resumeSelectWithException(var1.getReceiveException());
            }

         }
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ReceiveSelect@");
         var1.append(DebugStringsKt.getHexAddress(this));
         var1.append('[');
         var1.append(this.select);
         var1.append(",receiveMode=");
         var1.append(this.receiveMode);
         var1.append(']');
         return var1.toString();
      }

      public Symbol tryResumeReceive(E var1, LockFreeLinkedListNode.PrepareOp var2) {
         return (Symbol)this.select.trySelectOther(var2);
      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$RemoveReceiveOnCancel;", "Lkotlinx/coroutines/BeforeResumeCancelHandler;", "receive", "Lkotlinx/coroutines/channels/Receive;", "(Lkotlinx/coroutines/channels/AbstractChannel;Lkotlinx/coroutines/channels/Receive;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class RemoveReceiveOnCancel extends BeforeResumeCancelHandler {
      private final Receive<?> receive;
      final AbstractChannel<E> this$0;

      public RemoveReceiveOnCancel(AbstractChannel var1, Receive var2) {
         this.this$0 = var1;
         this.receive = var2;
      }

      public void invoke(Throwable var1) {
         if (this.receive.remove()) {
            this.this$0.onReceiveDequeued();
         }

      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("RemoveReceiveOnCancel[");
         var1.append(this.receive);
         var1.append(']');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0016\u0010\f\u001a\u0004\u0018\u00010\t2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u0012"},
      d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "E", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "failure", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onPrepare", "prepareOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "Lkotlinx/coroutines/internal/PrepareOp;", "onRemoved", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   protected static final class TryPollDesc<E> extends LockFreeLinkedListNode.RemoveFirstDesc<Send> {
      public TryPollDesc(LockFreeLinkedListHead var1) {
         super((LockFreeLinkedListNode)var1);
      }

      protected Object failure(LockFreeLinkedListNode var1) {
         if (!(var1 instanceof Closed)) {
            if (!(var1 instanceof Send)) {
               var1 = AbstractChannelKt.POLL_FAILED;
            } else {
               var1 = null;
            }
         }

         return var1;
      }

      public Object onPrepare(LockFreeLinkedListNode.PrepareOp var1) {
         Symbol var3 = ((Send)var1.affected).tryResumeSend(var1);
         if (var3 == null) {
            return LockFreeLinkedList_commonKt.REMOVE_PREPARED;
         } else if (var3 == AtomicKt.RETRY_ATOMIC) {
            return AtomicKt.RETRY_ATOMIC;
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               boolean var2;
               if (var3 == CancellableContinuationImplKt.RESUME_TOKEN) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  throw new AssertionError();
               }
            }

            return null;
         }
      }

      public void onRemoved(LockFreeLinkedListNode var1) {
         ((Send)var1).undeliveredElement();
      }
   }
}
