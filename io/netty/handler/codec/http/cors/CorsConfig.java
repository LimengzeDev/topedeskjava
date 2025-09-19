package io.netty.handler.codec.http.cors;

import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

public final class CorsConfig {
   private final boolean allowCredentials;
   private final boolean allowNullOrigin;
   private final Set<String> allowedRequestHeaders;
   private final Set<HttpMethod> allowedRequestMethods;
   private final boolean anyOrigin;
   private final boolean enabled;
   private final Set<String> exposeHeaders;
   private final long maxAge;
   private final Set<String> origins;
   private final Map<CharSequence, Callable<?>> preflightHeaders;
   private final boolean shortCircuit;

   CorsConfig(CorsConfigBuilder var1) {
      this.origins = new LinkedHashSet(var1.origins);
      this.anyOrigin = var1.anyOrigin;
      this.enabled = var1.enabled;
      this.exposeHeaders = var1.exposeHeaders;
      this.allowCredentials = var1.allowCredentials;
      this.maxAge = var1.maxAge;
      this.allowedRequestMethods = var1.requestMethods;
      this.allowedRequestHeaders = var1.requestHeaders;
      this.allowNullOrigin = var1.allowNullOrigin;
      this.preflightHeaders = var1.preflightHeaders;
      this.shortCircuit = var1.shortCircuit;
   }

   private static <T> T getValue(Callable<T> var0) {
      try {
         Object var1 = var0.call();
         return var1;
      } catch (Exception var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Could not generate value for callable [");
         var2.append(var0);
         var2.append(']');
         throw new IllegalStateException(var2.toString(), var3);
      }
   }

   @Deprecated
   public static Builder withAnyOrigin() {
      return new Builder();
   }

   @Deprecated
   public static Builder withOrigin(String var0) {
      return "*".equals(var0) ? new Builder() : new Builder(new String[]{var0});
   }

   @Deprecated
   public static Builder withOrigins(String... var0) {
      return new Builder(var0);
   }

   public Set<String> allowedRequestHeaders() {
      return Collections.unmodifiableSet(this.allowedRequestHeaders);
   }

   public Set<HttpMethod> allowedRequestMethods() {
      return Collections.unmodifiableSet(this.allowedRequestMethods);
   }

   public Set<String> exposedHeaders() {
      return Collections.unmodifiableSet(this.exposeHeaders);
   }

   public boolean isAnyOriginSupported() {
      return this.anyOrigin;
   }

   public boolean isCorsSupportEnabled() {
      return this.enabled;
   }

   public boolean isCredentialsAllowed() {
      return this.allowCredentials;
   }

   public boolean isNullOriginAllowed() {
      return this.allowNullOrigin;
   }

   public boolean isShortCircuit() {
      return this.shortCircuit;
   }

   @Deprecated
   public boolean isShortCurcuit() {
      return this.isShortCircuit();
   }

   public long maxAge() {
      return this.maxAge;
   }

   public String origin() {
      String var1;
      if (this.origins.isEmpty()) {
         var1 = "*";
      } else {
         var1 = (String)this.origins.iterator().next();
      }

      return var1;
   }

   public Set<String> origins() {
      return this.origins;
   }

   public HttpHeaders preflightResponseHeaders() {
      if (this.preflightHeaders.isEmpty()) {
         return EmptyHttpHeaders.INSTANCE;
      } else {
         DefaultHttpHeaders var2 = new DefaultHttpHeaders();
         Iterator var4 = this.preflightHeaders.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var1 = (Map.Entry)var4.next();
            Object var3 = getValue((Callable)var1.getValue());
            if (var3 instanceof Iterable) {
               var2.add((CharSequence)var1.getKey(), (Iterable)var3);
            } else {
               var2.add((CharSequence)var1.getKey(), var3);
            }
         }

         return var2;
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("[enabled=");
      var1.append(this.enabled);
      var1.append(", origins=");
      var1.append(this.origins);
      var1.append(", anyOrigin=");
      var1.append(this.anyOrigin);
      var1.append(", exposedHeaders=");
      var1.append(this.exposeHeaders);
      var1.append(", isCredentialsAllowed=");
      var1.append(this.allowCredentials);
      var1.append(", maxAge=");
      var1.append(this.maxAge);
      var1.append(", allowedRequestMethods=");
      var1.append(this.allowedRequestMethods);
      var1.append(", allowedRequestHeaders=");
      var1.append(this.allowedRequestHeaders);
      var1.append(", preflightHeaders=");
      var1.append(this.preflightHeaders);
      var1.append(']');
      return var1.toString();
   }

   @Deprecated
   public static class Builder {
      private final CorsConfigBuilder builder;

      @Deprecated
      public Builder() {
         this.builder = new CorsConfigBuilder();
      }

      @Deprecated
      public Builder(String... var1) {
         this.builder = new CorsConfigBuilder(var1);
      }

      @Deprecated
      public Builder allowCredentials() {
         this.builder.allowCredentials();
         return this;
      }

      @Deprecated
      public Builder allowNullOrigin() {
         this.builder.allowNullOrigin();
         return this;
      }

      @Deprecated
      public Builder allowedRequestHeaders(String... var1) {
         this.builder.allowedRequestHeaders(var1);
         return this;
      }

      @Deprecated
      public Builder allowedRequestMethods(HttpMethod... var1) {
         this.builder.allowedRequestMethods(var1);
         return this;
      }

      @Deprecated
      public CorsConfig build() {
         return this.builder.build();
      }

      @Deprecated
      public Builder disable() {
         this.builder.disable();
         return this;
      }

      @Deprecated
      public Builder exposeHeaders(String... var1) {
         this.builder.exposeHeaders(var1);
         return this;
      }

      @Deprecated
      public Builder maxAge(long var1) {
         this.builder.maxAge(var1);
         return this;
      }

      @Deprecated
      public Builder noPreflightResponseHeaders() {
         this.builder.noPreflightResponseHeaders();
         return this;
      }

      @Deprecated
      public <T> Builder preflightResponseHeader(CharSequence var1, Iterable<T> var2) {
         this.builder.preflightResponseHeader(var1, var2);
         return this;
      }

      @Deprecated
      public Builder preflightResponseHeader(CharSequence var1, Object... var2) {
         this.builder.preflightResponseHeader(var1, var2);
         return this;
      }

      @Deprecated
      public <T> Builder preflightResponseHeader(String var1, Callable<T> var2) {
         this.builder.preflightResponseHeader(var1, (Callable)var2);
         return this;
      }

      @Deprecated
      public Builder shortCurcuit() {
         this.builder.shortCircuit();
         return this;
      }
   }

   @Deprecated
   public static final class DateValueGenerator implements Callable<Date> {
      public Date call() throws Exception {
         return new Date();
      }
   }
}
