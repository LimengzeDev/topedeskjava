package org.mockito.invocation;

import java.io.Serializable;
import java.lang.reflect.Method;
import org.mockito.mock.MockCreationSettings;

public interface InvocationFactory {
   Invocation createInvocation(Object var1, MockCreationSettings var2, Method var3, RealMethodBehavior var4, Object... var5);

   public interface RealMethodBehavior<R> extends Serializable {
      R call() throws Throwable;
   }
}
