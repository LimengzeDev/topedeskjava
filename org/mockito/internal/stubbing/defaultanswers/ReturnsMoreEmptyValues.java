package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import java.lang.reflect.Array;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public class ReturnsMoreEmptyValues implements Answer<Object>, Serializable {
   private static final long serialVersionUID = -2816745041482698471L;
   private final Answer<Object> delegate = new ReturnsEmptyValues();

   public Object answer(InvocationOnMock var1) throws Throwable {
      Object var2 = this.delegate.answer(var1);
      return var2 != null ? var2 : this.returnValueFor(var1.getMethod().getReturnType());
   }

   Object returnValueFor(Class<?> var1) {
      if (var1 == String.class) {
         return "";
      } else {
         return var1.isArray() ? Array.newInstance(var1.getComponentType(), 0) : null;
      }
   }
}
