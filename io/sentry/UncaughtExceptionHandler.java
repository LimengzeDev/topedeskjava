package io.sentry;

interface UncaughtExceptionHandler {
   Thread.UncaughtExceptionHandler getDefaultUncaughtExceptionHandler();

   void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler var1);

   public static final class Adapter implements UncaughtExceptionHandler {
      private static final Adapter INSTANCE = new Adapter();

      private Adapter() {
      }

      static UncaughtExceptionHandler getInstance() {
         return INSTANCE;
      }

      public Thread.UncaughtExceptionHandler getDefaultUncaughtExceptionHandler() {
         return Thread.getDefaultUncaughtExceptionHandler();
      }

      public void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler var1) {
         Thread.setDefaultUncaughtExceptionHandler(var1);
      }
   }
}
