package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class DefaultDnsCache implements DnsCache {
   private final int maxTtl;
   private final int minTtl;
   private final int negativeTtl;
   private final ConcurrentMap<String, Entries> resolveCache;

   public DefaultDnsCache() {
      this(0, Integer.MAX_VALUE, 0);
   }

   public DefaultDnsCache(int var1, int var2, int var3) {
      this.resolveCache = PlatformDependent.newConcurrentHashMap();
      this.minTtl = ObjectUtil.checkPositiveOrZero(var1, "minTtl");
      this.maxTtl = ObjectUtil.checkPositiveOrZero(var2, "maxTtl");
      if (var1 <= var2) {
         this.negativeTtl = ObjectUtil.checkPositiveOrZero(var3, "negativeTtl");
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("minTtl: ");
         var4.append(var1);
         var4.append(", maxTtl: ");
         var4.append(var2);
         var4.append(" (expected: 0 <= minTtl <= maxTtl)");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private void cache0(DefaultDnsCacheEntry var1, int var2, EventLoop var3) {
      if ((Entries)this.resolveCache.get(var1.hostname()) == null) {
         Entries var4 = new Entries(var1);
         var4 = (Entries)this.resolveCache.putIfAbsent(var1.hostname(), var4);
         if (var4 != null) {
            var4.add(var1);
         }
      }

      this.scheduleCacheExpiration(var1, var2, var3);
   }

   private static boolean emptyAdditionals(DnsRecord[] var0) {
      boolean var1;
      if (var0 != null && var0.length != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void scheduleCacheExpiration(DefaultDnsCacheEntry var1, int var2, EventLoop var3) {
      var1.scheduleExpiration(var3, new Runnable(this, var1) {
         final DefaultDnsCache this$0;
         final DefaultDnsCacheEntry val$e;

         {
            this.this$0 = var1;
            this.val$e = var2;
         }

         public void run() {
            Entries var1 = (Entries)this.this$0.resolveCache.remove(this.val$e.hostname);
            if (var1 != null) {
               var1.clearAndCancel();
            }

         }
      }, (long)var2, TimeUnit.SECONDS);
   }

   public DnsCacheEntry cache(String var1, DnsRecord[] var2, Throwable var3, EventLoop var4) {
      ObjectUtil.checkNotNull(var1, "hostname");
      ObjectUtil.checkNotNull(var3, "cause");
      ObjectUtil.checkNotNull(var4, "loop");
      DefaultDnsCacheEntry var5 = new DefaultDnsCacheEntry(var1, var3);
      if (this.negativeTtl != 0 && emptyAdditionals(var2)) {
         this.cache0(var5, this.negativeTtl, var4);
      }

      return var5;
   }

   public DnsCacheEntry cache(String var1, DnsRecord[] var2, InetAddress var3, long var4, EventLoop var6) {
      ObjectUtil.checkNotNull(var1, "hostname");
      ObjectUtil.checkNotNull(var3, "address");
      ObjectUtil.checkNotNull(var6, "loop");
      DefaultDnsCacheEntry var7 = new DefaultDnsCacheEntry(var1, var3);
      if (this.maxTtl != 0 && emptyAdditionals(var2)) {
         this.cache0(var7, Math.max(this.minTtl, (int)Math.min((long)this.maxTtl, var4)), var6);
      }

      return var7;
   }

   public void clear() {
      label15:
      while(true) {
         if (!this.resolveCache.isEmpty()) {
            Iterator var2 = this.resolveCache.entrySet().iterator();

            while(true) {
               if (!var2.hasNext()) {
                  continue label15;
               }

               Map.Entry var1 = (Map.Entry)var2.next();
               var2.remove();
               ((Entries)var1.getValue()).clearAndCancel();
            }
         }

         return;
      }
   }

   public boolean clear(String var1) {
      ObjectUtil.checkNotNull(var1, "hostname");
      Entries var3 = (Entries)this.resolveCache.remove(var1);
      boolean var2;
      if (var3 != null && var3.clearAndCancel()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public List<? extends DnsCacheEntry> get(String var1, DnsRecord[] var2) {
      ObjectUtil.checkNotNull(var1, "hostname");
      if (!emptyAdditionals(var2)) {
         return Collections.emptyList();
      } else {
         Entries var3 = (Entries)this.resolveCache.get(var1);
         List var4;
         if (var3 == null) {
            var4 = null;
         } else {
            var4 = (List)var3.get();
         }

         return var4;
      }
   }

   public int maxTtl() {
      return this.maxTtl;
   }

   public int minTtl() {
      return this.minTtl;
   }

   public int negativeTtl() {
      return this.negativeTtl;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DefaultDnsCache(minTtl=");
      var1.append(this.minTtl);
      var1.append(", maxTtl=");
      var1.append(this.maxTtl);
      var1.append(", negativeTtl=");
      var1.append(this.negativeTtl);
      var1.append(", cached resolved hostname=");
      var1.append(this.resolveCache.size());
      var1.append(")");
      return var1.toString();
   }

   private static final class DefaultDnsCacheEntry implements DnsCacheEntry {
      static final boolean $assertionsDisabled = false;
      private final InetAddress address;
      private final Throwable cause;
      private volatile ScheduledFuture<?> expirationFuture;
      private final String hostname;

      DefaultDnsCacheEntry(String var1, Throwable var2) {
         this.hostname = (String)ObjectUtil.checkNotNull(var1, "hostname");
         this.cause = (Throwable)ObjectUtil.checkNotNull(var2, "cause");
         this.address = null;
      }

      DefaultDnsCacheEntry(String var1, InetAddress var2) {
         this.hostname = (String)ObjectUtil.checkNotNull(var1, "hostname");
         this.address = (InetAddress)ObjectUtil.checkNotNull(var2, "address");
         this.cause = null;
      }

      public InetAddress address() {
         return this.address;
      }

      void cancelExpiration() {
         ScheduledFuture var1 = this.expirationFuture;
         if (var1 != null) {
            var1.cancel(false);
         }

      }

      public Throwable cause() {
         return this.cause;
      }

      String hostname() {
         return this.hostname;
      }

      void scheduleExpiration(EventLoop var1, Runnable var2, long var3, TimeUnit var5) {
         this.expirationFuture = var1.schedule(var2, var3, var5);
      }

      public String toString() {
         if (this.cause != null) {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.hostname);
            var1.append('/');
            var1.append(this.cause);
            return var1.toString();
         } else {
            return this.address.toString();
         }
      }
   }

   private static final class Entries extends AtomicReference<List<DefaultDnsCacheEntry>> {
      static final boolean $assertionsDisabled = false;

      Entries(DefaultDnsCacheEntry var1) {
         super(Collections.singletonList(var1));
      }

      private static void cancelExpiration(List<DefaultDnsCacheEntry> var0) {
         int var2 = var0.size();

         for(int var1 = 0; var1 < var2; ++var1) {
            ((DefaultDnsCacheEntry)var0.get(var1)).cancelExpiration();
         }

      }

      void add(DefaultDnsCacheEntry var1) {
         if (var1.cause() != null) {
            cancelExpiration((List)this.getAndSet(Collections.singletonList(var1)));
         } else {
            while(true) {
               while(true) {
                  List var2 = (List)this.get();
                  if (!var2.isEmpty()) {
                     DefaultDnsCacheEntry var3 = (DefaultDnsCacheEntry)var2.get(0);
                     if (var3.cause() != null) {
                        if (this.compareAndSet(var2, Collections.singletonList(var1))) {
                           var3.cancelExpiration();
                           return;
                        }
                     } else {
                        ArrayList var4 = new ArrayList(var2.size() + 1);
                        var4.addAll(var2);
                        var4.add(var1);
                        if (this.compareAndSet(var2, var4)) {
                           return;
                        }
                     }
                  } else if (this.compareAndSet(var2, Collections.singletonList(var1))) {
                     return;
                  }
               }
            }
         }
      }

      boolean clearAndCancel() {
         List var1 = (List)this.getAndSet(Collections.emptyList());
         if (var1.isEmpty()) {
            return false;
         } else {
            cancelExpiration(var1);
            return true;
         }
      }
   }
}
