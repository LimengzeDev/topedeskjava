package org.mockito.verification;

public interface VerificationAfterDelay extends VerificationMode {
   VerificationMode atLeast(int var1);

   VerificationMode atLeastOnce();

   VerificationMode atMost(int var1);

   VerificationMode atMostOnce();

   VerificationMode never();

   VerificationMode only();

   VerificationMode times(int var1);
}
