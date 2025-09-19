package org.mockito.internal.junit;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.mockito.junit.MockitoTestRule;
import org.mockito.plugins.MockitoLogger;
import org.mockito.quality.Strictness;

public final class JUnitTestRule implements MockitoTestRule {
   private final JUnitSessionStore sessionStore;
   private final Object testInstance;

   public JUnitTestRule(MockitoLogger var1, Strictness var2, Object var3) {
      this.sessionStore = new JUnitSessionStore(var1, var2);
      this.testInstance = var3;
   }

   public Statement apply(Statement var1, Description var2) {
      return this.sessionStore.createStatement(var1, var2.getDisplayName(), this.testInstance);
   }

   public MockitoTestRule silent() {
      return this.strictness(Strictness.LENIENT);
   }

   public MockitoTestRule strictness(Strictness var1) {
      this.sessionStore.setStrictness(var1);
      return this;
   }
}
