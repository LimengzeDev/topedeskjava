package com.google.zxing;

public final class ChecksumException extends ReaderException {
   private static final ChecksumException INSTANCE;

   static {
      ChecksumException var0 = new ChecksumException();
      INSTANCE = var0;
      var0.setStackTrace(NO_TRACE);
   }

   private ChecksumException() {
   }

   private ChecksumException(Throwable var1) {
      super(var1);
   }

   public static ChecksumException getChecksumInstance() {
      return isStackTrace ? new ChecksumException() : INSTANCE;
   }

   public static ChecksumException getChecksumInstance(Throwable var0) {
      return isStackTrace ? new ChecksumException(var0) : INSTANCE;
   }
}
