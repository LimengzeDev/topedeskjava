package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class AbstractBaseGraph<N> implements BaseGraph<N> {
   public int degree(N var1) {
      if (this.isDirected()) {
         return IntMath.saturatedAdd(this.predecessors(var1).size(), this.successors(var1).size());
      } else {
         Set var3 = this.adjacentNodes(var1);
         byte var2;
         if (this.allowsSelfLoops() && var3.contains(var1)) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         return IntMath.saturatedAdd(var3.size(), var2);
      }
   }

   protected long edgeCount() {
      Iterator var4 = this.nodes().iterator();

      long var1;
      for(var1 = 0L; var4.hasNext(); var1 += (long)this.degree(var4.next())) {
      }

      boolean var3;
      if ((1L & var1) == 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      return var1 >>> 1;
   }

   public Set<EndpointPair<N>> edges() {
      return new AbstractSet<EndpointPair<N>>(this) {
         final AbstractBaseGraph this$0;

         {
            this.this$0 = var1;
         }

         public boolean contains(@NullableDecl Object var1) {
            boolean var2 = var1 instanceof EndpointPair;
            boolean var3 = false;
            if (!var2) {
               return false;
            } else {
               EndpointPair var4 = (EndpointPair)var1;
               var2 = var3;
               if (this.this$0.isOrderingCompatible(var4)) {
                  var2 = var3;
                  if (this.this$0.nodes().contains(var4.nodeU())) {
                     var2 = var3;
                     if (this.this$0.successors(var4.nodeU()).contains(var4.nodeV())) {
                        var2 = true;
                     }
                  }
               }

               return var2;
            }
         }

         public UnmodifiableIterator<EndpointPair<N>> iterator() {
            return EndpointPairIterator.of(this.this$0);
         }

         public boolean remove(Object var1) {
            throw new UnsupportedOperationException();
         }

         public int size() {
            return Ints.saturatedCast(this.this$0.edgeCount());
         }
      };
   }

   public boolean hasEdgeConnecting(EndpointPair<N> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2 = this.isOrderingCompatible(var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Object var4 = var1.nodeU();
         Object var5 = var1.nodeV();
         var2 = var3;
         if (this.nodes().contains(var4)) {
            var2 = var3;
            if (this.successors(var4).contains(var5)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public boolean hasEdgeConnecting(N var1, N var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      boolean var3;
      if (this.nodes().contains(var1) && this.successors(var1).contains(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public int inDegree(N var1) {
      int var2;
      if (this.isDirected()) {
         var2 = this.predecessors(var1).size();
      } else {
         var2 = this.degree(var1);
      }

      return var2;
   }

   public Set<EndpointPair<N>> incidentEdges(N var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.nodes().contains(var1), "Node %s is not an element of this graph.", var1);
      return AbstractBaseGraph.IncidentEdgeSet.of(this, var1);
   }

   protected final boolean isOrderingCompatible(EndpointPair<?> var1) {
      boolean var2;
      if (!var1.isOrdered() && this.isDirected()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public int outDegree(N var1) {
      int var2;
      if (this.isDirected()) {
         var2 = this.successors(var1).size();
      } else {
         var2 = this.degree(var1);
      }

      return var2;
   }

   protected final void validateEndpoints(EndpointPair<?> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.isOrderingCompatible(var1), "Mismatch: unordered endpoints cannot be used with directed graphs");
   }

   private abstract static class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {
      protected final BaseGraph<N> graph;
      protected final N node;

      private IncidentEdgeSet(BaseGraph<N> var1, N var2) {
         this.graph = var1;
         this.node = var2;
      }

      // $FF: synthetic method
      IncidentEdgeSet(BaseGraph var1, Object var2, Object var3) {
         this(var1, var2);
      }

      public static <N> IncidentEdgeSet<N> of(BaseGraph<N> var0, N var1) {
         Object var2;
         if (var0.isDirected()) {
            var2 = new Directed(var0, var1);
         } else {
            var2 = new Undirected(var0, var1);
         }

         return (IncidentEdgeSet)var2;
      }

      public boolean remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      private static final class Directed<N> extends IncidentEdgeSet<N> {
         private Directed(BaseGraph<N> var1, N var2) {
            super(var1, var2, null);
         }

         // $FF: synthetic method
         Directed(BaseGraph var1, Object var2, Object var3) {
            this(var1, var2);
         }

         public boolean contains(@NullableDecl Object var1) {
            boolean var2 = var1 instanceof EndpointPair;
            boolean var3 = false;
            if (!var2) {
               return false;
            } else {
               EndpointPair var4 = (EndpointPair)var1;
               if (!var4.isOrdered()) {
                  return false;
               } else {
                  var1 = var4.source();
                  Object var5 = var4.target();
                  if (!this.node.equals(var1) || !this.graph.successors(this.node).contains(var5)) {
                     var2 = var3;
                     if (!this.node.equals(var5)) {
                        return var2;
                     }

                     var2 = var3;
                     if (!this.graph.predecessors(this.node).contains(var1)) {
                        return var2;
                     }
                  }

                  var2 = true;
                  return var2;
               }
            }
         }

         public UnmodifiableIterator<EndpointPair<N>> iterator() {
            return Iterators.unmodifiableIterator(Iterators.concat(Iterators.transform(this.graph.predecessors(this.node).iterator(), new Function<N, EndpointPair<N>>(this) {
               final Directed this$0;

               {
                  this.this$0 = var1;
               }

               public EndpointPair<N> apply(N var1) {
                  return EndpointPair.ordered(var1, this.this$0.node);
               }
            }), Iterators.transform(Sets.difference(this.graph.successors(this.node), ImmutableSet.of(this.node)).iterator(), new Function<N, EndpointPair<N>>(this) {
               final Directed this$0;

               {
                  this.this$0 = var1;
               }

               public EndpointPair<N> apply(N var1) {
                  return EndpointPair.ordered(this.this$0.node, var1);
               }
            })));
         }

         public int size() {
            return this.graph.inDegree(this.node) + this.graph.outDegree(this.node) - this.graph.successors(this.node).contains(this.node);
         }
      }

      private static final class Undirected<N> extends IncidentEdgeSet<N> {
         private Undirected(BaseGraph<N> var1, N var2) {
            super(var1, var2, null);
         }

         // $FF: synthetic method
         Undirected(BaseGraph var1, Object var2, Object var3) {
            this(var1, var2);
         }

         public boolean contains(@NullableDecl Object var1) {
            boolean var2 = var1 instanceof EndpointPair;
            boolean var3 = false;
            if (!var2) {
               return false;
            } else {
               EndpointPair var5 = (EndpointPair)var1;
               if (var5.isOrdered()) {
                  return false;
               } else {
                  Set var4 = this.graph.adjacentNodes(this.node);
                  var1 = var5.nodeU();
                  Object var6 = var5.nodeV();
                  if (!this.node.equals(var6) || !var4.contains(var1)) {
                     var2 = var3;
                     if (!this.node.equals(var1)) {
                        return var2;
                     }

                     var2 = var3;
                     if (!var4.contains(var6)) {
                        return var2;
                     }
                  }

                  var2 = true;
                  return var2;
               }
            }
         }

         public UnmodifiableIterator<EndpointPair<N>> iterator() {
            return Iterators.unmodifiableIterator(Iterators.transform(this.graph.adjacentNodes(this.node).iterator(), new Function<N, EndpointPair<N>>(this) {
               final Undirected this$0;

               {
                  this.this$0 = var1;
               }

               public EndpointPair<N> apply(N var1) {
                  return EndpointPair.unordered(this.this$0.node, var1);
               }
            }));
         }

         public int size() {
            return this.graph.adjacentNodes(this.node).size();
         }
      }
   }
}
