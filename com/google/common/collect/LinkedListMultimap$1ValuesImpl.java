package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;
import java.util.Map;

class LinkedListMultimap$1ValuesImpl extends AbstractSequentialList<V> {
   final LinkedListMultimap this$0;

   LinkedListMultimap$1ValuesImpl(LinkedListMultimap var1) {
      this.this$0 = var1;
   }

   public ListIterator<V> listIterator(int var1) {
      LinkedListMultimap.NodeIterator var2 = this.this$0.new NodeIterator(var1);
      return new TransformedListIterator<Map.Entry<K, V>, V>(this, var2, var2) {
         final LinkedListMultimap$1ValuesImpl this$1;
         final LinkedListMultimap.NodeIterator val$nodeItr;

         {
            this.this$1 = var1;
            this.val$nodeItr = var3;
         }

         public void set(V var1) {
            this.val$nodeItr.setValue(var1);
         }

         V transform(Map.Entry<K, V> var1) {
            return var1.getValue();
         }
      };
   }

   public int size() {
      return LinkedListMultimap.access$900(this.this$0);
   }
}
