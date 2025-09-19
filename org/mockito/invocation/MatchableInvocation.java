package org.mockito.invocation;

import java.util.List;
import org.mockito.ArgumentMatcher;

public interface MatchableInvocation extends DescribedInvocation {
   void captureArgumentsFrom(Invocation var1);

   Invocation getInvocation();

   List<ArgumentMatcher> getMatchers();

   boolean hasSameMethod(Invocation var1);

   boolean hasSimilarMethod(Invocation var1);

   boolean matches(Invocation var1);
}
