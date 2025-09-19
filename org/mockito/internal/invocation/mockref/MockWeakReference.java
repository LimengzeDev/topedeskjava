package org.mockito.internal.invocation.mockref;

import java.io.ObjectStreamException;
import java.lang.ref.WeakReference;

public class MockWeakReference<T> implements MockReference<T> {
   private final WeakReference<T> ref;

   public MockWeakReference(T var1) {
      this.ref = new WeakReference(var1);
   }

   private Object writeReplace() throws ObjectStreamException {
      return new MockStrongReference(this.get(), true);
   }

   public T get() {
      Object var1 = this.ref.get();
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("The mock object was garbage collected. This should not happen in normal circumstances when using public API. Typically, the test class keeps strong reference to the mock object and it prevents getting the mock collected. Mockito internally needs to keep weak references to mock objects to avoid memory leaks for certain types of MockMaker implementations. If you see this exception using Mockito public API, please file a bug. For more information see issue #1313.");
      }
   }
}
