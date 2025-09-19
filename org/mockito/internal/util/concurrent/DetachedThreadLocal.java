package org.mockito.internal.util.concurrent;

public class DetachedThreadLocal<T> implements Runnable {
   final WeakConcurrentMap<Thread, T> map;

   public DetachedThreadLocal(Cleaner var1) {
      int var2 = null.$SwitchMap$org$mockito$internal$util$concurrent$DetachedThreadLocal$Cleaner[var1.ordinal()];
      boolean var3 = true;
      if (var2 != 1 && var2 != 2) {
         if (var2 != 3) {
            throw new AssertionError();
         }

         this.map = new WeakConcurrentMap.WithInlinedExpunction<Thread, T>(this) {
            final DetachedThreadLocal this$0;

            {
               this.this$0 = var1;
            }

            protected T defaultValue(Thread var1) {
               return this.this$0.initialValue(var1);
            }
         };
      } else {
         if (var1 != DetachedThreadLocal.Cleaner.THREAD) {
            var3 = false;
         }

         this.map = new WeakConcurrentMap<Thread, T>(this, var3) {
            final DetachedThreadLocal this$0;

            {
               this.this$0 = var1;
            }

            protected T defaultValue(Thread var1) {
               return this.this$0.initialValue(var1);
            }
         };
      }

   }

   public void clear() {
      this.map.remove(Thread.currentThread());
   }

   public void clearAll() {
      this.map.clear();
   }

   public void define(Thread var1, T var2) {
      this.map.put(var1, var2);
   }

   public T fetchFrom(Thread var1) {
      Object var2 = this.map.get(var1);
      if (var2 != null) {
         this.set(this.inheritValue(var2));
      }

      return var2;
   }

   public T get() {
      return this.map.get(Thread.currentThread());
   }

   public T get(Thread var1) {
      return this.map.get(var1);
   }

   public WeakConcurrentMap<Thread, T> getBackingMap() {
      return this.map;
   }

   protected T inheritValue(T var1) {
      return var1;
   }

   protected T initialValue(Thread var1) {
      return null;
   }

   public T pushTo(Thread var1) {
      Object var2 = this.get();
      if (var2 != null) {
         this.map.put(var1, this.inheritValue(var2));
      }

      return var2;
   }

   public void run() {
      this.map.run();
   }

   public void set(T var1) {
      this.map.put(Thread.currentThread(), var1);
   }

   public static enum Cleaner {
      private static final Cleaner[] $VALUES;
      INLINE,
      MANUAL,
      THREAD;

      static {
         Cleaner var2 = new Cleaner("THREAD", 0);
         THREAD = var2;
         Cleaner var0 = new Cleaner("INLINE", 1);
         INLINE = var0;
         Cleaner var1 = new Cleaner("MANUAL", 2);
         MANUAL = var1;
         $VALUES = new Cleaner[]{var2, var0, var1};
      }
   }
}
