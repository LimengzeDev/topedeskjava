package org.mockito.internal.stubbing.answers;

import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.InvocationOnMock;

public abstract class DefaultAnswerValidator {
   public static void validateReturnValueFor(InvocationOnMock var0, Object var1) throws Throwable {
      InvocationInfo var2 = new InvocationInfo(var0);
      if (var1 != null && !var2.isValidReturnType(var1.getClass())) {
         throw Reporter.wrongTypeReturnedByDefaultAnswer(var0.getMock(), var2.printMethodReturnType(), var1.getClass().getSimpleName(), var2.getMethodName());
      }
   }
}
