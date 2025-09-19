package org.mockito.verification;

public interface VerificationWithTimeout extends VerificationMode {
   VerificationMode atLeast(int var1);

   VerificationMode atLeastOnce();

   VerificationMode only();

   VerificationMode times(int var1);
}
