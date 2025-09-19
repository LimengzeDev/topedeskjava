package io.sentry;

import io.sentry.config.PropertiesProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public final class ExternalOptions {
   private static final String PROXY_PORT_DEFAULT = "80";
   private final List<String> contextTags = new CopyOnWriteArrayList();
   private Boolean debug;
   private String dist;
   private String dsn;
   private Boolean enableDeduplication;
   private Boolean enableUncaughtExceptionHandler;
   private String environment;
   private Long idleTimeout;
   private final Set<Class<? extends Throwable>> ignoredExceptionsForType = new CopyOnWriteArraySet();
   private final List<String> inAppExcludes = new CopyOnWriteArrayList();
   private final List<String> inAppIncludes = new CopyOnWriteArrayList();
   private SentryOptions.RequestSize maxRequestBodySize;
   private Boolean printUncaughtStackTrace;
   private Double profilesSampleRate;
   private String proguardUuid;
   private SentryOptions.Proxy proxy;
   private String release;
   private Boolean sendClientReports;
   private String serverName;
   private final Map<String, String> tags = new ConcurrentHashMap();
   private List<String> tracePropagationTargets = null;
   private Double tracesSampleRate;

   public static ExternalOptions from(PropertiesProvider var0, ILogger var1) {
      ExternalOptions var4 = new ExternalOptions();
      var4.setDsn(var0.getProperty("dsn"));
      var4.setEnvironment(var0.getProperty("environment"));
      var4.setRelease(var0.getProperty("release"));
      var4.setDist(var0.getProperty("dist"));
      var4.setServerName(var0.getProperty("servername"));
      var4.setEnableUncaughtExceptionHandler(var0.getBooleanProperty("uncaught.handler.enabled"));
      var4.setPrintUncaughtStackTrace(var0.getBooleanProperty("uncaught.handler.print-stacktrace"));
      var4.setTracesSampleRate(var0.getDoubleProperty("traces-sample-rate"));
      var4.setProfilesSampleRate(var0.getDoubleProperty("profiles-sample-rate"));
      var4.setDebug(var0.getBooleanProperty("debug"));
      var4.setEnableDeduplication(var0.getBooleanProperty("enable-deduplication"));
      var4.setSendClientReports(var0.getBooleanProperty("send-client-reports"));
      String var2 = var0.getProperty("max-request-body-size");
      if (var2 != null) {
         var4.setMaxRequestBodySize(SentryOptions.RequestSize.valueOf(var2.toUpperCase(Locale.ROOT)));
      }

      Iterator var3 = var0.getMap("tags").entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var9 = (Map.Entry)var3.next();
         var4.setTag((String)var9.getKey(), (String)var9.getValue());
      }

      String var11 = var0.getProperty("proxy.host");
      String var6 = var0.getProperty("proxy.user");
      String var5 = var0.getProperty("proxy.pass");
      var2 = var0.getProperty("proxy.port", "80");
      if (var11 != null) {
         var4.setProxy(new SentryOptions.Proxy(var11, var2, var6, var5));
      }

      Iterator var10 = var0.getList("in-app-includes").iterator();

      while(var10.hasNext()) {
         var4.addInAppInclude((String)var10.next());
      }

      var10 = var0.getList("in-app-excludes").iterator();

      while(var10.hasNext()) {
         var4.addInAppExclude((String)var10.next());
      }

      List var12 = null;
      if (var0.getProperty("trace-propagation-targets") != null) {
         var12 = var0.getList("trace-propagation-targets");
      }

      List var13 = var12;
      if (var12 == null) {
         var13 = var12;
         if (var0.getProperty("tracing-origins") != null) {
            var13 = var0.getList("tracing-origins");
         }
      }

      if (var13 != null) {
         var10 = var13.iterator();

         while(var10.hasNext()) {
            var4.addTracePropagationTarget((String)var10.next());
         }
      }

      var10 = var0.getList("context-tags").iterator();

      while(var10.hasNext()) {
         var4.addContextTag((String)var10.next());
      }

      var4.setProguardUuid(var0.getProperty("proguard-uuid"));
      var4.setIdleTimeout(var0.getLongProperty("idle-timeout"));
      var10 = var0.getList("ignored-exceptions-for-type").iterator();

      while(var10.hasNext()) {
         String var8 = (String)var10.next();

         try {
            Class var14 = Class.forName(var8);
            if (Throwable.class.isAssignableFrom(var14)) {
               var4.addIgnoredExceptionForType(var14);
            } else {
               var1.log(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable", var8, var8);
            }
         } catch (ClassNotFoundException var7) {
            var1.log(SentryLevel.WARNING, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found", var8, var8);
         }
      }

      return var4;
   }

   public void addContextTag(String var1) {
      this.contextTags.add(var1);
   }

   public void addIgnoredExceptionForType(Class<? extends Throwable> var1) {
      this.ignoredExceptionsForType.add(var1);
   }

   public void addInAppExclude(String var1) {
      this.inAppExcludes.add(var1);
   }

   public void addInAppInclude(String var1) {
      this.inAppIncludes.add(var1);
   }

   public void addTracePropagationTarget(String var1) {
      if (this.tracePropagationTargets == null) {
         this.tracePropagationTargets = new CopyOnWriteArrayList();
      }

      if (!var1.isEmpty()) {
         this.tracePropagationTargets.add(var1);
      }

   }

   @Deprecated
   public void addTracingOrigin(String var1) {
      this.addTracePropagationTarget(var1);
   }

   public List<String> getContextTags() {
      return this.contextTags;
   }

   public Boolean getDebug() {
      return this.debug;
   }

   public String getDist() {
      return this.dist;
   }

   public String getDsn() {
      return this.dsn;
   }

   public Boolean getEnableDeduplication() {
      return this.enableDeduplication;
   }

   public Boolean getEnableUncaughtExceptionHandler() {
      return this.enableUncaughtExceptionHandler;
   }

   public String getEnvironment() {
      return this.environment;
   }

   public Long getIdleTimeout() {
      return this.idleTimeout;
   }

   public Set<Class<? extends Throwable>> getIgnoredExceptionsForType() {
      return this.ignoredExceptionsForType;
   }

   public List<String> getInAppExcludes() {
      return this.inAppExcludes;
   }

   public List<String> getInAppIncludes() {
      return this.inAppIncludes;
   }

   public SentryOptions.RequestSize getMaxRequestBodySize() {
      return this.maxRequestBodySize;
   }

   public Boolean getPrintUncaughtStackTrace() {
      return this.printUncaughtStackTrace;
   }

   public Double getProfilesSampleRate() {
      return this.profilesSampleRate;
   }

   public String getProguardUuid() {
      return this.proguardUuid;
   }

   public SentryOptions.Proxy getProxy() {
      return this.proxy;
   }

   public String getRelease() {
      return this.release;
   }

   public Boolean getSendClientReports() {
      return this.sendClientReports;
   }

   public String getServerName() {
      return this.serverName;
   }

   public Map<String, String> getTags() {
      return this.tags;
   }

   public List<String> getTracePropagationTargets() {
      return this.tracePropagationTargets;
   }

   public Double getTracesSampleRate() {
      return this.tracesSampleRate;
   }

   @Deprecated
   public List<String> getTracingOrigins() {
      return this.tracePropagationTargets;
   }

   public void setDebug(Boolean var1) {
      this.debug = var1;
   }

   public void setDist(String var1) {
      this.dist = var1;
   }

   public void setDsn(String var1) {
      this.dsn = var1;
   }

   public void setEnableDeduplication(Boolean var1) {
      this.enableDeduplication = var1;
   }

   public void setEnableUncaughtExceptionHandler(Boolean var1) {
      this.enableUncaughtExceptionHandler = var1;
   }

   public void setEnvironment(String var1) {
      this.environment = var1;
   }

   public void setIdleTimeout(Long var1) {
      this.idleTimeout = var1;
   }

   public void setMaxRequestBodySize(SentryOptions.RequestSize var1) {
      this.maxRequestBodySize = var1;
   }

   public void setPrintUncaughtStackTrace(Boolean var1) {
      this.printUncaughtStackTrace = var1;
   }

   public void setProfilesSampleRate(Double var1) {
      this.profilesSampleRate = var1;
   }

   public void setProguardUuid(String var1) {
      this.proguardUuid = var1;
   }

   public void setProxy(SentryOptions.Proxy var1) {
      this.proxy = var1;
   }

   public void setRelease(String var1) {
      this.release = var1;
   }

   public void setSendClientReports(Boolean var1) {
      this.sendClientReports = var1;
   }

   public void setServerName(String var1) {
      this.serverName = var1;
   }

   public void setTag(String var1, String var2) {
      this.tags.put(var1, var2);
   }

   public void setTracesSampleRate(Double var1) {
      this.tracesSampleRate = var1;
   }
}
