package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ObjectArrays;
import com.google.common.collect.Sets;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class SimpleTimeLimiter implements TimeLimiter {
   private final ExecutorService executor;

   private SimpleTimeLimiter(ExecutorService var1) {
      this.executor = (ExecutorService)Preconditions.checkNotNull(var1);
   }

   private <T> T callWithTimeout(Callable<T> var1, long var2, TimeUnit var4, boolean var5) throws Exception {
      ExecutionException var18;
      label38: {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var4);
         checkPositiveTimeout(var2);
         Future var13 = this.executor.submit(var1);
         Object var16;
         TimeoutException var10000;
         boolean var10001;
         if (var5) {
            label34: {
               InterruptedException var15;
               try {
                  try {
                     var16 = var13.get(var2, var4);
                     return var16;
                  } catch (InterruptedException var6) {
                     var15 = var6;
                  }
               } catch (ExecutionException var9) {
                  var18 = var9;
                  var10001 = false;
                  break label38;
               } catch (TimeoutException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label34;
               }

               try {
                  var13.cancel(true);
                  throw var15;
               } catch (ExecutionException var7) {
                  var18 = var7;
                  var10001 = false;
                  break label38;
               } catch (TimeoutException var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }
         } else {
            try {
               var16 = Uninterruptibles.getUninterruptibly(var13, var2, var4);
               return var16;
            } catch (ExecutionException var11) {
               var18 = var11;
               var10001 = false;
               break label38;
            } catch (TimeoutException var12) {
               var10000 = var12;
               var10001 = false;
            }
         }

         TimeoutException var17 = var10000;
         var13.cancel(true);
         throw new UncheckedTimeoutException(var17);
      }

      ExecutionException var14 = var18;
      throw throwCause(var14, true);
   }

   private static void checkPositiveTimeout(long var0) {
      boolean var2;
      if (var0 > 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "timeout must be positive: %s", var0);
   }

   public static SimpleTimeLimiter create(ExecutorService var0) {
      return new SimpleTimeLimiter(var0);
   }

   private static boolean declaresInterruptedEx(Method var0) {
      Class[] var3 = var0.getExceptionTypes();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var3[var1] == InterruptedException.class) {
            return true;
         }
      }

      return false;
   }

   private static Set<Method> findInterruptibleMethods(Class<?> var0) {
      HashSet var3 = Sets.newHashSet();
      Method[] var5 = var0.getMethods();
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var4 = var5[var1];
         if (declaresInterruptedEx(var4)) {
            var3.add(var4);
         }
      }

      return var3;
   }

   private static <T> T newProxy(Class<T> var0, InvocationHandler var1) {
      return var0.cast(Proxy.newProxyInstance(var0.getClassLoader(), new Class[]{var0}, var1));
   }

   private static Exception throwCause(Exception var0, boolean var1) throws Exception {
      Throwable var2 = var0.getCause();
      if (var2 != null) {
         if (var1) {
            var2.setStackTrace((StackTraceElement[])ObjectArrays.concat(var2.getStackTrace(), var0.getStackTrace(), StackTraceElement.class));
         }

         if (!(var2 instanceof Exception)) {
            if (var2 instanceof Error) {
               throw (Error)var2;
            } else {
               throw var0;
            }
         } else {
            throw (Exception)var2;
         }
      } else {
         throw var0;
      }
   }

   private void wrapAndThrowExecutionExceptionOrError(Throwable var1) throws ExecutionException {
      if (!(var1 instanceof Error)) {
         if (var1 instanceof RuntimeException) {
            throw new UncheckedExecutionException(var1);
         } else {
            throw new ExecutionException(var1);
         }
      } else {
         throw new ExecutionError((Error)var1);
      }
   }

   private void wrapAndThrowRuntimeExecutionExceptionOrError(Throwable var1) {
      if (var1 instanceof Error) {
         throw new ExecutionError((Error)var1);
      } else {
         throw new UncheckedExecutionException(var1);
      }
   }

   public <T> T callUninterruptiblyWithTimeout(Callable<T> var1, long var2, TimeUnit var4) throws TimeoutException, ExecutionException {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var4);
      checkPositiveTimeout(var2);
      Future var7 = this.executor.submit(var1);

      try {
         Object var8 = Uninterruptibles.getUninterruptibly(var7, var2, var4);
         return var8;
      } catch (TimeoutException var5) {
         var7.cancel(true);
         throw var5;
      } catch (ExecutionException var6) {
         this.wrapAndThrowExecutionExceptionOrError(var6.getCause());
         throw new AssertionError();
      }
   }

   public <T> T callWithTimeout(Callable<T> var1, long var2, TimeUnit var4) throws TimeoutException, InterruptedException, ExecutionException {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var4);
      checkPositiveTimeout(var2);
      Future var5 = this.executor.submit(var1);

      Object var9;
      try {
         var9 = var5.get(var2, var4);
         return var9;
      } catch (InterruptedException var6) {
         var9 = var6;
      } catch (TimeoutException var7) {
         var9 = var7;
      } catch (ExecutionException var8) {
         this.wrapAndThrowExecutionExceptionOrError(var8.getCause());
         throw new AssertionError();
      }

      var5.cancel(true);
      throw var9;
   }

   public <T> T newProxy(T var1, Class<T> var2, long var3, TimeUnit var5) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var5);
      checkPositiveTimeout(var3);
      Preconditions.checkArgument(var2.isInterface(), "interfaceType must be an interface type");
      return newProxy(var2, new InvocationHandler(this, var1, var3, var5, findInterruptibleMethods(var2)) {
         final SimpleTimeLimiter this$0;
         final Set val$interruptibleMethods;
         final Object val$target;
         final long val$timeoutDuration;
         final TimeUnit val$timeoutUnit;

         {
            this.this$0 = var1;
            this.val$target = var2;
            this.val$timeoutDuration = var3;
            this.val$timeoutUnit = var5;
            this.val$interruptibleMethods = var6;
         }

         public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
            Callable var4 = new Callable<Object>(this, var2, var3) {
               final <undefinedtype> this$1;
               final Object[] val$args;
               final Method val$method;

               {
                  this.this$1 = var1;
                  this.val$method = var2;
                  this.val$args = var3;
               }

               public Object call() throws Exception {
                  try {
                     Object var1 = this.val$method.invoke(this.this$1.val$target, this.val$args);
                     return var1;
                  } catch (InvocationTargetException var2) {
                     throw SimpleTimeLimiter.throwCause(var2, false);
                  }
               }
            };
            return this.this$0.callWithTimeout(var4, this.val$timeoutDuration, this.val$timeoutUnit, this.val$interruptibleMethods.contains(var2));
         }
      });
   }

   public void runUninterruptiblyWithTimeout(Runnable var1, long var2, TimeUnit var4) throws TimeoutException {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var4);
      checkPositiveTimeout(var2);
      Future var7 = this.executor.submit(var1);

      try {
         Uninterruptibles.getUninterruptibly(var7, var2, var4);
      } catch (TimeoutException var5) {
         var7.cancel(true);
         throw var5;
      } catch (ExecutionException var6) {
         this.wrapAndThrowRuntimeExecutionExceptionOrError(var6.getCause());
         throw new AssertionError();
      }
   }

   public void runWithTimeout(Runnable var1, long var2, TimeUnit var4) throws TimeoutException, InterruptedException {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var4);
      checkPositiveTimeout(var2);
      Future var5 = this.executor.submit(var1);

      Object var9;
      try {
         var5.get(var2, var4);
         return;
      } catch (InterruptedException var6) {
         var9 = var6;
      } catch (TimeoutException var7) {
         var9 = var7;
      } catch (ExecutionException var8) {
         this.wrapAndThrowRuntimeExecutionExceptionOrError(var8.getCause());
         throw new AssertionError();
      }

      var5.cancel(true);
      throw var9;
   }
}
