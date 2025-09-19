package io.sentry;

import io.sentry.hints.Cached;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class MainEventProcessor implements EventProcessor, Closeable {
   private static final String DEFAULT_ENVIRONMENT = "production";
   private volatile HostnameCache hostnameCache = null;
   private final SentryOptions options;
   private final SentryExceptionFactory sentryExceptionFactory;
   private final SentryThreadFactory sentryThreadFactory;

   public MainEventProcessor(SentryOptions var1) {
      var1 = (SentryOptions)Objects.requireNonNull(var1, "The SentryOptions is required.");
      this.options = var1;
      SentryStackTraceFactory var2 = new SentryStackTraceFactory(var1.getInAppExcludes(), var1.getInAppIncludes());
      this.sentryExceptionFactory = new SentryExceptionFactory(var2);
      this.sentryThreadFactory = new SentryThreadFactory(var2, var1);
   }

   MainEventProcessor(SentryOptions var1, SentryThreadFactory var2, SentryExceptionFactory var3) {
      this.options = (SentryOptions)Objects.requireNonNull(var1, "The SentryOptions is required.");
      this.sentryThreadFactory = (SentryThreadFactory)Objects.requireNonNull(var2, "The SentryThreadFactory is required.");
      this.sentryExceptionFactory = (SentryExceptionFactory)Objects.requireNonNull(var3, "The SentryExceptionFactory is required.");
   }

   private void ensureHostnameCache() {
      if (this.hostnameCache == null) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.hostnameCache == null) {
                  this.hostnameCache = HostnameCache.getInstance();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private boolean isCachedHint(Hint var1) {
      return HintUtils.hasType(var1, Cached.class);
   }

   private void mergeUser(SentryBaseEvent var1) {
      if (this.options.isSendDefaultPii()) {
         if (var1.getUser() == null) {
            User var2 = new User();
            var2.setIpAddress("{{auto}}");
            var1.setUser(var2);
         } else if (var1.getUser().getIpAddress() == null) {
            var1.getUser().setIpAddress("{{auto}}");
         }
      }

   }

   private void processNonCachedEvent(SentryBaseEvent var1) {
      this.setRelease(var1);
      this.setEnvironment(var1);
      this.setServerName(var1);
      this.setDist(var1);
      this.setSdk(var1);
      this.setTags(var1);
      this.mergeUser(var1);
   }

   private void setCommons(SentryBaseEvent var1) {
      this.setPlatform(var1);
   }

   private void setDebugMeta(SentryEvent var1) {
      if (this.options.getProguardUuid() != null) {
         DebugMeta var3 = var1.getDebugMeta();
         DebugMeta var2 = var3;
         if (var3 == null) {
            var2 = new DebugMeta();
         }

         if (var2.getImages() == null) {
            var2.setImages(new ArrayList());
         }

         List var4 = var2.getImages();
         if (var4 != null) {
            DebugImage var5 = new DebugImage();
            var5.setType("proguard");
            var5.setUuid(this.options.getProguardUuid());
            var4.add(var5);
            var1.setDebugMeta(var2);
         }
      }

   }

   private void setDist(SentryBaseEvent var1) {
      if (var1.getDist() == null) {
         var1.setDist(this.options.getDist());
      }

   }

   private void setEnvironment(SentryBaseEvent var1) {
      if (var1.getEnvironment() == null) {
         String var2;
         if (this.options.getEnvironment() != null) {
            var2 = this.options.getEnvironment();
         } else {
            var2 = "production";
         }

         var1.setEnvironment(var2);
      }

   }

   private void setExceptions(SentryEvent var1) {
      Throwable var2 = var1.getThrowableMechanism();
      if (var2 != null) {
         var1.setExceptions(this.sentryExceptionFactory.getSentryExceptions(var2));
      }

   }

   private void setPlatform(SentryBaseEvent var1) {
      if (var1.getPlatform() == null) {
         var1.setPlatform("java");
      }

   }

   private void setRelease(SentryBaseEvent var1) {
      if (var1.getRelease() == null) {
         var1.setRelease(this.options.getRelease());
      }

   }

   private void setSdk(SentryBaseEvent var1) {
      if (var1.getSdk() == null) {
         var1.setSdk(this.options.getSdkVersion());
      }

   }

   private void setServerName(SentryBaseEvent var1) {
      if (var1.getServerName() == null) {
         var1.setServerName(this.options.getServerName());
      }

      if (this.options.isAttachServerName() && var1.getServerName() == null) {
         this.ensureHostnameCache();
         if (this.hostnameCache != null) {
            var1.setServerName(this.hostnameCache.getHostname());
         }
      }

   }

   private void setTags(SentryBaseEvent var1) {
      if (var1.getTags() == null) {
         var1.setTags(new HashMap(this.options.getTags()));
      } else {
         Iterator var3 = this.options.getTags().entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            if (!var1.getTags().containsKey(var2.getKey())) {
               var1.setTag((String)var2.getKey(), (String)var2.getValue());
            }
         }
      }

   }

   private void setThreads(SentryEvent var1, Hint var2) {
      if (var1.getThreads() == null) {
         Iterator var5 = null;
         ArrayList var3 = null;
         List var6 = var1.getExceptions();
         ArrayList var4 = var5;
         if (var6 != null) {
            var4 = var5;
            if (!var6.isEmpty()) {
               var5 = var6.iterator();

               while(true) {
                  var4 = var3;
                  if (!var5.hasNext()) {
                     break;
                  }

                  SentryException var7 = (SentryException)var5.next();
                  if (var7.getMechanism() != null && var7.getThreadId() != null) {
                     var4 = var3;
                     if (var3 == null) {
                        var4 = new ArrayList();
                     }

                     var4.add(var7.getThreadId());
                     var3 = var4;
                  }
               }
            }
         }

         if (this.options.isAttachThreads()) {
            var1.setThreads(this.sentryThreadFactory.getCurrentThreads(var4));
         } else if (this.options.isAttachStacktrace() && (var6 == null || var6.isEmpty()) && !this.isCachedHint(var2)) {
            var1.setThreads(this.sentryThreadFactory.getCurrentThread());
         }
      }

   }

   private boolean shouldApplyScopeData(SentryBaseEvent var1, Hint var2) {
      if (HintUtils.shouldApplyScopeData(var2)) {
         return true;
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", var1.getEventId());
         return false;
      }
   }

   public void close() throws IOException {
      if (this.hostnameCache != null) {
         this.hostnameCache.close();
      }

   }

   HostnameCache getHostnameCache() {
      return this.hostnameCache;
   }

   boolean isClosed() {
      return this.hostnameCache != null ? this.hostnameCache.isClosed() : true;
   }

   public SentryEvent process(SentryEvent var1, Hint var2) {
      this.setCommons(var1);
      this.setExceptions(var1);
      this.setDebugMeta(var1);
      if (this.shouldApplyScopeData(var1, var2)) {
         this.processNonCachedEvent(var1);
         this.setThreads(var1, var2);
      }

      return var1;
   }

   public SentryTransaction process(SentryTransaction var1, Hint var2) {
      this.setCommons(var1);
      if (this.shouldApplyScopeData(var1, var2)) {
         this.processNonCachedEvent(var1);
      }

      return var1;
   }
}
