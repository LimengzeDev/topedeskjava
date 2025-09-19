package kotlinx.coroutines.channels;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;

@Metadata(
   d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000BB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u00172\u0006\u0010\r\u001a\u00028\u00002\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0012H\u0014¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u0004\u0018\u00010\u00172\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+R\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00105\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u00106R\u0014\u00108\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b8\u00106R\u0014\u00109\u001a\u00020\u00128DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b9\u00106R\u0014\u0010:\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00106R\u0014\u0010;\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00106R\u0018\u0010>\u001a\u00060<j\u0002`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@¨\u0006A"},
   d2 = {"Lkotlinx/coroutines/channels/ArrayChannel;", "E", "", "capacity", "Lkotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "currentSize", "element", "enqueueElement", "(ILjava/lang/Object;)V", "Lkotlinx/coroutines/channels/Receive;", "receive", "", "enqueueReceiveInternal", "(Lkotlinx/coroutines/channels/Receive;)Z", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "ensureCapacity", "(I)V", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "wasClosed", "onCancelIdempotent", "(Z)V", "pollInternal", "()Ljava/lang/Object;", "pollSelectInternal", "(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "updateBufferSize", "(I)Lkotlinx/coroutines/internal/Symbol;", "", "buffer", "[Ljava/lang/Object;", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferDebugString", "I", "head", "isBufferAlwaysEmpty", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "isClosedForReceive", "isEmpty", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/channels/BufferOverflow;", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/AbstractChannel;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class ArrayChannel<E> extends AbstractChannel<E> {
   private Object[] buffer;
   private final int capacity;
   private int head;
   private final ReentrantLock lock;
   private final BufferOverflow onBufferOverflow;
   private volatile int size;

   public ArrayChannel(int var1, BufferOverflow var2, Function1<? super E, Unit> var3) {
      super(var3);
      this.capacity = var1;
      this.onBufferOverflow = var2;
      boolean var4 = true;
      if (var1 < 1) {
         var4 = false;
      }

      if (var4) {
         this.lock = new ReentrantLock();
         Object[] var6 = new Object[Math.min(var1, 8)];
         ArraysKt.fill$default(var6, AbstractChannelKt.EMPTY, 0, 0, 6, (Object)null);
         this.buffer = var6;
         this.size = 0;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("ArrayChannel capacity must be at least 1, but ");
         var5.append(var1);
         var5.append(" was specified");
         throw new IllegalArgumentException(var5.toString().toString());
      }
   }

   private final void enqueueElement(int var1, E var2) {
      Object[] var4;
      if (var1 < this.capacity) {
         this.ensureCapacity(var1);
         var4 = this.buffer;
         var4[(this.head + var1) % var4.length] = var2;
      } else {
         if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean var3;
            if (this.onBufferOverflow == BufferOverflow.DROP_OLDEST) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               throw new AssertionError();
            }
         }

         var4 = this.buffer;
         int var5 = this.head;
         var4[var5 % var4.length] = null;
         var4[(var1 + var5) % var4.length] = var2;
         this.head = (var5 + 1) % var4.length;
      }

   }

   private final void ensureCapacity(int var1) {
      Object[] var4 = this.buffer;
      if (var1 >= var4.length) {
         int var3 = Math.min(var4.length * 2, this.capacity);
         var4 = new Object[var3];

         for(int var2 = 0; var2 < var1; ++var2) {
            Object[] var5 = this.buffer;
            var4[var2] = var5[(this.head + var2) % var5.length];
         }

         ArraysKt.fill(var4, AbstractChannelKt.EMPTY, var1, var3);
         this.buffer = var4;
         this.head = 0;
      }

   }

   private final Symbol updateBufferSize(int var1) {
      int var2 = this.capacity;
      Symbol var3 = null;
      if (var1 < var2) {
         this.size = var1 + 1;
         return null;
      } else {
         BufferOverflow var4 = this.onBufferOverflow;
         var1 = ArrayChannel.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  throw new NoWhenBranchMatchedException();
               }
            } else {
               var3 = AbstractChannelKt.OFFER_SUCCESS;
            }
         } else {
            var3 = AbstractChannelKt.OFFER_FAILED;
         }

         return var3;
      }
   }

   protected boolean enqueueReceiveInternal(Receive<? super E> var1) {
      Lock var3 = (Lock)this.lock;
      var3.lock();

      boolean var2;
      try {
         var2 = super.enqueueReceiveInternal(var1);
      } finally {
         var3.unlock();
      }

      return var2;
   }

   protected Object enqueueSend(Send var1) {
      Lock var2 = (Lock)this.lock;
      var2.lock();

      Object var5;
      try {
         var5 = super.enqueueSend(var1);
      } finally {
         var2.unlock();
      }

      return var5;
   }

   protected String getBufferDebugString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("(buffer:capacity=");
      var1.append(this.capacity);
      var1.append(",size=");
      var1.append(this.size);
      var1.append(')');
      return var1.toString();
   }

   protected final boolean isBufferAlwaysEmpty() {
      return false;
   }

   protected final boolean isBufferAlwaysFull() {
      return false;
   }

   protected final boolean isBufferEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected final boolean isBufferFull() {
      boolean var1;
      if (this.size == this.capacity && this.onBufferOverflow == BufferOverflow.SUSPEND) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isClosedForReceive() {
      Lock var2 = (Lock)this.lock;
      var2.lock();

      boolean var1;
      try {
         var1 = super.isClosedForReceive();
      } finally {
         var2.unlock();
      }

      return var1;
   }

   public boolean isEmpty() {
      Lock var2 = (Lock)this.lock;
      var2.lock();

      boolean var1;
      try {
         var1 = this.isEmptyImpl();
      } finally {
         var2.unlock();
      }

      return var1;
   }

   protected Object offerInternal(E var1) {
      Lock var4 = (Lock)this.lock;
      var4.lock();

      Throwable var10000;
      label990: {
         int var3;
         Closed var5;
         boolean var10001;
         try {
            var3 = this.size;
            var5 = this.getClosedForSend();
         } catch (Throwable var95) {
            var10000 = var95;
            var10001 = false;
            break label990;
         }

         if (var5 == null) {
            Symbol var100;
            try {
               var100 = this.updateBufferSize(var3);
            } catch (Throwable var94) {
               var10000 = var94;
               var10001 = false;
               break label990;
            }

            if (var100 != null) {
               var4.unlock();
               return var100;
            }

            ReceiveOrClosed var101;
            label995: {
               if (var3 == 0) {
                  while(true) {
                     try {
                        var101 = this.takeFirstReceiveOrPeekClosed();
                     } catch (Throwable var92) {
                        var10000 = var92;
                        var10001 = false;
                        break label990;
                     }

                     if (var101 == null) {
                        break;
                     }

                     try {
                        if (var101 instanceof Closed) {
                           this.size = var3;
                           break label995;
                        }
                     } catch (Throwable var96) {
                        var10000 = var96;
                        var10001 = false;
                        break label990;
                     }

                     Symbol var6;
                     try {
                        var6 = var101.tryResumeReceive(var1, (LockFreeLinkedListNode.PrepareOp)null);
                     } catch (Throwable var93) {
                        var10000 = var93;
                        var10001 = false;
                        break label990;
                     }

                     if (var6 != null) {
                        label952: {
                           boolean var2;
                           label951: {
                              label950: {
                                 try {
                                    if (!DebugKt.getASSERTIONS_ENABLED()) {
                                       break label952;
                                    }

                                    if (var6 == CancellableContinuationImplKt.RESUME_TOKEN) {
                                       break label950;
                                    }
                                 } catch (Throwable var90) {
                                    var10000 = var90;
                                    var10001 = false;
                                    break label990;
                                 }

                                 var2 = false;
                                 break label951;
                              }

                              var2 = true;
                           }

                           if (!var2) {
                              try {
                                 AssertionError var97 = new AssertionError();
                                 throw var97;
                              } catch (Throwable var88) {
                                 var10000 = var88;
                                 var10001 = false;
                                 break label990;
                              }
                           }
                        }

                        try {
                           this.size = var3;
                           Unit var102 = Unit.INSTANCE;
                        } catch (Throwable var89) {
                           var10000 = var89;
                           var10001 = false;
                           break label990;
                        }

                        var4.unlock();
                        var101.completeResumeReceive(var1);
                        return var101.getOfferResult();
                     }
                  }
               }

               Symbol var99;
               try {
                  this.enqueueElement(var3, var1);
                  var99 = AbstractChannelKt.OFFER_SUCCESS;
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label990;
               }

               var4.unlock();
               return var99;
            }

            var4.unlock();
            return var101;
         }

         var4.unlock();
         return var5;
      }

      Throwable var98 = var10000;
      var4.unlock();
      throw var98;
   }

   protected Object offerSelectInternal(E var1, SelectInstance<?> var2) {
      Lock var4 = (Lock)this.lock;
      var4.lock();

      label1345: {
         Throwable var10000;
         label1356: {
            int var3;
            Closed var5;
            boolean var10001;
            try {
               var3 = this.size;
               var5 = this.getClosedForSend();
            } catch (Throwable var135) {
               var10000 = var135;
               var10001 = false;
               break label1356;
            }

            if (var5 != null) {
               var4.unlock();
               return var5;
            }

            Symbol var144;
            try {
               var144 = this.updateBufferSize(var3);
            } catch (Throwable var134) {
               var10000 = var134;
               var10001 = false;
               break label1356;
            }

            if (var144 != null) {
               var4.unlock();
               return var144;
            }

            Object var145;
            label1357: {
               if (var3 == 0) {
                  while(true) {
                     AbstractSendChannel.TryOfferDesc var6;
                     try {
                        var6 = this.describeTryOffer(var1);
                        var145 = var2.performAtomicTrySelect((AtomicDesc)var6);
                     } catch (Throwable var133) {
                        var10000 = var133;
                        var10001 = false;
                        break label1356;
                     }

                     if (var145 == null) {
                        try {
                           this.size = var3;
                           var145 = var6.getResult();
                           Unit var142 = Unit.INSTANCE;
                        } catch (Throwable var128) {
                           var10000 = var128;
                           var10001 = false;
                           break label1356;
                        }

                        var4.unlock();
                        Intrinsics.checkNotNull(var145);
                        ReceiveOrClosed var143 = (ReceiveOrClosed)var145;
                        var143.completeResumeReceive(var1);
                        return var143.getOfferResult();
                     }

                     try {
                        if (var145 == AbstractChannelKt.OFFER_FAILED) {
                           break;
                        }
                     } catch (Throwable var138) {
                        var10000 = var138;
                        var10001 = false;
                        break label1356;
                     }

                     try {
                        if (var145 != AtomicKt.RETRY_ATOMIC) {
                           break label1357;
                        }
                     } catch (Throwable var137) {
                        var10000 = var137;
                        var10001 = false;
                        break label1356;
                     }
                  }
               }

               try {
                  if (!var2.trySelect()) {
                     this.size = var3;
                     var1 = SelectKt.getALREADY_SELECTED();
                     break label1345;
                  }
               } catch (Throwable var136) {
                  var10000 = var136;
                  var10001 = false;
                  break label1356;
               }

               Symbol var140;
               try {
                  this.enqueueElement(var3, var1);
                  var140 = AbstractChannelKt.OFFER_SUCCESS;
               } catch (Throwable var132) {
                  var10000 = var132;
                  var10001 = false;
                  break label1356;
               }

               var4.unlock();
               return var140;
            }

            label1355: {
               try {
                  if (var145 != SelectKt.getALREADY_SELECTED() && !(var145 instanceof Closed)) {
                     break label1355;
                  }
               } catch (Throwable var131) {
                  var10000 = var131;
                  var10001 = false;
                  break label1356;
               }

               try {
                  this.size = var3;
               } catch (Throwable var130) {
                  var10000 = var130;
                  var10001 = false;
                  break label1356;
               }

               var4.unlock();
               return var145;
            }

            label1291:
            try {
               IllegalStateException var139 = new IllegalStateException(Intrinsics.stringPlus("performAtomicTrySelect(describeTryOffer) returned ", var145).toString());
               throw var139;
            } catch (Throwable var129) {
               var10000 = var129;
               var10001 = false;
               break label1291;
            }
         }

         Throwable var141 = var10000;
         var4.unlock();
         throw var141;
      }

      var4.unlock();
      return var1;
   }

   protected void onCancelIdempotent(boolean var1) {
      Function1 var7 = this.onUndeliveredElement;
      Lock var6 = (Lock)this.lock;
      var6.lock();

      UndeliveredElementException var4;
      label337: {
         Throwable var10000;
         label341: {
            int var3;
            boolean var10001;
            try {
               var3 = this.size;
            } catch (Throwable var38) {
               var10000 = var38;
               var10001 = false;
               break label341;
            }

            var4 = null;

            UndeliveredElementException var5;
            for(int var2 = 0; var2 < var3; var4 = var5) {
               ++var2;

               Object var8;
               try {
                  var8 = this.buffer[this.head];
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label341;
               }

               var5 = var4;
               if (var7 != null) {
                  var5 = var4;

                  try {
                     if (var8 != AbstractChannelKt.EMPTY) {
                        var5 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(var7, var8, var4);
                     }
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label341;
                  }
               }

               try {
                  this.buffer[this.head] = AbstractChannelKt.EMPTY;
                  this.head = (this.head + 1) % this.buffer.length;
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label341;
               }
            }

            label317:
            try {
               this.size = 0;
               Unit var40 = Unit.INSTANCE;
               break label337;
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label317;
            }
         }

         Throwable var39 = var10000;
         var6.unlock();
         throw var39;
      }

      var6.unlock();
      super.onCancelIdempotent(var1);
      if (var4 != null) {
         throw var4;
      }
   }

   protected Object pollInternal() {
      Lock var9 = (Lock)this.lock;
      var9.lock();

      Throwable var10000;
      label1853: {
         int var4;
         boolean var10001;
         try {
            var4 = this.size;
         } catch (Throwable var220) {
            var10000 = var220;
            var10001 = false;
            break label1853;
         }

         if (var4 == 0) {
            label1857: {
               Closed var7;
               try {
                  var7 = this.getClosedForSend();
               } catch (Throwable var208) {
                  var10000 = var208;
                  var10001 = false;
                  break label1857;
               }

               Object var6 = var7;
               if (var7 == null) {
                  try {
                     var6 = AbstractChannelKt.POLL_FAILED;
                  } catch (Throwable var207) {
                     var10000 = var207;
                     var10001 = false;
                     break label1857;
                  }
               }

               var9.unlock();
               return var6;
            }
         } else {
            label1858: {
               int var1;
               Object[] var223;
               try {
                  var223 = this.buffer;
                  var1 = this.head;
               } catch (Throwable var219) {
                  var10000 = var219;
                  var10001 = false;
                  break label1858;
               }

               Object var10 = var223[var1];
               Send var222 = null;
               var223[var1] = null;

               int var5;
               Symbol var8;
               try {
                  this.size = var4 - 1;
                  var8 = AbstractChannelKt.POLL_FAILED;
                  var5 = this.capacity;
               } catch (Throwable var218) {
                  var10000 = var218;
                  var10001 = false;
                  break label1858;
               }

               boolean var3 = false;
               boolean var2 = false;
               Object var224 = var8;
               boolean var221 = var3;
               if (var4 == var5) {
                  var222 = null;

                  while(true) {
                     Send var226;
                     try {
                        var226 = this.takeFirstSendOrPeekClosed();
                     } catch (Throwable var213) {
                        var10000 = var213;
                        var10001 = false;
                        break label1858;
                     }

                     if (var226 == null) {
                        var224 = var8;
                        var221 = var3;
                        break;
                     }

                     Symbol var225;
                     try {
                        var225 = var226.tryResumeSend((LockFreeLinkedListNode.PrepareOp)null);
                     } catch (Throwable var215) {
                        var10000 = var215;
                        var10001 = false;
                        break label1858;
                     }

                     if (var225 != null) {
                        label1861: {
                           try {
                              if (!DebugKt.getASSERTIONS_ENABLED()) {
                                 break label1861;
                              }
                           } catch (Throwable var216) {
                              var10000 = var216;
                              var10001 = false;
                              break label1858;
                           }

                           var221 = var2;

                           label1828: {
                              try {
                                 if (var225 != CancellableContinuationImplKt.RESUME_TOKEN) {
                                    break label1828;
                                 }
                              } catch (Throwable var217) {
                                 var10000 = var217;
                                 var10001 = false;
                                 break label1858;
                              }

                              var221 = true;
                           }

                           if (!var221) {
                              try {
                                 AssertionError var228 = new AssertionError();
                                 throw var228;
                              } catch (Throwable var209) {
                                 var10000 = var209;
                                 var10001 = false;
                                 break label1858;
                              }
                           }
                        }

                        Object var227;
                        try {
                           var227 = var226.getPollResult();
                        } catch (Throwable var212) {
                           var10000 = var212;
                           var10001 = false;
                           break label1858;
                        }

                        var222 = var226;
                        var221 = true;
                        var224 = var227;
                        break;
                     }

                     try {
                        var226.undeliveredElement();
                     } catch (Throwable var214) {
                        var10000 = var214;
                        var10001 = false;
                        break label1858;
                     }

                     var222 = var226;
                  }
               }

               try {
                  if (var224 != AbstractChannelKt.POLL_FAILED && !(var224 instanceof Closed)) {
                     this.size = var4;
                     Object[] var229 = this.buffer;
                     var229[(this.head + var4) % var229.length] = var224;
                  }
               } catch (Throwable var211) {
                  var10000 = var211;
                  var10001 = false;
                  break label1858;
               }

               try {
                  this.head = (this.head + 1) % this.buffer.length;
                  Unit var231 = Unit.INSTANCE;
               } catch (Throwable var210) {
                  var10000 = var210;
                  var10001 = false;
                  break label1858;
               }

               var9.unlock();
               if (var221) {
                  Intrinsics.checkNotNull(var222);
                  var222.completeResumeSend();
               }

               return var10;
            }
         }
      }

      Throwable var230 = var10000;
      var9.unlock();
      throw var230;
   }

   protected Object pollSelectInternal(SelectInstance<?> var1) {
      Lock var7 = (Lock)this.lock;
      var7.lock();

      Object var254;
      label2186: {
         Object var257;
         label2185: {
            Throwable var10000;
            label2190: {
               int var3;
               boolean var10001;
               try {
                  var3 = this.size;
               } catch (Throwable var244) {
                  var10000 = var244;
                  var10001 = false;
                  break label2190;
               }

               if (var3 == 0) {
                  label2191: {
                     Closed var256;
                     try {
                        var256 = this.getClosedForSend();
                     } catch (Throwable var236) {
                        var10000 = var236;
                        var10001 = false;
                        break label2191;
                     }

                     var254 = var256;
                     if (var256 == null) {
                        try {
                           var254 = AbstractChannelKt.POLL_FAILED;
                        } catch (Throwable var235) {
                           var10000 = var235;
                           var10001 = false;
                           break label2191;
                        }
                     }

                     var7.unlock();
                     return var254;
                  }
               } else {
                  label2196: {
                     int var2;
                     Object[] var5;
                     try {
                        var5 = this.buffer;
                        var2 = this.head;
                     } catch (Throwable var243) {
                        var10000 = var243;
                        var10001 = false;
                        break label2196;
                     }

                     Object var8 = var5[var2];
                     Object var4 = null;
                     var5[var2] = null;

                     boolean var253;
                     label2179: {
                        label2178: {
                           Symbol var6;
                           label2192: {
                              try {
                                 this.size = var3 - 1;
                                 var6 = AbstractChannelKt.POLL_FAILED;
                                 if (var3 != this.capacity) {
                                    break label2192;
                                 }
                              } catch (Throwable var248) {
                                 var10000 = var248;
                                 var10001 = false;
                                 break label2196;
                              }

                              while(true) {
                                 AbstractChannel.TryPollDesc var9;
                                 try {
                                    var9 = this.describeTryPoll();
                                    var257 = var1.performAtomicTrySelect((AtomicDesc)var9);
                                 } catch (Throwable var242) {
                                    var10000 = var242;
                                    var10001 = false;
                                    break label2196;
                                 }

                                 if (var257 == null) {
                                    try {
                                       var4 = var9.getResult();
                                       Intrinsics.checkNotNull(var4);
                                       var257 = ((Send)var4).getPollResult();
                                       break;
                                    } catch (Throwable var241) {
                                       var10000 = var241;
                                       var10001 = false;
                                       break label2196;
                                    }
                                 }

                                 try {
                                    if (var257 == AbstractChannelKt.POLL_FAILED) {
                                       break label2192;
                                    }
                                 } catch (Throwable var247) {
                                    var10000 = var247;
                                    var10001 = false;
                                    break label2196;
                                 }

                                 try {
                                    if (var257 == AtomicKt.RETRY_ATOMIC) {
                                       continue;
                                    }
                                 } catch (Throwable var249) {
                                    var10000 = var249;
                                    var10001 = false;
                                    break label2196;
                                 }

                                 try {
                                    if (var257 == SelectKt.getALREADY_SELECTED()) {
                                       this.size = var3;
                                       this.buffer[this.head] = var8;
                                       break label2185;
                                    }
                                 } catch (Throwable var240) {
                                    var10000 = var240;
                                    var10001 = false;
                                    break label2196;
                                 }

                                 try {
                                    if (!(var257 instanceof Closed)) {
                                       break label2178;
                                    }
                                 } catch (Throwable var246) {
                                    var10000 = var246;
                                    var10001 = false;
                                    break label2196;
                                 }

                                 var4 = var257;
                                 break;
                              }

                              var253 = true;
                              break label2179;
                           }

                           var253 = false;
                           var257 = var6;
                           break label2179;
                        }

                        try {
                           IllegalStateException var250 = new IllegalStateException(Intrinsics.stringPlus("performAtomicTrySelect(describeTryOffer) returned ", var257).toString());
                           throw var250;
                        } catch (Throwable var237) {
                           var10000 = var237;
                           var10001 = false;
                           break label2196;
                        }
                     }

                     label2198: {
                        try {
                           if (var257 != AbstractChannelKt.POLL_FAILED && !(var257 instanceof Closed)) {
                              this.size = var3;
                              Object[] var251 = this.buffer;
                              var251[(this.head + var3) % var251.length] = var257;
                              break label2198;
                           }
                        } catch (Throwable var245) {
                           var10000 = var245;
                           var10001 = false;
                           break label2196;
                        }

                        try {
                           if (!var1.trySelect()) {
                              this.size = var3;
                              this.buffer[this.head] = var8;
                              var254 = SelectKt.getALREADY_SELECTED();
                              break label2186;
                           }
                        } catch (Throwable var239) {
                           var10000 = var239;
                           var10001 = false;
                           break label2196;
                        }
                     }

                     try {
                        this.head = (this.head + 1) % this.buffer.length;
                        Unit var252 = Unit.INSTANCE;
                     } catch (Throwable var238) {
                        var10000 = var238;
                        var10001 = false;
                        break label2196;
                     }

                     var7.unlock();
                     if (var253) {
                        Intrinsics.checkNotNull(var4);
                        ((Send)var4).completeResumeSend();
                     }

                     return var8;
                  }
               }
            }

            Throwable var255 = var10000;
            var7.unlock();
            throw var255;
         }

         var7.unlock();
         return var257;
      }

      var7.unlock();
      return var254;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[BufferOverflow.values().length];
         var0[BufferOverflow.SUSPEND.ordinal()] = 1;
         var0[BufferOverflow.DROP_LATEST.ordinal()] = 2;
         var0[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
