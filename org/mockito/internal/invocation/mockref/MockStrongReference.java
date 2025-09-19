package org.mockito.internal.invocation.mockref;

import java.io.ObjectStreamException;

public class MockStrongReference<T> implements MockReference<T> {
   private final boolean deserializeAsWeakRef;
   private final T ref;

   public MockStrongReference(T var1, boolean var2) {
      this.ref = var1;
      this.deserializeAsWeakRef = var2;
   }

   private Object readResolve() throws ObjectStreamException {
      return this.deserializeAsWeakRef ? new MockWeakReference(this.ref) : this;
   }

   public T get() {
      return this.ref;
   }
}
