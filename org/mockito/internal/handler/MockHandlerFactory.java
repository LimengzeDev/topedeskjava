package org.mockito.internal.handler;

import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;

public final class MockHandlerFactory {
   private MockHandlerFactory() {
   }

   public static <T> MockHandler<T> createMockHandler(MockCreationSettings<T> var0) {
      return new InvocationNotifierHandler(new NullResultGuardian(new MockHandlerImpl(var0)), var0);
   }
}
