package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;

public final class AtomicLongMap<K> implements Serializable {
   @MonotonicNonNullDecl
   private transient Map<K, Long> asMap;
   private final ConcurrentHashMap<K, AtomicLong> map;

   private AtomicLongMap(ConcurrentHashMap<K, AtomicLong> var1) {
      this.map = (ConcurrentHashMap)Preconditions.checkNotNull(var1);
   }

   public static <K> AtomicLongMap<K> create() {
      return new AtomicLongMap(new ConcurrentHashMap());
   }

   public static <K> AtomicLongMap<K> create(Map<? extends K, ? extends Long> var0) {
      AtomicLongMap var1 = create();
      var1.putAll(var0);
      return var1;
   }

   private Map<K, Long> createAsMap() {
      return Collections.unmodifiableMap(Maps.transformValues((Map)this.map, new Function<AtomicLong, Long>(this) {
         final AtomicLongMap this$0;

         {
            this.this$0 = var1;
         }

         public Long apply(AtomicLong var1) {
            return var1.get();
         }
      }));
   }

   public long addAndGet(K var1, long var2) {
      AtomicLong var8;
      label23:
      do {
         AtomicLong var9 = (AtomicLong)this.map.get(var1);
         var8 = var9;
         if (var9 == null) {
            var9 = (AtomicLong)this.map.putIfAbsent(var1, new AtomicLong(var2));
            var8 = var9;
            if (var9 == null) {
               return var2;
            }
         }

         long var4;
         long var6;
         do {
            var6 = var8.get();
            if (var6 == 0L) {
               continue label23;
            }

            var4 = var6 + var2;
         } while(!var8.compareAndSet(var6, var4));

         return var4;
      } while(!this.map.replace(var1, var8, new AtomicLong(var2)));

      return var2;
   }

   public Map<K, Long> asMap() {
      Map var2 = this.asMap;
      Map var1 = var2;
      if (var2 == null) {
         var1 = this.createAsMap();
         this.asMap = var1;
      }

      return var1;
   }

   public void clear() {
      this.map.clear();
   }

   public boolean containsKey(Object var1) {
      return this.map.containsKey(var1);
   }

   public long decrementAndGet(K var1) {
      return this.addAndGet(var1, -1L);
   }

   public long get(K var1) {
      AtomicLong var4 = (AtomicLong)this.map.get(var1);
      long var2;
      if (var4 == null) {
         var2 = 0L;
      } else {
         var2 = var4.get();
      }

      return var2;
   }

   public long getAndAdd(K var1, long var2) {
      AtomicLong var6;
      label23:
      do {
         AtomicLong var7 = (AtomicLong)this.map.get(var1);
         var6 = var7;
         if (var7 == null) {
            var7 = (AtomicLong)this.map.putIfAbsent(var1, new AtomicLong(var2));
            var6 = var7;
            if (var7 == null) {
               return 0L;
            }
         }

         long var4;
         do {
            var4 = var6.get();
            if (var4 == 0L) {
               continue label23;
            }
         } while(!var6.compareAndSet(var4, var4 + var2));

         return var4;
      } while(!this.map.replace(var1, var6, new AtomicLong(var2)));

      return 0L;
   }

   public long getAndDecrement(K var1) {
      return this.getAndAdd(var1, -1L);
   }

   public long getAndIncrement(K var1) {
      return this.getAndAdd(var1, 1L);
   }

   public long incrementAndGet(K var1) {
      return this.addAndGet(var1, 1L);
   }

   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   public long put(K var1, long var2) {
      AtomicLong var6;
      label23:
      do {
         AtomicLong var7 = (AtomicLong)this.map.get(var1);
         var6 = var7;
         if (var7 == null) {
            var7 = (AtomicLong)this.map.putIfAbsent(var1, new AtomicLong(var2));
            var6 = var7;
            if (var7 == null) {
               return 0L;
            }
         }

         long var4;
         do {
            var4 = var6.get();
            if (var4 == 0L) {
               continue label23;
            }
         } while(!var6.compareAndSet(var4, var2));

         return var4;
      } while(!this.map.replace(var1, var6, new AtomicLong(var2)));

      return 0L;
   }

   public void putAll(Map<? extends K, ? extends Long> var1) {
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         this.put(var2.getKey(), (Long)var2.getValue());
      }

   }

   long putIfAbsent(K var1, long var2) {
      while(true) {
         AtomicLong var7 = (AtomicLong)this.map.get(var1);
         AtomicLong var6 = var7;
         if (var7 == null) {
            var7 = (AtomicLong)this.map.putIfAbsent(var1, new AtomicLong(var2));
            var6 = var7;
            if (var7 == null) {
               return 0L;
            }
         }

         long var4 = var6.get();
         if (var4 == 0L) {
            if (!this.map.replace(var1, var6, new AtomicLong(var2))) {
               continue;
            }

            return 0L;
         }

         return var4;
      }
   }

   public long remove(K var1) {
      AtomicLong var4 = (AtomicLong)this.map.get(var1);
      if (var4 == null) {
         return 0L;
      } else {
         long var2;
         do {
            var2 = var4.get();
         } while(var2 != 0L && !var4.compareAndSet(var2, 0L));

         this.map.remove(var1, var4);
         return var2;
      }
   }

   boolean remove(K var1, long var2) {
      AtomicLong var6 = (AtomicLong)this.map.get(var1);
      if (var6 == null) {
         return false;
      } else {
         long var4 = var6.get();
         if (var4 != var2) {
            return false;
         } else if (var4 != 0L && !var6.compareAndSet(var4, 0L)) {
            return false;
         } else {
            this.map.remove(var1, var6);
            return true;
         }
      }
   }

   public void removeAllZeros() {
      Iterator var2 = this.map.entrySet().iterator();

      while(var2.hasNext()) {
         AtomicLong var1 = (AtomicLong)((Map.Entry)var2.next()).getValue();
         if (var1 != null && var1.get() == 0L) {
            var2.remove();
         }
      }

   }

   public boolean removeIfZero(K var1) {
      return this.remove(var1, 0L);
   }

   boolean replace(K var1, long var2, long var4) {
      boolean var6 = false;
      boolean var7 = false;
      if (var2 == 0L) {
         var6 = var7;
         if (this.putIfAbsent(var1, var4) == 0L) {
            var6 = true;
         }

         return var6;
      } else {
         AtomicLong var8 = (AtomicLong)this.map.get(var1);
         if (var8 != null) {
            var6 = var8.compareAndSet(var2, var4);
         }

         return var6;
      }
   }

   public int size() {
      return this.map.size();
   }

   public long sum() {
      Iterator var3 = this.map.values().iterator();

      long var1;
      for(var1 = 0L; var3.hasNext(); var1 += ((AtomicLong)var3.next()).get()) {
      }

      return var1;
   }

   public String toString() {
      return this.map.toString();
   }
}
