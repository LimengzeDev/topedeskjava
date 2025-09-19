package org.mockito.internal.configuration;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockSettings;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.StringUtil;
import org.mockito.plugins.AnnotationEngine;
import org.mockito.plugins.MemberAccessor;

public class SpyAnnotationEngine implements AnnotationEngine {
   private static void assertNoIncompatibleAnnotations(Class<? extends Annotation> var0, Field var1, Class<? extends Annotation>... var2) {
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Class var5 = var2[var3];
         if (var1.isAnnotationPresent(var5)) {
            throw Reporter.unsupportedCombinationOfAnnotations(var0.getSimpleName(), var5.getSimpleName());
         }
      }

   }

   private static Constructor<?> noArgConstructorOf(Class<?> var0) {
      try {
         Constructor var1 = var0.getDeclaredConstructor();
         return var1;
      } catch (NoSuchMethodException var3) {
         String var4 = var0.getSimpleName();
         StringBuilder var2 = new StringBuilder();
         var2.append("Please ensure that the type '");
         var2.append(var4);
         var2.append("' has a no-arg constructor.");
         throw new MockitoException(var2.toString(), var3);
      }
   }

   private static Object spyInstance(Field var0, Object var1) {
      return Mockito.mock(var1.getClass(), Mockito.withSettings().genericTypeToMock(var0.getGenericType()).spiedInstance(var1).defaultAnswer(Mockito.CALLS_REAL_METHODS).name(var0.getName()));
   }

   private static Object spyNewInstance(Object var0, Field var1) throws InstantiationException, IllegalAccessException, InvocationTargetException {
      MockSettings var4 = Mockito.withSettings().genericTypeToMock(var1.getGenericType()).defaultAnswer(Mockito.CALLS_REAL_METHODS).name(var1.getName());
      Class var7 = var1.getType();
      if (var7.isInterface()) {
         return Mockito.mock(var7, var4.useConstructor());
      } else {
         int var2 = var7.getModifiers();
         String var5;
         String var9;
         if (!typeIsPrivateAbstractInnerClass(var7, var2)) {
            if (typeIsNonStaticInnerClass(var7, var2)) {
               Class var11 = var7.getEnclosingClass();
               if (var11.isInstance(var0)) {
                  return Mockito.mock(var7, var4.useConstructor().outerInstance(var0));
               } else {
                  var9 = var7.getSimpleName();
                  StringBuilder var8 = new StringBuilder();
                  var8.append("  inner class: '");
                  var8.append(var9);
                  var8.append("'");
                  var5 = var8.toString();
                  String var12 = var11.getSimpleName();
                  StringBuilder var10 = new StringBuilder();
                  var10.append("  outer class: '");
                  var10.append(var12);
                  var10.append("'");
                  throw new MockitoException(StringUtil.join("@Spy annotation can only initialize inner classes declared in the test.", var5, var10.toString(), ""));
               }
            } else {
               Constructor var6 = noArgConstructorOf(var7);
               return Modifier.isPrivate(var6.getModifiers()) ? Mockito.mock(var7, var4.spiedInstance(Plugins.getMemberAccessor().newInstance(var6))) : Mockito.mock(var7, var4.useConstructor());
            }
         } else {
            var5 = var7.getSimpleName();
            StringBuilder var3 = new StringBuilder();
            var3.append("  inner class: '");
            var3.append(var5);
            var3.append("'");
            var5 = var3.toString();
            var9 = var7.getEnclosingClass().getSimpleName();
            var3 = new StringBuilder();
            var3.append("  outer class: '");
            var3.append(var9);
            var3.append("'");
            throw new MockitoException(StringUtil.join("@Spy annotation can't initialize private abstract inner classes.", var5, var3.toString(), "", "You should augment the visibility of this inner class"));
         }
      }
   }

   private static boolean typeIsNonStaticInnerClass(Class<?> var0, int var1) {
      boolean var2;
      if (!Modifier.isStatic(var1) && var0.getEnclosingClass() != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean typeIsPrivateAbstractInnerClass(Class<?> var0, int var1) {
      boolean var2;
      if (Modifier.isPrivate(var1) && Modifier.isAbstract(var1) && var0.getEnclosingClass() != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public AutoCloseable process(Class<?> var1, Object var2) {
      Field[] var5 = var1.getDeclaredFields();
      MemberAccessor var7 = Plugins.getMemberAccessor();
      int var4 = var5.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Field var11 = var5[var3];
         if (var11.isAnnotationPresent(Spy.class) && !var11.isAnnotationPresent(InjectMocks.class)) {
            assertNoIncompatibleAnnotations(Spy.class, var11, Mock.class, Captor.class);

            Exception var10000;
            label43: {
               Object var6;
               boolean var10001;
               try {
                  var6 = var7.get(var11, var2);
                  if (MockUtil.isMock(var6)) {
                     Mockito.reset(var6);
                     continue;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label43;
               }

               if (var6 != null) {
                  try {
                     var7.set(var11, var2, spyInstance(var11, var6));
                     continue;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               } else {
                  try {
                     var7.set(var11, var2, spyNewInstance(var2, var11));
                     continue;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                  }
               }
            }

            Exception var13 = var10000;
            String var14 = var11.getName();
            String var15 = var13.getMessage();
            StringBuilder var12 = new StringBuilder();
            var12.append("Unable to initialize @Spy annotated field '");
            var12.append(var14);
            var12.append("'.\n");
            var12.append(var15);
            throw new MockitoException(var12.toString(), var13);
         }
      }

      return new AnnotationEngine.NoAction();
   }
}
