package com.google.common.reflect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class Invokable<T, R> extends Element implements GenericDeclaration {
   <M extends AccessibleObject & Member> Invokable(M var1) {
      super(var1);
   }

   public static <T> Invokable<T, T> from(Constructor<T> var0) {
      return new ConstructorInvokable(var0);
   }

   public static Invokable<?, Object> from(Method var0) {
      return new MethodInvokable(var0);
   }

   public final Class<? super T> getDeclaringClass() {
      return super.getDeclaringClass();
   }

   public final ImmutableList<TypeToken<? extends Throwable>> getExceptionTypes() {
      ImmutableList.Builder var4 = ImmutableList.builder();
      Type[] var3 = this.getGenericExceptionTypes();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var4.add((Object)TypeToken.of(var3[var1]));
      }

      return var4.build();
   }

   abstract Type[] getGenericExceptionTypes();

   abstract Type[] getGenericParameterTypes();

   abstract Type getGenericReturnType();

   public TypeToken<T> getOwnerType() {
      return TypeToken.of(this.getDeclaringClass());
   }

   abstract Annotation[][] getParameterAnnotations();

   public final ImmutableList<Parameter> getParameters() {
      Type[] var2 = this.getGenericParameterTypes();
      Annotation[][] var4 = this.getParameterAnnotations();
      ImmutableList.Builder var3 = ImmutableList.builder();

      for(int var1 = 0; var1 < var2.length; ++var1) {
         var3.add((Object)(new Parameter(this, var1, TypeToken.of(var2[var1]), var4[var1])));
      }

      return var3.build();
   }

   public final TypeToken<? extends R> getReturnType() {
      return TypeToken.of(this.getGenericReturnType());
   }

   public final R invoke(@NullableDecl T var1, Object... var2) throws InvocationTargetException, IllegalAccessException {
      return this.invokeInternal(var1, (Object[])Preconditions.checkNotNull(var2));
   }

   abstract Object invokeInternal(@NullableDecl Object var1, Object[] var2) throws InvocationTargetException, IllegalAccessException;

   public abstract boolean isOverridable();

   public abstract boolean isVarArgs();

   public final <R1 extends R> Invokable<T, R1> returning(TypeToken<R1> var1) {
      if (var1.isSupertypeOf(this.getReturnType())) {
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invokable is known to return ");
         var2.append(this.getReturnType());
         var2.append(", not ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public final <R1 extends R> Invokable<T, R1> returning(Class<R1> var1) {
      return this.returning(TypeToken.of(var1));
   }

   static class ConstructorInvokable<T> extends Invokable<T, T> {
      final Constructor<?> constructor;

      ConstructorInvokable(Constructor<?> var1) {
         super(var1);
         this.constructor = var1;
      }

      private boolean mayNeedHiddenThis() {
         Class var2 = this.constructor.getDeclaringClass();
         Constructor var3 = var2.getEnclosingConstructor();
         boolean var1 = true;
         if (var3 != null) {
            return true;
         } else {
            Method var4 = var2.getEnclosingMethod();
            if (var4 != null) {
               return Modifier.isStatic(var4.getModifiers()) ^ true;
            } else {
               if (var2.getEnclosingClass() == null || Modifier.isStatic(var2.getModifiers())) {
                  var1 = false;
               }

               return var1;
            }
         }
      }

      Type[] getGenericExceptionTypes() {
         return this.constructor.getGenericExceptionTypes();
      }

      Type[] getGenericParameterTypes() {
         Type[] var2 = this.constructor.getGenericParameterTypes();
         Type[] var1 = var2;
         if (var2.length > 0) {
            var1 = var2;
            if (this.mayNeedHiddenThis()) {
               Class[] var3 = this.constructor.getParameterTypes();
               var1 = var2;
               if (var2.length == var3.length) {
                  var1 = var2;
                  if (var3[0] == this.getDeclaringClass().getEnclosingClass()) {
                     var1 = (Type[])Arrays.copyOfRange(var2, 1, var2.length);
                  }
               }
            }
         }

         return var1;
      }

      Type getGenericReturnType() {
         Class var2 = this.getDeclaringClass();
         TypeVariable[] var3 = var2.getTypeParameters();
         Object var1 = var2;
         if (var3.length > 0) {
            var1 = Types.newParameterizedType(var2, var3);
         }

         return (Type)var1;
      }

      final Annotation[][] getParameterAnnotations() {
         return this.constructor.getParameterAnnotations();
      }

      public final TypeVariable<?>[] getTypeParameters() {
         TypeVariable[] var2 = this.getDeclaringClass().getTypeParameters();
         TypeVariable[] var3 = this.constructor.getTypeParameters();
         TypeVariable[] var1 = new TypeVariable[var2.length + var3.length];
         System.arraycopy(var2, 0, var1, 0, var2.length);
         System.arraycopy(var3, 0, var1, var2.length, var3.length);
         return var1;
      }

      final Object invokeInternal(@NullableDecl Object var1, Object[] var2) throws InvocationTargetException, IllegalAccessException {
         try {
            var1 = this.constructor.newInstance(var2);
            return var1;
         } catch (InstantiationException var3) {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.constructor);
            var4.append(" failed.");
            throw new RuntimeException(var4.toString(), var3);
         }
      }

      public final boolean isOverridable() {
         return false;
      }

      public final boolean isVarArgs() {
         return this.constructor.isVarArgs();
      }
   }

   static class MethodInvokable<T> extends Invokable<T, Object> {
      final Method method;

      MethodInvokable(Method var1) {
         super(var1);
         this.method = var1;
      }

      Type[] getGenericExceptionTypes() {
         return this.method.getGenericExceptionTypes();
      }

      Type[] getGenericParameterTypes() {
         return this.method.getGenericParameterTypes();
      }

      Type getGenericReturnType() {
         return this.method.getGenericReturnType();
      }

      final Annotation[][] getParameterAnnotations() {
         return this.method.getParameterAnnotations();
      }

      public final TypeVariable<?>[] getTypeParameters() {
         return this.method.getTypeParameters();
      }

      final Object invokeInternal(@NullableDecl Object var1, Object[] var2) throws InvocationTargetException, IllegalAccessException {
         return this.method.invoke(var1, var2);
      }

      public final boolean isOverridable() {
         boolean var1;
         if (!this.isFinal() && !this.isPrivate() && !this.isStatic() && !Modifier.isFinal(this.getDeclaringClass().getModifiers())) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isVarArgs() {
         return this.method.isVarArgs();
      }
   }
}
