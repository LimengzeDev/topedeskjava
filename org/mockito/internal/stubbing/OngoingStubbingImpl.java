package org.mockito.internal.stubbing;

import java.util.List;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.invocation.Invocation;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;
import org.mockito.stubbing.OngoingStubbing;

public class OngoingStubbingImpl<T> extends BaseStubbing<T> {
   private final InvocationContainerImpl invocationContainer;
   private Strictness strictness;

   public OngoingStubbingImpl(InvocationContainerImpl var1) {
      super(var1.invokedMock());
      this.invocationContainer = var1;
   }

   public List<Invocation> getRegisteredInvocations() {
      return this.invocationContainer.getInvocations();
   }

   public void setStrictness(Strictness var1) {
      this.strictness = var1;
   }

   public OngoingStubbing<T> thenAnswer(Answer<?> var1) {
      if (this.invocationContainer.hasInvocationForPotentialStubbing()) {
         this.invocationContainer.addAnswer(var1, this.strictness);
         return new ConsecutiveStubbing(this.invocationContainer);
      } else {
         throw Reporter.incorrectUseOfApi();
      }
   }
}
