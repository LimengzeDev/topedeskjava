package org.mockito.internal.runners.util;

import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

public class FailureDetector extends RunListener {
   private boolean failed;

   public boolean isSuccessful() {
      return this.failed ^ true;
   }

   public void testFailure(Failure var1) throws Exception {
      super.testFailure(var1);
      this.failed = true;
   }
}
