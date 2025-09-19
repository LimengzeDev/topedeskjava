package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class DirectedGraphConnections<N, V> implements GraphConnections<N, V> {
   private static final Object PRED = new Object();
   private final Map<N, Object> adjacentNodeValues;
   private int predecessorCount;
   private int successorCount;

   private DirectedGraphConnections(Map<N, Object> var1, int var2, int var3) {
      this.adjacentNodeValues = (Map)Preconditions.checkNotNull(var1);
      this.predecessorCount = Graphs.checkNonNegative(var2);
      this.successorCount = Graphs.checkNonNegative(var3);
      boolean var4;
      if (var2 <= var1.size() && var3 <= var1.size()) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkState(var4);
   }

   private static boolean isPredecessor(@NullableDecl Object var0) {
      boolean var1;
      if (var0 != PRED && !(var0 instanceof PredAndSucc)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isSuccessor(@NullableDecl Object var0) {
      boolean var1;
      if (var0 != PRED && var0 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static <N, V> DirectedGraphConnections<N, V> of() {
      return new DirectedGraphConnections(new HashMap(4, 1.0F), 0, 0);
   }

   static <N, V> DirectedGraphConnections<N, V> ofImmutable(Set<N> var0, Map<N, V> var1) {
      HashMap var3 = new HashMap();
      var3.putAll(var1);
      Iterator var5 = var0.iterator();

      while(var5.hasNext()) {
         Object var2 = var5.next();
         Object var4 = var3.put(var2, PRED);
         if (var4 != null) {
            var3.put(var2, new PredAndSucc(var4));
         }
      }

      return new DirectedGraphConnections(ImmutableMap.copyOf((Map)var3), var0.size(), var1.size());
   }

   public void addPredecessor(N var1, V var2) {
      Map var4 = this.adjacentNodeValues;
      var2 = PRED;
      Object var5 = var4.put(var1, var2);
      int var3;
      if (var5 == null) {
         var3 = this.predecessorCount + 1;
         this.predecessorCount = var3;
         Graphs.checkPositive(var3);
      } else if (var5 instanceof PredAndSucc) {
         this.adjacentNodeValues.put(var1, var5);
      } else if (var5 != var2) {
         this.adjacentNodeValues.put(var1, new PredAndSucc(var5));
         var3 = this.predecessorCount + 1;
         this.predecessorCount = var3;
         Graphs.checkPositive(var3);
      }

   }

   public V addSuccessor(N var1, V var2) {
      Object var4 = this.adjacentNodeValues.put(var1, var2);
      int var3;
      if (var4 == null) {
         var3 = this.successorCount + 1;
         this.successorCount = var3;
         Graphs.checkPositive(var3);
         return null;
      } else if (var4 instanceof PredAndSucc) {
         this.adjacentNodeValues.put(var1, new PredAndSucc(var2));
         return ((PredAndSucc)var4).successorValue;
      } else if (var4 == PRED) {
         this.adjacentNodeValues.put(var1, new PredAndSucc(var2));
         var3 = this.successorCount + 1;
         this.successorCount = var3;
         Graphs.checkPositive(var3);
         return null;
      } else {
         return var4;
      }
   }

   public Set<N> adjacentNodes() {
      return Collections.unmodifiableSet(this.adjacentNodeValues.keySet());
   }

   public Set<N> predecessors() {
      return new AbstractSet<N>(this) {
         final DirectedGraphConnections this$0;

         {
            this.this$0 = var1;
         }

         public boolean contains(@NullableDecl Object var1) {
            return DirectedGraphConnections.isPredecessor(this.this$0.adjacentNodeValues.get(var1));
         }

         public UnmodifiableIterator<N> iterator() {
            return new AbstractIterator<N>(this, this.this$0.adjacentNodeValues.entrySet().iterator()) {
               final <undefinedtype> this$1;
               final Iterator val$entries;

               {
                  this.this$1 = var1;
                  this.val$entries = var2;
               }

               protected N computeNext() {
                  while(true) {
                     if (this.val$entries.hasNext()) {
                        Map.Entry var1 = (Map.Entry)this.val$entries.next();
                        if (!DirectedGraphConnections.isPredecessor(var1.getValue())) {
                           continue;
                        }

                        return var1.getKey();
                     }

                     return this.endOfData();
                  }
               }
            };
         }

         public int size() {
            return this.this$0.predecessorCount;
         }
      };
   }

   public void removePredecessor(N var1) {
      Object var3 = this.adjacentNodeValues.get(var1);
      int var2;
      if (var3 == PRED) {
         this.adjacentNodeValues.remove(var1);
         var2 = this.predecessorCount - 1;
         this.predecessorCount = var2;
         Graphs.checkNonNegative(var2);
      } else if (var3 instanceof PredAndSucc) {
         this.adjacentNodeValues.put(var1, ((PredAndSucc)var3).successorValue);
         var2 = this.predecessorCount - 1;
         this.predecessorCount = var2;
         Graphs.checkNonNegative(var2);
      }

   }

   public V removeSuccessor(Object var1) {
      Object var4 = this.adjacentNodeValues.get(var1);
      if (var4 != null) {
         Object var3 = PRED;
         if (var4 != var3) {
            int var2;
            if (var4 instanceof PredAndSucc) {
               this.adjacentNodeValues.put(var1, var3);
               var2 = this.successorCount - 1;
               this.successorCount = var2;
               Graphs.checkNonNegative(var2);
               return ((PredAndSucc)var4).successorValue;
            }

            this.adjacentNodeValues.remove(var1);
            var2 = this.successorCount - 1;
            this.successorCount = var2;
            Graphs.checkNonNegative(var2);
            return var4;
         }
      }

      return null;
   }

   public Set<N> successors() {
      return new AbstractSet<N>(this) {
         final DirectedGraphConnections this$0;

         {
            this.this$0 = var1;
         }

         public boolean contains(@NullableDecl Object var1) {
            return DirectedGraphConnections.isSuccessor(this.this$0.adjacentNodeValues.get(var1));
         }

         public UnmodifiableIterator<N> iterator() {
            return new AbstractIterator<N>(this, this.this$0.adjacentNodeValues.entrySet().iterator()) {
               final <undefinedtype> this$1;
               final Iterator val$entries;

               {
                  this.this$1 = var1;
                  this.val$entries = var2;
               }

               protected N computeNext() {
                  while(true) {
                     if (this.val$entries.hasNext()) {
                        Map.Entry var1 = (Map.Entry)this.val$entries.next();
                        if (!DirectedGraphConnections.isSuccessor(var1.getValue())) {
                           continue;
                        }

                        return var1.getKey();
                     }

                     return this.endOfData();
                  }
               }
            };
         }

         public int size() {
            return this.this$0.successorCount;
         }
      };
   }

   public V value(N var1) {
      Object var2 = this.adjacentNodeValues.get(var1);
      if (var2 == PRED) {
         return null;
      } else {
         var1 = var2;
         if (var2 instanceof PredAndSucc) {
            var1 = ((PredAndSucc)var2).successorValue;
         }

         return var1;
      }
   }

   private static final class PredAndSucc {
      private final Object successorValue;

      PredAndSucc(Object var1) {
         this.successorValue = var1;
      }
   }
}
