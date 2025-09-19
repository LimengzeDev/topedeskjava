package io.sentry;

import java.io.File;

// $FF: synthetic class
public final class SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$$ExternalSyntheticLambda0 implements SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget {
   public final ILogger f$0;
   public final String f$1;
   public final DirectoryProcessor f$2;
   public final File f$3;

   // $FF: synthetic method
   public SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$$ExternalSyntheticLambda0(ILogger var1, String var2, DirectoryProcessor var3, File var4) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
   }

   public final void send() {
      SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$-CC.lambda$processDir$0(this.f$0, this.f$1, this.f$2, this.f$3);
   }
}
