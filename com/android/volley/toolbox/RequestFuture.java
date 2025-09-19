package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RequestFuture<T> implements Future<T>, Response.Listener<T>, Response.ErrorListener {
   private VolleyError mException;
   private Request<?> mRequest;
   private T mResult;
   private boolean mResultReceived = false;

   private RequestFuture() {
   }

   private T doGet(Long var1) throws InterruptedException, ExecutionException, TimeoutException {
      synchronized(this){}

      Throwable var10000;
      label961: {
         ExecutionException var98;
         boolean var10001;
         label978: {
            Object var97;
            try {
               if (this.mException != null) {
                  break label978;
               }

               if (this.mResultReceived) {
                  var97 = this.mResult;
                  return var97;
               }
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label961;
            }

            if (var1 == null) {
               while(true) {
                  try {
                     if (this.isDone()) {
                        break;
                     }

                     this.wait(0L);
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break label961;
                  }
               }
            } else {
               label970: {
                  long var2;
                  long var4;
                  try {
                     if (var1 <= 0L) {
                        break label970;
                     }

                     var2 = SystemClock.uptimeMillis();
                     var4 = var1 + var2;
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label961;
                  }

                  while(true) {
                     try {
                        if (this.isDone()) {
                           break;
                        }
                     } catch (Throwable var92) {
                        var10000 = var92;
                        var10001 = false;
                        break label961;
                     }

                     if (var2 >= var4) {
                        break;
                     }

                     try {
                        this.wait(var4 - var2);
                        var2 = SystemClock.uptimeMillis();
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label961;
                     }
                  }
               }
            }

            label979: {
               try {
                  if (this.mException != null) {
                     break label979;
                  }

                  if (this.mResultReceived) {
                     var97 = this.mResult;
                     return var97;
                  }
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label961;
               }

               try {
                  TimeoutException var96 = new TimeoutException();
                  throw var96;
               } catch (Throwable var87) {
                  var10000 = var87;
                  var10001 = false;
                  break label961;
               }
            }

            try {
               var98 = new ExecutionException(this.mException);
               throw var98;
            } catch (Throwable var88) {
               var10000 = var88;
               var10001 = false;
               break label961;
            }
         }

         label915:
         try {
            var98 = new ExecutionException(this.mException);
            throw var98;
         } catch (Throwable var89) {
            var10000 = var89;
            var10001 = false;
            break label915;
         }
      }

      Throwable var99 = var10000;
      throw var99;
   }

   public static <E> RequestFuture<E> newFuture() {
      return new RequestFuture();
   }

   public boolean cancel(boolean var1) {
      synchronized(this){}

      Throwable var10000;
      label103: {
         boolean var10001;
         Request var2;
         try {
            var2 = this.mRequest;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label103;
         }

         if (var2 == null) {
            return false;
         }

         try {
            if (!this.isDone()) {
               this.mRequest.cancel();
               return true;
            }
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label103;
         }

         return false;
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public T get() throws InterruptedException, ExecutionException {
      try {
         Object var1 = this.doGet((Long)null);
         return var1;
      } catch (TimeoutException var2) {
         throw new AssertionError(var2);
      }
   }

   public T get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
      return this.doGet(TimeUnit.MILLISECONDS.convert(var1, var3));
   }

   public boolean isCancelled() {
      Request var1 = this.mRequest;
      return var1 == null ? false : var1.isCanceled();
   }

   public boolean isDone() {
      synchronized(this){}
      boolean var4 = false;

      boolean var1;
      label54: {
         try {
            var4 = true;
            if (this.mResultReceived) {
               var4 = false;
               break label54;
            }

            if (this.mException != null) {
               var4 = false;
               break label54;
            }

            var1 = this.isCancelled();
            var4 = false;
         } finally {
            if (var4) {
               ;
            }
         }

         if (!var1) {
            var1 = false;
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   public void onErrorResponse(VolleyError var1) {
      synchronized(this){}

      try {
         this.mException = var1;
         this.notifyAll();
      } finally {
         ;
      }

   }

   public void onResponse(T var1) {
      synchronized(this){}

      try {
         this.mResultReceived = true;
         this.mResult = var1;
         this.notifyAll();
      } finally {
         ;
      }

   }

   public void setRequest(Request<?> var1) {
      this.mRequest = var1;
   }
}
