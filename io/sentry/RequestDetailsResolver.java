package io.sentry;

import io.sentry.util.Objects;
import java.net.URI;
import java.util.HashMap;

final class RequestDetailsResolver {
   private static final String SENTRY_AUTH = "X-Sentry-Auth";
   private static final String USER_AGENT = "User-Agent";
   private final SentryOptions options;

   public RequestDetailsResolver(SentryOptions var1) {
      this.options = (SentryOptions)Objects.requireNonNull(var1, "options is required");
   }

   RequestDetails resolve() {
      Dsn var1 = new Dsn(this.options.getDsn());
      URI var3 = var1.getSentryUri();
      StringBuilder var2 = new StringBuilder();
      var2.append(var3.getPath());
      var2.append("/envelope/");
      String var6 = var3.resolve(var2.toString()).toString();
      String var4 = var1.getPublicKey();
      String var5 = var1.getSecretKey();
      StringBuilder var7 = new StringBuilder();
      var7.append("Sentry sentry_version=7,sentry_client=");
      var7.append(this.options.getSentryClientName());
      var7.append(",sentry_key=");
      var7.append(var4);
      if (var5 != null && var5.length() > 0) {
         StringBuilder var9 = new StringBuilder();
         var9.append(",sentry_secret=");
         var9.append(var5);
         var5 = var9.toString();
      } else {
         var5 = "";
      }

      var7.append(var5);
      var4 = var7.toString();
      var5 = this.options.getSentryClientName();
      HashMap var8 = new HashMap();
      var8.put("User-Agent", var5);
      var8.put("X-Sentry-Auth", var4);
      return new RequestDetails(var6, var8);
   }
}
