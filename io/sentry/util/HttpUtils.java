package io.sentry.util;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class HttpUtils {
   private static final List<String> SENSITIVE_HEADERS = Arrays.asList("X-FORWARDED-FOR", "AUTHORIZATION", "COOKIE");

   public static boolean containsSensitiveHeader(String var0) {
      return SENSITIVE_HEADERS.contains(var0.toUpperCase(Locale.ROOT));
   }
}
