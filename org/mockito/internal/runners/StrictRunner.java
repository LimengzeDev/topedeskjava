package org.mockito.internal.runners;

import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.notification.RunNotifier;
import org.mockito.Mockito;
import org.mockito.internal.junit.UnnecessaryStubbingsReporter;
import org.mockito.internal.runners.util.FailureDetector;

public class StrictRunner implements InternalRunner {
   private boolean filterRequested;
   private final InternalRunner runner;
   private final Class<?> testClass;

   public StrictRunner(InternalRunner var1, Class<?> var2) {
      this.runner = var1;
      this.testClass = var2;
   }

   public void filter(Filter var1) throws NoTestsRemainException {
      this.filterRequested = true;
      this.runner.filter(var1);
   }

   public Description getDescription() {
      return this.runner.getDescription();
   }

   public void run(RunNotifier var1) {
      UnnecessaryStubbingsReporter var2 = new UnnecessaryStubbingsReporter();
      FailureDetector var3 = new FailureDetector();
      Mockito.framework().addListener(var2);

      try {
         var1.addListener(var3);
         this.runner.run(var1);
      } finally {
         Mockito.framework().removeListener(var2);
      }

      if (!this.filterRequested && var3.isSuccessful()) {
         var2.validateUnusedStubs(this.testClass, var1);
      }

   }
}
