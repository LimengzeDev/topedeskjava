package com.google.zxing;

public final class FormatException extends ReaderException {
   private static final FormatException INSTANCE;

   static {
      FormatException var0 = new FormatException();
      INSTANCE = var0;
      var0.setStackTrace(NO_TRACE);
   }

   private FormatException() {
   }

   private FormatException(Throwable var1) {
      super(var1);
   }

   public static FormatException getFormatInstance() {
      return isStackTrace ? new FormatException() : INSTANCE;
   }

   public static FormatException getFormatInstance(Throwable var0) {
      return isStackTrace ? new FormatException(var0) : INSTANCE;
   }
}
