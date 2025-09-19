package org.mockito.internal.junit;

import org.mockito.listeners.MockCreationListener$-CC;
import org.mockito.mock.MockCreationSettings;

public class NoOpTestListener implements MockitoTestListener {
   public void onMockCreated(Object var1, MockCreationSettings var2) {
   }

   // $FF: synthetic method
   public void onStaticMockCreated(Class var1, MockCreationSettings var2) {
      MockCreationListener$-CC.$default$onStaticMockCreated(this, var1, var2);
   }

   public void testFinished(TestFinishedEvent var1) {
   }
}
