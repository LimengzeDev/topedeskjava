package org.mockito.internal.stubbing;

import org.mockito.stubbing.Answer;
import org.mockito.stubbing.OngoingStubbing;

public class ConsecutiveStubbing<T> extends BaseStubbing<T> {
   private final InvocationContainerImpl invocationContainer;

   ConsecutiveStubbing(InvocationContainerImpl var1) {
      super(var1.invokedMock());
      this.invocationContainer = var1;
   }

   public OngoingStubbing<T> thenAnswer(Answer<?> var1) {
      this.invocationContainer.addConsecutiveAnswer(var1);
      return this;
   }
}
