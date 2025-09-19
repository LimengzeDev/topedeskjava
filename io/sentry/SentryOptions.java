package io.sentry;

import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.ClientReportRecorder;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.clientreport.NoOpClientReportRecorder;
import io.sentry.protocol.SdkVersion;
import io.sentry.transport.ITransportGate;
import io.sentry.transport.NoOpEnvelopeCache;
import io.sentry.transport.NoOpTransportGate;
import io.sentry.util.Platform;
import io.sentry.util.SampleRateUtils;
import io.sentry.util.StringUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

public class SentryOptions {
   static final SentryLevel DEFAULT_DIAGNOSTIC_LEVEL;
   private boolean attachServerName;
   private boolean attachStacktrace;
   private boolean attachThreads;
   private BeforeBreadcrumbCallback beforeBreadcrumb;
   private BeforeSendCallback beforeSend;
   private String cacheDirPath;
   IClientReportRecorder clientReportRecorder;
   private int connectionTimeoutMillis;
   private final List<String> contextTags;
   private boolean debug;
   private final List<String> defaultTracePropagationTargets;
   private SentryLevel diagnosticLevel;
   private String dist;
   private String distinctId;
   private String dsn;
   private String dsnHash;
   private boolean enableAutoSessionTracking;
   private boolean enableDeduplication;
   private boolean enableExternalConfiguration;
   private boolean enableNdk;
   private boolean enableScopeSync;
   private boolean enableShutdownHook;
   private boolean enableUncaughtExceptionHandler;
   private IEnvelopeCache envelopeDiskCache;
   private IEnvelopeReader envelopeReader;
   private String environment;
   private final List<EventProcessor> eventProcessors;
   private ISentryExecutorService executorService;
   private long flushTimeoutMillis;
   private HostnameVerifier hostnameVerifier;
   private Long idleTimeout;
   private final Set<Class<? extends Throwable>> ignoredExceptionsForType;
   private final List<String> inAppExcludes;
   private final List<String> inAppIncludes;
   private final List<Integration> integrations;
   private ILogger logger;
   private long maxAttachmentSize;
   private int maxBreadcrumbs;
   private int maxCacheItems;
   private int maxDepth;
   private int maxQueueSize;
   private RequestSize maxRequestBodySize;
   private int maxSpans;
   private long maxTraceFileSize;
   private final List<IScopeObserver> observers;
   private boolean printUncaughtStackTrace;
   private Double profilesSampleRate;
   private ProfilesSamplerCallback profilesSampler;
   private String proguardUuid;
   private Proxy proxy;
   private int readTimeoutMillis;
   private String release;
   private Double sampleRate;
   private SdkVersion sdkVersion;
   private boolean sendClientReports;
   private boolean sendDefaultPii;
   private String sentryClientName;
   private ISerializer serializer;
   private String serverName;
   private long sessionTrackingIntervalMillis;
   private long shutdownTimeoutMillis;
   private SSLSocketFactory sslSocketFactory;
   private final Map<String, String> tags;
   private List<String> tracePropagationTargets;
   private boolean traceSampling;
   private Double tracesSampleRate;
   private TracesSamplerCallback tracesSampler;
   private ITransactionProfiler transactionProfiler;
   private ITransportFactory transportFactory;
   private ITransportGate transportGate;

   static {
      DEFAULT_DIAGNOSTIC_LEVEL = SentryLevel.DEBUG;
   }

   public SentryOptions() {
      this(false);
   }

   private SentryOptions(boolean var1) {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.eventProcessors = var2;
      this.ignoredExceptionsForType = new CopyOnWriteArraySet();
      CopyOnWriteArrayList var3 = new CopyOnWriteArrayList();
      this.integrations = var3;
      this.shutdownTimeoutMillis = 2000L;
      this.flushTimeoutMillis = 15000L;
      this.enableNdk = true;
      this.logger = NoOpLogger.getInstance();
      this.diagnosticLevel = DEFAULT_DIAGNOSTIC_LEVEL;
      this.envelopeReader = new EnvelopeReader(new JsonSerializer(this));
      this.serializer = new JsonSerializer(this);
      this.maxDepth = 100;
      this.maxCacheItems = 30;
      this.maxQueueSize = 30;
      this.maxBreadcrumbs = 100;
      this.inAppExcludes = new CopyOnWriteArrayList();
      this.inAppIncludes = new CopyOnWriteArrayList();
      this.transportFactory = NoOpTransportFactory.getInstance();
      this.transportGate = NoOpTransportGate.getInstance();
      this.attachStacktrace = true;
      this.enableAutoSessionTracking = true;
      this.sessionTrackingIntervalMillis = 30000L;
      this.attachServerName = true;
      this.enableUncaughtExceptionHandler = true;
      this.printUncaughtStackTrace = false;
      this.executorService = NoOpSentryExecutorService.getInstance();
      this.connectionTimeoutMillis = 5000;
      this.readTimeoutMillis = 5000;
      this.envelopeDiskCache = NoOpEnvelopeCache.getInstance();
      this.sendDefaultPii = false;
      this.observers = new ArrayList();
      this.tags = new ConcurrentHashMap();
      this.maxAttachmentSize = 20971520L;
      this.enableDeduplication = true;
      this.maxSpans = 1000;
      this.enableShutdownHook = true;
      this.maxRequestBodySize = SentryOptions.RequestSize.NONE;
      this.traceSampling = true;
      this.maxTraceFileSize = 5242880L;
      this.transactionProfiler = NoOpTransactionProfiler.getInstance();
      this.tracePropagationTargets = null;
      this.defaultTracePropagationTargets = Collections.singletonList(".*");
      this.idleTimeout = 3000L;
      this.contextTags = new CopyOnWriteArrayList();
      this.sendClientReports = true;
      this.clientReportRecorder = new ClientReportRecorder(this);
      if (!var1) {
         this.executorService = new SentryExecutorService();
         var3.add(new UncaughtExceptionHandlerIntegration());
         var3.add(new ShutdownHookIntegration());
         var2.add(new MainEventProcessor(this));
         var2.add(new DuplicateEventDetectionEventProcessor(this));
         if (Platform.isJvm()) {
            var2.add(new SentryRuntimeEventProcessor());
         }

         this.setSentryClientName("sentry.java/6.6.0");
         this.setSdkVersion(this.createSdkVersion());
      }

   }

   private SdkVersion createSdkVersion() {
      SdkVersion var1 = new SdkVersion("sentry.java", "6.6.0");
      var1.setVersion("6.6.0");
      var1.addPackage("maven:io.sentry:sentry", "6.6.0");
      return var1;
   }

   static SentryOptions empty() {
      return new SentryOptions(true);
   }

   public void addContextTag(String var1) {
      this.contextTags.add(var1);
   }

   public void addEventProcessor(EventProcessor var1) {
      this.eventProcessors.add(var1);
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

   public void addIntegration(Integration var1) {
      this.integrations.add(var1);
   }

   public void addScopeObserver(IScopeObserver var1) {
      this.observers.add(var1);
   }

   @Deprecated
   public void addTracingOrigin(String var1) {
      if (this.tracePropagationTargets == null) {
         this.tracePropagationTargets = new CopyOnWriteArrayList();
      }

      if (!var1.isEmpty()) {
         this.tracePropagationTargets.add(var1);
      }

   }

   boolean containsIgnoredExceptionForType(Throwable var1) {
      return this.ignoredExceptionsForType.contains(var1.getClass());
   }

   public BeforeBreadcrumbCallback getBeforeBreadcrumb() {
      return this.beforeBreadcrumb;
   }

   public BeforeSendCallback getBeforeSend() {
      return this.beforeSend;
   }

   public String getCacheDirPath() {
      String var1 = this.cacheDirPath;
      if (var1 != null && !var1.isEmpty()) {
         if (this.dsnHash != null) {
            var1 = (new File(this.cacheDirPath, this.dsnHash)).getAbsolutePath();
         } else {
            var1 = this.cacheDirPath;
         }

         return var1;
      } else {
         return null;
      }
   }

   public IClientReportRecorder getClientReportRecorder() {
      return this.clientReportRecorder;
   }

   public int getConnectionTimeoutMillis() {
      return this.connectionTimeoutMillis;
   }

   public List<String> getContextTags() {
      return this.contextTags;
   }

   public SentryLevel getDiagnosticLevel() {
      return this.diagnosticLevel;
   }

   public String getDist() {
      return this.dist;
   }

   public String getDistinctId() {
      return this.distinctId;
   }

   public String getDsn() {
      return this.dsn;
   }

   public IEnvelopeCache getEnvelopeDiskCache() {
      return this.envelopeDiskCache;
   }

   public IEnvelopeReader getEnvelopeReader() {
      return this.envelopeReader;
   }

   public String getEnvironment() {
      return this.environment;
   }

   public List<EventProcessor> getEventProcessors() {
      return this.eventProcessors;
   }

   public ISentryExecutorService getExecutorService() {
      return this.executorService;
   }

   public long getFlushTimeoutMillis() {
      return this.flushTimeoutMillis;
   }

   public HostnameVerifier getHostnameVerifier() {
      return this.hostnameVerifier;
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

   public List<Integration> getIntegrations() {
      return this.integrations;
   }

   public ILogger getLogger() {
      return this.logger;
   }

   public long getMaxAttachmentSize() {
      return this.maxAttachmentSize;
   }

   public int getMaxBreadcrumbs() {
      return this.maxBreadcrumbs;
   }

   public int getMaxCacheItems() {
      return this.maxCacheItems;
   }

   public int getMaxDepth() {
      return this.maxDepth;
   }

   public int getMaxQueueSize() {
      return this.maxQueueSize;
   }

   public RequestSize getMaxRequestBodySize() {
      return this.maxRequestBodySize;
   }

   public int getMaxSpans() {
      return this.maxSpans;
   }

   public long getMaxTraceFileSize() {
      return this.maxTraceFileSize;
   }

   public String getOutboxPath() {
      String var1 = this.getCacheDirPath();
      return var1 == null ? null : (new File(var1, "outbox")).getAbsolutePath();
   }

   public Double getProfilesSampleRate() {
      return this.profilesSampleRate;
   }

   public ProfilesSamplerCallback getProfilesSampler() {
      return this.profilesSampler;
   }

   public String getProfilingTracesDirPath() {
      String var1 = this.getCacheDirPath();
      return var1 == null ? null : (new File(var1, "profiling_traces")).getAbsolutePath();
   }

   public String getProguardUuid() {
      return this.proguardUuid;
   }

   public Proxy getProxy() {
      return this.proxy;
   }

   public int getReadTimeoutMillis() {
      return this.readTimeoutMillis;
   }

   public String getRelease() {
      return this.release;
   }

   public Double getSampleRate() {
      return this.sampleRate;
   }

   List<IScopeObserver> getScopeObservers() {
      return this.observers;
   }

   public SdkVersion getSdkVersion() {
      return this.sdkVersion;
   }

   public String getSentryClientName() {
      return this.sentryClientName;
   }

   public ISerializer getSerializer() {
      return this.serializer;
   }

   public String getServerName() {
      return this.serverName;
   }

   public long getSessionTrackingIntervalMillis() {
      return this.sessionTrackingIntervalMillis;
   }

   @Deprecated
   public long getShutdownTimeout() {
      return this.shutdownTimeoutMillis;
   }

   public long getShutdownTimeoutMillis() {
      return this.shutdownTimeoutMillis;
   }

   public SSLSocketFactory getSslSocketFactory() {
      return this.sslSocketFactory;
   }

   public Map<String, String> getTags() {
      return this.tags;
   }

   public List<String> getTracePropagationTargets() {
      List var2 = this.tracePropagationTargets;
      List var1 = var2;
      if (var2 == null) {
         var1 = this.defaultTracePropagationTargets;
      }

      return var1;
   }

   public Double getTracesSampleRate() {
      return this.tracesSampleRate;
   }

   public TracesSamplerCallback getTracesSampler() {
      return this.tracesSampler;
   }

   @Deprecated
   public List<String> getTracingOrigins() {
      return this.getTracePropagationTargets();
   }

   public ITransactionProfiler getTransactionProfiler() {
      return this.transactionProfiler;
   }

   public ITransportFactory getTransportFactory() {
      return this.transportFactory;
   }

   public ITransportGate getTransportGate() {
      return this.transportGate;
   }

   public boolean isAttachServerName() {
      return this.attachServerName;
   }

   public boolean isAttachStacktrace() {
      return this.attachStacktrace;
   }

   public boolean isAttachThreads() {
      return this.attachThreads;
   }

   public boolean isDebug() {
      return this.debug;
   }

   public boolean isEnableAutoSessionTracking() {
      return this.enableAutoSessionTracking;
   }

   public boolean isEnableDeduplication() {
      return this.enableDeduplication;
   }

   public boolean isEnableExternalConfiguration() {
      return this.enableExternalConfiguration;
   }

   public boolean isEnableNdk() {
      return this.enableNdk;
   }

   public boolean isEnableScopeSync() {
      return this.enableScopeSync;
   }

   public boolean isEnableShutdownHook() {
      return this.enableShutdownHook;
   }

   public boolean isEnableUncaughtExceptionHandler() {
      return this.enableUncaughtExceptionHandler;
   }

   public boolean isPrintUncaughtStackTrace() {
      return this.printUncaughtStackTrace;
   }

   public boolean isProfilingEnabled() {
      boolean var1;
      if ((this.getProfilesSampleRate() == null || !(this.getProfilesSampleRate() > 0.0)) && this.getProfilesSampler() == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isSendClientReports() {
      return this.sendClientReports;
   }

   public boolean isSendDefaultPii() {
      return this.sendDefaultPii;
   }

   public boolean isTraceSampling() {
      return this.traceSampling;
   }

   public boolean isTracingEnabled() {
      boolean var1;
      if (this.getTracesSampleRate() == null && this.getTracesSampler() == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void merge(ExternalOptions var1) {
      if (var1.getDsn() != null) {
         this.setDsn(var1.getDsn());
      }

      if (var1.getEnvironment() != null) {
         this.setEnvironment(var1.getEnvironment());
      }

      if (var1.getRelease() != null) {
         this.setRelease(var1.getRelease());
      }

      if (var1.getDist() != null) {
         this.setDist(var1.getDist());
      }

      if (var1.getServerName() != null) {
         this.setServerName(var1.getServerName());
      }

      if (var1.getProxy() != null) {
         this.setProxy(var1.getProxy());
      }

      if (var1.getEnableUncaughtExceptionHandler() != null) {
         this.setEnableUncaughtExceptionHandler(var1.getEnableUncaughtExceptionHandler());
      }

      if (var1.getPrintUncaughtStackTrace() != null) {
         this.setPrintUncaughtStackTrace(var1.getPrintUncaughtStackTrace());
      }

      if (var1.getTracesSampleRate() != null) {
         this.setTracesSampleRate(var1.getTracesSampleRate());
      }

      if (var1.getProfilesSampleRate() != null) {
         this.setProfilesSampleRate(var1.getProfilesSampleRate());
      }

      if (var1.getDebug() != null) {
         this.setDebug(var1.getDebug());
      }

      if (var1.getEnableDeduplication() != null) {
         this.setEnableDeduplication(var1.getEnableDeduplication());
      }

      if (var1.getSendClientReports() != null) {
         this.setSendClientReports(var1.getSendClientReports());
      }

      Iterator var2 = (new HashMap(var1.getTags())).entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         this.tags.put((String)var3.getKey(), (String)var3.getValue());
      }

      var2 = (new ArrayList(var1.getInAppIncludes())).iterator();

      while(var2.hasNext()) {
         this.addInAppInclude((String)var2.next());
      }

      var2 = (new ArrayList(var1.getInAppExcludes())).iterator();

      while(var2.hasNext()) {
         this.addInAppExclude((String)var2.next());
      }

      var2 = (new HashSet(var1.getIgnoredExceptionsForType())).iterator();

      while(var2.hasNext()) {
         this.addIgnoredExceptionForType((Class)var2.next());
      }

      if (var1.getTracePropagationTargets() != null) {
         this.setTracePropagationTargets(new ArrayList(var1.getTracePropagationTargets()));
      }

      var2 = (new ArrayList(var1.getContextTags())).iterator();

      while(var2.hasNext()) {
         this.addContextTag((String)var2.next());
      }

      if (var1.getProguardUuid() != null) {
         this.setProguardUuid(var1.getProguardUuid());
      }

      if (var1.getIdleTimeout() != null) {
         this.setIdleTimeout(var1.getIdleTimeout());
      }

   }

   public void setAttachServerName(boolean var1) {
      this.attachServerName = var1;
   }

   public void setAttachStacktrace(boolean var1) {
      this.attachStacktrace = var1;
   }

   public void setAttachThreads(boolean var1) {
      this.attachThreads = var1;
   }

   public void setBeforeBreadcrumb(BeforeBreadcrumbCallback var1) {
      this.beforeBreadcrumb = var1;
   }

   public void setBeforeSend(BeforeSendCallback var1) {
      this.beforeSend = var1;
   }

   public void setCacheDirPath(String var1) {
      this.cacheDirPath = var1;
   }

   public void setConnectionTimeoutMillis(int var1) {
      this.connectionTimeoutMillis = var1;
   }

   public void setDebug(boolean var1) {
      this.debug = var1;
   }

   public void setDiagnosticLevel(SentryLevel var1) {
      if (var1 == null) {
         var1 = DEFAULT_DIAGNOSTIC_LEVEL;
      }

      this.diagnosticLevel = var1;
   }

   public void setDist(String var1) {
      this.dist = var1;
   }

   public void setDistinctId(String var1) {
      this.distinctId = var1;
   }

   public void setDsn(String var1) {
      this.dsn = var1;
      this.dsnHash = StringUtils.calculateStringHash(var1, this.logger);
   }

   public void setEnableAutoSessionTracking(boolean var1) {
      this.enableAutoSessionTracking = var1;
   }

   public void setEnableDeduplication(boolean var1) {
      this.enableDeduplication = var1;
   }

   public void setEnableExternalConfiguration(boolean var1) {
      this.enableExternalConfiguration = var1;
   }

   public void setEnableNdk(boolean var1) {
      this.enableNdk = var1;
   }

   public void setEnableScopeSync(boolean var1) {
      this.enableScopeSync = var1;
   }

   public void setEnableShutdownHook(boolean var1) {
      this.enableShutdownHook = var1;
   }

   public void setEnableUncaughtExceptionHandler(boolean var1) {
      this.enableUncaughtExceptionHandler = var1;
   }

   public void setEnvelopeDiskCache(IEnvelopeCache var1) {
      if (var1 == null) {
         var1 = NoOpEnvelopeCache.getInstance();
      }

      this.envelopeDiskCache = (IEnvelopeCache)var1;
   }

   public void setEnvelopeReader(IEnvelopeReader var1) {
      if (var1 == null) {
         var1 = NoOpEnvelopeReader.getInstance();
      }

      this.envelopeReader = (IEnvelopeReader)var1;
   }

   public void setEnvironment(String var1) {
      this.environment = var1;
   }

   public void setExecutorService(ISentryExecutorService var1) {
      if (var1 != null) {
         this.executorService = var1;
      }

   }

   public void setFlushTimeoutMillis(long var1) {
      this.flushTimeoutMillis = var1;
   }

   public void setHostnameVerifier(HostnameVerifier var1) {
      this.hostnameVerifier = var1;
   }

   public void setIdleTimeout(Long var1) {
      this.idleTimeout = var1;
   }

   public void setLogger(ILogger var1) {
      Object var2;
      if (var1 == null) {
         var2 = NoOpLogger.getInstance();
      } else {
         var2 = new DiagnosticLogger(this, var1);
      }

      this.logger = (ILogger)var2;
   }

   public void setMaxAttachmentSize(long var1) {
      this.maxAttachmentSize = var1;
   }

   public void setMaxBreadcrumbs(int var1) {
      this.maxBreadcrumbs = var1;
   }

   public void setMaxCacheItems(int var1) {
      this.maxCacheItems = var1;
   }

   public void setMaxDepth(int var1) {
      this.maxDepth = var1;
   }

   public void setMaxQueueSize(int var1) {
      if (var1 > 0) {
         this.maxQueueSize = var1;
      }

   }

   public void setMaxRequestBodySize(RequestSize var1) {
      this.maxRequestBodySize = var1;
   }

   public void setMaxSpans(int var1) {
      this.maxSpans = var1;
   }

   public void setMaxTraceFileSize(long var1) {
      this.maxTraceFileSize = var1;
   }

   public void setPrintUncaughtStackTrace(boolean var1) {
      this.printUncaughtStackTrace = var1;
   }

   public void setProfilesSampleRate(Double var1) {
      if (SampleRateUtils.isValidProfilesSampleRate(var1)) {
         this.profilesSampleRate = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("The value ");
         var2.append(var1);
         var2.append(" is not valid. Use null to disable or values between 0.0 and 1.0.");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setProfilesSampler(ProfilesSamplerCallback var1) {
      this.profilesSampler = var1;
   }

   @Deprecated
   public void setProfilingEnabled(boolean var1) {
      if (this.getProfilesSampleRate() == null) {
         Double var2;
         if (var1) {
            var2 = 1.0;
         } else {
            var2 = null;
         }

         this.setProfilesSampleRate(var2);
      }

   }

   public void setProguardUuid(String var1) {
      this.proguardUuid = var1;
   }

   public void setProxy(Proxy var1) {
      this.proxy = var1;
   }

   public void setReadTimeoutMillis(int var1) {
      this.readTimeoutMillis = var1;
   }

   public void setRelease(String var1) {
      this.release = var1;
   }

   public void setSampleRate(Double var1) {
      if (SampleRateUtils.isValidSampleRate(var1)) {
         this.sampleRate = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("The value ");
         var2.append(var1);
         var2.append(" is not valid. Use null to disable or values > 0.0 and <= 1.0.");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setSdkVersion(SdkVersion var1) {
      this.sdkVersion = var1;
   }

   public void setSendClientReports(boolean var1) {
      this.sendClientReports = var1;
      if (var1) {
         this.clientReportRecorder = new ClientReportRecorder(this);
      } else {
         this.clientReportRecorder = new NoOpClientReportRecorder();
      }

   }

   public void setSendDefaultPii(boolean var1) {
      this.sendDefaultPii = var1;
   }

   public void setSentryClientName(String var1) {
      this.sentryClientName = var1;
   }

   public void setSerializer(ISerializer var1) {
      if (var1 == null) {
         var1 = NoOpSerializer.getInstance();
      }

      this.serializer = (ISerializer)var1;
   }

   public void setServerName(String var1) {
      this.serverName = var1;
   }

   public void setSessionTrackingIntervalMillis(long var1) {
      this.sessionTrackingIntervalMillis = var1;
   }

   @Deprecated
   public void setShutdownTimeout(long var1) {
      this.shutdownTimeoutMillis = var1;
   }

   public void setShutdownTimeoutMillis(long var1) {
      this.shutdownTimeoutMillis = var1;
   }

   public void setSslSocketFactory(SSLSocketFactory var1) {
      this.sslSocketFactory = var1;
   }

   public void setTag(String var1, String var2) {
      this.tags.put(var1, var2);
   }

   public void setTracePropagationTargets(List<String> var1) {
      if (var1 == null) {
         this.tracePropagationTargets = var1;
      } else {
         ArrayList var2 = new ArrayList();
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            String var3 = (String)var4.next();
            if (!var3.isEmpty()) {
               var2.add(var3);
            }
         }

         this.tracePropagationTargets = var2;
      }

   }

   @Deprecated
   public void setTraceSampling(boolean var1) {
      this.traceSampling = var1;
   }

   public void setTracesSampleRate(Double var1) {
      if (SampleRateUtils.isValidTracesSampleRate(var1)) {
         this.tracesSampleRate = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("The value ");
         var2.append(var1);
         var2.append(" is not valid. Use null to disable or values between 0.0 and 1.0.");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setTracesSampler(TracesSamplerCallback var1) {
      this.tracesSampler = var1;
   }

   @Deprecated
   public void setTracingOrigins(List<String> var1) {
      this.setTracePropagationTargets(var1);
   }

   public void setTransactionProfiler(ITransactionProfiler var1) {
      if (var1 == null) {
         var1 = NoOpTransactionProfiler.getInstance();
      }

      this.transactionProfiler = (ITransactionProfiler)var1;
   }

   public void setTransportFactory(ITransportFactory var1) {
      if (var1 == null) {
         var1 = NoOpTransportFactory.getInstance();
      }

      this.transportFactory = (ITransportFactory)var1;
   }

   public void setTransportGate(ITransportGate var1) {
      if (var1 == null) {
         var1 = NoOpTransportGate.getInstance();
      }

      this.transportGate = (ITransportGate)var1;
   }

   public interface BeforeBreadcrumbCallback {
      Breadcrumb execute(Breadcrumb var1, Hint var2);
   }

   public interface BeforeSendCallback {
      SentryEvent execute(SentryEvent var1, Hint var2);
   }

   public interface ProfilesSamplerCallback {
      Double sample(SamplingContext var1);
   }

   public static final class Proxy {
      private String host;
      private String pass;
      private String port;
      private String user;

      public Proxy() {
         this((String)null, (String)null, (String)null, (String)null);
      }

      public Proxy(String var1, String var2) {
         this(var1, var2, (String)null, (String)null);
      }

      public Proxy(String var1, String var2, String var3, String var4) {
         this.host = var1;
         this.port = var2;
         this.user = var3;
         this.pass = var4;
      }

      public String getHost() {
         return this.host;
      }

      public String getPass() {
         return this.pass;
      }

      public String getPort() {
         return this.port;
      }

      public String getUser() {
         return this.user;
      }

      public void setHost(String var1) {
         this.host = var1;
      }

      public void setPass(String var1) {
         this.pass = var1;
      }

      public void setPort(String var1) {
         this.port = var1;
      }

      public void setUser(String var1) {
         this.user = var1;
      }
   }

   public static enum RequestSize {
      private static final RequestSize[] $VALUES;
      ALWAYS,
      MEDIUM,
      NONE,
      SMALL;

      static {
         RequestSize var3 = new RequestSize("NONE", 0);
         NONE = var3;
         RequestSize var1 = new RequestSize("SMALL", 1);
         SMALL = var1;
         RequestSize var2 = new RequestSize("MEDIUM", 2);
         MEDIUM = var2;
         RequestSize var0 = new RequestSize("ALWAYS", 3);
         ALWAYS = var0;
         $VALUES = new RequestSize[]{var3, var1, var2, var0};
      }
   }

   public interface TracesSamplerCallback {
      Double sample(SamplingContext var1);
   }
}
