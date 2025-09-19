package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class Traverser<N> {
   private Traverser() {
   }

   // $FF: synthetic method
   Traverser(Object var1) {
      this();
   }

   public static <N> Traverser<N> forGraph(SuccessorsFunction<N> var0) {
      Preconditions.checkNotNull(var0);
      return new GraphTraverser(var0);
   }

   public static <N> Traverser<N> forTree(SuccessorsFunction<N> var0) {
      Preconditions.checkNotNull(var0);
      if (var0 instanceof BaseGraph) {
         Preconditions.checkArgument(((BaseGraph)var0).isDirected(), "Undirected graphs can never be trees.");
      }

      if (var0 instanceof Network) {
         Preconditions.checkArgument(((Network)var0).isDirected(), "Undirected networks can never be trees.");
      }

      return new TreeTraverser(var0);
   }

   public abstract Iterable<N> breadthFirst(Iterable<? extends N> var1);

   public abstract Iterable<N> breadthFirst(N var1);

   public abstract Iterable<N> depthFirstPostOrder(Iterable<? extends N> var1);

   public abstract Iterable<N> depthFirstPostOrder(N var1);

   public abstract Iterable<N> depthFirstPreOrder(Iterable<? extends N> var1);

   public abstract Iterable<N> depthFirstPreOrder(N var1);

   private static final class GraphTraverser<N> extends Traverser<N> {
      private final SuccessorsFunction<N> graph;

      GraphTraverser(SuccessorsFunction<N> var1) {
         super(null);
         this.graph = (SuccessorsFunction)Preconditions.checkNotNull(var1);
      }

      private void checkThatNodeIsInGraph(N var1) {
         this.graph.successors(var1);
      }

      public Iterable<N> breadthFirst(Iterable<? extends N> var1) {
         Preconditions.checkNotNull(var1);
         if (Iterables.isEmpty(var1)) {
            return ImmutableSet.of();
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.checkThatNodeIsInGraph(var2.next());
            }

            return new Iterable<N>(this, var1) {
               final GraphTraverser this$0;
               final Iterable val$startNodes;

               {
                  this.this$0 = var1;
                  this.val$startNodes = var2;
               }

               public Iterator<N> iterator() {
                  return this.this$0.new BreadthFirstIterator(this.this$0, this.val$startNodes);
               }
            };
         }
      }

      public Iterable<N> breadthFirst(N var1) {
         Preconditions.checkNotNull(var1);
         return this.breadthFirst((Iterable)ImmutableSet.of(var1));
      }

      public Iterable<N> depthFirstPostOrder(Iterable<? extends N> var1) {
         Preconditions.checkNotNull(var1);
         if (Iterables.isEmpty(var1)) {
            return ImmutableSet.of();
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.checkThatNodeIsInGraph(var2.next());
            }

            return new Iterable<N>(this, var1) {
               final GraphTraverser this$0;
               final Iterable val$startNodes;

               {
                  this.this$0 = var1;
                  this.val$startNodes = var2;
               }

               public Iterator<N> iterator() {
                  return this.this$0.new DepthFirstIterator(this.this$0, this.val$startNodes, Traverser.Order.POSTORDER);
               }
            };
         }
      }

      public Iterable<N> depthFirstPostOrder(N var1) {
         Preconditions.checkNotNull(var1);
         return this.depthFirstPostOrder((Iterable)ImmutableSet.of(var1));
      }

      public Iterable<N> depthFirstPreOrder(Iterable<? extends N> var1) {
         Preconditions.checkNotNull(var1);
         if (Iterables.isEmpty(var1)) {
            return ImmutableSet.of();
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.checkThatNodeIsInGraph(var2.next());
            }

            return new Iterable<N>(this, var1) {
               final GraphTraverser this$0;
               final Iterable val$startNodes;

               {
                  this.this$0 = var1;
                  this.val$startNodes = var2;
               }

               public Iterator<N> iterator() {
                  return this.this$0.new DepthFirstIterator(this.this$0, this.val$startNodes, Traverser.Order.PREORDER);
               }
            };
         }
      }

      public Iterable<N> depthFirstPreOrder(N var1) {
         Preconditions.checkNotNull(var1);
         return this.depthFirstPreOrder((Iterable)ImmutableSet.of(var1));
      }

      private final class BreadthFirstIterator extends UnmodifiableIterator<N> {
         private final Queue<N> queue;
         final GraphTraverser this$0;
         private final Set<N> visited;

         BreadthFirstIterator(GraphTraverser var1, Iterable var2) {
            this.this$0 = var1;
            this.queue = new ArrayDeque();
            this.visited = new HashSet();
            Iterator var4 = var2.iterator();

            while(var4.hasNext()) {
               Object var3 = var4.next();
               if (this.visited.add(var3)) {
                  this.queue.add(var3);
               }
            }

         }

         public boolean hasNext() {
            return this.queue.isEmpty() ^ true;
         }

         public N next() {
            Object var2 = this.queue.remove();
            Iterator var3 = this.this$0.graph.successors(var2).iterator();

            while(var3.hasNext()) {
               Object var1 = var3.next();
               if (this.visited.add(var1)) {
                  this.queue.add(var1);
               }
            }

            return var2;
         }
      }

      private final class DepthFirstIterator extends AbstractIterator<N> {
         private final Order order;
         private final Deque<GraphTraverser<N>..DepthFirstIterator.NodeAndSuccessors> stack;
         final GraphTraverser this$0;
         private final Set<N> visited;

         DepthFirstIterator(GraphTraverser var1, Iterable var2, Order var3) {
            this.this$0 = var1;
            ArrayDeque var4 = new ArrayDeque();
            this.stack = var4;
            this.visited = new HashSet();
            var4.push(new NodeAndSuccessors(this, (Object)null, var2));
            this.order = var3;
         }

         protected N computeNext() {
            boolean var1;
            NodeAndSuccessors var6;
            do {
               if (this.stack.isEmpty()) {
                  return this.endOfData();
               }

               boolean var3;
               label39: {
                  var6 = (NodeAndSuccessors)this.stack.getFirst();
                  boolean var4 = this.visited.add(var6.node);
                  boolean var5 = var6.successorIterator.hasNext();
                  boolean var2 = true;
                  var3 = var5 ^ true;
                  if (var4) {
                     var1 = var2;
                     if (this.order == Traverser.Order.PREORDER) {
                        break label39;
                     }
                  }

                  if (var3 && this.order == Traverser.Order.POSTORDER) {
                     var1 = var2;
                  } else {
                     var1 = false;
                  }
               }

               if (var3) {
                  this.stack.pop();
               } else {
                  Object var7 = var6.successorIterator.next();
                  if (!this.visited.contains(var7)) {
                     this.stack.push(this.withSuccessors(var7));
                  }
               }
            } while(!var1 || var6.node == null);

            return var6.node;
         }

         GraphTraverser<N>..DepthFirstIterator.NodeAndSuccessors withSuccessors(N var1) {
            return new NodeAndSuccessors(this, var1, this.this$0.graph.successors(var1));
         }

         private final class NodeAndSuccessors {
            @NullableDecl
            final N node;
            final Iterator<? extends N> successorIterator;
            final DepthFirstIterator this$1;

            NodeAndSuccessors(@NullableDecl DepthFirstIterator var1, Object var2, Iterable var3) {
               this.this$1 = var1;
               this.node = var2;
               this.successorIterator = var3.iterator();
            }
         }
      }
   }

   private static enum Order {
      private static final Order[] $VALUES;
      POSTORDER,
      PREORDER;

      static {
         Order var0 = new Order("PREORDER", 0);
         PREORDER = var0;
         Order var1 = new Order("POSTORDER", 1);
         POSTORDER = var1;
         $VALUES = new Order[]{var0, var1};
      }
   }

   private static final class TreeTraverser<N> extends Traverser<N> {
      private final SuccessorsFunction<N> tree;

      TreeTraverser(SuccessorsFunction<N> var1) {
         super(null);
         this.tree = (SuccessorsFunction)Preconditions.checkNotNull(var1);
      }

      private void checkThatNodeIsInTree(N var1) {
         this.tree.successors(var1);
      }

      public Iterable<N> breadthFirst(Iterable<? extends N> var1) {
         Preconditions.checkNotNull(var1);
         if (Iterables.isEmpty(var1)) {
            return ImmutableSet.of();
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.checkThatNodeIsInTree(var2.next());
            }

            return new Iterable<N>(this, var1) {
               final TreeTraverser this$0;
               final Iterable val$startNodes;

               {
                  this.this$0 = var1;
                  this.val$startNodes = var2;
               }

               public Iterator<N> iterator() {
                  return this.this$0.new BreadthFirstIterator(this.this$0, this.val$startNodes);
               }
            };
         }
      }

      public Iterable<N> breadthFirst(N var1) {
         Preconditions.checkNotNull(var1);
         return this.breadthFirst((Iterable)ImmutableSet.of(var1));
      }

      public Iterable<N> depthFirstPostOrder(Iterable<? extends N> var1) {
         Preconditions.checkNotNull(var1);
         if (Iterables.isEmpty(var1)) {
            return ImmutableSet.of();
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.checkThatNodeIsInTree(var2.next());
            }

            return new Iterable<N>(this, var1) {
               final TreeTraverser this$0;
               final Iterable val$startNodes;

               {
                  this.this$0 = var1;
                  this.val$startNodes = var2;
               }

               public Iterator<N> iterator() {
                  return this.this$0.new DepthFirstPostOrderIterator(this.this$0, this.val$startNodes);
               }
            };
         }
      }

      public Iterable<N> depthFirstPostOrder(N var1) {
         Preconditions.checkNotNull(var1);
         return this.depthFirstPostOrder((Iterable)ImmutableSet.of(var1));
      }

      public Iterable<N> depthFirstPreOrder(Iterable<? extends N> var1) {
         Preconditions.checkNotNull(var1);
         if (Iterables.isEmpty(var1)) {
            return ImmutableSet.of();
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.checkThatNodeIsInTree(var2.next());
            }

            return new Iterable<N>(this, var1) {
               final TreeTraverser this$0;
               final Iterable val$startNodes;

               {
                  this.this$0 = var1;
                  this.val$startNodes = var2;
               }

               public Iterator<N> iterator() {
                  return this.this$0.new DepthFirstPreOrderIterator(this.this$0, this.val$startNodes);
               }
            };
         }
      }

      public Iterable<N> depthFirstPreOrder(N var1) {
         Preconditions.checkNotNull(var1);
         return this.depthFirstPreOrder((Iterable)ImmutableSet.of(var1));
      }

      private final class BreadthFirstIterator extends UnmodifiableIterator<N> {
         private final Queue<N> queue;
         final TreeTraverser this$0;

         BreadthFirstIterator(TreeTraverser var1, Iterable var2) {
            this.this$0 = var1;
            this.queue = new ArrayDeque();
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               Object var4 = var3.next();
               this.queue.add(var4);
            }

         }

         public boolean hasNext() {
            return this.queue.isEmpty() ^ true;
         }

         public N next() {
            Object var1 = this.queue.remove();
            Iterables.addAll(this.queue, this.this$0.tree.successors(var1));
            return var1;
         }
      }

      private final class DepthFirstPostOrderIterator extends AbstractIterator<N> {
         private final ArrayDeque<TreeTraverser<N>..DepthFirstPostOrderIterator.NodeAndChildren> stack;
         final TreeTraverser this$0;

         DepthFirstPostOrderIterator(TreeTraverser var1, Iterable var2) {
            this.this$0 = var1;
            ArrayDeque var3 = new ArrayDeque();
            this.stack = var3;
            var3.addLast(new NodeAndChildren(this, (Object)null, var2));
         }

         protected N computeNext() {
            while(true) {
               if (!this.stack.isEmpty()) {
                  NodeAndChildren var1 = (NodeAndChildren)this.stack.getLast();
                  if (var1.childIterator.hasNext()) {
                     Object var2 = var1.childIterator.next();
                     this.stack.addLast(this.withChildren(var2));
                     continue;
                  }

                  this.stack.removeLast();
                  if (var1.node == null) {
                     continue;
                  }

                  return var1.node;
               }

               return this.endOfData();
            }
         }

         TreeTraverser<N>..DepthFirstPostOrderIterator.NodeAndChildren withChildren(N var1) {
            return new NodeAndChildren(this, var1, this.this$0.tree.successors(var1));
         }

         private final class NodeAndChildren {
            final Iterator<? extends N> childIterator;
            @NullableDecl
            final N node;
            final DepthFirstPostOrderIterator this$1;

            NodeAndChildren(@NullableDecl DepthFirstPostOrderIterator var1, Object var2, Iterable var3) {
               this.this$1 = var1;
               this.node = var2;
               this.childIterator = var3.iterator();
            }
         }
      }

      private final class DepthFirstPreOrderIterator extends UnmodifiableIterator<N> {
         private final Deque<Iterator<? extends N>> stack;
         final TreeTraverser this$0;

         DepthFirstPreOrderIterator(TreeTraverser var1, Iterable var2) {
            this.this$0 = var1;
            ArrayDeque var3 = new ArrayDeque();
            this.stack = var3;
            var3.addLast(var2.iterator());
         }

         public boolean hasNext() {
            return this.stack.isEmpty() ^ true;
         }

         public N next() {
            Iterator var2 = (Iterator)this.stack.getLast();
            Object var1 = Preconditions.checkNotNull(var2.next());
            if (!var2.hasNext()) {
               this.stack.removeLast();
            }

            var2 = this.this$0.tree.successors(var1).iterator();
            if (var2.hasNext()) {
               this.stack.addLast(var2);
            }

            return var1;
         }
      }
   }
}
