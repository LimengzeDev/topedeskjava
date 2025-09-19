package org.mockito.internal.framework;

import org.mockito.MockitoFramework;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.invocation.DefaultInvocationFactory;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.util.Checks;
import org.mockito.invocation.InvocationFactory;
import org.mockito.listeners.MockitoListener;
import org.mockito.plugins.InlineMockMaker;
import org.mockito.plugins.MockMaker;
import org.mockito.plugins.MockitoPlugins;

public class DefaultMockitoFramework implements MockitoFramework {
   private InlineMockMaker getInlineMockMaker() {
      MockMaker var1 = Plugins.getMockMaker();
      InlineMockMaker var2;
      if (var1 instanceof InlineMockMaker) {
         var2 = (InlineMockMaker)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public MockitoFramework addListener(MockitoListener var1) {
      Checks.checkNotNull(var1, "listener");
      ThreadSafeMockingProgress.mockingProgress().addListener(var1);
      return this;
   }

   public void clearInlineMock(Object var1) {
      InlineMockMaker var2 = this.getInlineMockMaker();
      if (var2 != null) {
         var2.clearMock(var1);
      }

   }

   public void clearInlineMocks() {
      InlineMockMaker var1 = this.getInlineMockMaker();
      if (var1 != null) {
         var1.clearAllMocks();
      }

   }

   public InvocationFactory getInvocationFactory() {
      return new DefaultInvocationFactory();
   }

   public MockitoPlugins getPlugins() {
      return Plugins.getPlugins();
   }

   public MockitoFramework removeListener(MockitoListener var1) {
      Checks.checkNotNull(var1, "listener");
      ThreadSafeMockingProgress.mockingProgress().removeListener(var1);
      return this;
   }
}
