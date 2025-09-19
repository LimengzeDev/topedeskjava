package io.sentry.instrumentation.file;

// $FF: synthetic class
public final class SentryFileOutputStream$$ExternalSyntheticLambda0 implements FileIOSpanManager.FileIOCallable {
   public final SentryFileOutputStream f$0;
   public final int f$1;

   // $FF: synthetic method
   public SentryFileOutputStream$$ExternalSyntheticLambda0(SentryFileOutputStream var1, int var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return this.f$0.lambda$write$0$io-sentry-instrumentation-file-SentryFileOutputStream(this.f$1);
   }
}
