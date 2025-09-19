package org.mockito.invocation;

import java.io.Serializable;
import java.lang.reflect.Method;
import org.mockito.NotExtensible;

@NotExtensible
public interface InvocationOnMock extends Serializable {
   Object callRealMethod() throws Throwable;

   <T> T getArgument(int var1);

   <T> T getArgument(int var1, Class<T> var2);

   Object[] getArguments();

   Method getMethod();

   Object getMock();

   Object[] getRawArguments();
}
