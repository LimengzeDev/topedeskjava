package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.plugins.MemberAccessor;
import org.mockito.stubbing.Answer;

public class ForwardsInvocations implements Answer<Object>, Serializable {
   private static final long serialVersionUID = -8343690268123254910L;
   private Object delegatedObject = null;

   public ForwardsInvocations(Object var1) {
      this.delegatedObject = var1;
   }

   private static boolean compatibleReturnTypes(Class<?> var0, Class<?> var1) {
      boolean var2;
      if (!var0.equals(var1) && !var0.isAssignableFrom(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private Method getDelegateMethod(Method var1) throws NoSuchMethodException {
      return var1.getDeclaringClass().isAssignableFrom(this.delegatedObject.getClass()) ? var1 : this.delegatedObject.getClass().getMethod(var1.getName(), var1.getParameterTypes());
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      Method var2 = var1.getMethod();

      try {
         Method var5 = this.getDelegateMethod(var2);
         if (compatibleReturnTypes(var2.getReturnType(), var5.getReturnType())) {
            MemberAccessor var4 = Plugins.getMemberAccessor();
            Object[] var3 = var1.getRawArguments();
            return var4.invoke(var5, this.delegatedObject, var3);
         } else {
            throw Reporter.delegatedMethodHasWrongReturnType(var2, var5, var1.getMock(), this.delegatedObject);
         }
      } catch (NoSuchMethodException var6) {
         throw Reporter.delegatedMethodDoesNotExistOnDelegate(var2, var1.getMock(), this.delegatedObject);
      } catch (InvocationTargetException var7) {
         throw var7.getCause();
      }
   }
}
