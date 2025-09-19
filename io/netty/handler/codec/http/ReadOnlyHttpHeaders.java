package io.netty.handler.codec.http;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.util.AsciiString;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public final class ReadOnlyHttpHeaders extends HttpHeaders {
   private final CharSequence[] nameValuePairs;

   public ReadOnlyHttpHeaders(boolean var1, CharSequence... var2) {
      if ((var2.length & 1) == 0) {
         if (var1) {
            validateHeaders(var2);
         }

         this.nameValuePairs = var2;
      } else {
         throw newInvalidArraySizeException();
      }
   }

   private CharSequence get0(CharSequence var1) {
      int var3 = AsciiString.hashCode(var1);
      int var2 = 0;

      while(true) {
         CharSequence[] var4 = this.nameValuePairs;
         if (var2 >= var4.length) {
            return null;
         }

         CharSequence var5 = var4[var2];
         if (AsciiString.hashCode(var5) == var3 && AsciiString.contentEqualsIgnoreCase(var5, var1)) {
            return this.nameValuePairs[var2 + 1];
         }

         var2 += 2;
      }
   }

   private static IllegalArgumentException newInvalidArraySizeException() {
      return new IllegalArgumentException("nameValuePairs must be arrays of [name, value] pairs");
   }

   private static void validateHeaders(CharSequence... var0) {
      for(int var1 = 0; var1 < var0.length; var1 += 2) {
         DefaultHttpHeaders.HttpNameValidator.validateName(var0[var1]);
      }

   }

   public HttpHeaders add(String var1, Iterable<?> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders add(String var1, Object var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders addInt(CharSequence var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders addShort(CharSequence var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders clear() {
      throw new UnsupportedOperationException("read only");
   }

   public boolean contains(String var1) {
      boolean var2;
      if (this.get0(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean contains(String var1, String var2, boolean var3) {
      return this.containsValue(var1, var2, var3);
   }

   public boolean containsValue(CharSequence var1, CharSequence var2, boolean var3) {
      int var4;
      CharSequence[] var5;
      if (var3) {
         var4 = 0;

         while(true) {
            var5 = this.nameValuePairs;
            if (var4 >= var5.length) {
               break;
            }

            if (AsciiString.contentEqualsIgnoreCase(var5[var4], var1) && AsciiString.contentEqualsIgnoreCase(this.nameValuePairs[var4 + 1], var2)) {
               return true;
            }

            var4 += 2;
         }
      } else {
         var4 = 0;

         while(true) {
            var5 = this.nameValuePairs;
            if (var4 >= var5.length) {
               break;
            }

            if (AsciiString.contentEqualsIgnoreCase(var5[var4], var1) && AsciiString.contentEquals(this.nameValuePairs[var4 + 1], var2)) {
               return true;
            }

            var4 += 2;
         }
      }

      return false;
   }

   public List<Map.Entry<String, String>> entries() {
      if (this.isEmpty()) {
         return Collections.emptyList();
      } else {
         ArrayList var2 = new ArrayList(this.size());

         for(int var1 = 0; var1 < this.nameValuePairs.length; var1 += 2) {
            var2.add(new AbstractMap.SimpleImmutableEntry(this.nameValuePairs[var1].toString(), this.nameValuePairs[var1 + 1].toString()));
         }

         return var2;
      }
   }

   public String get(String var1) {
      CharSequence var2 = this.get0(var1);
      if (var2 == null) {
         var1 = null;
      } else {
         var1 = var2.toString();
      }

      return var1;
   }

   public List<String> getAll(String var1) {
      if (this.isEmpty()) {
         return Collections.emptyList();
      } else {
         int var3 = AsciiString.hashCode(var1);
         ArrayList var4 = new ArrayList(4);
         int var2 = 0;

         while(true) {
            CharSequence[] var5 = this.nameValuePairs;
            if (var2 >= var5.length) {
               return var4;
            }

            CharSequence var6 = var5[var2];
            if (AsciiString.hashCode(var6) == var3 && AsciiString.contentEqualsIgnoreCase(var6, var1)) {
               var4.add(this.nameValuePairs[var2 + 1].toString());
            }

            var2 += 2;
         }
      }
   }

   public int getInt(CharSequence var1, int var2) {
      var1 = this.get0(var1);
      if (var1 != null) {
         var2 = CharSequenceValueConverter.INSTANCE.convertToInt(var1);
      }

      return var2;
   }

   public Integer getInt(CharSequence var1) {
      var1 = this.get0(var1);
      Integer var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = CharSequenceValueConverter.INSTANCE.convertToInt(var1);
      }

      return var2;
   }

   public Short getShort(CharSequence var1) {
      var1 = this.get0(var1);
      Short var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = CharSequenceValueConverter.INSTANCE.convertToShort(var1);
      }

      return var2;
   }

   public short getShort(CharSequence var1, short var2) {
      var1 = this.get0(var1);
      if (var1 != null) {
         var2 = CharSequenceValueConverter.INSTANCE.convertToShort(var1);
      }

      return var2;
   }

   public long getTimeMillis(CharSequence var1, long var2) {
      var1 = this.get0(var1);
      if (var1 != null) {
         var2 = CharSequenceValueConverter.INSTANCE.convertToTimeMillis(var1);
      }

      return var2;
   }

   public Long getTimeMillis(CharSequence var1) {
      var1 = this.get0(var1);
      Long var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = CharSequenceValueConverter.INSTANCE.convertToTimeMillis(var1);
      }

      return var2;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.nameValuePairs.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Iterator<Map.Entry<String, String>> iterator() {
      return new ReadOnlyStringIterator(this);
   }

   public Iterator<Map.Entry<CharSequence, CharSequence>> iteratorCharSequence() {
      return new ReadOnlyIterator(this);
   }

   public Set<String> names() {
      if (this.isEmpty()) {
         return Collections.emptySet();
      } else {
         LinkedHashSet var2 = new LinkedHashSet(this.size());
         int var1 = 0;

         while(true) {
            CharSequence[] var3 = this.nameValuePairs;
            if (var1 >= var3.length) {
               return var2;
            }

            var2.add(var3[var1].toString());
            var1 += 2;
         }
      }
   }

   public HttpHeaders remove(String var1) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders set(String var1, Iterable<?> var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders set(String var1, Object var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders setInt(CharSequence var1, int var2) {
      throw new UnsupportedOperationException("read only");
   }

   public HttpHeaders setShort(CharSequence var1, short var2) {
      throw new UnsupportedOperationException("read only");
   }

   public int size() {
      return this.nameValuePairs.length >>> 1;
   }

   public Iterator<CharSequence> valueCharSequenceIterator(CharSequence var1) {
      return new ReadOnlyValueIterator(this, var1);
   }

   public Iterator<String> valueStringIterator(CharSequence var1) {
      return new ReadOnlyStringValueIterator(this, var1);
   }

   private final class ReadOnlyIterator implements Map.Entry<CharSequence, CharSequence>, Iterator<Map.Entry<CharSequence, CharSequence>> {
      private CharSequence key;
      private int nextNameIndex;
      final ReadOnlyHttpHeaders this$0;
      private CharSequence value;

      private ReadOnlyIterator(ReadOnlyHttpHeaders var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ReadOnlyIterator(ReadOnlyHttpHeaders var1, Object var2) {
         this(var1);
      }

      public CharSequence getKey() {
         return this.key;
      }

      public CharSequence getValue() {
         return this.value;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.nextNameIndex != this.this$0.nameValuePairs.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<CharSequence, CharSequence> next() {
         if (this.hasNext()) {
            this.key = this.this$0.nameValuePairs[this.nextNameIndex];
            CharSequence[] var2 = this.this$0.nameValuePairs;
            int var1 = this.nextNameIndex;
            this.value = var2[var1 + 1];
            this.nextNameIndex = var1 + 2;
            return this;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }

      public CharSequence setValue(CharSequence var1) {
         throw new UnsupportedOperationException("read only");
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.key.toString());
         var1.append('=');
         var1.append(this.value.toString());
         return var1.toString();
      }
   }

   private final class ReadOnlyStringIterator implements Map.Entry<String, String>, Iterator<Map.Entry<String, String>> {
      private String key;
      private int nextNameIndex;
      final ReadOnlyHttpHeaders this$0;
      private String value;

      private ReadOnlyStringIterator(ReadOnlyHttpHeaders var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ReadOnlyStringIterator(ReadOnlyHttpHeaders var1, Object var2) {
         this(var1);
      }

      public String getKey() {
         return this.key;
      }

      public String getValue() {
         return this.value;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.nextNameIndex != this.this$0.nameValuePairs.length) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<String, String> next() {
         if (this.hasNext()) {
            this.key = this.this$0.nameValuePairs[this.nextNameIndex].toString();
            this.value = this.this$0.nameValuePairs[this.nextNameIndex + 1].toString();
            this.nextNameIndex += 2;
            return this;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }

      public String setValue(String var1) {
         throw new UnsupportedOperationException("read only");
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.key);
         var1.append('=');
         var1.append(this.value);
         return var1.toString();
      }
   }

   private final class ReadOnlyStringValueIterator implements Iterator<String> {
      private final CharSequence name;
      private final int nameHash;
      private int nextNameIndex;
      final ReadOnlyHttpHeaders this$0;

      ReadOnlyStringValueIterator(ReadOnlyHttpHeaders var1, CharSequence var2) {
         this.this$0 = var1;
         this.name = var2;
         this.nameHash = AsciiString.hashCode(var2);
         this.nextNameIndex = this.findNextValue();
      }

      private int findNextValue() {
         for(int var1 = this.nextNameIndex; var1 < this.this$0.nameValuePairs.length; var1 += 2) {
            CharSequence var2 = this.this$0.nameValuePairs[var1];
            if (this.nameHash == AsciiString.hashCode(var2) && AsciiString.contentEqualsIgnoreCase(this.name, var2)) {
               return var1;
            }
         }

         return -1;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.nextNameIndex != -1) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public String next() {
         if (this.hasNext()) {
            String var1 = this.this$0.nameValuePairs[this.nextNameIndex + 1].toString();
            this.nextNameIndex = this.findNextValue();
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }
   }

   private final class ReadOnlyValueIterator implements Iterator<CharSequence> {
      private final CharSequence name;
      private final int nameHash;
      private int nextNameIndex;
      final ReadOnlyHttpHeaders this$0;

      ReadOnlyValueIterator(ReadOnlyHttpHeaders var1, CharSequence var2) {
         this.this$0 = var1;
         this.name = var2;
         this.nameHash = AsciiString.hashCode(var2);
         this.nextNameIndex = this.findNextValue();
      }

      private int findNextValue() {
         for(int var1 = this.nextNameIndex; var1 < this.this$0.nameValuePairs.length; var1 += 2) {
            CharSequence var2 = this.this$0.nameValuePairs[var1];
            if (this.nameHash == AsciiString.hashCode(var2) && AsciiString.contentEqualsIgnoreCase(this.name, var2)) {
               return var1;
            }
         }

         return -1;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.nextNameIndex != -1) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public CharSequence next() {
         if (this.hasNext()) {
            CharSequence var1 = this.this$0.nameValuePairs[this.nextNameIndex + 1];
            this.nextNameIndex = this.findNextValue();
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("read only");
      }
   }
}
