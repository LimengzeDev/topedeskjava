package io.netty.handler.codec.http.cors;

import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

public final class CorsConfigBuilder {
   boolean allowCredentials;
   boolean allowNullOrigin;
   final boolean anyOrigin;
   boolean enabled = true;
   final Set<String> exposeHeaders = new HashSet();
   long maxAge;
   private boolean noPreflightHeaders;
   final Set<String> origins;
   final Map<CharSequence, Callable<?>> preflightHeaders = new HashMap();
   final Set<String> requestHeaders = new HashSet();
   final Set<HttpMethod> requestMethods = new HashSet();
   boolean shortCircuit;

   CorsConfigBuilder() {
      this.anyOrigin = true;
      this.origins = Collections.emptySet();
   }

   CorsConfigBuilder(String... var1) {
      this.origins = new LinkedHashSet(Arrays.asList(var1));
      this.anyOrigin = false;
   }

   public static CorsConfigBuilder forAnyOrigin() {
      return new CorsConfigBuilder();
   }

   public static CorsConfigBuilder forOrigin(String var0) {
      return "*".equals(var0) ? new CorsConfigBuilder() : new CorsConfigBuilder(new String[]{var0});
   }

   public static CorsConfigBuilder forOrigins(String... var0) {
      return new CorsConfigBuilder(var0);
   }

   public CorsConfigBuilder allowCredentials() {
      this.allowCredentials = true;
      return this;
   }

   public CorsConfigBuilder allowNullOrigin() {
      this.allowNullOrigin = true;
      return this;
   }

   public CorsConfigBuilder allowedRequestHeaders(CharSequence... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         CharSequence var4 = var1[var2];
         this.requestHeaders.add(var4.toString());
      }

      return this;
   }

   public CorsConfigBuilder allowedRequestHeaders(String... var1) {
      this.requestHeaders.addAll(Arrays.asList(var1));
      return this;
   }

   public CorsConfigBuilder allowedRequestMethods(HttpMethod... var1) {
      this.requestMethods.addAll(Arrays.asList(var1));
      return this;
   }

   public CorsConfig build() {
      if (this.preflightHeaders.isEmpty() && !this.noPreflightHeaders) {
         this.preflightHeaders.put(HttpHeaderNames.DATE, CorsConfigBuilder.DateValueGenerator.INSTANCE);
         this.preflightHeaders.put(HttpHeaderNames.CONTENT_LENGTH, new ConstantValueGenerator("0"));
      }

      return new CorsConfig(this);
   }

   public CorsConfigBuilder disable() {
      this.enabled = false;
      return this;
   }

   public CorsConfigBuilder exposeHeaders(CharSequence... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         CharSequence var4 = var1[var2];
         this.exposeHeaders.add(var4.toString());
      }

      return this;
   }

   public CorsConfigBuilder exposeHeaders(String... var1) {
      this.exposeHeaders.addAll(Arrays.asList(var1));
      return this;
   }

   public CorsConfigBuilder maxAge(long var1) {
      this.maxAge = var1;
      return this;
   }

   public CorsConfigBuilder noPreflightResponseHeaders() {
      this.noPreflightHeaders = true;
      return this;
   }

   public <T> CorsConfigBuilder preflightResponseHeader(CharSequence var1, Iterable<T> var2) {
      this.preflightHeaders.put(var1, new ConstantValueGenerator(var2));
      return this;
   }

   public <T> CorsConfigBuilder preflightResponseHeader(CharSequence var1, Callable<T> var2) {
      this.preflightHeaders.put(var1, var2);
      return this;
   }

   public CorsConfigBuilder preflightResponseHeader(CharSequence var1, Object... var2) {
      if (var2.length == 1) {
         this.preflightHeaders.put(var1, new ConstantValueGenerator(var2[0]));
      } else {
         this.preflightResponseHeader(var1, (Iterable)Arrays.asList(var2));
      }

      return this;
   }

   public CorsConfigBuilder shortCircuit() {
      this.shortCircuit = true;
      return this;
   }

   private static final class ConstantValueGenerator implements Callable<Object> {
      private final Object value;

      private ConstantValueGenerator(Object var1) {
         if (var1 != null) {
            this.value = var1;
         } else {
            throw new IllegalArgumentException("value must not be null");
         }
      }

      // $FF: synthetic method
      ConstantValueGenerator(Object var1, Object var2) {
         this(var1);
      }

      public Object call() {
         return this.value;
      }
   }

   private static final class DateValueGenerator implements Callable<Date> {
      static final DateValueGenerator INSTANCE = new DateValueGenerator();

      public Date call() throws Exception {
         return new Date();
      }
   }
}
