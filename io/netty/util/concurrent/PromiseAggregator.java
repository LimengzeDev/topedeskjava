package io.netty.util.concurrent;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

@Deprecated
public class PromiseAggregator<V, F extends Future<V>> implements GenericFutureListener<F> {
   private final Promise<?> aggregatePromise;
   private final boolean failPending;
   private Set<Promise<V>> pendingPromises;

   public PromiseAggregator(Promise<Void> var1) {
      this(var1, true);
   }

   public PromiseAggregator(Promise<Void> var1, boolean var2) {
      Objects.requireNonNull(var1, "aggregatePromise");
      this.aggregatePromise = var1;
      this.failPending = var2;
   }

   @SafeVarargs
   public final PromiseAggregator<V, F> add(Promise<V>... var1) {
      Objects.requireNonNull(var1, "promises");
      if (var1.length == 0) {
         return this;
      } else {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label497: {
            int var2;
            label500: {
               label488: {
                  try {
                     if (this.pendingPromises != null) {
                        break label500;
                     }

                     if (var1.length > 1) {
                        var2 = var1.length;
                        break label488;
                     }
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label497;
                  }

                  var2 = 2;
               }

               try {
                  LinkedHashSet var4 = new LinkedHashSet(var2);
                  this.pendingPromises = var4;
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label497;
               }
            }

            int var3;
            try {
               var3 = var1.length;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label497;
            }

            var2 = 0;

            while(true) {
               if (var2 >= var3) {
                  try {
                     return this;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break;
                  }
               }

               Promise var48 = var1[var2];
               if (var48 != null) {
                  try {
                     this.pendingPromises.add(var48);
                     var48.addListener(this);
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break;
                  }
               }

               ++var2;
            }
         }

         while(true) {
            Throwable var47 = var10000;

            try {
               throw var47;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public void operationComplete(F var1) throws Exception {
      synchronized(this){}

      Throwable var10000;
      Throwable var33;
      label319: {
         boolean var10001;
         Set var2;
         try {
            var2 = this.pendingPromises;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label319;
         }

         if (var2 == null) {
            label301:
            try {
               this.aggregatePromise.setSuccess((Object)null);
               return;
            } catch (Throwable var28) {
               var10000 = var28;
               var10001 = false;
               break label301;
            }
         } else {
            label315: {
               Iterator var34;
               label314: {
                  try {
                     var2.remove(var1);
                     if (!var1.isSuccess()) {
                        var33 = var1.cause();
                        this.aggregatePromise.setFailure(var33);
                        if (!this.failPending) {
                           return;
                        }

                        var34 = this.pendingPromises.iterator();
                        break label314;
                     }
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label315;
                  }

                  try {
                     if (this.pendingPromises.isEmpty()) {
                        this.aggregatePromise.setSuccess((Object)null);
                     }

                     return;
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label315;
                  }
               }

               while(true) {
                  try {
                     if (!var34.hasNext()) {
                        return;
                     }

                     ((Promise)var34.next()).setFailure(var33);
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break;
                  }
               }
            }
         }
      }

      var33 = var10000;
      throw var33;
   }
}
