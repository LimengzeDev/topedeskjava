package io.sentry;

public final class NoOpTransactionProfiler implements ITransactionProfiler {
   private static final NoOpTransactionProfiler instance = new NoOpTransactionProfiler();

   private NoOpTransactionProfiler() {
   }

   public static NoOpTransactionProfiler getInstance() {
      return instance;
   }

   public void onTransactionFinish(ITransaction var1) {
   }

   public void onTransactionStart(ITransaction var1) {
   }
}
