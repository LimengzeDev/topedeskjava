package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.cache.IEnvelopeCache$-CC;
import java.util.ArrayList;
import java.util.Iterator;

public final class NoOpEnvelopeCache implements IEnvelopeCache {
   private static final NoOpEnvelopeCache instance = new NoOpEnvelopeCache();

   public static NoOpEnvelopeCache getInstance() {
      return instance;
   }

   public void discard(SentryEnvelope var1) {
   }

   public Iterator<SentryEnvelope> iterator() {
      return (new ArrayList(0)).iterator();
   }

   // $FF: synthetic method
   public void store(SentryEnvelope var1) {
      IEnvelopeCache$-CC.$default$store(this, var1);
   }

   public void store(SentryEnvelope var1, Hint var2) {
   }
}
