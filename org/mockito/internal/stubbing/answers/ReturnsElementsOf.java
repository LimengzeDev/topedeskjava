package org.mockito.internal.stubbing.answers;

import java.util.Collection;
import java.util.LinkedList;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public class ReturnsElementsOf implements Answer<Object> {
   private final LinkedList<Object> elements;

   public ReturnsElementsOf(Collection<?> var1) {
      if (var1 != null) {
         this.elements = new LinkedList(var1);
      } else {
         throw new MockitoException("ReturnsElementsOf does not accept null as constructor argument.\nPlease pass a collection instance");
      }
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      return this.elements.size() == 1 ? this.elements.get(0) : this.elements.poll();
   }
}
