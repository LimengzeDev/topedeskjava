package org.mockito;

import org.mockito.verification.VerificationMode;

public interface InOrder {
   <T> T verify(T var1);

   <T> T verify(T var1, VerificationMode var2);

   void verify(MockedStatic<?> var1, MockedStatic.Verification var2);

   void verify(MockedStatic<?> var1, MockedStatic.Verification var2, VerificationMode var3);

   void verifyNoMoreInteractions();
}
