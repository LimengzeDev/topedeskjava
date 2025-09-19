package io.sentry;

public interface ITransactionProfiler {
   void onTransactionFinish(ITransaction var1);

   void onTransactionStart(ITransaction var1);
}
