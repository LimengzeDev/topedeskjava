package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

final class SerializedSubject<T> extends Subject<T> implements AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {
   final Subject<T> actual;
   volatile boolean done;
   boolean emitting;
   AppendOnlyLinkedArrayList<Object> queue;

   SerializedSubject(Subject<T> var1) {
      this.actual = var1;
   }

   void emitLoop() {
      while(true) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label177: {
            AppendOnlyLinkedArrayList var1;
            try {
               var1 = this.queue;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label177;
            }

            if (var1 == null) {
               label170:
               try {
                  this.emitting = false;
                  return;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label170;
               }
            } else {
               label173: {
                  try {
                     this.queue = null;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label173;
                  }

                  var1.forEachWhile(this);
                  continue;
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

   public Throwable getThrowable() {
      return this.actual.getThrowable();
   }

   public boolean hasComplete() {
      return this.actual.hasComplete();
   }

   public boolean hasObservers() {
      return this.actual.hasObservers();
   }

   public boolean hasThrowable() {
      return this.actual.hasThrowable();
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
                  this.done = true;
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
                  this.emitting = true;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label412;
               }

               this.actual.onComplete();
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
         label583: {
            boolean var3;
            try {
               var3 = this.done;
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break label583;
            }

            AppendOnlyLinkedArrayList var5;
            label588: {
               boolean var2 = true;
               if (!var3) {
                  try {
                     this.done = true;
                     if (this.emitting) {
                        var5 = this.queue;
                        break label588;
                     }
                  } catch (Throwable var60) {
                     var10000 = var60;
                     var10001 = false;
                     break label583;
                  }

                  try {
                     this.emitting = true;
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label583;
                  }

                  var2 = false;
               }

               try {
                  ;
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label583;
               }

               if (var2) {
                  RxJavaPlugins.onError(var1);
                  return;
               }

               this.actual.onError(var1);
               return;
            }

            AppendOnlyLinkedArrayList var4 = var5;
            if (var5 == null) {
               try {
                  var4 = new AppendOnlyLinkedArrayList(4);
                  this.queue = var4;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label583;
               }
            }

            label552:
            try {
               var4.setFirst(NotificationLite.error(var1));
               return;
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label552;
            }
         }

         while(true) {
            var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void onNext(T var1) {
      if (!this.done) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label412: {
            try {
               if (this.done) {
                  return;
               }
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label412;
            }

            AppendOnlyLinkedArrayList var3;
            label413: {
               try {
                  if (this.emitting) {
                     var3 = this.queue;
                     break label413;
                  }
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label412;
               }

               try {
                  this.emitting = true;
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label412;
               }

               this.actual.onNext(var1);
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
                  break label412;
               }
            }

            label388:
            try {
               var2.add(NotificationLite.next(var1));
               return;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label388;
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

   public void onSubscribe(Disposable var1) {
      boolean var4 = this.done;
      boolean var2 = true;
      boolean var3 = true;
      if (!var4) {
         label592: {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label590: {
               AppendOnlyLinkedArrayList var6;
               label582: {
                  label591: {
                     label580: {
                        try {
                           if (!this.done) {
                              break label580;
                           }
                        } catch (Throwable var62) {
                           var10000 = var62;
                           var10001 = false;
                           break label590;
                        }

                        var2 = var3;
                        break label591;
                     }

                     try {
                        if (this.emitting) {
                           var6 = this.queue;
                           break label582;
                        }
                     } catch (Throwable var61) {
                        var10000 = var61;
                        var10001 = false;
                        break label590;
                     }

                     try {
                        this.emitting = true;
                     } catch (Throwable var60) {
                        var10000 = var60;
                        var10001 = false;
                        break label590;
                     }

                     var2 = false;
                  }

                  try {
                     break label592;
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label590;
                  }
               }

               AppendOnlyLinkedArrayList var5 = var6;
               if (var6 == null) {
                  try {
                     var5 = new AppendOnlyLinkedArrayList(4);
                     this.queue = var5;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label590;
                  }
               }

               label556:
               try {
                  var5.add(NotificationLite.disposable(var1));
                  return;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label556;
               }
            }

            while(true) {
               Throwable var63 = var10000;

               try {
                  throw var63;
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      if (var2) {
         var1.dispose();
      } else {
         this.actual.onSubscribe(var1);
         this.emitLoop();
      }

   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.actual.subscribe(var1);
   }

   public boolean test(Object var1) {
      return NotificationLite.acceptFull(var1, (Observer)this.actual);
   }
}
