package org.mockito.internal.progress;

import java.util.Set;
import org.mockito.listeners.MockitoListener;
import org.mockito.listeners.VerificationListener;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.OngoingStubbing;
import org.mockito.verification.VerificationMode;
import org.mockito.verification.VerificationStrategy;

public interface MockingProgress {
   void addListener(MockitoListener var1);

   void clearListeners();

   ArgumentMatcherStorage getArgumentMatcherStorage();

   VerificationMode maybeVerifyLazily(VerificationMode var1);

   void mockingStarted(Class<?> var1, MockCreationSettings var2);

   void mockingStarted(Object var1, MockCreationSettings var2);

   OngoingStubbing<?> pullOngoingStubbing();

   VerificationMode pullVerificationMode();

   void removeListener(MockitoListener var1);

   void reportOngoingStubbing(OngoingStubbing<?> var1);

   void reset();

   void resetOngoingStubbing();

   void setVerificationStrategy(VerificationStrategy var1);

   void stubbingCompleted();

   void stubbingStarted();

   void validateState();

   Set<VerificationListener> verificationListeners();

   void verificationStarted(VerificationMode var1);
}
