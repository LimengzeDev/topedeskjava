package io.netty.util.collection;

import io.netty.util.internal.MathUtil;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class LongObjectHashMap<V> implements LongObjectMap<V> {
   static final boolean $assertionsDisabled = false;
   public static final int DEFAULT_CAPACITY = 8;
   public static final float DEFAULT_LOAD_FACTOR = 0.5F;
   private static final Object NULL_VALUE = new Object();
   private final Iterable<LongObjectMap.PrimitiveEntry<V>> entries;
   private final Set<Map.Entry<Long, V>> entrySet;
   private final Set<Long> keySet;
   private long[] keys;
   private final float loadFactor;
   private int mask;
   private int maxSize;
   private int size;
   private V[] values;

   public LongObjectHashMap() {
      this(8, 0.5F);
   }

   public LongObjectHashMap(int var1) {
      this(var1, 0.5F);
   }

   public LongObjectHashMap(int var1, float var2) {
      this.keySet = new KeySet(this);
      this.entrySet = new EntrySet(this);
      this.entries = new Iterable<LongObjectMap.PrimitiveEntry<V>>(this) {
         final LongObjectHashMap this$0;

         {
            this.this$0 = var1;
         }

         public Iterator<LongObjectMap.PrimitiveEntry<V>> iterator() {
            return this.this$0.new PrimitiveIterator(this.this$0);
         }
      };
      if (!(var2 <= 0.0F) && !(var2 > 1.0F)) {
         this.loadFactor = var2;
         var1 = MathUtil.safeFindNextPositivePowerOfTwo(var1);
         this.mask = var1 - 1;
         this.keys = new long[var1];
         this.values = (Object[])(new Object[var1]);
         this.maxSize = this.calcMaxSize(var1);
      } else {
         throw new IllegalArgumentException("loadFactor must be > 0 and <= 1");
      }
   }

   private int calcMaxSize(int var1) {
      return Math.min(var1 - 1, (int)((float)var1 * this.loadFactor));
   }

   private void growSize() {
      int var1 = this.size + 1;
      this.size = var1;
      if (var1 > this.maxSize) {
         long[] var2 = this.keys;
         if (var2.length == Integer.MAX_VALUE) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Max capacity reached at size=");
            var3.append(this.size);
            throw new IllegalStateException(var3.toString());
         }

         this.rehash(var2.length << 1);
      }

   }

   private static int hashCode(long var0) {
      return (int)(var0 ^ var0 >>> 32);
   }

   private int hashIndex(long var1) {
      return hashCode(var1) & this.mask;
   }

   private int indexOf(long var1) {
      int var4 = this.hashIndex(var1);
      int var3 = var4;

      while(this.values[var3] != null) {
         if (var1 == this.keys[var3]) {
            return var3;
         }

         int var5 = this.probeNext(var3);
         var3 = var5;
         if (var5 == var4) {
            return -1;
         }
      }

      return -1;
   }

   private long objectToKey(Object var1) {
      return (Long)var1;
   }

   private int probeNext(int var1) {
      return var1 + 1 & this.mask;
   }

   private void rehash(int var1) {
      long[] var5 = this.keys;
      Object[] var8 = this.values;
      this.keys = new long[var1];
      this.values = (Object[])(new Object[var1]);
      this.maxSize = this.calcMaxSize(var1);
      this.mask = var1 - 1;

      for(var1 = 0; var1 < var8.length; ++var1) {
         Object var7 = var8[var1];
         if (var7 != null) {
            long var3 = var5[var1];
            int var2 = this.hashIndex(var3);

            while(true) {
               Object[] var6 = this.values;
               if (var6[var2] == null) {
                  this.keys[var2] = var3;
                  var6[var2] = var7;
                  break;
               }

               var2 = this.probeNext(var2);
            }
         }
      }

   }

   private boolean removeAt(int var1) {
      int var2 = this.size;
      boolean var8 = true;
      this.size = var2 - 1;
      this.keys[var1] = 0L;
      this.values[var1] = null;
      var2 = this.probeNext(var1);
      Object var9 = this.values[var2];

      int var3;
      int var4;
      for(var4 = var1; var9 != null; var4 = var3) {
         label38: {
            long var6 = this.keys[var2];
            int var5 = this.hashIndex(var6);
            if (var2 >= var5 || var5 > var4 && var4 > var2) {
               var3 = var4;
               if (var5 > var4) {
                  break label38;
               }

               var3 = var4;
               if (var4 > var2) {
                  break label38;
               }
            }

            long[] var11 = this.keys;
            var11[var4] = var6;
            Object[] var10 = this.values;
            var10[var4] = var9;
            var11[var2] = 0L;
            var10[var2] = null;
            var3 = var2;
         }

         Object[] var12 = this.values;
         var2 = this.probeNext(var2);
         var9 = var12[var2];
      }

      if (var4 == var1) {
         var8 = false;
      }

      return var8;
   }

   private static <T> T toExternal(T var0) {
      Object var1 = var0;
      if (var0 == NULL_VALUE) {
         var1 = null;
      }

      return var1;
   }

   private static <T> T toInternal(T var0) {
      Object var1 = var0;
      if (var0 == null) {
         var1 = NULL_VALUE;
      }

      return var1;
   }

   public void clear() {
      Arrays.fill(this.keys, 0L);
      Arrays.fill(this.values, (Object)null);
      this.size = 0;
   }

   public boolean containsKey(long var1) {
      boolean var3;
      if (this.indexOf(var1) >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean containsKey(Object var1) {
      return this.containsKey(this.objectToKey(var1));
   }

   public boolean containsValue(Object var1) {
      Object var4 = toInternal(var1);
      Object[] var5 = this.values;
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1 = var5[var2];
         if (var1 != null && var1.equals(var4)) {
            return true;
         }
      }

      return false;
   }

   public Iterable<LongObjectMap.PrimitiveEntry<V>> entries() {
      return this.entries;
   }

   public Set<Map.Entry<Long, V>> entrySet() {
      return this.entrySet;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LongObjectMap)) {
         return false;
      } else {
         LongObjectMap var5 = (LongObjectMap)var1;
         if (this.size != var5.size()) {
            return false;
         } else {
            int var2 = 0;

            while(true) {
               Object[] var3 = this.values;
               if (var2 >= var3.length) {
                  return true;
               }

               Object var4 = var3[var2];
               if (var4 != null) {
                  Object var6 = var5.get(this.keys[var2]);
                  if (var4 == NULL_VALUE) {
                     if (var6 != null) {
                        return false;
                     }
                  } else if (!var4.equals(var6)) {
                     return false;
                  }
               }

               ++var2;
            }
         }
      }
   }

   public V get(long var1) {
      int var3 = this.indexOf(var1);
      Object var4;
      if (var3 == -1) {
         var4 = null;
      } else {
         var4 = toExternal(this.values[var3]);
      }

      return var4;
   }

   public V get(Object var1) {
      return this.get(this.objectToKey(var1));
   }

   public int hashCode() {
      int var2 = this.size;
      long[] var4 = this.keys;
      int var3 = var4.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         var2 ^= hashCode(var4[var1]);
      }

      return var2;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Set<Long> keySet() {
      return this.keySet;
   }

   protected String keyToString(long var1) {
      return Long.toString(var1);
   }

   public V put(long var1, V var3) {
      int var5 = this.hashIndex(var1);
      int var4 = var5;

      do {
         Object[] var7 = this.values;
         if (var7[var4] == null) {
            this.keys[var4] = var1;
            var7[var4] = toInternal(var3);
            this.growSize();
            return null;
         }

         if (this.keys[var4] == var1) {
            Object var6 = var7[var4];
            var7[var4] = toInternal(var3);
            return toExternal(var6);
         }

         var4 = this.probeNext(var4);
      } while(var4 != var5);

      throw new IllegalStateException("Unable to insert");
   }

   public V put(Long var1, V var2) {
      return this.put(this.objectToKey(var1), var2);
   }

   public void putAll(Map<? extends Long, ? extends V> var1) {
      if (var1 instanceof LongObjectHashMap) {
         LongObjectHashMap var5 = (LongObjectHashMap)var1;
         int var2 = 0;

         while(true) {
            Object[] var6 = var5.values;
            if (var2 >= var6.length) {
               return;
            }

            Object var7 = var6[var2];
            if (var7 != null) {
               this.put(var5.keys[var2], var7);
            }

            ++var2;
         }
      } else {
         Iterator var3 = var1.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var4 = (Map.Entry)var3.next();
            this.put((Long)var4.getKey(), var4.getValue());
         }

      }
   }

   public V remove(long var1) {
      int var3 = this.indexOf(var1);
      if (var3 == -1) {
         return null;
      } else {
         Object var4 = this.values[var3];
         this.removeAt(var3);
         return toExternal(var4);
      }
   }

   public V remove(Object var1) {
      return this.remove(this.objectToKey(var1));
   }

   public int size() {
      return this.size;
   }

   public String toString() {
      if (this.isEmpty()) {
         return "{}";
      } else {
         StringBuilder var5 = new StringBuilder(this.size * 4);
         var5.append('{');
         boolean var3 = true;
         int var1 = 0;

         while(true) {
            Object[] var4 = this.values;
            if (var1 >= var4.length) {
               var5.append('}');
               return var5.toString();
            }

            Object var6 = var4[var1];
            boolean var2 = var3;
            if (var6 != null) {
               if (!var3) {
                  var5.append(", ");
               }

               var5.append(this.keyToString(this.keys[var1]));
               var5.append('=');
               if (var6 == this) {
                  var6 = "(this Map)";
               } else {
                  var6 = toExternal(var6);
               }

               var5.append(var6);
               var2 = false;
            }

            ++var1;
            var3 = var2;
         }
      }
   }

   public Collection<V> values() {
      return new AbstractCollection<V>(this) {
         final LongObjectHashMap this$0;

         {
            this.this$0 = var1;
         }

         public Iterator<V> iterator() {
            return new Iterator<V>(this) {
               final LongObjectHashMap<V>.PrimitiveIterator iter;
               final <undefinedtype> this$1;

               {
                  this.this$1 = var1;
                  this.iter = var1.this$0.new PrimitiveIterator(var1.this$0);
               }

               public boolean hasNext() {
                  return this.iter.hasNext();
               }

               public V next() {
                  return this.iter.next().value();
               }

               public void remove() {
                  throw new UnsupportedOperationException();
               }
            };
         }

         public int size() {
            return this.this$0.size;
         }
      };
   }

   private final class EntrySet extends AbstractSet<Map.Entry<Long, V>> {
      final LongObjectHashMap this$0;

      private EntrySet(LongObjectHashMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EntrySet(LongObjectHashMap var1, Object var2) {
         this(var1);
      }

      public Iterator<Map.Entry<Long, V>> iterator() {
         return this.this$0.new MapIterator(this.this$0);
      }

      public int size() {
         return this.this$0.size();
      }
   }

   private final class KeySet extends AbstractSet<Long> {
      final LongObjectHashMap this$0;

      private KeySet(LongObjectHashMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KeySet(LongObjectHashMap var1, Object var2) {
         this(var1);
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(Object var1) {
         return this.this$0.containsKey(var1);
      }

      public Iterator<Long> iterator() {
         return new Iterator<Long>(this) {
            private final Iterator<Map.Entry<Long, V>> iter;
            final KeySet this$1;

            {
               this.this$1 = var1;
               this.iter = var1.this$0.entrySet.iterator();
            }

            public boolean hasNext() {
               return this.iter.hasNext();
            }

            public Long next() {
               return (Long)((Map.Entry)this.iter.next()).getKey();
            }

            public void remove() {
               this.iter.remove();
            }
         };
      }

      public boolean remove(Object var1) {
         boolean var2;
         if (this.this$0.remove(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean retainAll(Collection<?> var1) {
         Iterator var3 = this.this$0.entries().iterator();
         boolean var2 = false;

         while(var3.hasNext()) {
            if (!var1.contains(((LongObjectMap.PrimitiveEntry)var3.next()).key())) {
               var2 = true;
               var3.remove();
            }
         }

         return var2;
      }

      public int size() {
         return this.this$0.size();
      }
   }

   final class MapEntry implements Map.Entry<Long, V> {
      private final int entryIndex;
      final LongObjectHashMap this$0;

      MapEntry(LongObjectHashMap var1, int var2) {
         this.this$0 = var1;
         this.entryIndex = var2;
      }

      private void verifyExists() {
         if (this.this$0.values[this.entryIndex] == null) {
            throw new IllegalStateException("The map entry has been removed");
         }
      }

      public Long getKey() {
         this.verifyExists();
         return this.this$0.keys[this.entryIndex];
      }

      public V getValue() {
         this.verifyExists();
         return LongObjectHashMap.toExternal(this.this$0.values[this.entryIndex]);
      }

      public V setValue(V var1) {
         this.verifyExists();
         Object var2 = LongObjectHashMap.toExternal(this.this$0.values[this.entryIndex]);
         this.this$0.values[this.entryIndex] = LongObjectHashMap.toInternal(var1);
         return var2;
      }
   }

   private final class MapIterator implements Iterator<Map.Entry<Long, V>> {
      private final LongObjectHashMap<V>.PrimitiveIterator iter;
      final LongObjectHashMap this$0;

      private MapIterator(LongObjectHashMap var1) {
         this.this$0 = var1;
         this.iter = var1.new PrimitiveIterator(var1);
      }

      // $FF: synthetic method
      MapIterator(LongObjectHashMap var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         return this.iter.hasNext();
      }

      public Map.Entry<Long, V> next() {
         if (this.hasNext()) {
            this.iter.next();
            return this.this$0.new MapEntry(this.this$0, this.iter.entryIndex);
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         this.iter.remove();
      }
   }

   private final class PrimitiveIterator implements Iterator<LongObjectMap.PrimitiveEntry<V>>, LongObjectMap.PrimitiveEntry<V> {
      private int entryIndex;
      private int nextIndex;
      private int prevIndex;
      final LongObjectHashMap this$0;

      private PrimitiveIterator(LongObjectHashMap var1) {
         this.this$0 = var1;
         this.prevIndex = -1;
         this.nextIndex = -1;
         this.entryIndex = -1;
      }

      // $FF: synthetic method
      PrimitiveIterator(LongObjectHashMap var1, Object var2) {
         this(var1);
      }

      private void scanNext() {
         int var1;
         do {
            var1 = this.nextIndex + 1;
            this.nextIndex = var1;
         } while(var1 != this.this$0.values.length && this.this$0.values[this.nextIndex] == null);

      }

      public boolean hasNext() {
         if (this.nextIndex == -1) {
            this.scanNext();
         }

         boolean var1;
         if (this.nextIndex != this.this$0.values.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public long key() {
         return this.this$0.keys[this.entryIndex];
      }

      public LongObjectMap.PrimitiveEntry<V> next() {
         if (this.hasNext()) {
            this.prevIndex = this.nextIndex;
            this.scanNext();
            this.entryIndex = this.prevIndex;
            return this;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         int var1 = this.prevIndex;
         if (var1 != -1) {
            if (this.this$0.removeAt(var1)) {
               this.nextIndex = this.prevIndex;
            }

            this.prevIndex = -1;
         } else {
            throw new IllegalStateException("next must be called before each remove.");
         }
      }

      public void setValue(V var1) {
         this.this$0.values[this.entryIndex] = LongObjectHashMap.toInternal(var1);
      }

      public V value() {
         return LongObjectHashMap.toExternal(this.this$0.values[this.entryIndex]);
      }
   }
}
