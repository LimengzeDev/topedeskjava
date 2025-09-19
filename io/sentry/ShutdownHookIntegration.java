package io.sentry;

import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;

public final class ShutdownHookIntegration implements Integration, Closeable {
   private final Runtime runtime;
   private Thread thread;

   public ShutdownHookIntegration() {
      this(Runtime.getRuntime());
   }

   public ShutdownHookIntegration(Runtime var1) {
      this.runtime = (Runtime)Objects.requireNonNull(var1, "Runtime is required");
   }

   // $FF: synthetic method
   static void lambda$register$0(IHub var0, SentryOptions var1) {
      var0.flush(var1.getFlushTimeoutMillis());
   }

   public void close() throws IOException {
      Thread var1 = this.thread;
      if (var1 != null) {
         this.runtime.removeShutdownHook(var1);
      }

   }

   Thread getHook() {
      return this.thread;
   }

   public void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      Objects.requireNonNull(var2, "SentryOptions is required");
      if (var2.isEnableShutdownHook()) {
         Thread var3 = new Thread(new ShutdownHookIntegration$$ExternalSyntheticLambda0(var1, var2));
         this.thread = var3;
         this.runtime.addShutdownHook(var3);
         var2.getLogger().log(SentryLevel.DEBUG, "ShutdownHookIntegration installed.");
      } else {
         var2.getLogger().log(SentryLevel.INFO, "enableShutdownHook is disabled.");
      }

   }
}
