package io.netty.channel.nio;

import java.nio.channels.SelectionKey;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

final class SelectedSelectionKeySet extends AbstractSet<SelectionKey> {
   SelectionKey[] keys = new SelectionKey[1024];
   int size;

   private void increaseCapacity() {
      SelectionKey[] var1 = this.keys;
      SelectionKey[] var2 = new SelectionKey[var1.length << 1];
      System.arraycopy(var1, 0, var2, 0, this.size);
      this.keys = var2;
   }

   public boolean add(SelectionKey var1) {
      if (var1 == null) {
         return false;
      } else {
         SelectionKey[] var4 = this.keys;
         int var3 = this.size;
         int var2 = var3 + 1;
         this.size = var2;
         var4[var3] = var1;
         if (var2 == var4.length) {
            this.increaseCapacity();
         }

         return true;
      }
   }

   public boolean contains(Object var1) {
      return false;
   }

   public Iterator<SelectionKey> iterator() {
      throw new UnsupportedOperationException();
   }

   public boolean remove(Object var1) {
      return false;
   }

   void reset() {
      this.reset(0);
   }

   void reset(int var1) {
      Arrays.fill(this.keys, var1, this.size, (Object)null);
      this.size = 0;
   }

   public int size() {
      return this.size;
   }
}
