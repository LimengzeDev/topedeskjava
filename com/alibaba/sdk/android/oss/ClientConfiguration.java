package com.alibaba.sdk.android.oss;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ClientConfiguration {
   private static final int DEFAULT_MAX_RETRIES = 2;
   private boolean checkCRC64 = false;
   private int connectionTimeout = 60000;
   private List<String> customCnameExcludeList = new ArrayList();
   private boolean httpDnsEnable = true;
   private String mUserAgentMark;
   private int maxConcurrentRequest = 5;
   private int maxErrorRetry = 2;
   private long max_log_size = 5242880L;
   private String proxyHost;
   private int proxyPort;
   private int socketTimeout = 60000;

   public static ClientConfiguration getDefaultConf() {
      return new ClientConfiguration();
   }

   public int getConnectionTimeout() {
      return this.connectionTimeout;
   }

   public List<String> getCustomCnameExcludeList() {
      return Collections.unmodifiableList(this.customCnameExcludeList);
   }

   public String getCustomUserMark() {
      return this.mUserAgentMark;
   }

   public int getMaxConcurrentRequest() {
      return this.maxConcurrentRequest;
   }

   public int getMaxErrorRetry() {
      return this.maxErrorRetry;
   }

   public long getMaxLogSize() {
      return this.max_log_size;
   }

   public String getProxyHost() {
      return this.proxyHost;
   }

   public int getProxyPort() {
      return this.proxyPort;
   }

   public int getSocketTimeout() {
      return this.socketTimeout;
   }

   public boolean isCheckCRC64() {
      return this.checkCRC64;
   }

   public boolean isHttpDnsEnable() {
      return this.httpDnsEnable;
   }

   public void setCheckCRC64(boolean var1) {
      this.checkCRC64 = var1;
   }

   public void setConnectionTimeout(int var1) {
      this.connectionTimeout = var1;
   }

   public void setCustomCnameExcludeList(List<String> var1) {
      if (var1 != null && var1.size() != 0) {
         this.customCnameExcludeList.clear();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            String var3 = (String)var2.next();
            if (var3.contains("://")) {
               this.customCnameExcludeList.add(var3.substring(var3.indexOf("://") + 3));
            } else {
               this.customCnameExcludeList.add(var3);
            }
         }

      } else {
         throw new IllegalArgumentException("cname exclude list should not be null.");
      }
   }

   public void setHttpDnsEnable(boolean var1) {
      this.httpDnsEnable = var1;
   }

   public void setMaxConcurrentRequest(int var1) {
      this.maxConcurrentRequest = var1;
   }

   public void setMaxErrorRetry(int var1) {
      this.maxErrorRetry = var1;
   }

   public void setMaxLogSize(long var1) {
      this.max_log_size = var1;
   }

   public void setProxyHost(String var1) {
      this.proxyHost = var1;
   }

   public void setProxyPort(int var1) {
      this.proxyPort = var1;
   }

   public void setSocketTimeout(int var1) {
      this.socketTimeout = var1;
   }

   public void setUserAgentMark(String var1) {
      this.mUserAgentMark = var1;
   }
}
