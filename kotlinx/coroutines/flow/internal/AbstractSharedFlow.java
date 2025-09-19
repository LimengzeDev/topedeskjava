package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00060\u0003j\u0002`\u0004B\u0005¢\u0006\u0002\u0010\u0005J\r\u0010\u0018\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0019J\r\u0010\u001a\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e2\u0006\u0010\u001c\u001a\u00020\tH$¢\u0006\u0002\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001f0!H\u0084\bJ\u0015\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010$R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000e@BX\u0084\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u0012\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"},
   d2 = {"Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "S", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "()V", "_subscriptionCount", "Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "<set-?>", "", "nCollectors", "getNCollectors", "()I", "nextIndex", "", "slots", "getSlots$annotations", "getSlots", "()[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "getSubscriptionCount", "()Lkotlinx/coroutines/flow/StateFlow;", "allocateSlot", "()Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "createSlot", "createSlotArray", "size", "(I)[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "forEachSlotLocked", "", "block", "Lkotlin/Function1;", "freeSlot", "slot", "(Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;)V", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class AbstractSharedFlow<S extends AbstractSharedFlowSlot<?>> {
   private SubscriptionCountStateFlow _subscriptionCount;
   private int nCollectors;
   private int nextIndex;
   private S[] slots;

   // $FF: synthetic method
   public static final int access$getNCollectors(AbstractSharedFlow var0) {
      return var0.nCollectors;
   }

   // $FF: synthetic method
   public static final AbstractSharedFlowSlot[] access$getSlots(AbstractSharedFlow var0) {
      return var0.slots;
   }

   // $FF: synthetic method
   protected static void getSlots$annotations() {
   }

   protected final S allocateSlot() {
      synchronized(this){}

      SubscriptionCountStateFlow var65;
      AbstractSharedFlowSlot var63;
      label564: {
         Throwable var10000;
         label568: {
            AbstractSharedFlowSlot[] var4;
            boolean var10001;
            try {
               var4 = this.getSlots();
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label568;
            }

            AbstractSharedFlowSlot[] var3;
            if (var4 == null) {
               try {
                  var3 = this.createSlotArray(2);
                  this.slots = var3;
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label568;
               }
            } else {
               var3 = var4;

               try {
                  if (this.getNCollectors() >= var4.length) {
                     Object[] var62 = Arrays.copyOf(var4, var4.length * 2);
                     Intrinsics.checkNotNullExpressionValue(var62, "copyOf(this, newSize)");
                     this.slots = (AbstractSharedFlowSlot[])var62;
                     var3 = (AbstractSharedFlowSlot[])var62;
                  }
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label568;
               }
            }

            int var2;
            try {
               var2 = this.nextIndex;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label568;
            }

            while(true) {
               AbstractSharedFlowSlot var5 = var3[var2];
               var63 = var5;
               if (var5 == null) {
                  try {
                     var63 = this.createSlot();
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break;
                  }

                  var3[var2] = var63;
               }

               ++var2;
               int var1 = var2;

               label545: {
                  try {
                     if (var2 < var3.length) {
                        break label545;
                     }
                  } catch (Throwable var57) {
                     var10000 = var57;
                     var10001 = false;
                     break;
                  }

                  var1 = 0;
               }

               var2 = var1;

               try {
                  if (var63.allocateLocked(this)) {
                     this.nextIndex = var1;
                     this.nCollectors = this.getNCollectors() + 1;
                     var65 = this._subscriptionCount;
                     break label564;
                  }
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var64 = var10000;
         throw var64;
      }

      if (var65 != null) {
         var65.increment(1);
      }

      return var63;
   }

   protected abstract S createSlot();

   protected abstract S[] createSlotArray(int var1);

   protected final void forEachSlotLocked(Function1<? super S, Unit> var1) {
      if (access$getNCollectors(this) != 0) {
         AbstractSharedFlowSlot[] var6 = access$getSlots(this);
         if (var6 != null) {
            int var2 = 0;
            int var4 = var6.length;

            while(var2 < var4) {
               AbstractSharedFlowSlot var5 = var6[var2];
               int var3 = var2 + 1;
               var2 = var3;
               if (var5 != null) {
                  var1.invoke(var5);
                  var2 = var3;
               }
            }
         }

      }
   }

   protected final void freeSlot(S var1) {
      synchronized(this){}

      int var2;
      int var3;
      SubscriptionCountStateFlow var4;
      Continuation[] var20;
      label166: {
         Throwable var10000;
         label170: {
            boolean var10001;
            try {
               this.nCollectors = this.getNCollectors() - 1;
               var4 = this._subscriptionCount;
               var3 = this.getNCollectors();
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label170;
            }

            var2 = 0;
            if (var3 == 0) {
               try {
                  this.nextIndex = 0;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label170;
               }
            }

            label158:
            try {
               var20 = var1.freeLocked(this);
               break label166;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label158;
            }
         }

         Throwable var19 = var10000;
         throw var19;
      }

      var3 = var20.length;

      while(var2 < var3) {
         Continuation var6 = var20[var2];
         ++var2;
         if (var6 != null) {
            Result.Companion var5 = Result.Companion;
            var6.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      if (var4 != null) {
         var4.increment(-1);
      }

   }

   protected final int getNCollectors() {
      return this.nCollectors;
   }

   protected final S[] getSlots() {
      return this.slots;
   }

   public final StateFlow<Integer> getSubscriptionCount() {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         SubscriptionCountStateFlow var2;
         try {
            var2 = this._subscriptionCount;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label75;
         }

         SubscriptionCountStateFlow var1 = var2;
         if (var2 != null) {
            return (StateFlow)var1;
         }

         label66:
         try {
            var1 = new SubscriptionCountStateFlow(this.getNCollectors());
            this._subscriptionCount = var1;
            return (StateFlow)var1;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label66;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }
}
