package net.bytebuddy.matcher;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.nullability.UnknownNull;

public interface ElementMatcher<T> {
   boolean matches(@UnknownNull T var1);

   public interface Junction<S> extends ElementMatcher<S> {
      <U extends S> Junction<U> and(ElementMatcher<? super U> var1);

      <U extends S> Junction<U> or(ElementMatcher<? super U> var1);

      public abstract static class AbstractBase<V> implements Junction<V> {
         public <U extends V> Junction<U> and(ElementMatcher<? super U> var1) {
            return new Conjunction(new ElementMatcher[]{this, var1});
         }

         public <U extends V> Junction<U> or(ElementMatcher<? super U> var1) {
            return new Disjunction(new ElementMatcher[]{this, var1});
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Conjunction<W> extends AbstractBase<W> {
         private final List<ElementMatcher<? super W>> matchers;

         public Conjunction(List<ElementMatcher<? super W>> var1) {
            this.matchers = new ArrayList(var1.size());
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               ElementMatcher var2 = (ElementMatcher)var3.next();
               if (var2 instanceof Conjunction) {
                  this.matchers.addAll(((Conjunction)var2).matchers);
               } else {
                  this.matchers.add(var2);
               }
            }

         }

         public Conjunction(ElementMatcher<? super W>... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.matchers.equals(((Conjunction)var1).matchers);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matchers.hashCode();
         }

         public boolean matches(@UnknownNull W var1) {
            Iterator var2 = this.matchers.iterator();

            do {
               if (!var2.hasNext()) {
                  return true;
               }
            } while(((ElementMatcher)var2.next()).matches(var1));

            return false;
         }

         public String toString() {
            StringBuilder var4 = new StringBuilder("(");
            Iterator var2 = this.matchers.iterator();

            ElementMatcher var3;
            for(boolean var1 = true; var2.hasNext(); var4.append(var3)) {
               var3 = (ElementMatcher)var2.next();
               if (var1) {
                  var1 = false;
               } else {
                  var4.append(" and ");
               }
            }

            var4.append(")");
            return var4.toString();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Disjunction<W> extends AbstractBase<W> {
         private final List<ElementMatcher<? super W>> matchers;

         public Disjunction(List<ElementMatcher<? super W>> var1) {
            this.matchers = new ArrayList(var1.size());
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               ElementMatcher var3 = (ElementMatcher)var2.next();
               if (var3 instanceof Disjunction) {
                  this.matchers.addAll(((Disjunction)var3).matchers);
               } else {
                  this.matchers.add(var3);
               }
            }

         }

         public Disjunction(ElementMatcher<? super W>... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.matchers.equals(((Disjunction)var1).matchers);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matchers.hashCode();
         }

         public boolean matches(@UnknownNull W var1) {
            Iterator var2 = this.matchers.iterator();

            do {
               if (!var2.hasNext()) {
                  return false;
               }
            } while(!((ElementMatcher)var2.next()).matches(var1));

            return true;
         }

         public String toString() {
            StringBuilder var2 = new StringBuilder("(");
            Iterator var3 = this.matchers.iterator();

            ElementMatcher var4;
            for(boolean var1 = true; var3.hasNext(); var2.append(var4)) {
               var4 = (ElementMatcher)var3.next();
               if (var1) {
                  var1 = false;
               } else {
                  var2.append(" or ");
               }
            }

            var2.append(")");
            return var2.toString();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class ForNonNullValues<W> extends AbstractBase<W> {
         protected abstract boolean doMatch(W var1);

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else {
               return this.getClass() == var1.getClass();
            }
         }

         public int hashCode() {
            return this.getClass().hashCode();
         }

         public boolean matches(@MaybeNull W var1) {
            boolean var2;
            if (var1 != null && this.doMatch(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      }
   }
}
