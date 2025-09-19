package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import org.mockito.Answers;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.ValidableAnswer;

public class CallsRealMethods implements Answer<Object>, ValidableAnswer, Serializable {
   private static final long serialVersionUID = 9057165148930624087L;

   public Object answer(InvocationOnMock var1) throws Throwable {
      return Modifier.isAbstract(var1.getMethod().getModifiers()) ? Answers.RETURNS_DEFAULTS.answer(var1) : var1.callRealMethod();
   }

   public void validateFor(InvocationOnMock var1) {
      if ((new InvocationInfo(var1)).isAbstract()) {
         throw Reporter.cannotCallAbstractRealMethod();
      }
   }
}
