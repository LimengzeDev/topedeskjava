package org.mockito.exceptions.misusing;

import org.mockito.exceptions.base.MockitoException;

public class MockitoConfigurationException extends MockitoException {
   private static final long serialVersionUID = 1L;

   public MockitoConfigurationException(String var1) {
      super(var1);
   }

   public MockitoConfigurationException(String var1, Exception var2) {
      super(var1, var2);
   }
}
