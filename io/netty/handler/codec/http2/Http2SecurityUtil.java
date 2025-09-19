package io.netty.handler.codec.http2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class Http2SecurityUtil {
   public static final List<String> CIPHERS;
   private static final List<String> CIPHERS_JAVA_MOZILLA_MODERN_SECURITY;

   static {
      List var0 = Collections.unmodifiableList(Arrays.asList("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256"));
      CIPHERS_JAVA_MOZILLA_MODERN_SECURITY = var0;
      CIPHERS = Collections.unmodifiableList(new ArrayList(var0));
   }

   private Http2SecurityUtil() {
   }
}
