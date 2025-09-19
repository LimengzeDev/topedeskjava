package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012 \u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0014¢\u0006\u0002\u0010\u0015J/\u0010\u0016\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\n\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"},
   d2 = {"Lkotlinx/coroutines/channels/LinkedListChannel;", "E", "Lkotlinx/coroutines/channels/AbstractChannel;", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(Lkotlin/jvm/functions/Function1;)V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "onCancelIdempotentList", "list", "Lkotlinx/coroutines/internal/InlineList;", "Lkotlinx/coroutines/channels/Send;", "closed", "Lkotlinx/coroutines/channels/Closed;", "onCancelIdempotentList-w-w6eGU", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/Closed;)V", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class LinkedListChannel<E> extends AbstractChannel<E> {
   public LinkedListChannel(Function1<? super E, Unit> var1) {
      super(var1);
   }

   protected final boolean isBufferAlwaysEmpty() {
      return true;
   }

   protected final boolean isBufferAlwaysFull() {
      return false;
   }

   protected final boolean isBufferEmpty() {
      return true;
   }

   protected final boolean isBufferFull() {
      return false;
   }

   protected Object offerInternal(E var1) {
      while(true) {
         Object var2 = super.offerInternal(var1);
         if (var2 == AbstractChannelKt.OFFER_SUCCESS) {
            return AbstractChannelKt.OFFER_SUCCESS;
         }

         if (var2 == AbstractChannelKt.OFFER_FAILED) {
            ReceiveOrClosed var3 = this.sendBuffered(var1);
            if (var3 == null) {
               return AbstractChannelKt.OFFER_SUCCESS;
            }

            if (!(var3 instanceof Closed)) {
               continue;
            }

            return var3;
         }

         if (var2 instanceof Closed) {
            return var2;
         }

         throw new IllegalStateException(Intrinsics.stringPlus("Invalid offerInternal result ", var2).toString());
      }
   }

   protected Object offerSelectInternal(E var1, SelectInstance<?> var2) {
      Object var3;
      do {
         if (this.getHasReceiveOrClosed()) {
            var3 = super.offerSelectInternal(var1, var2);
         } else {
            Object var4 = var2.performAtomicTrySelect((AtomicDesc)this.describeSendBuffered(var1));
            var3 = var4;
            if (var4 == null) {
               var3 = AbstractChannelKt.OFFER_SUCCESS;
            }
         }

         if (var3 == SelectKt.getALREADY_SELECTED()) {
            return SelectKt.getALREADY_SELECTED();
         }

         if (var3 == AbstractChannelKt.OFFER_SUCCESS) {
            return AbstractChannelKt.OFFER_SUCCESS;
         }
      } while(var3 == AbstractChannelKt.OFFER_FAILED || var3 == AtomicKt.RETRY_ATOMIC);

      if (var3 instanceof Closed) {
         return var3;
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus("Invalid result ", var3).toString());
      }
   }

   protected void onCancelIdempotentList_w_w6eGU/* $FF was: onCancelIdempotentList-w-w6eGU*/(Object var1, Closed<?> var2) {
      Object var5 = null;
      UndeliveredElementException var8;
      if (var1 == null) {
         var8 = (UndeliveredElementException)var5;
      } else if (!(var1 instanceof ArrayList)) {
         Send var6 = (Send)var1;
         if (var6 instanceof AbstractSendChannel.SendBuffered) {
            Function1 var9 = this.onUndeliveredElement;
            if (var9 == null) {
               var8 = (UndeliveredElementException)var5;
            } else {
               var5 = ((AbstractSendChannel.SendBuffered)var6).element;
               UndeliveredElementException var10 = (UndeliveredElementException)null;
               var8 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(var9, var5, (UndeliveredElementException)null);
            }
         } else {
            var6.resumeSendClosed(var2);
            var8 = (UndeliveredElementException)var5;
         }
      } else {
         Objects.requireNonNull(var1, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
         ArrayList var12 = (ArrayList)var1;
         int var3 = var12.size() - 1;
         var8 = (UndeliveredElementException)var5;
         if (var3 >= 0) {
            var8 = null;

            while(true) {
               int var4 = var3 - 1;
               Send var7 = (Send)var12.get(var3);
               if (var7 instanceof AbstractSendChannel.SendBuffered) {
                  Function1 var11 = this.onUndeliveredElement;
                  if (var11 == null) {
                     var8 = null;
                  } else {
                     var8 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(var11, ((AbstractSendChannel.SendBuffered)var7).element, var8);
                  }
               } else {
                  var7.resumeSendClosed(var2);
               }

               if (var4 < 0) {
                  break;
               }

               var3 = var4;
            }
         }
      }

      if (var8 != null) {
         throw var8;
      }
   }
}
