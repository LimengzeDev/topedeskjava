package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.protocol.User;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Scope {
   private List<Attachment> attachments = new CopyOnWriteArrayList();
   private Queue<Breadcrumb> breadcrumbs;
   private Contexts contexts = new Contexts();
   private List<EventProcessor> eventProcessors = new CopyOnWriteArrayList();
   private Map<String, Object> extra = new ConcurrentHashMap();
   private List<String> fingerprint = new ArrayList();
   private SentryLevel level;
   private final SentryOptions options;
   private Request request;
   private volatile Session session;
   private final Object sessionLock = new Object();
   private Map<String, String> tags = new ConcurrentHashMap();
   private ITransaction transaction;
   private final Object transactionLock = new Object();
   private String transactionName;
   private User user;

   Scope(Scope var1) {
      this.transaction = var1.transaction;
      this.transactionName = var1.transactionName;
      this.session = var1.session;
      this.options = var1.options;
      this.level = var1.level;
      User var2 = var1.user;
      Queue var3 = null;
      if (var2 != null) {
         var2 = new User(var2);
      } else {
         var2 = null;
      }

      this.user = var2;
      Request var4 = var1.request;
      Request var5 = var3;
      if (var4 != null) {
         var5 = new Request(var4);
      }

      this.request = var5;
      this.fingerprint = new ArrayList(var1.fingerprint);
      this.eventProcessors = new CopyOnWriteArrayList(var1.eventProcessors);
      var3 = var1.breadcrumbs;
      Queue var8 = this.createBreadcrumbsList(var1.options.getMaxBreadcrumbs());
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         var8.add(new Breadcrumb((Breadcrumb)var6.next()));
      }

      this.breadcrumbs = var8;
      Map var7 = var1.tags;
      ConcurrentHashMap var10 = new ConcurrentHashMap();
      var6 = var7.entrySet().iterator();

      Map.Entry var9;
      while(var6.hasNext()) {
         var9 = (Map.Entry)var6.next();
         if (var9 != null) {
            var10.put((String)var9.getKey(), (String)var9.getValue());
         }
      }

      this.tags = var10;
      var7 = var1.extra;
      var10 = new ConcurrentHashMap();
      var6 = var7.entrySet().iterator();

      while(var6.hasNext()) {
         var9 = (Map.Entry)var6.next();
         if (var9 != null) {
            var10.put((String)var9.getKey(), var9.getValue());
         }
      }

      this.extra = var10;
      this.contexts = new Contexts(var1.contexts);
      this.attachments = new CopyOnWriteArrayList(var1.attachments);
   }

   public Scope(SentryOptions var1) {
      var1 = (SentryOptions)Objects.requireNonNull(var1, "SentryOptions is required.");
      this.options = var1;
      this.breadcrumbs = this.createBreadcrumbsList(var1.getMaxBreadcrumbs());
   }

   private Queue<Breadcrumb> createBreadcrumbsList(int var1) {
      return SynchronizedQueue.synchronizedQueue(new CircularFifoQueue(var1));
   }

   private Breadcrumb executeBeforeBreadcrumb(SentryOptions.BeforeBreadcrumbCallback var1, Breadcrumb var2, Hint var3) {
      Breadcrumb var6;
      label28:
      try {
         var6 = var1.execute(var2, var3);
      } catch (Throwable var5) {
         this.options.getLogger().log(SentryLevel.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", var5);
         var6 = var2;
         if (var5.getMessage() != null) {
            var2.setData("sentry:message", var5.getMessage());
            var6 = var2;
         }
         break label28;
      }

      return var6;
   }

   public void addAttachment(Attachment var1) {
      this.attachments.add(var1);
   }

   public void addBreadcrumb(Breadcrumb var1) {
      this.addBreadcrumb(var1, (Hint)null);
   }

   public void addBreadcrumb(Breadcrumb var1, Hint var2) {
      if (var1 != null) {
         Hint var3 = var2;
         if (var2 == null) {
            var3 = new Hint();
         }

         SentryOptions.BeforeBreadcrumbCallback var4 = this.options.getBeforeBreadcrumb();
         Breadcrumb var6 = var1;
         if (var4 != null) {
            var6 = this.executeBeforeBreadcrumb(var4, var1, var3);
         }

         if (var6 != null) {
            this.breadcrumbs.add(var6);
            if (this.options.isEnableScopeSync()) {
               Iterator var5 = this.options.getScopeObservers().iterator();

               while(var5.hasNext()) {
                  ((IScopeObserver)var5.next()).addBreadcrumb(var6);
               }
            }
         } else {
            this.options.getLogger().log(SentryLevel.INFO, "Breadcrumb was dropped by beforeBreadcrumb");
         }

      }
   }

   public void addEventProcessor(EventProcessor var1) {
      this.eventProcessors.add(var1);
   }

   public void clear() {
      this.level = null;
      this.user = null;
      this.request = null;
      this.fingerprint.clear();
      this.clearBreadcrumbs();
      this.tags.clear();
      this.extra.clear();
      this.eventProcessors.clear();
      this.clearTransaction();
      this.clearAttachments();
   }

   public void clearAttachments() {
      this.attachments.clear();
   }

   public void clearBreadcrumbs() {
      this.breadcrumbs.clear();
   }

   public void clearTransaction() {
      // $FF: Couldn't be decompiled
   }

   Session endSession() {
      Object var2 = this.sessionLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label176: {
         Session var3;
         try {
            var3 = this.session;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label176;
         }

         Session var1 = null;
         if (var3 != null) {
            try {
               this.session.end();
               var1 = this.session.clone();
               this.session = null;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return var1;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   List<Attachment> getAttachments() {
      return new CopyOnWriteArrayList(this.attachments);
   }

   Queue<Breadcrumb> getBreadcrumbs() {
      return this.breadcrumbs;
   }

   public Contexts getContexts() {
      return this.contexts;
   }

   List<EventProcessor> getEventProcessors() {
      return this.eventProcessors;
   }

   Map<String, Object> getExtras() {
      return this.extra;
   }

   List<String> getFingerprint() {
      return this.fingerprint;
   }

   public SentryLevel getLevel() {
      return this.level;
   }

   public Request getRequest() {
      return this.request;
   }

   public ISpan getSpan() {
      ITransaction var2 = this.transaction;
      if (var2 != null) {
         Span var1 = var2.getLatestActiveSpan();
         if (var1 != null) {
            return var1;
         }
      }

      return var2;
   }

   public Map<String, String> getTags() {
      return CollectionUtils.newConcurrentHashMap(this.tags);
   }

   public ITransaction getTransaction() {
      return this.transaction;
   }

   public String getTransactionName() {
      ITransaction var1 = this.transaction;
      String var2;
      if (var1 != null) {
         var2 = var1.getName();
      } else {
         var2 = this.transactionName;
      }

      return var2;
   }

   public User getUser() {
      return this.user;
   }

   public void removeContexts(String var1) {
      this.contexts.remove(var1);
   }

   public void removeExtra(String var1) {
      this.extra.remove(var1);
      if (this.options.isEnableScopeSync()) {
         Iterator var2 = this.options.getScopeObservers().iterator();

         while(var2.hasNext()) {
            ((IScopeObserver)var2.next()).removeExtra(var1);
         }
      }

   }

   public void removeTag(String var1) {
      this.tags.remove(var1);
      if (this.options.isEnableScopeSync()) {
         Iterator var2 = this.options.getScopeObservers().iterator();

         while(var2.hasNext()) {
            ((IScopeObserver)var2.next()).removeTag(var1);
         }
      }

   }

   public void setContexts(String var1, Boolean var2) {
      HashMap var3 = new HashMap();
      var3.put("value", var2);
      this.setContexts(var1, (Object)var3);
   }

   public void setContexts(String var1, Character var2) {
      HashMap var3 = new HashMap();
      var3.put("value", var2);
      this.setContexts(var1, (Object)var3);
   }

   public void setContexts(String var1, Number var2) {
      HashMap var3 = new HashMap();
      var3.put("value", var2);
      this.setContexts(var1, (Object)var3);
   }

   public void setContexts(String var1, Object var2) {
      this.contexts.put(var1, var2);
   }

   public void setContexts(String var1, String var2) {
      HashMap var3 = new HashMap();
      var3.put("value", var2);
      this.setContexts(var1, (Object)var3);
   }

   public void setContexts(String var1, Collection<?> var2) {
      HashMap var3 = new HashMap();
      var3.put("value", var2);
      this.setContexts(var1, (Object)var3);
   }

   public void setContexts(String var1, Object[] var2) {
      HashMap var3 = new HashMap();
      var3.put("value", var2);
      this.setContexts(var1, (Object)var3);
   }

   public void setExtra(String var1, String var2) {
      this.extra.put(var1, var2);
      if (this.options.isEnableScopeSync()) {
         Iterator var3 = this.options.getScopeObservers().iterator();

         while(var3.hasNext()) {
            ((IScopeObserver)var3.next()).setExtra(var1, var2);
         }
      }

   }

   public void setFingerprint(List<String> var1) {
      if (var1 != null) {
         this.fingerprint = new ArrayList(var1);
      }
   }

   public void setLevel(SentryLevel var1) {
      this.level = var1;
   }

   public void setRequest(Request var1) {
      this.request = var1;
   }

   public void setTag(String var1, String var2) {
      this.tags.put(var1, var2);
      if (this.options.isEnableScopeSync()) {
         Iterator var3 = this.options.getScopeObservers().iterator();

         while(var3.hasNext()) {
            ((IScopeObserver)var3.next()).setTag(var1, var2);
         }
      }

   }

   public void setTransaction(ITransaction param1) {
      // $FF: Couldn't be decompiled
   }

   public void setTransaction(String var1) {
      if (var1 != null) {
         ITransaction var2 = this.transaction;
         if (var2 != null) {
            var2.setName(var1, TransactionNameSource.CUSTOM);
         }

         this.transactionName = var1;
      } else {
         this.options.getLogger().log(SentryLevel.WARNING, "Transaction cannot be null");
      }

   }

   public void setUser(User var1) {
      this.user = var1;
      if (this.options.isEnableScopeSync()) {
         Iterator var2 = this.options.getScopeObservers().iterator();

         while(var2.hasNext()) {
            ((IScopeObserver)var2.next()).setUser(var1);
         }
      }

   }

   SessionPair startSession() {
      Object var3 = this.sessionLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label558: {
         try {
            if (this.session != null) {
               this.session.end();
            }
         } catch (Throwable var77) {
            var10000 = var77;
            var10001 = false;
            break label558;
         }

         Session var4;
         String var5;
         try {
            var4 = this.session;
            var5 = this.options.getRelease();
         } catch (Throwable var76) {
            var10000 = var76;
            var10001 = false;
            break label558;
         }

         Session var2 = null;
         Session var1 = null;
         SessionPair var78;
         if (var5 != null) {
            try {
               var2 = new Session(this.options.getDistinctId(), this.user, this.options.getEnvironment(), this.options.getRelease());
               this.session = var2;
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label558;
            }

            if (var4 != null) {
               try {
                  var1 = var4.clone();
               } catch (Throwable var74) {
                  var10000 = var74;
                  var10001 = false;
                  break label558;
               }
            }

            SessionPair var80;
            try {
               var80 = new SessionPair(this.session.clone(), var1);
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label558;
            }

            var78 = var80;
         } else {
            try {
               this.options.getLogger().log(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started");
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label558;
            }

            var78 = var2;
         }

         label536:
         try {
            return var78;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            break label536;
         }
      }

      while(true) {
         Throwable var79 = var10000;

         try {
            throw var79;
         } catch (Throwable var70) {
            var10000 = var70;
            var10001 = false;
            continue;
         }
      }
   }

   Session withSession(IWithSession var1) {
      Object var2 = this.sessionLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label150: {
         Session var15;
         label144: {
            try {
               var1.accept(this.session);
               if (this.session != null) {
                  var15 = this.session.clone();
                  break label144;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label150;
            }

            var15 = null;
         }

         label136:
         try {
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label136;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public void withTransaction(IWithTransaction param1) {
      // $FF: Couldn't be decompiled
   }

   interface IWithSession {
      void accept(Session var1);
   }

   public interface IWithTransaction {
      void accept(ITransaction var1);
   }

   static final class SessionPair {
      private final Session current;
      private final Session previous;

      public SessionPair(Session var1, Session var2) {
         this.current = var1;
         this.previous = var2;
      }

      public Session getCurrent() {
         return this.current;
      }

      public Session getPrevious() {
         return this.previous;
      }
   }
}
