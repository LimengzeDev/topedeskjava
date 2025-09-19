package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

public class LazyField extends LazyFieldLite {
   private final MessageLite defaultInstance;

   public LazyField(MessageLite var1, ExtensionRegistryLite var2, ByteString var3) {
      super(var2, var3);
      this.defaultInstance = var1;
   }

   public boolean containsDefaultInstance() {
      boolean var1;
      if (!super.containsDefaultInstance() && this.value != this.defaultInstance) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean equals(Object var1) {
      return this.getValue().equals(var1);
   }

   public MessageLite getValue() {
      return this.getValue(this.defaultInstance);
   }

   public int hashCode() {
      return this.getValue().hashCode();
   }

   public String toString() {
      return this.getValue().toString();
   }

   static class LazyEntry<K> implements Map.Entry<K, Object> {
      private Map.Entry<K, LazyField> entry;

      private LazyEntry(Map.Entry<K, LazyField> var1) {
         this.entry = var1;
      }

      // $FF: synthetic method
      LazyEntry(Map.Entry var1, Object var2) {
         this(var1);
      }

      public LazyField getField() {
         return (LazyField)this.entry.getValue();
      }

      public K getKey() {
         return this.entry.getKey();
      }

      public Object getValue() {
         LazyField var1 = (LazyField)this.entry.getValue();
         return var1 == null ? null : var1.getValue();
      }

      public Object setValue(Object var1) {
         if (var1 instanceof MessageLite) {
            return ((LazyField)this.entry.getValue()).setValue((MessageLite)var1);
         } else {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
         }
      }
   }

   static class LazyIterator<K> implements Iterator<Map.Entry<K, Object>> {
      private Iterator<Map.Entry<K, Object>> iterator;

      public LazyIterator(Iterator<Map.Entry<K, Object>> var1) {
         this.iterator = var1;
      }

      public boolean hasNext() {
         return this.iterator.hasNext();
      }

      public Map.Entry<K, Object> next() {
         Map.Entry var1 = (Map.Entry)this.iterator.next();
         return (Map.Entry)(var1.getValue() instanceof LazyField ? new LazyEntry(var1) : var1);
      }

      public void remove() {
         this.iterator.remove();
      }
   }
}
