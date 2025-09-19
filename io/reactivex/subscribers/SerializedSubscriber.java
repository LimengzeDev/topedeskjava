package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class SerializedSubscriber<T> implements FlowableSubscriber<T>, Subscription {
   static final int QUEUE_LINK_SIZE = 4;
   final boolean delayError;
   volatile boolean done;
   final Subscriber<? super T> downstream;
   boolean emitting;
   AppendOnlyLinkedArrayList<Object> queue;
   Subscription upstream;

   public SerializedSubscriber(Subscriber<? super T> var1) {
      this(var1, false);
   }

   public SerializedSubscriber(Subscriber<? super T> var1, boolean var2) {
      this.downstream = var1;
      this.delayError = var2;
   }

   public void cancel() {
      this.upstream.cancel();
   }

   void emitLoop() {
      while(true) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label196: {
            AppendOnlyLinkedArrayList var1;
            try {
               var1 = this.queue;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label196;
            }

            if (var1 == null) {
               label189:
               try {
                  this.emitting = false;
                  return;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label189;
               }
            } else {
               label201: {
                  try {
                     this.queue = null;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label201;
                  }

                  if (!var1.accept(this.downstream)) {
                     continue;
                  }

                  return;
               }
            }
         }

         while(true) {
            Throwable var22 = var10000;

            try {
               throw var22;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void onComplete() {
      if (!this.done) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label412: {
            try {
               if (this.done) {
                  return;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label412;
            }

            AppendOnlyLinkedArrayList var2;
            label413: {
               try {
                  if (this.emitting) {
                     var2 = this.queue;
                     break label413;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label412;
               }

               try {
                  this.done = true;
                  this.emitting = true;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label412;
               }

               this.downstream.onComplete();
               return;
            }

            AppendOnlyLinkedArrayList var1 = var2;
            if (var2 == null) {
               try {
                  var1 = new AppendOnlyLinkedArrayList(4);
                  this.queue = var1;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label412;
               }
            }

            label388:
            try {
               var1.add(NotificationLite.complete());
               return;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label388;
            }
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void onError(Throwable var1) {
      if (this.done) {
         RxJavaPlugins.onError(var1);
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label887: {
            boolean var3;
            try {
               var3 = this.done;
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label887;
            }

            AppendOnlyLinkedArrayList var5;
            label892: {
               boolean var2 = true;
               if (!var3) {
                  try {
                     if (this.emitting) {
                        this.done = true;
                        var5 = this.queue;
                        break label892;
                     }
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break label887;
                  }

                  try {
                     this.done = true;
                     this.emitting = true;
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label887;
                  }

                  var2 = false;
               }

               try {
                  ;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label887;
               }

               if (var2) {
                  RxJavaPlugins.onError(var1);
                  return;
               }

               this.downstream.onError(var1);
               return;
            }

            AppendOnlyLinkedArrayList var4 = var5;
            if (var5 == null) {
               try {
                  var4 = new AppendOnlyLinkedArrayList(4);
                  this.queue = var4;
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label887;
               }
            }

            label893: {
               Object var96;
               try {
                  var96 = NotificationLite.error(var1);
                  if (this.delayError) {
                     var4.add(var96);
                     break label893;
                  }
               } catch (Throwable var90) {
                  var10000 = var90;
                  var10001 = false;
                  break label887;
               }

               try {
                  var4.setFirst(var96);
               } catch (Throwable var89) {
                  var10000 = var89;
                  var10001 = false;
                  break label887;
               }
            }

            label846:
            try {
               return;
            } catch (Throwable var88) {
               var10000 = var88;
               var10001 = false;
               break label846;
            }
         }

         while(true) {
            var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var87) {
               var10000 = var87;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void onNext(T var1) {
      if (!this.done) {
         if (var1 == null) {
            this.upstream.cancel();
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
         } else {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label441: {
               try {
                  if (this.done) {
                     return;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label441;
               }

               AppendOnlyLinkedArrayList var3;
               label442: {
                  try {
                     if (this.emitting) {
                        var3 = this.queue;
                        break label442;
                     }
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label441;
                  }

                  try {
                     this.emitting = true;
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label441;
                  }

                  this.downstream.onNext(var1);
                  this.emitLoop();
                  return;
               }

               AppendOnlyLinkedArrayList var2 = var3;
               if (var3 == null) {
                  try {
                     var2 = new AppendOnlyLinkedArrayList(4);
                     this.queue = var2;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label441;
                  }
               }

               label416:
               try {
                  var2.add(NotificationLite.next(var1));
                  return;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label416;
               }
            }

            while(true) {
               Throwable var46 = var10000;

               try {
                  throw var46;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  continue;
               }
            }
         }
      }
   }

   public void onSubscribe(Subscription var1) {
      if (SubscriptionHelper.validate(this.upstream, var1)) {
         this.upstream = var1;
         this.downstream.onSubscribe(this);
      }

   }

   public void request(long var1) {
      this.upstream.request(var1);
   }
}
