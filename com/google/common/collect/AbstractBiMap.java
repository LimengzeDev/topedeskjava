package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class AbstractBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {
   private static final long serialVersionUID = 0L;
   @MonotonicNonNullDecl
   private transient Map<K, V> delegate;
   @MonotonicNonNullDecl
   private transient Set<Map.Entry<K, V>> entrySet;
   @MonotonicNonNullDecl
   transient AbstractBiMap<V, K> inverse;
   @MonotonicNonNullDecl
   private transient Set<K> keySet;
   @MonotonicNonNullDecl
   private transient Set<V> valueSet;

   private AbstractBiMap(Map<K, V> var1, AbstractBiMap<V, K> var2) {
      this.delegate = var1;
      this.inverse = var2;
   }

   // $FF: synthetic method
   AbstractBiMap(Map var1, AbstractBiMap var2, Object var3) {
      this(var1, var2);
   }

   AbstractBiMap(Map<K, V> var1, Map<V, K> var2) {
      this.setDelegates(var1, var2);
   }

   private V putInBothMaps(@NullableDecl K var1, @NullableDecl V var2, boolean var3) {
      this.checkKey(var1);
      this.checkValue(var2);
      boolean var4 = this.containsKey(var1);
      if (var4 && Objects.equal(var2, this.get(var1))) {
         return var2;
      } else {
         if (var3) {
            this.inverse().remove(var2);
         } else {
            Preconditions.checkArgument(this.containsValue(var2) ^ true, "value already present: %s", var2);
         }

         Object var5 = this.delegate.put(var1, var2);
         this.updateInverseMap(var1, var4, var5, var2);
         return var5;
      }
   }

   private V removeFromBothMaps(Object var1) {
      var1 = this.delegate.remove(var1);
      this.removeFromInverseMap(var1);
      return var1;
   }

   private void removeFromInverseMap(V var1) {
      this.inverse.delegate.remove(var1);
   }

   private void updateInverseMap(K var1, boolean var2, V var3, V var4) {
      if (var2) {
         this.removeFromInverseMap(var3);
      }

      this.inverse.delegate.put(var4, var1);
   }

   K checkKey(@NullableDecl K var1) {
      return var1;
   }

   V checkValue(@NullableDecl V var1) {
      return var1;
   }

   public void clear() {
      this.delegate.clear();
      this.inverse.delegate.clear();
   }

   public boolean containsValue(@NullableDecl Object var1) {
      return this.inverse.containsKey(var1);
   }

   protected Map<K, V> delegate() {
      return this.delegate;
   }

   public Set<Map.Entry<K, V>> entrySet() {
      Set var2 = this.entrySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new EntrySet(this);
         this.entrySet = (Set)var1;
      }

      return (Set)var1;
   }

   Iterator<Map.Entry<K, V>> entrySetIterator() {
      return new Iterator<Map.Entry<K, V>>(this, this.delegate.entrySet().iterator()) {
         @NullableDecl
         Map.Entry<K, V> entry;
         final AbstractBiMap this$0;
         final Iterator val$iterator;

         {
            this.this$0 = var1;
            this.val$iterator = var2;
         }

         public boolean hasNext() {
            return this.val$iterator.hasNext();
         }

         public Map.Entry<K, V> next() {
            Map.Entry var1 = (Map.Entry)this.val$iterator.next();
            this.entry = var1;
            return this.this$0.new BiMapEntry(this.this$0, var1);
         }

         public void remove() {
            boolean var1;
            if (this.entry != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            CollectPreconditions.checkRemove(var1);
            Object var2 = this.entry.getValue();
            this.val$iterator.remove();
            this.this$0.removeFromInverseMap(var2);
            this.entry = null;
         }
      };
   }

   public V forcePut(@NullableDecl K var1, @NullableDecl V var2) {
      return this.putInBothMaps(var1, var2, true);
   }

   public BiMap<V, K> inverse() {
      return this.inverse;
   }

   public Set<K> keySet() {
      Set var2 = this.keySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new KeySet(this);
         this.keySet = (Set)var1;
      }

      return (Set)var1;
   }

   AbstractBiMap<V, K> makeInverse(Map<V, K> var1) {
      return new Inverse(var1, this);
   }

   public V put(@NullableDecl K var1, @NullableDecl V var2) {
      return this.putInBothMaps(var1, var2, false);
   }

   public void putAll(Map<? extends K, ? extends V> var1) {
      Iterator var2 = var1.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         this.put(var3.getKey(), var3.getValue());
      }

   }

   public V remove(@NullableDecl Object var1) {
      if (this.containsKey(var1)) {
         var1 = this.removeFromBothMaps(var1);
      } else {
         var1 = null;
      }

      return var1;
   }

   void setDelegates(Map<K, V> var1, Map<V, K> var2) {
      Map var5 = this.delegate;
      boolean var4 = true;
      boolean var3;
      if (var5 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      if (this.inverse == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      Preconditions.checkArgument(var1.isEmpty());
      Preconditions.checkArgument(var2.isEmpty());
      if (var1 != var2) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      this.delegate = var1;
      this.inverse = this.makeInverse(var2);
   }

   void setInverse(AbstractBiMap<V, K> var1) {
      this.inverse = var1;
   }

   public Set<V> values() {
      Set var2 = this.valueSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new ValueSet(this);
         this.valueSet = (Set)var1;
      }

      return (Set)var1;
   }

   class BiMapEntry extends ForwardingMapEntry<K, V> {
      private final Map.Entry<K, V> delegate;
      final AbstractBiMap this$0;

      BiMapEntry(AbstractBiMap var1, Map.Entry var2) {
         this.this$0 = var1;
         this.delegate = var2;
      }

      protected Map.Entry<K, V> delegate() {
         return this.delegate;
      }

      public V setValue(V var1) {
         this.this$0.checkValue(var1);
         Preconditions.checkState(this.this$0.entrySet().contains(this), "entry no longer in map");
         if (Objects.equal(var1, this.getValue())) {
            return var1;
         } else {
            Preconditions.checkArgument(this.this$0.containsValue(var1) ^ true, "value already present: %s", var1);
            Object var2 = this.delegate.setValue(var1);
            Preconditions.checkState(Objects.equal(var1, this.this$0.get(this.getKey())), "entry no longer in map");
            this.this$0.updateInverseMap(this.getKey(), true, var2, var1);
            return var2;
         }
      }
   }

   private class EntrySet extends ForwardingSet<Map.Entry<K, V>> {
      final Set<Map.Entry<K, V>> esDelegate;
      final AbstractBiMap this$0;

      private EntrySet(AbstractBiMap var1) {
         this.this$0 = var1;
         this.esDelegate = var1.delegate.entrySet();
      }

      // $FF: synthetic method
      EntrySet(AbstractBiMap var1, Object var2) {
         this(var1);
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(Object var1) {
         return Maps.containsEntryImpl(this.delegate(), var1);
      }

      public boolean containsAll(Collection<?> var1) {
         return this.standardContainsAll(var1);
      }

      protected Set<Map.Entry<K, V>> delegate() {
         return this.esDelegate;
      }

      public Iterator<Map.Entry<K, V>> iterator() {
         return this.this$0.entrySetIterator();
      }

      public boolean remove(Object var1) {
         if (!this.esDelegate.contains(var1)) {
            return false;
         } else {
            Map.Entry var2 = (Map.Entry)var1;
            this.this$0.inverse.delegate.remove(var2.getValue());
            this.esDelegate.remove(var2);
            return true;
         }
      }

      public boolean removeAll(Collection<?> var1) {
         return this.standardRemoveAll(var1);
      }

      public boolean retainAll(Collection<?> var1) {
         return this.standardRetainAll(var1);
      }

      public Object[] toArray() {
         return this.standardToArray();
      }

      public <T> T[] toArray(T[] var1) {
         return this.standardToArray(var1);
      }
   }

   static class Inverse<K, V> extends AbstractBiMap<K, V> {
      private static final long serialVersionUID = 0L;

      Inverse(Map<K, V> var1, AbstractBiMap<V, K> var2) {
         super(var1, var2, null);
      }

      private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         var1.defaultReadObject();
         this.setInverse((AbstractBiMap)var1.readObject());
      }

      private void writeObject(ObjectOutputStream var1) throws IOException {
         var1.defaultWriteObject();
         var1.writeObject(this.inverse());
      }

      K checkKey(K var1) {
         return this.inverse.checkValue(var1);
      }

      V checkValue(V var1) {
         return this.inverse.checkKey(var1);
      }

      Object readResolve() {
         return this.inverse().inverse();
      }
   }

   private class KeySet extends ForwardingSet<K> {
      final AbstractBiMap this$0;

      private KeySet(AbstractBiMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KeySet(AbstractBiMap var1, Object var2) {
         this(var1);
      }

      public void clear() {
         this.this$0.clear();
      }

      protected Set<K> delegate() {
         return this.this$0.delegate.keySet();
      }

      public Iterator<K> iterator() {
         return Maps.keyIterator(this.this$0.entrySet().iterator());
      }

      public boolean remove(Object var1) {
         if (!this.contains(var1)) {
            return false;
         } else {
            this.this$0.removeFromBothMaps(var1);
            return true;
         }
      }

      public boolean removeAll(Collection<?> var1) {
         return this.standardRemoveAll(var1);
      }

      public boolean retainAll(Collection<?> var1) {
         return this.standardRetainAll(var1);
      }
   }

   private class ValueSet extends ForwardingSet<V> {
      final AbstractBiMap this$0;
      final Set<V> valuesDelegate;

      private ValueSet(AbstractBiMap var1) {
         this.this$0 = var1;
         this.valuesDelegate = var1.inverse.keySet();
      }

      // $FF: synthetic method
      ValueSet(AbstractBiMap var1, Object var2) {
         this(var1);
      }

      protected Set<V> delegate() {
         return this.valuesDelegate;
      }

      public Iterator<V> iterator() {
         return Maps.valueIterator(this.this$0.entrySet().iterator());
      }

      public Object[] toArray() {
         return this.standardToArray();
      }

      public <T> T[] toArray(T[] var1) {
         return this.standardToArray(var1);
      }

      public String toString() {
         return this.standardToString();
      }
   }
}
