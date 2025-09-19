package org.mockito.internal.junit;

import java.util.LinkedList;
import java.util.List;
import org.mockito.listeners.MockCreationListener$-CC;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockitoLogger;

public class MismatchReportingTestListener implements MockitoTestListener {
   private final MockitoLogger logger;
   private List<Object> mocks = new LinkedList();

   public MismatchReportingTestListener(MockitoLogger var1) {
      this.logger = var1;
   }

   public void onMockCreated(Object var1, MockCreationSettings var2) {
      this.mocks.add(var1);
   }

   // $FF: synthetic method
   public void onStaticMockCreated(Class var1, MockCreationSettings var2) {
      MockCreationListener$-CC.$default$onStaticMockCreated(this, var1, var2);
   }

   public void testFinished(TestFinishedEvent var1) {
      List var2 = this.mocks;
      this.mocks = new LinkedList();
      if (var1.getFailure() != null) {
         (new ArgMismatchFinder()).getStubbingArgMismatches(var2).format(var1.getTestName(), this.logger);
      }

   }
}
