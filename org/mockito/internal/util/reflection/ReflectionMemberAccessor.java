package org.mockito.internal.util.reflection;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.mockito.plugins.MemberAccessor;

public class ReflectionMemberAccessor implements MemberAccessor {
   // $FF: synthetic method
   static Object lambda$newInstance$0(Constructor var0, Object[] var1) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      return var0.newInstance(var1);
   }

   private static void silentSetAccessible(AccessibleObject var0, boolean var1) {
      try {
         var0.setAccessible(var1);
      } catch (RuntimeException var2) {
      }

   }

   public Object get(Field var1, Object var2) throws IllegalAccessException {
      silentSetAccessible(var1, true);

      try {
         try {
            Object var14 = var1.get(var2);
            return var14;
         } catch (IllegalAccessException var10) {
            var2 = var10;
         } catch (IllegalArgumentException var11) {
            var2 = var11;
         } catch (RuntimeException var12) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Could not read ");
            var3.append(var1);
            var3.append(" from ");
            var3.append(var2);
            IllegalStateException var5 = new IllegalStateException(var3.toString(), var12);
            throw var5;
         }

         throw var2;
      } finally {
         silentSetAccessible(var1, false);
      }
   }

   public Object invoke(Method var1, Object var2, Object... var3) throws InvocationTargetException, IllegalAccessException {
      silentSetAccessible(var1, true);

      try {
         try {
            Object var17 = var1.invoke(var2, var3);
            return var17;
         } catch (InvocationTargetException var11) {
            var2 = var11;
         } catch (IllegalAccessException var12) {
            var2 = var12;
         } catch (IllegalArgumentException var13) {
            var2 = var13;
         } catch (RuntimeException var14) {
            StringBuilder var16 = new StringBuilder();
            var16.append("Could not invoke ");
            var16.append(var1);
            var16.append(" on ");
            var16.append(var2);
            IllegalStateException var5 = new IllegalStateException(var16.toString(), var14);
            throw var5;
         }

         throw var2;
      } finally {
         silentSetAccessible(var1, false);
      }
   }

   public Object newInstance(Constructor<?> var1, MemberAccessor.OnConstruction var2, Object... var3) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      silentSetAccessible(var1, true);

      try {
         Object var18;
         try {
            ReflectionMemberAccessor$$ExternalSyntheticLambda0 var20 = new ReflectionMemberAccessor$$ExternalSyntheticLambda0(var1, var3);
            var18 = var2.invoke(var20);
            return var18;
         } catch (InvocationTargetException var12) {
            var18 = var12;
         } catch (IllegalAccessException var13) {
            var18 = var13;
         } catch (InstantiationException var14) {
            var18 = var14;
         } catch (IllegalArgumentException var15) {
            var18 = var15;
         } catch (RuntimeException var16) {
            String var19 = Arrays.toString(var3);
            StringBuilder var5 = new StringBuilder();
            var5.append("Failed to invoke ");
            var5.append(var1);
            var5.append(" with ");
            var5.append(var19);
            IllegalStateException var4 = new IllegalStateException(var5.toString(), var16);
            throw var4;
         }

         throw var18;
      } finally {
         silentSetAccessible(var1, false);
      }
   }

   public Object newInstance(Constructor<?> var1, Object... var2) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      return this.newInstance(var1, InstrumentationMemberAccessor$$ExternalSyntheticLambda1.INSTANCE, var2);
   }

   public void set(Field var1, Object var2, Object var3) throws IllegalAccessException {
      silentSetAccessible(var1, true);

      try {
         try {
            var1.set(var2, var3);
            return;
         } catch (IllegalAccessException var10) {
            var2 = var10;
         } catch (IllegalArgumentException var11) {
            var2 = var11;
         } catch (RuntimeException var12) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Could not write ");
            var5.append(var1);
            var5.append(" to ");
            var5.append(var2);
            IllegalStateException var14 = new IllegalStateException(var5.toString(), var12);
            throw var14;
         }

         throw var2;
      } finally {
         silentSetAccessible(var1, false);
      }
   }
}
