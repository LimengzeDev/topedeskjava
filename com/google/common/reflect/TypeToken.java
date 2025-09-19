package com.google.common.reflect;

import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class TypeToken<T> extends TypeCapture<T> implements Serializable {
   private static final long serialVersionUID = 3637540370352322684L;
   @MonotonicNonNullDecl
   private transient TypeResolver covariantTypeResolver;
   @MonotonicNonNullDecl
   private transient TypeResolver invariantTypeResolver;
   private final Type runtimeType;

   protected TypeToken() {
      Type var1 = this.capture();
      this.runtimeType = var1;
      Preconditions.checkState(var1 instanceof TypeVariable ^ true, "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", var1);
   }

   protected TypeToken(Class<?> var1) {
      Type var2 = super.capture();
      if (var2 instanceof Class) {
         this.runtimeType = var2;
      } else {
         this.runtimeType = TypeResolver.covariantly(var1).resolveType(var2);
      }

   }

   private TypeToken(Type var1) {
      this.runtimeType = (Type)Preconditions.checkNotNull(var1);
   }

   // $FF: synthetic method
   TypeToken(Type var1, Object var2) {
      this(var1);
   }

   private static Bounds any(Type[] var0) {
      return new Bounds(var0, true);
   }

   @NullableDecl
   private TypeToken<? super T> boundAsSuperclass(Type var1) {
      TypeToken var2 = of(var1);
      TypeToken var3 = var2;
      if (var2.getRawType().isInterface()) {
         var3 = null;
      }

      return var3;
   }

   private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] var1) {
      ImmutableList.Builder var4 = ImmutableList.builder();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         TypeToken var5 = of(var1[var2]);
         if (var5.getRawType().isInterface()) {
            var4.add((Object)var5);
         }
      }

      return var4.build();
   }

   private static Type canonicalizeTypeArg(TypeVariable<?> var0, Type var1) {
      Object var2;
      if (var1 instanceof WildcardType) {
         var2 = canonicalizeWildcardType(var0, (WildcardType)var1);
      } else {
         var2 = canonicalizeWildcardsInType(var1);
      }

      return (Type)var2;
   }

   private static WildcardType canonicalizeWildcardType(TypeVariable<?> var0, WildcardType var1) {
      Type[] var7 = var0.getBounds();
      ArrayList var4 = new ArrayList();
      Type[] var5 = var1.getUpperBounds();
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Type var6 = var5[var2];
         if (!any(var7).isSubtypeOf(var6)) {
            var4.add(canonicalizeWildcardsInType(var6));
         }
      }

      return new Types.WildcardTypeImpl(var1.getLowerBounds(), (Type[])var4.toArray(new Type[0]));
   }

   private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType var0) {
      Class var2 = (Class)var0.getRawType();
      TypeVariable[] var3 = var2.getTypeParameters();
      Type[] var4 = var0.getActualTypeArguments();

      for(int var1 = 0; var1 < var4.length; ++var1) {
         var4[var1] = canonicalizeTypeArg(var3[var1], var4[var1]);
      }

      return Types.newParameterizedTypeWithOwner(var0.getOwnerType(), var2, var4);
   }

   private static Type canonicalizeWildcardsInType(Type var0) {
      if (var0 instanceof ParameterizedType) {
         return canonicalizeWildcardsInParameterizedType((ParameterizedType)var0);
      } else {
         Type var1 = var0;
         if (var0 instanceof GenericArrayType) {
            var1 = Types.newArrayType(canonicalizeWildcardsInType(((GenericArrayType)var0).getGenericComponentType()));
         }

         return var1;
      }
   }

   private static Bounds every(Type[] var0) {
      return new Bounds(var0, false);
   }

   private TypeToken<? extends T> getArraySubtype(Class<?> var1) {
      return of(newArrayClassOrGenericArrayType(this.getComponentType().getSubtype(var1.getComponentType()).runtimeType));
   }

   private TypeToken<? super T> getArraySupertype(Class<? super T> var1) {
      return of(newArrayClassOrGenericArrayType(((TypeToken)Preconditions.checkNotNull(this.getComponentType(), "%s isn't a super type of %s", var1, this)).getSupertype(var1.getComponentType()).runtimeType));
   }

   private TypeResolver getCovariantTypeResolver() {
      TypeResolver var2 = this.covariantTypeResolver;
      TypeResolver var1 = var2;
      if (var2 == null) {
         var1 = TypeResolver.covariantly(this.runtimeType);
         this.covariantTypeResolver = var1;
      }

      return var1;
   }

   private TypeResolver getInvariantTypeResolver() {
      TypeResolver var2 = this.invariantTypeResolver;
      TypeResolver var1 = var2;
      if (var2 == null) {
         var1 = TypeResolver.invariantly(this.runtimeType);
         this.invariantTypeResolver = var1;
      }

      return var1;
   }

   @NullableDecl
   private Type getOwnerTypeIfPresent() {
      Type var1 = this.runtimeType;
      if (var1 instanceof ParameterizedType) {
         return ((ParameterizedType)var1).getOwnerType();
      } else {
         return var1 instanceof Class ? ((Class)var1).getEnclosingClass() : null;
      }
   }

   private ImmutableSet<Class<? super T>> getRawTypes() {
      ImmutableSet.Builder var1 = ImmutableSet.builder();
      (new TypeVisitor(this, var1) {
         final TypeToken this$0;
         final ImmutableSet.Builder val$builder;

         {
            this.this$0 = var1;
            this.val$builder = var2;
         }

         void visitClass(Class<?> var1) {
            this.val$builder.add((Object)var1);
         }

         void visitGenericArrayType(GenericArrayType var1) {
            this.val$builder.add((Object)Types.getArrayClass(TypeToken.of(var1.getGenericComponentType()).getRawType()));
         }

         void visitParameterizedType(ParameterizedType var1) {
            this.val$builder.add((Object)((Class)var1.getRawType()));
         }

         void visitTypeVariable(TypeVariable<?> var1) {
            this.visit(var1.getBounds());
         }

         void visitWildcardType(WildcardType var1) {
            this.visit(var1.getUpperBounds());
         }
      }).visit(new Type[]{this.runtimeType});
      return var1.build();
   }

   private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> var1, Type[] var2) {
      if (var2.length > 0) {
         return of(var2[0]).getSubtype(var1);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(" isn't a subclass of ");
         var3.append(this);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> var1, Type[] var2) {
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         TypeToken var5 = of(var2[var3]);
         if (var5.isSubtypeOf((Type)var1)) {
            return var5.getSupertype(var1);
         }
      }

      StringBuilder var6 = new StringBuilder();
      var6.append(var1);
      var6.append(" isn't a super type of ");
      var6.append(this);
      throw new IllegalArgumentException(var6.toString());
   }

   private boolean is(Type var1, TypeVariable<?> var2) {
      boolean var4 = this.runtimeType.equals(var1);
      boolean var3 = true;
      if (var4) {
         return true;
      } else if (!(var1 instanceof WildcardType)) {
         return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(var1));
      } else {
         WildcardType var5 = canonicalizeWildcardType(var2, (WildcardType)var1);
         if (!every(var5.getUpperBounds()).isSupertypeOf(this.runtimeType) || !every(var5.getLowerBounds()).isSubtypeOf(this.runtimeType)) {
            var3 = false;
         }

         return var3;
      }
   }

   private boolean isOwnedBySubtypeOf(Type var1) {
      Iterator var2 = this.getTypes().iterator();

      Type var3;
      do {
         if (!var2.hasNext()) {
            return false;
         }

         var3 = ((TypeToken)var2.next()).getOwnerTypeIfPresent();
      } while(var3 == null || !of(var3).isSubtypeOf(var1));

      return true;
   }

   private boolean isSubtypeOfArrayType(GenericArrayType var1) {
      Type var2 = this.runtimeType;
      if (var2 instanceof Class) {
         Class var3 = (Class)var2;
         return !var3.isArray() ? false : of(var3.getComponentType()).isSubtypeOf(var1.getGenericComponentType());
      } else {
         return var2 instanceof GenericArrayType ? of(((GenericArrayType)var2).getGenericComponentType()).isSubtypeOf(var1.getGenericComponentType()) : false;
      }
   }

   private boolean isSubtypeOfParameterizedType(ParameterizedType var1) {
      Class var5 = of((Type)var1).getRawType();
      boolean var4 = this.someRawTypeIsSubclassOf(var5);
      boolean var3 = false;
      if (!var4) {
         return false;
      } else {
         TypeVariable[] var6 = var5.getTypeParameters();
         Type[] var7 = var1.getActualTypeArguments();

         for(int var2 = 0; var2 < var6.length; ++var2) {
            if (!of(this.getCovariantTypeResolver().resolveType(var6[var2])).is(var7[var2], var6[var2])) {
               return false;
            }
         }

         if (Modifier.isStatic(((Class)var1.getRawType()).getModifiers()) || var1.getOwnerType() == null || this.isOwnedBySubtypeOf(var1.getOwnerType())) {
            var3 = true;
         }

         return var3;
      }
   }

   private boolean isSupertypeOfArray(GenericArrayType var1) {
      Type var2 = this.runtimeType;
      if (var2 instanceof Class) {
         Class var3 = (Class)var2;
         return !var3.isArray() ? var3.isAssignableFrom(Object[].class) : of(var1.getGenericComponentType()).isSubtypeOf((Type)var3.getComponentType());
      } else {
         return var2 instanceof GenericArrayType ? of(var1.getGenericComponentType()).isSubtypeOf(((GenericArrayType)this.runtimeType).getGenericComponentType()) : false;
      }
   }

   private boolean isWrapper() {
      return Primitives.allWrapperTypes().contains(this.runtimeType);
   }

   private static Type newArrayClassOrGenericArrayType(Type var0) {
      return Types.JavaVersion.JAVA7.newArrayType(var0);
   }

   public static <T> TypeToken<T> of(Class<T> var0) {
      return new SimpleTypeToken(var0);
   }

   public static TypeToken<?> of(Type var0) {
      return new SimpleTypeToken(var0);
   }

   private TypeToken<?> resolveSupertype(Type var1) {
      TypeToken var2 = of(this.getCovariantTypeResolver().resolveType(var1));
      var2.covariantTypeResolver = this.covariantTypeResolver;
      var2.invariantTypeResolver = this.invariantTypeResolver;
      return var2;
   }

   private Type resolveTypeArgsForSubclass(Class<?> var1) {
      if (!(this.runtimeType instanceof Class) || var1.getTypeParameters().length != 0 && this.getRawType().getTypeParameters().length == 0) {
         TypeToken var3 = toGenericType(var1);
         Type var2 = var3.getSupertype(this.getRawType()).runtimeType;
         return (new TypeResolver()).where(var2, this.runtimeType).resolveType(var3.runtimeType);
      } else {
         return var1;
      }
   }

   private boolean someRawTypeIsSubclassOf(Class<?> var1) {
      UnmodifiableIterator var2 = this.getRawTypes().iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!var1.isAssignableFrom((Class)var2.next()));

      return true;
   }

   static <T> TypeToken<? extends T> toGenericType(Class<T> var0) {
      if (var0.isArray()) {
         return of(Types.newArrayType(toGenericType(var0.getComponentType()).runtimeType));
      } else {
         TypeVariable[] var2 = var0.getTypeParameters();
         Type var1;
         if (var0.isMemberClass() && !Modifier.isStatic(var0.getModifiers())) {
            var1 = toGenericType(var0.getEnclosingClass()).runtimeType;
         } else {
            var1 = null;
         }

         return var2.length > 0 || var1 != null && var1 != var0.getEnclosingClass() ? of((Type)Types.newParameterizedTypeWithOwner(var1, var0, var2)) : of(var0);
      }
   }

   public final Invokable<T, T> constructor(Constructor<?> var1) {
      boolean var2;
      if (var1.getDeclaringClass() == this.getRawType()) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "%s not declared by %s", var1, this.getRawType());
      return new Invokable.ConstructorInvokable<T>(this, var1) {
         final TypeToken this$0;

         {
            this.this$0 = var1;
         }

         Type[] getGenericExceptionTypes() {
            return this.this$0.getCovariantTypeResolver().resolveTypesInPlace(super.getGenericExceptionTypes());
         }

         Type[] getGenericParameterTypes() {
            return this.this$0.getInvariantTypeResolver().resolveTypesInPlace(super.getGenericParameterTypes());
         }

         Type getGenericReturnType() {
            return this.this$0.getCovariantTypeResolver().resolveType(super.getGenericReturnType());
         }

         public TypeToken<T> getOwnerType() {
            return this.this$0;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.getOwnerType());
            var1.append("(");
            var1.append(Joiner.on(", ").join(this.getGenericParameterTypes()));
            var1.append(")");
            return var1.toString();
         }
      };
   }

   public boolean equals(@NullableDecl Object var1) {
      if (var1 instanceof TypeToken) {
         TypeToken var2 = (TypeToken)var1;
         return this.runtimeType.equals(var2.runtimeType);
      } else {
         return false;
      }
   }

   @NullableDecl
   public final TypeToken<?> getComponentType() {
      Type var1 = Types.getComponentType(this.runtimeType);
      return var1 == null ? null : of(var1);
   }

   final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
      Type var3 = this.runtimeType;
      if (var3 instanceof TypeVariable) {
         return this.boundsAsInterfaces(((TypeVariable)var3).getBounds());
      } else if (var3 instanceof WildcardType) {
         return this.boundsAsInterfaces(((WildcardType)var3).getUpperBounds());
      } else {
         ImmutableList.Builder var4 = ImmutableList.builder();
         Type[] var5 = this.getRawType().getGenericInterfaces();
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var4.add((Object)this.resolveSupertype(var5[var1]));
         }

         return var4.build();
      }
   }

   @NullableDecl
   final TypeToken<? super T> getGenericSuperclass() {
      Type var1 = this.runtimeType;
      if (var1 instanceof TypeVariable) {
         return this.boundAsSuperclass(((TypeVariable)var1).getBounds()[0]);
      } else if (var1 instanceof WildcardType) {
         return this.boundAsSuperclass(((WildcardType)var1).getUpperBounds()[0]);
      } else {
         var1 = this.getRawType().getGenericSuperclass();
         return var1 == null ? null : this.resolveSupertype(var1);
      }
   }

   public final Class<? super T> getRawType() {
      return (Class)this.getRawTypes().iterator().next();
   }

   public final TypeToken<? extends T> getSubtype(Class<?> var1) {
      Preconditions.checkArgument(this.runtimeType instanceof TypeVariable ^ true, "Cannot get subtype of type variable <%s>", this);
      Type var2 = this.runtimeType;
      if (var2 instanceof WildcardType) {
         return this.getSubtypeFromLowerBounds(var1, ((WildcardType)var2).getLowerBounds());
      } else if (this.isArray()) {
         return this.getArraySubtype(var1);
      } else {
         Preconditions.checkArgument(this.getRawType().isAssignableFrom(var1), "%s isn't a subclass of %s", var1, this);
         TypeToken var3 = of(this.resolveTypeArgsForSubclass(var1));
         Preconditions.checkArgument(var3.isSubtypeOf(this), "%s does not appear to be a subtype of %s", var3, this);
         return var3;
      }
   }

   public final TypeToken<? super T> getSupertype(Class<? super T> var1) {
      Preconditions.checkArgument(this.someRawTypeIsSubclassOf(var1), "%s is not a super class of %s", var1, this);
      Type var2 = this.runtimeType;
      if (var2 instanceof TypeVariable) {
         return this.getSupertypeFromUpperBounds(var1, ((TypeVariable)var2).getBounds());
      } else if (var2 instanceof WildcardType) {
         return this.getSupertypeFromUpperBounds(var1, ((WildcardType)var2).getUpperBounds());
      } else {
         return var1.isArray() ? this.getArraySupertype(var1) : this.resolveSupertype(toGenericType(var1).runtimeType);
      }
   }

   public final Type getType() {
      return this.runtimeType;
   }

   public final TypeToken<T>.TypeSet getTypes() {
      return new TypeSet(this);
   }

   public int hashCode() {
      return this.runtimeType.hashCode();
   }

   public final boolean isArray() {
      boolean var1;
      if (this.getComponentType() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isPrimitive() {
      Type var2 = this.runtimeType;
      boolean var1;
      if (var2 instanceof Class && ((Class)var2).isPrimitive()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isSubtypeOf(TypeToken<?> var1) {
      return this.isSubtypeOf(var1.getType());
   }

   public final boolean isSubtypeOf(Type var1) {
      Preconditions.checkNotNull(var1);
      if (var1 instanceof WildcardType) {
         return any(((WildcardType)var1).getLowerBounds()).isSupertypeOf(this.runtimeType);
      } else {
         Type var4 = this.runtimeType;
         if (var4 instanceof WildcardType) {
            return any(((WildcardType)var4).getUpperBounds()).isSubtypeOf(var1);
         } else {
            boolean var3 = var4 instanceof TypeVariable;
            boolean var2 = false;
            if (!var3) {
               if (var4 instanceof GenericArrayType) {
                  return of(var1).isSupertypeOfArray((GenericArrayType)this.runtimeType);
               } else if (var1 instanceof Class) {
                  return this.someRawTypeIsSubclassOf((Class)var1);
               } else if (var1 instanceof ParameterizedType) {
                  return this.isSubtypeOfParameterizedType((ParameterizedType)var1);
               } else {
                  return var1 instanceof GenericArrayType ? this.isSubtypeOfArrayType((GenericArrayType)var1) : false;
               }
            } else {
               if (var4.equals(var1) || any(((TypeVariable)this.runtimeType).getBounds()).isSubtypeOf(var1)) {
                  var2 = true;
               }

               return var2;
            }
         }
      }
   }

   public final boolean isSupertypeOf(TypeToken<?> var1) {
      return var1.isSubtypeOf(this.getType());
   }

   public final boolean isSupertypeOf(Type var1) {
      return of(var1).isSubtypeOf(this.getType());
   }

   public final Invokable<T, Object> method(Method var1) {
      Preconditions.checkArgument(this.someRawTypeIsSubclassOf(var1.getDeclaringClass()), "%s not declared by %s", var1, this);
      return new Invokable.MethodInvokable<T>(this, var1) {
         final TypeToken this$0;

         {
            this.this$0 = var1;
         }

         Type[] getGenericExceptionTypes() {
            return this.this$0.getCovariantTypeResolver().resolveTypesInPlace(super.getGenericExceptionTypes());
         }

         Type[] getGenericParameterTypes() {
            return this.this$0.getInvariantTypeResolver().resolveTypesInPlace(super.getGenericParameterTypes());
         }

         Type getGenericReturnType() {
            return this.this$0.getCovariantTypeResolver().resolveType(super.getGenericReturnType());
         }

         public TypeToken<T> getOwnerType() {
            return this.this$0;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.getOwnerType());
            var1.append(".");
            var1.append(super.toString());
            return var1.toString();
         }
      };
   }

   final TypeToken<T> rejectTypeVariables() {
      (new TypeVisitor(this) {
         final TypeToken this$0;

         {
            this.this$0 = var1;
         }

         void visitGenericArrayType(GenericArrayType var1) {
            this.visit(new Type[]{var1.getGenericComponentType()});
         }

         void visitParameterizedType(ParameterizedType var1) {
            this.visit(var1.getActualTypeArguments());
            this.visit(new Type[]{var1.getOwnerType()});
         }

         void visitTypeVariable(TypeVariable<?> var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.this$0.runtimeType);
            var2.append("contains a type variable and is not safe for the operation");
            throw new IllegalArgumentException(var2.toString());
         }

         void visitWildcardType(WildcardType var1) {
            this.visit(var1.getLowerBounds());
            this.visit(var1.getUpperBounds());
         }
      }).visit(new Type[]{this.runtimeType});
      return this;
   }

   public final TypeToken<?> resolveType(Type var1) {
      Preconditions.checkNotNull(var1);
      return of(this.getInvariantTypeResolver().resolveType(var1));
   }

   public String toString() {
      return Types.toString(this.runtimeType);
   }

   public final TypeToken<T> unwrap() {
      return this.isWrapper() ? of(Primitives.unwrap((Class)this.runtimeType)) : this;
   }

   public final <X> TypeToken<T> where(TypeParameter<X> var1, TypeToken<X> var2) {
      return new SimpleTypeToken((new TypeResolver()).where(ImmutableMap.of(new TypeResolver.TypeVariableKey(var1.typeVariable), var2.runtimeType)).resolveType(this.runtimeType));
   }

   public final <X> TypeToken<T> where(TypeParameter<X> var1, Class<X> var2) {
      return this.where(var1, of(var2));
   }

   public final TypeToken<T> wrap() {
      return this.isPrimitive() ? of(Primitives.wrap((Class)this.runtimeType)) : this;
   }

   protected Object writeReplace() {
      return of((new TypeResolver()).resolveType(this.runtimeType));
   }

   private static class Bounds {
      private final Type[] bounds;
      private final boolean target;

      Bounds(Type[] var1, boolean var2) {
         this.bounds = var1;
         this.target = var2;
      }

      boolean isSubtypeOf(Type var1) {
         Type[] var6 = this.bounds;
         int var3 = var6.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            boolean var4 = TypeToken.of(var6[var2]).isSubtypeOf(var1);
            boolean var5 = this.target;
            if (var4 == var5) {
               return var5;
            }
         }

         return this.target ^ true;
      }

      boolean isSupertypeOf(Type var1) {
         TypeToken var6 = TypeToken.of(var1);
         Type[] var7 = this.bounds;
         int var3 = var7.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            boolean var5 = var6.isSubtypeOf(var7[var2]);
            boolean var4 = this.target;
            if (var5 == var4) {
               return var4;
            }
         }

         return this.target ^ true;
      }
   }

   private final class ClassSet extends TypeToken<T>.TypeSet {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      private transient ImmutableSet<TypeToken<? super T>> classes;
      final TypeToken this$0;

      private ClassSet(TypeToken var1) {
         super(var1);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ClassSet(TypeToken var1, Object var2) {
         this(var1);
      }

      private Object readResolve() {
         return this.this$0.getTypes().classes();
      }

      public TypeToken<T>.TypeSet classes() {
         return this;
      }

      protected Set<TypeToken<? super T>> delegate() {
         ImmutableSet var2 = this.classes;
         ImmutableSet var1 = var2;
         if (var2 == null) {
            var1 = FluentIterable.from((Iterable)TypeToken.TypeCollector.FOR_GENERIC_TYPE.classesOnly().collectTypes((Object)this.this$0)).filter((Predicate)TypeToken.TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).toSet();
            this.classes = var1;
         }

         return var1;
      }

      public TypeToken<T>.TypeSet interfaces() {
         throw new UnsupportedOperationException("classes().interfaces() not supported.");
      }

      public Set<Class<? super T>> rawTypes() {
         return ImmutableSet.copyOf((Collection)TypeToken.TypeCollector.FOR_RAW_TYPE.classesOnly().collectTypes((Iterable)this.this$0.getRawTypes()));
      }
   }

   private final class InterfaceSet extends TypeToken<T>.TypeSet {
      private static final long serialVersionUID = 0L;
      private final transient TypeToken<T>.TypeSet allTypes;
      @MonotonicNonNullDecl
      private transient ImmutableSet<TypeToken<? super T>> interfaces;
      final TypeToken this$0;

      InterfaceSet(TypeToken var1, TypeSet var2) {
         super(var1);
         this.this$0 = var1;
         this.allTypes = var2;
      }

      private Object readResolve() {
         return this.this$0.getTypes().interfaces();
      }

      public TypeToken<T>.TypeSet classes() {
         throw new UnsupportedOperationException("interfaces().classes() not supported.");
      }

      protected Set<TypeToken<? super T>> delegate() {
         ImmutableSet var2 = this.interfaces;
         ImmutableSet var1 = var2;
         if (var2 == null) {
            var1 = FluentIterable.from((Iterable)this.allTypes).filter((Predicate)TypeToken.TypeFilter.INTERFACE_ONLY).toSet();
            this.interfaces = var1;
         }

         return var1;
      }

      public TypeToken<T>.TypeSet interfaces() {
         return this;
      }

      public Set<Class<? super T>> rawTypes() {
         return FluentIterable.from((Iterable)TypeToken.TypeCollector.FOR_RAW_TYPE.collectTypes((Iterable)this.this$0.getRawTypes())).filter(new Predicate<Class<?>>(this) {
            final InterfaceSet this$1;

            {
               this.this$1 = var1;
            }

            public boolean apply(Class<?> var1) {
               return var1.isInterface();
            }
         }).toSet();
      }
   }

   private static final class SimpleTypeToken<T> extends TypeToken<T> {
      private static final long serialVersionUID = 0L;

      SimpleTypeToken(Type var1) {
         super(var1, null);
      }
   }

   private abstract static class TypeCollector<K> {
      static final TypeCollector<TypeToken<?>> FOR_GENERIC_TYPE = new TypeCollector<TypeToken<?>>() {
         Iterable<? extends TypeToken<?>> getInterfaces(TypeToken<?> var1) {
            return var1.getGenericInterfaces();
         }

         Class<?> getRawType(TypeToken<?> var1) {
            return var1.getRawType();
         }

         @NullableDecl
         TypeToken<?> getSuperclass(TypeToken<?> var1) {
            return var1.getGenericSuperclass();
         }
      };
      static final TypeCollector<Class<?>> FOR_RAW_TYPE = new TypeCollector<Class<?>>() {
         Iterable<? extends Class<?>> getInterfaces(Class<?> var1) {
            return Arrays.asList(var1.getInterfaces());
         }

         Class<?> getRawType(Class<?> var1) {
            return var1;
         }

         @NullableDecl
         Class<?> getSuperclass(Class<?> var1) {
            return var1.getSuperclass();
         }
      };

      private TypeCollector() {
      }

      // $FF: synthetic method
      TypeCollector(Object var1) {
         this();
      }

      private int collectTypes(K var1, Map<? super K, Integer> var2) {
         Integer var5 = (Integer)var2.get(var1);
         if (var5 != null) {
            return var5;
         } else {
            int var3 = this.getRawType(var1).isInterface();

            for(Iterator var6 = this.getInterfaces(var1).iterator(); var6.hasNext(); var3 = Math.max(var3, this.collectTypes(var6.next(), var2))) {
            }

            Object var7 = this.getSuperclass(var1);
            int var4 = var3;
            if (var7 != null) {
               var4 = Math.max(var3, this.collectTypes(var7, var2));
            }

            var3 = var4 + 1;
            var2.put(var1, var3);
            return var3;
         }
      }

      private static <K, V> ImmutableList<K> sortKeysByValue(Map<K, V> var0, Comparator<? super V> var1) {
         return (new Ordering<K>(var1, var0) {
            final Map val$map;
            final Comparator val$valueComparator;

            {
               this.val$valueComparator = var1;
               this.val$map = var2;
            }

            public int compare(K var1, K var2) {
               return this.val$valueComparator.compare(this.val$map.get(var1), this.val$map.get(var2));
            }
         }).immutableSortedCopy(var0.keySet());
      }

      final TypeCollector<K> classesOnly() {
         return new ForwardingTypeCollector<K>(this, this) {
            final TypeCollector this$0;

            {
               this.this$0 = var1;
            }

            ImmutableList<K> collectTypes(Iterable<? extends K> var1) {
               ImmutableList.Builder var2 = ImmutableList.builder();
               Iterator var3 = var1.iterator();

               while(var3.hasNext()) {
                  Object var4 = var3.next();
                  if (!this.getRawType(var4).isInterface()) {
                     var2.add(var4);
                  }
               }

               return super.collectTypes(var2.build());
            }

            Iterable<? extends K> getInterfaces(K var1) {
               return ImmutableSet.of();
            }
         };
      }

      ImmutableList<K> collectTypes(Iterable<? extends K> var1) {
         HashMap var2 = Maps.newHashMap();
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.collectTypes(var3.next(), var2);
         }

         return sortKeysByValue(var2, Ordering.natural().reverse());
      }

      final ImmutableList<K> collectTypes(K var1) {
         return this.collectTypes((Iterable)ImmutableList.of(var1));
      }

      abstract Iterable<? extends K> getInterfaces(K var1);

      abstract Class<?> getRawType(K var1);

      @NullableDecl
      abstract K getSuperclass(K var1);

      private static class ForwardingTypeCollector<K> extends TypeCollector<K> {
         private final TypeCollector<K> delegate;

         ForwardingTypeCollector(TypeCollector<K> var1) {
            super(null);
            this.delegate = var1;
         }

         Iterable<? extends K> getInterfaces(K var1) {
            return this.delegate.getInterfaces(var1);
         }

         Class<?> getRawType(K var1) {
            return this.delegate.getRawType(var1);
         }

         K getSuperclass(K var1) {
            return this.delegate.getSuperclass(var1);
         }
      }
   }

   private static enum TypeFilter implements Predicate<TypeToken<?>> {
      private static final TypeFilter[] $VALUES;
      IGNORE_TYPE_VARIABLE_OR_WILDCARD,
      INTERFACE_ONLY;

      static {
         TypeFilter var0 = new TypeFilter("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0) {
            public boolean apply(TypeToken<?> var1) {
               boolean var2;
               if (!(var1.runtimeType instanceof TypeVariable) && !(var1.runtimeType instanceof WildcardType)) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return var2;
            }
         };
         IGNORE_TYPE_VARIABLE_OR_WILDCARD = var0;
         TypeFilter var1 = new TypeFilter("INTERFACE_ONLY", 1) {
            public boolean apply(TypeToken<?> var1) {
               return var1.getRawType().isInterface();
            }
         };
         INTERFACE_ONLY = var1;
         $VALUES = new TypeFilter[]{var0, var1};
      }

      private TypeFilter() {
      }

      // $FF: synthetic method
      TypeFilter(Object var3) {
         this();
      }
   }

   public class TypeSet extends ForwardingSet<TypeToken<? super T>> implements Serializable {
      private static final long serialVersionUID = 0L;
      final TypeToken this$0;
      @MonotonicNonNullDecl
      private transient ImmutableSet<TypeToken<? super T>> types;

      TypeSet(TypeToken var1) {
         this.this$0 = var1;
      }

      public TypeToken<T>.TypeSet classes() {
         return this.this$0.new ClassSet(this.this$0);
      }

      protected Set<TypeToken<? super T>> delegate() {
         ImmutableSet var2 = this.types;
         ImmutableSet var1 = var2;
         if (var2 == null) {
            var1 = FluentIterable.from((Iterable)TypeToken.TypeCollector.FOR_GENERIC_TYPE.collectTypes((Object)this.this$0)).filter((Predicate)TypeToken.TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).toSet();
            this.types = var1;
         }

         return var1;
      }

      public TypeToken<T>.TypeSet interfaces() {
         return this.this$0.new InterfaceSet(this.this$0, this);
      }

      public Set<Class<? super T>> rawTypes() {
         return ImmutableSet.copyOf((Collection)TypeToken.TypeCollector.FOR_RAW_TYPE.collectTypes((Iterable)this.this$0.getRawTypes()));
      }
   }
}
