package io.sentry;

import io.sentry.util.Objects;
import java.security.SecureRandom;

final class TracesSampler {
   private final SentryOptions options;
   private final SecureRandom random;

   public TracesSampler(SentryOptions var1) {
      this((SentryOptions)Objects.requireNonNull(var1, "options are required"), new SecureRandom());
   }

   TracesSampler(SentryOptions var1, SecureRandom var2) {
      this.options = var1;
      this.random = var2;
   }

   private boolean sample(Double var1) {
      boolean var2;
      if (!(var1 < this.random.nextDouble())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   TracesSamplingDecision sample(SamplingContext var1) {
      TracesSamplingDecision var3 = var1.getTransactionContext().getSamplingDecision();
      if (var3 != null) {
         return var3;
      } else {
         Double var14;
         label155: {
            if (this.options.getProfilesSampler() != null) {
               label153:
               try {
                  var14 = this.options.getProfilesSampler().sample(var1);
                  break label155;
               } catch (Throwable var11) {
                  this.options.getLogger().log(SentryLevel.ERROR, "Error in the 'ProfilesSamplerCallback' callback.", var11);
                  break label153;
               }
            }

            var14 = null;
         }

         Double var4 = var14;
         if (var14 == null) {
            var4 = this.options.getProfilesSampleRate();
         }

         boolean var2;
         if (var4 != null && this.sample(var4)) {
            var2 = true;
         } else {
            var2 = false;
         }

         Boolean var5 = var2;
         if (this.options.getTracesSampler() != null) {
            label141:
            try {
               var14 = this.options.getTracesSampler().sample(var1);
            } catch (Throwable var10) {
               this.options.getLogger().log(SentryLevel.ERROR, "Error in the 'TracesSamplerCallback' callback.", var10);
               var14 = null;
               break label141;
            }

            if (var14 != null) {
               return new TracesSamplingDecision(this.sample(var14), var14, var5, var4);
            }
         }

         TracesSamplingDecision var12 = var1.getTransactionContext().getParentSamplingDecision();
         if (var12 != null) {
            return var12;
         } else {
            Double var13 = this.options.getTracesSampleRate();
            return var13 != null ? new TracesSamplingDecision(this.sample(var13), var13, var5, var4) : new TracesSamplingDecision(false, (Double)null, false, (Double)null);
         }
      }
   }
}
