package org.mockito.internal.util.collections;

import java.util.Iterator;
import java.util.LinkedList;

public class IdentitySet {
   private final LinkedList list = new LinkedList();

   public void add(Object var1) {
      this.list.add(var1);
   }

   public boolean contains(Object var1) {
      Iterator var2 = this.list.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(var2.next() != var1);

      return true;
   }
}
