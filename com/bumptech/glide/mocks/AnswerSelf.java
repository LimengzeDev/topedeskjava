package com.bumptech.glide.mocks;

import org.mockito.Mockito;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

final class AnswerSelf<T> implements Answer<T> {
   public T answer(InvocationOnMock var1) throws Throwable {
      Object var2 = var1.getMock();
      return var1.getMethod().getReturnType().isInstance(var2) ? var2 : Mockito.RETURNS_DEFAULTS.answer(var1);
   }
}
