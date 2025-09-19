package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.ValidableAnswer;

public class DoesNothing implements Answer<Object>, ValidableAnswer, Serializable {
   private static final DoesNothing SINGLETON = new DoesNothing();
   private static final long serialVersionUID = 4840880517740698416L;

   private DoesNothing() {
   }

   public static DoesNothing doesNothing() {
      return SINGLETON;
   }

   public Object answer(InvocationOnMock var1) {
      return null;
   }

   public void validateFor(InvocationOnMock var1) {
      if (!(new InvocationInfo(var1)).isVoid()) {
         throw Reporter.onlyVoidMethodsCanBeSetToDoNothing();
      }
   }
}
