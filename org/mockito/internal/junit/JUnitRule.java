package org.mockito.internal.junit;

import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;
import org.mockito.junit.MockitoRule;
import org.mockito.plugins.MockitoLogger;
import org.mockito.quality.Strictness;

public final class JUnitRule implements MockitoRule {
   private final JUnitSessionStore sessionStore;

   public JUnitRule(MockitoLogger var1, Strictness var2) {
      this.sessionStore = new JUnitSessionStore(var1, var2);
   }

   public Statement apply(Statement var1, FrameworkMethod var2, Object var3) {
      JUnitSessionStore var4 = this.sessionStore;
      String var5 = var3.getClass().getSimpleName();
      String var7 = var2.getName();
      StringBuilder var6 = new StringBuilder();
      var6.append(var5);
      var6.append(".");
      var6.append(var7);
      return var4.createStatement(var1, var6.toString(), var3);
   }

   public MockitoRule silent() {
      return this.strictness(Strictness.LENIENT);
   }

   public MockitoRule strictness(Strictness var1) {
      this.sessionStore.setStrictness(var1);
      return this;
   }
}
