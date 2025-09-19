package io.netty.handler.codec;

import io.netty.util.internal.ObjectUtil;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class HeadersUtils {
   private HeadersUtils() {
   }

   public static <K, V> List<String> getAllAsString(Headers<K, V, ?> var0, K var1) {
      return new AbstractList<String>(var0.getAll(var1)) {
         final List val$allNames;

         {
            this.val$allNames = var1;
         }

         public String get(int var1) {
            Object var2 = this.val$allNames.get(var1);
            String var3;
            if (var2 != null) {
               var3 = var2.toString();
            } else {
               var3 = null;
            }

            return var3;
         }

         public int size() {
            return this.val$allNames.size();
         }
      };
   }

   public static <K, V> String getAsString(Headers<K, V, ?> var0, K var1) {
      Object var2 = var0.get(var1);
      String var3;
      if (var2 != null) {
         var3 = var2.toString();
      } else {
         var3 = null;
      }

      return var3;
   }

   public static Iterator<Map.Entry<String, String>> iteratorAsString(Iterable<Map.Entry<CharSequence, CharSequence>> var0) {
      return new StringEntryIterator(var0.iterator());
   }

   public static Set<String> namesAsString(Headers<CharSequence, CharSequence, ?> var0) {
      return new CharSequenceDelegatingStringSet(var0.names());
   }

   public static <K, V> String toString(Class<?> var0, Iterator<Map.Entry<K, V>> var1, int var2) {
      String var4 = var0.getSimpleName();
      if (var2 == 0) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var4);
         var6.append("[]");
         return var6.toString();
      } else {
         StringBuilder var3 = new StringBuilder(var4.length() + 2 + var2 * 20);
         var3.append(var4);
         var3.append('[');

         while(var1.hasNext()) {
            Map.Entry var5 = (Map.Entry)var1.next();
            var3.append(var5.getKey());
            var3.append(": ");
            var3.append(var5.getValue());
            var3.append(", ");
         }

         var3.setLength(var3.length() - 2);
         var3.append(']');
         return var3.toString();
      }
   }

   private static final class CharSequenceDelegatingStringSet extends DelegatingStringSet<CharSequence> {
      CharSequenceDelegatingStringSet(Set<CharSequence> var1) {
         super(var1);
      }

      public boolean add(String var1) {
         return this.allNames.add(var1);
      }

      public boolean addAll(Collection<? extends String> var1) {
         return this.allNames.addAll(var1);
      }
   }

   private abstract static class DelegatingStringSet<T> extends AbstractCollection<String> implements Set<String> {
      protected final Set<T> allNames;

      DelegatingStringSet(Set<T> var1) {
         this.allNames = (Set)ObjectUtil.checkNotNull(var1, "allNames");
      }

      public void clear() {
         this.allNames.clear();
      }

      public boolean contains(Object var1) {
         return this.allNames.contains(var1.toString());
      }

      public boolean isEmpty() {
         return this.allNames.isEmpty();
      }

      public Iterator<String> iterator() {
         return new StringIterator(this.allNames.iterator());
      }

      public boolean remove(Object var1) {
         return this.allNames.remove(var1);
      }

      public int size() {
         return this.allNames.size();
      }
   }

   private static final class StringEntry implements Map.Entry<String, String> {
      private final Map.Entry<CharSequence, CharSequence> entry;
      private String name;
      private String value;

      StringEntry(Map.Entry<CharSequence, CharSequence> var1) {
         this.entry = var1;
      }

      public String getKey() {
         if (this.name == null) {
            this.name = ((CharSequence)this.entry.getKey()).toString();
         }

         return this.name;
      }

      public String getValue() {
         if (this.value == null && this.entry.getValue() != null) {
            this.value = ((CharSequence)this.entry.getValue()).toString();
         }

         return this.value;
      }

      public String setValue(String var1) {
         String var2 = this.getValue();
         this.entry.setValue(var1);
         return var2;
      }

      public String toString() {
         return this.entry.toString();
      }
   }

   private static final class StringEntryIterator implements Iterator<Map.Entry<String, String>> {
      private final Iterator<Map.Entry<CharSequence, CharSequence>> iter;

      StringEntryIterator(Iterator<Map.Entry<CharSequence, CharSequence>> var1) {
         this.iter = var1;
      }

      public boolean hasNext() {
         return this.iter.hasNext();
      }

      public Map.Entry<String, String> next() {
         return new StringEntry((Map.Entry)this.iter.next());
      }

      public void remove() {
         this.iter.remove();
      }
   }

   private static final class StringIterator<T> implements Iterator<String> {
      private final Iterator<T> iter;

      StringIterator(Iterator<T> var1) {
         this.iter = var1;
      }

      public boolean hasNext() {
         return this.iter.hasNext();
      }

      public String next() {
         Object var1 = this.iter.next();
         String var2;
         if (var1 != null) {
            var2 = var1.toString();
         } else {
            var2 = null;
         }

         return var2;
      }

      public void remove() {
         this.iter.remove();
      }
   }
}
