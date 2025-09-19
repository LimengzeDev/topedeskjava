package org.mockito.internal.util.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.util.MockUtil;
import org.mockito.plugins.MemberAccessor;

public class FieldInitializer {
   private final Field field;
   private final Object fieldOwner;
   private final ConstructorInstantiator instantiator;

   public FieldInitializer(Object var1, Field var2) {
      this(var1, var2, (ConstructorInstantiator)(new NoArgConstructorInstantiator(var1, var2)));
   }

   public FieldInitializer(Object var1, Field var2, ConstructorArgumentResolver var3) {
      this(var1, var2, (ConstructorInstantiator)(new ParameterizedConstructorInstantiator(var1, var2, var3)));
   }

   private FieldInitializer(Object var1, Field var2, ConstructorInstantiator var3) {
      if ((new FieldReader(var1, var2)).isNull()) {
         this.checkNotLocal(var2);
         this.checkNotInner(var2);
         this.checkNotInterface(var2);
         this.checkNotEnum(var2);
         this.checkNotAbstract(var2);
      }

      this.fieldOwner = var1;
      this.field = var2;
      this.instantiator = var3;
   }

   private FieldInitializationReport acquireFieldInstance() throws IllegalAccessException {
      Object var1 = Plugins.getMemberAccessor().get(this.field, this.fieldOwner);
      return var1 != null ? new FieldInitializationReport(var1, false, false) : this.instantiator.instantiate();
   }

   private void checkNotAbstract(Field var1) {
      if (Modifier.isAbstract(var1.getType().getModifiers())) {
         String var2 = var1.getType().getSimpleName();
         StringBuilder var3 = new StringBuilder();
         var3.append("the type '");
         var3.append(var2);
         var3.append("' is an abstract class.");
         throw new MockitoException(var3.toString());
      }
   }

   private void checkNotEnum(Field var1) {
      if (var1.getType().isEnum()) {
         String var2 = var1.getType().getSimpleName();
         StringBuilder var3 = new StringBuilder();
         var3.append("the type '");
         var3.append(var2);
         var3.append("' is an enum.");
         throw new MockitoException(var3.toString());
      }
   }

   private void checkNotInner(Field var1) {
      Class var3 = var1.getType();
      if (var3.isMemberClass() && !Modifier.isStatic(var3.getModifiers())) {
         String var2 = var3.getSimpleName();
         StringBuilder var4 = new StringBuilder();
         var4.append("the type '");
         var4.append(var2);
         var4.append("' is an inner non static class.");
         throw new MockitoException(var4.toString());
      }
   }

   private void checkNotInterface(Field var1) {
      if (var1.getType().isInterface()) {
         String var2 = var1.getType().getSimpleName();
         StringBuilder var3 = new StringBuilder();
         var3.append("the type '");
         var3.append(var2);
         var3.append("' is an interface.");
         throw new MockitoException(var3.toString());
      }
   }

   private void checkNotLocal(Field var1) {
      if (var1.getType().isLocalClass()) {
         String var2 = var1.getType().getSimpleName();
         StringBuilder var3 = new StringBuilder();
         var3.append("the type '");
         var3.append(var2);
         var3.append("' is a local class.");
         throw new MockitoException(var3.toString());
      }
   }

   public FieldInitializationReport initialize() {
      try {
         FieldInitializationReport var1 = this.acquireFieldInstance();
         return var1;
      } catch (IllegalAccessException var5) {
         String var3 = this.field.getName();
         String var4 = this.field.getType().getSimpleName();
         StringBuilder var2 = new StringBuilder();
         var2.append("Problems initializing field '");
         var2.append(var3);
         var2.append("' of type '");
         var2.append(var4);
         var2.append("'");
         throw new MockitoException(var2.toString(), var5);
      }
   }

   public interface ConstructorArgumentResolver {
      Object[] resolveTypeInstances(Class<?>... var1);
   }

   private interface ConstructorInstantiator {
      FieldInitializationReport instantiate();
   }

   static class NoArgConstructorInstantiator implements ConstructorInstantiator {
      private final Field field;
      private final Object testClass;

      NoArgConstructorInstantiator(Object var1, Field var2) {
         this.testClass = var1;
         this.field = var2;
      }

      public FieldInitializationReport instantiate() {
         MemberAccessor var2 = Plugins.getMemberAccessor();

         StringBuilder var1;
         String var3;
         try {
            Object var9 = var2.newInstance(this.field.getType().getDeclaredConstructor());
            var2.set(this.field, this.testClass, var9);
            FieldInitializationReport var10 = new FieldInitializationReport(var2.get(this.field, this.testClass), true, false);
            return var10;
         } catch (NoSuchMethodException var5) {
            var3 = this.field.getType().getSimpleName();
            var1 = new StringBuilder();
            var1.append("the type '");
            var1.append(var3);
            var1.append("' has no default constructor");
            throw new MockitoException(var1.toString(), var5);
         } catch (InvocationTargetException var6) {
            var3 = this.field.getType().getSimpleName();
            Throwable var12 = var6.getTargetException();
            StringBuilder var4 = new StringBuilder();
            var4.append("the default constructor of type '");
            var4.append(var3);
            var4.append("' has raised an exception (see the stack trace for cause): ");
            var4.append(var12);
            throw new MockitoException(var4.toString(), var6);
         } catch (InstantiationException var7) {
            var1 = new StringBuilder();
            var1.append("InstantiationException (see the stack trace for cause): ");
            var1.append(var7);
            throw new MockitoException(var1.toString(), var7);
         } catch (IllegalAccessException var8) {
            StringBuilder var11 = new StringBuilder();
            var11.append("IllegalAccessException (see the stack trace for cause): ");
            var11.append(var8);
            throw new MockitoException(var11.toString(), var8);
         }
      }
   }

   static class ParameterizedConstructorInstantiator implements ConstructorInstantiator {
      private final ConstructorArgumentResolver argResolver;
      private final Comparator<Constructor<?>> byParameterNumber = new Comparator<Constructor<?>>(this) {
         final ParameterizedConstructorInstantiator this$0;

         {
            this.this$0 = var1;
         }

         private int countMockableParams(Constructor<?> var1) {
            Class[] var6 = var1.getParameterTypes();
            int var5 = var6.length;
            int var4 = 0;

            int var2;
            int var3;
            for(var3 = 0; var4 < var5; var3 = var2) {
               var2 = var3;
               if (MockUtil.typeMockabilityOf(var6[var4], (String)null).mockable()) {
                  var2 = var3 + 1;
               }

               ++var4;
            }

            return var3;
         }

         public int compare(Constructor<?> var1, Constructor<?> var2) {
            int var3 = var2.getParameterTypes().length - var1.getParameterTypes().length;
            if (var3 == 0) {
               var3 = this.countMockableParams(var1);
               return this.countMockableParams(var2) - var3;
            } else {
               return var3;
            }
         }
      };
      private final Field field;
      private final Object testClass;

      ParameterizedConstructorInstantiator(Object var1, Field var2, ConstructorArgumentResolver var3) {
         this.testClass = var1;
         this.field = var2;
         this.argResolver = var3;
      }

      private Constructor<?> biggestConstructor(Class<?> var1) {
         List var2 = Arrays.asList(var1.getDeclaredConstructors());
         Collections.sort(var2, this.byParameterNumber);
         Constructor var3 = (Constructor)var2.get(0);
         this.checkParameterized(var3, this.field);
         return var3;
      }

      private void checkParameterized(Constructor<?> var1, Field var2) {
         if (var1.getParameterTypes().length == 0) {
            String var4 = var2.getName();
            Class var5 = var2.getType();
            StringBuilder var3 = new StringBuilder();
            var3.append("the field ");
            var3.append(var4);
            var3.append(" of type ");
            var3.append(var5);
            var3.append(" has no parameterized constructor");
            throw new MockitoException(var3.toString());
         }
      }

      public FieldInitializationReport instantiate() {
         MemberAccessor var2 = Plugins.getMemberAccessor();
         Constructor var1 = this.biggestConstructor(this.field.getType());
         Object[] var3 = this.argResolver.resolveTypeInstances(var1.getParameterTypes());

         StringBuilder var9;
         try {
            Object var14 = var2.newInstance(var1, var3);
            var2.set(this.field, this.testClass, var14);
            FieldInitializationReport var11 = new FieldInitializationReport(var2.get(this.field, this.testClass), false, true);
            return var11;
         } catch (IllegalArgumentException var5) {
            String var10 = this.field.getType().getSimpleName();
            StringBuilder var13 = new StringBuilder();
            var13.append("internal error : argResolver provided incorrect types for constructor ");
            var13.append(var1);
            var13.append(" of type ");
            var13.append(var10);
            throw new MockitoException(var13.toString(), var5);
         } catch (InvocationTargetException var6) {
            String var4 = this.field.getType().getSimpleName();
            Throwable var12 = var6.getTargetException();
            var9 = new StringBuilder();
            var9.append("the constructor of type '");
            var9.append(var4);
            var9.append("' has raised an exception (see the stack trace for cause): ");
            var9.append(var12);
            throw new MockitoException(var9.toString(), var6);
         } catch (InstantiationException var7) {
            var9 = new StringBuilder();
            var9.append("InstantiationException (see the stack trace for cause): ");
            var9.append(var7);
            throw new MockitoException(var9.toString(), var7);
         } catch (IllegalAccessException var8) {
            var9 = new StringBuilder();
            var9.append("IllegalAccessException (see the stack trace for cause): ");
            var9.append(var8);
            throw new MockitoException(var9.toString(), var8);
         }
      }
   }
}
