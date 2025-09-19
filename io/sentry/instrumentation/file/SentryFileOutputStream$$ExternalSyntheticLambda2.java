package io.sentry.instrumentation.file;

// $FF: synthetic class
public final class SentryFileOutputStream$$ExternalSyntheticLambda2 implements FileIOSpanManager.FileIOCallable {
   public final SentryFileOutputStream f$0;
   public final byte[] f$1;
   public final int f$2;
   public final int f$3;

   // $FF: synthetic method
   public SentryFileOutputStream$$ExternalSyntheticLambda2(SentryFileOutputStream var1, byte[] var2, int var3, int var4) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
   }

   public final Object call() {
      return this.f$0.lambda$write$2$io-sentry-instrumentation-file-SentryFileOutputStream(this.f$1, this.f$2, this.f$3);
   }
}
