package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class MultiEdgesConnecting<E> extends AbstractSet<E> {
   private final Map<E, ?> outEdgeToNode;
   private final Object targetNode;

   MultiEdgesConnecting(Map<E, ?> var1, Object var2) {
      this.outEdgeToNode = (Map)Preconditions.checkNotNull(var1);
      this.targetNode = Preconditions.checkNotNull(var2);
   }

   public boolean contains(@NullableDecl Object var1) {
      return this.targetNode.equals(this.outEdgeToNode.get(var1));
   }

   public UnmodifiableIterator<E> iterator() {
      return new AbstractIterator<E>(this, this.outEdgeToNode.entrySet().iterator()) {
         final MultiEdgesConnecting this$0;
         final Iterator val$entries;

         {
            this.this$0 = var1;
            this.val$entries = var2;
         }

         protected E computeNext() {
            while(true) {
               if (this.val$entries.hasNext()) {
                  Map.Entry var1 = (Map.Entry)this.val$entries.next();
                  if (!this.this$0.targetNode.equals(var1.getValue())) {
                     continue;
                  }

                  return var1.getKey();
               }

               return this.endOfData();
            }
         }
      };
   }
}
