package io.reactivex.observers;

import io.reactivex.Notification;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class BaseTestConsumer<T, U extends BaseTestConsumer<T, U>> implements Disposable {
   protected boolean checkSubscriptionOnce;
   protected long completions;
   protected final CountDownLatch done = new CountDownLatch(1);
   protected final List<Throwable> errors = new VolatileSizeArrayList();
   protected int establishedFusionMode;
   protected int initialFusionMode;
   protected Thread lastThread;
   protected CharSequence tag;
   protected boolean timeout;
   protected final List<T> values = new VolatileSizeArrayList();

   public static String valueAndClass(Object var0) {
      if (var0 != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append(var0);
         var1.append(" (class: ");
         var1.append(var0.getClass().getSimpleName());
         var1.append(")");
         return var1.toString();
      } else {
         return "null";
      }
   }

   public final U assertComplete() {
      long var1 = this.completions;
      if (var1 != 0L) {
         if (var1 <= 1L) {
            return this;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Multiple completions: ");
            var3.append(var1);
            throw this.fail(var3.toString());
         }
      } else {
         throw this.fail("Not completed");
      }
   }

   public final U assertEmpty() {
      return this.assertSubscribed().assertNoValues().assertNoErrors().assertNotComplete();
   }

   public final U assertError(Predicate<Throwable> var1) {
      int var4 = this.errors.size();
      if (var4 == 0) {
         throw this.fail("No errors");
      } else {
         boolean var3 = false;
         Iterator var6 = this.errors.iterator();

         boolean var2;
         while(true) {
            var2 = var3;
            if (!var6.hasNext()) {
               break;
            }

            Throwable var7 = (Throwable)var6.next();

            boolean var5;
            try {
               var5 = var1.test(var7);
            } catch (Exception var8) {
               throw ExceptionHelper.wrapOrThrow(var8);
            }

            if (var5) {
               var2 = true;
               break;
            }
         }

         if (var2) {
            if (var4 == 1) {
               return this;
            } else {
               throw this.fail("Error present but other errors as well");
            }
         } else {
            throw this.fail("Error not present");
         }
      }
   }

   public final U assertError(Class<? extends Throwable> var1) {
      return this.assertError(Functions.isInstanceOf(var1));
   }

   public final U assertError(Throwable var1) {
      return this.assertError(Functions.equalsWith(var1));
   }

   public final U assertErrorMessage(String var1) {
      int var2 = this.errors.size();
      if (var2 != 0) {
         if (var2 == 1) {
            String var3 = ((Throwable)this.errors.get(0)).getMessage();
            if (ObjectHelper.equals(var1, var3)) {
               return this;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Error message differs; exptected: ");
               var4.append(var1);
               var4.append(" but was: ");
               var4.append(var3);
               throw this.fail(var4.toString());
            }
         } else {
            throw this.fail("Multiple errors");
         }
      } else {
         throw this.fail("No errors");
      }
   }

   public final U assertFailure(Predicate<Throwable> var1, T... var2) {
      return this.assertSubscribed().assertValues(var2).assertError(var1).assertNotComplete();
   }

   public final U assertFailure(Class<? extends Throwable> var1, T... var2) {
      return this.assertSubscribed().assertValues(var2).assertError(var1).assertNotComplete();
   }

   public final U assertFailureAndMessage(Class<? extends Throwable> var1, String var2, T... var3) {
      return this.assertSubscribed().assertValues(var3).assertError(var1).assertErrorMessage(var2).assertNotComplete();
   }

   public final U assertNever(Predicate<? super T> var1) {
      int var3 = this.values.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var4 = this.values.get(var2);

         try {
            if (var1.test(var4)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Value at position ");
               var6.append(var2);
               var6.append(" matches predicate ");
               var6.append(var1.toString());
               var6.append(", which was not expected.");
               throw this.fail(var6.toString());
            }
         } catch (Exception var5) {
            throw ExceptionHelper.wrapOrThrow(var5);
         }
      }

      return this;
   }

   public final U assertNever(T var1) {
      int var3 = this.values.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         if (ObjectHelper.equals(this.values.get(var2), var1)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Value at position ");
            var4.append(var2);
            var4.append(" is equal to ");
            var4.append(valueAndClass(var1));
            var4.append("; Expected them to be different");
            throw this.fail(var4.toString());
         }
      }

      return this;
   }

   public final U assertNoErrors() {
      if (this.errors.size() == 0) {
         return this;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Error(s) present: ");
         var1.append(this.errors);
         throw this.fail(var1.toString());
      }
   }

   public final U assertNoTimeout() {
      if (!this.timeout) {
         return this;
      } else {
         throw this.fail("Timeout?!");
      }
   }

   public final U assertNoValues() {
      return this.assertValueCount(0);
   }

   public final U assertNotComplete() {
      long var2 = this.completions;
      long var5;
      int var1 = (var5 = var2 - 1L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      if (var1 != 0) {
         if (var1 <= 0) {
            return this;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Multiple completions: ");
            var4.append(var2);
            throw this.fail(var4.toString());
         }
      } else {
         throw this.fail("Completed!");
      }
   }

   public abstract U assertNotSubscribed();

   public final U assertNotTerminated() {
      if (this.done.getCount() != 0L) {
         return this;
      } else {
         throw this.fail("Subscriber terminated!");
      }
   }

   public final U assertResult(T... var1) {
      return this.assertSubscribed().assertValues(var1).assertNoErrors().assertComplete();
   }

   public abstract U assertSubscribed();

   public final U assertTerminated() {
      if (this.done.getCount() == 0L) {
         long var2 = this.completions;
         StringBuilder var4;
         if (var2 <= 1L) {
            int var1 = this.errors.size();
            if (var1 <= 1) {
               if (var2 != 0L && var1 != 0) {
                  var4 = new StringBuilder();
                  var4.append("Terminated with multiple completions and errors: ");
                  var4.append(var2);
                  throw this.fail(var4.toString());
               } else {
                  return this;
               }
            } else {
               var4 = new StringBuilder();
               var4.append("Terminated with multiple errors: ");
               var4.append(var1);
               throw this.fail(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("Terminated with multiple completions: ");
            var4.append(var2);
            throw this.fail(var4.toString());
         }
      } else {
         throw this.fail("Subscriber still running!");
      }
   }

   public final U assertTimeout() {
      if (this.timeout) {
         return this;
      } else {
         throw this.fail("No timeout?!");
      }
   }

   public final U assertValue(Predicate<T> var1) {
      this.assertValueAt(0, (Predicate)var1);
      if (this.values.size() <= 1) {
         return this;
      } else {
         throw this.fail("Value present but other values as well");
      }
   }

   public final U assertValue(T var1) {
      StringBuilder var2;
      if (this.values.size() == 1) {
         Object var3 = this.values.get(0);
         if (ObjectHelper.equals(var1, var3)) {
            return this;
         } else {
            var2 = new StringBuilder();
            var2.append("expected: ");
            var2.append(valueAndClass(var1));
            var2.append(" but was: ");
            var2.append(valueAndClass(var3));
            throw this.fail(var2.toString());
         }
      } else {
         var2 = new StringBuilder();
         var2.append("expected: ");
         var2.append(valueAndClass(var1));
         var2.append(" but was: ");
         var2.append(this.values);
         throw this.fail(var2.toString());
      }
   }

   public final U assertValueAt(int var1, Predicate<T> var2) {
      if (this.values.size() != 0) {
         if (var1 < this.values.size()) {
            boolean var3;
            try {
               var3 = var2.test(this.values.get(var1));
            } catch (Exception var4) {
               throw ExceptionHelper.wrapOrThrow(var4);
            }

            if (var3) {
               return this;
            } else {
               throw this.fail("Value not present");
            }
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Invalid index: ");
            var5.append(var1);
            throw this.fail(var5.toString());
         }
      } else {
         throw this.fail("No values");
      }
   }

   public final U assertValueAt(int var1, T var2) {
      int var3 = this.values.size();
      if (var3 != 0) {
         if (var1 < var3) {
            Object var4 = this.values.get(var1);
            if (ObjectHelper.equals(var2, var4)) {
               return this;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("expected: ");
               var5.append(valueAndClass(var2));
               var5.append(" but was: ");
               var5.append(valueAndClass(var4));
               throw this.fail(var5.toString());
            }
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("Invalid index: ");
            var6.append(var1);
            throw this.fail(var6.toString());
         }
      } else {
         throw this.fail("No values");
      }
   }

   public final U assertValueCount(int var1) {
      int var2 = this.values.size();
      if (var2 == var1) {
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Value counts differ; expected: ");
         var3.append(var1);
         var3.append(" but was: ");
         var3.append(var2);
         throw this.fail(var3.toString());
      }
   }

   public final U assertValueSequence(Iterable<? extends T> var1) {
      Iterator var5 = this.values.iterator();
      Iterator var7 = var1.iterator();
      int var2 = 0;

      while(true) {
         boolean var4 = var7.hasNext();
         boolean var3 = var5.hasNext();
         if (!var3 || !var4) {
            StringBuilder var9;
            if (!var3) {
               if (!var4) {
                  return this;
               } else {
                  var9 = new StringBuilder();
                  var9.append("Fewer values received than expected (");
                  var9.append(var2);
                  var9.append(")");
                  throw this.fail(var9.toString());
               }
            } else {
               var9 = new StringBuilder();
               var9.append("More values received than expected (");
               var9.append(var2);
               var9.append(")");
               throw this.fail(var9.toString());
            }
         }

         Object var8 = var7.next();
         Object var6 = var5.next();
         if (!ObjectHelper.equals(var8, var6)) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Values at position ");
            var10.append(var2);
            var10.append(" differ; expected: ");
            var10.append(valueAndClass(var8));
            var10.append(" but was: ");
            var10.append(valueAndClass(var6));
            throw this.fail(var10.toString());
         }

         ++var2;
      }
   }

   public final U assertValueSequenceOnly(Iterable<? extends T> var1) {
      return this.assertSubscribed().assertValueSequence(var1).assertNoErrors().assertNotComplete();
   }

   public final U assertValueSet(Collection<? extends T> var1) {
      if (var1.isEmpty()) {
         this.assertNoValues();
         return this;
      } else {
         Iterator var3 = this.values.iterator();

         Object var2;
         do {
            if (!var3.hasNext()) {
               return this;
            }

            var2 = var3.next();
         } while(var1.contains(var2));

         StringBuilder var4 = new StringBuilder();
         var4.append("Value not in the expected collection: ");
         var4.append(valueAndClass(var2));
         throw this.fail(var4.toString());
      }
   }

   public final U assertValueSetOnly(Collection<? extends T> var1) {
      return this.assertSubscribed().assertValueSet(var1).assertNoErrors().assertNotComplete();
   }

   public final U assertValues(T... var1) {
      int var3 = this.values.size();
      if (var3 == var1.length) {
         for(int var2 = 0; var2 < var3; ++var2) {
            Object var7 = this.values.get(var2);
            Object var5 = var1[var2];
            if (!ObjectHelper.equals(var5, var7)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Values at position ");
               var6.append(var2);
               var6.append(" differ; expected: ");
               var6.append(valueAndClass(var5));
               var6.append(" but was: ");
               var6.append(valueAndClass(var7));
               throw this.fail(var6.toString());
            }
         }

         return this;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Value count differs; expected: ");
         var4.append(var1.length);
         var4.append(" ");
         var4.append(Arrays.toString(var1));
         var4.append(" but was: ");
         var4.append(var3);
         var4.append(" ");
         var4.append(this.values);
         throw this.fail(var4.toString());
      }
   }

   public final U assertValuesOnly(T... var1) {
      return this.assertSubscribed().assertValues(var1).assertNoErrors().assertNotComplete();
   }

   public final U await() throws InterruptedException {
      if (this.done.getCount() == 0L) {
         return this;
      } else {
         this.done.await();
         return this;
      }
   }

   public final boolean await(long var1, TimeUnit var3) throws InterruptedException {
      boolean var4;
      if (this.done.getCount() != 0L && !this.done.await(var1, var3)) {
         var4 = false;
      } else {
         var4 = true;
      }

      this.timeout = var4 ^ true;
      return var4;
   }

   public final U awaitCount(int var1) {
      return this.awaitCount(var1, BaseTestConsumer.TestWaitStrategy.SLEEP_10MS, 5000L);
   }

   public final U awaitCount(int var1, Runnable var2) {
      return this.awaitCount(var1, var2, 5000L);
   }

   public final U awaitCount(int var1, Runnable var2, long var3) {
      long var5 = System.currentTimeMillis();

      while(true) {
         if (var3 > 0L && System.currentTimeMillis() - var5 >= var3) {
            this.timeout = true;
            break;
         }

         if (this.done.getCount() == 0L || this.values.size() >= var1) {
            break;
         }

         var2.run();
      }

      return this;
   }

   public final U awaitDone(long var1, TimeUnit var3) {
      try {
         if (!this.done.await(var1, var3)) {
            this.timeout = true;
            this.dispose();
         }

         return this;
      } catch (InterruptedException var4) {
         this.dispose();
         throw ExceptionHelper.wrapOrThrow(var4);
      }
   }

   public final boolean awaitTerminalEvent() {
      try {
         this.await();
         return true;
      } catch (InterruptedException var2) {
         Thread.currentThread().interrupt();
         return false;
      }
   }

   public final boolean awaitTerminalEvent(long var1, TimeUnit var3) {
      try {
         boolean var4 = this.await(var1, var3);
         return var4;
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
         return false;
      }
   }

   public final U clearTimeout() {
      this.timeout = false;
      return this;
   }

   public final long completions() {
      return this.completions;
   }

   public final int errorCount() {
      return this.errors.size();
   }

   public final List<Throwable> errors() {
      return this.errors;
   }

   protected final AssertionError fail(String var1) {
      StringBuilder var2 = new StringBuilder(var1.length() + 64);
      var2.append(var1);
      var2.append(" (");
      var2.append("latch = ");
      var2.append(this.done.getCount());
      var2.append(", ");
      var2.append("values = ");
      var2.append(this.values.size());
      var2.append(", ");
      var2.append("errors = ");
      var2.append(this.errors.size());
      var2.append(", ");
      var2.append("completions = ");
      var2.append(this.completions);
      if (this.timeout) {
         var2.append(", timeout!");
      }

      if (this.isDisposed()) {
         var2.append(", disposed!");
      }

      CharSequence var3 = this.tag;
      if (var3 != null) {
         var2.append(", tag = ");
         var2.append(var3);
      }

      var2.append(')');
      AssertionError var4 = new AssertionError(var2.toString());
      if (!this.errors.isEmpty()) {
         if (this.errors.size() == 1) {
            var4.initCause((Throwable)this.errors.get(0));
         } else {
            var4.initCause(new CompositeException(this.errors));
         }
      }

      return var4;
   }

   public final List<List<Object>> getEvents() {
      ArrayList var4 = new ArrayList();
      var4.add(this.values());
      var4.add(this.errors());
      ArrayList var3 = new ArrayList();

      for(long var1 = 0L; var1 < this.completions; ++var1) {
         var3.add(Notification.createOnComplete());
      }

      var4.add(var3);
      return var4;
   }

   public final boolean isTerminated() {
      boolean var1;
      if (this.done.getCount() == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isTimeout() {
      return this.timeout;
   }

   public final Thread lastThread() {
      return this.lastThread;
   }

   public final int valueCount() {
      return this.values.size();
   }

   public final List<T> values() {
      return this.values;
   }

   public final U withTag(CharSequence var1) {
      this.tag = var1;
      return this;
   }

   public static enum TestWaitStrategy implements Runnable {
      private static final TestWaitStrategy[] $VALUES;
      SLEEP_1000MS,
      SLEEP_100MS,
      SLEEP_10MS,
      SLEEP_1MS,
      SPIN,
      YIELD;

      static {
         TestWaitStrategy var4 = new TestWaitStrategy("SPIN", 0) {
            public void run() {
            }
         };
         SPIN = var4;
         TestWaitStrategy var3 = new TestWaitStrategy("YIELD", 1) {
            public void run() {
               Thread.yield();
            }
         };
         YIELD = var3;
         TestWaitStrategy var5 = new TestWaitStrategy("SLEEP_1MS", 2) {
            public void run() {
               sleep(1);
            }
         };
         SLEEP_1MS = var5;
         TestWaitStrategy var0 = new TestWaitStrategy("SLEEP_10MS", 3) {
            public void run() {
               sleep(10);
            }
         };
         SLEEP_10MS = var0;
         TestWaitStrategy var1 = new TestWaitStrategy("SLEEP_100MS", 4) {
            public void run() {
               sleep(100);
            }
         };
         SLEEP_100MS = var1;
         TestWaitStrategy var2 = new TestWaitStrategy("SLEEP_1000MS", 5) {
            public void run() {
               sleep(1000);
            }
         };
         SLEEP_1000MS = var2;
         $VALUES = new TestWaitStrategy[]{var4, var3, var5, var0, var1, var2};
      }

      private TestWaitStrategy() {
      }

      // $FF: synthetic method
      TestWaitStrategy(Object var3) {
         this();
      }

      static void sleep(int var0) {
         long var1 = (long)var0;

         try {
            Thread.sleep(var1);
         } catch (InterruptedException var4) {
            throw new RuntimeException(var4);
         }
      }

      public abstract void run();
   }
}
