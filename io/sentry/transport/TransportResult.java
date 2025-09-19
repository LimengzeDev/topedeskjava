package io.sentry.transport;

public abstract class TransportResult {
   private TransportResult() {
   }

   // $FF: synthetic method
   TransportResult(Object var1) {
      this();
   }

   public static TransportResult error() {
      return error(-1);
   }

   public static TransportResult error(int var0) {
      return new ErrorTransportResult(var0);
   }

   public static TransportResult success() {
      return TransportResult.SuccessTransportResult.INSTANCE;
   }

   public abstract int getResponseCode();

   public abstract boolean isSuccess();

   private static final class ErrorTransportResult extends TransportResult {
      private final int responseCode;

      ErrorTransportResult(int var1) {
         super(null);
         this.responseCode = var1;
      }

      public int getResponseCode() {
         return this.responseCode;
      }

      public boolean isSuccess() {
         return false;
      }
   }

   private static final class SuccessTransportResult extends TransportResult {
      static final SuccessTransportResult INSTANCE = new SuccessTransportResult();

      private SuccessTransportResult() {
         super(null);
      }

      public int getResponseCode() {
         return -1;
      }

      public boolean isSuccess() {
         return true;
      }
   }
}
