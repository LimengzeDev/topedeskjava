package org.jsoup.helper;

import java.util.ArrayList;
import java.util.Collection;

public abstract class ChangeNotifyingArrayList<E> extends ArrayList<E> {
   public ChangeNotifyingArrayList(int var1) {
      super(var1);
   }

   public void add(int var1, E var2) {
      this.onContentsChanged();
      super.add(var1, var2);
   }

   public boolean add(E var1) {
      this.onContentsChanged();
      return super.add(var1);
   }

   public boolean addAll(int var1, Collection<? extends E> var2) {
      this.onContentsChanged();
      return super.addAll(var1, var2);
   }

   public boolean addAll(Collection<? extends E> var1) {
      this.onContentsChanged();
      return super.addAll(var1);
   }

   public void clear() {
      this.onContentsChanged();
      super.clear();
   }

   public abstract void onContentsChanged();

   public E remove(int var1) {
      this.onContentsChanged();
      return super.remove(var1);
   }

   public boolean remove(Object var1) {
      this.onContentsChanged();
      return super.remove(var1);
   }

   public boolean removeAll(Collection<?> var1) {
      this.onContentsChanged();
      return super.removeAll(var1);
   }

   protected void removeRange(int var1, int var2) {
      this.onContentsChanged();
      super.removeRange(var1, var2);
   }

   public boolean retainAll(Collection<?> var1) {
      this.onContentsChanged();
      return super.retainAll(var1);
   }

   public E set(int var1, E var2) {
      this.onContentsChanged();
      return super.set(var1, var2);
   }
}
