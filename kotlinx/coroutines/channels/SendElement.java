package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.Symbol;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u0014\u0010\f\u001a\u00020\u00062\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u0015"},
   d2 = {"Lkotlinx/coroutines/channels/SendElement;", "E", "Lkotlinx/coroutines/channels/Send;", "pollResult", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "getPollResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "completeResumeSend", "resumeSendClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "toString", "", "tryResumeSend", "Lkotlinx/coroutines/internal/Symbol;", "otherOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class SendElement<E> extends Send {
   public final CancellableContinuation<Unit> cont;
   private final E pollResult;

   public SendElement(E var1, CancellableContinuation<? super Unit> var2) {
      this.pollResult = var1;
      this.cont = var2;
   }

   public void completeResumeSend() {
      this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
   }

   public E getPollResult() {
      return this.pollResult;
   }

   public void resumeSendClosed(Closed<?> var1) {
      Continuation var2 = (Continuation)this.cont;
      Result.Companion var3 = Result.Companion;
      var2.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1.getSendException())));
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(DebugStringsKt.getClassSimpleName(this));
      var1.append('@');
      var1.append(DebugStringsKt.getHexAddress(this));
      var1.append('(');
      var1.append(this.getPollResult());
      var1.append(')');
      return var1.toString();
   }

   public Symbol tryResumeSend(LockFreeLinkedListNode.PrepareOp var1) {
      CancellableContinuation var4 = this.cont;
      Unit var5 = Unit.INSTANCE;
      LockFreeLinkedListNode.AbstractAtomicDesc var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = var1.desc;
      }

      Object var6 = var4.tryResume(var5, var3);
      if (var6 == null) {
         return null;
      } else {
         if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean var2;
            if (var6 == CancellableContinuationImplKt.RESUME_TOKEN) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               throw new AssertionError();
            }
         }

         if (var1 != null) {
            var1.finishPrepare();
         }

         return CancellableContinuationImplKt.RESUME_TOKEN;
      }
   }
}
