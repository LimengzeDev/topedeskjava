package org.chromium.net;

public abstract class QuicException extends NetworkException {
   protected QuicException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public abstract int getQuicDetailedErrorCode();
}
