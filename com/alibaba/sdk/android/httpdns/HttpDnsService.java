package com.alibaba.sdk.android.httpdns;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface HttpDnsService {
   void cleanHostCache(ArrayList<String> var1);

   @Deprecated
   HTTPDNSResult getAllByHostAsync(String var1);

   @Deprecated
   HTTPDNSResult getHttpDnsResultForHostAsync(String var1);

   @Deprecated
   HTTPDNSResult getHttpDnsResultForHostAsync(String var1, RequestIpType var2);

   @Deprecated
   HTTPDNSResult getHttpDnsResultForHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4);

   @Deprecated
   HTTPDNSResult getHttpDnsResultForHostAsync(String var1, Map<String, String> var2, String var3);

   void getHttpDnsResultForHostAsync(String var1, RequestIpType var2, HttpDnsCallback var3);

   void getHttpDnsResultForHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4, HttpDnsCallback var5);

   HTTPDNSResult getHttpDnsResultForHostSync(String var1, RequestIpType var2);

   HTTPDNSResult getHttpDnsResultForHostSync(String var1, RequestIpType var2, Map<String, String> var3, String var4);

   HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String var1, RequestIpType var2);

   HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String var1, RequestIpType var2, Map<String, String> var3, String var4);

   @Deprecated
   String getIPv4ForHostAsync(String var1);

   @Deprecated
   String[] getIPv4ListForHostAsync(String var1);

   @Deprecated
   String getIPv6ByHostAsync(String var1);

   @Deprecated
   String getIPv6ForHostAsync(String var1);

   @Deprecated
   String[] getIPv6ListForHostASync(String var1);

   @Deprecated
   String[] getIPv6sByHostAsync(String var1);

   @Deprecated
   String getIpByHostAsync(String var1);

   @Deprecated
   HTTPDNSResult getIpsByHostAsync(String var1, RequestIpType var2);

   @Deprecated
   HTTPDNSResult getIpsByHostAsync(String var1, RequestIpType var2, Map<String, String> var3, String var4);

   @Deprecated
   HTTPDNSResult getIpsByHostAsync(String var1, Map<String, String> var2, String var3);

   @Deprecated
   String[] getIpsByHostAsync(String var1);

   String getSessionId();

   void setAuthCurrentTime(long var1);

   void setPreResolveHosts(List<String> var1);

   void setPreResolveHosts(List<String> var1, RequestIpType var2);

   void setRegion(Region var1);

   @Deprecated
   void setRegion(String var1);
}
