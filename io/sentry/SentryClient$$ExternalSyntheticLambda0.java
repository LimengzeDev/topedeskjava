package io.sentry;

// $FF: synthetic class
public final class SentryClient$$ExternalSyntheticLambda0 implements Scope.IWithSession {
   public final SentryClient f$0;
   public final SentryEvent f$1;
   public final Hint f$2;

   // $FF: synthetic method
   public SentryClient$$ExternalSyntheticLambda0(SentryClient var1, SentryEvent var2, Hint var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void accept(Session var1) {
      this.f$0.lambda$updateSessionData$1$io-sentry-SentryClient(this.f$1, this.f$2, var1);
   }
}
