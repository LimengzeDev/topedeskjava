package io.sentry.instrumentation.file;

// $FF: synthetic class
public final class SentryFileInputStream$$ExternalSyntheticLambda2 implements FileIOSpanManager.FileIOCallable {
   public final SentryFileInputStream f$0;
   public final byte[] f$1;

   // $FF: synthetic method
   public SentryFileInputStream$$ExternalSyntheticLambda2(SentryFileInputStream var1, byte[] var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object call() {
      return this.f$0.lambda$read$1$io-sentry-instrumentation-file-SentryFileInputStream(this.f$1);
   }
}
