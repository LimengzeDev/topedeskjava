package io.netty.resolver.dns;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.FixedRecvByteBufAllocator;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.handler.codec.dns.DatagramDnsQueryEncoder;
import io.netty.handler.codec.dns.DatagramDnsResponse;
import io.netty.handler.codec.dns.DatagramDnsResponseDecoder;
import io.netty.handler.codec.dns.DefaultDnsRawRecord;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.resolver.HostsFileEntriesResolver;
import io.netty.resolver.InetNameResolver;
import io.netty.resolver.ResolvedAddressTypes;
import io.netty.util.NetUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class DnsNameResolver extends InetNameResolver {
   static final boolean $assertionsDisabled = false;
   private static final DatagramDnsResponseDecoder DECODER;
   private static final int DEFAULT_NDOTS;
   static final ResolvedAddressTypes DEFAULT_RESOLVE_ADDRESS_TYPES;
   static final String[] DEFAULT_SEARCH_DOMAINS;
   private static final DnsRecord[] EMPTY_ADDITIONALS = new DnsRecord[0];
   private static final DatagramDnsQueryEncoder ENCODER;
   private static final InternetProtocolFamily[] IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
   private static final DnsRecordType[] IPV4_ONLY_RESOLVED_RECORD_TYPES;
   private static final InternetProtocolFamily[] IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
   private static final DnsRecordType[] IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
   private static final InternetProtocolFamily[] IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
   private static final DnsRecordType[] IPV6_ONLY_RESOLVED_RECORD_TYPES;
   private static final InternetProtocolFamily[] IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
   private static final DnsRecordType[] IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
   private static final String LOCALHOST = "localhost";
   private static final InetAddress LOCALHOST_ADDRESS;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DnsNameResolver.class);
   private final DnsCache authoritativeDnsServerCache;
   final DatagramChannel ch;
   final Future<Channel> channelFuture;
   private final boolean decodeIdn;
   private final DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory;
   private final DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
   private final HostsFileEntriesResolver hostsFileEntriesResolver;
   private final int maxPayloadSize;
   private final int maxQueriesPerResolve;
   private final FastThreadLocal<DnsServerAddressStream> nameServerAddrStream = new FastThreadLocal<DnsServerAddressStream>(this) {
      final DnsNameResolver this$0;

      {
         this.this$0 = var1;
      }

      protected DnsServerAddressStream initialValue() throws Exception {
         return this.this$0.dnsServerAddressStreamProvider.nameServerAddressStream("");
      }
   };
   private final int ndots;
   private final boolean optResourceEnabled;
   private final InternetProtocolFamily preferredAddressType;
   final DnsQueryContextManager queryContextManager = new DnsQueryContextManager();
   private final long queryTimeoutMillis;
   private final boolean recursionDesired;
   private final DnsCache resolveCache;
   private final DnsRecordType[] resolveRecordTypes;
   private final ResolvedAddressTypes resolvedAddressTypes;
   private final InternetProtocolFamily[] resolvedInternetProtocolFamilies;
   private final String[] searchDomains;
   private final boolean supportsAAAARecords;
   private final boolean supportsARecords;

   static {
      byte var1 = 1;
      IPV4_ONLY_RESOLVED_RECORD_TYPES = new DnsRecordType[]{DnsRecordType.A};
      IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{InternetProtocolFamily.IPv4};
      IPV4_PREFERRED_RESOLVED_RECORD_TYPES = new DnsRecordType[]{DnsRecordType.A, DnsRecordType.AAAA};
      IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{InternetProtocolFamily.IPv4, InternetProtocolFamily.IPv6};
      IPV6_ONLY_RESOLVED_RECORD_TYPES = new DnsRecordType[]{DnsRecordType.AAAA};
      IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{InternetProtocolFamily.IPv6};
      IPV6_PREFERRED_RESOLVED_RECORD_TYPES = new DnsRecordType[]{DnsRecordType.AAAA, DnsRecordType.A};
      IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = new InternetProtocolFamily[]{InternetProtocolFamily.IPv6, InternetProtocolFamily.IPv4};
      if (NetUtil.isIpV4StackPreferred()) {
         DEFAULT_RESOLVE_ADDRESS_TYPES = ResolvedAddressTypes.IPV4_ONLY;
         LOCALHOST_ADDRESS = NetUtil.LOCALHOST4;
      } else if (NetUtil.isIpV6AddressesPreferred()) {
         DEFAULT_RESOLVE_ADDRESS_TYPES = ResolvedAddressTypes.IPV6_PREFERRED;
         LOCALHOST_ADDRESS = NetUtil.LOCALHOST6;
      } else {
         DEFAULT_RESOLVE_ADDRESS_TYPES = ResolvedAddressTypes.IPV4_PREFERRED;
         LOCALHOST_ADDRESS = NetUtil.LOCALHOST4;
      }

      String[] var2;
      try {
         Class var3 = Class.forName("sun.net.dns.ResolverConfiguration");
         Method var6 = var3.getMethod("open");
         List var7 = (List)var3.getMethod("searchlist").invoke(var6.invoke((Object)null));
         var2 = (String[])var7.toArray(new String[var7.size()]);
      } catch (Exception var5) {
         var2 = EmptyArrays.EMPTY_STRINGS;
      }

      DEFAULT_SEARCH_DOMAINS = var2;

      int var0;
      try {
         var0 = UnixResolverDnsServerAddressStreamProvider.parseEtcResolverFirstNdots();
      } catch (Exception var4) {
         var0 = var1;
      }

      DEFAULT_NDOTS = var0;
      DECODER = new DatagramDnsResponseDecoder();
      ENCODER = new DatagramDnsQueryEncoder();
   }

   public DnsNameResolver(EventLoop var1, ChannelFactory<? extends DatagramChannel> var2, DnsCache var3, DnsCache var4, DnsQueryLifecycleObserverFactory var5, long var6, ResolvedAddressTypes var8, boolean var9, int var10, boolean var11, int var12, boolean var13, HostsFileEntriesResolver var14, DnsServerAddressStreamProvider var15, String[] var16, int var17, boolean var18) {
      super(var1);
      this.queryTimeoutMillis = ObjectUtil.checkPositive(var6, "queryTimeoutMillis");
      ResolvedAddressTypes var19;
      if (var8 != null) {
         var19 = var8;
      } else {
         var19 = DEFAULT_RESOLVE_ADDRESS_TYPES;
      }

      this.resolvedAddressTypes = var19;
      this.recursionDesired = var9;
      this.maxQueriesPerResolve = ObjectUtil.checkPositive(var10, "maxQueriesPerResolve");
      this.maxPayloadSize = ObjectUtil.checkPositive(var12, "maxPayloadSize");
      this.optResourceEnabled = var13;
      this.hostsFileEntriesResolver = (HostsFileEntriesResolver)ObjectUtil.checkNotNull(var14, "hostsFileEntriesResolver");
      this.dnsServerAddressStreamProvider = (DnsServerAddressStreamProvider)ObjectUtil.checkNotNull(var15, "dnsServerAddressStreamProvider");
      this.resolveCache = (DnsCache)ObjectUtil.checkNotNull(var3, "resolveCache");
      this.authoritativeDnsServerCache = (DnsCache)ObjectUtil.checkNotNull(var4, "authoritativeDnsServerCache");
      Object var20;
      if (var11) {
         if (var5 instanceof NoopDnsQueryLifecycleObserverFactory) {
            var20 = new TraceDnsQueryLifeCycleObserverFactory();
         } else {
            var20 = new BiDnsQueryLifecycleObserverFactory(new TraceDnsQueryLifeCycleObserverFactory(), var5);
         }
      } else {
         var20 = (DnsQueryLifecycleObserverFactory)ObjectUtil.checkNotNull(var5, "dnsQueryLifecycleObserverFactory");
      }

      this.dnsQueryLifecycleObserverFactory = (DnsQueryLifecycleObserverFactory)var20;
      String[] var22;
      if (var16 != null) {
         var22 = (String[])var16.clone();
      } else {
         var22 = DEFAULT_SEARCH_DOMAINS;
      }

      this.searchDomains = var22;
      if (var17 >= 0) {
         var10 = var17;
      } else {
         var10 = DEFAULT_NDOTS;
      }

      this.ndots = var10;
      this.decodeIdn = var18;
      var10 = null.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[var19.ordinal()];
      if (var10 != 1) {
         if (var10 != 2) {
            if (var10 != 3) {
               if (var10 != 4) {
                  StringBuilder var23 = new StringBuilder();
                  var23.append("Unknown ResolvedAddressTypes ");
                  var23.append(var8);
                  throw new IllegalArgumentException(var23.toString());
               }

               this.supportsAAAARecords = true;
               this.supportsARecords = true;
               this.resolveRecordTypes = IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
               this.resolvedInternetProtocolFamilies = IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
               this.preferredAddressType = InternetProtocolFamily.IPv6;
            } else {
               this.supportsAAAARecords = true;
               this.supportsARecords = false;
               this.resolveRecordTypes = IPV6_ONLY_RESOLVED_RECORD_TYPES;
               this.resolvedInternetProtocolFamilies = IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
               this.preferredAddressType = InternetProtocolFamily.IPv6;
            }
         } else {
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
            this.preferredAddressType = InternetProtocolFamily.IPv4;
         }
      } else {
         this.supportsAAAARecords = false;
         this.supportsARecords = true;
         this.resolveRecordTypes = IPV4_ONLY_RESOLVED_RECORD_TYPES;
         this.resolvedInternetProtocolFamilies = IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
         this.preferredAddressType = InternetProtocolFamily.IPv4;
      }

      Bootstrap var24 = new Bootstrap();
      var24.group(this.executor());
      var24.channelFactory(var2);
      var24.option(ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION, true);
      DnsResponseHandler var21 = new DnsResponseHandler(this, this.executor().newPromise());
      var24.handler(new ChannelInitializer<DatagramChannel>(this, var21) {
         final DnsNameResolver this$0;
         final DnsResponseHandler val$responseHandler;

         {
            this.this$0 = var1;
            this.val$responseHandler = var2;
         }

         protected void initChannel(DatagramChannel var1) throws Exception {
            var1.pipeline().addLast(DnsNameResolver.DECODER, DnsNameResolver.ENCODER, this.val$responseHandler);
         }
      });
      this.channelFuture = var21.channelActivePromise;
      DatagramChannel var25 = (DatagramChannel)var24.register().channel();
      this.ch = var25;
      var25.config().setRecvByteBufAllocator(new FixedRecvByteBufAllocator(var12));
      var25.closeFuture().addListener(new ChannelFutureListener(this, var3) {
         final DnsNameResolver this$0;
         final DnsCache val$resolveCache;

         {
            this.this$0 = var1;
            this.val$resolveCache = var2;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.val$resolveCache.clear();
         }
      });
   }

   private static Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> cast(Promise<?> var0) {
      return var0;
   }

   private boolean doResolveAllCached(String var1, DnsRecord[] var2, Promise<List<InetAddress>> var3, DnsCache var4) {
      List var15 = var4.get(var1, var2);
      if (var15 != null && !var15.isEmpty()) {
         Throwable var12 = ((DnsCacheEntry)var15.get(0)).cause();
         if (var12 != null) {
            tryFailure(var3, var12);
            return true;
         } else {
            ArrayList var13 = null;
            int var7 = var15.size();
            InternetProtocolFamily[] var9 = this.resolvedInternetProtocolFamilies;
            int var8 = var9.length;

            for(int var5 = 0; var5 < var8; ++var5) {
               InternetProtocolFamily var10 = var9[var5];

               ArrayList var14;
               for(int var6 = 0; var6 < var7; var13 = var14) {
                  DnsCacheEntry var11 = (DnsCacheEntry)var15.get(var6);
                  var14 = var13;
                  if (var10.addressType().isInstance(var11.address())) {
                     var14 = var13;
                     if (var13 == null) {
                        var14 = new ArrayList(var7);
                     }

                     var14.add(var11.address());
                  }

                  ++var6;
               }
            }

            if (var13 != null) {
               trySuccess(var3, var13);
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void doResolveAllUncached(String var1, DnsRecord[] var2, Promise<List<InetAddress>> var3, DnsCache var4) {
      (new DnsAddressResolveContext(this, var1, var2, this.dnsServerAddressStreamProvider.nameServerAddressStream(var1), var4)).resolve(var3);
   }

   private boolean doResolveCached(String var1, DnsRecord[] var2, Promise<InetAddress> var3, DnsCache var4) {
      List var10 = var4.get(var1, var2);
      if (var10 != null && !var10.isEmpty()) {
         Throwable var11 = ((DnsCacheEntry)var10.get(0)).cause();
         if (var11 != null) {
            tryFailure(var3, var11);
            return true;
         } else {
            int var7 = var10.size();
            InternetProtocolFamily[] var9 = this.resolvedInternetProtocolFamilies;
            int var8 = var9.length;

            for(int var5 = 0; var5 < var8; ++var5) {
               InternetProtocolFamily var12 = var9[var5];

               for(int var6 = 0; var6 < var7; ++var6) {
                  DnsCacheEntry var13 = (DnsCacheEntry)var10.get(var6);
                  if (var12.addressType().isInstance(var13.address())) {
                     trySuccess(var3, var13.address());
                     return true;
                  }
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void doResolveUncached(String var1, DnsRecord[] var2, Promise<InetAddress> var3, DnsCache var4) {
      Promise var5 = this.executor().newPromise();
      this.doResolveAllUncached(var1, var2, var5, var4);
      var5.addListener(new FutureListener<List<InetAddress>>(this, var3) {
         final DnsNameResolver this$0;
         final Promise val$promise;

         {
            this.this$0 = var1;
            this.val$promise = var2;
         }

         public void operationComplete(Future<List<InetAddress>> var1) {
            if (var1.isSuccess()) {
               DnsNameResolver.trySuccess(this.val$promise, ((List)var1.getNow()).get(0));
            } else {
               DnsNameResolver.tryFailure(this.val$promise, var1.cause());
            }

         }
      });
   }

   private static String hostname(String var0) {
      String var2 = IDN.toASCII(var0);
      String var1 = var2;
      if (StringUtil.endsWith(var0, '.')) {
         var1 = var2;
         if (!StringUtil.endsWith(var2, '.')) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var2);
            var3.append(".");
            var1 = var3.toString();
         }
      }

      return var1;
   }

   public static boolean isTimeoutError(Throwable var0) {
      boolean var1;
      if (var0 != null && var0.getCause() instanceof DnsNameResolverTimeoutException) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isTransportOrTimeoutError(Throwable var0) {
      boolean var1;
      if (var0 != null && var0.getCause() instanceof DnsNameResolverException) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private InetAddress loopbackAddress() {
      return this.preferredAddressType().localhost();
   }

   private InetSocketAddress nextNameServerAddress() {
      return ((DnsServerAddressStream)this.nameServerAddrStream.get()).next();
   }

   private Future<List<DnsRecord>> resolveAll(DnsQuestion var1, DnsRecord[] var2, Promise<List<DnsRecord>> var3) {
      ObjectUtil.checkNotNull(var1, "question");
      ObjectUtil.checkNotNull(var3, "promise");
      DnsRecordType var6 = var1.type();
      String var5 = var1.name();
      if (var6 == DnsRecordType.A || var6 == DnsRecordType.AAAA) {
         InetAddress var4 = this.resolveHostsFileEntry(var5);
         if (var4 != null) {
            ByteBuf var7;
            label24: {
               if (var4 instanceof Inet4Address) {
                  if (var6 == DnsRecordType.A) {
                     var7 = Unpooled.wrappedBuffer(var4.getAddress());
                     break label24;
                  }
               } else if (var4 instanceof Inet6Address && var6 == DnsRecordType.AAAA) {
                  var7 = Unpooled.wrappedBuffer(var4.getAddress());
                  break label24;
               }

               var7 = null;
            }

            if (var7 != null) {
               trySuccess(var3, Collections.singletonList(new DefaultDnsRawRecord(var5, var6, 86400L, var7)));
               return var3;
            }
         }
      }

      (new DnsRecordResolveContext(this, var1, var2, this.dnsServerAddressStreamProvider.nameServerAddressStream(var5))).resolve(var3);
      return var3;
   }

   private InetAddress resolveHostsFileEntry(String var1) {
      HostsFileEntriesResolver var2 = this.hostsFileEntriesResolver;
      if (var2 == null) {
         return null;
      } else {
         InetAddress var3 = var2.address(var1, this.resolvedAddressTypes);
         return var3 == null && PlatformDependent.isWindows() && "localhost".equalsIgnoreCase(var1) ? LOCALHOST_ADDRESS : var3;
      }
   }

   private static DnsRecord[] toArray(Iterable<DnsRecord> var0, boolean var1) {
      ObjectUtil.checkNotNull(var0, "additionals");
      if (var0 instanceof Collection) {
         Collection var6 = (Collection)var0;
         Iterator var5 = var0.iterator();

         while(var5.hasNext()) {
            validateAdditional((DnsRecord)var5.next(), var1);
         }

         return (DnsRecord[])var6.toArray(new DnsRecord[var6.size()]);
      } else {
         Iterator var3 = var0.iterator();
         if (!var3.hasNext()) {
            return EMPTY_ADDITIONALS;
         } else {
            ArrayList var4 = new ArrayList();

            do {
               DnsRecord var2 = (DnsRecord)var3.next();
               validateAdditional(var2, var1);
               var4.add(var2);
            } while(var3.hasNext());

            return (DnsRecord[])var4.toArray(new DnsRecord[var4.size()]);
         }
      }
   }

   private static void tryFailure(Promise<?> var0, Throwable var1) {
      if (!var0.tryFailure(var1)) {
         logger.warn("Failed to notify failure to a promise: {}", var0, var1);
      }

   }

   static <T> void trySuccess(Promise<T> var0, T var1) {
      if (!var0.trySuccess(var1)) {
         logger.warn("Failed to notify success ({}) to a promise: {}", var1, var0);
      }

   }

   private static void validateAdditional(DnsRecord var0, boolean var1) {
      ObjectUtil.checkNotNull(var0, "record");
      if (var1 && var0 instanceof DnsRawRecord) {
         StringBuilder var2 = new StringBuilder();
         var2.append("DnsRawRecord implementations not allowed: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public DnsCache authoritativeDnsServerCache() {
      return this.authoritativeDnsServerCache;
   }

   public void close() {
      if (this.ch.isOpen()) {
         this.ch.close();
      }

   }

   final DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory() {
      return this.dnsQueryLifecycleObserverFactory;
   }

   int dnsRedirectPort(InetAddress var1) {
      return 53;
   }

   protected void doResolve(String var1, Promise<InetAddress> var2) throws Exception {
      this.doResolve(var1, EMPTY_ADDITIONALS, var2, this.resolveCache);
   }

   protected void doResolve(String var1, DnsRecord[] var2, Promise<InetAddress> var3, DnsCache var4) throws Exception {
      if (var1 != null && !var1.isEmpty()) {
         byte[] var5 = NetUtil.createByteArrayFromIpAddressString(var1);
         if (var5 != null) {
            var3.setSuccess(InetAddress.getByAddress(var5));
         } else {
            String var6 = hostname(var1);
            InetAddress var7 = this.resolveHostsFileEntry(var6);
            if (var7 != null) {
               var3.setSuccess(var7);
            } else {
               if (!this.doResolveCached(var6, var2, var3, var4)) {
                  this.doResolveUncached(var6, var2, var3, var4);
               }

            }
         }
      } else {
         var3.setSuccess(this.loopbackAddress());
      }
   }

   protected void doResolveAll(String var1, Promise<List<InetAddress>> var2) throws Exception {
      this.doResolveAll(var1, EMPTY_ADDITIONALS, var2, this.resolveCache);
   }

   protected void doResolveAll(String var1, DnsRecord[] var2, Promise<List<InetAddress>> var3, DnsCache var4) throws Exception {
      if (var1 != null && !var1.isEmpty()) {
         byte[] var5 = NetUtil.createByteArrayFromIpAddressString(var1);
         if (var5 != null) {
            var3.setSuccess(Collections.singletonList(InetAddress.getByAddress(var5)));
         } else {
            var1 = hostname(var1);
            InetAddress var6 = this.resolveHostsFileEntry(var1);
            if (var6 != null) {
               var3.setSuccess(Collections.singletonList(var6));
            } else {
               if (!this.doResolveAllCached(var1, var2, var3, var4)) {
                  this.doResolveAllUncached(var1, var2, var3, var4);
               }

            }
         }
      } else {
         var3.setSuccess(Collections.singletonList(this.loopbackAddress()));
      }
   }

   protected EventLoop executor() {
      return (EventLoop)super.executor();
   }

   public HostsFileEntriesResolver hostsFileEntriesResolver() {
      return this.hostsFileEntriesResolver;
   }

   final boolean isDecodeIdn() {
      return this.decodeIdn;
   }

   public boolean isOptResourceEnabled() {
      return this.optResourceEnabled;
   }

   public boolean isRecursionDesired() {
      return this.recursionDesired;
   }

   public int maxPayloadSize() {
      return this.maxPayloadSize;
   }

   public int maxQueriesPerResolve() {
      return this.maxQueriesPerResolve;
   }

   final int ndots() {
      return this.ndots;
   }

   final InternetProtocolFamily preferredAddressType() {
      return this.preferredAddressType;
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion var1) {
      return this.query(this.nextNameServerAddress(), var1);
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion var1, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> var2) {
      return this.query(this.nextNameServerAddress(), var1, Collections.emptyList(), var2);
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(DnsQuestion var1, Iterable<DnsRecord> var2) {
      return this.query(this.nextNameServerAddress(), var1, var2);
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress var1, DnsQuestion var2) {
      return this.query0(var1, var2, EMPTY_ADDITIONALS, this.ch.eventLoop().newPromise());
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress var1, DnsQuestion var2, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> var3) {
      return this.query0(var1, var2, EMPTY_ADDITIONALS, var3);
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress var1, DnsQuestion var2, Iterable<DnsRecord> var3) {
      return this.query0(var1, var2, toArray(var3, false), this.ch.eventLoop().newPromise());
   }

   public Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query(InetSocketAddress var1, DnsQuestion var2, Iterable<DnsRecord> var3, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> var4) {
      return this.query0(var1, var2, toArray(var3, false), var4);
   }

   final Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query0(InetSocketAddress var1, DnsQuestion var2, DnsRecord[] var3, ChannelPromise var4, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> var5) {
      var5 = cast((Promise)ObjectUtil.checkNotNull(var5, "promise"));

      try {
         DnsQueryContext var6 = new DnsQueryContext(this, var1, var2, var3, var5);
         var6.query(var4);
         return var5;
      } catch (Exception var7) {
         return var5.setFailure(var7);
      }
   }

   final Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> query0(InetSocketAddress var1, DnsQuestion var2, DnsRecord[] var3, Promise<AddressedEnvelope<? extends DnsResponse, InetSocketAddress>> var4) {
      return this.query0(var1, var2, var3, this.ch.newPromise(), var4);
   }

   public long queryTimeoutMillis() {
      return this.queryTimeoutMillis;
   }

   public final Future<InetAddress> resolve(String var1, Iterable<DnsRecord> var2) {
      return this.resolve(var1, var2, this.executor().newPromise());
   }

   public final Future<InetAddress> resolve(String var1, Iterable<DnsRecord> var2, Promise<InetAddress> var3) {
      ObjectUtil.checkNotNull(var3, "promise");
      DnsRecord[] var5 = toArray(var2, true);

      try {
         this.doResolve(var1, var5, var3, this.resolveCache);
         return var3;
      } catch (Exception var4) {
         return var3.setFailure(var4);
      }
   }

   public final Future<List<DnsRecord>> resolveAll(DnsQuestion var1) {
      return this.resolveAll(var1, EMPTY_ADDITIONALS, this.executor().newPromise());
   }

   public final Future<List<DnsRecord>> resolveAll(DnsQuestion var1, Iterable<DnsRecord> var2) {
      return this.resolveAll(var1, var2, this.executor().newPromise());
   }

   public final Future<List<DnsRecord>> resolveAll(DnsQuestion var1, Iterable<DnsRecord> var2, Promise<List<DnsRecord>> var3) {
      return this.resolveAll(var1, toArray(var2, true), var3);
   }

   public final Future<List<InetAddress>> resolveAll(String var1, Iterable<DnsRecord> var2) {
      return this.resolveAll(var1, var2, this.executor().newPromise());
   }

   public final Future<List<InetAddress>> resolveAll(String var1, Iterable<DnsRecord> var2, Promise<List<InetAddress>> var3) {
      ObjectUtil.checkNotNull(var3, "promise");
      DnsRecord[] var5 = toArray(var2, true);

      try {
         this.doResolveAll(var1, var5, var3, this.resolveCache);
         return var3;
      } catch (Exception var4) {
         return var3.setFailure(var4);
      }
   }

   public DnsCache resolveCache() {
      return this.resolveCache;
   }

   final DnsRecordType[] resolveRecordTypes() {
      return this.resolveRecordTypes;
   }

   public ResolvedAddressTypes resolvedAddressTypes() {
      return this.resolvedAddressTypes;
   }

   InternetProtocolFamily[] resolvedInternetProtocolFamiliesUnsafe() {
      return this.resolvedInternetProtocolFamilies;
   }

   final String[] searchDomains() {
      return this.searchDomains;
   }

   final boolean supportsAAAARecords() {
      return this.supportsAAAARecords;
   }

   final boolean supportsARecords() {
      return this.supportsARecords;
   }

   protected DnsServerAddressStream uncachedRedirectDnsServerStream(List<InetSocketAddress> var1) {
      return DnsServerAddresses.sequential((Iterable)var1).stream();
   }

   private final class DnsResponseHandler extends ChannelInboundHandlerAdapter {
      private final Promise<Channel> channelActivePromise;
      final DnsNameResolver this$0;

      DnsResponseHandler(DnsNameResolver var1, Promise var2) {
         this.this$0 = var1;
         this.channelActivePromise = var2;
      }

      public void channelActive(ChannelHandlerContext var1) throws Exception {
         super.channelActive(var1);
         this.channelActivePromise.setSuccess(var1.channel());
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         Throwable var10000;
         label175: {
            boolean var10001;
            int var3;
            DatagramDnsResponse var25;
            try {
               var25 = (DatagramDnsResponse)var2;
               var3 = var25.id();
               if (DnsNameResolver.logger.isDebugEnabled()) {
                  DnsNameResolver.logger.debug("{} RECEIVED: [{}: {}], {}", this.this$0.ch, var3, var25.sender(), var25);
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label175;
            }

            DnsQueryContext var4;
            try {
               var4 = this.this$0.queryContextManager.get(var25.sender(), var3);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label175;
            }

            if (var4 == null) {
               label163: {
                  try {
                     DnsNameResolver.logger.warn("{} Received a DNS response with an unknown ID: {}", this.this$0.ch, var3);
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label163;
                  }

                  ReferenceCountUtil.safeRelease(var2);
                  return;
               }
            } else {
               label166: {
                  try {
                     var4.finish(var25);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label166;
                  }

                  ReferenceCountUtil.safeRelease(var2);
                  return;
               }
            }
         }

         Throwable var26 = var10000;
         ReferenceCountUtil.safeRelease(var2);
         throw var26;
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
         DnsNameResolver.logger.warn("{} Unexpected exception: ", this.this$0.ch, var2);
      }
   }
}
