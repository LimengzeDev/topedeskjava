package org.mockito.stubbing;

import org.mockito.NotExtensible;

@NotExtensible
public interface OngoingStubbing<T> {
   <M> M getMock();

   OngoingStubbing<T> then(Answer<?> var1);

   OngoingStubbing<T> thenAnswer(Answer<?> var1);

   OngoingStubbing<T> thenCallRealMethod();

   OngoingStubbing<T> thenReturn(T var1);

   OngoingStubbing<T> thenReturn(T var1, T... var2);

   OngoingStubbing<T> thenThrow(Class<? extends Throwable> var1);

   OngoingStubbing<T> thenThrow(Class<? extends Throwable> var1, Class<? extends Throwable>... var2);

   OngoingStubbing<T> thenThrow(Throwable... var1);
}
