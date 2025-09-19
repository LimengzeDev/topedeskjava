package org.mockito.creation.instance;

import org.mockito.exceptions.base.MockitoException;

public class InstantiationException extends MockitoException {
   public InstantiationException(String var1) {
      super(var1);
   }

   public InstantiationException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
