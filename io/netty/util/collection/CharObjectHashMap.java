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

public class CharObjectHashMap<V> implements CharObjectMap<V> {
   static final boolean $assertionsDisabled = false;
   public static final int DEFAULT_CAPACITY = 8;
   public static final float DEFAULT_LOAD_FACTOR = 0.5F;
   private static final Object NULL_VALUE = new Object();
   private final Iterable<CharObjectMap.PrimitiveEntry<V>> entries;
   private final Set<Map.Entry<Character, V>> entrySet;
   private final Set<Character> keySet;
   private char[] keys;
   private final float loadFactor;
   private int mask;
   private int maxSize;
   private int size;
   private V[] values;

   public CharObjectHashMap() {
      this(8, 0.5F);
   }

   public CharObjectHashMap(int var1) {
      this(var1, 0.5F);
   }

   public CharObjectHashMap(int var1, float var2) {
      this.keySet = new KeySet(this);
      this.entrySet = new EntrySet(this);
      this.entries = new Iterable<CharObjectMap.PrimitiveEntry<V>>(this) {
         final CharObjectHashMap this$0;

         {
            this.this$0 = var1;
         }

         public Iterator<CharObjectMap.PrimitiveEntry<V>> iterator() {
            return this.this$0.new PrimitiveIterator(this.this$0);
         }
      };
      if (!(var2 <= 0.0F) && !(var2 > 1.0F)) {
         this.loadFactor = var2;
         var1 = MathUtil.safeFindNextPositivePowerOfTwo(var1);
         this.mask = var1 - 1;
         this.keys = new char[var1];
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
         char[] var2 = this.keys;
         if (var2.length == Integer.MAX_VALUE) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Max capacity reached at size=");
            var3.append(this.size);
            throw new IllegalStateException(var3.toString());
         }

         this.rehash(var2.length << 1);
      }

   }

   private static int hashCode(char var0) {
      return var0;
   }

   private int hashIndex(char var1) {
      return hashCode(var1) & this.mask;
   }

   private int indexOf(char var1) {
      int var3 = this.hashIndex(var1);
      int var2 = var3;

      while(this.values[var2] != null) {
         if (var1 == this.keys[var2]) {
            return var2;
         }

         int var4 = this.probeNext(var2);
         var2 = var4;
         if (var4 == var3) {
            return -1;
         }
      }

      return -1;
   }

   private char objectToKey(Object var1) {
      return (Character)var1;
   }

   private int probeNext(int var1) {
      return var1 + 1 & this.mask;
   }

   private void rehash(int var1) {
      char[] var6 = this.keys;
      Object[] var4 = this.values;
      this.keys = new char[var1];
      this.values = (Object[])(new Object[var1]);
      this.maxSize = this.calcMaxSize(var1);
      this.mask = var1 - 1;

      for(var1 = 0; var1 < var4.length; ++var1) {
         Object var7 = var4[var1];
         if (var7 != null) {
            char var2 = var6[var1];
            int var3 = this.hashIndex(var2);

            while(true) {
               Object[] var5 = this.values;
               if (var5[var3] == null) {
                  this.keys[var3] = var2;
                  var5[var3] = var7;
                  break;
               }

               var3 = this.probeNext(var3);
            }
         }
      }

   }

   private boolean removeAt(int var1) {
      int var3 = this.size;
      boolean var7 = true;
      this.size = var3 - 1;
      this.keys[var1] = 0;
      this.values[var1] = null;
      var3 = this.probeNext(var1);
      Object var8 = this.values[var3];

      int var4;
      int var5;
      for(var4 = var1; var8 != null; var4 = var5) {
         label38: {
            char var2 = this.keys[var3];
            int var6 = this.hashIndex(var2);
            if (var3 >= var6 || var6 > var4 && var4 > var3) {
               var5 = var4;
               if (var6 > var4) {
                  break label38;
               }

               var5 = var4;
               if (var4 > var3) {
                  break label38;
               }
            }

            char[] var9 = this.keys;
            var9[var4] = var2;
            Object[] var10 = this.values;
            var10[var4] = var8;
            var9[var3] = 0;
            var10[var3] = null;
            var5 = var3;
         }

         Object[] var11 = this.values;
         var3 = this.probeNext(var3);
         var8 = var11[var3];
      }

      if (var4 == var1) {
         var7 = false;
      }

      return var7;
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
      Arrays.fill(this.keys, '\u0000');
      Arrays.fill(this.values, (Object)null);
      this.size = 0;
   }

   public boolean containsKey(char var1) {
      boolean var2;
      if (this.indexOf(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean containsKey(Object var1) {
      return this.containsKey(this.objectToKey(var1));
   }

   public boolean containsValue(Object var1) {
      Object var5 = toInternal(var1);
      Object[] var4 = this.values;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1 = var4[var2];
         if (var1 != null && var1.equals(var5)) {
            return true;
         }
      }

      return false;
   }

   public Iterable<CharObjectMap.PrimitiveEntry<V>> entries() {
      return this.entries;
   }

   public Set<Map.Entry<Character, V>> entrySet() {
      return this.entrySet;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CharObjectMap)) {
         return false;
      } else {
         CharObjectMap var5 = (CharObjectMap)var1;
         if (this.size != var5.size()) {
            return false;
         } else {
            int var2 = 0;

            while(true) {
               Object[] var3 = this.values;
               if (var2 >= var3.length) {
                  return true;
               }

               Object var6 = var3[var2];
               if (var6 != null) {
                  Object var4 = var5.get(this.keys[var2]);
                  if (var6 == NULL_VALUE) {
                     if (var4 != null) {
                        return false;
                     }
                  } else if (!var6.equals(var4)) {
                     return false;
                  }
               }

               ++var2;
            }
         }
      }
   }

   public V get(char var1) {
      int var2 = this.indexOf(var1);
      Object var3;
      if (var2 == -1) {
         var3 = null;
      } else {
         var3 = toExternal(this.values[var2]);
      }

      return var3;
   }

   public V get(Object var1) {
      return this.get(this.objectToKey(var1));
   }

   public int hashCode() {
      int var2 = this.size;
      char[] var4 = this.keys;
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

   public Set<Character> keySet() {
      return this.keySet;
   }

   protected String keyToString(char var1) {
      return Character.toString(var1);
   }

   public V put(char var1, V var2) {
      int var4 = this.hashIndex(var1);
      int var3 = var4;

      do {
         Object[] var5 = this.values;
         if (var5[var3] == null) {
            this.keys[var3] = var1;
            var5[var3] = toInternal(var2);
            this.growSize();
            return null;
         }

         if (this.keys[var3] == var1) {
            Object var6 = var5[var3];
            var5[var3] = toInternal(var2);
            return toExternal(var6);
         }

         var3 = this.probeNext(var3);
      } while(var3 != var4);

      throw new IllegalStateException("Unable to insert");
   }

   public V put(Character var1, V var2) {
      return this.put(this.objectToKey(var1), var2);
   }

   public void putAll(Map<? extends Character, ? extends V> var1) {
      if (var1 instanceof CharObjectHashMap) {
         CharObjectHashMap var5 = (CharObjectHashMap)var1;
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
            this.put((Character)var4.getKey(), var4.getValue());
         }

      }
   }

   public V remove(char var1) {
      int var2 = this.indexOf(var1);
      if (var2 == -1) {
         return null;
      } else {
         Object var3 = this.values[var2];
         this.removeAt(var2);
         return toExternal(var3);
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
         final CharObjectHashMap this$0;

         {
            this.this$0 = var1;
         }

         public Iterator<V> iterator() {
            return new Iterator<V>(this) {
               final CharObjectHashMap<V>.PrimitiveIterator iter;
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

   private final class EntrySet extends AbstractSet<Map.Entry<Character, V>> {
      final CharObjectHashMap this$0;

      private EntrySet(CharObjectHashMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EntrySet(CharObjectHashMap var1, Object var2) {
         this(var1);
      }

      public Iterator<Map.Entry<Character, V>> iterator() {
         return this.this$0.new MapIterator(this.this$0);
      }

      public int size() {
         return this.this$0.size();
      }
   }

   private final class KeySet extends AbstractSet<Character> {
      final CharObjectHashMap this$0;

      private KeySet(CharObjectHashMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KeySet(CharObjectHashMap var1, Object var2) {
         this(var1);
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(Object var1) {
         return this.this$0.containsKey(var1);
      }

      public Iterator<Character> iterator() {
         return new Iterator<Character>(this) {
            private final Iterator<Map.Entry<Character, V>> iter;
            final KeySet this$1;

            {
               this.this$1 = var1;
               this.iter = var1.this$0.entrySet.iterator();
            }

            public boolean hasNext() {
               return this.iter.hasNext();
            }

            public Character next() {
               return (Character)((Map.Entry)this.iter.next()).getKey();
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
            if (!var1.contains(((CharObjectMap.PrimitiveEntry)var3.next()).key())) {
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

   final class MapEntry implements Map.Entry<Character, V> {
      private final int entryIndex;
      final CharObjectHashMap this$0;

      MapEntry(CharObjectHashMap var1, int var2) {
         this.this$0 = var1;
         this.entryIndex = var2;
      }

      private void verifyExists() {
         if (this.this$0.values[this.entryIndex] == null) {
            throw new IllegalStateException("The map entry has been removed");
         }
      }

      public Character getKey() {
         this.verifyExists();
         return this.this$0.keys[this.entryIndex];
      }

      public V getValue() {
         this.verifyExists();
         return CharObjectHashMap.toExternal(this.this$0.values[this.entryIndex]);
      }

      public V setValue(V var1) {
         this.verifyExists();
         Object var2 = CharObjectHashMap.toExternal(this.this$0.values[this.entryIndex]);
         this.this$0.values[this.entryIndex] = CharObjectHashMap.toInternal(var1);
         return var2;
      }
   }

   private final class MapIterator implements Iterator<Map.Entry<Character, V>> {
      private final CharObjectHashMap<V>.PrimitiveIterator iter;
      final CharObjectHashMap this$0;

      private MapIterator(CharObjectHashMap var1) {
         this.this$0 = var1;
         this.iter = var1.new PrimitiveIterator(var1);
      }

      // $FF: synthetic method
      MapIterator(CharObjectHashMap var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         return this.iter.hasNext();
      }

      public Map.Entry<Character, V> next() {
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

   private final class PrimitiveIterator implements Iterator<CharObjectMap.PrimitiveEntry<V>>, CharObjectMap.PrimitiveEntry<V> {
      private int entryIndex;
      private int nextIndex;
      private int prevIndex;
      final CharObjectHashMap this$0;

      private PrimitiveIterator(CharObjectHashMap var1) {
         this.this$0 = var1;
         this.prevIndex = -1;
         this.nextIndex = -1;
         this.entryIndex = -1;
      }

      // $FF: synthetic method
      PrimitiveIterator(CharObjectHashMap var1, Object var2) {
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

      public char key() {
         return this.this$0.keys[this.entryIndex];
      }

      public CharObjectMap.PrimitiveEntry<V> next() {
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
         this.this$0.values[this.entryIndex] = CharObjectHashMap.toInternal(var1);
      }

      public V value() {
         return CharObjectHashMap.toExternal(this.this$0.values[this.entryIndex]);
      }
   }
}
