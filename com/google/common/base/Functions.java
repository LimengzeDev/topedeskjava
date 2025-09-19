package com.google.common.base;

import java.io.Serializable;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Functions {
   private Functions() {
   }

   public static <A, B, C> Function<A, C> compose(Function<B, C> var0, Function<A, ? extends B> var1) {
      return new FunctionComposition(var0, var1);
   }

   public static <E> Function<Object, E> constant(@NullableDecl E var0) {
      return new ConstantFunction(var0);
   }

   public static <K, V> Function<K, V> forMap(Map<K, V> var0) {
      return new FunctionForMapNoDefault(var0);
   }

   public static <K, V> Function<K, V> forMap(Map<K, ? extends V> var0, @NullableDecl V var1) {
      return new ForMapWithDefault(var0, var1);
   }

   public static <T> Function<T, Boolean> forPredicate(Predicate<T> var0) {
      return new PredicateFunction(var0);
   }

   public static <T> Function<Object, T> forSupplier(Supplier<T> var0) {
      return new SupplierFunction(var0);
   }

   public static <E> Function<E, E> identity() {
      return Functions.IdentityFunction.INSTANCE;
   }

   public static Function<Object, String> toStringFunction() {
      return Functions.ToStringFunction.INSTANCE;
   }

   private static class ConstantFunction<E> implements Function<Object, E>, Serializable {
      private static final long serialVersionUID = 0L;
      @NullableDecl
      private final E value;

      public ConstantFunction(@NullableDecl E var1) {
         this.value = var1;
      }

      public E apply(@NullableDecl Object var1) {
         return this.value;
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof ConstantFunction) {
            ConstantFunction var2 = (ConstantFunction)var1;
            return Objects.equal(this.value, var2.value);
         } else {
            return false;
         }
      }

      public int hashCode() {
         Object var2 = this.value;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.hashCode();
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Functions.constant(");
         var1.append(this.value);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class ForMapWithDefault<K, V> implements Function<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      @NullableDecl
      final V defaultValue;
      final Map<K, ? extends V> map;

      ForMapWithDefault(Map<K, ? extends V> var1, @NullableDecl V var2) {
         this.map = (Map)Preconditions.checkNotNull(var1);
         this.defaultValue = var2;
      }

      public V apply(@NullableDecl K var1) {
         Object var3 = this.map.get(var1);
         Object var2 = var3;
         if (var3 == null) {
            if (this.map.containsKey(var1)) {
               var2 = var3;
            } else {
               var2 = this.defaultValue;
            }
         }

         return var2;
      }

      public boolean equals(@NullableDecl Object var1) {
         boolean var4 = var1 instanceof ForMapWithDefault;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            ForMapWithDefault var5 = (ForMapWithDefault)var1;
            var2 = var3;
            if (this.map.equals(var5.map)) {
               var2 = var3;
               if (Objects.equal(this.defaultValue, var5.defaultValue)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         return Objects.hashCode(this.map, this.defaultValue);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Functions.forMap(");
         var1.append(this.map);
         var1.append(", defaultValue=");
         var1.append(this.defaultValue);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class FunctionComposition<A, B, C> implements Function<A, C>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Function<A, ? extends B> f;
      private final Function<B, C> g;

      public FunctionComposition(Function<B, C> var1, Function<A, ? extends B> var2) {
         this.g = (Function)Preconditions.checkNotNull(var1);
         this.f = (Function)Preconditions.checkNotNull(var2);
      }

      public C apply(@NullableDecl A var1) {
         return this.g.apply(this.f.apply(var1));
      }

      public boolean equals(@NullableDecl Object var1) {
         boolean var4 = var1 instanceof FunctionComposition;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            FunctionComposition var5 = (FunctionComposition)var1;
            var2 = var3;
            if (this.f.equals(var5.f)) {
               var2 = var3;
               if (this.g.equals(var5.g)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         return this.f.hashCode() ^ this.g.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.g);
         var1.append("(");
         var1.append(this.f);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class FunctionForMapNoDefault<K, V> implements Function<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      final Map<K, V> map;

      FunctionForMapNoDefault(Map<K, V> var1) {
         this.map = (Map)Preconditions.checkNotNull(var1);
      }

      public V apply(@NullableDecl K var1) {
         Object var3 = this.map.get(var1);
         boolean var2;
         if (var3 == null && !this.map.containsKey(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         Preconditions.checkArgument(var2, "Key '%s' not present in map", var1);
         return var3;
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof FunctionForMapNoDefault) {
            FunctionForMapNoDefault var2 = (FunctionForMapNoDefault)var1;
            return this.map.equals(var2.map);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.map.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Functions.forMap(");
         var1.append(this.map);
         var1.append(")");
         return var1.toString();
      }
   }

   private static enum IdentityFunction implements Function<Object, Object> {
      private static final IdentityFunction[] $VALUES;
      INSTANCE;

      static {
         IdentityFunction var0 = new IdentityFunction("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new IdentityFunction[]{var0};
      }

      @NullableDecl
      public Object apply(@NullableDecl Object var1) {
         return var1;
      }

      public String toString() {
         return "Functions.identity()";
      }
   }

   private static class PredicateFunction<T> implements Function<T, Boolean>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Predicate<T> predicate;

      private PredicateFunction(Predicate<T> var1) {
         this.predicate = (Predicate)Preconditions.checkNotNull(var1);
      }

      // $FF: synthetic method
      PredicateFunction(Predicate var1, Object var2) {
         this(var1);
      }

      public Boolean apply(@NullableDecl T var1) {
         return this.predicate.apply(var1);
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof PredicateFunction) {
            PredicateFunction var2 = (PredicateFunction)var1;
            return this.predicate.equals(var2.predicate);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.predicate.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Functions.forPredicate(");
         var1.append(this.predicate);
         var1.append(")");
         return var1.toString();
      }
   }

   private static class SupplierFunction<T> implements Function<Object, T>, Serializable {
      private static final long serialVersionUID = 0L;
      private final Supplier<T> supplier;

      private SupplierFunction(Supplier<T> var1) {
         this.supplier = (Supplier)Preconditions.checkNotNull(var1);
      }

      // $FF: synthetic method
      SupplierFunction(Supplier var1, Object var2) {
         this(var1);
      }

      public T apply(@NullableDecl Object var1) {
         return this.supplier.get();
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof SupplierFunction) {
            SupplierFunction var2 = (SupplierFunction)var1;
            return this.supplier.equals(var2.supplier);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.supplier.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Functions.forSupplier(");
         var1.append(this.supplier);
         var1.append(")");
         return var1.toString();
      }
   }

   private static enum ToStringFunction implements Function<Object, String> {
      private static final ToStringFunction[] $VALUES;
      INSTANCE;

      static {
         ToStringFunction var0 = new ToStringFunction("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new ToStringFunction[]{var0};
      }

      public String apply(Object var1) {
         Preconditions.checkNotNull(var1);
         return var1.toString();
      }

      public String toString() {
         return "Functions.toStringFunction()";
      }
   }
}
