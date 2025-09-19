package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import org.mockito.internal.util.MockUtil;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public class TriesToReturnSelf implements Answer<Object>, Serializable {
   private final ReturnsEmptyValues defaultReturn = new ReturnsEmptyValues();

   public Object answer(InvocationOnMock var1) throws Throwable {
      Class var2 = var1.getMethod().getReturnType();
      return var2.isAssignableFrom(MockUtil.getMockHandler(var1.getMock()).getMockSettings().getTypeToMock()) && var2 != Object.class ? var1.getMock() : this.defaultReturn.returnValueFor(var2);
   }
}
