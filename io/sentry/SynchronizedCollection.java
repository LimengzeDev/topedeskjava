package io.sentry;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

class SynchronizedCollection<E> implements Collection<E>, Serializable {
   private static final long serialVersionUID = 2412805092710877986L;
   private final Collection<E> collection;
   final Object lock;

   SynchronizedCollection(Collection<E> var1) {
      Objects.requireNonNull(var1, "Collection must not be null.");
      this.collection = var1;
      this.lock = this;
   }

   SynchronizedCollection(Collection<E> var1, Object var2) {
      Objects.requireNonNull(var1, "Collection must not be null.");
      Objects.requireNonNull(var2, "Lock must not be null.");
      this.collection = var1;
      this.lock = var2;
   }

   public static <T> SynchronizedCollection<T> synchronizedCollection(Collection<T> var0) {
      return new SynchronizedCollection(var0);
   }

   public boolean add(E param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean addAll(Collection<? extends E> param1) {
      // $FF: Couldn't be decompiled
   }

   public void clear() {
      // $FF: Couldn't be decompiled
   }

   public boolean contains(Object param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean containsAll(Collection<?> param1) {
      // $FF: Couldn't be decompiled
   }

   protected Collection<E> decorated() {
      return this.collection;
   }

   public boolean equals(Object var1) {
      Object var4 = this.lock;
      synchronized(var4){}
      boolean var3 = true;
      Throwable var10000;
      boolean var10001;
      if (var1 == this) {
         label183:
         try {
            return true;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label183;
         }
      } else {
         label194: {
            boolean var2 = var3;
            if (var1 != this) {
               label192: {
                  label191: {
                     try {
                        if (this.decorated().equals(var1)) {
                           break label191;
                        }
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label194;
                     }

                     var2 = false;
                     break label192;
                  }

                  var2 = var3;
               }
            }

            label185:
            try {
               return var2;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label185;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public int hashCode() {
      // $FF: Couldn't be decompiled
   }

   public boolean isEmpty() {
      // $FF: Couldn't be decompiled
   }

   public Iterator<E> iterator() {
      return this.decorated().iterator();
   }

   public boolean remove(Object param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean removeAll(Collection<?> param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean retainAll(Collection<?> param1) {
      // $FF: Couldn't be decompiled
   }

   public int size() {
      // $FF: Couldn't be decompiled
   }

   public Object[] toArray() {
      // $FF: Couldn't be decompiled
   }

   public <T> T[] toArray(T[] param1) {
      // $FF: Couldn't be decompiled
   }

   public String toString() {
      // $FF: Couldn't be decompiled
   }
}
