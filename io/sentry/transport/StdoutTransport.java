package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.ISerializer;
import io.sentry.SentryEnvelope;
import io.sentry.util.Objects;
import java.io.IOException;
import java.io.OutputStream;

public final class StdoutTransport implements ITransport {
   private final ISerializer serializer;

   public StdoutTransport(ISerializer var1) {
      this.serializer = (ISerializer)Objects.requireNonNull(var1, "Serializer is required");
   }

   public void close() {
   }

   public void flush(long var1) {
      System.out.println("Flushing");
   }

   // $FF: synthetic method
   public void send(SentryEnvelope var1) {
      ITransport$-CC.$default$send(this, var1);
   }

   public void send(SentryEnvelope var1, Hint var2) throws IOException {
      Objects.requireNonNull(var1, "SentryEnvelope is required");

      try {
         this.serializer.serialize((SentryEnvelope)var1, (OutputStream)System.out);
      } finally {
         return;
      }

   }
}
