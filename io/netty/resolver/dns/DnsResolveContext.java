package io.netty.resolver.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.dns.DefaultDnsQuestion;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.ThrowableUtil;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

abstract class DnsResolveContext<T> {
   static final boolean $assertionsDisabled = false;
   private static final RuntimeException CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION;
   private static final RuntimeException NAME_SERVERS_EXHAUSTED_EXCEPTION;
   private static final RuntimeException NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION;
   private static final RuntimeException NXDOMAIN_QUERY_FAILED_EXCEPTION;
   private static final FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>> RELEASE_RESPONSE;
   private static final RuntimeException UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION;
   private final DnsRecord[] additionals;
   private int allowedQueries;
   private final int dnsClass;
   private final DnsRecordType[] expectedTypes;
   private List<T> finalResult;
   private final String hostname;
   private final int maxAllowedQueries;
   private final DnsServerAddressStream nameServerAddrs;
   final DnsNameResolver parent;
   private final Set<Future<AddressedEnvelope<DnsResponse, InetSocketAddress>>> queriesInProgress = Collections.newSetFromMap(new IdentityHashMap());
   private boolean triedCNAME;

   static {
      Class var0 = DnsResolveContext.class;
      RELEASE_RESPONSE = new FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>>() {
         public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> var1) {
            if (var1.isSuccess()) {
               ((AddressedEnvelope)var1.getNow()).release();
            }

         }
      };
      NXDOMAIN_QUERY_FAILED_EXCEPTION = (RuntimeException)ThrowableUtil.unknownStackTrace(new RuntimeException("No answer found and NXDOMAIN response code returned"), var0, "onResponse(..)");
      CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION = (RuntimeException)ThrowableUtil.unknownStackTrace(new RuntimeException("No matching CNAME record found"), var0, "onResponseCNAME(..)");
      NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION = (RuntimeException)ThrowableUtil.unknownStackTrace(new RuntimeException("No matching record type found"), var0, "onResponseAorAAAA(..)");
      UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION = (RuntimeException)ThrowableUtil.unknownStackTrace(new RuntimeException("Response type was unrecognized"), var0, "onResponse(..)");
      NAME_SERVERS_EXHAUSTED_EXCEPTION = (RuntimeException)ThrowableUtil.unknownStackTrace(new RuntimeException("No name servers returned an answer"), var0, "tryToFinishResolve(..)");
   }

   DnsResolveContext(DnsNameResolver var1, String var2, int var3, DnsRecordType[] var4, DnsRecord[] var5, DnsServerAddressStream var6) {
      this.parent = var1;
      this.hostname = var2;
      this.dnsClass = var3;
      this.expectedTypes = var4;
      this.additionals = var5;
      this.nameServerAddrs = (DnsServerAddressStream)ObjectUtil.checkNotNull(var6, "nameServerAddrs");
      var3 = var1.maxQueriesPerResolve();
      this.maxAllowedQueries = var3;
      this.allowedQueries = var3;
   }

   private void addNameServerToCache(AuthoritativeNameServer var1, InetAddress var2, long var3) {
      if (!var1.isRootServer()) {
         this.parent.authoritativeDnsServerCache().cache(var1.domainName(), this.additionals, var2, var3, this.parent.ch.eventLoop());
      }

   }

   private static Map<String, String> buildAliasMap(DnsResponse var0) {
      int var2 = var0.count(DnsSection.ANSWER);
      Object var3 = null;

      for(int var1 = 0; var1 < var2; ++var1) {
         DnsRecord var6 = var0.recordAt(DnsSection.ANSWER, var1);
         if (var6.type() == DnsRecordType.CNAME && var6 instanceof DnsRawRecord) {
            String var5 = decodeDomainName(((ByteBufHolder)var6).content());
            if (var5 != null) {
               Object var4 = var3;
               if (var3 == null) {
                  var4 = new HashMap(Math.min(8, var2));
               }

               ((Map)var4).put(var6.name().toLowerCase(Locale.US), var5.toLowerCase(Locale.US));
               var3 = var4;
            }
         }
      }

      if (var3 == null) {
         var3 = Collections.emptyMap();
      }

      return (Map)var3;
   }

   static String decodeDomainName(ByteBuf var0) {
      var0.markReaderIndex();

      try {
         String var1 = DefaultDnsRecordDecoder.decodeName(var0);
         return var1;
      } catch (CorruptedFrameException var4) {
      } finally {
         var0.resetReaderIndex();
      }

      return null;
   }

   private void doSearchDomainQuery(String var1, FutureListener<List<T>> var2) {
      DnsResolveContext var4 = this.newResolverContext(this.parent, var1, this.dnsClass, this.expectedTypes, this.additionals, this.nameServerAddrs);
      Promise var3 = this.parent.executor().newPromise();
      var4.internalResolve(var3);
      var3.addListener(var2);
   }

   private static AuthoritativeNameServerList extractAuthoritativeNameServers(String var0, DnsResponse var1) {
      int var3 = var1.count(DnsSection.AUTHORITY);
      if (var3 == 0) {
         return null;
      } else {
         AuthoritativeNameServerList var4 = new AuthoritativeNameServerList(var0);

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.add(var1.recordAt(DnsSection.AUTHORITY, var2));
         }

         return var4;
      }
   }

   private void finishResolve(Promise<List<T>> var1, Throwable var2) {
      if (!this.queriesInProgress.isEmpty()) {
         Iterator var5 = this.queriesInProgress.iterator();

         while(var5.hasNext()) {
            Future var4 = (Future)var5.next();
            var5.remove();
            if (!var4.cancel(false)) {
               var4.addListener(RELEASE_RESPONSE);
            }
         }
      }

      List var6 = this.finalResult;
      if (var6 != null) {
         DnsNameResolver.trySuccess(var1, var6);
      } else {
         int var3 = this.maxAllowedQueries - this.allowedQueries;
         StringBuilder var7 = new StringBuilder(64);
         var7.append("failed to resolve '");
         var7.append(this.hostname);
         var7.append('\'');
         if (var3 > 1) {
            if (var3 < this.maxAllowedQueries) {
               var7.append(" after ");
               var7.append(var3);
               var7.append(" queries ");
            } else {
               var7.append(". Exceeded max queries per resolve ");
               var7.append(this.maxAllowedQueries);
               var7.append(' ');
            }
         }

         UnknownHostException var8 = new UnknownHostException(var7.toString());
         if (var2 == null) {
            this.cache(this.hostname, this.additionals, var8);
         } else {
            var8.initCause(var2);
         }

         var1.tryFailure(var8);
      }
   }

   private void followCname(DnsQuestion var1, String var2, DnsQueryLifecycleObserver var3, Promise<List<T>> var4) {
      DnsServerAddressStream var5 = this.getNameServers(var2);

      try {
         var1 = this.newQuestion(var2, var1.type());
      } catch (Throwable var7) {
         var3.queryFailed(var7);
         PlatformDependent.throwException(var7);
         return;
      }

      this.query(var5, 0, var1, var3.queryCNAMEd(var1), var4, (Throwable)null);
   }

   private DnsServerAddressStream getNameServers(String var1) {
      DnsServerAddressStream var2 = this.getNameServersFromCache(var1);
      DnsServerAddressStream var3 = var2;
      if (var2 == null) {
         var3 = this.nameServerAddrs.duplicate();
      }

      return var3;
   }

   private DnsServerAddressStream getNameServersFromCache(String var1) {
      int var2 = var1.length();
      if (var2 == 0) {
         return null;
      } else {
         String var4 = var1;
         if (var1.charAt(var2 - 1) != '.') {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append(".");
            var4 = var6.toString();
         }

         int var3 = var4.indexOf(46);
         var2 = var3;
         var1 = var4;
         if (var3 == var4.length() - 1) {
            return null;
         } else {
            while(true) {
               var4 = var1.substring(var2 + 1);
               var3 = var4.indexOf(46);
               if (var3 <= 0 || var3 == var4.length() - 1) {
                  return null;
               }

               List var5 = this.parent.authoritativeDnsServerCache().get(var4, this.additionals);
               var2 = var3;
               var1 = var4;
               if (var5 != null) {
                  var2 = var3;
                  var1 = var4;
                  if (!var5.isEmpty()) {
                     return DnsServerAddresses.sequential((Iterable)(new DnsCacheIterable(this, var5))).stream();
                  }
               }
            }
         }
      }
   }

   private boolean handleRedirect(DnsQuestion var1, AddressedEnvelope<DnsResponse, InetSocketAddress> var2, DnsQueryLifecycleObserver var3, Promise<List<T>> var4) {
      DnsResponse var8 = (DnsResponse)var2.content();
      if (var8.count(DnsSection.ANSWER) == 0) {
         AuthoritativeNameServerList var13 = extractAuthoritativeNameServers(var1.name(), var8);
         if (var13 != null) {
            ArrayList var9 = new ArrayList(var13.size());
            int var6 = var8.count(DnsSection.ADDITIONAL);

            for(int var5 = 0; var5 < var6; ++var5) {
               DnsRecord var10 = var8.recordAt(DnsSection.ADDITIONAL, var5);
               if ((var10.type() != DnsRecordType.A || this.parent.supportsARecords()) && (var10.type() != DnsRecordType.AAAA || this.parent.supportsAAAARecords())) {
                  String var11 = var10.name();
                  AuthoritativeNameServer var7 = var13.remove(var11);
                  if (var7 != null) {
                     InetAddress var12 = DnsAddressDecoder.decodeAddress(var10, var11, this.parent.isDecodeIdn());
                     if (var12 != null) {
                        var9.add(new InetSocketAddress(var12, this.parent.dnsRedirectPort(var12)));
                        this.addNameServerToCache(var7, var12, var10.timeToLive());
                     }
                  }
               }
            }

            if (!var9.isEmpty()) {
               this.query(this.parent.uncachedRedirectDnsServerStream(var9), 0, var1, var3.queryRedirected(Collections.unmodifiableList(var9)), var4, (Throwable)null);
               return true;
            }
         }
      }

      return false;
   }

   private boolean hasNDots() {
      int var2 = this.hostname.length() - 1;

      int var1;
      for(int var3 = 0; var2 >= 0; var3 = var1) {
         var1 = var3;
         if (this.hostname.charAt(var2) == '.') {
            ++var3;
            var1 = var3;
            if (var3 >= this.parent.ndots()) {
               return true;
            }
         }

         --var2;
      }

      return false;
   }

   private void internalResolve(Promise<List<T>> var1) {
      DnsServerAddressStream var4 = this.getNameServers(this.hostname);
      int var3 = this.expectedTypes.length - 1;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (!this.query(this.hostname, this.expectedTypes[var2], var4.duplicate(), var1, (Throwable)null)) {
            return;
         }
      }

      this.query(this.hostname, this.expectedTypes[var3], var4, var1, (Throwable)null);
   }

   private DnsQuestion newQuestion(String var1, DnsRecordType var2) {
      try {
         DefaultDnsQuestion var4 = new DefaultDnsQuestion(var1, var2, this.dnsClass);
         return var4;
      } catch (IllegalArgumentException var3) {
         return null;
      }
   }

   private void onExpectedResponse(DnsQuestion var1, AddressedEnvelope<DnsResponse, InetSocketAddress> var2, DnsQueryLifecycleObserver var3, Promise<List<T>> var4) {
      DnsResponse var11 = (DnsResponse)var2.content();
      Map var12 = buildAliasMap(var11);
      int var8 = var11.count(DnsSection.ANSWER);
      int var5 = 0;

      boolean var6;
      for(var6 = false; var5 < var8; ++var5) {
         DnsRecord var13 = var11.recordAt(DnsSection.ANSWER, var5);
         DnsRecordType var10 = var13.type();
         DnsRecordType[] var15 = this.expectedTypes;
         int var9 = var15.length;
         int var7 = 0;

         boolean var18;
         while(true) {
            if (var7 >= var9) {
               var18 = false;
               break;
            }

            if (var10 == var15[var7]) {
               var18 = true;
               break;
            }

            ++var7;
         }

         if (var18) {
            String var16 = var1.name().toLowerCase(Locale.US);
            String var14 = var13.name().toLowerCase(Locale.US);
            if (!var14.equals(var16)) {
               String var19;
               do {
                  var19 = (String)var12.get(var16);
                  if (var14.equals(var19)) {
                     break;
                  }

                  var16 = var19;
               } while(var19 != null);

               if (var19 == null) {
                  continue;
               }
            }

            Object var17 = this.convertRecord(var13, this.hostname, this.additionals, this.parent.ch.eventLoop());
            if (var17 != null) {
               if (this.finalResult == null) {
                  this.finalResult = new ArrayList(8);
               }

               this.finalResult.add(var17);
               this.cache(this.hostname, this.additionals, var13, var17);
               var6 = true;
            }
         }
      }

      if (var6) {
         var3.querySucceed();
      } else {
         if (var12.isEmpty()) {
            var3.queryFailed(NO_MATCHING_RECORD_QUERY_FAILED_EXCEPTION);
         } else {
            this.onResponseCNAME(var1, var12, var3, var4);
         }

      }
   }

   private void onResponseCNAME(DnsQuestion var1, AddressedEnvelope<DnsResponse, InetSocketAddress> var2, DnsQueryLifecycleObserver var3, Promise<List<T>> var4) {
      this.onResponseCNAME(var1, buildAliasMap((DnsResponse)var2.content()), var3, var4);
   }

   private void onResponseCNAME(DnsQuestion var1, Map<String, String> var2, DnsQueryLifecycleObserver var3, Promise<List<T>> var4) {
      String var6 = var1.name().toLowerCase(Locale.US);

      boolean var5;
      String var7;
      for(var5 = false; !var2.isEmpty(); var6 = var7) {
         var7 = (String)var2.remove(var6);
         if (var7 == null) {
            break;
         }

         var5 = true;
      }

      if (var5) {
         this.followCname(var1, var6, var3, var4);
      } else {
         var3.queryFailed(CNAME_NOT_FOUND_QUERY_FAILED_EXCEPTION);
      }

   }

   private void query(DnsServerAddressStream var1, int var2, DnsQuestion var3, DnsQueryLifecycleObserver var4, Promise<List<T>> var5, Throwable var6) {
      if (var2 < var1.size() && this.allowedQueries != 0 && !var5.isCancelled()) {
         --this.allowedQueries;
         InetSocketAddress var7 = var1.next();
         ChannelPromise var9 = this.parent.ch.newPromise();
         DnsNameResolver var8 = this.parent;
         Future var10 = var8.query0(var7, var3, this.additionals, var9, var8.ch.eventLoop().newPromise());
         this.queriesInProgress.add(var10);
         var4.queryWritten(var7, var9);
         var10.addListener(new FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>>(this, var5, var4, var1, var2, var3) {
            final DnsResolveContext this$0;
            final DnsServerAddressStream val$nameServerAddrStream;
            final int val$nameServerAddrStreamIndex;
            final Promise val$promise;
            final DnsQueryLifecycleObserver val$queryLifecycleObserver;
            final DnsQuestion val$question;

            {
               this.this$0 = var1;
               this.val$promise = var2;
               this.val$queryLifecycleObserver = var3;
               this.val$nameServerAddrStream = var4;
               this.val$nameServerAddrStreamIndex = var5;
               this.val$question = var6;
            }

            public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> var1) {
               this.this$0.queriesInProgress.remove(var1);
               if (!this.val$promise.isDone() && !var1.isCancelled()) {
                  Throwable var2;
                  label87: {
                     var2 = var1.cause();
                     Throwable var10000;
                     boolean var10001;
                     if (var2 == null) {
                        label83:
                        try {
                           this.this$0.onResponse(this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex, this.val$question, (AddressedEnvelope)var1.getNow(), this.val$queryLifecycleObserver, this.val$promise);
                           break label87;
                        } catch (Throwable var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label83;
                        }
                     } else {
                        label85:
                        try {
                           this.val$queryLifecycleObserver.queryFailed(var2);
                           this.this$0.query(this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex + 1, this.val$question, this.val$promise, var2);
                           break label87;
                        } catch (Throwable var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label85;
                        }
                     }

                     Throwable var10 = var10000;
                     this.this$0.tryToFinishResolve(this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex, this.val$question, NoopDnsQueryLifecycleObserver.INSTANCE, this.val$promise, var2);
                     throw var10;
                  }

                  this.this$0.tryToFinishResolve(this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex, this.val$question, NoopDnsQueryLifecycleObserver.INSTANCE, this.val$promise, var2);
               } else {
                  this.val$queryLifecycleObserver.queryCancelled(this.this$0.allowedQueries);
                  AddressedEnvelope var9 = (AddressedEnvelope)var1.getNow();
                  if (var9 != null) {
                     var9.release();
                  }

               }
            }
         });
      } else {
         this.tryToFinishResolve(var1, var2, var3, var4, var5, var6);
      }
   }

   private void query(DnsServerAddressStream var1, int var2, DnsQuestion var3, Promise<List<T>> var4, Throwable var5) {
      this.query(var1, var2, var3, this.parent.dnsQueryLifecycleObserverFactory().newDnsQueryLifecycleObserver(var3), var4, var5);
   }

   private boolean query(String var1, DnsRecordType var2, DnsServerAddressStream var3, Promise<List<T>> var4, Throwable var5) {
      DnsQuestion var6 = this.newQuestion(var1, var2);
      if (var6 == null) {
         return false;
      } else {
         this.query(var3, 0, var6, var4, var5);
         return true;
      }
   }

   abstract void cache(String var1, DnsRecord[] var2, DnsRecord var3, T var4);

   abstract void cache(String var1, DnsRecord[] var2, UnknownHostException var3);

   abstract boolean containsExpectedResult(List<T> var1);

   abstract T convertRecord(DnsRecord var1, String var2, DnsRecord[] var3, EventLoop var4);

   abstract DnsResolveContext<T> newResolverContext(DnsNameResolver var1, String var2, int var3, DnsRecordType[] var4, DnsRecord[] var5, DnsServerAddressStream var6);

   void onResponse(DnsServerAddressStream var1, int var2, DnsQuestion var3, AddressedEnvelope<DnsResponse, InetSocketAddress> var4, DnsQueryLifecycleObserver var5, Promise<List<T>> var6) {
      label626: {
         Throwable var10000;
         label628: {
            DnsResponseCode var9;
            boolean var10001;
            label632: {
               boolean var8;
               try {
                  var9 = ((DnsResponse)var4.content()).code();
                  if (var9 != DnsResponseCode.NOERROR) {
                     break label632;
                  }

                  var8 = this.handleRedirect(var3, var4, var5, var6);
               } catch (Throwable var65) {
                  var10000 = var65;
                  var10001 = false;
                  break label628;
               }

               if (var8) {
                  ReferenceCountUtil.safeRelease(var4);
                  return;
               }

               DnsRecordType var66;
               try {
                  var66 = var3.type();
                  if (var66 == DnsRecordType.CNAME) {
                     this.onResponseCNAME(var3, var4, var5, var6);
                     break label626;
                  }
               } catch (Throwable var64) {
                  var10000 = var64;
                  var10001 = false;
                  break label628;
               }

               DnsRecordType[] var68;
               int var7;
               try {
                  var68 = this.expectedTypes;
                  var7 = var68.length;
               } catch (Throwable var61) {
                  var10000 = var61;
                  var10001 = false;
                  break label628;
               }

               for(var2 = 0; var2 < var7; ++var2) {
                  if (var66 == var68[var2]) {
                     try {
                        this.onExpectedResponse(var3, var4, var5, var6);
                     } catch (Throwable var59) {
                        var10000 = var59;
                        var10001 = false;
                        break label628;
                     }

                     ReferenceCountUtil.safeRelease(var4);
                     return;
                  }
               }

               try {
                  var5.queryFailed(UNRECOGNIZED_TYPE_QUERY_FAILED_EXCEPTION);
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label628;
               }

               ReferenceCountUtil.safeRelease(var4);
               return;
            }

            label609: {
               try {
                  if (var9 != DnsResponseCode.NXDOMAIN) {
                     this.query(var1, var2 + 1, var3, var5.queryNoAnswer(var9), var6, (Throwable)null);
                     break label609;
                  }
               } catch (Throwable var63) {
                  var10000 = var63;
                  var10001 = false;
                  break label628;
               }

               try {
                  var5.queryFailed(NXDOMAIN_QUERY_FAILED_EXCEPTION);
               } catch (Throwable var62) {
                  var10000 = var62;
                  var10001 = false;
                  break label628;
               }
            }

            ReferenceCountUtil.safeRelease(var4);
            return;
         }

         Throwable var67 = var10000;
         ReferenceCountUtil.safeRelease(var4);
         throw var67;
      }

      ReferenceCountUtil.safeRelease(var4);
   }

   void resolve(Promise<List<T>> var1) {
      String[] var4 = this.parent.searchDomains();
      if (var4.length != 0 && this.parent.ndots() != 0 && !StringUtil.endsWith(this.hostname, '.')) {
         byte var2 = this.hasNDots();
         String var3;
         if (var2 != 0) {
            var3 = this.hostname;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(this.hostname);
            var5.append('.');
            var5.append(var4[0]);
            var3 = var5.toString();
         }

         this.doSearchDomainQuery(var3, new FutureListener<List<T>>(this, var2 ^ 1, var1, var4, (boolean)var2) {
            private int searchDomainIdx;
            final DnsResolveContext this$0;
            final int val$initialSearchDomainIdx;
            final Promise val$promise;
            final String[] val$searchDomains;
            final boolean val$startWithoutSearchDomain;

            {
               this.this$0 = var1;
               this.val$initialSearchDomainIdx = var2;
               this.val$promise = var3;
               this.val$searchDomains = var4;
               this.val$startWithoutSearchDomain = var5;
               this.searchDomainIdx = var2;
            }

            public void operationComplete(Future<List<T>> var1) throws Exception {
               Throwable var3 = var1.cause();
               if (var3 == null) {
                  this.val$promise.trySuccess(var1.getNow());
               } else if (DnsNameResolver.isTransportOrTimeoutError(var3)) {
                  this.val$promise.tryFailure(new SearchDomainUnknownHostException(var3, this.this$0.hostname));
               } else if (this.searchDomainIdx < this.val$searchDomains.length) {
                  DnsResolveContext var6 = this.this$0;
                  StringBuilder var5 = new StringBuilder();
                  var5.append(this.this$0.hostname);
                  var5.append('.');
                  String[] var4 = this.val$searchDomains;
                  int var2 = this.searchDomainIdx++;
                  var5.append(var4[var2]);
                  var6.doSearchDomainQuery(var5.toString(), this);
               } else if (!this.val$startWithoutSearchDomain) {
                  this.this$0.internalResolve(this.val$promise);
               } else {
                  this.val$promise.tryFailure(new SearchDomainUnknownHostException(var3, this.this$0.hostname));
               }

            }
         });
      } else {
         this.internalResolve(var1);
      }

   }

   void tryToFinishResolve(DnsServerAddressStream var1, int var2, DnsQuestion var3, DnsQueryLifecycleObserver var4, Promise<List<T>> var5, Throwable var6) {
      if (!this.queriesInProgress.isEmpty()) {
         var4.queryCancelled(this.allowedQueries);
         List var7 = this.finalResult;
         if (var7 != null && this.containsExpectedResult(var7)) {
            this.finishResolve(var5, var6);
         }

      } else {
         if (this.finalResult == null) {
            if (var2 < var1.size()) {
               if (var4 == NoopDnsQueryLifecycleObserver.INSTANCE) {
                  this.query(var1, 1 + var2, var3, var5, var6);
               } else {
                  this.query(var1, 1 + var2, var3, var4, var5, var6);
               }

               return;
            }

            var4.queryFailed(NAME_SERVERS_EXHAUSTED_EXCEPTION);
            if (var6 == null && !this.triedCNAME) {
               this.triedCNAME = true;
               this.query(this.hostname, DnsRecordType.CNAME, this.getNameServers(this.hostname), var5, (Throwable)null);
               return;
            }
         } else {
            var4.queryCancelled(this.allowedQueries);
         }

         this.finishResolve(var5, var6);
      }
   }

   static final class AuthoritativeNameServer {
      final String domainName;
      final int dots;
      AuthoritativeNameServer next;
      final String nsName;
      boolean removed;

      AuthoritativeNameServer(int var1, String var2, String var3) {
         this.dots = var1;
         this.nsName = var3;
         this.domainName = var2;
      }

      String domainName() {
         return this.domainName;
      }

      boolean isRootServer() {
         int var1 = this.dots;
         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         return var2;
      }
   }

   private static final class AuthoritativeNameServerList {
      private int count;
      private AuthoritativeNameServer head;
      private final String questionName;

      AuthoritativeNameServerList(String var1) {
         this.questionName = var1.toLowerCase(Locale.US);
      }

      void add(DnsRecord var1) {
         if (var1.type() == DnsRecordType.NS && var1 instanceof DnsRawRecord) {
            if (this.questionName.length() < var1.name().length()) {
               return;
            }

            String var7 = var1.name().toLowerCase(Locale.US);
            int var4 = 0;
            int var3 = var7.length() - 1;

            int var5;
            for(int var2 = this.questionName.length() - 1; var3 >= 0; var4 = var5) {
               char var6 = var7.charAt(var3);
               if (this.questionName.charAt(var2) != var6) {
                  return;
               }

               var5 = var4;
               if (var6 == '.') {
                  var5 = var4 + 1;
               }

               --var3;
               --var2;
            }

            AuthoritativeNameServer var8 = this.head;
            if (var8 != null && var8.dots > var4) {
               return;
            }

            String var10 = DnsResolveContext.decodeDomainName(((ByteBufHolder)var1).content());
            if (var10 == null) {
               return;
            }

            AuthoritativeNameServer var9 = this.head;
            if (var9 != null && var9.dots >= var4) {
               if (this.head.dots == var4) {
                  for(var9 = this.head; var9.next != null; var9 = var9.next) {
                  }

                  var9.next = new AuthoritativeNameServer(var4, var7, var10);
                  ++this.count;
               }
            } else {
               this.count = 1;
               this.head = new AuthoritativeNameServer(var4, var7, var10);
            }
         }

      }

      AuthoritativeNameServer remove(String var1) {
         for(AuthoritativeNameServer var2 = this.head; var2 != null; var2 = var2.next) {
            if (!var2.removed && var2.nsName.equalsIgnoreCase(var1)) {
               var2.removed = true;
               return var2;
            }
         }

         return null;
      }

      int size() {
         return this.count;
      }
   }

   private final class DnsCacheIterable implements Iterable<InetSocketAddress> {
      private final List<? extends DnsCacheEntry> entries;
      final DnsResolveContext this$0;

      DnsCacheIterable(DnsResolveContext var1, List var2) {
         this.this$0 = var1;
         this.entries = var2;
      }

      public Iterator<InetSocketAddress> iterator() {
         return new Iterator<InetSocketAddress>(this) {
            Iterator<? extends DnsCacheEntry> entryIterator;
            final DnsCacheIterable this$1;

            {
               this.this$1 = var1;
               this.entryIterator = var1.entries.iterator();
            }

            public boolean hasNext() {
               return this.entryIterator.hasNext();
            }

            public InetSocketAddress next() {
               InetAddress var1 = ((DnsCacheEntry)this.entryIterator.next()).address();
               return new InetSocketAddress(var1, this.this$1.this$0.parent.dnsRedirectPort(var1));
            }

            public void remove() {
               this.entryIterator.remove();
            }
         };
      }
   }

   private static final class SearchDomainUnknownHostException extends UnknownHostException {
      private static final long serialVersionUID = -8573510133644997085L;

      SearchDomainUnknownHostException(Throwable var1, String var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Search domain query failed. Original hostname: '");
         var3.append(var2);
         var3.append("' ");
         var3.append(var1.getMessage());
         super(var3.toString());
         this.setStackTrace(var1.getStackTrace());
         this.initCause(var1.getCause());
      }

      public Throwable fillInStackTrace() {
         return this;
      }
   }
}
