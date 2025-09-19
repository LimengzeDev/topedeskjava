package androidx.arch.core.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {
   private Entry<K, V> mEnd;
   private WeakHashMap<SupportRemove<K, V>, Boolean> mIterators = new WeakHashMap();
   private int mSize = 0;
   Entry<K, V> mStart;

   public Iterator<Map.Entry<K, V>> descendingIterator() {
      DescendingIterator var1 = new DescendingIterator(this.mEnd, this.mStart);
      this.mIterators.put(var1, false);
      return var1;
   }

   public Map.Entry<K, V> eldest() {
      return this.mStart;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SafeIterableMap)) {
         return false;
      } else {
         SafeIterableMap var3 = (SafeIterableMap)var1;
         if (this.size() != var3.size()) {
            return false;
         } else {
            Iterator var6 = this.iterator();
            Iterator var7 = var3.iterator();

            while(true) {
               if (var6.hasNext() && var7.hasNext()) {
                  Map.Entry var4 = (Map.Entry)var6.next();
                  Object var5 = var7.next();
                  if ((var4 != null || var5 == null) && (var4 == null || var4.equals(var5))) {
                     continue;
                  }

                  return false;
               }

               if (var6.hasNext() || var7.hasNext()) {
                  var2 = false;
               }

               return var2;
            }
         }
      }
   }

   protected Entry<K, V> get(K var1) {
      Entry var2;
      for(var2 = this.mStart; var2 != null && !var2.mKey.equals(var1); var2 = var2.mNext) {
      }

      return var2;
   }

   public int hashCode() {
      Iterator var2 = this.iterator();

      int var1;
      for(var1 = 0; var2.hasNext(); var1 += ((Map.Entry)var2.next()).hashCode()) {
      }

      return var1;
   }

   public Iterator<Map.Entry<K, V>> iterator() {
      AscendingIterator var1 = new AscendingIterator(this.mStart, this.mEnd);
      this.mIterators.put(var1, false);
      return var1;
   }

   public SafeIterableMap<K, V>.IteratorWithAdditions iteratorWithAdditions() {
      IteratorWithAdditions var1 = new IteratorWithAdditions(this);
      this.mIterators.put(var1, false);
      return var1;
   }

   public Map.Entry<K, V> newest() {
      return this.mEnd;
   }

   protected Entry<K, V> put(K var1, V var2) {
      Entry var4 = new Entry(var1, var2);
      ++this.mSize;
      Entry var3 = this.mEnd;
      if (var3 == null) {
         this.mStart = var4;
         this.mEnd = var4;
         return var4;
      } else {
         var3.mNext = var4;
         var4.mPrevious = this.mEnd;
         this.mEnd = var4;
         return var4;
      }
   }

   public V putIfAbsent(K var1, V var2) {
      Entry var3 = this.get(var1);
      if (var3 != null) {
         return var3.mValue;
      } else {
         this.put(var1, var2);
         return null;
      }
   }

   public V remove(K var1) {
      Entry var2 = this.get(var1);
      if (var2 == null) {
         return null;
      } else {
         --this.mSize;
         if (!this.mIterators.isEmpty()) {
            Iterator var3 = this.mIterators.keySet().iterator();

            while(var3.hasNext()) {
               ((SupportRemove)var3.next()).supportRemove(var2);
            }
         }

         if (var2.mPrevious != null) {
            var2.mPrevious.mNext = var2.mNext;
         } else {
            this.mStart = var2.mNext;
         }

         if (var2.mNext != null) {
            var2.mNext.mPrevious = var2.mPrevious;
         } else {
            this.mEnd = var2.mPrevious;
         }

         var2.mNext = null;
         var2.mPrevious = null;
         return var2.mValue;
      }
   }

   public int size() {
      return this.mSize;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("[");
      Iterator var1 = this.iterator();

      while(var1.hasNext()) {
         var2.append(((Map.Entry)var1.next()).toString());
         if (var1.hasNext()) {
            var2.append(", ");
         }
      }

      var2.append("]");
      return var2.toString();
   }

   static class AscendingIterator<K, V> extends ListIterator<K, V> {
      AscendingIterator(Entry<K, V> var1, Entry<K, V> var2) {
         super(var1, var2);
      }

      Entry<K, V> backward(Entry<K, V> var1) {
         return var1.mPrevious;
      }

      Entry<K, V> forward(Entry<K, V> var1) {
         return var1.mNext;
      }
   }

   private static class DescendingIterator<K, V> extends ListIterator<K, V> {
      DescendingIterator(Entry<K, V> var1, Entry<K, V> var2) {
         super(var1, var2);
      }

      Entry<K, V> backward(Entry<K, V> var1) {
         return var1.mNext;
      }

      Entry<K, V> forward(Entry<K, V> var1) {
         return var1.mPrevious;
      }
   }

   static class Entry<K, V> implements Map.Entry<K, V> {
      final K mKey;
      Entry<K, V> mNext;
      Entry<K, V> mPrevious;
      final V mValue;

      Entry(K var1, V var2) {
         this.mKey = var1;
         this.mValue = var2;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof Entry)) {
            return false;
         } else {
            Entry var3 = (Entry)var1;
            if (!this.mKey.equals(var3.mKey) || !this.mValue.equals(var3.mValue)) {
               var2 = false;
            }

            return var2;
         }
      }

      public K getKey() {
         return this.mKey;
      }

      public V getValue() {
         return this.mValue;
      }

      public int hashCode() {
         return this.mKey.hashCode() ^ this.mValue.hashCode();
      }

      public V setValue(V var1) {
         throw new UnsupportedOperationException("An entry modification is not supported");
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.mKey);
         var1.append("=");
         var1.append(this.mValue);
         return var1.toString();
      }
   }

   private class IteratorWithAdditions implements Iterator<Map.Entry<K, V>>, SupportRemove<K, V> {
      private boolean mBeforeStart;
      private Entry<K, V> mCurrent;
      final SafeIterableMap this$0;

      IteratorWithAdditions(SafeIterableMap var1) {
         this.this$0 = var1;
         this.mBeforeStart = true;
      }

      public boolean hasNext() {
         boolean var3 = this.mBeforeStart;
         boolean var2 = true;
         boolean var1 = true;
         if (var3) {
            if (this.this$0.mStart == null) {
               var1 = false;
            }

            return var1;
         } else {
            Entry var4 = this.mCurrent;
            if (var4 != null && var4.mNext != null) {
               var1 = var2;
            } else {
               var1 = false;
            }

            return var1;
         }
      }

      public Map.Entry<K, V> next() {
         if (this.mBeforeStart) {
            this.mBeforeStart = false;
            this.mCurrent = this.this$0.mStart;
         } else {
            Entry var1 = this.mCurrent;
            if (var1 != null) {
               var1 = var1.mNext;
            } else {
               var1 = null;
            }

            this.mCurrent = var1;
         }

         return this.mCurrent;
      }

      public void supportRemove(Entry<K, V> var1) {
         Entry var3 = this.mCurrent;
         if (var1 == var3) {
            var1 = var3.mPrevious;
            this.mCurrent = var1;
            boolean var2;
            if (var1 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            this.mBeforeStart = var2;
         }

      }
   }

   private abstract static class ListIterator<K, V> implements Iterator<Map.Entry<K, V>>, SupportRemove<K, V> {
      Entry<K, V> mExpectedEnd;
      Entry<K, V> mNext;

      ListIterator(Entry<K, V> var1, Entry<K, V> var2) {
         this.mExpectedEnd = var2;
         this.mNext = var1;
      }

      private Entry<K, V> nextNode() {
         Entry var1 = this.mNext;
         Entry var2 = this.mExpectedEnd;
         return var1 != var2 && var2 != null ? this.forward(var1) : null;
      }

      abstract Entry<K, V> backward(Entry<K, V> var1);

      abstract Entry<K, V> forward(Entry<K, V> var1);

      public boolean hasNext() {
         boolean var1;
         if (this.mNext != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<K, V> next() {
         Entry var1 = this.mNext;
         this.mNext = this.nextNode();
         return var1;
      }

      public void supportRemove(Entry<K, V> var1) {
         if (this.mExpectedEnd == var1 && var1 == this.mNext) {
            this.mNext = null;
            this.mExpectedEnd = null;
         }

         Entry var2 = this.mExpectedEnd;
         if (var2 == var1) {
            this.mExpectedEnd = this.backward(var2);
         }

         if (this.mNext == var1) {
            this.mNext = this.nextNode();
         }

      }
   }

   interface SupportRemove<K, V> {
      void supportRemove(Entry<K, V> var1);
   }
}
