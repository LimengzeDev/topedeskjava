package org.mockito;

import org.mockito.stubbing.OngoingStubbing;
import org.mockito.verification.VerificationMode;

public interface MockedStatic<T> extends ScopedMock {
   void clearInvocations();

   void reset();

   void verify(Verification var1);

   void verify(Verification var1, VerificationMode var2);

   void verifyNoInteractions();

   void verifyNoMoreInteractions();

   <S> OngoingStubbing<S> when(Verification var1);

   @FunctionalInterface
   public interface Verification {
      void apply() throws Throwable;
   }
}
