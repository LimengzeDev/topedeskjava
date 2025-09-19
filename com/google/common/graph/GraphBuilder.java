package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

public final class GraphBuilder<N> extends AbstractGraphBuilder<N> {
   private GraphBuilder(boolean var1) {
      super(var1);
   }

   private <N1 extends N> GraphBuilder<N1> cast() {
      return this;
   }

   public static GraphBuilder<Object> directed() {
      return new GraphBuilder(true);
   }

   public static <N> GraphBuilder<N> from(Graph<N> var0) {
      return (new GraphBuilder(var0.isDirected())).allowsSelfLoops(var0.allowsSelfLoops()).nodeOrder(var0.nodeOrder());
   }

   public static GraphBuilder<Object> undirected() {
      return new GraphBuilder(false);
   }

   public GraphBuilder<N> allowsSelfLoops(boolean var1) {
      this.allowsSelfLoops = var1;
      return this;
   }

   public <N1 extends N> MutableGraph<N1> build() {
      return new ConfigurableMutableGraph(this);
   }

   public GraphBuilder<N> expectedNodeCount(int var1) {
      this.expectedNodeCount = Optional.of(Graphs.checkNonNegative(var1));
      return this;
   }

   public <N1 extends N> ImmutableGraph.Builder<N1> immutable() {
      return new ImmutableGraph.Builder(this.cast());
   }

   public <N1 extends N> GraphBuilder<N1> nodeOrder(ElementOrder<N1> var1) {
      GraphBuilder var2 = this.cast();
      var2.nodeOrder = (ElementOrder)Preconditions.checkNotNull(var1);
      return var2;
   }
}
