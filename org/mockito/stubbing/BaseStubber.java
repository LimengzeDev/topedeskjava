package org.mockito.stubbing;

import org.mockito.NotExtensible;

@NotExtensible
public interface BaseStubber {
   Stubber doAnswer(Answer var1);

   Stubber doCallRealMethod();

   Stubber doNothing();

   Stubber doReturn(Object var1);

   Stubber doReturn(Object var1, Object... var2);

   Stubber doThrow(Class<? extends Throwable> var1);

   Stubber doThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2);

   Stubber doThrow(Throwable... var1);
}
