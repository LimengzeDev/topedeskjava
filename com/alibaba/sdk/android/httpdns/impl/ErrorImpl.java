package com.alibaba.sdk.android.httpdns.impl;

import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.Region;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.SyncService;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ErrorImpl implements HttpDnsService, SyncService {
   public void cleanHostCache(ArrayList<String> var1) {
   }

   public HTTPDNSResult getAllByHostAsync(String var1) {
      HttpDnsLog.d("init error");
      return a.a;
   }

   public HTTPDNSResult getByHost(String var1, RequestIpType var2) {
      HttpDnsLog.d("init error");
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1) {
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1, RequestIpType var2) {
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostAsync(String var1, Map<String, String> var2, String var3) {
      return a.a;
   }

   public void getHttpDnsResultForHostAsync(String var1, RequestIpType var2, HttpDnsCallback var3) {
   }

   public void getHttpDnsResultForHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4, HttpDnsCallback var5) {
   }

   public HTTPDNSResult getHttpDnsResultForHostSync(String var1, RequestIpType var2) {
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostSync(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String var1, RequestIpType var2) {
      return a.a;
   }

   public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      return a.a;
   }

   public String getIPv4ForHostAsync(String var1) {
      return null;
   }

   public String[] getIPv4ListForHostAsync(String var1) {
      return new String[0];
   }

   public String getIPv6ByHostAsync(String var1) {
      HttpDnsLog.d("init error");
      return null;
   }

   public String getIPv6ForHostAsync(String var1) {
      return null;
   }

   public String[] getIPv6ListForHostASync(String var1) {
      return new String[0];
   }

   public String[] getIPv6sByHostAsync(String var1) {
      HttpDnsLog.d("init error");
      return new String[0];
   }

   public String getIpByHostAsync(String var1) {
      HttpDnsLog.d("init error");
      return null;
   }

   public HTTPDNSResult getIpsByHostAsync(String var1, RequestIpType var2) {
      return a.a;
   }

   public HTTPDNSResult getIpsByHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4) {
      HttpDnsLog.d("init error");
      return a.a;
   }

   public HTTPDNSResult getIpsByHostAsync(String var1, Map<String, String> var2, String var3) {
      HttpDnsLog.d("init error");
      return a.a;
   }

   public String[] getIpsByHostAsync(String var1) {
      HttpDnsLog.d("init error");
      return new String[0];
   }

   public String getSessionId() {
      return null;
   }

   public void setAuthCurrentTime(long var1) {
   }

   public void setPreResolveHosts(List<String> var1) {
   }

   public void setPreResolveHosts(List<String> var1, RequestIpType var2) {
   }

   public void setRegion(Region var1) {
   }

   public void setRegion(String var1) {
   }
}
