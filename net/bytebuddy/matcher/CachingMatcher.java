package net.bytebuddy.matcher;

import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance(
   permitSubclassEquality = true
)
public class CachingMatcher<T> extends ElementMatcher.Junction.AbstractBase<T> {
   private static final Object NULL_VALUE = new Object();
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
   protected final ConcurrentMap<? super T, Boolean> map;
   private final ElementMatcher<? super T> matcher;

   public CachingMatcher(ElementMatcher<? super T> var1, ConcurrentMap<? super T, Boolean> var2) {
      this.matcher = var1;
      this.map = var2;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CachingMatcher)) {
         return false;
      } else {
         return this.matcher.equals(((CachingMatcher)var1).matcher);
      }
   }

   public int hashCode() {
      return CachingMatcher.class.hashCode() * 31 + this.matcher.hashCode();
   }

   public boolean matches(@MaybeNull T var1) {
      ConcurrentMap var3 = this.map;
      Object var2;
      if (var1 == null) {
         var2 = NULL_VALUE;
      } else {
         var2 = var1;
      }

      Boolean var5 = (Boolean)var3.get(var2);
      Boolean var4 = var5;
      if (var5 == null) {
         var4 = this.onCacheMiss(var1);
      }

      return var4;
   }

   protected boolean onCacheMiss(@MaybeNull T var1) {
      boolean var2 = this.matcher.matches(var1);
      ConcurrentMap var4 = this.map;
      Object var3 = var1;
      if (var1 == null) {
         var3 = NULL_VALUE;
      }

      var4.put(var3, var2);
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("cached(");
      var1.append(this.matcher);
      var1.append(")");
      return var1.toString();
   }

   public static class WithInlineEviction<S> extends CachingMatcher<S> {
      private final int evictionSize;

      public WithInlineEviction(ElementMatcher<? super S> var1, ConcurrentMap<? super S, Boolean> var2, int var3) {
         super(var1, var2);
         this.evictionSize = var3;
      }

      protected boolean onCacheMiss(@MaybeNull S var1) {
         if (this.map.size() >= this.evictionSize) {
            Iterator var2 = this.map.entrySet().iterator();
            var2.next();
            var2.remove();
         }

         return super.onCacheMiss(var1);
      }
   }
}
