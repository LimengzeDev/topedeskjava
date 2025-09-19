package org.objenesis;

public class ObjenesisException extends RuntimeException {
   private static final long serialVersionUID = -2677230016262426968L;

   public ObjenesisException(String var1) {
      super(var1);
   }

   public ObjenesisException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public ObjenesisException(Throwable var1) {
      super(var1);
   }
}
