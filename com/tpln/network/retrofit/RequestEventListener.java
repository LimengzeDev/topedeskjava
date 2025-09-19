package com.tpln.network.retrofit;

import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.Call;
import okhttp3.EventListener;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J&\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u0018\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00060\tj\u0002`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"},
   d2 = {"Lcom/tpln/network/retrofit/RequestEventListener;", "Lokhttp3/EventListener;", "callId", "", "logUrl", "", "callStartNanos", "(JLjava/lang/String;J)V", "dnsDomainName", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "dnsLogEnable", "", "calculate", "", "methodName", "callEnd", "call", "Lokhttp3/Call;", "callFailed", "ioe", "Ljava/io/IOException;", "callStart", "dnsEnd", "domainName", "inetAddressList", "", "Ljava/net/InetAddress;", "dnsStart", "logEvents", "Companion", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RequestEventListener extends EventListener {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final EventListener.Factory FACTORY = (EventListener.Factory)(new EventListener.Factory() {
      private final AtomicLong nextCallId = new AtomicLong(1L);

      public EventListener create(Call var1) {
         Intrinsics.checkNotNullParameter(var1, "call");
         return (EventListener)(new RequestEventListener(this.nextCallId.getAndIncrement(), var1.request().url().toString(), System.nanoTime()));
      }

      public final AtomicLong getNextCallId() {
         return this.nextCallId;
      }
   });
   private final long callId;
   private final long callStartNanos;
   private StringBuilder dnsDomainName;
   private final boolean dnsLogEnable;
   private final String logUrl;

   public RequestEventListener(long var1, String var3, long var4) {
      Intrinsics.checkNotNullParameter(var3, "logUrl");
      super();
      this.callId = var1;
      this.logUrl = var3;
      this.callStartNanos = var4;
      int var6 = AppManagerKt.getMetaDataByInt("LOG_DNS_NET_ENABLE");
      boolean var7 = true;
      if (var6 != 1) {
         var7 = false;
      }

      this.dnsLogEnable = var7;
      this.dnsDomainName = new StringBuilder();
   }

   private final void calculate(String var1) {
      double var2 = (double)(System.nanoTime() - this.callStartNanos) / 1.0E9;
      if (var2 > 1.0) {
         StringBuilder var4 = new StringBuilder();
         var4.append("网络请求消耗情况= ");
         StringCompanionObject var5 = StringCompanionObject.INSTANCE;
         var1 = String.format("%04d  %.3f  %s  %s  %s", Arrays.copyOf(new Object[]{this.callId, var2, var1, this.dnsDomainName.toString(), this.logUrl}, 5));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         var4.append(var1);
         L.el$default(var4.toString(), (String)null, 2, (Object)null);
      }

   }

   private final void logEvents(String var1) {
      if (this.dnsLogEnable) {
         StringBuilder var2 = new StringBuilder();
         var2.append("网络请求耗时 -> ");
         var2.append(this.callId);
         var2.append(' ');
         var2.append(var1);
         var2.append(' ');
         L.dl$default(var2.toString(), (String)null, 2, (Object)null);
      }

   }

   public void callEnd(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      super.callEnd(var1);
      this.calculate("callEnd");
   }

   public void callFailed(Call var1, IOException var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "ioe");
      super.callFailed(var1, var2);
      this.calculate("callFailed");
   }

   public void callStart(Call var1) {
      Intrinsics.checkNotNullParameter(var1, "call");
      super.callStart(var1);
      this.logEvents("callStart");
   }

   public void dnsEnd(Call var1, String var2, List<? extends InetAddress> var3) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "domainName");
      Intrinsics.checkNotNullParameter(var3, "inetAddressList");
      super.dnsEnd(var1, var2, var3);
      this.logEvents("dnsEnd");
      StringBuilder var4 = this.dnsDomainName;
      var4.append(JsonUtil.INSTANCE.toJson(var3));
      var4.append("  ");
   }

   public void dnsStart(Call var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "call");
      Intrinsics.checkNotNullParameter(var2, "domainName");
      super.dnsStart(var1, var2);
      this.logEvents("dnsStart");
      StringBuilder var3 = this.dnsDomainName;
      var3.append(var2);
      var3.append("  ");
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
      d2 = {"Lcom/tpln/network/retrofit/RequestEventListener$Companion;", "", "()V", "FACTORY", "Lokhttp3/EventListener$Factory;", "getFACTORY", "()Lokhttp3/EventListener$Factory;", "network_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final EventListener.Factory getFACTORY() {
         return RequestEventListener.FACTORY;
      }
   }
}
