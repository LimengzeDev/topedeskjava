package io.sentry;

import java.io.File;
import java.util.concurrent.Callable;

// $FF: synthetic class
public final class SentryEnvelopeItem$$ExternalSyntheticLambda8 implements Callable {
   public final File f$0;
   public final long f$1;
   public final ProfilingTraceData f$2;
   public final ISerializer f$3;

   // $FF: synthetic method
   public SentryEnvelopeItem$$ExternalSyntheticLambda8(File var1, long var2, ProfilingTraceData var4, ISerializer var5) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var4;
      this.f$3 = var5;
   }

   public final Object call() {
      return SentryEnvelopeItem.lambda$fromProfilingTrace$12(this.f$0, this.f$1, this.f$2, this.f$3);
   }
}
