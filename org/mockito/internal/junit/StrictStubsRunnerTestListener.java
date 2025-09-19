package org.mockito.internal.junit;

import org.mockito.listeners.MockCreationListener$-CC;
import org.mockito.mock.MockCreationSettings;
import org.mockito.quality.Strictness;

public class StrictStubsRunnerTestListener implements MockitoTestListener {
   private final DefaultStubbingLookupListener stubbingLookupListener;

   public StrictStubsRunnerTestListener() {
      this.stubbingLookupListener = new DefaultStubbingLookupListener(Strictness.STRICT_STUBS);
   }

   public void onMockCreated(Object var1, MockCreationSettings var2) {
      var2.getStubbingLookupListeners().add(this.stubbingLookupListener);
   }

   // $FF: synthetic method
   public void onStaticMockCreated(Class var1, MockCreationSettings var2) {
      MockCreationListener$-CC.$default$onStaticMockCreated(this, var1, var2);
   }

   public void testFinished(TestFinishedEvent var1) {
   }
}
