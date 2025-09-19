package org.mockito.exceptions.base;

public class MockitoInitializationException extends RuntimeException {
   private static final long serialVersionUID = 1L;

   public MockitoInitializationException(String var1) {
      super(var1);
   }

   public MockitoInitializationException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
