package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.errorprone.annotations.Immutable;
import java.util.Iterator;
import java.util.Map;

@Immutable(
   containerOf = {"N", "E"}
)
public final class ImmutableNetwork<N, E> extends ConfigurableNetwork<N, E> {
   private ImmutableNetwork(Network<N, E> var1) {
      super(NetworkBuilder.from(var1), getNodeConnections(var1), getEdgeToReferenceNode(var1));
   }

   private static <N, E> Function<E, N> adjacentNodeFn(Network<N, E> var0, N var1) {
      return new Function<E, N>(var0, var1) {
         final Network val$network;
         final Object val$node;

         {
            this.val$network = var1;
            this.val$node = var2;
         }

         public N apply(E var1) {
            return this.val$network.incidentNodes(var1).adjacentNode(this.val$node);
         }
      };
   }

   private static <N, E> NetworkConnections<N, E> connectionsOf(Network<N, E> var0, N var1) {
      Object var5;
      if (var0.isDirected()) {
         Map var3 = Maps.asMap(var0.inEdges(var1), sourceNodeFn(var0));
         Map var4 = Maps.asMap(var0.outEdges(var1), targetNodeFn(var0));
         int var2 = var0.edgesConnecting(var1, var1).size();
         if (var0.allowsParallelEdges()) {
            var5 = DirectedMultiNetworkConnections.ofImmutable(var3, var4, var2);
         } else {
            var5 = DirectedNetworkConnections.ofImmutable(var3, var4, var2);
         }

         return (NetworkConnections)var5;
      } else {
         Map var6 = Maps.asMap(var0.incidentEdges(var1), adjacentNodeFn(var0, var1));
         if (var0.allowsParallelEdges()) {
            var5 = UndirectedMultiNetworkConnections.ofImmutable(var6);
         } else {
            var5 = UndirectedNetworkConnections.ofImmutable(var6);
         }

         return (NetworkConnections)var5;
      }
   }

   @Deprecated
   public static <N, E> ImmutableNetwork<N, E> copyOf(ImmutableNetwork<N, E> var0) {
      return (ImmutableNetwork)Preconditions.checkNotNull(var0);
   }

   public static <N, E> ImmutableNetwork<N, E> copyOf(Network<N, E> var0) {
      ImmutableNetwork var1;
      if (var0 instanceof ImmutableNetwork) {
         var1 = (ImmutableNetwork)var0;
      } else {
         var1 = new ImmutableNetwork(var0);
      }

      return var1;
   }

   private static <N, E> Map<E, N> getEdgeToReferenceNode(Network<N, E> var0) {
      ImmutableMap.Builder var3 = ImmutableMap.builder();
      Iterator var1 = var0.edges().iterator();

      while(var1.hasNext()) {
         Object var2 = var1.next();
         var3.put(var2, var0.incidentNodes(var2).nodeU());
      }

      return var3.build();
   }

   private static <N, E> Map<N, NetworkConnections<N, E>> getNodeConnections(Network<N, E> var0) {
      ImmutableMap.Builder var3 = ImmutableMap.builder();
      Iterator var1 = var0.nodes().iterator();

      while(var1.hasNext()) {
         Object var2 = var1.next();
         var3.put(var2, connectionsOf(var0, var2));
      }

      return var3.build();
   }

   private static <N, E> Function<E, N> sourceNodeFn(Network<N, E> var0) {
      return new Function<E, N>(var0) {
         final Network val$network;

         {
            this.val$network = var1;
         }

         public N apply(E var1) {
            return this.val$network.incidentNodes(var1).source();
         }
      };
   }

   private static <N, E> Function<E, N> targetNodeFn(Network<N, E> var0) {
      return new Function<E, N>(var0) {
         final Network val$network;

         {
            this.val$network = var1;
         }

         public N apply(E var1) {
            return this.val$network.incidentNodes(var1).target();
         }
      };
   }

   public ImmutableGraph<N> asGraph() {
      return new ImmutableGraph(super.asGraph());
   }

   public static class Builder<N, E> {
      private final MutableNetwork<N, E> mutableNetwork;

      Builder(NetworkBuilder<N, E> var1) {
         this.mutableNetwork = var1.build();
      }

      public Builder<N, E> addEdge(EndpointPair<N> var1, E var2) {
         this.mutableNetwork.addEdge(var1, var2);
         return this;
      }

      public Builder<N, E> addEdge(N var1, N var2, E var3) {
         this.mutableNetwork.addEdge(var1, var2, var3);
         return this;
      }

      public Builder<N, E> addNode(N var1) {
         this.mutableNetwork.addNode(var1);
         return this;
      }

      public ImmutableNetwork<N, E> build() {
         return ImmutableNetwork.copyOf((Network)this.mutableNetwork);
      }
   }
}
