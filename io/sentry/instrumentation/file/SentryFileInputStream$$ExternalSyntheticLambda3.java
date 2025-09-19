package io.sentry.instrumentation.file;

// $FF: synthetic class
public final class SentryFileInputStream$$ExternalSyntheticLambda3 implements FileIOSpanManager.FileIOCallable {
   public final SentryFileInputStream f$0;
   public final byte[] f$1;
   public final int f$2;
   public final int f$3;

   // $FF: synthetic method
   public SentryFileInputStream$$ExternalSyntheticLambda3(SentryFileInputStream var1, byte[] var2, int var3, int var4) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
   }

   public final Object call() {
      return this.f$0.lambda$read$2$io-sentry-instrumentation-file-SentryFileInputStream(this.f$1, this.f$2, this.f$3);
   }
}
