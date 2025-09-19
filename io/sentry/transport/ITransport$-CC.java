package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import java.io.IOException;

// $FF: synthetic class
public final class ITransport$-CC {
   public static void $default$send(ITransport var0, SentryEnvelope var1) throws IOException {
      var0.send(var1, new Hint());
   }
}
