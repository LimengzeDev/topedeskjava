package org.mockito.invocation;

import java.util.List;
import org.mockito.ArgumentMatcher;
import org.mockito.NotExtensible;

@NotExtensible
public interface Invocation extends InvocationOnMock, DescribedInvocation {
   List<ArgumentMatcher> getArgumentsAsMatchers();

   Location getLocation();

   Class<?> getRawReturnType();

   int getSequenceNumber();

   void ignoreForVerification();

   boolean isIgnoredForVerification();

   boolean isVerified();

   void markStubbed(StubInfo var1);

   void markVerified();

   StubInfo stubInfo();
}
