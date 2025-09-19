package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

abstract class AbstractProtobufList<E> extends AbstractList<E> implements Internal.ProtobufList<E> {
   protected static final int DEFAULT_CAPACITY = 10;
   private boolean isMutable = true;

   public void add(int var1, E var2) {
      this.ensureIsMutable();
      super.add(var1, var2);
   }

   public boolean add(E var1) {
      this.ensureIsMutable();
      return super.add(var1);
   }

   public boolean addAll(int var1, Collection<? extends E> var2) {
      this.ensureIsMutable();
      return super.addAll(var1, var2);
   }

   public boolean addAll(Collection<? extends E> var1) {
      this.ensureIsMutable();
      return super.addAll(var1);
   }

   public void clear() {
      this.ensureIsMutable();
      super.clear();
   }

   protected void ensureIsMutable() {
      if (!this.isMutable) {
         throw new UnsupportedOperationException();
      }
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof List)) {
         return false;
      } else if (!(var1 instanceof RandomAccess)) {
         return super.equals(var1);
      } else {
         List var4 = (List)var1;
         int var3 = this.size();
         if (var3 != var4.size()) {
            return false;
         } else {
            for(int var2 = 0; var2 < var3; ++var2) {
               if (!this.get(var2).equals(var4.get(var2))) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int hashCode() {
      int var3 = this.size();
      int var2 = 1;

      for(int var1 = 0; var1 < var3; ++var1) {
         var2 = var2 * 31 + this.get(var1).hashCode();
      }

      return var2;
   }

   public boolean isModifiable() {
      return this.isMutable;
   }

   public final void makeImmutable() {
      this.isMutable = false;
   }

   public E remove(int var1) {
      this.ensureIsMutable();
      return super.remove(var1);
   }

   public boolean remove(Object var1) {
      this.ensureIsMutable();
      int var2 = this.indexOf(var1);
      if (var2 == -1) {
         return false;
      } else {
         this.remove(var2);
         return true;
      }
   }

   public boolean removeAll(Collection<?> var1) {
      this.ensureIsMutable();
      return super.removeAll(var1);
   }

   public boolean retainAll(Collection<?> var1) {
      this.ensureIsMutable();
      return super.retainAll(var1);
   }

   public E set(int var1, E var2) {
      this.ensureIsMutable();
      return super.set(var1, var2);
   }
}
