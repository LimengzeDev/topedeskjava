package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

@Deprecated
public abstract class TreeTraverser<T> {
   @Deprecated
   public static <T> TreeTraverser<T> using(Function<T, ? extends Iterable<T>> var0) {
      Preconditions.checkNotNull(var0);
      return new TreeTraverser<T>(var0) {
         final Function val$nodeToChildrenFunction;

         {
            this.val$nodeToChildrenFunction = var1;
         }

         public Iterable<T> children(T var1) {
            return (Iterable)this.val$nodeToChildrenFunction.apply(var1);
         }
      };
   }

   @Deprecated
   public final FluentIterable<T> breadthFirstTraversal(T var1) {
      Preconditions.checkNotNull(var1);
      return new FluentIterable<T>(this, var1) {
         final TreeTraverser this$0;
         final Object val$root;

         {
            this.this$0 = var1;
            this.val$root = var2;
         }

         public UnmodifiableIterator<T> iterator() {
            return this.this$0.new BreadthFirstIterator(this.this$0, this.val$root);
         }
      };
   }

   public abstract Iterable<T> children(T var1);

   UnmodifiableIterator<T> postOrderIterator(T var1) {
      return new PostOrderIterator(this, var1);
   }

   @Deprecated
   public final FluentIterable<T> postOrderTraversal(T var1) {
      Preconditions.checkNotNull(var1);
      return new FluentIterable<T>(this, var1) {
         final TreeTraverser this$0;
         final Object val$root;

         {
            this.this$0 = var1;
            this.val$root = var2;
         }

         public UnmodifiableIterator<T> iterator() {
            return this.this$0.postOrderIterator(this.val$root);
         }
      };
   }

   UnmodifiableIterator<T> preOrderIterator(T var1) {
      return new PreOrderIterator(this, var1);
   }

   @Deprecated
   public final FluentIterable<T> preOrderTraversal(T var1) {
      Preconditions.checkNotNull(var1);
      return new FluentIterable<T>(this, var1) {
         final TreeTraverser this$0;
         final Object val$root;

         {
            this.this$0 = var1;
            this.val$root = var2;
         }

         public UnmodifiableIterator<T> iterator() {
            return this.this$0.preOrderIterator(this.val$root);
         }
      };
   }

   private final class BreadthFirstIterator extends UnmodifiableIterator<T> implements PeekingIterator<T> {
      private final Queue<T> queue;
      final TreeTraverser this$0;

      BreadthFirstIterator(TreeTraverser var1, Object var2) {
         this.this$0 = var1;
         ArrayDeque var3 = new ArrayDeque();
         this.queue = var3;
         var3.add(var2);
      }

      public boolean hasNext() {
         return this.queue.isEmpty() ^ true;
      }

      public T next() {
         Object var1 = this.queue.remove();
         Iterables.addAll(this.queue, this.this$0.children(var1));
         return var1;
      }

      public T peek() {
         return this.queue.element();
      }
   }

   private final class PostOrderIterator extends AbstractIterator<T> {
      private final ArrayDeque<PostOrderNode<T>> stack;
      final TreeTraverser this$0;

      PostOrderIterator(TreeTraverser var1, Object var2) {
         this.this$0 = var1;
         ArrayDeque var3 = new ArrayDeque();
         this.stack = var3;
         var3.addLast(this.expand(var2));
      }

      private PostOrderNode<T> expand(T var1) {
         return new PostOrderNode(var1, this.this$0.children(var1).iterator());
      }

      protected T computeNext() {
         while(true) {
            if (!this.stack.isEmpty()) {
               PostOrderNode var1 = (PostOrderNode)this.stack.getLast();
               if (var1.childIterator.hasNext()) {
                  Object var2 = var1.childIterator.next();
                  this.stack.addLast(this.expand(var2));
                  continue;
               }

               this.stack.removeLast();
               return var1.root;
            }

            return this.endOfData();
         }
      }
   }

   private static final class PostOrderNode<T> {
      final Iterator<T> childIterator;
      final T root;

      PostOrderNode(T var1, Iterator<T> var2) {
         this.root = Preconditions.checkNotNull(var1);
         this.childIterator = (Iterator)Preconditions.checkNotNull(var2);
      }
   }

   private final class PreOrderIterator extends UnmodifiableIterator<T> {
      private final Deque<Iterator<T>> stack;
      final TreeTraverser this$0;

      PreOrderIterator(TreeTraverser var1, Object var2) {
         this.this$0 = var1;
         ArrayDeque var3 = new ArrayDeque();
         this.stack = var3;
         var3.addLast(Iterators.singletonIterator(Preconditions.checkNotNull(var2)));
      }

      public boolean hasNext() {
         return this.stack.isEmpty() ^ true;
      }

      public T next() {
         Iterator var2 = (Iterator)this.stack.getLast();
         Object var1 = Preconditions.checkNotNull(var2.next());
         if (!var2.hasNext()) {
            this.stack.removeLast();
         }

         var2 = this.this$0.children(var1).iterator();
         if (var2.hasNext()) {
            this.stack.addLast(var2);
         }

         return var1;
      }
   }
}
