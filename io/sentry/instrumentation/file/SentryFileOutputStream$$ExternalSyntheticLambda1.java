package io.sentry.instrumentation.file;

// $FF: synthetic class
public final class SentryFileOutputStream$$ExternalSyntheticLambda1 implements FileIOSpanManager.FileIOCallable {
   public final SentryFileOutputStream f$0;
   public final byte[] f$1;

   // $FF: synthetic method
   public SentryFileOutputStream$$ExternalSyntheticLambda1(SentryFileOutputStream var1, byte[] var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return this.f$0.lambda$write$1$io-sentry-instrumentation-file-SentryFileOutputStream(this.f$1);
   }
}
