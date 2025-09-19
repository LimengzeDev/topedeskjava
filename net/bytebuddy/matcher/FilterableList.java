package net.bytebuddy.matcher;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public interface FilterableList<T, S extends FilterableList<T, S>> extends List<T> {
   S filter(ElementMatcher<? super T> var1);

   T getOnly();

   S subList(int var1, int var2);

   public abstract static class AbstractBase<T, S extends FilterableList<T, S>> extends AbstractList<T> implements FilterableList<T, S> {
      private static final int ONLY = 0;

      public S filter(ElementMatcher<? super T> var1) {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var4 = this.iterator();

         while(var4.hasNext()) {
            Object var3 = var4.next();
            if (var1.matches(var3)) {
               var2.add(var3);
            }
         }

         Object var5;
         if (var2.size() == this.size()) {
            var5 = this;
         } else {
            var5 = this.wrap(var2);
         }

         return (FilterableList)var5;
      }

      public T getOnly() {
         if (this.size() == 1) {
            return this.get(0);
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("size = ");
            var1.append(this.size());
            throw new IllegalStateException(var1.toString());
         }
      }

      public S subList(int var1, int var2) {
         return this.wrap(super.subList(var1, var2));
      }

      protected abstract S wrap(List<T> var1);
   }

   public static class Empty<T, S extends FilterableList<T, S>> extends AbstractList<T> implements FilterableList<T, S> {
      public S filter(ElementMatcher<? super T> var1) {
         return this;
      }

      public T get(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("index = ");
         var2.append(var1);
         throw new IndexOutOfBoundsException(var2.toString());
      }

      public T getOnly() {
         throw new IllegalStateException("size = 0");
      }

      public int size() {
         return 0;
      }

      public S subList(int var1, int var2) {
         if (var1 == var2 && var2 == 0) {
            return this;
         } else {
            StringBuilder var3;
            if (var1 > var2) {
               var3 = new StringBuilder();
               var3.append("fromIndex(");
               var3.append(var1);
               var3.append(") > toIndex(");
               var3.append(var2);
               var3.append(")");
               throw new IllegalArgumentException(var3.toString());
            } else {
               var3 = new StringBuilder();
               var3.append("fromIndex = ");
               var3.append(var1);
               throw new IndexOutOfBoundsException(var3.toString());
            }
         }
      }
   }
}
