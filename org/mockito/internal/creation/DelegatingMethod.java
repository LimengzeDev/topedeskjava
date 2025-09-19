package org.mockito.internal.creation;

import java.lang.reflect.Method;
import org.mockito.internal.invocation.MockitoMethod;

public class DelegatingMethod implements MockitoMethod {
   static final boolean $assertionsDisabled = false;
   private final Method method;
   private final Class<?>[] parameterTypes;

   public DelegatingMethod(Method var1) {
      this.method = var1;
      this.parameterTypes = SuspendMethod.trimSuspendParameterTypes(var1.getParameterTypes());
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof DelegatingMethod) {
         DelegatingMethod var2 = (DelegatingMethod)var1;
         return this.method.equals(var2.method);
      } else {
         return this.method.equals(var1);
      }
   }

   public Class<?>[] getExceptionTypes() {
      return this.method.getExceptionTypes();
   }

   public Method getJavaMethod() {
      return this.method;
   }

   public String getName() {
      return this.method.getName();
   }

   public Class<?>[] getParameterTypes() {
      return this.parameterTypes;
   }

   public Class<?> getReturnType() {
      return this.method.getReturnType();
   }

   public int hashCode() {
      return this.method.hashCode();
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

   public boolean isVarArgs() {
      return this.method.isVarArgs();
   }
}
