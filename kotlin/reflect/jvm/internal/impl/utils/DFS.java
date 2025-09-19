package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

public class DFS {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      switch (var0) {
         case 1:
         case 5:
         case 8:
         case 11:
         case 15:
         case 18:
         case 21:
         case 23:
            var1[0] = "neighbors";
            break;
         case 2:
         case 12:
         case 16:
         case 19:
         case 24:
            var1[0] = "visited";
            break;
         case 3:
         case 6:
         case 13:
         case 25:
            var1[0] = "handler";
            break;
         case 4:
         case 7:
         case 17:
         case 20:
         default:
            var1[0] = "nodes";
            break;
         case 9:
            var1[0] = "predicate";
            break;
         case 10:
         case 14:
            var1[0] = "node";
            break;
         case 22:
            var1[0] = "current";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
      switch (var0) {
         case 7:
         case 8:
         case 9:
            var1[2] = "ifAny";
            break;
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
            var1[2] = "dfsFromNode";
            break;
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
            var1[2] = "topologicalOrder";
            break;
         case 22:
         case 23:
         case 24:
         case 25:
            var1[2] = "doDfs";
            break;
         default:
            var1[2] = "dfs";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public static <N, R> R dfs(Collection<N> var0, Neighbors<N> var1, NodeHandler<N, R> var2) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var2 == null) {
         $$$reportNull$$$0(6);
      }

      return dfs(var0, var1, new VisitedWithSet(), var2);
   }

   public static <N, R> R dfs(Collection<N> var0, Neighbors<N> var1, Visited<N> var2, NodeHandler<N, R> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      Iterator var4 = var0.iterator();

      while(var4.hasNext()) {
         doDfs(var4.next(), var1, var2, var3);
      }

      return var3.result();
   }

   public static <N> void doDfs(N var0, Neighbors<N> var1, Visited<N> var2, NodeHandler<N, ?> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(22);
      }

      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      if (var2 == null) {
         $$$reportNull$$$0(24);
      }

      if (var3 == null) {
         $$$reportNull$$$0(25);
      }

      if (var2.checkAndMarkVisited(var0)) {
         if (var3.beforeChildren(var0)) {
            Iterator var4 = var1.getNeighbors(var0).iterator();

            while(var4.hasNext()) {
               doDfs(var4.next(), var1, var2, var3);
            }

            var3.afterChildren(var0);
         }
      }
   }

   public static <N> Boolean ifAny(Collection<N> var0, Neighbors<N> var1, Function1<N, Boolean> var2) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      return (Boolean)dfs(var0, var1, new AbstractNodeHandler<N, Boolean>(var2, new boolean[1]) {
         final Function1 val$predicate;
         final boolean[] val$result;

         {
            this.val$predicate = var1;
            this.val$result = var2;
         }

         public boolean beforeChildren(N var1) {
            if ((Boolean)this.val$predicate.invoke(var1)) {
               this.val$result[0] = true;
            }

            return this.val$result[0] ^ true;
         }

         public Boolean result() {
            return this.val$result[0];
         }
      });
   }

   public abstract static class AbstractNodeHandler<N, R> implements NodeHandler<N, R> {
      public void afterChildren(N var1) {
      }

      public boolean beforeChildren(N var1) {
         return true;
      }
   }

   public abstract static class CollectingNodeHandler<N, R, C extends Iterable<R>> extends AbstractNodeHandler<N, C> {
      protected final C result;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 1) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 1) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            var3[0] = "result";
         } else {
            var3[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
         }

         if (var0 != 1) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
         } else {
            var3[1] = "result";
         }

         if (var0 != 1) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 1) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      protected CollectingNodeHandler(C var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.result = var1;
      }

      public C result() {
         Iterable var1 = this.result;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }
   }

   public interface Neighbors<N> {
      Iterable<? extends N> getNeighbors(N var1);
   }

   public interface NodeHandler<N, R> {
      void afterChildren(N var1);

      boolean beforeChildren(N var1);

      R result();
   }

   public abstract static class NodeHandlerWithListResult<N, R> extends CollectingNodeHandler<N, R, LinkedList<R>> {
      protected NodeHandlerWithListResult() {
         super(new LinkedList());
      }
   }

   public interface Visited<N> {
      boolean checkAndMarkVisited(N var1);
   }

   public static class VisitedWithSet<N> implements Visited<N> {
      private final Set<N> visited;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
      }

      public VisitedWithSet() {
         this(new HashSet());
      }

      public VisitedWithSet(Set<N> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.visited = var1;
      }

      public boolean checkAndMarkVisited(N var1) {
         return this.visited.add(var1);
      }
   }
}
