package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.KotlinInlineClassUtil;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.ValidableAnswer;

public class Returns implements Answer<Object>, ValidableAnswer, Serializable {
   private static final long serialVersionUID = -6245608253574215396L;
   private final Object value;

   public Returns(Object var1) {
      this.value = var1;
   }

   private String printReturnType() {
      return this.value.getClass().getSimpleName();
   }

   private Class<?> returnType() {
      return this.value.getClass();
   }

   private boolean returnsNull() {
      boolean var1;
      if (this.value == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      return KotlinInlineClassUtil.unboxUnderlyingValueIfNeeded(var1, this.value);
   }

   public String toString() {
      Object var1 = this.value;
      StringBuilder var2 = new StringBuilder();
      var2.append("Returns: ");
      var2.append(var1);
      return var2.toString();
   }

   public void validateFor(InvocationOnMock var1) {
      InvocationInfo var2 = new InvocationInfo(var1);
      if (!var2.isVoid()) {
         if (this.returnsNull() && var2.returnsPrimitive()) {
            throw Reporter.wrongTypeOfReturnValue(var2.printMethodReturnType(), "null", var2.getMethodName());
         } else if (!this.returnsNull() && !var2.isValidReturnType(this.returnType()) && !KotlinInlineClassUtil.isInlineClassWithAssignableUnderlyingType(this.returnType(), var2.getMethod().getReturnType())) {
            throw Reporter.wrongTypeOfReturnValue(var2.printMethodReturnType(), this.printReturnType(), var2.getMethodName());
         }
      } else {
         throw Reporter.cannotStubVoidMethodWithAReturnValue(var2.getMethodName());
      }
   }
}
