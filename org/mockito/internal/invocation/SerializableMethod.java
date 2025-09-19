package org.mockito.internal.invocation;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.creation.SuspendMethod;

public class SerializableMethod implements Serializable, MockitoMethod {
   private static final long serialVersionUID = 6005610965006048445L;
   private final Class<?> declaringClass;
   private final Class<?>[] exceptionTypes;
   private final boolean isAbstract;
   private final boolean isVarArgs;
   private transient volatile Method method;
   private final String methodName;
   private final Class<?>[] parameterTypes;
   private final Class<?> returnType;

   public SerializableMethod(Method var1) {
      this.method = var1;
      this.declaringClass = var1.getDeclaringClass();
      this.methodName = var1.getName();
      this.parameterTypes = SuspendMethod.trimSuspendParameterTypes(var1.getParameterTypes());
      this.returnType = var1.getReturnType();
      this.exceptionTypes = var1.getExceptionTypes();
      this.isVarArgs = var1.isVarArgs();
      boolean var2;
      if ((var1.getModifiers() & 1024) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isAbstract = var2;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         SerializableMethod var3 = (SerializableMethod)var1;
         Class var2 = this.declaringClass;
         if (var2 == null) {
            if (var3.declaringClass != null) {
               return false;
            }
         } else if (!var2.equals(var3.declaringClass)) {
            return false;
         }

         String var4 = this.methodName;
         if (var4 == null) {
            if (var3.methodName != null) {
               return false;
            }
         } else if (!var4.equals(var3.methodName)) {
            return false;
         }

         if (!Arrays.equals(this.parameterTypes, var3.parameterTypes)) {
            return false;
         } else {
            var2 = this.returnType;
            if (var2 == null) {
               if (var3.returnType != null) {
                  return false;
               }
            } else if (!var2.equals(var3.returnType)) {
               return false;
            }

            return true;
         }
      }
   }

   public Class<?>[] getExceptionTypes() {
      return this.exceptionTypes;
   }

   public Method getJavaMethod() {
      if (this.method != null) {
         return this.method;
      } else {
         try {
            this.method = this.declaringClass.getDeclaredMethod(this.methodName, this.parameterTypes);
            Method var1 = this.method;
            return var1;
         } catch (SecurityException var2) {
            throw new MockitoException(String.format("The method %1$s.%2$s is probably private or protected and cannot be mocked.\nPlease report this as a defect with an example of how to reproduce it.", this.declaringClass, this.methodName), var2);
         } catch (NoSuchMethodException var3) {
            throw new MockitoException(String.format("The method %1$s.%2$s does not exists and you should not get to this point.\nPlease report this as a defect with an example of how to reproduce it.", this.declaringClass, this.methodName), var3);
         }
      }
   }

   public String getName() {
      return this.methodName;
   }

   public Class<?>[] getParameterTypes() {
      return this.parameterTypes;
   }

   public Class<?> getReturnType() {
      return this.returnType;
   }

   public int hashCode() {
      return 1;
   }

   public boolean isAbstract() {
      return this.isAbstract;
   }

   public boolean isVarArgs() {
      return this.isVarArgs;
   }
}
