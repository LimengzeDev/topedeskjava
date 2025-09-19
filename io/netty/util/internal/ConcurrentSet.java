package io.netty.util.internal;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;

public final class ConcurrentSet<E> extends AbstractSet<E> implements Serializable {
   private static final long serialVersionUID = -6761513279741915432L;
   private final ConcurrentMap<E, Boolean> map = PlatformDependent.newConcurrentHashMap();

   public boolean add(E var1) {
      boolean var2;
      if (this.map.putIfAbsent(var1, Boolean.TRUE) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void clear() {
      this.map.clear();
   }

   public boolean contains(Object var1) {
      return this.map.containsKey(var1);
   }

   public Iterator<E> iterator() {
      return this.map.keySet().iterator();
   }

   public boolean remove(Object var1) {
      boolean var2;
      if (this.map.remove(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int size() {
      return this.map.size();
   }
}
