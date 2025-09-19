package io.netty.resolver.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord;
import io.netty.handler.codec.dns.DatagramDnsQuery;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;

final class DnsQueryContext {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DnsQueryContext.class);
   private final DnsRecord[] additionals;
   private final int id;
   private final InetSocketAddress nameServerAddr;
   private final DnsRecord optResource;
   private final DnsNameResolver parent;
   private final Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise;
   private final DnsQuestion question;
   private final boolean recursionDesired;
   private volatile ScheduledFuture<?> timeoutFuture;

   DnsQueryContext(DnsNameResolver var1, InetSocketAddress var2, DnsQuestion var3, DnsRecord[] var4, Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> var5) {
      this.parent = (DnsNameResolver)ObjectUtil.checkNotNull(var1, "parent");
      this.nameServerAddr = (InetSocketAddress)ObjectUtil.checkNotNull(var2, "nameServerAddr");
      this.question = (DnsQuestion)ObjectUtil.checkNotNull(var3, "question");
      this.additionals = (DnsRecord[])ObjectUtil.checkNotNull(var4, "additionals");
      this.promise = (Promise)ObjectUtil.checkNotNull(var5, "promise");
      this.recursionDesired = var1.isRecursionDesired();
      this.id = var1.queryContextManager.add(this);
      if (var1.isOptResourceEnabled()) {
         this.optResource = new AbstractDnsOptPseudoRrRecord(this, var1.maxPayloadSize(), 0, 0) {
            final DnsQueryContext this$0;

            {
               this.this$0 = var1;
            }
         };
      } else {
         this.optResource = null;
      }

   }

   private void onQueryWriteCompletion(ChannelFuture var1) {
      if (!var1.isSuccess()) {
         this.setFailure("failed to send a query", var1.cause());
      } else {
         long var2 = this.parent.queryTimeoutMillis();
         if (var2 > 0L) {
            this.timeoutFuture = this.parent.ch.eventLoop().schedule(new Runnable(this, var2) {
               final DnsQueryContext this$0;
               final long val$queryTimeoutMillis;

               {
                  this.this$0 = var1;
                  this.val$queryTimeoutMillis = var2;
               }

               public void run() {
                  if (!this.this$0.promise.isDone()) {
                     DnsQueryContext var2 = this.this$0;
                     StringBuilder var1 = new StringBuilder();
                     var1.append("query timed out after ");
                     var1.append(this.val$queryTimeoutMillis);
                     var1.append(" milliseconds");
                     var2.setFailure(var1.toString(), (Throwable)null);
                  }
               }
            }, var2, TimeUnit.MILLISECONDS);
         }

      }
   }

   private void sendQuery(DnsQuery var1, ChannelPromise var2) {
      if (this.parent.channelFuture.isDone()) {
         this.writeQuery(var1, var2);
      } else {
         this.parent.channelFuture.addListener(new GenericFutureListener<Future<? super Channel>>(this, var1, var2) {
            final DnsQueryContext this$0;
            final DnsQuery val$query;
            final ChannelPromise val$writePromise;

            {
               this.this$0 = var1;
               this.val$query = var2;
               this.val$writePromise = var3;
            }

            public void operationComplete(Future<? super Channel> var1) throws Exception {
               if (var1.isSuccess()) {
                  this.this$0.writeQuery(this.val$query, this.val$writePromise);
               } else {
                  Throwable var2 = var1.cause();
                  this.this$0.promise.tryFailure(var2);
                  this.val$writePromise.setFailure(var2);
               }

            }
         });
      }

   }

   private void setFailure(String var1, Throwable var2) {
      InetSocketAddress var3 = this.nameServerAddr();
      this.parent.queryContextManager.remove(var3, this.id);
      StringBuilder var4 = new StringBuilder(var1.length() + 64);
      var4.append('[');
      var4.append(var3);
      var4.append("] ");
      var4.append(var1);
      var4.append(" (no stack trace available)");
      Object var5;
      if (var2 == null) {
         var5 = new DnsNameResolverTimeoutException(var3, this.question(), var4.toString());
      } else {
         var5 = new DnsNameResolverException(var3, this.question(), var4.toString(), var2);
      }

      this.promise.tryFailure((Throwable)var5);
   }

   private void setSuccess(AddressedEnvelope<? extends DnsResponse, InetSocketAddress> var1) {
      this.parent.queryContextManager.remove(this.nameServerAddr(), this.id);
      ScheduledFuture var2 = this.timeoutFuture;
      if (var2 != null) {
         var2.cancel(false);
      }

      Promise var3 = this.promise;
      if (var3.setUncancellable() && !var3.trySuccess(var1.retain())) {
         var1.release();
      }

   }

   private void writeQuery(DnsQuery var1, ChannelPromise var2) {
      ChannelFuture var3 = this.parent.ch.writeAndFlush(var1, var2);
      if (var3.isDone()) {
         this.onQueryWriteCompletion(var3);
      } else {
         var3.addListener(new ChannelFutureListener(this, var3) {
            final DnsQueryContext this$0;
            final ChannelFuture val$writeFuture;

            {
               this.this$0 = var1;
               this.val$writeFuture = var2;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               this.this$0.onQueryWriteCompletion(this.val$writeFuture);
            }
         });
      }

   }

   void finish(AddressedEnvelope<? extends DnsResponse, InetSocketAddress> var1) {
      DnsResponse var2 = (DnsResponse)var1.content();
      if (var2.count(DnsSection.QUESTION) != 1) {
         logger.warn("Received a DNS response with invalid number of questions: {}", (Object)var1);
      } else if (!this.question().equals(var2.recordAt(DnsSection.QUESTION))) {
         logger.warn("Received a mismatching DNS response: {}", (Object)var1);
      } else {
         this.setSuccess(var1);
      }
   }

   InetSocketAddress nameServerAddr() {
      return this.nameServerAddr;
   }

   void query(ChannelPromise var1) {
      DnsQuestion var6 = this.question();
      InetSocketAddress var5 = this.nameServerAddr();
      DatagramDnsQuery var4 = new DatagramDnsQuery((InetSocketAddress)null, var5, this.id);
      var4.setRecursionDesired(this.recursionDesired);
      var4.addRecord(DnsSection.QUESTION, var6);
      DnsRecord[] var7 = this.additionals;
      int var3 = var7.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         DnsRecord var8 = var7[var2];
         var4.addRecord(DnsSection.ADDITIONAL, var8);
      }

      if (this.optResource != null) {
         var4.addRecord(DnsSection.ADDITIONAL, this.optResource);
      }

      InternalLogger var9 = logger;
      if (var9.isDebugEnabled()) {
         var9.debug("{} WRITE: [{}: {}], {}", this.parent.ch, this.id, var5, var6);
      }

      this.sendQuery(var4, var1);
   }

   DnsQuestion question() {
      return this.question;
   }
}
