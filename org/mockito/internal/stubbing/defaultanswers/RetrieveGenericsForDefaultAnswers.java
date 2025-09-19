package org.mockito.internal.stubbing.defaultanswers;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.reflection.GenericMetadataSupport;
import org.mockito.invocation.InvocationOnMock;

final class RetrieveGenericsForDefaultAnswers {
   private RetrieveGenericsForDefaultAnswers() {
   }

   private static Object delegateChains(Class<?> var0) {
      ReturnsEmptyValues var6 = new ReturnsEmptyValues();
      Object var3 = var6.returnValueFor(var0);
      Object var4 = var3;
      if (var3 == null) {
         Class var5 = var0;

         while(true) {
            var4 = var3;
            if (var5 == null) {
               break;
            }

            var4 = var3;
            if (var3 != null) {
               break;
            }

            Class[] var7 = var5.getInterfaces();
            int var2 = var7.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               var3 = var6.returnValueFor(var7[var1]);
               if (var3 != null) {
                  break;
               }
            }

            var5 = var5.getSuperclass();
         }
      }

      var3 = var4;
      if (var4 == null) {
         var3 = (new ReturnsMoreEmptyValues()).returnValueFor(var0);
      }

      return var3;
   }

   private static Class<?> findTypeFromGeneric(InvocationOnMock var0, TypeVariable var1) {
      Class var2 = GenericMetadataSupport.inferFrom(MockUtil.getMockHandler(var0.getMock()).getMockSettings().getTypeToMock()).resolveGenericReturnType(var0.getMethod()).rawType();
      return var2 == Object.class ? findTypeFromGenericInArguments(var0, var1) : var2;
   }

   private static Class<?> findTypeFromGenericInArguments(InvocationOnMock var0, TypeVariable var1) {
      Type[] var4 = var0.getMethod().getGenericParameterTypes();

      for(int var2 = 0; var2 < var4.length; ++var2) {
         Type var3 = var4[var2];
         if (var1.equals(var3)) {
            Object var5 = var0.getArgument(var2);
            if (var5 == null) {
               return null;
            }

            return var5.getClass();
         }

         if (var3 instanceof GenericArrayType && var1.equals(((GenericArrayType)var3).getGenericComponentType())) {
            return var0.getArgument(var2).getClass();
         }
      }

      return null;
   }

   static Object returnTypeForMockWithCorrectGenerics(InvocationOnMock var0, AnswerCallback var1) {
      Class var2;
      Object var6;
      label24: {
         var2 = var0.getMethod().getReturnType();
         Type var3 = var0.getMethod().getGenericReturnType();
         if (var3 instanceof TypeVariable) {
            Class var5 = findTypeFromGeneric(var0, (TypeVariable)var3);
            var2 = var5;
            if (var5 != null) {
               Object var4 = delegateChains(var5);
               var2 = var5;
               var6 = var4;
               break label24;
            }
         }

         var6 = null;
      }

      if (var6 != null) {
         return var6;
      } else if (var2 != null) {
         return !MockUtil.typeMockabilityOf(var2, MockUtil.getMockSettings(var0.getMock()).getMockMaker()).mockable() ? null : var1.apply(var2);
      } else {
         return var1.apply((Class)null);
      }
   }

   interface AnswerCallback {
      Object apply(Class<?> var1);
   }
}
