package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import java.io.IOException;

public final class NoOpTransport implements ITransport {
   private static final NoOpTransport instance = new NoOpTransport();

   private NoOpTransport() {
   }

   public static NoOpTransport getInstance() {
      return instance;
   }

   public void close() throws IOException {
   }

   public void flush(long var1) {
   }

   // $FF: synthetic method
   public void send(SentryEnvelope var1) {
      ITransport$-CC.$default$send(this, var1);
   }

   public void send(SentryEnvelope var1, Hint var2) throws IOException {
   }
}
