package org.mockito.internal.stubbing.answers;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import org.mockito.internal.invocation.AbstractAwareMethod;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.Primitives;
import org.mockito.internal.util.reflection.GenericMetadataSupport;
import org.mockito.invocation.InvocationOnMock;

public class InvocationInfo implements AbstractAwareMethod {
   private final InvocationOnMock invocation;
   private final Method method;

   public InvocationInfo(InvocationOnMock var1) {
      this.method = var1.getMethod();
      this.invocation = var1;
   }

   private boolean isValidException(Method var1, Throwable var2) {
      Class[] var5 = var1.getExceptionTypes();
      Class var6 = var2.getClass();
      int var4 = var5.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         if (var5[var3].isAssignableFrom(var6)) {
            return true;
         }
      }

      return false;
   }

   private boolean isValidExceptionForClass(Class<?> var1, Throwable var2) {
      try {
         boolean var3 = this.isValidException(var1.getMethod(this.method.getName(), this.method.getParameterTypes()), var2);
         return var3;
      } catch (NoSuchMethodException var4) {
         return false;
      }
   }

   private boolean isValidExceptionForParents(Class<?> var1, Throwable var2) {
      ArrayList var3 = new ArrayList(Arrays.asList(var1.getInterfaces()));
      if (var1.getSuperclass() != null) {
         var3.add(var1.getSuperclass());
      }

      return var3.stream().anyMatch(new InvocationInfo$$ExternalSyntheticLambda0(this, var2)) ? true : var3.stream().anyMatch(new InvocationInfo$$ExternalSyntheticLambda1(this, var2));
   }

   public Method getMethod() {
      return this.method;
   }

   public String getMethodName() {
      return this.method.getName();
   }

   public boolean isAbstract() {
      boolean var1;
      if ((this.method.getModifiers() & 1024) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDeclaredOnInterface() {
      return this.method.getDeclaringClass().isInterface();
   }

   public boolean isValidException(Throwable var1) {
      return this.isValidException(this.method, var1) ? true : this.isValidExceptionForParents(this.method.getDeclaringClass(), var1);
   }

   public boolean isValidReturnType(Class<?> var1) {
      if (!this.method.getReturnType().isPrimitive() && !var1.isPrimitive()) {
         return this.method.getReturnType().isAssignableFrom(var1);
      } else {
         boolean var2;
         if (Primitives.primitiveTypeOf(var1) == Primitives.primitiveTypeOf(this.method.getReturnType())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public boolean isVoid() {
      Class var2 = GenericMetadataSupport.inferFrom(MockUtil.getMockHandler(this.invocation.getMock()).getMockSettings().getTypeToMock()).resolveGenericReturnType(this.method).rawType();
      boolean var1;
      if (var2 != Void.TYPE && var2 != Void.class) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $FF: synthetic method
   public boolean lambda$isValidExceptionForParents$0$org_mockito_internal_stubbing_answers_InvocationInfo/* $FF was: lambda$isValidExceptionForParents$0$org-mockito-internal-stubbing-answers-InvocationInfo*/(Throwable var1, Class var2) {
      return this.isValidExceptionForClass(var2, var1);
   }

   // $FF: synthetic method
   public boolean lambda$isValidExceptionForParents$1$org_mockito_internal_stubbing_answers_InvocationInfo/* $FF was: lambda$isValidExceptionForParents$1$org-mockito-internal-stubbing-answers-InvocationInfo*/(Throwable var1, Class var2) {
      return this.isValidExceptionForParents(var2, var1);
   }

   public String printMethodReturnType() {
      return this.method.getReturnType().getSimpleName();
   }

   public boolean returnsPrimitive() {
      return this.method.getReturnType().isPrimitive();
   }
}
