package com.google.common.util.concurrent;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {
   abstract class CollectionFutureRunningState extends AggregateFuture<V, C>.RunningState {
      final CollectionFuture this$0;
      private List<Optional<V>> values;

      CollectionFutureRunningState(CollectionFuture var1, ImmutableCollection var2, boolean var3) {
         super(var2, var3, true);
         this.this$0 = var1;
         Object var5;
         if (var2.isEmpty()) {
            var5 = ImmutableList.of();
         } else {
            var5 = Lists.newArrayListWithCapacity(var2.size());
         }

         this.values = (List)var5;

         for(int var4 = 0; var4 < var2.size(); ++var4) {
            this.values.add((Object)null);
         }

      }

      final void collectOneValue(boolean var1, int var2, @NullableDecl V var3) {
         List var4 = this.values;
         if (var4 != null) {
            var4.set(var2, Optional.fromNullable(var3));
         } else {
            if (!var1 && !this.this$0.isCancelled()) {
               var1 = false;
            } else {
               var1 = true;
            }

            Preconditions.checkState(var1, "Future was done before all dependencies completed");
         }

      }

      abstract C combine(List<Optional<V>> var1);

      final void handleAllCompleted() {
         List var1 = this.values;
         if (var1 != null) {
            this.this$0.set(this.combine(var1));
         } else {
            Preconditions.checkState(this.this$0.isDone());
         }

      }

      void releaseResourcesAfterFailure() {
         super.releaseResourcesAfterFailure();
         this.values = null;
      }
   }

   static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
      ListFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> var1, boolean var2) {
         this.init(new ListFutureRunningState(this, var1, var2));
      }

      private final class ListFutureRunningState extends CollectionFuture<V, List<V>>.CollectionFutureRunningState {
         final ListFuture this$0;

         ListFutureRunningState(ListFuture var1, ImmutableCollection var2, boolean var3) {
            super(var1, var2, var3);
            this.this$0 = var1;
         }

         public List<V> combine(List<Optional<V>> var1) {
            ArrayList var2 = Lists.newArrayListWithCapacity(var1.size());

            Object var5;
            for(Iterator var3 = var1.iterator(); var3.hasNext(); var2.add(var5)) {
               Optional var4 = (Optional)var3.next();
               if (var4 != null) {
                  var5 = var4.orNull();
               } else {
                  var5 = null;
               }
            }

            return Collections.unmodifiableList(var2);
         }
      }
   }
}
