package org.mockito.internal.handler;

import org.mockito.internal.util.Primitives;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationContainer;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;

class NullResultGuardian<T> implements MockHandler<T> {
   private final MockHandler<T> delegate;

   public NullResultGuardian(MockHandler<T> var1) {
      this.delegate = var1;
   }

   public InvocationContainer getInvocationContainer() {
      return this.delegate.getInvocationContainer();
   }

   public MockCreationSettings<T> getMockSettings() {
      return this.delegate.getMockSettings();
   }

   public Object handle(Invocation var1) throws Throwable {
      Object var2 = this.delegate.handle(var1);
      Class var3 = var1.getMethod().getReturnType();
      return var2 == null && var3.isPrimitive() ? Primitives.defaultValue(var3) : var2;
   }
}
