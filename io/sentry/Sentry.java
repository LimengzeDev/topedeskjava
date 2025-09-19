package io.sentry;

import io.sentry.cache.EnvelopeCache;
import io.sentry.config.PropertiesProviderFactory;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.transport.NoOpEnvelopeCache;
import io.sentry.util.FileUtils;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;

public final class Sentry {
   private static final boolean GLOBAL_HUB_DEFAULT_MODE = false;
   private static final ThreadLocal<IHub> currentHub = new ThreadLocal();
   private static volatile boolean globalHubMode = false;
   private static volatile IHub mainHub = NoOpHub.getInstance();

   private Sentry() {
   }

   public static void addBreadcrumb(Breadcrumb var0) {
      getCurrentHub().addBreadcrumb(var0);
   }

   public static void addBreadcrumb(Breadcrumb var0, Hint var1) {
      getCurrentHub().addBreadcrumb(var0, var1);
   }

   public static void addBreadcrumb(String var0) {
      getCurrentHub().addBreadcrumb(var0);
   }

   public static void addBreadcrumb(String var0, String var1) {
      getCurrentHub().addBreadcrumb(var0, var1);
   }

   private static <T extends SentryOptions> void applyOptionsConfiguration(OptionsConfiguration<T> var0, T var1) {
      try {
         var0.configure(var1);
      } catch (Throwable var3) {
         var1.getLogger().log(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", var3);
         return;
      }

   }

   public static void bindClient(ISentryClient var0) {
      getCurrentHub().bindClient(var0);
   }

   public static SentryId captureEvent(SentryEvent var0) {
      return getCurrentHub().captureEvent(var0);
   }

   public static SentryId captureEvent(SentryEvent var0, Hint var1) {
      return getCurrentHub().captureEvent(var0, var1);
   }

   public static SentryId captureEvent(SentryEvent var0, Hint var1, ScopeCallback var2) {
      return getCurrentHub().captureEvent(var0, var1, var2);
   }

   public static SentryId captureEvent(SentryEvent var0, ScopeCallback var1) {
      return getCurrentHub().captureEvent(var0, var1);
   }

   public static SentryId captureException(Throwable var0) {
      return getCurrentHub().captureException(var0);
   }

   public static SentryId captureException(Throwable var0, Hint var1) {
      return getCurrentHub().captureException(var0, var1);
   }

   public static SentryId captureException(Throwable var0, Hint var1, ScopeCallback var2) {
      return getCurrentHub().captureException(var0, var1, var2);
   }

   public static SentryId captureException(Throwable var0, ScopeCallback var1) {
      return getCurrentHub().captureException(var0, var1);
   }

   public static SentryId captureMessage(String var0) {
      return getCurrentHub().captureMessage(var0);
   }

   public static SentryId captureMessage(String var0, ScopeCallback var1) {
      return getCurrentHub().captureMessage(var0, var1);
   }

   public static SentryId captureMessage(String var0, SentryLevel var1) {
      return getCurrentHub().captureMessage(var0, var1);
   }

   public static SentryId captureMessage(String var0, SentryLevel var1, ScopeCallback var2) {
      return getCurrentHub().captureMessage(var0, var1, var2);
   }

   public static void captureUserFeedback(UserFeedback var0) {
      getCurrentHub().captureUserFeedback(var0);
   }

   public static void clearBreadcrumbs() {
      getCurrentHub().clearBreadcrumbs();
   }

   public static void close() {
      Class var0 = Sentry.class;
      synchronized(var0){}

      try {
         IHub var1 = getCurrentHub();
         mainHub = NoOpHub.getInstance();
         currentHub.remove();
         var1.close();
      } finally {
         ;
      }

   }

   public static void configureScope(ScopeCallback var0) {
      getCurrentHub().configureScope(var0);
   }

   public static void endSession() {
      getCurrentHub().endSession();
   }

   public static void flush(long var0) {
      getCurrentHub().flush(var0);
   }

   public static IHub getCurrentHub() {
      if (globalHubMode) {
         return mainHub;
      } else {
         ThreadLocal var2 = currentHub;
         IHub var1 = (IHub)var2.get();
         IHub var0;
         if (var1 != null) {
            var0 = var1;
            if (!(var1 instanceof NoOpHub)) {
               return var0;
            }
         }

         var0 = mainHub.clone();
         var2.set(var0);
         return var0;
      }
   }

   public static SentryId getLastEventId() {
      return getCurrentHub().getLastEventId();
   }

   public static ISpan getSpan() {
      return getCurrentHub().getSpan();
   }

   public static void init() {
      init((OptionsConfiguration)Sentry$$ExternalSyntheticLambda1.INSTANCE, false);
   }

   public static <T extends SentryOptions> void init(OptionsContainer<T> var0, OptionsConfiguration<T> var1) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
      init(var0, var1, false);
   }

   public static <T extends SentryOptions> void init(OptionsContainer<T> var0, OptionsConfiguration<T> var1, boolean var2) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
      SentryOptions var3 = (SentryOptions)var0.createInstance();
      applyOptionsConfiguration(var1, var3);
      init(var3, var2);
   }

   public static void init(OptionsConfiguration<SentryOptions> var0) {
      init(var0, false);
   }

   public static void init(OptionsConfiguration<SentryOptions> var0, boolean var1) {
      SentryOptions var2 = new SentryOptions();
      applyOptionsConfiguration(var0, var2);
      init(var2, var1);
   }

   public static void init(SentryOptions var0) {
      init(var0, false);
   }

   private static void init(SentryOptions var0, boolean var1) {
      Class var3 = Sentry.class;
      synchronized(var3){}

      Throwable var10000;
      label240: {
         boolean var10001;
         try {
            if (isEnabled()) {
               var0.getLogger().log(SentryLevel.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.");
            }
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label240;
         }

         boolean var2;
         try {
            var2 = initConfigurations(var0);
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label240;
         }

         if (!var2) {
            return;
         }

         Iterator var27;
         try {
            var0.getLogger().log(SentryLevel.INFO, "GlobalHubMode: '%s'", String.valueOf(var1));
            globalHubMode = var1;
            IHub var5 = getCurrentHub();
            Hub var4 = new Hub(var0);
            mainHub = var4;
            currentHub.set(mainHub);
            var5.close();
            var27 = var0.getIntegrations().iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label240;
         }

         while(true) {
            try {
               if (var27.hasNext()) {
                  ((Integration)var27.next()).register(HubAdapter.getInstance(), var0);
                  continue;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }

            return;
         }
      }

      Throwable var26 = var10000;
      throw var26;
   }

   public static void init(String var0) {
      init((OptionsConfiguration)(new Sentry$$ExternalSyntheticLambda0(var0)));
   }

   private static boolean initConfigurations(SentryOptions var0) {
      if (var0.isEnableExternalConfiguration()) {
         var0.merge(ExternalOptions.from(PropertiesProviderFactory.create(), var0.getLogger()));
      }

      String var1 = var0.getDsn();
      if (var1 != null) {
         if (var1.isEmpty()) {
            close();
            return false;
         } else {
            new Dsn(var1);
            ILogger var2 = var0.getLogger();
            ILogger var3 = var2;
            if (var0.isDebug()) {
               var3 = var2;
               if (var2 instanceof NoOpLogger) {
                  var0.setLogger(new SystemOutLogger());
                  var3 = var0.getLogger();
               }
            }

            var3.log(SentryLevel.INFO, "Initializing SDK with DSN: '%s'", var0.getDsn());
            String var4 = var0.getOutboxPath();
            if (var4 != null) {
               (new File(var4)).mkdirs();
            } else {
               var3.log(SentryLevel.INFO, "No outbox dir path is defined in options.");
            }

            var1 = var0.getCacheDirPath();
            if (var1 != null) {
               (new File(var1)).mkdirs();
               if (var0.getEnvelopeDiskCache() instanceof NoOpEnvelopeCache) {
                  var0.setEnvelopeDiskCache(EnvelopeCache.create(var0));
               }
            }

            var1 = var0.getProfilingTracesDirPath();
            if (var0.isProfilingEnabled() && var1 != null) {
               File var5 = new File(var1);
               var5.mkdirs();
               File[] var6 = var5.listFiles();
               var0.getExecutorService().submit(new Sentry$$ExternalSyntheticLambda2(var6));
            }

            return true;
         }
      } else {
         throw new IllegalArgumentException("DSN is required. Use empty string to disable SDK.");
      }
   }

   public static Boolean isCrashedLastRun() {
      return getCurrentHub().isCrashedLastRun();
   }

   public static boolean isEnabled() {
      return getCurrentHub().isEnabled();
   }

   // $FF: synthetic method
   static void lambda$init$0(SentryOptions var0) {
      var0.setEnableExternalConfiguration(true);
   }

   // $FF: synthetic method
   static void lambda$init$1(String var0, SentryOptions var1) {
      var1.setDsn(var0);
   }

   // $FF: synthetic method
   static void lambda$initConfigurations$2(File[] var0) {
      if (var0 != null) {
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            FileUtils.deleteRecursively(var0[var1]);
         }

      }
   }

   public static void popScope() {
      if (!globalHubMode) {
         getCurrentHub().popScope();
      }

   }

   public static void pushScope() {
      if (!globalHubMode) {
         getCurrentHub().pushScope();
      }

   }

   public static void removeExtra(String var0) {
      getCurrentHub().removeExtra(var0);
   }

   public static void removeTag(String var0) {
      getCurrentHub().removeTag(var0);
   }

   public static void setCurrentHub(IHub var0) {
      currentHub.set(var0);
   }

   public static void setExtra(String var0, String var1) {
      getCurrentHub().setExtra(var0, var1);
   }

   public static void setFingerprint(List<String> var0) {
      getCurrentHub().setFingerprint(var0);
   }

   public static void setLevel(SentryLevel var0) {
      getCurrentHub().setLevel(var0);
   }

   public static void setTag(String var0, String var1) {
      getCurrentHub().setTag(var0, var1);
   }

   public static void setTransaction(String var0) {
      getCurrentHub().setTransaction(var0);
   }

   public static void setUser(User var0) {
      getCurrentHub().setUser(var0);
   }

   public static void startSession() {
      getCurrentHub().startSession();
   }

   public static ITransaction startTransaction(TransactionContext var0) {
      return getCurrentHub().startTransaction(var0);
   }

   public static ITransaction startTransaction(TransactionContext var0, CustomSamplingContext var1) {
      return getCurrentHub().startTransaction(var0, var1);
   }

   public static ITransaction startTransaction(TransactionContext var0, CustomSamplingContext var1, boolean var2) {
      return getCurrentHub().startTransaction(var0, var1, var2);
   }

   public static ITransaction startTransaction(TransactionContext var0, TransactionOptions var1) {
      return getCurrentHub().startTransaction(var0, var1);
   }

   public static ITransaction startTransaction(TransactionContext var0, boolean var1) {
      return getCurrentHub().startTransaction(var0, var1);
   }

   public static ITransaction startTransaction(String var0, String var1) {
      return getCurrentHub().startTransaction(var0, var1);
   }

   public static ITransaction startTransaction(String var0, String var1, CustomSamplingContext var2) {
      return getCurrentHub().startTransaction(var0, var1, var2);
   }

   public static ITransaction startTransaction(String var0, String var1, CustomSamplingContext var2, boolean var3) {
      return getCurrentHub().startTransaction(var0, var1, var2, var3);
   }

   public static ITransaction startTransaction(String var0, String var1, String var2) {
      return startTransaction(var0, var1, var2, false);
   }

   public static ITransaction startTransaction(String var0, String var1, String var2, boolean var3) {
      ITransaction var4 = getCurrentHub().startTransaction(var0, var1, var3);
      var4.setDescription(var2);
      return var4;
   }

   public static ITransaction startTransaction(String var0, String var1, boolean var2) {
      return getCurrentHub().startTransaction(var0, var1, var2);
   }

   public static SentryTraceHeader traceHeaders() {
      return getCurrentHub().traceHeaders();
   }

   public static void withScope(ScopeCallback var0) {
      getCurrentHub().withScope(var0);
   }

   public interface OptionsConfiguration<T extends SentryOptions> {
      void configure(T var1);
   }
}
