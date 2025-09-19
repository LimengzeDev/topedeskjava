package org.mockito.internal.junit;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.listeners.MockCreationListener;
import org.mockito.listeners.MockCreationListener$-CC;
import org.mockito.mock.MockCreationSettings;

public class UnnecessaryStubbingsReporter implements MockCreationListener {
   private final List<Object> mocks = new LinkedList();

   public void onMockCreated(Object var1, MockCreationSettings var2) {
      this.mocks.add(var1);
   }

   // $FF: synthetic method
   public void onStaticMockCreated(Class var1, MockCreationSettings var2) {
      MockCreationListener$-CC.$default$onStaticMockCreated(this, var1, var2);
   }

   public void validateUnusedStubs(Class<?> var1, RunNotifier var2) {
      Collection var3 = (new UnusedStubbingsFinder()).getUnusedStubbingsByLocation(this.mocks);
      if (!var3.isEmpty()) {
         var2.fireTestFailure(new Failure(Description.createTestDescription(var1, "unnecessary Mockito stubbings"), Reporter.formatUnncessaryStubbingException(var1, var3)));
      }
   }
}
