package io.sentry.clientreport;

public enum DiscardReason {
   private static final DiscardReason[] $VALUES;
   BEFORE_SEND,
   CACHE_OVERFLOW,
   EVENT_PROCESSOR,
   NETWORK_ERROR,
   QUEUE_OVERFLOW,
   RATELIMIT_BACKOFF,
   SAMPLE_RATE;

   private final String reason;

   static {
      DiscardReason var6 = new DiscardReason("QUEUE_OVERFLOW", 0, "queue_overflow");
      QUEUE_OVERFLOW = var6;
      DiscardReason var1 = new DiscardReason("CACHE_OVERFLOW", 1, "cache_overflow");
      CACHE_OVERFLOW = var1;
      DiscardReason var4 = new DiscardReason("RATELIMIT_BACKOFF", 2, "ratelimit_backoff");
      RATELIMIT_BACKOFF = var4;
      DiscardReason var2 = new DiscardReason("NETWORK_ERROR", 3, "network_error");
      NETWORK_ERROR = var2;
      DiscardReason var0 = new DiscardReason("SAMPLE_RATE", 4, "sample_rate");
      SAMPLE_RATE = var0;
      DiscardReason var5 = new DiscardReason("BEFORE_SEND", 5, "before_send");
      BEFORE_SEND = var5;
      DiscardReason var3 = new DiscardReason("EVENT_PROCESSOR", 6, "event_processor");
      EVENT_PROCESSOR = var3;
      $VALUES = new DiscardReason[]{var6, var1, var4, var2, var0, var5, var3};
   }

   private DiscardReason(String var3) {
      this.reason = var3;
   }

   public String getReason() {
      return this.reason;
   }
}
