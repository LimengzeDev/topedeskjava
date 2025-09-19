package kotlinx.coroutines.channels;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.ConcurrentKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;

@Metadata(
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000L2\b\u0012\u0004\u0012\u00028\u00000M:\u0001JB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\r2\u000e\u0010\u0007\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0016¢\u0006\u0004\b\t\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u00002\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J4\u0010'\u001a\u00020\r2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$H\u0082\u0010¢\u0006\u0004\b'\u0010(R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0018\u00102\u001a\u000600j\u0002`18\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u00106R$\u0010;\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b>\u0010=R$\u0010A\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b?\u00106\"\u0004\b@\u0010\u0005R6\u0010D\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$0Bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$`C8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bD\u0010E\u0012\u0004\bF\u0010\u0011R$\u0010I\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010:¨\u0006K"},
   d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "E", "", "capacity", "<init>", "(I)V", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "(Ljava/util/concurrent/CancellationException;)V", "cancelInternal", "checkSubOffers", "()V", "close", "", "computeMinHead", "()J", "index", "elementAt", "(J)Ljava/lang/Object;", "element", "", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "addSub", "removeSub", "updateHead", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;)V", "", "buffer", "[Ljava/lang/Object;", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferDebugString", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "I", "getCapacity", "()I", "value", "getHead", "setHead", "(J)V", "head", "isBufferAlwaysFull", "()Z", "isBufferFull", "getSize", "setSize", "size", "", "Lkotlinx/coroutines/internal/SubscribersList;", "subscribers", "Ljava/util/List;", "getSubscribers$annotations", "getTail", "setTail", "tail", "Subscriber", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ArrayBroadcastChannel<E> extends AbstractSendChannel<E> implements BroadcastChannel<E> {
   private volatile long _head;
   private volatile int _size;
   private volatile long _tail;
   private final Object[] buffer;
   private final ReentrantLock bufferLock;
   private final int capacity;
   private final List<Subscriber<E>> subscribers;

   public ArrayBroadcastChannel(int var1) {
      super((Function1)null);
      this.capacity = var1;
      boolean var2 = true;
      if (var1 < 1) {
         var2 = false;
      }

      if (var2) {
         this.bufferLock = new ReentrantLock();
         this.buffer = new Object[var1];
         this._head = 0L;
         this._tail = 0L;
         this._size = 0;
         this.subscribers = ConcurrentKt.subscriberList();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("ArrayBroadcastChannel capacity must be at least 1, but ");
         var3.append(this.getCapacity());
         var3.append(" was specified");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   private final boolean cancelInternal(Throwable var1) {
      boolean var2 = this.close(var1);
      Iterator var3 = this.subscribers.iterator();

      while(var3.hasNext()) {
         ((Subscriber)var3.next()).cancelInternal$kotlinx_coroutines_core(var1);
      }

      return var2;
   }

   private final void checkSubOffers() {
      Iterator var3 = this.subscribers.iterator();
      boolean var2 = false;

      boolean var1;
      for(var1 = false; var3.hasNext(); var1 = true) {
         if (((Subscriber)var3.next()).checkOffer()) {
            var2 = true;
         }
      }

      if (var2 || !var1) {
         updateHead$default(this, (Subscriber)null, (Subscriber)null, 3, (Object)null);
      }

   }

   private final long computeMinHead() {
      Iterator var3 = this.subscribers.iterator();

      long var1;
      for(var1 = Long.MAX_VALUE; var3.hasNext(); var1 = RangesKt.coerceAtMost(var1, ((Subscriber)var3.next()).getSubHead())) {
      }

      return var1;
   }

   private final E elementAt(long var1) {
      return this.buffer[(int)(var1 % (long)this.capacity)];
   }

   private final long getHead() {
      return this._head;
   }

   private final int getSize() {
      return this._size;
   }

   // $FF: synthetic method
   private static void getSubscribers$annotations() {
   }

   private final long getTail() {
      return this._tail;
   }

   private final void setHead(long var1) {
      this._head = var1;
   }

   private final void setSize(int var1) {
      this._size = var1;
   }

   private final void setTail(long var1) {
      this._tail = var1;
   }

   private final void updateHead(Subscriber<E> var1, Subscriber<E> var2) {
      Lock var16;
      Throwable var10000;
      label1947:
      while(true) {
         var16 = (Lock)this.bufferLock;
         var16.lock();
         boolean var10001;
         if (var1 != null) {
            boolean var15;
            try {
               var1.setSubHead(this.getTail());
               var15 = this.subscribers.isEmpty();
               this.subscribers.add(var1);
            } catch (Throwable var225) {
               var10000 = var225;
               var10001 = false;
               break;
            }

            if (!var15) {
               var16.unlock();
               return;
            }
         }

         long var7;
         long var9;
         if (var2 != null) {
            try {
               this.subscribers.remove(var2);
               var7 = this.getHead();
               var9 = var2.getSubHead();
            } catch (Throwable var224) {
               var10000 = var224;
               var10001 = false;
               break;
            }

            if (var7 != var9) {
               var16.unlock();
               return;
            }
         }

         long var11;
         long var13;
         try {
            var9 = this.computeMinHead();
            var11 = this.getTail();
            var7 = this.getHead();
            var13 = RangesKt.coerceAtMost(var9, var11);
         } catch (Throwable var223) {
            var10000 = var223;
            var10001 = false;
            break;
         }

         if (var13 <= var7) {
            var16.unlock();
            return;
         }

         int var3;
         try {
            var3 = this.getSize();
         } catch (Throwable var222) {
            var10000 = var222;
            var10001 = false;
            break;
         }

         label1945:
         while(var7 < var13) {
            int var4;
            try {
               this.buffer[(int)(var7 % (long)this.getCapacity())] = null;
               var4 = this.getCapacity();
            } catch (Throwable var221) {
               var10000 = var221;
               var10001 = false;
               break label1947;
            }

            boolean var5 = false;
            boolean var233;
            if (var3 >= var4) {
               var233 = true;
            } else {
               var233 = false;
            }

            var9 = var7 + 1L;

            try {
               this.setHead(var9);
            } catch (Throwable var220) {
               var10000 = var220;
               var10001 = false;
               break label1947;
            }

            int var6 = var3 - 1;

            try {
               this.setSize(var6);
            } catch (Throwable var219) {
               var10000 = var219;
               var10001 = false;
               break label1947;
            }

            var7 = var9;
            var3 = var6;
            if (var233) {
               Send var227;
               Symbol var230;
               do {
                  try {
                     var227 = this.takeFirstSendOrPeekClosed();
                  } catch (Throwable var217) {
                     var10000 = var217;
                     var10001 = false;
                     break label1947;
                  }

                  if (var227 == null) {
                     var7 = var9;
                     var3 = var6;
                     continue label1945;
                  }

                  label1939: {
                     try {
                        if (!(var227 instanceof Closed)) {
                           break label1939;
                        }
                     } catch (Throwable var226) {
                        var10000 = var226;
                        var10001 = false;
                        break label1947;
                     }

                     var7 = var9;
                     var3 = var6;
                     continue label1945;
                  }

                  try {
                     var230 = var227.tryResumeSend((LockFreeLinkedListNode.PrepareOp)null);
                  } catch (Throwable var218) {
                     var10000 = var218;
                     var10001 = false;
                     break label1947;
                  }
               } while(var230 == null);

               label1954: {
                  try {
                     if (!DebugKt.getASSERTIONS_ENABLED()) {
                        break label1954;
                     }
                  } catch (Throwable var216) {
                     var10000 = var216;
                     var10001 = false;
                     break label1947;
                  }

                  boolean var232 = var5;

                  label1896: {
                     try {
                        if (var230 != CancellableContinuationImplKt.RESUME_TOKEN) {
                           break label1896;
                        }
                     } catch (Throwable var215) {
                        var10000 = var215;
                        var10001 = false;
                        break label1947;
                     }

                     var232 = true;
                  }

                  if (!var232) {
                     try {
                        AssertionError var228 = new AssertionError();
                        throw var228;
                     } catch (Throwable var213) {
                        var10000 = var213;
                        var10001 = false;
                        break label1947;
                     }
                  }
               }

               try {
                  this.buffer[(int)(var11 % (long)this.getCapacity())] = var227.getPollResult();
                  this.setSize(var6 + 1);
                  this.setTail(var11 + 1L);
                  Unit var231 = Unit.INSTANCE;
               } catch (Throwable var214) {
                  var10000 = var214;
                  var10001 = false;
                  break label1947;
               }

               var16.unlock();
               var227.completeResumeSend();
               this.checkSubOffers();
               var1 = null;
               var2 = null;
               continue label1947;
            }
         }

         var16.unlock();
         return;
      }

      Throwable var229 = var10000;
      var16.unlock();
      throw var229;
   }

   // $FF: synthetic method
   static void updateHead$default(ArrayBroadcastChannel var0, Subscriber var1, Subscriber var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.updateHead(var1, var2);
   }

   public void cancel(CancellationException var1) {
      this.cancelInternal((Throwable)var1);
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
   )
   public boolean cancel(Throwable var1) {
      return this.cancelInternal(var1);
   }

   public boolean close(Throwable var1) {
      if (!super.close(var1)) {
         return false;
      } else {
         this.checkSubOffers();
         return true;
      }
   }

   protected String getBufferDebugString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("(buffer:capacity=");
      var1.append(this.buffer.length);
      var1.append(",size=");
      var1.append(this.getSize());
      var1.append(')');
      return var1.toString();
   }

   public final int getCapacity() {
      return this.capacity;
   }

   protected boolean isBufferAlwaysFull() {
      return false;
   }

   protected boolean isBufferFull() {
      boolean var1;
      if (this.getSize() >= this.capacity) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected Object offerInternal(E var1) {
      Lock var5 = (Lock)this.bufferLock;
      var5.lock();

      Symbol var21;
      label148: {
         Throwable var10000;
         label152: {
            Closed var6;
            boolean var10001;
            try {
               var6 = this.getClosedForSend();
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label152;
            }

            if (var6 != null) {
               var5.unlock();
               return var6;
            }

            int var2;
            try {
               var2 = this.getSize();
               if (var2 >= this.getCapacity()) {
                  var21 = AbstractChannelKt.OFFER_FAILED;
                  break label148;
               }
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label152;
            }

            try {
               long var3 = this.getTail();
               this.buffer[(int)(var3 % (long)this.getCapacity())] = var1;
               this.setSize(var2 + 1);
               this.setTail(var3 + 1L);
               Unit var20 = Unit.INSTANCE;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label152;
            }

            var5.unlock();
            this.checkSubOffers();
            return AbstractChannelKt.OFFER_SUCCESS;
         }

         Throwable var19 = var10000;
         var5.unlock();
         throw var19;
      }

      var5.unlock();
      return var21;
   }

   protected Object offerSelectInternal(E var1, SelectInstance<?> var2) {
      Lock var6 = (Lock)this.bufferLock;
      var6.lock();

      Throwable var10000;
      label251: {
         Closed var7;
         boolean var10001;
         try {
            var7 = this.getClosedForSend();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label251;
         }

         if (var7 != null) {
            var6.unlock();
            return var7;
         }

         Symbol var30;
         label252: {
            int var3;
            try {
               var3 = this.getSize();
               if (var3 >= this.getCapacity()) {
                  var30 = AbstractChannelKt.OFFER_FAILED;
                  break label252;
               }
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label251;
            }

            label237: {
               try {
                  if (var2.trySelect()) {
                     break label237;
                  }

                  var1 = SelectKt.getALREADY_SELECTED();
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label251;
               }

               var6.unlock();
               return var1;
            }

            try {
               long var4 = this.getTail();
               this.buffer[(int)(var4 % (long)this.getCapacity())] = var1;
               this.setSize(var3 + 1);
               this.setTail(var4 + 1L);
               Unit var29 = Unit.INSTANCE;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label251;
            }

            var6.unlock();
            this.checkSubOffers();
            return AbstractChannelKt.OFFER_SUCCESS;
         }

         var6.unlock();
         return var30;
      }

      Throwable var28 = var10000;
      var6.unlock();
      throw var28;
   }

   public ReceiveChannel<E> openSubscription() {
      Subscriber var1 = new Subscriber(this);
      updateHead$default(this, var1, (Subscriber)null, 2, (Object)null);
      return (ReceiveChannel)var1;
   }

   @Metadata(
      d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010'2\b\u0012\u0004\u0012\u00028\u00010(B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\bR\u0014\u0010\u0018\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\bR\u0014\u0010\u001a\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\bR$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u00060\"j\u0002`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"},
      d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "E", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "broadcastChannel", "<init>", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;)V", "", "checkOffer", "()Z", "", "cause", "close", "(Ljava/lang/Throwable;)Z", "needsToCheckOfferWithoutLock", "", "peekUnderLock", "()Ljava/lang/Object;", "pollInternal", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "pollSelectInternal", "(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "isBufferAlwaysEmpty", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "", "value", "getSubHead", "()J", "setSubHead", "(J)V", "subHead", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "subLock", "Ljava/util/concurrent/locks/ReentrantLock;", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/AbstractChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class Subscriber<E> extends AbstractChannel<E> implements ReceiveChannel<E> {
      private volatile long _subHead;
      private final ArrayBroadcastChannel<E> broadcastChannel;
      private final ReentrantLock subLock;

      public Subscriber(ArrayBroadcastChannel<E> var1) {
         super((Function1)null);
         this.broadcastChannel = var1;
         this.subLock = new ReentrantLock();
         this._subHead = 0L;
      }

      private final boolean needsToCheckOfferWithoutLock() {
         if (this.getClosedForReceive() != null) {
            return false;
         } else {
            return !this.isBufferEmpty() || this.broadcastChannel.getClosedForReceive() != null;
         }
      }

      private final Object peekUnderLock() {
         long var1 = this.getSubHead();
         Closed var4 = this.broadcastChannel.getClosedForReceive();
         Closed var3;
         Object var5;
         if (var1 >= this.broadcastChannel.getTail()) {
            var3 = var4;
            if (var4 == null) {
               var3 = this.getClosedForReceive();
            }

            var5 = var3;
            if (var3 == null) {
               var5 = AbstractChannelKt.POLL_FAILED;
            }

            return var5;
         } else {
            var5 = this.broadcastChannel.elementAt(var1);
            var3 = this.getClosedForReceive();
            return var3 != null ? var3 : var5;
         }
      }

      public final boolean checkOffer() {
         boolean var2 = false;

         Closed var4;
         while(true) {
            boolean var3 = this.needsToCheckOfferWithoutLock();
            Symbol var6 = null;
            Symbol var5 = null;
            var4 = var6;
            if (!var3) {
               break;
            }

            if (!this.subLock.tryLock()) {
               var4 = var6;
               break;
            }

            label934: {
               Throwable var10000;
               label944: {
                  Object var79;
                  boolean var10001;
                  try {
                     var79 = this.peekUnderLock();
                     var6 = AbstractChannelKt.POLL_FAILED;
                  } catch (Throwable var76) {
                     var10000 = var76;
                     var10001 = false;
                     break label944;
                  }

                  if (var79 == var6) {
                     break label934;
                  }

                  label945: {
                     try {
                        if (var79 instanceof Closed) {
                           var4 = (Closed)var79;
                           break label945;
                        }
                     } catch (Throwable var78) {
                        var10000 = var78;
                        var10001 = false;
                        break label944;
                     }

                     ReceiveOrClosed var82;
                     try {
                        var82 = this.takeFirstReceiveOrPeekClosed();
                     } catch (Throwable var75) {
                        var10000 = var75;
                        var10001 = false;
                        break label944;
                     }

                     if (var82 == null) {
                        var4 = var5;
                     } else {
                        label946: {
                           label924: {
                              try {
                                 if (!(var82 instanceof Closed)) {
                                    break label924;
                                 }
                              } catch (Throwable var77) {
                                 var10000 = var77;
                                 var10001 = false;
                                 break label944;
                              }

                              var4 = var5;
                              break label946;
                           }

                           try {
                              var5 = var82.tryResumeReceive(var79, (LockFreeLinkedListNode.PrepareOp)null);
                           } catch (Throwable var74) {
                              var10000 = var74;
                              var10001 = false;
                              break label944;
                           }

                           if (var5 == null) {
                              break label934;
                           }

                           label900: {
                              boolean var1;
                              label899: {
                                 label898: {
                                    try {
                                       if (!DebugKt.getASSERTIONS_ENABLED()) {
                                          break label900;
                                       }

                                       if (var5 == CancellableContinuationImplKt.RESUME_TOKEN) {
                                          break label898;
                                       }
                                    } catch (Throwable var73) {
                                       var10000 = var73;
                                       var10001 = false;
                                       break label944;
                                    }

                                    var1 = false;
                                    break label899;
                                 }

                                 var1 = true;
                              }

                              if (!var1) {
                                 try {
                                    AssertionError var80 = new AssertionError();
                                    throw var80;
                                 } catch (Throwable var71) {
                                    var10000 = var71;
                                    var10001 = false;
                                    break label944;
                                 }
                              }
                           }

                           try {
                              this.setSubHead(this.getSubHead() + 1L);
                           } catch (Throwable var72) {
                              var10000 = var72;
                              var10001 = false;
                              break label944;
                           }

                           this.subLock.unlock();
                           var82.completeResumeReceive(var79);
                           var2 = true;
                           continue;
                        }
                     }
                  }

                  this.subLock.unlock();
                  break;
               }

               Throwable var81 = var10000;
               this.subLock.unlock();
               throw var81;
            }

            this.subLock.unlock();
         }

         if (var4 != null) {
            this.close(var4.closeCause);
         }

         return var2;
      }

      public boolean close(Throwable var1) {
         boolean var2 = super.close(var1);
         if (var2) {
            ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, (Subscriber)null, this, 1, (Object)null);
            Lock var6 = (Lock)this.subLock;
            var6.lock();

            try {
               this.setSubHead(this.broadcastChannel.getTail());
               Unit var3 = Unit.INSTANCE;
            } finally {
               var6.unlock();
            }
         }

         return var2;
      }

      public final long getSubHead() {
         return this._subHead;
      }

      protected boolean isBufferAlwaysEmpty() {
         return false;
      }

      protected boolean isBufferAlwaysFull() {
         throw new IllegalStateException("Should not be used".toString());
      }

      protected boolean isBufferEmpty() {
         boolean var1;
         if (this.getSubHead() >= this.broadcastChannel.getTail()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected boolean isBufferFull() {
         throw new IllegalStateException("Should not be used".toString());
      }

      protected Object pollInternal() {
         Lock var4 = (Lock)this.subLock;
         var4.lock();

         boolean var1;
         boolean var2;
         Object var5;
         label210: {
            label209: {
               Throwable var10000;
               label214: {
                  boolean var3;
                  boolean var10001;
                  try {
                     var5 = this.peekUnderLock();
                     var3 = var5 instanceof Closed;
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label214;
                  }

                  var2 = true;
                  if (var3) {
                     break label209;
                  }

                  try {
                     if (var5 == AbstractChannelKt.POLL_FAILED) {
                        break label209;
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label214;
                  }

                  try {
                     this.setSubHead(this.getSubHead() + 1L);
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label214;
                  }

                  var1 = true;
                  break label210;
               }

               Throwable var19 = var10000;
               var4.unlock();
               throw var19;
            }

            var1 = false;
         }

         var4.unlock();
         Closed var18;
         if (var5 instanceof Closed) {
            var18 = (Closed)var5;
         } else {
            var18 = null;
         }

         if (var18 != null) {
            this.close(var18.closeCause);
         }

         if (this.checkOffer()) {
            var1 = var2;
         }

         if (var1) {
            ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, (Subscriber)null, (Subscriber)null, 3, (Object)null);
         }

         return var5;
      }

      protected Object pollSelectInternal(SelectInstance<?> var1) {
         Lock var6 = (Lock)this.subLock;
         var6.lock();

         boolean var2;
         boolean var3;
         Object var28;
         label308: {
            Object var5;
            label307: {
               Throwable var10000;
               label312: {
                  boolean var4;
                  boolean var10001;
                  try {
                     var5 = this.peekUnderLock();
                     var4 = var5 instanceof Closed;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label312;
                  }

                  var3 = true;
                  var2 = false;
                  if (var4) {
                     var28 = var5;
                     break label308;
                  }

                  try {
                     if (var5 == AbstractChannelKt.POLL_FAILED) {
                        break label307;
                     }
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label312;
                  }

                  try {
                     if (!var1.trySelect()) {
                        var28 = SelectKt.getALREADY_SELECTED();
                        break label308;
                     }
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label312;
                  }

                  try {
                     this.setSubHead(this.getSubHead() + 1L);
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label312;
                  }

                  var2 = true;
                  var28 = var5;
                  break label308;
               }

               Throwable var27 = var10000;
               var6.unlock();
               throw var27;
            }

            var28 = var5;
         }

         var6.unlock();
         Closed var29;
         if (var28 instanceof Closed) {
            var29 = (Closed)var28;
         } else {
            var29 = null;
         }

         if (var29 != null) {
            this.close(var29.closeCause);
         }

         if (this.checkOffer()) {
            var2 = var3;
         }

         if (var2) {
            ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, (Subscriber)null, (Subscriber)null, 3, (Object)null);
         }

         return var28;
      }

      public final void setSubHead(long var1) {
         this._subHead = var1;
      }
   }
}
